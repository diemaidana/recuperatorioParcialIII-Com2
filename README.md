# Recuperatorio Primer Parcial - C2
## Sistema de Gestión de Canjes de Puntos (ClubPremios)
La plataforma de fidelización de clientes de la cadena de comercios locales necesita
digitalizar y optimizar su motor de recompensas y canjes. El sistema debe gestionar las
solicitudes de premios de los socios, controlando estrictamente los saldos de puntos
disponibles, las restricciones de stock físico de los productos y la aplicación de
bonificaciones basadas en la categoría del socio para evitar fraudes o inconsistencias en los
saldos.

**Estados posibles del canje**: Pendiente, Entregado y Cancelado.

## Requisitos Funcionales
### 1. **Gestión de Socios:**
   * El sistema deberá permitir realizar operaciones de **ALTA** y **BAJA** sobre
   socios. La baja deberá ser lógica (activo = false). No se deberá poder dar de
   baja a un socio si tiene algún canje en estado Pendiente.
   * El sistema deberá permitir visualizar todos los socios, permitiendo filtrados
   opcionales por nombre_apellido y/o dni mediante **Query Params**.
   * El sistema deberá permitir visualizar todos los socios únicos que hayan
   realizado al menos un canje para un premio en particular (id_premio).
### 2. **Gestión de Canjes:**
   * **Registrar un Canje Nuevo**: El sistema permitirá cargar un canje en estado
   Pendiente. El canje debe pertenecer a un socio activo. Debe verificar que el premio tenga stock disponible 
   (stock_unidades > 0). 
   Debe validar que los puntos acumulados del socio sean suficientes
   para cubrir el costo del premio según las Reglas de Negocio (Control
   de Puntos).
   * **Procesar/Entregar un Canje**: Al pasar el estado de un canje de Pendiente a Entregado, se debe descontar
   automáticamente 1 unidad del stock_unidades del premio. Se deben restar los puntos_utilizados del saldo de
   puntos_acumulados del socio en la base de datos. Si el canje ya se encuentra en estado Entregado o Cancelado, la 
   operación debe fallar.
   * **Cancelar un Canje**: El sistema deberá permitir cancelar un canje pasando su estado a
   Cancelado. Al cancelar un canje en estado Pendiente, no se penaliza al usuario. Al cancelar un canje que ya había
   sido Entregado, se aplican las políticas de reintegro de puntos explicadas en Reglas de Negocio y el stock del premio
   debe aumentar en 1 unidad.
   
## Reglas de Negocio y Validaciones
### **Controdel canjel de Puntos (Beneficio VIP)**:
   Al momento de registrar un canje, el costo en puntos se calcula según el tipo de socio: Si el socio es VIP
   (es_socio_vip = true), obtiene un **20%** de descuento sobre los puntos_base del premio. (Ej: Si el premio cuesta
   1000 puntos, un VIP necesita tener al menos 800 puntos y se registrarán 800 en puntos_utilizados). Si el socio no
   es VIP (Regular), el costo es el 100% de los puntos_base. Si el socio no cuenta con los puntos calculados requeridos,
   la operación debe fallar inmediatamente lanzando una excepción de negocio.
### **Política de Cancelación y Reintegro**:
   Cuando se cancela un canje que ya tenía estado Entregado, la devolución de puntos se rige por la siguiente lógica: 
   Si el socio es VIP, se le devuelve el 100% de los puntos_utilizados en ese canje a su cuenta. Si el socio es Regular,
   se le penaliza por la gestión logística: se le devuelve únicamente el 75% de los puntos_utilizados (el 25% restante
   se pierde).

## Restricciones Técnicas Obligatorias
   * **Mapeo y Base de Datos**: Las entidades deberán estar correctamente mapeadas
   con JPA/Hibernate respetando las relaciones. Las tablas pasajeros y reservas deben
   incluir validaciones pertinentes (ej: campos no nulos, únicos).
   * **Uso Estricto de DTOs**: No se pueden exponer las entidades JPA en los
   controladores. Se deben usar DTOs específicos para la entrada y salida de datos.
   * Validaciones del Framework: Es obligatorio el uso de @Valid y anotaciones de
   (@NotNull, @Min, @Size, etc.) en los DTOs de entrada.
   * **Manejo Centralizado de Excepciones**: Al menos una regla de negocio compleja
   (como el límite de Overbooking superado o la falta de vuelos disponibles para
   reasignar) debe lanzar una Custom Exception propia que sea capturada y
   procesada por un @ControllerAdvice, retornando un código de estado HTTP
   adecuado (ej: 400 Bad Request o 409 Conflict) con un mensaje claro.
   * **Arquitectura**: Se debe implementar la arquitectura en capas (Controller - Service -
   Repository) respetando los principios SOLID y las buenas prácticas promovidas en
   la cursada.