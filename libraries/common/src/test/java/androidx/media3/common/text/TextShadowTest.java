package androidx.media3.common.text;

import static com.google.common.truth.Truth.assertThat;

import android.graphics.Color;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import com.google.common.collect.ImmutableList;
import org.junit.Test;
import org.junit.runner.RunWith;

/** Tests for {@link TextShadow}. */
@RunWith(AndroidJUnit4.class)
public class TextShadowTest {

  @Test
  public void cueWithTextShadow_roundTripViaBundle_isEqual() {
    Cue cue = createCue(Color.BLACK);

    Cue cueFromBundle = Cue.fromBundle(cue.toSerializableBundle());

    assertThat(cueFromBundle.textShadow).isEqualTo(cue.textShadow);
    assertThat(cueFromBundle).isEqualTo(cue);
    assertThat(cueFromBundle.hashCode()).isEqualTo(cue.hashCode());
  }

  @Test
  public void cueWithDifferentTextShadow_isNotEqual() {
    assertThat(createCue(Color.BLACK)).isNotEqualTo(createCue(Color.RED));
  }

  private static Cue createCue(int shadowColor) {
    return new Cue.Builder()
        .setText("text")
        .setTextShadow(
            new TextShadow(ImmutableList.of(new TextShadow.Component(1, 2, 3, shadowColor))))
        .build();
  }
}
