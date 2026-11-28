package X2;

/* JADX INFO: renamed from: X2.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2701c {
    public static X2.s a(X2.s r1, X2.E r2, X2.C2704f r3, int r4) {
            r0 = r4 & 2
            if (r0 == 0) goto L6
            r0 = 2
            goto L7
        L6:
            r0 = 0
        L7:
            r4 = r4 & 4
            if (r4 == 0) goto Lc
            r3 = 0
        Lc:
            X2.d$b r4 = new X2.d$b
            r4.<init>(r2, r0, r3)
            X2.s r1 = r1.d(r4)
            return r1
    }
}
