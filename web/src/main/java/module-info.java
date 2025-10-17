
module web {

//    requires api;
    requires service;

    exports com.example.web;

    uses com.example.api.UserService; // 声明SPI需要
}
