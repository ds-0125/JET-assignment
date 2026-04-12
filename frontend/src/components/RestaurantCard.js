import { Component } from "react";
import { Card, CardContent, Typography } from '@mui/material'
import StarRoundedIcon from '@mui/icons-material/StarRounded';

class RestaurantCard extends Component {
    render() {
        const { restaurant } = this.props;
        const addressLine = restaurant.address.firstLine + ", " + restaurant.address.postalCode + " " + restaurant.address.city;
        const ratingLine = restaurant.rating.star + " (" + restaurant.rating.count + ")";
        const cuisinesLine = restaurant.cuisines?.map(c => c.name).join(", ") || "No cuisines listed";

        return (
            <Card className="restaurant-card">
                <CardContent className="restaurant-details">
                    <Typography variant="h6" component="h2">
                        {restaurant.name}
                    </Typography>

                    <Typography>
                        <StarRoundedIcon />{ratingLine}
                    </Typography>

                    <Typography className="address">
                        {addressLine}
                    </Typography>
                </CardContent>
                <CardContent className="restaurant-cuisines">
                    <Typography variant="subtitle1" component="h3">
                        Cuisines
                    </Typography>
                    <Typography>
                        {cuisinesLine}
                    </Typography>
                </CardContent>
            </Card>
        );
    }
}

export default RestaurantCard;
