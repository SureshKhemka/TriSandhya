package com.trisandhya.sunrisealarm.alarm

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.time.ZonedDateTime

class UnansweredRingTest {

    private val event = ZonedDateTime.parse("2026-12-26T18:01:00-05:00")

    private fun next(ringStart: ZonedDateTime, snooze: Int) =
        SandhyaScheduler.nextUnansweredRing(ringStart, event, snooze)

    @Test
    fun `repeats at the snooze interval counted from when the ring started`() {
        val first = event.minusMinutes(10)
        val second = next(first, 5)!!
        assertEquals(event.minusMinutes(5), second)
        assertEquals(event, next(second, 5))
    }

    @Test
    fun `a one minute snooze does not overlap the ring still in progress`() {
        val start = event.minusMinutes(10)
        assertEquals(start.plusMinutes(2), next(start, 1))
    }

    @Test
    fun `stops an hour after the event`() {
        assertEquals(event.plusMinutes(60), next(event.plusMinutes(55), 5))
        assertNull(next(event.plusMinutes(56), 5))
    }
}
