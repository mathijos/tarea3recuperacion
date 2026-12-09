# Sorteo de liga profesional

Aplicacion Java del sorteo de una liga profesional con arquitectura MVC.

## Ejecutar

```powershell
javac -encoding UTF-8 -d out src\liga\Main.java src\liga\modelo\*.java src\liga\excepciones\*.java src\liga\controlador\*.java src\liga\vista\*.java
java -cp out liga.Main
```

El programa genera octavos, cuartos, semifinal y final mediante emparejamiento recursivo.
Guarda y carga el estado completo en `torneo.ser`.
