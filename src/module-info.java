/*
 * It’s a file that defines a module — a named, self-contained group of packages.
It tells Java:

Which packages your module exports (i.e., makes visible to other modules)

Which other modules your module depends on

Optional extra rules (open modules, services, reflection access, etc.)

It sits at the root of your src folder.

The module system was added to:

Improve encapsulation (better than public classes everywhere)

Allow the JDK to be modularized, making it smaller and faster

Catch missing dependencies at compile time, not runtime

Help with large applications using strong boundaries

When should you use modules?

Use modules if:

You want strong encapsulation

You want to build a modularized application/library

You’re distributing a library that others import

Your project template added it automatically (e.g., a new Java project in IntelliJ/Eclipse)

Avoid modules if:

You’re migrating a Java 8 project

Frameworks you use require the classpath (e.g., older reflection-heavy frameworks)
 */

module java25 {
}