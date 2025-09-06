-- Ver registros de l atabla registros
SELECT * FROM registros r ;

-- Elimina la función si existe para evitar conflictos
DROP FUNCTION IF EXISTS public.listarpersonas();

-- Función que retorna todos los registros de la tabla 'registros'
CREATE OR REPLACE FUNCTION public.listarpersonas()
 RETURNS TABLE(id integer, usuario character varying, contrasena character varying)
 LANGUAGE plpgsql
AS $function$
BEGIN
    -- La sentencia RETURN QUERY debe terminar con un punto y coma
RETURN QUERY SELECT
        r.id,
        r.usuario,
        r.contrasena
    FROM
        registros AS r;
END;
$function$;

-- Procedimiento almacenado para insertar registros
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


--Llamar a la función para insertar registros:
CALL insertarpersonas(4, 'leidy', '5678')

