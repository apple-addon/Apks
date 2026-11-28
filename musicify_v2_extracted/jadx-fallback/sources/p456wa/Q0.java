package p456wa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Q0 implements p456wa.B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f81975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f81976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f81977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f81978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f81979e;

    public Q0(int r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f81975a = r2
            r0.f81976b = r1
            r0.f81977c = r5
            r0.f81978d = r3
            r0.f81979e = r4
            return
    }

    @Override // p456wa.B0
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f81979e
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p456wa.Q0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            wa.Q0 r5 = (p456wa.Q0) r5
            java.lang.String r1 = r5.f81975a
            java.lang.String r3 = r4.f81975a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.f81976b
            int r3 = r5.f81976b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            boolean r1 = r4.f81977c
            boolean r3 = r5.f81977c
            if (r1 == r3) goto L25
            return r2
        L25:
            java.lang.String r1 = r4.f81978d
            java.lang.String r3 = r5.f81978d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L30
            return r2
        L30:
            java.lang.String r4 = r4.f81979e
            java.lang.String r5 = r5.f81979e
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L3b
            return r2
        L3b:
            return r0
    }

    @Override // p456wa.B0
    public final java.lang.String getDisplayName() {
            r0 = this;
            java.lang.String r0 = r0.f81978d
            return r0
    }

    @Override // p456wa.B0
    public final java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f81975a
            return r0
    }

    @Override // p456wa.B0
    public final int getYear() {
            r0 = this;
            int r0 = r0.f81976b
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f81975a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f81976b
            int r0 = I.W.a(r2, r0, r1)
            boolean r2 = r3.f81977c
            int r0 = F9.j.b(r0, r1, r2)
            java.lang.String r2 = r3.f81978d
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r3 = r3.f81979e
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "YearTab(id="
            r0.<init>(r1)
            java.lang.String r1 = r2.f81975a
            r0.append(r1)
            java.lang.String r1 = ", year="
            r0.append(r1)
            int r1 = r2.f81976b
            r0.append(r1)
            java.lang.String r1 = ", isLatestYear="
            r0.append(r1)
            boolean r1 = r2.f81977c
            r0.append(r1)
            java.lang.String r1 = ", displayName="
            r0.append(r1)
            java.lang.String r1 = r2.f81978d
            r0.append(r1)
            java.lang.String r1 = ", contextDescription="
            r0.append(r1)
            java.lang.String r2 = r2.f81979e
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
