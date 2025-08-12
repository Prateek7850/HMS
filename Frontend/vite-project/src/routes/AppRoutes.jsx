import React from 'react'
import Sidebar from '../Components/Sidebar/Sidebar'
import Header from '../Components/Header/Header'
import {BrowserRouter,Routes,Route} from "react-router-dom"
import Random from '../Components/Random'
import AdminDashboard from '../Layout/AdminDashboard'
import Login from '../Pages/Login'
import Register from '../Pages/Register'
import PublicRoute from './PublicRoutes'
import PrivateRoute from './PrivateRoute'
function AppRoutes() {
  return (
    <BrowserRouter>
  
          <Routes>
            <Route path="/login" element={<PublicRoute><Login/></PublicRoute>}/>
            <Route path="/register" element={<PublicRoute><Register/></PublicRoute>}/>
            <Route path="/" element={<PrivateRoute><AdminDashboard/></PrivateRoute>}>  
             <Route path="/dashboard" element={<Random />} />
             <Route path="/doctors" element={<Random />} />
             <Route path="/patients" element={<Random />} />
             <Route path="/appointments" element={<Random />} />
             <Route path="/pharmacy" element={<Random />} />
            
             </Route>
          </Routes>
   
    </BrowserRouter>
  )
}

export default AppRoutes