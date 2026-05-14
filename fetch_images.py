import urllib.request, json, os

cities = {
    "manali": "Manali,_Himachal_Pradesh",
    "leh-ladakh": "Leh",
    "goa": "Goa",
    "jaipur": "Jaipur",
    "udaipur": "Udaipur",
    "jaisalmer": "Jaisalmer",
    "kerala-backwaters": "Kerala_backwaters",
    "darjeeling": "Darjeeling",
    "shimla": "Shimla",
    "spiti-valley": "Spiti_Valley",
    "coorg": "Kodagu_district",
    "munnar": "Munnar",
    "gokarna": "Gokarna,_Karnataka",
    "tirthan-valley": "Great_Himalayan_National_Park",
    "ziro-valley": "Ziro",
    "majuli-island": "Majuli",
    "chopta": "Chopta",
    "hampi": "Hampi",
    "andaman": "Andaman_and_Nicobar_Islands"
}

os.makedirs('d:/moodtravel/src/main/resources/static/images', exist_ok=True)
for city_id, wiki_title in cities.items():
    try:
        url = f"https://en.wikipedia.org/w/api.php?action=query&prop=pageimages&titles={wiki_title}&pithumbsize=800&format=json"
        req = urllib.request.Request(url, headers={'User-Agent': 'MoodTravel-Bot/1.0 (https://github.com/example/moodtravel; sample@example.com)'})
        response = urllib.request.urlopen(req).read().decode('utf-8')
        data = json.loads(response)
        pages = data['query']['pages']
        page = list(pages.values())[0]
        if 'thumbnail' in page:
            img_url = page['thumbnail']['source']
            print(f"SUCCESS|{city_id}|{img_url}")
        else:
            print(f"NOIMAGE|{city_id}")
    except Exception as e:
        print(f"ERROR|{city_id}|{e}")
