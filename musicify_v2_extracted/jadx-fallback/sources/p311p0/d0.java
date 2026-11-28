package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f67587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p311p0.D f67588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p311p0.B f67589c;

    public d0(boolean r1, p311p0.D r2, p311p0.B r3) {
            r0 = this;
            r0.<init>()
            r0.f67587a = r1
            r0.f67588b = r2
            r0.f67589c = r3
            return
    }

    public final p311p0.EnumC5631n a() {
            r1 = this;
            p0.B r1 = r1.f67589c
            int r0 = r1.f67491a
            int r1 = r1.f67492b
            if (r0 >= r1) goto Lb
            p0.n r1 = p311p0.EnumC5631n.NOT_CROSSED
            return r1
        Lb:
            if (r0 <= r1) goto L10
            p0.n r1 = p311p0.EnumC5631n.CROSSED
            return r1
        L10:
            p0.n r1 = p311p0.EnumC5631n.COLLAPSED
            return r1
    }

    public final boolean b(p311p0.d0 r3) {
            r2 = this;
            p0.D r0 = r2.f67588b
            if (r0 == 0) goto L1f
            if (r3 == 0) goto L1f
            boolean r0 = r2.f67587a
            boolean r1 = r3.f67587a
            if (r0 != r1) goto L1f
            p0.B r2 = r2.f67589c
            p0.B r3 = r3.f67589c
            int r0 = r2.f67491a
            int r1 = r3.f67491a
            if (r0 != r1) goto L1f
            int r2 = r2.f67492b
            int r3 = r3.f67492b
            if (r2 == r3) goto L1d
            goto L1f
        L1d:
            r2 = 0
            return r2
        L1f:
            r2 = 1
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SingleSelectionLayout(isStartHandle="
            r0.<init>(r1)
            boolean r1 = r2.f67587a
            r0.append(r1)
            java.lang.String r1 = ", crossed="
            r0.append(r1)
            p0.n r1 = r2.a()
            r0.append(r1)
            java.lang.String r1 = ", info=\n\t"
            r0.append(r1)
            p0.B r2 = r2.f67589c
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
