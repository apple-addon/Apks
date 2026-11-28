package K;

/* JADX INFO: renamed from: K.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1539i0 {
    public static final O0.i a(O0.i r0, boolean r1, Q.k r2) {
            if (r1 == 0) goto L8
            K.h0 r1 = new K.h0
            r1.<init>(r2)
            goto La
        L8:
            O0.i$a r1 = O0.i.a.f14365a
        La:
            O0.i r0 = r0.d1(r1)
            return r0
    }

    public static /* synthetic */ O0.i b(O0.i r0, Q.k r1, int r2) {
            r2 = r2 & 2
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r2 = 1
            O0.i r0 = a(r0, r2, r1)
            return r0
    }
}
