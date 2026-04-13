import { Component } from "react";
import { Card, CardMedia, Typography } from '@mui/material'
import StarRoundedIcon from '@mui/icons-material/StarRounded';

class RestaurantCard extends Component {
    render() {
        const { restaurant } = this.props;
        const addressLine = restaurant.address.firstLine + ", " + restaurant.address.postalCode + " " + restaurant.address.city;
        const ratingLine = restaurant.rating.star + " (" + restaurant.rating.count + ")";
        const cuisinesLine = restaurant.cuisines.map(c => (<span>{c.name}</span>));

        return (
            <Card className="restaurant-card">
                <CardMedia 
                    className="restaurant-logo"
                    image={restaurant.logoUrl}
                />

                <div className="restaurant-main">
                    <Typography className="restaurant-name" variant="text.primary">
                        {restaurant.name}
                    </Typography>

                    <div className="restaurant-rating" variant="text.secondary">
                        <StarRoundedIcon fontSize="small" />
                        {ratingLine}
                    </div>

                    <Typography className="restaurant-address" variant="text.tertiary">
                        {addressLine}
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
