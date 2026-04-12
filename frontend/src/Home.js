import './App.css';
import 'bootstrap/dist/css/bootstrap.min.css';
import { Component } from 'react';
import RestaurantGrid from './components/RestaurantGrid';

class Home extends Component {
    state = {
    restaurants: []
    };

    async componentDidMount() {
        const response = await fetch('/restaurants');
        const body = await response.json();
        this.setState({restaurants: body});
    }

    render() {
        return (
            <div className="App">
                <RestaurantGrid></RestaurantGrid>
            </div>
        );
    }
}
export default Home;