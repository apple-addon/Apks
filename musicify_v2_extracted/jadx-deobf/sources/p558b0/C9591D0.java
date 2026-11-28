package p558b0;

import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: renamed from: b0.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9591D0 {

    /* JADX INFO: renamed from: a */
    public Integer f34711a;

    /* JADX INFO: renamed from: a */
    public final Integer m13968a(KeyEvent keyEvent) {
        int unicodeChar = keyEvent.getUnicodeChar();
        if ((Integer.MIN_VALUE & unicodeChar) != 0) {
            this.f34711a = Integer.valueOf(unicodeChar & Log.LOG_LEVEL_OFF);
            return null;
        }
        Integer num = this.f34711a;
        if (num == null) {
            return Integer.valueOf(unicodeChar);
        }
        this.f34711a = null;
        Integer numValueOf = Integer.valueOf(KeyCharacterMap.getDeadChar(num.intValue(), unicodeChar));
        Integer num2 = numValueOf.intValue() != 0 ? numValueOf : null;
        if (num2 != null) {
            unicodeChar = num2.intValue();
        }
        return Integer.valueOf(unicodeChar);
    }
}
