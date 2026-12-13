import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

class Program{
    static void main() {
        TestClass obj = new TestClass();
        for (var method : obj.getClass().getDeclaredMethods()){
            if(method.isAnnotationPresent(NumAnnotation.class)){
                NumAnnotation annotation = method.getAnnotation(NumAnnotation.class);
                var types = method.getParameterTypes();
                Object[] objects1 = new Object[types.length];
                for(int j = 0; j < objects1.length;j++){
                    var t = types[j];

                    System.out.println(types[j].getName());
                    if (!t.isPrimitive()) {
                        if (t == String.class)
                            objects1[j] = ("auto");
                        if (t.isArray()) {
                            objects1[j] = (Array.newInstance(t.getComponentType(), 0));
                        }
                        try {
                            Constructor<?> c = t.getDeclaredConstructor();
                            c.setAccessible(true);
                            objects1[j] = (c.newInstance());
                        } catch (Exception e) {
                            throw new IllegalArgumentException(
                                    "Невозможно создать аргумент для типа: " + t.getName());
                        }
                    }
                    // примитивы — значения по умолчанию (не null)
                    if (t == int.class)     objects1[j] = (0);
                    if (t == long.class)    objects1[j] = (0L);
                    if (t == short.class)   objects1[j] = ((short) 0);
                    if (t == byte.class)    objects1[j] = ((byte) 0);
                    if (t == char.class)    objects1[j] = ('a');
                    if (t == boolean.class) objects1[j] = (false);
                    if (t == float.class)   objects1[j] = (0f);
                    if (t == double.class)  objects1[j] = (0d);
                }
                for( int i =0;i<= annotation.countRepeat();i++){
                    System.out.println(method.getName());
                    try {
                        method.setAccessible(true);
                        method.invoke(obj,objects1);
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    } catch (InvocationTargetException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }

    }
}