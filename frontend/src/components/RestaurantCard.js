import { Component } from "react";
import { Card, CardContent, CardMedia, Typography } from '@mui/material'
import StarRoundedIcon from '@mui/icons-material/StarRounded';

class RestaurantCard extends Component {
    render() {
        const { restaurant } = this.props;
        const addressLine = restaurant.address.firstLine + ", " + restaurant.address.postalCode + " " + restaurant.address.city;
        const ratingLine = restaurant.rating.star + " (" + restaurant.rating.count + ")";
        const cuisinesLine = restaurant.cuisines?.map(c => c.name).join(", ") || "No cuisines listed";

        return (
            <Card className="restaurant-card">
                <CardContent className="restaurant-overview">
                    <CardMedia 
                        sx={{height: 50}}
                        image={restaurant.logoUrl}
                    />
                    <div className="restaurant-details">
                        <Typography className="restaurant-name" variant="h7">
                            {restaurant.name}
                        </Typography>

                        <Typography className="restaurant-rating" sx={{ color: 'text.secondary' }}>
                            <StarRoundedIcon fontSize="small" sx={{ verticalAlign: 'middle', mr: 0.5 }} />
                            {ratingLine}
                        </Typography>
                    </div>

                    <Typography sx={{ color: 'text.secondary', mb: 1 }}>
                        {addressLine}
                    </Typography>
                </CardContent>
                <CardContent className="restaurant-cuisines">
                    <Typography variant="subtitle1" component="h3">
                        Cuisines
                    </Typography>
                    <Typography sx={{ color: 'text.secondary', mb: 1.5 }}>
                        {cuisinesLine}
                    </Typography>
                </CardContent>
            </Card>
        );
    }
}

export default RestaurantCard;
