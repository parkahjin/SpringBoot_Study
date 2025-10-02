import {useEffect, useState} from 'react';
import axios from 'axios';

function App() {
	
	const [articles, setArticles] = useState('')
	
	useEffect(()=>{
		async function getArticles() {
			const response = await axios.get('/articles');
			const data = response.data;
			
			setArticles(data)
		}
		
		getArticles();
	}, []);
	
  return (
    <div>
		{
			articles ? articles.map((articles) =>
			<div key={articles.id}>
				<h3>{articles.id}{articles.title} {articles.content}</h3>
			</div>
			) : null
		}
	</div>
  )
}

export default App;
