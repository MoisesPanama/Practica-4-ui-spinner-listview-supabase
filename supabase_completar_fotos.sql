-- Completa la foto (y datos) de los 22 alumnos existentes, emparejando por correo.
-- No duplica filas. Ejecutar en Supabase -> SQL Editor -> Run.
WITH datos (id_origen, created_at, foto, nombres, correo, paralelo, telefono) AS (
VALUES
  (117, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2024/12/06/foto_202412615510.jpg', 'ALAVA ALVARADO JEAN PIERRE', 'jalavaa@uteq.edu.ec', 'A', '0959200585'),
  (118, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2023/05/18/foto_2023518184032.jpg', 'ARANA MORA ANTHONY JEREMMY', 'aaranam5@uteq.edu.ec', 'A', '0963174474'),
  (119, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2023/11/21/foto_20231121151510.jpg', 'ARCALLE GREFA DARWIN ORLANDO', 'darcalleg@uteq.edu.ec', 'A', '0969966282'),
  (120, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2023/05/18/foto_2023518163241.jpg', 'BARRETO ROSADO HEIDER DOMINICK', 'hbarretor@uteq.edu.ec', 'A', '0960162375'),
  (121, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2023/10/27/foto_20231027172624.jpg', 'BELTRAN MONTIEL FRED ADRIAN', 'fbeltranm@uteq.edu.ec', 'A', '0959421520'),
  (122, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2026/10/20/foto_20261020164414.png', 'BONE ARROYO NIURCA SCARLETH', 'nbonea@uteq.edu.ec', 'A', '0984078132'),
  (123, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2025/09/03/foto_202593162946.jpg', 'CAJAS IBARRA IRVIN MARCELO', 'icajasi@uteq.edu.ec', 'A', '0983692160'),
  (124, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2025/09/27/foto_202592712137.jpg', 'CARVAJAL LOOR JOHAN STALIN', 'jcarvajall@uteq.edu.ec', 'A', '0963353030'),
  (125, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2024/06/24/foto_202462421317.jpg', 'CASTRO ESPINOZA KEVIN MOISES', 'kcastroe2@uteq.edu.ec', 'A', '0989992052'),
  (126, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2023/05/18/foto_202351817551.jpg', 'CELLERI BENITEZ ANTHONY DANIEL', 'acellerib@uteq.edu.ec', 'A', '0991925815'),
  (127, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2025/07/13/foto_2025713221651.jpg', 'CRUZ PEREZ JUSTYN KEITH', 'jcruzp@uteq.edu.ec', 'A', '0967118660'),
  (128, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2023/12/11/foto_20231211122155.jpg', 'ESCUDERO PLAZA MARIA DEL ROSARIO', 'mescuderop@uteq.edu.ec', 'A', '0959401871'),
  (129, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2023/05/17/foto_2023517125535.jpg', 'FIGUEROA MORALES BRYAN JAVIER', 'bfigueroam@uteq.edu.ec', 'A', '0960844227'),
  (130, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2023/05/17/foto_2023517154311.jpg', 'GARCIA SALTOS DIEGO FERNANDO', 'dgarcias2@uteq.edu.ec', 'A', '0990829976'),
  (131, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2023/11/22/foto_20231122182733.jpg', 'LOOR MEDRANDA MARLON TAYLOR', 'mloorm14@uteq.edu.ec', 'A', '0999305128'),
  (132, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2024/06/24/foto_2024624205944.jpg', 'MARISCAL CABRERA JAIME JOSUE', 'jmariscalc@uteq.edu.ec', 'A', '0990295226'),
  (133, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2026/07/30/foto_2026730202819.jpg', 'NINASUNTA RODRIGUEZ DANNA NICOLE', 'dninasuntar@uteq.edu.ec', 'A', '0979044093'),
  (134, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2023/11/01/foto_2023111205931.jpg', 'PALLO PINTO DANIEL ALEJANDRO', 'dpallop@uteq.edu.ec', 'A', '0967633661'),
  (135, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2023/10/29/foto_20231029203352.jpg', 'PANAMA MURILLO MOISES ANTONIO', 'mpanamam@uteq.edu.ec', 'A', '0993301665'),
  (136, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2023/10/30/foto_2023103018532.jpg', 'TAIPE MORA ZAIDA MELISSA', 'ztaipem@uteq.edu.ec', 'A', '0939715543'),
  (137, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2026/03/23/foto_2026323143449.jpeg', 'TEJADA BAJAÑA LUIS ALEJANDRO', 'ltejadab@uteq.edu.ec', 'A', '0939798250'),
  (138, '2026-11-25 16:17:17.61226+00', 'https://sga.uteq.edu.ec/media/fotos/2024/06/24/foto_2024624153731.jpg', 'VELEZ LOPEZ RICARDO ELIAS', 'rvelezl3@uteq.edu.ec', 'A', '0980772843')
),
actualizados AS (
  UPDATE public.alumnos a
  SET foto     = d.foto,
      nombres  = d.nombres,
      paralelo = d.paralelo,
      telefono = d.telefono
  FROM datos d
  WHERE a.correo = d.correo
  RETURNING a.correo
)
INSERT INTO public.alumnos (nombres, correo, telefono, paralelo, foto)
SELECT d.nombres, d.correo, d.telefono, d.paralelo, d.foto
FROM datos d
WHERE NOT EXISTS (SELECT 1 FROM public.alumnos a WHERE a.correo = d.correo);

SELECT COUNT(*) AS alumnos, COUNT(foto) AS con_foto FROM public.alumnos;  -- esperado: 22 | 22
