const API_URL = "/api";


let listaBodegueros = [];
let listaProveedores = [];
let listaBodegas = [];

document.addEventListener("DOMContentLoaded", () => {
    actualizarTodo();
});

function cambiarPestana(target) {
    document.querySelectorAll('.pestana-contenido').forEach(el => el.classList.add('hidden'));
    document.getElementById(`sec-${target}`).classList.remove('hidden');
}

async function actualizarTodo() {
    await cargarBodegueros();
    await cargarProveedores();
    await cargarBodegas();
}


async function cargarBodegueros() {
    try {
        const res = await fetch(`${API_URL}/bodegueros`);
        listaBodegueros = await res.json();
        const tabla = document.getElementById("tabla-bodegueros");
        const selectBo = document.getElementById("bo-bodeguero");
        
        tabla.innerHTML = "";
        selectBo.innerHTML = "";

        listaBodegueros.forEach(b => {
            tabla.innerHTML += `
                <tr class="hover:bg-gray-50 transition">
                    <td class="px-6 py-4 font-mono font-bold text-gray-600">${b.idBodeguero}</td>
                    <td class="px-6 py-4 font-medium text-gray-900">${b.nombre} ${b.apellido}</td>
                    <td class="px-6 py-4"><span class="px-2 py-1 rounded text-xs font-semibold ${b.estado ? 'bg-green-100 text-green-800':'bg-red-100 text-red-800'}">${b.estado ? 'Activo':'Inactivo'}</span></td>
                    <td class="px-6 py-4 text-center space-x-2">
                        <button onclick="prepararEditarB(${b.idBodeguero})" class="text-blue-600 hover:text-blue-800 font-medium">Editar</button>
                        <button onclick="eliminarBodeguero(${b.idBodeguero})" class="text-red-600 hover:text-red-800 font-medium">Eliminar</button>
                    </td>
                </tr>`;
            
            selectBo.innerHTML += `<option value="${b.idBodeguero}">${b.nombre} ${b.apellido}</option>`;
        });
    } catch (err) { console.error("Error:", err); }
}

async function guardarBodeguero(e) {
    e.preventDefault();
    const id = document.getElementById("b-id").value;
    const data = {
        nombre: document.getElementById("b-nombre").value,
        apellido: document.getElementById("b-apellido").value,
        estado: document.getElementById("b-estado").value === "true"
    };

    // Si tiene ID, enviamos PUT (Actualizar), si no, enviamos POST (Crear)
    const url = id ? `${API_URL}/bodegueros/${id}` : `${API_URL}/bodegueros`;
    const method = id ? 'PUT' : 'POST';

    await fetch(url, {
        method: method,
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(data)
    });

    cancelarEdicionB();
    actualizarTodo();
}

function prepararEditarB(id) {
    const b = listaBodegueros.find(item => item.idBodeguero === id);
    if (!b) return;

    document.getElementById("b-id").value = b.idBodeguero;
    document.getElementById("b-nombre").value = b.nombre;
    document.getElementById("b-apellido").value = b.apellido;
    document.getElementById("b-estado").value = b.estado.toString();

    document.getElementById("titulo-form-b").innerText = "Editar Bodeguero N° " + id;
    document.getElementById("btn-cancelar-b").classList.remove("hidden");
}

function cancelarEdicionB() {
    document.getElementById("form-bodeguero").reset();
    document.getElementById("b-id").value = "";
    document.getElementById("titulo-form-b").innerText = "Registrar Bodeguero";
    document.getElementById("btn-cancelar-b").classList.add("hidden");
}

async function eliminarBodeguero(id) {
    if (confirm("¿Seguro que deseas eliminar este bodeguero?")) {
        await fetch(`${API_URL}/bodegueros/${id}`, { method: 'DELETE' });
        actualizarTodo();
    }
}


async function cargarProveedores() {
    try {
        const res = await fetch(`${API_URL}/proveedores`);
        listaProveedores = await res.json();
        const tabla = document.getElementById("tabla-proveedores");
        const selectPro = document.getElementById("bo-proveedor");
        
        tabla.innerHTML = "";
        selectPro.innerHTML = "";

        listaProveedores.forEach(p => {
            tabla.innerHTML += `
                <tr class="hover:bg-gray-50 transition">
                    <td class="px-6 py-4 font-mono">${p.ruc}</td>
                    <td class="px-6 py-4 font-bold text-gray-900">${p.nombreComercial}</td>
                    <td class="px-6 py-4 text-gray-600">${p.representanteLegal}</td>
                    <td class="px-6 py-4 font-medium text-slate-700">$${p.credito}</td>
                    <td class="px-6 py-4 text-center space-x-2">
                        <button onclick="prepararEditarP(${p.idProveedor})" class="text-blue-600 hover:text-blue-800 font-medium">Editar</button>
                        <button onclick="eliminarProveedor(${p.idProveedor})" class="text-red-600 hover:text-red-800 font-medium">Eliminar</button>
                    </td>
                </tr>`;
            
            selectPro.innerHTML += `<option value="${p.idProveedor}">${p.nombreComercial}</option>`;
        });
    } catch (err) { console.error("Error:", err); }
}

