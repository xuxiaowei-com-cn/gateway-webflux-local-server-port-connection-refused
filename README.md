# Webflux use @LocalServerPort Connection Refused

Webflux 使用 @LocalServerPort 连接被拒绝

## 1. 现象 / Phenomenon

- [ServerPortOneTests.java](src/test/java/cn/com/xuxiaowei/ServerPortOneTests.java)
  and
  [ServerPortTwoTests.java](src/test/java/cn/com/xuxiaowei/ServerPortTwoTests.java)
  have identical code. When executed simultaneously, the connection is refused. Test command:
  `mvn clean test -Dtest=ServerPortOneTests,ServerPortTwoTests`

  [ServerPortOneTests.java](src/test/java/cn/com/xuxiaowei/ServerPortOneTests.java)
  与
  [ServerPortTwoTests.java](src/test/java/cn/com/xuxiaowei/ServerPortTwoTests.java)
  代码相同，同时执行时，连接被拒绝，测试命令：`mvn clean test -Dtest=ServerPortOneTests,ServerPortTwoTests`

- Both test classes use the same context (same port). After the first test completes, the port is closed, causing the
  second test class to be unable to connect.

  两个测试类使用的是相同的上下文（相同的端口），第一个测试完成后，端口被关闭，第二个测试类无法连接

## 2. 临时解决办法 / Temporary Solution

- Add `@TestPropertySource(properties = "a=1")` or similar code on the class, as seen in
  [ServerPortThreeTests.java](src/test/java/cn/com/xuxiaowei/ServerPortThreeTests.java),
  to make the two test classes use different contexts (different ports). Test command:
  `mvn clean test -Dtest=ServerPortOneTests,ServerPortThreeTests`

  在类上添加 `@TestPropertySource(properties = "a=1")` 类似的代码，见
  [ServerPortThreeTests.java](src/test/java/cn/com/xuxiaowei/ServerPortThreeTests.java)，
  让两个测试类使用不同的上下文（不同的端口），测试命令：`mvn clean test -Dtest=ServerPortOneTests,ServerPortThreeTests`

- This solution may impact testing efficiency.

  此方案会影响测试效率
