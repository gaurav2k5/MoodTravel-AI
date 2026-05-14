package com.moodtravel.service;

import com.moodtravel.model.Destination;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * In-memory catalogue of Indian travel destinations.
 * All destinations are located within India.
 */
@Service
public class DestinationService {

    private final List<Destination> allDestinations;

    public DestinationService() {
        allDestinations = buildDestinations();
    }

    /** Return every destination */
    public List<Destination> getAllDestinations() {
        return allDestinations;
    }

    /** Return only the "hidden gem" destinations */
    public List<Destination> getHiddenGems() {
        return allDestinations.stream()
                .filter(Destination::isHiddenGem)
                .collect(Collectors.toList());
    }

    /** Return destinations matching a given mood (case-insensitive) */
    public List<Destination> getByMood(String mood) {
        if (mood == null || mood.isBlank()) return allDestinations;
        String m = mood.toLowerCase();
        return allDestinations.stream()
                .filter(d -> d.getMoods().stream()
                        .anyMatch(dm -> dm.equalsIgnoreCase(m)))
                .collect(Collectors.toList());
    }

    /** Find a single destination by slug id */
    public Optional<Destination> findById(String id) {
        return allDestinations.stream()
                .filter(d -> d.getId().equalsIgnoreCase(id))
                .findFirst();
    }

    // -------------------------------------------------------------------------
    // Data seed
    // -------------------------------------------------------------------------

