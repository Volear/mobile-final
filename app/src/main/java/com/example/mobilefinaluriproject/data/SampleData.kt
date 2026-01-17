package com.example.mobilefinaluriproject.data

object SampleData {
    fun getAquaticAnimals(): List<Animal> {
        return listOf(
            Animal(1, "Clownfish", "Fish", "Colorful fish known for living in sea anemones. They have a symbiotic relationship with their host anemone.", "Coral reefs in warm waters", "🐠"),
            Animal(2, "Blue Whale", "Mammal", "The largest animal ever known to have lived on Earth. They can grow up to 100 feet long and weigh as much as 200 tons.", "Open oceans worldwide", "🐋"),
            Animal(3, "Sea Turtle", "Reptile", "Ancient marine reptiles that have been swimming in our oceans for over 100 million years. They migrate thousands of miles.", "Tropical and subtropical oceans", "🐢"),
            Animal(4, "Octopus", "Invertebrate", "Highly intelligent cephalopods with eight arms and three hearts. They can change color and shape to camouflage.", "Ocean floors and coral reefs", "🐙"),
            Animal(5, "Dolphin", "Mammal", "Intelligent marine mammals known for their playful behavior and complex social structures. They use echolocation to navigate.", "Oceans and seas worldwide", "🐬"),
            Animal(6, "Seahorse", "Fish", "Unique fish where males carry and give birth to babies. They have a prehensile tail and can change colors.", "Shallow tropical waters", "🐴"),
            Animal(7, "Jellyfish", "Invertebrate", "Ancient creatures that have existed for over 500 million years. They are 95% water and have no brain or heart.", "All oceans from surface to deep sea", "🪼"),
            Animal(8, "Shark", "Fish", "Apex predators that have survived for over 400 million years. They have excellent senses and play a crucial role in marine ecosystems.", "Oceans worldwide", "🦈")
        )
    }
}