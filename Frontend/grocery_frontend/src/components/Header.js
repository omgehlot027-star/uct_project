import React from "react";
import { Link } from "react-router-dom";
function Header() {
  return (
    <header className="header">
      <h1 className="logo">Grocery Delivery</h1>
      <nav>
        <a href="/">Home</a>
        <a href="/categories">Categories</a>
        <a href="/cart">Cart</a>
        <a href="/profile">Profile</a>
      </nav>
    </header>
  );
}

export default Header;