    private List<Destination> buildDestinations() {
        List<Destination> list = new ArrayList<>();

        list.add(new Destination(
            "manali",
            "Manali",
            "Himachal Pradesh",
            "Nestled in the Himalayas, Manali is a year-round paradise for adventure seekers and nature lovers. Snow-capped peaks, apple orchards, and the roaring Beas river make it unforgettable.",
            "Oct – Jun",
            "₹8,000 – ₹20,000",
            List.of("Trekking", "Skiing", "River Rafting", "Paragliding", "Rohtang Pass", "Old Manali cafes"),
            List.of("adventure", "nature", "relaxed"),
            "https://upload.wikimedia.org/wikipedia/commons/thumb/0/03/Manali_City.jpg/960px-Manali_City.jpg",
            false
        ));

        list.add(new Destination(
            "leh-ladakh",
            "Leh Ladakh",
            "Ladakh",
            "The moonland of India – stark mountain passes, turquoise Pangong Lake, ancient monasteries, and a sky full of stars. A bucket-list destination for every adventurer.",
            "Jun – Sep",
            "₹15,000 – ₹40,000",
            List.of("Motorbiking", "Trekking", "Monastery visits", "Pangong Lake", "Nubra Valley", "Stargazing"),
            List.of("adventure", "culture", "nature"),
            "https://upload.wikimedia.org/wikipedia/commons/thumb/4/4d/Leh_City_seen_from_Shanti_Stupa.JPG/960px-Leh_City_seen_from_Shanti_Stupa.JPG",
            false
        ));

        list.add(new Destination(
            "rishikesh",
            "Rishikesh",
            "Uttarakhand",
            "The Yoga capital of the world and the adventure hub of India. White-water rafting on the Ganga, bungee jumping, and soul-soothing ashrams coexist on the banks of this sacred river.",
            "Sep – Jun",
            "₹5,000 – ₹15,000",
            List.of("White-water Rafting", "Bungee Jumping", "Yoga & Meditation", "Trekking", "Camping", "Laxman Jhula"),
            List.of("adventure", "relaxed", "nature"),
            "/images/rishikesh.png",
            false
        ));

        list.add(new Destination(
            "goa",
            "Goa",
            "Goa",
            "India's party capital with sun-kissed beaches, vibrant nightlife, delicious seafood, Portuguese architecture, and a laid-back vibe that draws travellers from around the world.",
            "Nov – Mar",
            "₹8,000 – ₹25,000",
            List.of("Beach hopping", "Water sports", "Nightlife", "Flea markets", "Heritage walks", "Spice plantation tours"),
            List.of("party", "relaxed", "romantic"),
            "https://upload.wikimedia.org/wikipedia/commons/thumb/f/fc/BeachFun.jpg/960px-BeachFun.jpg",
            false
        ));

        list.add(new Destination(
            "jaipur",
            "Jaipur",
            "Rajasthan",
            "The Pink City is a royal feast of amber forts, ornate palaces, colourful bazaars, and Mughal-era craftsmanship. History and culture burst from every sandstone wall.",
            "Oct – Mar",
            "₹6,000 – ₹20,000",
            List.of("Amber Fort", "City Palace", "Elephant safari", "Block printing", "Bazaar shopping", "Heritage hotels"),
            List.of("culture", "romantic", "adventure"),
            "https://upload.wikimedia.org/wikipedia/commons/thumb/4/41/East_facade_Hawa_Mahal_Jaipur_from_ground_level_%28July_2022%29_-_img_01.jpg/960px-East_facade_Hawa_Mahal_Jaipur_from_ground_level_%28July_2022%29_-_img_01.jpg",
            false
        ));

        list.add(new Destination(
            "udaipur",
            "Udaipur",
            "Rajasthan",
            "The City of Lakes. Sunset boat rides on Lake Pichola, fairytale palace hotels, and a skyline of white marble domes make Udaipur the most romantic city in India.",
            "Sep – Mar",
            "₹8,000 – ₹25,000",
            List.of("Lake Pichola cruise", "City Palace", "Vintage car museum", "Puppet shows", "Folk dance", "Romantic dinners"),
            List.of("romantic", "culture", "relaxed"),
            "https://upload.wikimedia.org/wikipedia/commons/thumb/6/6f/Evening_view%2C_City_Palace%2C_Udaipur.jpg/960px-Evening_view%2C_City_Palace%2C_Udaipur.jpg",
            false
        ));

        list.add(new Destination(
            "jaisalmer",
            "Jaisalmer",
            "Rajasthan",
            "The Golden City rises from the Thar Desert like a mirage. Golden sandstone havelis, camel safaris under a star-studded sky, and ancient trade-route culture.",
            "Oct – Mar",
            "₹5,000 – ₹15,000",
            List.of("Camel safari", "Desert camping", "Sam Sand Dunes", "Havelis tour", "Folk music nights", "Jaisalmer Fort"),
            List.of("adventure", "culture", "romantic"),
            "https://upload.wikimedia.org/wikipedia/commons/thumb/4/46/Jaisalmer_Fort.jpg/960px-Jaisalmer_Fort.jpg",
            false
        ));

        list.add(new Destination(
            "kerala-backwaters",
            "Kerala Backwaters",
            "Kerala",
            "Glide through a 900 km network of canals, lagoons, and lakes on a traditional houseboat. Coconut palms, paddy fields, and the serene rhythm of the backwaters soothe every nerve.",
            "Oct – Mar",
            "₹7,000 – ₹20,000",
            List.of("Houseboat cruise", "Alleppey backwaters", "Ayurveda spa", "Village walks", "Bird watching", "Kumarakom"),
            List.of("relaxed", "romantic", "nature"),
            "https://upload.wikimedia.org/wikipedia/commons/thumb/e/ee/House_Boat_DSW.jpg/960px-House_Boat_DSW.jpg",
            false
        ));

        list.add(new Destination(
            "darjeeling",
            "Darjeeling",
            "West Bengal",
            "Tea gardens carpeting the hillsides, a toy train that is a UNESCO heritage railway, and the jaw-dropping panorama of Kanchenjunga at sunrise from Tiger Hill.",
            "Mar – May, Sep – Nov",
            "₹6,000 – ₹15,000",
            List.of("Tea garden tours", "Toy train ride", "Tiger Hill sunrise", "Trekking", "Monastery visits", "Local cuisine"),
            List.of("nature", "relaxed", "culture"),
            "https://upload.wikimedia.org/wikipedia/commons/thumb/9/96/DarjeelingTrainFruitshop_%282%29.jpg/960px-DarjeelingTrainFruitshop_%282%29.jpg",
            false
        ));

        list.add(new Destination(
            "shimla",
            "Shimla",
            "Himachal Pradesh",
            "India's former summer capital retains a colonial charm along its famous Mall Road. Snow-clad winters, rhododendron forests, and winding toy-train journeys through tunnels.",
            "Mar – Jun, Dec – Feb",
            "₹6,000 – ₹18,000",
            List.of("Mall Road strolls", "Jakhu Temple hike", "Skiing at Kufri", "Toy train ride", "Cafes & bakeries", "Naldehra golf"),
            List.of("relaxed", "romantic", "nature"),
            "https://upload.wikimedia.org/wikipedia/commons/thumb/b/ba/Landscape_of_Shimla_%2C_Himachal_Pradesh.jpg/960px-Landscape_of_Shimla_%2C_Himachal_Pradesh.jpg",
            false
        ));

        list.add(new Destination(
            "spiti-valley",
            "Spiti Valley",
            "Himachal Pradesh",
            "A cold desert high-altitude valley between India and Tibet. Ancient monasteries perched on cliffs, fossil-filled mountains, and a silence so profound it resets the soul.",
            "Jun – Oct",
            "₹12,000 – ₹30,000",
            List.of("Key Monastery", "Chandratal Lake", "High-altitude trekking", "Stargazing", "Fossil hunting", "Pin Valley NP"),
            List.of("adventure", "nature", "culture"),
            "/images/spitivalley.png",
            false
        ));

        list.add(new Destination(
            "coorg",
            "Coorg",
            "Karnataka",
            "Scotland of India. Rolling coffee and spice plantations, mist-draped hills, roaring Abbey Falls, and the fiercely proud Kodava culture make Coorg a sensory delight.",
            "Oct – Mar",
            "₹6,000 – ₹18,000",
            List.of("Coffee plantation stay", "Abbey Falls", "Namdroling Monastery", "Trekking", "Wildlife safari", "Kodava cuisine"),
            List.of("nature", "relaxed", "romantic"),
            "https://upload.wikimedia.org/wikipedia/commons/thumb/1/17/Tadiandamol_Valley%2C_Western_Ghats.jpg/960px-Tadiandamol_Valley%2C_Western_Ghats.jpg",
            false
        ));

        list.add(new Destination(
            "munnar",
            "Munnar",
            "Kerala",
            "A surreal landscape of emerald tea estates, misty valleys, and cascading waterfalls tucked in the Western Ghats. The air smells of cardamom and fresh tea.",
            "Sep – May",
            "₹5,000 – ₹15,000",
            List.of("Tea museum visits", "Eravikulam NP", "Anamudi trek", "Waterfall picnics", "Spice garden tours", "Paragliding"),
            List.of("relaxed", "nature", "romantic"),
            "https://upload.wikimedia.org/wikipedia/commons/thumb/b/b9/Munnar_Overview.jpg/960px-Munnar_Overview.jpg",
            false
        ));

        list.add(new Destination(
            "gokarna",
            "Gokarna",
            "Karnataka",
            "A quiet temple town with pristine beaches that haven't been tamed by mass tourism. Om Beach, Half-Moon Beach, and paradise coves accessible only by boat or forest trail.",
            "Oct – Mar",
            "₹3,000 – ₹10,000",
            List.of("Om Beach", "Kudle Beach", "Half Moon Beach", "Kayaking", "Temple visits", "Cliff jumping"),
            List.of("relaxed", "party", "adventure"),
            "https://upload.wikimedia.org/wikipedia/commons/d/dd/Delight_india.jpg",
            true  // hidden gem
        ));

        list.add(new Destination(
            "tirthan-valley",
            "Tirthan Valley",
            "Himachal Pradesh",
            "An untouched Himalayan valley cradled by the Great Himalayan National Park. Crystal-clear Tirthan River, trout fishing, wooden village homes, and absolute silence.",
            "Mar – Jun, Sep – Nov",
            "₹4,000 – ₹12,000",
            List.of("Trout fishing", "GHNP trekking", "Village walks", "Bird watching", "Waterfall hikes", "Homestay experience"),
            List.of("nature", "relaxed", "adventure"),
            "https://upload.wikimedia.org/wikipedia/commons/thumb/d/dd/Himalayn_National_Park_01.jpg/960px-Himalayn_National_Park_01.jpg",
            true  // hidden gem
        ));

        list.add(new Destination(
            "ziro-valley",
            "Ziro Valley",
            "Arunachal Pradesh",
            "A UNESCO World Heritage nominee. Rice paddies, pine-clad hills, and the fascinating Apatani tribal culture where nose plugs and tattoos tell ancient stories.",
            "Mar – Oct",
            "₹6,000 – ₹15,000",
            List.of("Apatani village visits", "Ziro Music Festival", "Rice field walks", "Bird watching", "Talley Valley trek", "Homestays"),
            List.of("culture", "nature", "adventure"),
            "https://upload.wikimedia.org/wikipedia/commons/thumb/1/1e/A_cross_section_of_luch_green_valley_of_Ziro.jpg/960px-A_cross_section_of_luch_green_valley_of_Ziro.jpg",
            true  // hidden gem
        ));

        list.add(new Destination(
            "majuli-island",
            "Majuli Island",
            "Assam",
            "The world's largest river island on the Brahmaputra. Neo-Vaishnavite Sattra monasteries, mask-making, bihu dance performances, and untouched wetland biodiversity.",
            "Nov – Mar",
            "₹4,000 – ₹10,000",
            List.of("Sattra monastery visits", "Mask & craft workshops", "Bihu dance", "Bird watching", "Ferry rides", "Village cycling"),
            List.of("culture", "nature", "relaxed"),
            "https://upload.wikimedia.org/wikipedia/commons/thumb/c/cb/Doriya_River_of_Majuli.jpg/960px-Doriya_River_of_Majuli.jpg",
            true  // hidden gem
        ));

        list.add(new Destination(
            "chopta",
            "Chopta",
            "Uttarakhand",
            "Mini Switzerland of Uttarakhand. Meadows of rhododendron and oak, the Tungnath temple – highest Shiva shrine in the world – and an off-season that remains blissfully crowd-free.",
            "Apr – Jun, Nov – Jan",
            "₹4,000 – ₹10,000",
            List.of("Tungnath Temple trek", "Chandrashila Peak", "Snow trekking", "Bird watching", "Deoria Tal", "Stargazing"),
            List.of("nature", "adventure", "relaxed"),
            "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3f/Chopta%2C_starting_point_for_treks_to_Tungnath_and_Chandrashila.jpg/960px-Chopta%2C_starting_point_for_treks_to_Tungnath_and_Chandrashila.jpg",
            true  // hidden gem
        ));

        list.add(new Destination(
            "hampi",
            "Hampi",
            "Karnataka",
            "A surreal boulder-strewn landscape that was once the capital of the Vijayanagara Empire. Thousand-year-old temples, ancient market streets, and a spiritually charged atmosphere.",
            "Oct – Feb",
            "₹3,000 – ₹10,000",
            List.of("Virupaksha Temple", "Stone chariot", "Hampi bazaar ruins", "Boulder hopping", "Coracle ride", "Sunset at Matanga Hill"),
            List.of("culture", "adventure", "nature"),
            "https://upload.wikimedia.org/wikipedia/commons/thumb/d/dd/Wide_angle_of_Galigopuram_of_Virupaksha_Temple%2C_Hampi_%2804%29_%28cropped%29.jpg/960px-Wide_angle_of_Galigopuram_of_Virupaksha_Temple%2C_Hampi_%2804%29_%28cropped%29.jpg",
            false
        ));

        list.add(new Destination(
            "andaman",
            "Andaman & Nicobar Islands",
            "Andaman & Nicobar",
            "Pristine tropical paradise in the Bay of Bengal. Turquoise coral-fringed lagoons, bioluminescent beaches at night, WWII history at Cellular Jail, and world-class scuba diving.",
            "Oct – May",
            "₹15,000 – ₹40,000",
            List.of("Scuba diving", "Snorkelling", "Bioluminescent kayaking", "Cellular Jail tour", "Elephant Beach", "Sea walking"),
            List.of("romantic", "adventure", "relaxed", "nature"),
            "https://upload.wikimedia.org/wikipedia/commons/thumb/2/2f/The_Coral_Reef_at_the_Andaman_Islands.jpg/960px-The_Coral_Reef_at_the_Andaman_Islands.jpg",
            false
        ));

        return list;
    }
}
