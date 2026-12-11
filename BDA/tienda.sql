use mi_tienda;
insert into oficinas (OFICINA,CIUDAD,REGION,DIR,OBJETIVO,VENTAS)
values(11, "Valencia", "este", 106, 575000, 693000),
(12, "Alicante", "este", 104, 8000000, 693000),
(13, "Castellon", "este", 105, 350000, 693000),
(21, "Badajoz", "oeste", 108,725000, 693000);
insert into trabajadores(NUMEMP,NOMBRE,EDAD,OFICINA,TITULO,CONTRATO,JEFE,CUOTA,VENTAS)
values(101, "Antonio Viguer", 45, 12, "representante",20/10/86,104,300000,305000),
(102,"Alvaro Jaumes", 48, 12, "representante", 10/12/86,108,350000,474000),
(103,"juan Rovira", 29, 12, "representante", 01/03/87,104,275000,286000),
(104,"jose Gonzales",33,12,"dir ventas",19/05/87, 106,200000,143000);
insert into clientes (NUMCLIE,NOMBRE,NUMEMP,LIMITECREDITO)
values(2101,"luis garcia anton", 106, 65000),
(2102,"Alvaro Rodriguez", 101,65000),
(2103,"Jaine Llorens",105,50000),
(2105,"Antonio Canales",101,45000);