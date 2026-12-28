package ReFlection;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Reflection1 {
    void main() throws ClassNotFoundException {
        /*
         * 获取Class对象
         *
         * */

        //第一种获取class
        Student stu = new Student("");
        Class<?> cls = stu.getClass();
        //第二种
        Student student = new Student("aa");
        Class<?> cls1 = Student.class;
        //第三种
        Class<?> cls2 = Class.forName("ReFlection.Student");//会抛异常
        /*
         *
         * 使用Class对象的newInstance()方法来创建Class对象对应类的实例
         *
         * */
        //第一种
        try {
            Object o = cls.newInstance();//只适用无参构造
        } catch (InstantiationException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        //第二种
        try {
            cls.getDeclaredConstructor().newInstance();
        } catch (NoSuchMethodException | InstantiationException | InvocationTargetException |
                 IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        /*
         *
         *获取所有字段并使用
         *
         * */
        Field[] fields = cls.getFields();
        for (var field : fields) {
            System.out.println(field);
        }
        try {
            Field name = cls.getField("name");
            Object o = cls.getDeclaredConstructor().newInstance();
            name.set(o, "刘老四");//将o实例的字段name赋值，o.name="刘老四"
        } catch (NoSuchFieldException | IllegalAccessException | NoSuchMethodException | InvocationTargetException |
                 InstantiationException e) {
            throw new RuntimeException(e);
        }


        /*
         *
         * 获取构造方法
         *
         * */
        //获取公有构造方法
        Constructor<?>[] constructors = cls2.getConstructors();
        for (var cts : constructors) {
            System.out.println(cts);
        }

        //获取所有构造方法
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();

        for (var cts : declaredConstructors) {
            System.out.println(cts);
        }

        /*
         *
         * 获取所有方法并使用
         *
         * */
        //获取所有公共方法
        for (Method method : cls2.getMethods()) {
            System.out.println(method);
        }
        //获取所有方法
        for (Method declaredMethod : cls2.getDeclaredMethods()) {
            System.out.println(declaredMethod);
        }
        try {
            Method show = cls2.getMethod("show");
            Object o2 = cls2.getDeclaredConstructor().newInstance();
            Object invoke = show.invoke(o2);//使用o2实例的show方法，o2.show()
        } catch (NoSuchMethodException | InstantiationException | IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    class Student {
        String name;
        int id;

        Student() {
            this.name = "张三";
            id = 3;
        }

        Student(String name) {
            this.name = name;
            id = 1;
        }


        void show() {
            System.out.println("name：" + name + "id:" + id);
        }
    }


}
