package hello;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.lang.annotation.*;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Check {

  int min() default 0;

  int max() default 255;

  int value() default 0;

  int type() default 0;

  String level() default "info";

}
