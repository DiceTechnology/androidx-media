/*
 * Copyright (C) 2026 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package androidx.media3.exoplayer.dash.manifest;

import androidx.annotation.Nullable;
import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;

/**
 * The DASH {@code AdaptationSet@selectionPriority} of a track, carried in {@link
 * Format#customData}.
 *
 * <p>The parser only attaches it when the manifest declares the attribute. Higher values are
 * preferred. The parser does not act on the value: choosing a track from it is left to the app.
 *
 * <p>Read it from the formats in {@code Player.getCurrentTracks()}. Formats that come from the
 * decoder (for example {@code Player.getAudioFormat()}) do not carry it.
 */
@UnstableApi
public final class DashSelectionPriority {

  /** The value of {@code @selectionPriority}. Never negative. */
  public final int value;

  public DashSelectionPriority(int value) {
    this.value = value;
  }

  /**
   * Returns the {@link DashSelectionPriority} attached to {@code format}, or null if the format
   * has none (because it isn't from a DASH manifest, or the manifest didn't declare the
   * attribute).
   */
  @Nullable
  public static DashSelectionPriority fromFormat(Format format) {
    return format.customData instanceof DashSelectionPriority
        ? (DashSelectionPriority) format.customData
        : null;
  }

  /**
   * Returns the {@code @selectionPriority} of {@code format}, or {@link
   * AdaptationSet#DEFAULT_SELECTION_PRIORITY} (1, the DASH default) if it has none.
   */
  public static int getValue(Format format) {
    @Nullable DashSelectionPriority priority = fromFormat(format);
    return priority != null ? priority.value : AdaptationSet.DEFAULT_SELECTION_PRIORITY;
  }

  @Override
  public boolean equals(@Nullable Object obj) {
    if (this == obj) {
      return true;
    }
    if (obj == null || getClass() != obj.getClass()) {
      return false;
    }
    return value == ((DashSelectionPriority) obj).value;
  }

  @Override
  public int hashCode() {
    return value;
  }

  @Override
  public String toString() {
    return "DashSelectionPriority(" + value + ")";
  }
}
