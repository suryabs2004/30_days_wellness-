package com.example.thirtydays_wellness.data

import com.example.thirtydays_wellness.R
import com.example.thirtydays_wellness.model.WellnessDay

object WellnessRepository {
    val days = listOf(
        WellnessDay(1, R.string.day_1_title, R.string.day_1_description, R.drawable.drink_water), // Missing: drink_water
        WellnessDay(2, R.string.day_2_title, R.string.day_2_description, R.drawable.take_a_walk),
        WellnessDay(3, R.string.day_3_title, R.string.day_3_description, R.drawable.meditate),
        WellnessDay(4, R.string.day_4_title, R.string.day_4_description, R.drawable.healthy_snack),
        WellnessDay(5, R.string.day_5_title, R.string.day_5_description, R.drawable.stretch),
        WellnessDay(6, R.string.day_6_title, R.string.day_6_description, R.drawable.read_a_book),
        WellnessDay(7, R.string.day_7_title, R.string.day_7_description, R.drawable.gratitude_journal),
        WellnessDay(8, R.string.day_8_title, R.string.day_8_description, R.drawable.digital_tetox),
        WellnessDay(9, R.string.day_9_title, R.string.day_9_description, R.drawable.try_a_new_recepie),
        WellnessDay(10, R.string.day_10_title, R.string.day_10_description, R.drawable.call_a_friend),
        WellnessDay(11, R.string.day_11_title, R.string.day_11_description, R.drawable.listen_to_music),
        WellnessDay(12, R.string.day_12_title, R.string.day_12_description, R.drawable.get_enough_sleep),
        WellnessDay(13, R.string.day_13_title, R.string.day_13_description, R.drawable.deep_breathing),
        WellnessDay(14, R.string.day_14_title, R.string.day_14_description,
            R.drawable.tidy_your_space
        ), // Missing: tidy_space
        WellnessDay(15, R.string.day_15_title, R.string.day_15_description, R.drawable.go_offline),
        WellnessDay(16, R.string.day_16_title, R.string.day_16_description, R.drawable.write_a_letter),
        WellnessDay(17, R.string.day_17_title, R.string.day_17_description, R.drawable.learn_something_new),
        WellnessDay(18, R.string.day_18_title, R.string.day_18_description, R.drawable.practise_mindfulness),
        WellnessDay(19, R.string.day_19_title, R.string.day_19_description, R.drawable.eat_more_green),
        WellnessDay(20, R.string.day_20_title, R.string.day_20_description, R.drawable.limit_caffeine),
        WellnessDay(21, R.string.day_21_title, R.string.day_21_description, R.drawable.do_something_kind),
        WellnessDay(22, R.string.day_22_title, R.string.day_22_description, R.drawable.yoga),
        WellnessDay(23, R.string.day_23_title, R.string.day_23_description, R.drawable.posivite__affirmations),
        WellnessDay(24, R.string.day_24_title, R.string.day_24_description, R.drawable.plan_your_week),
        WellnessDay(25, R.string.day_25_title, R.string.day_25_description, R.drawable.drink_herbal_tea),
        WellnessDay(26, R.string.day_26_title, R.string.day_26_description, R.drawable.no_sugar_day),
        WellnessDay(27, R.string.day_27_title, R.string.day_27_description, R.drawable.visit_a_park),
        WellnessDay(28, R.string.day_28_title, R.string.day_28_description,
            R.drawable.organize_photos
        ), // Missing: organize_photos
        WellnessDay(29, R.string.day_29_title, R.string.day_29_description, R.drawable.set_a_goal),
        WellnessDay(30, R.string.day_30_title, R.string.day_30_description, R.drawable.celebrate)
    )
}
