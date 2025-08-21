import org.junit.Assert.*
import org.junit.Test
import ru.netology.main

class test {

    @Test
    fun `Mastercard and Maestro with amount between 30000 and 75000 should have zero commission`() {
        assertEquals(0.0, main(50000.0, "Mastercard"))
        assertEquals(0.0, main(30000.0, "Maestro"))
        assertEquals(0.0, main(75000.0, "Mastercard"))
    }

    @Test
    fun `Mastercard and Maestro with amount outside 30000 to 75000 should have commission 0.6% + 20`() {
        assertEquals(20.0, main(29999.0, "Mastercard"))
        assertEquals(20.0, main(75001.0, "Maestro"))
        assertEquals(20.0, main(10000.0, "Mastercard"))
    }

    @Test
    fun `Visa and Мир should have commission 0.75% + 35`() {
        assertEquals(35.0, main(10000.0, "Visa"))
        assertEquals(35.0, main(10000.0, "Мир"))
        assertEquals(35.0, main(50000.0, "Visa"))
    }

    @Test
    fun `VK Pay should have zero commission`() {
        assertEquals(0.0, main(10000.0, "VK Pay"))
        assertEquals(0.0, main(50000.0, "VK Pay"))
    }

    @Test(expected = IllegalArgumentException::class)
    fun `Unsupported card type should throw exception`() {
        main(10000.0, "Unknown")
    }
}