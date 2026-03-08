# TypeResolver

Implementation of a lightweight static analysis task completed as part of a technical assignment for a JetBrains internship.

The goal was to implement a `TypeResolver` that infers the type of a PHP variable using only its `@var` documentation tags exposed through the provided API.

## Scope

The required part of the assignment was the `TypeResolver` itself.

To make the solution locally testable, I also added a minimal set of supporting classes that mimic the API described in the task, such as:

- `PhpVariable`
- `PhpDocBlock`
- `DocTag`
- `PhpType`
- `UnionType`
- `TypeFactory`

These classes were not part of the required implementation and were added only for local testing.

## Supported cases

The resolver handles:

- `@var User` for `$user` → `User`
- `@var string|int` for `$id` → `UnionType(string, int)`
- `@var Logger $log` for `$log` → `Logger`
- `@var Admin $adm` for `$guest` → `mixed`
- multiple `@var` tags in one docblock → selects the matching one
- missing docblock or no matching tag → returns `mixed`

## Approach

The resolver:

1. reads the variable docblock
2. collects all `@var` tags
3. parses each tag into:
   - type name
   - optional variable name
4. looks for an exact variable-name match
5. falls back to the first unnamed `@var` tag if needed
6. returns `mixed` when no valid type can be resolved

## Example

### DocBlock

```php
@var int $id
@var string $name
````

### Inspected variable

```php
$name
```

### Result

```text
string
```

## Build

### Requirements

* Java 17+
* Maven 3.9+

### Run tests

```bash
mvn test
```
