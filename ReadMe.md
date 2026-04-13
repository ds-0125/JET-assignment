# JET assignment

Hi there! This git repo contains my implementation of the requested application for the Early Careers assignment. In this ReadMe you will find a short guide on how to run the project, what my design choices were and why as well as (quite) a list of improvements.

## Running the application
To run the application we will need to start both a back-end with API end-points as well as a front-end component. More on why I choose to implement both and not one wil come later.

To start the back-end enter the following command from the repository's root folder:
`mvn spring-boot:run`

Make sure to wait for the following print statements to have shown on the terminal:
```
Cuisine data loading started
Restaurant data started loading
Data loading finished
```

This should not take too long to start and we can then start the front-end component by doing `cd ./frontend` and running `npm install` and then `npm start`.

You should now be able to see my web application.

## Design choices
As mentioned earlier I had decided to create a full-stack application. This as I had attempted to use the provided API straight from a front-end at first but later realized that it might be more useful to have some preprocessing of the data done on a seperate back-end. Here is a link to my [first attempt](https://github.com/ds-0125/JET-attempt).

This choice was made to accomodate the extensive data fetched to my desired output for easier data manipulation and visualisation on the front-end side of things. Another reason was the idea of modularity and expandability: if I were to change a certain implementation of a class or required new data output/shape, I found it easier to do so on a back-end.

As for the front-end I decided to go with a simple grid view of 10 restaurants containing the requested items. I added a filtering functionality which fetches only the restaurants that provide the desired cuisine from the back-end using a parameter. A logo was also added as I could not help think of the following scenario: what if a user knows a restaurant only by its logo. Then they'd need something like this visual to help them find it. It would also feel very plain without one :).

## Improvements
Well for this section I could make it endless if we had the room and time, but we do not so I will stick to the point and keep it short. 

First of all it had probably already been noticed that the web application is very plain and simple, as design and styling is not my strongest point. The biggest issue I found in practicality is that the way the cuisines are shown at this moment is a bit not thought out and could have had a better/nicer layout.

More over I was eventually not able to write tests, which I think is mostly important on the back-end to ensure that we receive our data as desired. Yes, I know this should be done before implementing a piece of code😅. I believe the Early Careers program could help me a long way in improving this habit.

Finally, I wish I could have implemented more. The API provided gave a lot of room for adding extra little features beyond the scope of the requested project. One could for example show the location of a restaurant on a map using its coordinates. Or maybe filter on more criteria such as expected delivery times, restaurant that are open for orders, travel distance if you'd want to pick the order up and much much more.