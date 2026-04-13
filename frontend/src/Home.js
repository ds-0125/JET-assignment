import './App.css';
import 'bootstrap/dist/css/bootstrap.min.css';
import { Component } from 'react';
import RestaurantGrid from './components/RestaurantGrid';
import TopBar from './components/TopBar';

class Home extends Component {
    state = {
        selectedCuisine: '',
        searchTerm: ''
    };

    handleCuisineChange = (event) => {
        this.setState({ selectedCuisine: event.target.value });
    };

    handleSearchChange = (event) => {
        this.setState({ searchTerm: event.target.value });
    };

    render() {
        const { selectedCuisine, searchTerm } = this.state;

        return (
            <div className="App">
                <TopBar 
                    selectedCuisine={selectedCuisine}
                    searchTerm={searchTerm}
                    onCuisineChange={this.handleCuisineChange}
                    onSearchChange={this.handleSearchChange}
                />
                <RestaurantGrid selectedCuisine={selectedCuisine} searchTerm={searchTerm} />
            </div>
        );
    }
}
export default Home;
