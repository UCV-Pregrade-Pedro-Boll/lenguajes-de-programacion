--Proyecto v1.0 Lenguajes de Programacion
--Pedro Luis Boll Lugo CI:20173376 Seccion C1
--Maria Eugenia Pulido Blanco CI:20289633 Seccion C3

--map_of_enemy
--recibe una matriz con las coordenadas y el rango de cada enemigo
--retorna una matriz con los datos de quienes estan en ccrango de cada uno
map_of_enemy:: [[Int]] -> [[Int]]
map_of_enemy [[]] = [[]]
map_of_enemy x = mapa_enemigo x x 

--mapa_enemigo 
--recibe la matriz de coordenadas y rango de los enemigos dos veces
--retorna el resultado de conocer quienes estan en rango de cada enemigo
mapa_enemigo:: [[Int]] -> [[Int]] -> [[Int]] 
mapa_enemigo  [] _  = []
mapa_enemigo (x:xs) y = [generar_lista_enemigos x y []]++mapa_enemigo xs y

--generar_lista_enemigos
generar_lista_enemigos::[Int] -> [[Int]] -> [Int] -> [Int]
generar_lista_enemigos _ []  l = l
generar_lista_enemigos x (y:ys) l = [separar_datos x y]++generar_lista_enemigos x ys l

--separar_datos
separar_datos::[Int]->[Int]->Int
separar_datos (x1:y1:r:_) (x2:y2:_) = en_rango (distancia x1 y1 x2 y2) r

--distancia
--recibe las coordenadas de dos enemigos
--retorna la distancia entre los dos enemigos
distancia::Int -> Int -> Int -> Int -> Float
distancia x1 y1 x2 y2 =sqrt(fromIntegral(((x2-x1)^2)+((y2-y1)^2)))

--en_rango
--recibe la distancia entre los enemigos
--retorna true si el enemigo esta en rango y false si es 0 o mayor
--que el rango de disparo del enemigo
en_rango:: Float -> Int -> Int
en_rango dis rango | ceiling(dis) <= rango && dis > 0 =1
				   | otherwise = 0
	

--can_i_survive
--recibe la matriz con las coordenadas y el rango de cada enemigo
--retorna YES si se puede sobrevivir a la partida y No en caso contrario
--Usa la funcion camino_hamiltoniano para verificar si es posible
i_can_survive:: [[Int]] -> String
i_can_survive x | camino_hamiltoniano(map_of_enemy x) == True = "YES"
				| otherwise = "NO"

--camino_hamiltoniano
--recibe la matriz resultante de aplicar map_of_enemy (grafo de enemigos)
--retorna true si existe un camino hamiltoniano entre todos los nodos
--y falso en caso que no exista un camino hamiltoniano entre todos los nodos
camino_hamiltoniano::[[Int]] -> Bool
camino_hamiltoniano x = dirac x x 0

--dirac
--recibe una matriz de adyacencia que representa un grafo
--retorna true si existe un camino hamiltoniano segun el teorema de 
--dirac, falso en caso contrario
dirac::[[Int]] -> [[Int]] -> Int -> Bool
dirac [] _ _ = True
dirac (x:xs) y i | ((sum x) + (elementoi y i)) >= ((length y) `div` 2) && ((dirac xs y (i+1)) == True) = True 
			     | otherwise = False		   		

--elemmentoi
--recibe una matriz de adyacencia posicion i de las columnas 
--retorna la suma de todos los valores de la columnas i
elementoi::[[Int]] -> Int -> Int
elementoi [] _ = 0 
elementoi (x:xs) i = (x!!i) + elementoi xs i



fun1_case1=(map_of_enemy [[1,1,3], [1,5,10] , [ 3,3,11] ,[5,5,3], [12,1,10],[1,2,1], [-4,12,16],[-3,-5,6]])==[[0,0,1,0,0,1,0,0],[1,0,1,1,0,1,1,0],[1,1,0,1,1,1,0,1],[0,0,1,0,0,0,0,0],[0,0,1,1,0,0,0,0],[1,0,0,0,0,0,0,0],[1,1,1,1,0,1,0,0],[0,0,0,0,0,0,0,0]]
fun2_case1=(i_can_survive [[1,1,3], [1,5,10] , [ 3,3,11] ,[5,5,3], [12,1,10],[1,2,1], [-4,12,16],[-3,-5,6]])=="NO"
fun1_case2=(map_of_enemy [[2,8,15],[-2,4,13],[5,-9,17],[-15,3,100],[-24,-50,320],[1,1,32],[2,4,21],[31,-10,95],[11,-3,15],[26,11,93]])==[[0,1,0,0,0,1,1,0,1,0],[1,0,0,0,0,1,1,0,0,0],[0,1,0,0,0,1,1,0,1,0],[1,1,1,0,1,1,1,1,1,1],[1,1,1,1,0,1,1,1,1,1],[1,1,1,1,0,0,1,1,1,1],[1,1,1,1,0,1,0,0,1,0],[1,1,1,1,1,1,1,0,1,1],[1,1,1,0,0,1,1,0,0,0],[1,1,1,1,1,1,1,1,1,0]]
fun2_case2=(i_can_survive [[2,8,15],[-2,4,13],[5,-9,17],[-15,3,100],[-24,-50,320],[1,1,3],[2,4,21],[31,-10,95],[11,-3,15],[26,11,93]])=="YES"
fun1_case3=(map_of_enemy [[83,69,80],[85,69,68],[69,80,65],[83,65,82],[76,69,78],[71,85,65],[74,69,83],[68,69,80],[82,79,71],[82,65,77],[65,67,73],[79,78,63]])==[[0,1,1,1,1,1,1,1,1,1,1,1],[1,0,1,1,1,1,1,1,1,1,1,1],[1,1,0,1,1,1,1,1,1,1,1,1],[1,1,1,0,1,1,1,1,1,1,1,1],[1,1,1,1,0,1,1,1,1,1,1,1],[1,1,1,1,1,0,1,1,1,1,1,1],[1,1,1,1,1,1,0,1,1,1,1,1],[1,1,1,1,1,1,1,0,1,1,1,1],[1,1,1,1,1,1,1,1,0,1,1,1],[1,1,1,1,1,1,1,1,1,0,1,1],[1,1,1,1,1,1,1,1,1,1,0,1],[1,1,1,1,1,1,1,1,1,1,1,0]]
fun2_case3=(i_can_survive [[83,69,80],[85,69,68],[69,80,65],[83,65,82],[76,69,78],[71,85,65],[74,69,83],[68,69,80],[82,79,71],[82,65,77],[65,67,73],[79,78,63]])=="YES"

