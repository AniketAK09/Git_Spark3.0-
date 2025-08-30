import logo from './logo.svg';
import './App.css';

import NavBar from './components/NavBar';
import TourCard from './components/TourCard';
import TourCards from './components/TourCards';

import card1 from './assert/img/card-australia.jpg'
import card2 from './assert/img/card-london.jpg'

function App() {
  return (
    <>
        <NavBar color={"bg-primary"} heading={"Bootstrap Style"}/>
        <TourCard imageUrl={card1} name={"Australis"}/>
        <TourCard imageUrl={card2} name={"London"}/>

        <br/>
        <br/>

        <TourCards/>

    </>
  );
}

export default App;
