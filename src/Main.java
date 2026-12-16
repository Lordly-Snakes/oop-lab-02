import java.lang.reflect.*;


class Program{

    static void instanceTypes(Object[] objects, Method method){
        var types = method.getParameterTypes();
        for(int j = 0; j < objects.length;j++){
            var t = types[j];

            System.out.println(types[j].getName());
            if (!t.isPrimitive()) {
                if (t == String.class)
                    objects[j] = ("auto");
                if (t.isArray()) {
                    objects[j] = (Array.newInstance(t.getComponentType(), 0));
                }

                try {
                    Constructor<?> c = t.getDeclaredConstructor();
                    c.setAccessible(true);
                    objects[j] = (c.newInstance());
                }
                catch (NoSuchMethodException e){
                    Constructor<?> c = t.getDeclaredConstructors()[0];
                    c.setAccessible(true);
                    Object[] constObjs = new Object[c.getParameterTypes().length];
                    instanceTypes(constObjs,c);
                    try{
                        objects[j] = (c.newInstance(constObjs));
                    }catch (Exception ex){
                        throw new IllegalArgumentException(
                                "Невозможно создать аргумент для типа: " + t.getName());
                    }

                }
                catch (Exception e) {
                    throw new IllegalArgumentException(
                            "Невозможно создать аргумент для типа: " + t.getName());
                }
            }
            // примитивы — значения по умолчанию (не null)
            if (t == int.class)     objects[j] = (0);
            if (t == long.class)    objects[j] = (0L);
            if (t == short.class)   objects[j] = ((short) 0);
            if (t == byte.class)    objects[j] = ((byte) 0);
            if (t == char.class)    objects[j] = ('a');
            if (t == boolean.class) objects[j] = (false);
            if (t == float.class)   objects[j] = (0f);
            if (t == double.class)  objects[j] = (0d);
        }
    }

    static void instanceTypes(Object[] objects, Constructor constructor){
        var types = constructor.getParameterTypes();
        for(int j = 0; j < objects.length;j++){
            var t = types[j];

            System.out.println(types[j].getName());
            if (!t.isPrimitive()) {
                if (t == String.class)
                    objects[j] = ("auto");
                if (t.isArray()) {
                    objects[j] = (Array.newInstance(t.getComponentType(), 0));
                }

                try {
                    Constructor<?> c = t.getDeclaredConstructor();
                    c.setAccessible(true);
                    objects[j] = (c.newInstance());
                }
                catch (NoSuchMethodException e){
                    Constructor<?> c = t.getDeclaredConstructors()[0];
                    c.setAccessible(true);
                    Object[] constObjs = new Object[c.getParameterTypes().length];
                    for(var tt : c.getParameterTypes()){
                        // проверить что не вызываем рекурсивно конструкторы
                        if(tt == constructor.getDeclaringClass())
                            throw new IllegalArgumentException(
                                    "Невозможно создать аргумент для типа: " + t.getName());
                    }
                    instanceTypes(constObjs,c);
                    try{
                        objects[j] = (c.newInstance(constObjs));
                    }catch (Exception ex){
                        throw new IllegalArgumentException(
                                "Невозможно создать аргумент для типа: " + t.getName());
                    }

                }
                catch (Exception e) {
                    throw new IllegalArgumentException(
                            "Невозможно создать аргумент для типа: " + t.getName());
                }
            }
            // примитивы — значения по умолчанию (не null)
            if (t == int.class)     objects[j] = (0);
            if (t == long.class)    objects[j] = (0L);
            if (t == short.class)   objects[j] = ((short) 0);
            if (t == byte.class)    objects[j] = ((byte) 0);
            if (t == char.class)    objects[j] = ('a');
            if (t == boolean.class) objects[j] = (false);
            if (t == float.class)   objects[j] = (0f);
            if (t == double.class)  objects[j] = (0d);
        }
    }



    static void main() {
        TestClass obj = new TestClass();
        for (var method : obj.getClass().getDeclaredMethods()){
            if(method.isAnnotationPresent(NumAnnotation.class)){
                NumAnnotation annotation = method.getAnnotation(NumAnnotation.class);
                var types = method.getParameterTypes();
                Object[] objects = new Object[types.length];
                instanceTypes(objects,method);
                for( int i =0;i<= annotation.countRepeat();i++){
                    System.out.println(method.getName());
                    try {
                        method.setAccessible(true);
                        method.invoke(obj,objects);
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