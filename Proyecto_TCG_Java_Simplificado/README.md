# TCG - Compra y revisión
Java 17, Swing, MySQL 8. Abrir la carpeta con pom.xml en VS Code.
1. Ejecutar base_datos.sql una sola vez en MySQL. Crea tcg_casos_uso, independiente de tcg_simple.
2. Configurar usuario y contraseña de MySQL en conexion.properties.
3. Ejecutar tcg.Program desde VS Code con las extensiones Java y Maven.

Cuentas ficticias: comprador@tcg.es, vendedor@tcg.es, revisor@tcg.es. Contraseña demo123. Para el revisor seleccionar tipo Revisor.

Pruebas:
- Comprar una publicación, confirmar y comprobar que desaparece del catálogo.
- Abrir dos instancias como comprador, seleccionar el mismo artículo, comprar en una y luego intentar comprar en la otra sin actualizar. Debe avisar que no está disponible. También se comprueba dentro de la transacción.
- Revisar una incidencia sin sanción, introduciendo causa. Debe desaparecer de pendientes.
- Revisar otra incidencia con sanción, seleccionando usuario y tipo. Una expulsión o suspensión impide iniciar sesión al usuario afectado.
- Cancelar la revisión cerrando la ventana antes de resolver: sigue pendiente.
- Intentar registrar un email repetido o iniciar sesión con clave incorrecta.

No se implementan chat, alta de publicaciones, verificación PSA ni envíos. Se conservan filtros del catálogo y datos de valoración para la compra y revisión. Las nuevas contraseñas se almacenan con PBKDF2; las cuentas ficticias iniciales admiten texto plano por compatibilidad.
