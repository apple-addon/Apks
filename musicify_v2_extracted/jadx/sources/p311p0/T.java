package p311p0;

import com.apple.android.music.library3.librarypin.p;
import p507z1.Q;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T {
    public static final d0 a(Q q2, int i10, int i11, int i12, long j10, boolean z10, boolean z11) {
        D d10;
        if (z10) {
            d10 = null;
        } else {
            int i13 = W.f86328c;
            int i14 = (int) (j10 >> 32);
            int i15 = (int) (4294967295L & j10);
            d10 = new D(new D.a(p.i(q2, i14), i14, 1L), new D.a(p.i(q2, i15), i15, 1L), W.h(j10));
        }
        return new d0(z11, d10, new B(i10, i11, i12, q2));
    }
}
