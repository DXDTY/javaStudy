module hello.world {
  requires java.xml;
  requires java.desktop; // 添加这行，以访问 java.beans 包s
  requires java.logging; // 添加这行，即可访问 java.util.logging 包
  requires org.apache.commons.logging;
  requires org.apache.logging.log4j;
  requires org.apache.logging.log4j.core;
  requires jdk.compiler;
  
  exports hello;
}
