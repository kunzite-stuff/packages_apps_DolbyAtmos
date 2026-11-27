/*
 * Copyright (C) 2024 Paranoid Android
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package co.aospa.dolby.preference

import android.content.Context
import android.util.AttributeSet
import android.widget.ImageView
import androidx.preference.PreferenceViewHolder
import co.aospa.dolby.R

/**
 * Chooser for a setting with ordered levels (dialogue enhancer, stereo widening). Opens the list
 * dialog from [DolbyListPreference] and shows only a chevron on the right side, aligned with the
 * profile card chevron, to indicate that more options are available. The current level is shown
 * in the summary.
 */
class DolbyLevelPreference(context: Context, attrs: AttributeSet?) :
    DolbyListPreference(context, attrs) {

    init {
        widgetLayoutResource = R.layout.dolby_chevron_layout
    }

    override fun onBindViewHolder(holder: PreferenceViewHolder) {
        super.onBindViewHolder(holder)
        (holder.findViewById(R.id.dolby_chevron) as? ImageView)?.apply {
            setImageDrawable(
                tinted(R.drawable.ic_chevron_down, themeColor(android.R.attr.textColorSecondary))
            )
            alpha = if (isEnabled) 1f else DISABLED_ALPHA
        }
    }

    companion object {
        private const val DISABLED_ALPHA = 0.38f
    }
}
