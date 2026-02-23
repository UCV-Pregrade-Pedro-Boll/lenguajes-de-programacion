vecinos::[[Int]]->[Int]
vecinos (xs) = vecindad 0 (xs)

vecindad::Int->[[Int]]->[Int]
vecindad _ []=[] 
vecindad k (x:xs) = [accedo k (x)] -- ++  concatenar con la exploracion de indices

accedo::Int->[Int]->Int
accedo a rs=rs!!a
