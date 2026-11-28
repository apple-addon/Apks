package p394t4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p implements Z3.J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Yf.a f76063b;

    public p(int r2, int[] r3) {
            r1 = this;
            r1.<init>()
            r1.f76062a = r2
            if (r3 == 0) goto L1a
            Yf.a r2 = Yf.a.f26975c
            int r2 = r3.length
            if (r2 != 0) goto Lf
            Yf.a r2 = Yf.a.f26975c
            goto L1c
        Lf:
            Yf.a r2 = new Yf.a
            int r0 = r3.length
            int[] r3 = java.util.Arrays.copyOf(r3, r0)
            r2.<init>(r3)
            goto L1c
        L1a:
            Yf.a r2 = Yf.a.f26975c
        L1c:
            r1.f76063b = r2
            return
    }

    public final java.lang.String toString() {
            r4 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            Yf.a r1 = r4.f76063b
            int r2 = r1.f26977b
            r0.<init>(r2)
            r2 = 0
        La:
            int r3 = r1.f26977b
            if (r2 >= r3) goto L1c
            int r3 = r1.a(r2)
            java.lang.String r3 = C3.d0.b0(r3)
            r0.add(r3)
            int r2 = r2 + 1
            goto La
        L1c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "UnsupportedBrands{major="
            r1.<init>(r2)
            int r4 = r4.f76062a
            java.lang.String r4 = C3.d0.b0(r4)
            r1.append(r4)
            java.lang.String r4 = ", compatible="
            r1.append(r4)
            r1.append(r0)
            java.lang.String r4 = "}"
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            return r4
    }
}
