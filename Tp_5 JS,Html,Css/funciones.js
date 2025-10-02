function limpiarTabla(){
    const input = document.getElementById("ingresar-id");
    input.value="";
    const tabla = document.getElementById('tabla')
    tabla.innerHTML="";
}

async function listarProductos(){
    const res = await fetch(`http://localhost:8080/Productos`);
    if(!res.ok){
        throw new Error(res.status)
    } 
    const data = await res.json();
    crearTabla(data);
}

function crearTabla(data){
    limpiarTabla();
    if(Array.isArray(data)){
        const tabla=document.getElementById('tabla');

        data.forEach(element => {
            const fila = document.createElement('tr');
            for(let el in element){
                let celda = document.createElement('td');
                let valor = document.createTextNode(element[el]);
                celda.appendChild(valor);
                fila.appendChild(celda);
            }
            tabla.appendChild(fila);
        });
    }else{
        const tabla=document.getElementById('tabla');
        const fila = document.createElement('tr');
            for(let el in data){
                let celda = document.createElement('td');
                let valor = document.createTextNode(data[el]);
                celda.appendChild(valor);
                fila.appendChild(celda);
            }
            tabla.appendChild(fila);
    }

}



async function buscarPorId(){
    try{
        const id=document.getElementById('ingresar-id').value;
        const res = await fetch(`http://localhost:8080/Productos/findid/${id}`)
        if(!res.ok){
            limpiarTabla();
            console.log("Producto no encontrado.")
            alert("Producto no encontrado.")
            throw new Error(res.status)
        } 
        const data = await res.json();
        crearTabla(data);
        const input = document.getElementById("ingresar-id");
        input.value="";
    }catch{
        console.log("Error en la petición.")
    }

}