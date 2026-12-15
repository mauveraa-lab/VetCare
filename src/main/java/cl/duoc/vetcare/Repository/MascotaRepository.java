package cl.duoc.vetcare.Repository;

import cl.duoc.vetcare.dao.MascotaDAO;
import cl.duoc.vetcare.dao.PersistenciaException;
import cl.duoc.vetcare.model.Mascota;


import java.util.List;

public class MascotaRepository {

    private final MascotaDAO dao;

    public MascotaRepository (MascotaDAO dao) {
        this.dao = dao;
    }

    public List<Mascota> listarTodas() throws PersistenciaException{
        return dao.obtenerTodos();
    }

    public void guardar(Mascota mascota) throws PersistenciaException{
        if (mascota.getId() <= 0) {
            dao.insertar(mascota);
        }else{
            dao.actualizar(mascota);
            }

    }

    public void eliminar(int id) throws PersistenciaException{
        dao.eliminar(id);
    }
}
