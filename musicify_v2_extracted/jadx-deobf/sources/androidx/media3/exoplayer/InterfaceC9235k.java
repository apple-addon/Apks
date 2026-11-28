package androidx.media3.exoplayer;

import p174I3.C2226k;
import p987z3.C25739r;

/* JADX INFO: renamed from: androidx.media3.exoplayer.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC9235k {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: renamed from: c */
    static boolean m13039c(int i10, boolean z10) {
        int i11 = i10 & 7;
        if (i11 != 4) {
            return z10 && i11 == 3;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    static int m13040e(int i10, int i11, int i12, int i13) {
        return i10 | i11 | i12 | 128 | i13;
    }

    /* JADX INFO: renamed from: a */
    int mo5814a(C25739r c25739r) throws C2226k;

    String getName();

    int supportsMixedMimeTypeAdaptation() throws C2226k;
}
