
// 模块名称
module service {

    //模块依赖
    requires common;  // 声明依赖
    requires transitive api;  // 传递依赖
    requires org.slf4j;

    provides com.example.api.UserService
            with com.example.service.impl.UserServiceImpl; // 声明SPI服务实现

//    opens com.example.service.impl to web; // 开放反射使用

    // 模块导出
    exports com.example.service.impl to web; // 导出给特定模块使用
}
