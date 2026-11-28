package p808p1;

import android.view.MotionEvent;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: renamed from: p1.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21400L0 {

    /* JADX INFO: renamed from: a */
    public static final C21400L0 f69499a = new C21400L0();

    /* JADX INFO: renamed from: a */
    public final boolean m28152a(MotionEvent motionEvent, int i10) {
        return (Float.floatToRawIntBits(motionEvent.getRawX(i10)) & Log.LOG_LEVEL_OFF) < 2139095040 && (Float.floatToRawIntBits(motionEvent.getRawY(i10)) & Log.LOG_LEVEL_OFF) < 2139095040;
    }
}
