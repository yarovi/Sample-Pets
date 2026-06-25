# Arquitectura del Proyecto - Consumo de API REST con Spring Boot

## Descripción General

Este proyecto implementa una arquitectura en capas que consume un servicio externo (PetStore) mediante REST, con mapeo de DTOs usando MapStruct y pruebas unitarias completas.

## Flujo de Ejecución

```
Cliente HTTP
    ↓
GET /api/pet/{petId}
    ↓
PetController (recibe petId)
    ↓
BusinessService (orquesta la lógica)
    ↓
ThirdPartyClientRest (llama a https://petstore.swagger.io/v2/pet/{id})
    ↓
PetDto (respuesta completa con id, name, photoUrls, tags, status)
    ↓
PetMapper (MapStruct: mapea PetDto → PetResponseDto)
    ↓
PetResponseDto (respuesta simplificada: id, name, status)
    ↓
Retorna JSON limpio al cliente
```

## Estructura de Carpetas

```
src/
├── main/
│   ├── java/com/example/demo/
│   │   ├── adapters/
│   │   │   ├── thirdparty/
│   │   │   │   ├── ThirdPartyClient.java (interfaz)
│   │   │   │   ├── dto/
│   │   │   │   │   ├── PetDto.java (respuesta externa)
│   │   │   │   │   └── PetResponseDto.java (respuesta API)
│   │   │   │   ├── exception/
│   │   │   │   │   └── ThirdPartyException.java
│   │   │   │   ├── impl/
│   │   │   │   │   └── ThirdPartyClientRest.java
│   │   │   │   └── mapper/
│   │   │   │       └── PetMapper.java (MapStruct)
│   │   ├── config/
│   │   │   └── RestConfig.java (bean RestTemplate)
│   │   ├── controller/
│   │   │   └── PetController.java (endpoint GET /api/pet/{petId})
│   │   ├── service/
│   │   │   ├── BusinessService.java (interfaz)
│   │   │   └── impl/
│   │   │       └── BusinessServiceImpl.java
│   │   ├── prompts/
│   │   │   └── PromptRepository.java
│   │   └── DemoApplication.java
│   └── resources/
│       ├── application.properties
│       └── prompts/
│           └── sample_prompt.txt
└── test/
    └── java/com/example/demo/
        ├── adapters/thirdparty/
        │   ├── impl/
        │   │   └── ThirdPartyClientRestTest.java
        │   └── mapper/
        │       └── PetMapperTest.java
        ├── controller/
        │   └── PetControllerTest.java
        └── service/impl/
            └── BusinessServiceImplTest.java
```

## Componentes Principales

### 1. **PetDto** (DTO completo)
- Record inmutable que mapea la respuesta completa del petstore
- Campos: id, name, photoUrls, tags, status

### 2. **PetResponseDto** (DTO de salida limpio)
- Record que contiene solo: id, name, status
- Se retorna al cliente HTTP

### 3. **PetMapper** (MapStruct)
- Interfaz con anotación `@Mapper(componentModel = "spring")`
- Método: `petDtoToPetResponseDto(PetDto) → PetResponseDto`
- Mapeo automático de campos coincidentes

### 4. **ThirdPartyClientRest** (Adaptador)
- Implementa `ThirdPartyClient`
- Usa `RestTemplate` para GET a https://petstore.swagger.io/v2/pet/{id}
- URL base externalizada en `application.properties` y inyectada con `@Value("${thirdparty.petstore.base-url}")`
- Captura `RestClientException` y lanza `ThirdPartyException` con mensaje informativo
- Incluye logging con SLF4J

### 5. **BusinessServiceImpl** (Orquestador)
- Implementa `BusinessService`
- Delega al `ThirdPartyClient` y usa `PromptRepository`
- Incluye logging para trazabilidad

### 6. **PetController** (Endpoint)
- Endpoint: `GET /api/pet/{petId}`
- Recibe `petId` como path parameter
- Orquesta: service → mapper → respuesta simplificada

## Especificación del Endpoint

**Request:**
```
GET /api/pet/{petId}
```

**Response (200 OK):**
```json
{
  "id": 2,
  "name": "Doggie",
  "status": "available"
}
```

