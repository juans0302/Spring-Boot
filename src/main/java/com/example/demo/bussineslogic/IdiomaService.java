package com.example.demo.bussineslogic;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class IdiomaService {

    public String mensaje(String lang, String clave) {
        Map<String, String> es = new HashMap<>();
        es.put("save_success", "Guardado correctamente");
        es.put("save_error", "Error al guardar");
        es.put("update_success", "Actualizado correctamente");
        es.put("update_error", "Error al actualizar");
        es.put("delete_success", "Eliminado correctamente");
        es.put("delete_error", "Error al eliminar");
        es.put("required_name", "El nombre es obligatorio");
        es.put("required_address", "La dirección es obligatoria");
        es.put("required_phone", "El teléfono es obligatorio");
        es.put("required_email", "El email es obligatorio");

        Map<String, String> en = new HashMap<>();
        en.put("save_success", "Saved successfully");
        en.put("save_error", "Error saving");
        en.put("update_success", "Updated successfully");
        en.put("update_error", "Error updating");
        en.put("delete_success", "Deleted successfully");
        en.put("delete_error", "Error deleting");
        en.put("required_name", "Name is required");
        en.put("required_address", "Address is required");
        en.put("required_phone", "Phone is required");
        en.put("required_email", "Email is required");

        Map<String, String> pt = new HashMap<>();
        pt.put("save_success", "Salvo com sucesso");
        pt.put("save_error", "Erro ao salvar");
        pt.put("update_success", "Atualizado com sucesso");
        pt.put("update_error", "Erro ao atualizar");
        pt.put("delete_success", "Excluído com sucesso");
        pt.put("delete_error", "Erro ao excluir");
        pt.put("required_name", "O nome é obrigatório");
        pt.put("required_address", "A direção é obrigatória");
        pt.put("required_phone", "O telefone é obrigatório");
        pt.put("required_email", "O e-mail é obrigatório");

        if ("en".equalsIgnoreCase(lang)) {
            return en.getOrDefault(clave, clave);
        } else if ("pt".equalsIgnoreCase(lang)) {
            return pt.getOrDefault(clave, clave);
        }

        return es.getOrDefault(clave, clave);
    }
}