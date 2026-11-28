package p248lh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f64523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p248lh.j f64524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f64525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f64526d;

    public l(java.lang.Object r1, p248lh.j r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f64523a = r1
            r0.f64524b = r2
            r0.f64525c = r3
            r1 = 1
            r0.f64526d = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof p248lh.l
            r1 = 0
            if (r0 == 0) goto L19
            lh.l r4 = (p248lh.l) r4
            java.lang.Object r0 = r4.f64523a
            java.lang.Object r2 = r3.f64523a
            if (r2 != r0) goto L19
            lh.j r3 = r3.f64524b
            lh.j r4 = r4.f64524b
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L19
            r3 = 1
            return r3
        L19:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            java.lang.Object r0 = r1.f64523a
            int r0 = r0.hashCode()
            lh.j r1 = r1.f64524b
            java.lang.String r1 = r1.f64520d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }
}
