import { Component } from "react";
import RestaurantCard from "./RestaurantCard";
import { Grid } from "@mui/material";

class RestaurantGrid extends Component {

    constructor(props) {
        super(props);
        this.state = { restaurants: [] };
    }

    componentDidMount() {
        fetch('/restaurants')
            .then(res => res.json())
            .then(data => this.setState({ restaurants: data }));
    }

    render() {
        const { restaurants } = this.state;

        const firstTen = restaurants.slice(0, 10);

        return (
            <Grid container className="restaurant-container" spacing={{md: 3}} columns={{md:12}} sx={{p:2}}>
                    {firstTen.map((r =>
                        <Grid item className="restaurant-item" size={{md: 6}}>
                            <RestaurantCard key={r.id} restaurant={r}/>
                        </Grid>
                    ))}
            </Grid>
        );
    }
}

export default RestaurantGrid;