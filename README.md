# JSONPlaceHolder01 Spring Boot API

## Overview
This project is a Spring Boot backend that demonstrates basic API consumption and data aggregation using the [JSONPlaceholder](https://jsonplaceholder.typicode.com/) public API. The app provides endpoints to fetch users, their posts, and comments, and also returns derived models such as `UserWithPostCount` and `PostWithCommentCount`.

**Data Flow:**
- **User** → **Posts** → **Comments**
- For each user, you can retrieve their posts, and for each post, you can retrieve its comments. The app also provides endpoints to get the number of posts per user and the number of comments per post.

## Series Information
This app is part of a series showcasing similar API backends in different technologies. Dotnet, Python, and Spring Boot versions will be added soon, allowing comparison of implementation patterns across platforms.

## Project Setup & Development Summary
1. The project was created using [start.spring.io](https://start.spring.io/), then the Java version was updated to 21 in `pom.xml` for LTS support.
2. Added `spring-boot-starter-web` and `spring-boot-starter-cache` dependencies to enable REST API and caching functionality.
3. Enabled caching in the main application class with `@EnableCaching`.
4. Organized code into `model`, `controller`, and `service` folders under `src/main/java/com/example/JSONPlaceHolder01`.
5. Created POJO/DTO classes for `User`, `Post`, and `Comment` in the `model` folder.
6. Added derived DTOs: `PostWithCommentCount` (extends `Post`) and `UserWithPostCount` (extends `User`). Used Lombok's `@EqualsAndHashCode(callSuper = true)` to include parent class fields in equality checks.
7. Implemented the service layer to call JSONPlaceholder APIs. Configured the base URL in `application.properties` (e.g., `posts.url=https://jsonplaceholder.typicode.com`) and injected it into the service class using `@Value` annotation.

## Example Lombok Usage
```java
@Data
@EqualsAndHashCode(callSuper = true)
public class PostWithCommentCount extends Post {
    private int commentCount = 0;
}
```
```java
@Data
@EqualsAndHashCode(callSuper = true)
public class UserWithPostCount extends User {
    private int postCount = 0;
}
```


## How It Works
- The service fetches all users, then for each user, fetches their posts and counts them.
- For each post, it fetches comments and counts them.
- Derived DTOs are used to return enriched data (e.g., user with post count, post with comment count).
- Caching is implemented using Spring's `@Cacheable` annotation. Since JSONPlaceholder data is static, we cache the results of expensive aggregations in the service layer to optimize performance and reduce redundant API calls.

## Next Steps
- Add .NET and Python versions to the series for cross-platform comparison.
- Expand endpoints and add more advanced caching strategies.

---

Feel free to explore the code and use it as a template for similar API aggregation tasks in Spring Boot or other frameworks.