import { Component } from "react";
import RestaurantCard from "./RestaurantCard";
import { Grid } from "@mui/material";

class RestaurantGrid extends Component {

    constructor(props) {
        super(props);
        this.state = { restaurants: [] };
    }

    componentDidMount() {
        this.loadRestaurants();
    }

    componentDidUpdate(prevProps) {
        if (prevProps.selectedCuisine !== this.props.selectedCuisine) {
            this.loadRestaurants();
        }
    }

    loadRestaurants() {
        const { selectedCuisine } = this.props;
        const query = selectedCuisine ? `?cuisine=${encodeURIComponent(selectedCuisine)}` : '';

        fetch(`/restaurants${query}`)
            .then(res => res.json())
            .then(data => this.setState({ restaurants: data }));
    }

    render() {
        const { restaurants } = this.state;

        const firstTen = restaurants.slice(0, 10);

        return (
            <Grid container className="restaurant-container" spacing={{md: 1.5}} columns={{md:12}} sx={{p:2}}>
                    {firstTen.map((r) =>
                        <Grid key={r.id} item className="restaurant-item" size={{md: 6}}>
                            <RestaurantCard restaurant={r}/>
                        </Grid>
                    )}
            </Grid>
        );
    }
}

export default RestaurantGrid;
