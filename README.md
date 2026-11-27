20. INTERFACES QUE EXTIENDEN INTERFACES

Crea un proyecto InterfacesExtendidas 

Parte A. Crea las interfaces Reproducible (con reproducir()) y Grabable (con grabar()), y la interfaz Multimedia, que extiende ambas. 

• Cancion implementa Multimedia. 

• En InterfacesExtendidas, usa una misma instancia de Cancion a través de una variable Reproducible, otra Grabable y otra Multimedia. 

• Anota en un comentario qué métodos puedes llamar con cada variable y por qué. 

Parte B. Crea las interfaces Wifi y Bluetooth, ambas con un método default conectar(). 

• La clase Telefono implementa las dos y resuelve el conflicto sobrescribiendo conectar(). 

• Desde Telefono, llama a la versión de Wifi con Wifi.super.conectar() y muestra después un mensaje propio. 

• Anota qué error da el compilador si quitas la sobrescritura de Telefono.
