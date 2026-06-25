Proyecto: Estructura propuesta

Descripción rápida:
- `src/main/java/com/example/demo/service` : lógica de negocio (interfaces y servicios)
- `src/main/java/com/example/demo/adapters/thirdparty` : clientes para APIs de terceros
- `src/main/java/com/example/demo/prompts` : clases/gestor de prompts usados por la aplicación

Archivos añadidos (plantilla):
- `BusinessService` (interfaz)
- `BusinessServiceImpl` (implementación ejemplo)
- `ThirdPartyClient` (cliente de ejemplo para una API externa)

Cómo usar:
1) Implementa o adapta las interfaces en `service`, `adapters`, `storage` a tus necesidades.
2) configuración en `application.properties`.

Ejemplo rápido para ejecutar (desde la raíz del proyecto):
```powershell
./gradlew build; ./gradlew bootRun
```

Fin.
