# U3-ejercicio30
# 💳 Sistema de Tarjetas de Crédito y Niveles de Beneficios

Ejercicio de **Programación Orientada a Objetos en Java** que modela tarjetas de crédito aplicando **herencia**, **sobrescritura de métodos** y **polimorfismo**. La clase base `TarjetaCredito` define el comportamiento común, y las categorías `TarjetaGold` y `TarjetaBlack` lo especializan con comisiones preferenciales, acumulación de millas, seguro de viaje y distintos márgenes de tolerancia sobre el límite.

## 🎯 Objetivo

Modelar una tarjeta genérica y sus versiones de alta gama reutilizando el código común y adaptando solo las reglas de negocio que cambian en cada categoría.

## ✨ Características

- Clase base `TarjetaCredito` con número, titular, límite de crédito, saldo utilizado y millas.
- `realizarCompra(...)` con sobrecarga para compras nacionales e internacionales.
- Métodos `protected` sobrescritos por las subclases: `validarCompra()`, `calcularComision()` y `otorgarBeneficios()`.
- `TarjetaGold`: comisión internacional reducida, 1 milla cada $1000 y 10 % de tolerancia sobre el límite.
- `TarjetaBlack`: sin comisión internacional, 2 millas cada $1000, seguro de viaje incluido y 20 % de tolerancia.
- Validación de montos (positivos y finitos) y de los datos del constructor.
- Estado de cuenta formateado con saldo, crédito disponible, millas y seguro.


## 📚 Conceptos aplicados

Herencia · Sobrescritura de métodos · Sobrecarga · Polimorfismo · Constructores y `super` · Métodos `protected` · Encapsulamiento · Validación de datos

![U3 ejercicio30](U3%20ejercicio30.png)
