<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List,co.sena.ganaderia.modelo.Animal" %>
<%
    List<Animal> animales = (List<Animal>) request.getAttribute("animales");
    String mensaje = (String) request.getAttribute("mensaje");
%>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Sistema de Gestión Ganadera | Animales</title>
  <style>
    body{font-family:Arial,sans-serif;margin:0;background:#f4f7f2;color:#223322}header{background:#275c38;color:white;padding:22px 8%}
    main{max-width:1000px;margin:28px auto;padding:0 18px}.panel{background:white;padding:22px;border-radius:12px;margin-bottom:20px;box-shadow:0 2px 10px #0001}
    form.grid{display:grid;grid-template-columns:repeat(auto-fit,minmax(180px,1fr));gap:12px;align-items:end}label{display:grid;gap:6px;font-weight:bold}
    input,select,button{font:inherit;padding:10px;border:1px solid #aab8aa;border-radius:7px}button,.link{background:#27623b;color:white;border:0;cursor:pointer;text-decoration:none;padding:10px 14px;border-radius:7px}
    table{width:100%;border-collapse:collapse}th,td{text-align:left;padding:10px;border-bottom:1px solid #dce5dc}.actions{white-space:nowrap}.notice{padding:12px;background:#e6f4e8;border-radius:7px}
    @media(max-width:600px){.table-wrap{overflow:auto}}
  </style>
</head>
<body>
<header><h1>Sistema de Gestión Ganadera</h1><p>Módulo web de registro y administración de animales</p></header>
<main>
  <% if (mensaje != null) { %><p class="notice"><%= "creado".equals(mensaje) ? "Animal registrado." : "actualizado".equals(mensaje) ? "Registro actualizado." : "eliminado".equals(mensaje) ? "Registro eliminado." : "datos_invalidos".equals(mensaje) ? "Complete todos los campos." : "" %></p><% } %>
  <section class="panel"><h2>Registrar animal</h2>
    <form class="grid" method="post" action="<%= request.getContextPath() %>/animales">
      <input type="hidden" name="accion" value="crear">
      <label>Identificación<input name="identificacion" maxlength="40" required></label>
      <label>Raza<input name="raza" maxlength="60" required></label>
      <label>Sexo<select name="sexo" required><option value="">Seleccione</option><option>Hembra</option><option>Macho</option></select></label>
      <label>Fecha de nacimiento<input type="date" name="fechaNacimiento" required></label>
      <button type="submit">Guardar animal</button>
    </form>
  </section>
  <section class="panel"><h2>Animales registrados</h2><div class="table-wrap"><table>
    <thead><tr><th>ID</th><th>Identificación</th><th>Raza</th><th>Sexo</th><th>Nacimiento</th><th>Acciones</th></tr></thead>
    <tbody>
    <% if (animales != null && !animales.isEmpty()) { for (Animal animal : animales) { %>
      <tr><td><%= animal.getId() %></td><td><%= animal.getIdentificacion() %></td><td><%= animal.getRaza() %></td><td><%= animal.getSexo() %></td><td><%= animal.getFechaNacimiento() %></td>
      <td class="actions"><form method="post" action="<%= request.getContextPath() %>/animales" style="display:inline-grid;grid-template-columns:repeat(4,auto);gap:4px">
        <input type="hidden" name="accion" value="actualizar"><input type="hidden" name="id" value="<%= animal.getId() %>">
        <input name="identificacion" value="<%= animal.getIdentificacion() %>" aria-label="Identificación" required>
        <input name="raza" value="<%= animal.getRaza() %>" aria-label="Raza" required>
        <select name="sexo"><option <%= "Hembra".equals(animal.getSexo()) ? "selected" : "" %>>Hembra</option><option <%= "Macho".equals(animal.getSexo()) ? "selected" : "" %>>Macho</option></select>
        <input type="date" name="fechaNacimiento" value="<%= animal.getFechaNacimiento() %>" required><button>Actualizar</button>
      </form> <a class="link" href="<%= request.getContextPath() %>/animales?accion=eliminar&id=<%= animal.getId() %>" onclick="return confirm('¿Eliminar este registro?')">Eliminar</a></td></tr>
    <% } } else { %><tr><td colspan="6">Todavía no hay animales registrados.</td></tr><% } %>
    </tbody></table></div></section>
</main></body></html>
