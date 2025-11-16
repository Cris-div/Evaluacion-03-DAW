package pe.edu.tecsup.lab03.saborgourmet.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import pe.edu.tecsup.lab03.saborgourmet.entity.Bitacora;
import pe.edu.tecsup.lab03.saborgourmet.entity.Usuario;
import pe.edu.tecsup.lab03.saborgourmet.repository.BitacoraRepository;
import pe.edu.tecsup.lab03.saborgourmet.repository.UsuarioRepository;

import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.util.Optional;

@Aspect
@Component
public class AuditoriaAspect {

    private final BitacoraRepository bitacoraRepo;
    private final UsuarioRepository usuarioRepo;

    public AuditoriaAspect(BitacoraRepository bitacoraRepo, UsuarioRepository usuarioRepo) {
        this.bitacoraRepo = bitacoraRepo;
        this.usuarioRepo = usuarioRepo;
    }

    // ----- CREAR -----
    @AfterReturning(
            pointcut = "execution(* pe.edu.tecsup.lab03.saborgourmet.controller.*.crear*(..))",
            returning = "result")
    public void afterCreate(JoinPoint jp, Object result) {
        save("CREAR", jp, result);
    }

    // ----- ACTUALIZAR -----
    @AfterReturning(
            pointcut = "execution(* pe.edu.tecsup.lab03.saborgourmet.controller.*.actualizar*(..))",
            returning = "result")
    public void afterUpdate(JoinPoint jp, Object result) {
        save("ACTUALIZAR", jp, result);
    }

    // ----- ELIMINAR -----
    @After("execution(* pe.edu.tecsup.lab03.saborgourmet.controller.*.eliminar*(..))")
    public void afterDelete(JoinPoint jp) {
        save("ELIMINAR", jp, null);
    }

    // =========================================
    // MÉTODO PRINCIPAL PARA GUARDAR BITÁCORA
    // =========================================
    private void save(String accion, JoinPoint jp, Object result) {
        try {
            Bitacora b = new Bitacora();

            // ----- OBTENER ID DEL USUARIO LOGUEADO -----
            Long idUsuario = obtenerIdUsuarioActual();
            b.setIdUsuario(idUsuario);

            // ----- ENTIDAD (nombre del controlador) -----
            String entidad = jp.getSignature()
                    .getDeclaringType()
                    .getSimpleName()
                    .replace("Controller", "");

            b.setEntidad(entidad);
            b.setAccion(accion);

            // ----- EXTRAER ID DE LA ENTIDAD RESULTANTE -----
            if (result != null) {
                try {
                    String getterName = "getId" + entidad;
                    Method getter = result.getClass().getMethod(getterName);
                    Object idEntidad = getter.invoke(result);

                    if (idEntidad != null) {
                        b.setEntidadId(Long.valueOf(idEntidad.toString()));
                    }

                } catch (Exception ignored) {}
            }

            // ----- FECHA Y HORA -----
            b.setFechaHora(LocalDateTime.now());

            // ----- GUARDAR BITÁCORA -----
            bitacoraRepo.save(b);

        } catch (Exception e) {
            System.out.println("Error en bitácora: " + e.getMessage());
        }
    }

    // =========================================
    // OBTENER EL ID DEL USUARIO LOGUEADO
    // =========================================
    private Long obtenerIdUsuarioActual() {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();

            if (auth == null || !auth.isAuthenticated()) {
                return null;
            }

            String username = auth.getName();

            Optional<Usuario> opt = usuarioRepo.findByUsername(username);

            return opt.map(Usuario::getIdUsuario).orElse(null);

        } catch (Exception e) {
            return null;
        }
    }
}
