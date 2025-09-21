//Global
var x = 10; 

function f() {
    console.log("f:", x);
}


//Estático
function g() {
    var x = 20; 
    f();        
}

g();

//O valor impresso depende do local de definição da função
//Tanto Python quanto JavaScript usam escopo estático