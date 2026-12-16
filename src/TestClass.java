public class TestClass {

    @NumAnnotation(countRepeat = 1)
    public void TestMethod1(){

    }
    @NumAnnotation(countRepeat = 3)
    public void TestMethod2(int a){

    }

    @NumAnnotation(countRepeat = 5)
    protected void TestMethod3(String str,int a){

    }
    @NumAnnotation(countRepeat = 2)
    protected void TestMethod4(int a,String str){

    }

    @NumAnnotation(countRepeat = 7)
    private void TestMethod5(String str){

    }
    @NumAnnotation(countRepeat = 9)
    private void TestMethod6(int a,int b){

    }

    @NumAnnotation(countRepeat = 1)
    private void TestMethod6(int a,ConstructorClass b){

    }

}
