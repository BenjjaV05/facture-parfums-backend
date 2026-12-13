package com.GestionSNKR.SnearksSource; // Ajusta el paquete si lo moviste a config

import com.GestionSNKR.SnearksSource.model.Blogs;
import com.GestionSNKR.SnearksSource.model.Boleta;
import com.GestionSNKR.SnearksSource.model.Categoria;
import com.GestionSNKR.SnearksSource.model.Cliente;
import com.GestionSNKR.SnearksSource.model.ItemCarrito;
import com.GestionSNKR.SnearksSource.model.Producto;
import com.GestionSNKR.SnearksSource.model.TipoCategoria;
import com.GestionSNKR.SnearksSource.repository.BlogsRepository;
import com.GestionSNKR.SnearksSource.repository.BoletaRepository;
import com.GestionSNKR.SnearksSource.repository.CategoriaRepository;
import com.GestionSNKR.SnearksSource.repository.ClienteRepository;
import com.GestionSNKR.SnearksSource.repository.ProductoRepository;
import com.GestionSNKR.SnearksSource.repository.TipoCategoriaRepository;
import com.GestionSNKR.SnearksSource.service.BoletaService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Configuration
public class ConfiguracionInicial {

    private static Map<String, Integer> inventarioPerfume(String presentacion, int stock) {
        return Map.of(presentacion, stock);
    }

