# Distribuidora de Alimentos - App de Despacho a Domicilio 
![Logo](LogoDespacho.jpg)

<Style>
    img {
        max-width:100%; 
         width: 350px; 
            height: auto;
            border-radius: 70px;

    }
</Style>

La **Aplicación móvil** es la herramienta ideal  para la gestión de compras y despacho a domicilio de una distribuidora de alimentos. El sistema calcula automáticamente el costo de despacho según reglas de negocio y permite el registro de usuarios mediante SSO con cuentas Gmail. Incluye monitoreo de temperatura para productos que requieren cadena de frío.

## Caracteríticas Principales 

**Registro/Login**: Autenticación con Firebase usando correo electrónico y contraseña (SSO con Gmail).

**Compra de productos**: Selección y compra de productos de la distribuidora.
                                    
**Cálculo automático de despacho**:

| Compra Total | Costo de Despacho | Observaciones |   
|--------------|-------------------|---------------|
| ≥ $50,000    | Gratis            | Dentro de 20 km |
|   $25k - $49,999 | $150/km       |        -        |
| < $25,000        | $300/km       |        -        |


**Monitoreo de cadena de frío**: Alarma si la temperatura del congelador supera el límite en el despacho de carnes y mariscos.

**Gestión de usuarios y posiciones GPS**: Almacena la posición GPS en Firebase Realtime Database.

**Compatibilidad**: Clientes en Android Oreo, administrador en Android Lollipop.


##  Instalación y Configuración
  
1.  **Clona el repositorio:**
     ```shell
    git clone [https://github.com/tu-usuario/distribuidora-alimentos-app.git](https://github.com/tu-usuario/distribuidora-alimentos-app.git)
    ```
2.  Abre el proyecto en **Android Studio**.
3.  Configura **Firebase** en tu proyecto: Asegúrate de habilitar **Authentication (Google)** y **Realtime Database**.
4.  Ejecuta la aplicación en un dispositivo físico o virtual con la versión de Android compatible.

## Uso

1.  Inicia la aplicación y utiliza el botón de **"Continuar con Google"** para registrarte o iniciar sesión.
2.  Si eres **cliente** podras navegar por el catálogo, selecciona tus productos y ve al carrito para realizar la compra.
3.  El sistema mostrará automáticamente el costo de envío.
4.  Si eres un **repartidor**, verifica que el monitoreo de temperatura se active al tomar un pedido con productos que lo requieran.
5. Si eres **administrador**, podras gestionar los despachos y verificar el cumplimiento de la cadena de frío.

Shell
``` git checkout -b feature/nueva-funcionalidad ```

Realiza tus cambios y haz un commit.
Envía un Pull Request.

## Licencia
Este proyecto está distribuido bajo la licencia **MIT**


