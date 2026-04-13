import { Component } from "react";
import { Card, CardMedia, Typography } from '@mui/material'
import StarRoundedIcon from '@mui/icons-material/StarRounded';

class RestaurantCard extends Component {
    render() {
        const { restaurant } = this.props;
        // const addressLine = ;
        const ratingLine = restaurant.rating.star + " (" + restaurant.rating.count + ")";
        const cuisinesLine = restaurant.cuisines.map(c => (<span>{c.name}</span>));

        return (
            <Card className="restaurant-card">
                <CardMedia 
                    className="restaurant-logo"
                    image={restaurant.logoUrl}
                />

                <div className="restaurant-main">
                    <Typography className="restaurant-name">
                        {restaurant.name}
                    </Typography>

                    <div className="restaurant-rating">
                        <StarRoundedIcon fontSize="small" />
                        <span>{ratingLine}</span>
                    </div>

                    <Typography className="restaurant-address" frontSize="small">
                        {restaurant.address.firstLine + ", " + restaurant.address.postalCode + " " + restaurant.address.city}
                    </Typography>
                </div>

                <div className="restaurant-cuisines">
                    <div className="cuisines-title">Cuisines</div>
                    <div className="cuisines-list">{cuisinesLine}</div>
                </div>
            </Card>
        );
    }
}

export default RestaurantCard;
