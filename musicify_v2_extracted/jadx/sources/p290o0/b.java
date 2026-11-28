package p290o0;

import O1.a;
import com.google.android.exoplayer2.util.Log;
import p024b0.C3021l1;
import p425ui.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final long a(float f10, int i10, long j10, boolean z10) {
        int iH = ((z10 || i10 == 2 || i10 == 4 || i10 == 5) && a.d(j10)) ? a.h(j10) : Log.LOG_LEVEL_OFF;
        if (a.j(j10) != iH) {
            iH = j.h(C3021l1.a(f10), a.j(j10), iH);
        }
        return a.C0145a.b(0, iH, 0, a.g(j10));
    }
}
