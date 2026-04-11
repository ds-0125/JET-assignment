import './App.css';

import { Component } from 'react';

class App extends Component {
  state = {
    restaurants: []
  };

  async componentDidMount() {
    const response = await fetch('/restaurants');
    const body = await response.json();
    this.setState({restaurants: body});
  }

  render() {
    const {restaurants} = this.state;
    return (
        <div className="App">
          <header className="App-header">
            <div className="App-intro">
              <h2>Restaurants</h2>
              {restaurants.slice(0, 10).map(restaurant =>
                  <div key={restaurant.name}>
                    {restaurant.name}
                  </div>
              )}
            </div>
          </header>
        </div>
    );
  }
}
export default App;