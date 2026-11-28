package Od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends Od.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f15016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Hd.u f15017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Hd.p f15018c;

    public b(long r1, Hd.u r3, Hd.p r4) {
            r0 = this;
            r0.<init>()
            r0.f15016a = r1
            if (r3 == 0) goto L16
            r0.f15017b = r3
            if (r4 == 0) goto Le
            r0.f15018c = r4
            return
        Le:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null event"
            r0.<init>(r1)
            throw r0
        L16:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null transportContext"
            r0.<init>(r1)
            throw r0
    }

    @Override // Od.f
    public final Hd.p a() {
            r0 = this;
            Hd.p r0 = r0.f15018c
            return r0
    }

    @Override // Od.f
    public final long b() {
            r2 = this;
            long r0 = r2.f15016a
            return r0
    }

    @Override // Od.f
    public final Hd.u c() {
            r0 = this;
            Hd.u r0 = r0.f15017b
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L3
            goto L2b
        L3:
            boolean r0 = r5 instanceof Od.f
            if (r0 == 0) goto L2d
            Od.f r5 = (Od.f) r5
            long r0 = r5.b()
            long r2 = r4.f15016a
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L2d
            Hd.u r0 = r4.f15017b
            Hd.u r1 = r5.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L2d
            Hd.p r4 = r4.f15018c
            Hd.p r5 = r5.a()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L2d
        L2b:
            r4 = 1
            return r4
        L2d:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r5 = this;
            r0 = 32
            long r1 = r5.f15016a
            long r3 = r1 >>> r0
            long r0 = r3 ^ r1
            int r0 = (int) r0
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            Hd.u r2 = r5.f15017b
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            Hd.p r5 = r5.f15018c
            int r5 = r5.hashCode()
            r5 = r5 ^ r0
            return r5
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PersistedEvent{id="
            r0.<init>(r1)
            long r1 = r3.f15016a
            r0.append(r1)
            java.lang.String r1 = ", transportContext="
            r0.append(r1)
            Hd.u r1 = r3.f15017b
            r0.append(r1)
            java.lang.String r1 = ", event="
            r0.append(r1)
            Hd.p r3 = r3.f15018c
            r0.append(r3)
            java.lang.String r3 = "}"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
