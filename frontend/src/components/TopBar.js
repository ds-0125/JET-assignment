import React, { Component } from "react";
import RestaurantFilter from "./RestaurantFilter";


class TopBar extends Component {

    constructor(props) {
        super(props);
        this.state = { cuisines: [] }
    }

    render() {
        const { selectedCuisine, onCuisineChange } = this.props;
        return (
            <div className="top-bar">
                <div className="app-title"><h1>Restaurant explorer</h1></div>
                <div className="restaurant-filter">
                    <RestaurantFilter 
                    selectedCuisine={selectedCuisine}
                    onCuisineChange={onCuisineChange}
                    />
                </div>
            </div>
        )

    }
}
export default TopBar;