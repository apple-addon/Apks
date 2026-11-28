package Zg;

/* JADX INFO: renamed from: Zg.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2818j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Zg.EnumC2817i f28519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zg.EnumC2817i f28520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f28521c;

    public C2818j() {
            r3 = this;
            Zg.i r0 = Zg.EnumC2817i.COLLECTION_SDK_NOT_INSTALLED
            r1 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r3.<init>(r0, r0, r1)
            return
    }

    public C2818j(Zg.EnumC2817i r2, Zg.EnumC2817i r3, double r4) {
            r1 = this;
            java.lang.String r0 = "performance"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "crashlytics"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f28519a = r2
            r1.f28520b = r3
            r1.f28521c = r4
            return
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof Zg.C2818j
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Zg.j r6 = (Zg.C2818j) r6
            Zg.i r1 = r6.f28519a
            Zg.i r3 = r5.f28519a
            if (r3 == r1) goto L13
            return r2
        L13:
            Zg.i r1 = r5.f28520b
            Zg.i r3 = r6.f28520b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            double r3 = r5.f28521c
            double r5 = r6.f28521c
            int r5 = java.lang.Double.compare(r3, r5)
            if (r5 == 0) goto L25
            return r2
        L25:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            Zg.i r0 = r4.f28519a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            Zg.i r1 = r4.f28520b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            double r2 = r4.f28521c
            int r4 = java.lang.Double.hashCode(r2)
            int r4 = r4 + r1
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DataCollectionStatus(performance="
            r0.<init>(r1)
            Zg.i r1 = r3.f28519a
            r0.append(r1)
            java.lang.String r1 = ", crashlytics="
            r0.append(r1)
            Zg.i r1 = r3.f28520b
            r0.append(r1)
            java.lang.String r1 = ", sessionSamplingRate="
            r0.append(r1)
            double r1 = r3.f28521c
            r0.append(r1)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
