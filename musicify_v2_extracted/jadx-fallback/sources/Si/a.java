package Si;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Set f20654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p426uj.l0 f20655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Si.b f20656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f20657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f20658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.Set<Ei.g0> f20659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p426uj.H f20660g;

    public a(p426uj.l0 r2, Si.b r3, boolean r4, boolean r5, java.util.Set<? extends Ei.g0> r6, p426uj.H r7) {
            r1 = this;
            java.lang.String r0 = "howThisTypeIsUsed"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "flexibility"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "howThisTypeIsUsed"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f20654a = r6
            r1.f20655b = r2
            r1.f20656c = r3
            r1.f20657d = r4
            r1.f20658e = r5
            r1.f20659f = r6
            r1.f20660g = r7
            return
    }

    public /* synthetic */ a(p426uj.l0 r8, boolean r9, boolean r10, java.util.Set r11, int r12) {
            r7 = this;
            Si.b r2 = Si.b.INFLEXIBLE
            r0 = r12 & 4
            r1 = 0
            if (r0 == 0) goto L9
            r3 = r1
            goto La
        L9:
            r3 = r9
        La:
            r9 = r12 & 8
            if (r9 == 0) goto L10
            r4 = r1
            goto L11
        L10:
            r4 = r10
        L11:
            r9 = r12 & 16
            if (r9 == 0) goto L16
            r11 = 0
        L16:
            r5 = r11
            r6 = 0
            r0 = r7
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public static Si.a a(Si.a r7, Si.b r8, boolean r9, java.util.Set r10, p426uj.H r11, int r12) {
            uj.l0 r1 = r7.f20655b
            r0 = r12 & 2
            if (r0 == 0) goto L8
            Si.b r8 = r7.f20656c
        L8:
            r2 = r8
            r8 = r12 & 4
            if (r8 == 0) goto Lf
            boolean r9 = r7.f20657d
        Lf:
            r3 = r9
            boolean r4 = r7.f20658e
            r8 = r12 & 16
            if (r8 == 0) goto L18
            java.util.Set<Ei.g0> r10 = r7.f20659f
        L18:
            r5 = r10
            r8 = r12 & 32
            if (r8 == 0) goto L1f
            uj.H r11 = r7.f20660g
        L1f:
            r6 = r11
            r7.getClass()
            java.lang.String r7 = "howThisTypeIsUsed"
            kotlin.jvm.internal.l.g(r1, r7)
            java.lang.String r7 = "flexibility"
            kotlin.jvm.internal.l.g(r2, r7)
            Si.a r0 = new Si.a
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public final java.util.Set<Ei.g0> b() {
            r0 = this;
            java.util.Set<Ei.g0> r0 = r0.f20659f
            return r0
    }

    public final Si.a c(Si.b r8) {
            r7 = this;
            java.lang.String r0 = "flexibility"
            kotlin.jvm.internal.l.g(r8, r0)
            r4 = 0
            r5 = 0
            r3 = 0
            r6 = 61
            r1 = r7
            r2 = r8
            Si.a r7 = a(r1, r2, r3, r4, r5, r6)
            return r7
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof Si.a
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            Si.a r4 = (Si.a) r4
            uj.H r0 = r4.f20660g
            uj.H r2 = r3.f20660g
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L2c
            uj.l0 r0 = r4.f20655b
            uj.l0 r2 = r3.f20655b
            if (r0 != r2) goto L2c
            Si.b r0 = r4.f20656c
            Si.b r2 = r3.f20656c
            if (r0 != r2) goto L2c
            boolean r0 = r4.f20657d
            boolean r2 = r3.f20657d
            if (r0 != r2) goto L2c
            boolean r4 = r4.f20658e
            boolean r3 = r3.f20658e
            if (r4 != r3) goto L2c
            r3 = 1
            return r3
        L2c:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            uj.H r0 = r3.f20660g
            if (r0 == 0) goto L9
            int r0 = r0.hashCode()
            goto La
        L9:
            r0 = 0
        La:
            int r1 = r0 * 31
            uj.l0 r2 = r3.f20655b
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            int r2 = r2 + r0
            int r0 = r2 * 31
            Si.b r1 = r3.f20656c
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 + r2
            int r0 = r1 * 31
            boolean r2 = r3.f20657d
            int r0 = r0 + r2
            int r0 = r0 + r1
            int r1 = r0 * 31
            boolean r3 = r3.f20658e
            int r1 = r1 + r3
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "JavaTypeAttributes(howThisTypeIsUsed="
            r0.<init>(r1)
            uj.l0 r1 = r2.f20655b
            r0.append(r1)
            java.lang.String r1 = ", flexibility="
            r0.append(r1)
            Si.b r1 = r2.f20656c
            r0.append(r1)
            java.lang.String r1 = ", isRaw="
            r0.append(r1)
            boolean r1 = r2.f20657d
            r0.append(r1)
            java.lang.String r1 = ", isForAnnotationParameter="
            r0.append(r1)
            boolean r1 = r2.f20658e
            r0.append(r1)
            java.lang.String r1 = ", visitedTypeParameters="
            r0.append(r1)
            java.util.Set<Ei.g0> r1 = r2.f20659f
            r0.append(r1)
            java.lang.String r1 = ", defaultType="
            r0.append(r1)
            uj.H r2 = r2.f20660g
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
