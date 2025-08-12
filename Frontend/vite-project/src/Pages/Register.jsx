import { Button, PasswordInput, SegmentedControl, TextInput } from '@mantine/core'
import { IconStethoscope } from '@tabler/icons-react'
import React from 'react'
import { useForm } from '@mantine/form';
import { Link, useNavigate } from 'react-router-dom';
import { registerUser } from '../UserService/UserService';
import { errorNotification, successNotification } from '../Utility/Notificatioin';

const Register = () => {
const navigate = useNavigate();
    const form = useForm({
    initialValues: {
        role:"PATIENT",
        name : '',
        email: '',
      password: '',
      confirmPassword: '',
    },

    validate: {
      name : (value)=> (!value?"Please enter valid name":null),
      email: (value) => (/^\S+@\S+$/.test(value) ? null : 'Invalid email'),
      password: (value) => {
  if (!value) return "Password is required";
  const regex = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@$!%*?&])[A-Za-z\d@$!%*?&]{8,15}$/;
  return regex.test(value)
    ? null
    : "Password must be 8-15 characters and include uppercase, lowercase, number, and special character.";
    },
    confirmPassword:(value, values) => (value=== values.password ? null : "Password doesn't match")
    },
    
  });
     function handleSubmit(values) {
         console.log("values",values);
         registerUser(values).then((data)=>{
          console.log("data", data);
          successNotification(data.message);
          navigate('/login')
         }).catch((error)=>{
          console.log(error)
          errorNotification(error.response.data.errorMessage);
         })
      };
  return (
    <div style={{background:'url(/bg_doctor.webp)'}}  className="flex flex-col items-center justify-center h-screen w-screen !bg-cover !bg-center !bg-no-repeat">
        <div className='-mt-6 py-3  text-red-500 flex gap-1 items-center -ml-6'>
            <IconStethoscope size={50} stroke={2.5}/>
            <span className='font-heading text-3xl font-bold'>NirogiX</span>
        </div>
        <div className='w-[450px] backdrop-blur-md p-10 py-8 rounded-xl'>
           <form  onSubmit={form.onSubmit(handleSubmit)} className='flex flex-col gap-5 [&_input]:placeholder-black [&_input]:!pl-2  [&_.mantine-Input-input]:!border-black [&_.mantine-Input-input]:!border 
            focus-within:[&_.mantine-Input-input]:!border-red-800  '>
             <div className='self-center font-medium font-heading text-xl text-red-400'>Register</div>
             
             <SegmentedControl {...form.getInputProps("role")} bg="none" fullWidth size="md" radius="md" color='#ef4444' data={[{label:'Patient', value:"PATIENT"},{label:'Admin', value:"ADMIN"},{label:'Doctor', value:"DOCTOR"} ]} />
             <TextInput {...form.getInputProps('name')} variant="unstyled" size="md" radius="md" placeholder="Name" />
             <TextInput {...form.getInputProps('email')} variant="unstyled" size="md" radius="md" placeholder="Email" />
             <PasswordInput {...form.getInputProps('password')} variant="unstyled" size="md" radius="md" placeholder="Password" />
             <PasswordInput {...form.getInputProps('confirmPassword')} variant="unstyled" size="md" radius="md" placeholder="Confrim Password" />
             <Button type='submit' color='#ef4444'>Register</Button>
               <div className='text-sm self-center'>Have an account? <Link to ='/login' className='hover:underline'>Login Here</Link></div>
           </form>
        </div>

    </div>
  )
}

export default Register