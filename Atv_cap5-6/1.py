//Global
x = 10

def f():
    print("f:", x)


//Estático
def g():
    x = 20  
    f()    

g()

//O valor impresso depende do local de definição da função
//Tanto Python quanto JavaScript usam escopo estático