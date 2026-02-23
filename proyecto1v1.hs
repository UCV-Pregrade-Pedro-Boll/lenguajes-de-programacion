--Proyecto v1.0 Lenguajes de Programacion
--Pedro Luis Boll Lugo CI:20173376 Seccion C1
--Maria Eugenia Pulido Blanco CI: Seccion C3

--map_of_enemy
--recibe una matriz con las coordenadas y el rango de cada enemigo
--retorna una matriz con los datos de quienes estan en ccrango de cada uno
--map_of_enemy:: Ord a => [[a]] -> [[a]]
map_of_enemy [[]] = [[]]
map_of_enemy x = mapa_enemigo x x [[]]

--mapa_enemigo 
--recibe la matriz de coordenadas y rango de los enemigos dos veces
--retorna el resultado de conocer quienes estan en rango de cada enemigo
--mapa_enemigo:: Ord a => [[a]] -> [[a]] -> [[a]] -> [[a]]
mapa_enemigo  [] _ z = z
mapa_enemigo (x:xs) y z = [generar_lista_enemigos x y []]++mapa_enemigo xs y z

--generar_lista_enemigos
--generar_lista_enemigos::[a] -> [[a]] -> [a] -> [a]
generar_lista_enemigos _ []  l = l
generar_lista_enemigos x (y:ys) l = [separar_datos x y]++generar_lista_enemigos x ys l

--separar_datos
--separar_datos::[a]->[a]->Int
separar_datos (x1:y1:r:_) (x2:y2:_) = en_rango (distancia x1 y1 x2 y2) r

--distancia
--recibe las coordenadas de dos enemigos
--retorna la distancia entre los dos enemigos
--distancia::Int -> Int -> Int -> Int -> Float
distancia x1 y1 x2 y2 = sqrt(((x2-x1)^2)+((y2-y1)^2))

--en_rango
--recibe la distancia entre los enemigos
--retorna true si el enemigo esta en rango y false si es 0 o mayor
--que el rango de disparo del enemigo
--en_rango:: Float -> Int -> Int
en_rango dis rango | dis <= rango && dis > 0 =1
				   | otherwise = 0
	

--can_i_survive
--recibe la matriz con las coordenadas y el rango de cada enemigo
--retorna YES si se puede sobrevivir a la partida y No en caso contrario
--Usa la funcion camino_hamiltoniano para verificar si es posible
--can_i_survive:: Ord a => [[a]] -> String
can_i_survive x | camino_hamiltoniano(map_of_enemy x) == True = "YES"
				| otherwise = "NO"

--camino_hamiltoniano
--recibe la matriz resultante de aplicar map_of_enemy (grafo de enemigos)
--retorna true si existe un camino hamiltoniano entre todos los nodos
--y falso en caso que no exista un camino hamiltoniano entre todos los nodos
--camino_hamiltoniano:: Bool b => [[a]]->b
camino_hamiltoniano x = dirac x 

--dirac
--recibe una matriz de adyacencia que representa un grafo
--retorna true si existe un camino hamiltoniano segun el teorema de 
--dirac, falso en caso contrario
--dirac::[[Int]] -> Bool
dirac [[]] = True
dirac (x:xs) | sum x >= ((length (x:xs)) `div` 2) = True && dirac xs
			 | otherwise = False

--Ore
--recibe una matriz de adyacencia que representa un grafo
--retorna true si existe un camino hamiltoniano segun el teorema de 
--Ore, falso en caso contrario
--ore::[[Int]] -> Bool
--ore (x:xs) = 