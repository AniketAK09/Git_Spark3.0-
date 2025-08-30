import React, { useState } from "react";

import cardBali from '../assert/img/card-bali.jpg'
import cardJapan from '../assert/img/card-japan.jpg'

const TourCards = (props) => {

    /*
    const[tourName, setTourName] = useState('Bali');
    const[tourImg, setTourImg] = useState(cardBali);
    */

    const[tours, setTours] = useState([
    {
        sno:"T001",
        name:"Bali",
        imageUrl:cardBali
    },
    {
        sno:"T002",
        name:"Japan",
        imageUrl:cardJapan
    }
    ])

    return (
        <>
            <div className="container mt-3">
                <div className="row">
                    <div className="col-sm-3">
                        <div className="card shadow-lg">
                            <img src={tours[0].imageUrl} alt="" className="" height={200}/> 
                            <div className="card-body">
                                <p className="h3">{tours[0].name}</p>
                                <p>Lorem ipsum dolor sit amet consectetur adipisicing elit. Officia velit fuga voluptas delectus iure? Est!</p>
                            </div>
                        </div>
                    </div>

                    <div className="col-sm-3">
                        <div className="card shadow-lg">
                            <img src={tours[1].imageUrl} alt="" className="" height={200}/> 
                            <div className="card-body">
                                <p className="h3">{tours[1].name}</p>
                                <p>Lorem ipsum dolor sit amet consectetur adipisicing elit. Officia velit fuga voluptas delectus iure? Est!</p>
                            </div>
                        </div>
                    </div>

                </div>
            </div>

        </>
    );
}
export default TourCards;