package D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static final D1.i a(android.content.Context r4) {
            D1.i r0 = new D1.i
            Bi.e r1 = new Bi.e
            r1.<init>(r4)
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 31
            if (r2 < r3) goto L14
            D1.q r2 = D1.q.f2522a
            int r4 = r2.a(r4)
            goto L15
        L14:
            r4 = 0
        L15:
            D1.a r2 = new D1.a
            r2.<init>(r4)
            r0.<init>(r1, r2)
            return r0
    }
}
