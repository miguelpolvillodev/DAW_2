El examen sera tipo test sobre los pdfs
seran 50 preguntas tipo test 10 de escribir codigo o alguna frase describiendo el cidgo mostrado

algunas que nos ha mostrado en clase, son preguntas con a,b,c,d 4 respuestas solo 1 correcta

-que indica que una excepcion es de dominio
correcta: representa el incumplimiento de una regla de la aplicacion

--escribir codigo
-escribe elegir_operacion(opcion). debe devolver doblar para "doble", identidad para "igual" y lanzar valueError en otro caso. La funcion elegida se llamara despues.
def doblar(numero):
return numero * 2

def identidad (numero):
return numero

def elegir_operacion(opcion):
    match opcion:
        case "doble":
            return doblar
        case "igual":
            return identidad
        case _:
            raise ValueError("Operacion desconocida")

Escribe un decorador registrar que muestre <<Inicio>> antes de llamar a la funcion
original, le pase los argumentos recibidos y devuelva su resultado.
Conserva sus metadatos, incluido __name__, como se ve en la salida esperada
@registrar
def saludar (nombre):
    return f"Hola, {nombre}"
print (saludar("Ada"))
print(saludar.__name__)

#salida esperada
#inicio 
#Hola, Ada
#saludar

-que funcion cumple esta cadena al principio de saludar
def saludar():
""Devuelve un saludo breve""
return "Hola"

Es el docstring de la documentacion

-que muestra este codigo al desempaquetar los argumentos

def sumar (a,b):
    return a+b
print(sumar(*[3, 4]))

correcta: 7

-Despues de capturar RuntimeError, que imprime este codigo?

class Contador:
    def incrementar(self):
        self.valor += 1
        raise RuntimeError("Fallo posterior")

contador = Contador ()
contador.valor = 0

try:
    contador.incrementar()
except RuntimeError:
    pass
print(contador.valor)

correcta: 1

-que imprime este codigo
print("4" * 3)

correcta: 444

-la uyltima linea de este codigo produce keyErro. como envolverias la lectura en un try y lanzarias ErrorConfiguracion conservando el error original como causa?

class ErrorConfiguracion(Excepcion):
    pass
config = {}
ram = config["ram_gb"]

try:
    ram = config["ram_gb"]
except KeyError as error:
    raise ErrorConfiguracion("Falta la RAM") from error

-que excepcion prudce esta linea
int("8.5")

correcta ValueError

-que ocurre al ejecutar Exportar() en este codigo
from abc import ABC, abstractmethod

class Tarea(ABC)
    @abstractmethod
    def ejecutar(self):
    ...

class Exportar(Tarea):
    pass

Exportar()

correcta: se produce TypeError al crear la instancia

-cual es la responsabilidad del punto de entrada main.py en una aplicacion modular

correcta: Preparar la ejecucion y llamar a los componentes de la aplicacion

