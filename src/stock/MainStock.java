package stock;

import java.util.List;

public class MainStock {
    public static void main(String[] args) {

        Inventario inventario = new Inventario();

        // 1. Crear al menos cinco productos y agregarlos al inventario.
        Producto p1 = new Producto("P001", "Arroz", 900, 50, CategoriaProducto.ALIMENTOS);
        Producto p2 = new Producto("P002", "Televisor", 250000, 10, CategoriaProducto.ELECTRONICA);
        Producto p3 = new Producto("P003", "Remera", 5000, 30, CategoriaProducto.ROPA);
        Producto p4 = new Producto("P004", "Sillón", 150000, 5, CategoriaProducto.HOGAR);
        Producto p5 = new Producto("P005", "Galletitas", 1200, 80, CategoriaProducto.ALIMENTOS);

        inventario.agregarProducto(p1);
        inventario.agregarProducto(p2);
        inventario.agregarProducto(p3);
        inventario.agregarProducto(p4);
        inventario.agregarProducto(p5);

        // 2. Listar todos los productos
        System.out.println("=== LISTA DE PRODUCTOS ===");
        inventario.listarProductos();

        // 3. Buscar un producto por ID y mostrar su info
        System.out.println("=== BUSCAR PRODUCTO POR ID (P003) ===");
        Producto buscado = inventario.buscarProductoPorId("P003");
        if (buscado != null) {
            buscado.mostrarInfo();
        } else {
            System.out.println("No se encontró el producto.");
        }

        // 4. Filtrar por categoría
        System.out.println("=== PRODUCTOS DE CATEGORÍA ALIMENTOS ===");
        List<Producto> alimentos = inventario.filtrarPorCategoria(CategoriaProducto.ALIMENTOS);
        for (Producto p : alimentos) {
            p.mostrarInfo();
            System.out.println("------------------------");
        }

        // 5. Eliminar un producto por ID y listar
        System.out.println("=== ELIMINAR PRODUCTO P002 Y LISTAR RESTANTES ===");
        boolean eliminado = inventario.eliminarProducto("P002");
        System.out.println("Eliminado: " + eliminado);
        inventario.listarProductos();

        // 6. Actualizar stock de un producto
        System.out.println("=== ACTUALIZAR STOCK DE P001 A 100 ===");
        boolean actualizado = inventario.actualizarStock("P001", 100);
        System.out.println("Actualizado: " + actualizado);
        inventario.listarProductos();

        // 7. Mostrar total de stock disponible
        System.out.println("=== TOTAL DE STOCK DISPONIBLE ===");
        System.out.println("Total: " + inventario.obtenerTotalStock());

        // 8. Producto con mayor stock
        System.out.println("=== PRODUCTO CON MAYOR STOCK ===");
        Producto mayorStock = inventario.obtenerProductoConMayorStock();
        if (mayorStock != null) {
            mayorStock.mostrarInfo();
        }

        // 9. Filtrar productos con precio entre $1000 y $3000
        System.out.println("=== PRODUCTOS CON PRECIO ENTRE 1000 Y 3000 ===");
        List<Producto> rangoPrecio = inventario.filtrarProductosPorPrecio(1000, 3000);
        for (Producto p : rangoPrecio) {
            p.mostrarInfo();
            System.out.println("------------------------");
        }

        // 10. Mostrar categorías disponibles con sus descripciones
        System.out.println("=== CATEGORÍAS DISPONIBLES ===");
        inventario.mostrarCategoriasDisponibles();
    }
}
