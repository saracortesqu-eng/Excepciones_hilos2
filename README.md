# Ejemplo de sincronización en hilos con Cuenta Bancaria

Este proyecto simula retiros concurrentes de una cuenta bancaria usando hilos.

## Sincronizado (`synchronized`)
Cuando los métodos `depositar` y `retirar` están sincronizados, solo un hilo puede modificar el saldo a la vez. Así, se evita que dos cajeros retiren más dinero del disponible, y el saldo nunca será negativo ni incorrecto.

## Sin sincronizar
Si se quita `synchronized`, varios hilos pueden acceder y modificar el saldo simultáneamente. Esto puede causar condiciones de carrera, donde el saldo se actualiza incorrectamente, permitiendo retiros que no deberían ser posibles y mostrando un saldo final erróneo.

## Ejecución
Al ejecutar el programa, se observa que con sincronización los retiros se procesan correctamente y el saldo final es consistente. Sin sincronización, pueden ocurrir errores y el saldo final puede ser incorrecto.
