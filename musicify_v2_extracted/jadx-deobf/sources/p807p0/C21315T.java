package p807p0;

import com.apple.android.music.library3.librarypin.C13018p;
import p985z1.C25659Q;
import p985z1.C25664W;

/* JADX INFO: renamed from: p0.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21315T {
    /* JADX INFO: renamed from: a */
    public static final C21329d0 m28070a(C25659Q c25659q, int i10, int i11, int i12, long j10, boolean z10, boolean z11) {
        C21300D c21300d;
        if (z10) {
            c21300d = null;
        } else {
            int i13 = C25664W.f88246c;
            int i14 = (int) (j10 >> 32);
            int i15 = (int) (4294967295L & j10);
            c21300d = new C21300D(new C21300D.a(C13018p.m16746i(c25659q, i14), i14, 1L), new C21300D.a(C13018p.m16746i(c25659q, i15), i15, 1L), C25664W.m31992h(j10));
        }
        return new C21329d0(z11, c21300d, new C21297B(i10, i11, i12, c25659q));
    }
}
