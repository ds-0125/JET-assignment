import './App.css';
import 'bootstrap/dist/css/bootstrap.min.css';
import { Component } from 'react';
import RestaurantGrid from './components/RestaurantGrid';
import TopBar from './components/TopBar';

class Home extends Component {
    state = {
        selectedCuisine: ''
    };

    handleCuisineChange = (event) => {
        this.setState({ selectedCuisine: event.target.value });
    };

    render() {
        const { selectedCuisine } = this.state;

        return (
            <div className="App">
                <TopBar 
                    selectedCuisine={selectedCuisine}
                    onCuisineChange={this.handleCuisineChange}/>
                <RestaurantGrid selectedCuisine={selectedCuisine} />
            </div>
        );
    }
}
export default Home;
