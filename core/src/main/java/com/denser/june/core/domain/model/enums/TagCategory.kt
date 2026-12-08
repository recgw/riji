package com.denser.june.core.domain.model.enums

import com.denser.june.core.R

enum class TagCategory(
    val labelRes: Int,
    val singularLabelRes: Int,
    val prefix: String?,
    val iconRes: Int,
    val filledIconRes: Int,
    val emptyMessageRes: Int,
    val descriptionRes: Int
) {
    Spaces(
        labelRes = R.string.ui_tag_spaces,
        singularLabelRes = R.string.ui_tag_space,
        prefix = null,
        iconRes = R.drawable.view_cozy_24px,
        filledIconRes = R.drawable.view_cozy_24px_fill,
        emptyMessageRes = R.string.spaces_empty_msg,
        descriptionRes = R.string.spaces_desc
    ),
    People(
        labelRes = R.string.ui_tag_people,
        singularLabelRes = R.string.ui_tag_person,
        prefix = "@",
        iconRes = R.drawable.groups_24px,
        filledIconRes = R.drawable.groups_24px_fill,
        emptyMessageRes = R.string.people_empty_msg,
        descriptionRes = R.string.people_desc
    ),
    Topics(
        labelRes = R.string.ui_tag_topics,
        singularLabelRes = R.string.ui_tag_topic,
        prefix = "#",
        iconRes = R.drawable.cards_stack_24px,
        filledIconRes = R.drawable.cards_stack_24px_fill,
        emptyMessageRes = R.string.topics_empty_msg,
        descriptionRes = R.string.topics_desc
    );

    fun defaultShape(): TagShape = when (this) {
        Spaces -> TagShape.SQUARE
        People -> TagShape.CIRCLE
        Topics -> TagShape.SUNNY
    }

    companion object {
        fun fromTag(tag: String): TagCategory = when {
            tag.startsWith("@") -> People
            tag.startsWith("#") -> Topics
            else -> Spaces
        }

        fun fromName(name: String?, fallbackTag: String): TagCategory =
            entries.firstOrNull { it.name == name } ?: fromTag(fallbackTag)
    }
}