    @Bean
    CommandLineRunner iniciarBaseDeDatos(ProductoRepository productoRepository,
                                        BlogsRepository blogsRepository,
                                        ClienteRepository clienteRepository,
                                        CategoriaRepository categoriaRepository,
                                        TipoCategoriaRepository tipoCategoriaRepository,
                                        BoletaRepository boletaRepository) {
        return args -> {

            if (clienteRepository.count() == 0) {
                System.out.println("Creando usuario por defecto...");
                Cliente clienteDemo = new Cliente();
                clienteDemo.setNombreCompleto("Sebastián");
                clienteDemo.setEmail("minipokersbdos@gmail.com");
                clienteDemo.setContrasena("minipoker");
                clienteDemo.setRol("CLIENTE");
                clienteDemo.setNumero("912345678");
                clienteDemo.setDireccion("Calle Falsa 123");
                clienteDemo.setRegion("Metropolitana");
                clienteDemo.setComuna("Providencia");
                clienteRepository.save(clienteDemo);
                System.out.println("Usuario por defecto creado con éxito.");
            }

            if (boletaRepository.count() == 0) {
                System.out.println("Creando boletas de ejemplo para el dashboard...");
                Cliente clienteDemo = clienteRepository.findAll().stream().findFirst().orElse(null);
                if (clienteDemo != null) {
                    List<Boleta> boletasDemo = List.of(
                            crearBoletaDemo(clienteDemo, "2026-10-01T10:30:00", "Efectivo", "Calle Falsa 123, Providencia", List.of(
                                    new ItemCarrito(1L, 1L, "Lattafa Asad", 1, 39990.0, "100 ml"),
                                    new ItemCarrito(2L, 2L, "Lattafa Khamrah", 1, 44990.0, "100 ml")
                            )),
                            crearBoletaDemo(clienteDemo, "2026-10-05T16:45:00", "Tarjeta", "Av. Siempre Viva 742, Santiago", List.of(
                                    new ItemCarrito(3L, 3L, "Dior Sauvage Eau de Parfum", 2, 119990.0, "100 ml"),
                                    new ItemCarrito(4L, 4L, "Bleu de Chanel Eau de Parfum", 1, 139990.0, "100 ml")
                            )),
                            crearBoletaDemo(clienteDemo, "2026-10-09T12:15:00", "WebPay", "Pasaje Los Pinos 55, Las Condes", List.of(
                                    new ItemCarrito(5L, 5L, "Baccarat Rouge 540", 1, 329990.0, "70 ml"),
                                    new ItemCarrito(6L, 6L, "Creed Aventus", 1, 299990.0, "100 ml")
                            ))
                    );
                    boletaRepository.saveAll(boletasDemo);
                    System.out.println("Boletas de ejemplo creadas con éxito.");
                }
            }

            // ==========================================
            // PRECARGA DE PERFUMES
            // ==========================================
            if (productoRepository.count() == 0) {
                System.out.println("Iniciando la precarga de perfumes en la base de datos H2...");

                List<Producto> perfumes = List.of(
                        new Producto(null, 19990, "Lattafa Asad", "Eau de parfum masculino de 100 ml. Abre con pimienta negra y piña; evoluciona hacia tabaco, café y pachulí, y deja un fondo cálido de vainilla, ámbar y maderas.", "https://comprarenchile.cl/cdn/shop/products/Lattafa-Asad-perfume.png?v=1667846953&width=700", "Árabe", inventarioPerfume("100 ml", 12)),
                        new Producto(null, 24990, "Nitro Red", "Es una fragancia de la familia olfativa aromática frutal, lanzada en 2020 y diseñada para hombres que buscan un aroma fresco, jugoso y lleno de energía. Con una combinación equilibrada de notas frutales, herbales y amaderadas, esta esencia captura la esencia de la masculinidad moderna. ", "https://comprarenchile.cl/cdn/shop/files/Dumont-Paris-Nitro-Red-Pour-Homme.png?v=1760532153&width=500", "Árabe", inventarioPerfume("100 ml", 10)),
                        new Producto(null, 32990, "Hawas Malibu", "Rasasi Hawas Malibu EDP es una fragancia vibrante, tropical y moderna que combina notas cítricas jugosas con un corazón aromático elegante y una base cálida y envolvente. Diseñada para quienes buscan un aroma fresco y atractivo con presencia sofisticada, ofrece una estela dinámica ideal para climas cálidos o uso diario con energía veraniega.", "https://comprarenchile.cl/cdn/shop/files/Rasasi_Hawas_Malibu_1.jpg?v=1771614726&width=500", "Árabe", inventarioPerfume("100 ml", 9)),
                        new Producto(null, 59990, "Al Haramain Amber Oud Gold Edition", "Amber Oud Gold Edition de Al Haramain es una fragancia intensa, rica y lujosa que es perfecta para ocasiones especiales y momentos en los que se quiere destacar. La combinación única de notas cítricas, florales, especiadas y amaderadas crean una experiencia olfativa fascinante y duradera que seguramente dejará una impresión duradera.", "https://comprarenchile.cl/cdn/shop/products/Perfume-Al-Haramain-Amber-Oud-Gold-Edition.png?v=1678829633&width=700", "Árabe", inventarioPerfume("100 ml", 11)),
                        new Producto(null, 119990, "ARMANI STRONGER WITH YOU INTENSELY", "Giorgio Armani Stronger With You Intensely EDP 100 ML (H) es una fragancia masculina oriental fougère con matices gourmand, ideal para quienes buscan un aroma cálido, dulce y seductor. Abre con pimienta rosa, enebro y violeta, seguido de un corazón de toffee, canela, lavanda y salvia. La vainilla, el ámbar, el haba tonka y la gamuza aportan un fondo suave y envolvente. ", "https://comprarenchile.cl/cdn/shop/files/Giorgio-Armani-Stronger-With-You-Intensely-EDP-2.jpg?v=1792424978&width=600", "Diseñador", inventarioPerfume("100 ml", 8)),
                        new Producto(null, 69990, "Versace Eros Flame", "Soberbia fragancia de Versace, tiene una salida espectacular de pimienta con mandarina uff adictiva, esto dura aproximadamente una hora , después se vuelve más cremosa por la vainilla.", "https://comprarenchile.cl/cdn/shop/products/versace-eros-flame-chile-oferta.jpg?v=1671185924&width=700", "Diseñador", inventarioPerfume("100 ml", 7)),
                        new Producto(null, 222990, "Christian Dior Sauvage", "Es un perfume bueno, elegante y a la vez informal, se percibe como chispeante un poco picante y atalcada, de inicio es agresiva y fuerte pero evolucióna a una fragancia mentolada y varonil. ", "https://comprarenchile.cl/cdn/shop/products/DIOR-SAUVAGE-200-ML-PERFUME.jpg?v=1671186042&width=700", "Diseñador", inventarioPerfume("100 ml", 6)),
                        new Producto(null, 144990, "Prada Ocean Luna Rossa", "Prada Ocean Luna Rossa EDT 150 ML es una fragancia masculina de estilo fougère aromático, ideal para quienes buscan un aroma fresco, limpio y elegante. La bergamota abre la composición con un toque de pimienta rosa. En el corazón, la lavanda y el iris se combinan con el azafrán, mientras que el vetiver, el pachulí y los almizcles aportan profundidad al fondo.", "https://comprarenchile.cl/cdn/shop/files/Prada-Ocean-Luna-Rossa-EDT-150.jpg?v=1796675570&width=600", "Diseñador", inventarioPerfume("100 ml", 7)),
                        new Producto(null, 149990, "Mancera Cedrat Boise ", "Mancera Cedrat Boise EDP 120 ml es una fragancia unisex elegante y versátil que combina notas cítricas vibrantes con un corazón frutal y un fondo amaderado sofisticado. Ideal para quienes buscan un aroma moderno, fresco y con excelente proyección.", "https://silkperfumes.cl/cdn/shop/files/mancera-cedrat-boise-edp-120ml-Silk-Perfumes.png?v=1774447001&width=1125", "Nicho", inventarioPerfume("70 ml", 4)),
                        new Producto(null, 269990, "Kilian Good Girl Gone Bad", "Kilian Good Girl Gone Bad EDP 50 ml es una fragancia femenina floral intensa y envolvente, que combina flores blancas luminosas con matices afrutados para crear un aroma seductor y elegante. Ideal para destacar tanto de día como de noche.", "https://silkperfumes.cl/cdn/shop/files/kilian-good-girl-gone-bad-edp-50-ml-silk-perfumes.png?v=1763404287&width=1125", "Nicho", inventarioPerfume("100 ml", 3)),
                        new Producto(null, 269990, "Xerjoff Erba Pura", "Eau de parfum unisex de 100 ml. Una salida cítrica y frutal se funde con un corazón mediterráneo y un fondo persistente de almizcle blanco, ámbar y vainilla.", "https://silkperfumes.cl/cdn/shop/files/xerjoff-erba-pura-edp-100ml-silk-perfumes.png?v=1763141270&width=1125", "Nicho", inventarioPerfume("100 ml", 4)),
                        new Producto(null, 119990, "Tom Ford Black Orchid", "Tom Ford Black Orchid EDP 50 ml es una fragancia intensa y lujosa que abre con acordes oscuros y especiados, avanza hacia un corazón floral profundo y termina en un fondo sensual de chocolate y pachuli que define su carácter misterioso.", "https://silkperfumes.cl/cdn/shop/products/tom-ford-black-orchid-edp-50ml-Silk-Perfumes.jpg?v=1763219019&width=800", "Nicho", inventarioPerfume("120 ml", 5))
                );

                for (Producto producto : perfumes) {
                    String nombreTipo = producto.getTipoCategoriaNombre();
                    if (nombreTipo != null && !nombreTipo.isBlank()) {
                        String imagenCategoria = switch (nombreTipo) {
                            case "Árabe" -> "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRUWqHWg_1EvAFmY8Ez1S9TG91lhADjpcWndUJQObMEYK7qu-jbM5NGqRoW&s=10";
                            case "Diseñador" -> "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcR5bUekX7s--nPwyHHAv6ca2gbx8bxBLUgIgLUyUYvehS7O22alJQ8qFFM&s=10";
                            case "Nicho" -> "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQMelr6jdA3HRLatdKk4yq5ndchywmv-jr519-ac76xfGU9_yYuUZa4F4A&s=10";
                            default -> "";
                        };
                        TipoCategoria tipoCategoria = tipoCategoriaRepository.findByNombreIgnoreCase(nombreTipo)
                                .orElseGet(() -> new TipoCategoria(nombreTipo, "Perfumes de categoría " + nombreTipo, imagenCategoria));
                        tipoCategoria.setDescripcion("Perfumes de categoría " + nombreTipo);
                        tipoCategoria.setImagen(imagenCategoria);
                        tipoCategoria = tipoCategoriaRepository.save(tipoCategoria);
                        producto.setTipoCategoria(tipoCategoria);

                        Categoria categoria = categoriaRepository.findByNombreIgnoreCase(nombreTipo)
                                .orElseGet(() -> categoriaRepository.save(new Categoria()));
                        categoria.setNombre(nombreTipo);
                        categoria.setDescripcionCategoria("Perfumes " + nombreTipo.toLowerCase() + " seleccionados para la colección.");
                        categoria.setImagenCategoria(imagenCategoria);
                        categoriaRepository.save(categoria);
                        producto.setCategoria(categoria);
                    }
                }

                productoRepository.saveAll(perfumes);
                System.out.println("¡Perfumes precargados con éxito!");
            }




            // ==========================================
            // PRECARGA DE BLOGS
            // ==========================================
            if (blogsRepository.count() == 0) {
                System.out.println("Iniciando la precarga de próximos perfumes en la base de datos H2...");

                List<Blogs> posts = List.of(
                        new Blogs(null,
                                "Próximamente: Lattafa Nebras",
                                "Vainilla, cacao y frutos rojos en una novedad árabe.",
                                "Lattafa Nebras llegará próximamente con una combinación gourmand de frutos rojos, cacao y vainilla. Su perfil dulce se equilibra con notas de ámbar y almizcle. Presentación de 100 ml, sujeta a disponibilidad al momento del lanzamiento.",
                                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQGtc6XUfB9OospjofHgjfwgV2lxRp_F2w3nqlo6rhdAA&s=10"),

                        new Blogs(null,
                                "Próximamente: Prada Paradoxe",
                                "Un perfil floral blanco con notas cítricas y ámbar.",
                                "En camino: Prada Paradoxe, una fragancia femenina que combina neroli y flores blancas con matices cítricos y un fondo de ámbar y almizcle. Una composición luminosa que pronto se sumará a nuestra selección de perfumes de diseñador.",
                                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRDL2dnJVORGkl-a3Vu0ZL5y5iPuoX7j44yEyPTLWQ2Aw&s=10"),

                        new Blogs(null,
                                "Próximamente: Nishane Hacivat",
                                "Piña, cítricos y musgo en una fragancia de nicho.",
                                "Estamos preparando la llegada de Hacivat de Nishane, una fragancia de nicho unisex con salida de piña, bergamota y pomelo, un corazón amaderado y un fondo elegante de musgo de roble y pachulí.",
                                "https://encrypted-tbn3.gstatic.com/shopping?q=tbn:ANd9GcQyEAl0mv5ctYvRixYbk19FUwQLg5nmsWLhXqCmVmxrZfjZK73O8l37kbit6QzzwGnkUmovNQWObX8l6m5pdVuI797KwcwZRThMZFRwSqYiG4O-Lgm0QminbbibK_FBkCIIcpkQBQ&usqp=CAc"),

                        new Blogs(null,
                                "Próximamente: Armaf Club de Nuit Intense Man",
                                "Cítricos intensos y maderas ahumadas de inspiración árabe.",
                                "Muy pronto llegará Club de Nuit Intense Man de Armaf. Limón, piña y grosella negra abren una composición que evoluciona hacia abedul, jazmín y rosa, con una base de almizcle, pachulí y maderas.",
                                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSRWsEMoQLNNII04120W-_OfNUd3CH4TV7nTb7D1mnkaQ&s=10"),

                        new Blogs(null,
                                "Próximamente: Tom Ford Oud Wood",
                                "Oud, sándalo y especias en una propuesta amaderada.",
                                "Tom Ford Oud Wood se acerca a nuestra selección de diseñador. Esta fragancia unisex reúne oud, sándalo y palo de rosa con cardamomo, vetiver y haba tonka para una estela cálida y sofisticada.",
                                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcStJL8iIrUxo8q4Sn75SYmIFgNkmHW9t1Qykftf1CzQ5w&s=10"),

                        new Blogs(null,
                                "Próximamente: Parfums de Marly Layton",
                                "Manzana, lavanda y vainilla en una fragancia de nicho.",
                                "Layton de Parfums de Marly será una de nuestras próximas novedades de nicho. Manzana y bergamota se mezclan con lavanda, geranio y violeta; la vainilla, el sándalo y la pimienta aportan un fondo envolvente.",
                                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTFM8u0opOOgMU57M9_RaSGvpPs-JWUAWQ5lG3faV_R1g&s=10")
                );

                blogsRepository.saveAll(posts);
                System.out.println("¡Próximos perfumes precargados con éxito!");
            }
        };
    }

    private Boleta crearBoletaDemo(Cliente cliente, String fechaIso, String metodoPago, String direccion, List<ItemCarrito> items) {
        Boleta boleta = new Boleta();
        boleta.setCliente(cliente);
        boleta.setItems(items);
        boleta.setMetodoPago(metodoPago);
        boleta.setDireccion(direccion);
        boleta.setFecha(LocalDateTime.parse(fechaIso));
        boleta.setEstado("CREADA");
        boleta.setImpuestos(0.0);
        boleta.calcularTotal();
        return boleta;
    }

    @Bean
    CommandLineRunner enviarBoletaAlIniciar(BoletaService boletaService) {
        return args -> {
            System.out.println("Enviando boleta de prueba al iniciar...");
            boletaService.enviarBoletaDePrueba(1L);
        };
    }

}