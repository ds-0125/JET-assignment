import { FormControl, InputLabel, MenuItem, Select } from "@mui/material";
import React, { Component } from "react";

class RestaurantFilter extends Component {

    constructor(props) {
        super(props);
        this.state = { cuisines: [] }
    }

    componentDidMount() {
        fetch('/cuisines')
            .then(res => res.json())
            .then(data => this.setState({ cuisines: data}))
    }

    render() {
        const { cuisines } = this.state;
        const { selectedCuisine, onCuisineChange } = this.props;

        return (
            <div className="restaurant-filter">
                <FormControl variant="standard" sx={{ m:1, minWidth: 200}}>
                    <InputLabel id="cuisine-select-label">Cuisine</InputLabel>
                    <Select
                        labelId="cuisine-select-label"
                        id="cuisine-select"
                        value={selectedCuisine}
                        onChange={onCuisineChange}
                    >
                        <MenuItem value="">All</MenuItem>
                        {cuisines.map((c => 
                            <MenuItem key={c.uniqueName} value={c.uniqueName}>{c.name}</MenuItem>
                        ))}
                    </Select>
                </FormControl>
            </div>
        )

    }
}
export default RestaurantFilter;
