import React from "react";

import './TourCard.css';

const TourCard = (props) => {

    return (
        <>
            <div className="col-sm-2">
                <div className="card shadow-lg">
                    <img src={props.imageUrl} alt="" className="" height={200}/>
                    <div className="card-body">
                        <p className="h3">{props.name}</p>
                        <p>Lorem ipsum dolor sit amet consectetur adipisicing elit. Officia velit fuga voluptas delectus iure? Est!</p>
                    </div>
                </div>
            </div>
        </>
    );
}
export default TourCard;