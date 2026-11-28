package androidx.media3.exoplayer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface k {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    static boolean c(int r1, boolean r2) {
            r1 = r1 & 7
            r0 = 4
            if (r1 == r0) goto Ld
            if (r2 == 0) goto Lb
            r2 = 3
            if (r1 != r2) goto Lb
            goto Ld
        Lb:
            r1 = 0
            return r1
        Ld:
            r1 = 1
            return r1
    }

    static int e(int r0, int r1, int r2, int r3) {
            r0 = r0 | r1
            r0 = r0 | r2
            r0 = r0 | 128(0x80, float:1.8E-43)
            r0 = r0 | r3
            return r0
    }

    int a(p509z3.r r1) throws I3.C1290k;

    java.lang.String getName();

    int supportsMixedMimeTypeAdaptation() throws I3.C1290k;
}