async function guardarProveedor(e) {
    e.preventDefault();
    const id = document.getElementById("p-id").value;
    const data = {
        ruc: document.getElementById("p-ruc").value,
        nombreComercial: document.getElementById("p-nombre").value,
        representanteLegal: document.getElementById("p-representante").value,
        credito: parseInt(document.getElementById("p-credito").value),
        direccion: document.getElementById("p-direccion").value,
        telefono: parseInt(document.getElementById("p-telefono").value),
        estado: document.getElementById("p-estado").value === "true"
    };

    const url = id ? `${API_URL}/proveedores/${id}` : `${API_URL}/proveedores`;
    const method = id ? 'PUT' : 'POST';

    await fetch(url, {
        method: method,
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(data)
    });

    cancelarEdicionP();
    actualizarTodo();
}

function prepararEditarP(id) {
    const p = listaProveedores.find(item => item.idProveedor === id);
    if (!p) return;

    document.getElementById("p-id").value = p.idProveedor;
    document.getElementById("p-ruc").value = p.ruc;
    document.getElementById("p-nombre").value = p.nombreComercial;
    document.getElementById("p-representante").value = p.representanteLegal;
    document.getElementById("p-credito").value = p.credito;
    document.getElementById("p-direccion").value = p.direccion;
    document.getElementById("p-telefono").value = p.telefono;
    document.getElementById("p-estado").value = p.estado.toString();

    document.getElementById("titulo-form-p").innerText = "Editar Proveedor";
    document.getElementById("btn-cancelar-p").classList.remove("hidden");
}

function cancelarEdicionP() {
    document.getElementById("form-proveedor").reset();
    document.getElementById("p-id").value = "";
    document.getElementById("titulo-form-p").innerText = "Registrar Proveedor";
    document.getElementById("btn-cancelar-p").classList.add("hidden");
}

async function eliminarProveedor(id) {
    if (confirm("¿Deseas eliminar este proveedor?")) {
        await fetch(`${API_URL}/proveedores/${id}`, { method: 'DELETE' });
        actualizarTodo();
    }
}


async function cargarBodegas() {
    try {
        const res = await fetch(`${API_URL}/bodegas`);
        listaBodegas = await res.json();
        const tabla = document.getElementById("tabla-bodegas");
        tabla.innerHTML = "";

        listaBodegas.forEach(b => {
            const nBodeguero = b.bodeguero ? `${b.bodeguero.nombre} ${b.bodeguero.apellido}` : "Sin asignar";
            const nProveedor = b.proveedor ? b.proveedor.nombreComercial : "Sin asignar";
            
            tabla.innerHTML += `
                <tr class="hover:bg-gray-50 transition">
                    <td class="px-6 py-4 font-bold text-slate-800">${b.nombre}</td>
                    <td class="px-6 py-4 text-gray-600">${b.ubicacion}</td>
                    <td class="px-6 py-4 text-indigo-600 font-medium">${nBodeguero}</td>
                    <td class="px-6 py-4 text-emerald-600 font-medium">${nProveedor}</td>
                    <td class="px-6 py-4 text-center space-x-2">
                        <button onclick="prepararEditarBo(${b.idBodega})" class="text-blue-600 hover:text-blue-800 font-medium">Editar</button>
                        <button onclick="eliminarBodega(${b.idBodega})" class="text-red-600 hover:text-red-800 font-medium">Eliminar</button>
                    </td>
                </tr>`;
        });
    } catch (err) { console.error("Error:", err); }
}

async function guardarBodega(e) {
    e.preventDefault();
    const id = document.getElementById("bo-id").value;
    const data = {
        nombre: document.getElementById("bo-nombre").value,
        ubicacion: document.getElementById("bo-ubicacion").value,
        estado: document.getElementById("bo-estado").value === "true",
        bodeguero: { idBodeguero: parseInt(document.getElementById("bo-bodeguero").value) },
        proveedor: { idProveedor: parseInt(document.getElementById("bo-proveedor").value) }
    };

    const url = id ? `${API_URL}/bodegas/${id}` : `${API_URL}/bodegas`;
    const method = id ? 'PUT' : 'POST';

    await fetch(url, {
        method: method,
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(data)
    });

    cancelarEdicionBo();
    actualizarTodo();
}

function prepararEditarBo(id) {
    const b = listaBodegas.find(item => item.idBodega === id);
    if (!b) return;

    document.getElementById("bo-id").value = b.idBodega;
    document.getElementById("bo-nombre").value = b.nombre;
    document.getElementById("bo-ubicacion").value = b.ubicacion;
    document.getElementById("bo-estado").value = b.estado.toString();
    if(b.bodeguero) document.getElementById("bo-bodeguero").value = b.bodeguero.idBodeguero;
    if(b.proveedor) document.getElementById("bo-proveedor").value = b.proveedor.idProveedor;

    document.getElementById("titulo-form-bo").innerText = "Editar Bodega";
    document.getElementById("btn-cancelar-bo").classList.remove("hidden");
}

function cancelarEdicionBo() {
    document.getElementById("form-bodega").reset();
    document.getElementById("bo-id").value = "";
    document.getElementById("titulo-form-bo").innerText = "Registrar Bodega";
    document.getElementById("btn-cancelar-bo").classList.add("hidden");
}

async function eliminarBodega(id) {
    if (confirm("¿Deseas eliminar esta bodega?")) {
        await fetch(`${API_URL}/bodegas/${id}`, { method: 'DELETE' });
        actualizarTodo();
    }
}