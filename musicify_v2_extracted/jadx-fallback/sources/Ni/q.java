package Ni;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Vi.C2615l f13525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Collection<Ni.EnumC1676b> f13526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f13527c;

    public q(Vi.C2615l r3, java.util.Collection r4) {
            r2 = this;
            Vi.k r0 = Vi.EnumC2614k.NOT_NULL
            Vi.k r1 = r3.f24321a
            if (r1 != r0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            r2.<init>(r3, r4, r0)
            return
    }

    public q(Vi.C2615l r2, java.util.Collection<? extends Ni.EnumC1676b> r3, boolean r4) {
            r1 = this;
            java.lang.String r0 = "qualifierApplicabilityTypes"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f13525a = r2
            r1.f13526b = r3
            r1.f13527c = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Ni.q
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Ni.q r5 = (Ni.q) r5
            Vi.l r1 = r5.f13525a
            Vi.l r3 = r4.f13525a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.util.Collection<Ni.b> r1 = r4.f13526b
            java.util.Collection<Ni.b> r3 = r5.f13526b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            boolean r4 = r4.f13527c
            boolean r5 = r5.f13527c
            if (r4 == r5) goto L29
            return r2
        L29:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            Vi.l r0 = r2.f13525a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.util.Collection<Ni.b> r1 = r2.f13526b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            boolean r2 = r2.f13527c
            int r2 = java.lang.Boolean.hashCode(r2)
            int r2 = r2 + r1
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "JavaDefaultQualifiers(nullabilityQualifier="
            r0.<init>(r1)
            Vi.l r1 = r2.f13525a
            r0.append(r1)
            java.lang.String r1 = ", qualifierApplicabilityTypes="
            r0.append(r1)
            java.util.Collection<Ni.b> r1 = r2.f13526b
            r0.append(r1)
            java.lang.String r1 = ", definitelyNotNull="
            r0.append(r1)
            boolean r2 = r2.f13527c
            r1 = 41
            java.lang.String r2 = I8.a.a(r0, r2, r1)
            return r2
    }
}