**Response (404 Not Found):**
- Sin cuerpo si la mascota no existe

## Configuración Externalizada

**`src/main/resources/application.properties`:**
```properties
spring.application.name=demo

# Configuración de clientes terceros
thirdparty.petstore.base-url=https://petstore.swagger.io/v2
```

**En ThirdPartyClientRest:**
```java
@Value("${thirdparty.petstore.base-url}")
private String baseUrl;

// Uso:
String url = String.format("%s/pet/%d", baseUrl, id);
```

### Ventajas de la Externalización:
- ✅ URL NO está hardcodeada en el código
- ✅ Fácil cambio de ambiente (dev, test, prod) sin recompilar
- ✅ Cumple principio de configuración externa (12-factor app)

## Pruebas Unitarias

### ThirdPartyClientRestTest
- **happyPath_returnsPet**: Valida que se retorna PetDto correctamente
  - Usa `ReflectionTestUtils` para inyectar la URL base en el test
- **errorPath_throwsThirdPartyException**: Valida que se lanza excepción informativa

### PetMapperTest
- **testMapPetDtoToResponseDto_happyPath**: Valida mapeo correcto
- **testMapPetDtoToResponseDto_differentStatus**: Valida mapeo con diferentes valores

### PetControllerTest
- **testGetPet_happyPath**: Valida endpoint con respuesta limpia (200)
- **testGetPet_notFound**: Valida 404 cuando pet es null
- **testGetPet_differentPet**: Valida con diferentes valores de pet

### BusinessServiceImplTest
- **testGetPetById_happyPath**: Valida orquestación del servicio
- **testGetPetById_differentPet**: Valida con diferentes datos

## Principios SOLID Aplicados

- **S**: Cada clase tiene una única responsabilidad (adaptador, mapper, servicio, controller)
- **O**: Diseño extensible (nueva implementación de ThirdPartyClient sin cambiar código)
- **L**: Contrato respetado (ThirdPartyClient, BusinessService)
- **I**: DTOs específicos (PetDto para externos, PetResponseDto para respuesta)
- **D**: Inyección de dependencias (inversión de control) en todas las capas

## Buenas Prácticas Aplicadas

- ✅ **Logging**: SLF4J integrado en adaptador, servicio y controller
- ✅ **Manejo de Errores**: Excepción personalizada `ThirdPartyException`
- ✅ **Immutabilidad**: Records para DTOs (Java 17)
- ✅ **Simplificación**: MapStruct automatiza mapeo de DTOs
- ✅ **Externalización de Config**: URL base en `application.properties` con `@Value`
- ✅ **Mantenibilidad**: Separación clara de capas y responsabilidades

## Dependencias Añadidas

```gradle
// MapStruct
implementation 'org.mapstruct:mapstruct:1.5.5.Final'
annotationProcessor 'org.mapstruct:mapstruct-processor:1.5.5.Final'

// Test
testImplementation 'org.springframework.boot:spring-boot-starter-test'
testImplementation 'org.mockito:mockito-core:5.6.0'
```

## Cómo Ejecutar

### Compilar
```powershell
Push-Location C:/dev/Mx/app/demo
.\gradlew.bat clean build
Pop-Location
```

### Ejecutar la aplicación
```powershell
.\gradlew.bat bootRun
```

### Ejecutar tests
```powershell
.\gradlew.bat test
```

### Probar el endpoint
```bash
curl -X GET 'http://localhost:8080/api/pet/2' \
  -H 'accept: application/json'
```

Respuesta esperada:
```json
{
  "id": 2,
  "name": "Doggie",
  "status": "available"
}
```

## Decisiones de Arquitectura

1. **MapStruct en vez de lombok**: MapStruct es más robusto para mapeo de DTOs complejos
2. **RestTemplate**: Cliente REST simple y bien integrado con Spring
3. **Records**: Inmutables, concisos (Java 17+)
4. **Logging**: SLF4J para trazabilidad en componentes críticos
5. **Tests con MockMvc**: Pruebas de integración para el controller con mocks internos
6. **Configuración Externalizada**: URL base en `application.properties` para flexibilidad de ambiente
7. **ReflectionTestUtils en Tests**: Para inyectar valores de `@Value` en tests unitarios

