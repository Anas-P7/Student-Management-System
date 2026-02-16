SOLID Principles Applied
1. Single Responsibility Principle (SRP)

Each class has one responsibility:

Student →  it defines common student structure

Undergraduate → it handles undergraduate logic

Graduate → it handles graduate logic

Builder → it handles object construction

This keeps the system simple and maintainable.

2. Builder Design Pattern

The Builder Design Pattern is used to construct complex objects step by step. It is especially useful when a class has many attributes, including optional fields.

 Both Undergraduate and Graduate contain their own static Builder class. The Builder pattern is used instead of long constructors to improve readability and flexibility.

this improves:

Readability

Maintainability

Flexibility

Code clarity

How It Works

The constructor of the class is made private.

A static inner Builder class is created.

The Builder collects required and optional parameters.

The build() method creates and returns the final object.

Each subclass has its own Builder because each student type has different attributes. This keeps the design clean and follows good object-oriented principles.