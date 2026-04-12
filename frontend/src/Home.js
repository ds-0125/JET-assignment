import './App.css';
import 'bootstrap/dist/css/bootstrap.min.css';
import { Component } from 'react';
import RestaurantFilter from './components/RestaurantFilter';
import RestaurantGrid from './components/RestaurantGrid';

class Home extends Component {

    render() {
        return (
            <div className="App">
                <RestaurantFilter></RestaurantFilter>
                <RestaurantGrid></RestaurantGrid>
            </div>
        );
    }
}
export default Home;