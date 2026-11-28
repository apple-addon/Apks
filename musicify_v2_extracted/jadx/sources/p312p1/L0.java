package p312p1;

import android.view.MotionEvent;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final L0 f67815a = new L0();

    public final boolean a(MotionEvent motionEvent, int i10) {
        return (Float.floatToRawIntBits(motionEvent.getRawX(i10)) & Log.LOG_LEVEL_OFF) < 2139095040 && (Float.floatToRawIntBits(motionEvent.getRawY(i10)) & Log.LOG_LEVEL_OFF) < 2139095040;
    }
}
