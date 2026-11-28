package p004a1;

import V0.C2558y;
import V0.W;
import android.graphics.BlurMaskFilter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static void a(W w, int i10, BlurMaskFilter blurMaskFilter, int i11) {
        long j10 = C2558y.f23304b;
        if ((i11 & 2) != 0) {
            i10 = 3;
        }
        if ((i11 & 4) != 0) {
            blurMaskFilter = null;
        }
        int i12 = (i11 & 8) != 0 ? 0 : 1;
        w.c(j10);
        w.e(i10);
        w.i(i12);
        w.d().setMaskFilter(blurMaskFilter);
    }
}
