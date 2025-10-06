import { Button, PasswordInput, TextInput } from '@mantine/core'
import { IconStethoscope } from '@tabler/icons-react'
import { useState } from 'react';
import { useForm } from '@mantine/form';
import { Link, useNavigate } from 'react-router-dom';
import { loginUser } from '../UserService/UserService';
import { errorNotification, successNotification } from '../Utility/Notificatioin';
import { useDispatch } from 'react-redux';
import { setJwt } from '../Slices/JwtSlice';
import { jwtDecode } from 'jwt-decode';
import { setUser } from '../Slices/UserSlice';

const Login = () => {

 const dispatch = useDispatch();
 const navigate = useNavigate();
 const [loading,setLoading] = useState(false);
    const form = useForm({
    initialValues: {
      email: '',
      password: '',
    },

    validate: {
      email: (value) => (/^\S+@\S+$/.test(value) ? null : 'Invalid email'),
      password:(value) => (!value?"Password is required":null)
    },
    
  });
     function handleSubmit(values){
      setLoading(false)
         console.log(values);
         loginUser(values)
         .then((data)=>{
          console.log("data",data)
          console.log(jwtDecode(data))
          successNotification("Logged in successfully")
          const user = jwtDecode(data)
          navigate(`${user.role.toLowerCaser()}/dashboard`)
         dispatch(setJwt(data))
         dispatch(setUser(jwtDecode(data)))
      
         })
         .catch((error)=>{        
        errorNotification(error.response.data.errorMessage)
         }).finally(()=>setLoading(false))
         
      }
  return (
    <div style={{background:'url(/bg_doctor.webp)'}}  className="flex flex-col  items-center justify-center h-screen w-screen !bg-cover !bg-center !bg-no-repeat">
        <div className=' py-3  text-red-500 flex gap-1 items-center -ml-6 -mt-8'>
            <IconStethoscope size={50} stroke={2.5}/>
            <span className='font-heading text-3xl font-bold'>NirogiX</span>
        </div>
        <div className='w-[450px] backdrop-blur-md p-10 py-8 rounded-xl'>
           <form  onSubmit={form.onSubmit(handleSubmit)} className='flex flex-col gap-5 [&_input]:placeholder-black [&_input]:!pl-2  [&_.mantine-Input-input]:!border-black [&_.mantine-Input-input]:!border 
            focus-within:[&_.mantine-Input-input]:!border-red-800  '>
             <div className='self-center font-medium font-heading text-xl text-red-700 '>Login</div>
             <TextInput {...form.getInputProps('email')} variant="unstyled" size="md" radius="md" placeholder="Email" />
             <PasswordInput {...form.getInputProps('password')} variant="unstyled" size="md" radius="md" placeholder="Password" />
             <Button loading={loading} type='submit' color='#ef4444 ' hover='#6b7280 '>Login</Button>
               <div className='text-sm self-center'>Don't have an account? <Link to ='/register' className='hover:underline'>Register Here</Link></div>
           </form>
        </div>

    </div>
  )
}

export default Login