-al ejecutar la ultima linea que ocurre con el print("Guardado) del envoltorio

class Archivo:
    def guardar(self,dato):
    raise OSError("No se pudo guardar")

class Registro:
    def __init__(self, interno):
        self.__interno = interno

    def guardar(self, dato):
        self._interno.guardar(dato)
        print("Guardado")

Registro(Archivo()).guardar("hola")

correcta: Se omite y la excepcion se propaga

-explica como colaboran una factoria y la inyeccion de independencias cuando un servicio necesita un objeto configurado

La factoria construye el colaborador segun la configuracion. El punto de entrada llama a la factoria e inyecta el objeto en el servicio al pasarselo como argumento.

-que imprime este codiugo, explica la relacion entre a y b

class Marcador:
    def __init__(self):
        self.puntos = 0

a = Marcador()
b = a
b.puntos = 5
print(a.puntos)

Imprime 5. a y b hacen referencia a la misma instancia

-que imprime este codigo?

def registrar(evento, **datos):
    print(datos["entorno"])

registrar("validar", entorno="staging")

correcta: staging

-si escribes 08 y poulsas Intro que valor queda en dato

dato = input("Escribe un numero: ")

correcto: la cadena "08"

-que expresion obtiene "Informe listo" de la propiedad resumen
class Informe:
    @property
    def resumen(self):
        return "Informe listo"

informe = Informe()

correcto: informe.resumen

-escribe una expresion booleana que sea verdadera si es_damin y cuenta_activa son verdadero y cuenta_bloqueada es falso.

es_admin and cuenta_activa and not cuenta_bloqueada

-cuando se ejecuta el ultimo case _: de un bloque match

correcta: cuando ningun caso anterior coincide

-dos modulos se importan entre si para utilizar una misma constante que cambio elimina ese ciclo

correcta: Mover la constante a un tercer modulo y hacer que ambos la importen de alli

-describe una frase que significa que phyton tenga tipado dinamico y da un ejemplo de reasignacion

Un nombre puede referise a objetos de tipos distintos a medidda que se jecuta el programa
dato = 8
dato = "ocho"

-que bloque se ejecuta al salir de un try, tanto si termina bien como si sale por una excepcion

correcto: finally

-despues de ejecutar este codigo, que valor de factor se usa al llamar a doblar(5) y a triplicar(5)

def crear_multiplicador(factor):
    def multiplicar(numero):
        return numero * factor
    return multiplicar

doblar = crear_multiplicador(2)
triplicar = crear_multiplicador(3)

correcta: doblar(5) usa 2 y triplicar(5) usa 3

-escribe una dataclass Intervalo con campos enteros inicio y fin y una propiedad duracion que devuelva la diferencia fin - inicio

from dataclasses import dataclass

@dataclass
class Intervalo:
    inicio: int
    fin: int

    @property
    def duracion(self)
        return self.fin - self.inicio

- que pasa al ejecutar este codigo 
n = 0
print(n /= 0 and 10 / n > 1)

correcto: Imprime False

- que imprime este codigo cuando se llama a la funcion decorada

def decorar(func):
    def envoltorio():
        func()
    return envoltorio

@decorar
def obtener_total():
    return 42

print(obtener_total())

correcta: None

-escribe dos lineas que pidan un numero decimal por teclado y muestren su doble. supon que se escribe con punto decimal

numero = float(input("Dime un numero: "))
print(numero * 2)

-Una funcion lee un valor con input() y aplica una regla. Como separarias esas responsabilidades para poder probar la regla con valores separados

Lee el valor en el codigo de entrada y pasalo como argumento a una funcion que aplique la regla


-como pasas doblar a aplicar para que esta ultima ejecute la operacion

def doblar(numero):
    return numero * 2

def aplicar(valor, operacion):
    return operacion(valor)

correcta: aplicar(5, doblar)

- tu servicio llama a enviar mensaje y una biblioteca externa ofrece la misma tarea mediante publicar(texto). que patro permite inetgrarla conservando la llamada del servicio


correcta: adapter


- que ocurre al ejecutar este codigo con el interprete de phyton

def consultar_tipo(precio: int):
    return type(precio).__name__

print(consultar_tipo("500))

correcta: imprime str

- en la ultima linea que objeto recibe el parametro self de cambuiar_precio?

class Producto:
    def cambiar_precio(self, precio):
        self.precio = precio

producto = Producto()
producto.cambiar_precio(500)

correcta: La instancia producto

-escribe una clase Adaptador que reciba una instancia de este proveedor y exponga guardar(texto). Al llamar a guardar, el adaptador debe pasar el tetxo a escribir

class Proveedor:
    def escribir(self, texto):
        print(texto)


class Adaptador:
    def __init__(self, proveedor):
        self._proveedor = proveedor

    def guardar(self, texto):
        self._proveedor.escribir(texto)

    
-que muestra esta f-string

ram= 8
print(f"RAM: {ram} GB)

correcta: RAM: 8 GB

-que linea añadirias alfinal del main.py para llamar a la funcion coste

#archivo calculos.py
def coste ():
    return 10

#archivos main.py
import calculos

correcto: calculos.coste()

- que hace el patron decorator aplicado a objetos

correcta: envuelve un objeto para añadir comportamiento conservando su interfaz

- Una factoria devuelve un objeto que cumple este protocolo. que operacion puede usar quien recibe el objeto basanoise en el contrato?

from typing import Protocol

class Almacenamiento(Protocol):
    def guardar(self, dato: str)
        ...

correcta: guardar(dato)

- que guarda extra al ejecutar esta llamado con argumentos posicionales y nombrados?

def registrar(*valores, nivel="info", **extra):
    return extra

registrar(1,2 nivel="aviso", autor="ada")

correcta: {"autor": "ada"}

-si quitas @auditar que linea añadirias justo despues de difinir comprobar para que comprobar(20) siga imprimiento <<Auditando>> antes de devolver True?

def auditar(funcion):
    def envoltorio(*args, **kwargs):
        print("Auditando")
        return funcion(*args, **kwargs)
    return envoltorio

@auditar
def comprobar(edad)
    return edad >= 18

resultado = comprobar(20)

correcta: comprobar = auditar(comprobar)

- que imprime este codigo

print(7 / 2, 7 // 2)

correcta: 3.5 3

- con divisor distinto de cero que compruieba esta exdpresion?
numero % divisor == 0

correcta numero es divisible por divisor

- desde la carpeta que contiene saludo.py que comando ejecuta ese archivo con phyton

correcta: python saludo.py

