-- ========================================
-- Script 4: Ver todos los registros de la tabla
-- Tabla: registros
-- ========================================
SELECT * FROM registros r ;


-- ========================================
-- Script 5: Crear la función para listar personas
-- Función: public.listarpersonas()
-- ========================================
DROP FUNCTION IF EXISTS public.listarpersonas();
CREATE OR REPLACE FUNCTION public.listarpersonas()
 RETURNS TABLE(id integer, usuario character varying, contrasena character varying)
 LANGUAGE plpgsql
AS $function$
BEGIN

RETURN QUERY SELECT
        r.id,
        r.usuario,
        r.contrasena
    FROM
        registros AS r;
END;
$function$;


-- ========================================
-- Script 6: Crear el procedimiento para insertar personas
-- Procedimiento: public.insertarPersonas(...)
-- ========================================
CREATE OR REPLACE PROCEDURE public.insertarPersonas(
	p_id integer,
	p_usuario character varying,
	p_contrasena character varying)
AS $$
BEGIN
INSERT INTO registros (id, usuario, contrasena)
VALUES (p_id, p_usuario, p_contrasena);
END;
$$ LANGUAGE plpgsql;


-- ========================================
-- Script 7: Llamar al procedimiento de inserción
-- Procedimiento: public.insertarPersonas(...)
-- ========================================
CALL insertarpersonas(4, 'leidy', '5678')

