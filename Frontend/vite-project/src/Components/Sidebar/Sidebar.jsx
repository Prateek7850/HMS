import React from 'react'
import {IconStethoscope,IconActivityHeartbeat,IconHealthRecognition,IconMoodSick,IconCalendarBolt,IconPrescription} from '@tabler/icons-react'
import { Menu, Button, Text, Avatar } from '@mantine/core';
import { NavLink } from 'react-router-dom';
import { useSelector } from 'react-redux';

const links =[
    {
        name : "Dashboard", url:"/dashboard", icon:<IconActivityHeartbeat stroke={1.5}/>
    },
    {
        name: "Doctors", url:"/doctors", icon :<IconHealthRecognition stroke={1.5}/>
    },
    {
        name: "Patients", url:"/patients", icon :<IconMoodSick stroke={1.5}/>
    },
    {
        name: "Appointments", url:"/appointments", icon :<IconCalendarBolt stroke={1.5}/>
    },
    {
        name: "Pharmacy", url:"/pharmacy", icon :<IconPrescription stroke={1.5}/>
    },
]

function Sidebar() {
    const user =useSelector((state)=>state.user);
  return (
    <div className='flex'>
        <div className='w-64'>

        </div>
    <div className='w-64 h-screen fixed overflow-y-auto hide-scrollbar bg-primary-900 flex flex-col gap-2 items-center   '>
        <div className='fixed z-[500] py-3  bg-primary-900 text-red-500 flex gap-1 items-center '>
            <IconStethoscope size={50} stroke={2.5}/>
            <span className='font-heading text-3xl font-semibold'>NirogiX</span>
        </div>


        <div className='flex flex-col gap-5 mt-20'>
        <div className='flex flex-col gap-1 items-center'>
        <div className='p-1 bg-white rounded-full shadow-lg'>
        <Avatar variant="filled" src="vite.svg" size="xl"alt="it's me" />
        </div>
        <span className='text-xl text-light'>Admin</span>
        <Text c='dimmed' size='xs'> {user.name}</Text>
        </div>
        <div className='flex flex-col gap-1'>
              {
                links.map((link)=>{
                    return  <NavLink to = {link.url} key={link.url} className={({isActive})=>`flex items-center gap-3 w-full font-medium text-white px-4 py-5 rounded-lg ${isActive? "bg-red-500  text-black" :"hover:bg-gray-500 text-dark"}`}>
                             {link.icon}
                             <span>{link.name}</span>
                    </NavLink>
                })
              }
        </div>
    </div>
    </div>
    </div>
  )
}

export default Sidebar