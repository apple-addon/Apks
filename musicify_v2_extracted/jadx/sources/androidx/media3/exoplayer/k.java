package androidx.media3.exoplayer;

import I3.C1290k;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface k {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    static boolean c(int i10, boolean z10) {
        int i11 = i10 & 7;
        if (i11 != 4) {
            return z10 && i11 == 3;
        }
        return true;
    }

    static int e(int i10, int i11, int i12, int i13) {
        return i10 | i11 | i12 | 128 | i13;
    }

    int a(r rVar) throws C1290k;

    String getName();

    int supportsMixedMimeTypeAdaptation() throws C1290k;
}
