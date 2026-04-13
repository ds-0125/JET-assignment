import React, { Component } from "react";
import { TextField } from "@mui/material";
import RestaurantFilter from "./RestaurantFilter";


class TopBar extends Component {

    constructor(props) {
        super(props);
        this.state = { cuisines: [] }
    }

    render() {
        const { selectedCuisine, searchTerm, onCuisineChange, onSearchChange } = this.props;
        return (
            <div className="top-bar">
                <div className="app-title"><h1>Restaurant explorer</h1></div>
                <div className="restaurant-filter">
                    <div className="restaurant-search">
                        <TextField
                            label="Search restaurants"
                            variant="standard"
                            value={searchTerm}
                            onChange={onSearchChange}
                            fullWidth
                        />
                    </div>
                    <div className="cuisine-filter">
                        <RestaurantFilter 
                            selectedCuisine={selectedCuisine}
                            onCuisineChange={onCuisineChange}
                        />
                    </div>
                </div>
            </div>
        )

    }
}
export default TopBar;