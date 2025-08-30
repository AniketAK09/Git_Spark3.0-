import React, { useState } from "react";

const NavBar = (props) => {

    let[a,setA] = useState(10);
    console.log(a);

    return (
        <>
            <nav className={`navbar navbar-dark ${props.color} navbar-expand-sm`}>
                <div className="container">
                    <a href="" className="navbar-brand">{props.heading}</a>
                </div>
            </nav>
        </>
    );
}
export default NavBar;