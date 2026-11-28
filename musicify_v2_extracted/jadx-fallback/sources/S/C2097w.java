package S;

/* JADX INFO: renamed from: S.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2097w implements S.InterfaceC2095v, S.InterfaceC2084p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p252m1.N0 f18864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f18865b;

    public C2097w(p252m1.N0 r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f18864a = r1
            r0.f18865b = r2
            return
    }

    @Override // S.InterfaceC2084p
    public final O0.i a(O0.i r3, O0.e r4) {
            r2 = this;
            S.h r2 = new S.h
            p1.G0$a r0 = p312p1.G0.f67799a
            r1 = 0
            r2.<init>(r4, r1, r0)
            O0.i r2 = r3.d1(r2)
            return r2
    }

    @Override // S.InterfaceC2095v
    public final long c() {
            r2 = this;
            long r0 = r2.f18865b
            return r0
    }

    @Override // S.InterfaceC2095v
    public final float d() {
            r3 = this;
            long r0 = r3.f18865b
            boolean r2 = O1.a.d(r0)
            if (r2 == 0) goto L13
            int r0 = O1.a.h(r0)
            m1.N0 r3 = r3.f18864a
            float r3 = r3.q1(r0)
            return r3
        L13:
            r3 = 2139095040(0x7f800000, float:Infinity)
            return r3
    }

    @Override // S.InterfaceC2095v
    public final float e() {
            r3 = this;
            long r0 = r3.f18865b
            boolean r2 = O1.a.c(r0)
            if (r2 == 0) goto L13
            int r0 = O1.a.g(r0)
            m1.N0 r3 = r3.f18864a
            float r3 = r3.q1(r0)
            return r3
        L13:
            r3 = 2139095040(0x7f800000, float:Infinity)
            return r3
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L21
        L3:
            boolean r0 = r3 instanceof S.C2097w
            if (r0 != 0) goto L8
            goto L1f
        L8:
            S.w r3 = (S.C2097w) r3
            m1.N0 r0 = r3.f18864a
            m1.N0 r1 = r2.f18864a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L1f
        L15:
            long r0 = r2.f18865b
            long r2 = r3.f18865b
            boolean r2 = O1.a.b(r0, r2)
            if (r2 != 0) goto L21
        L1f:
            r2 = 0
            return r2
        L21:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            m1.N0 r0 = r3.f18864a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            long r1 = r3.f18865b
            int r3 = java.lang.Long.hashCode(r1)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BoxWithConstraintsScopeImpl(density="
            r0.<init>(r1)
            m1.N0 r1 = r3.f18864a
            r0.append(r1)
            java.lang.String r1 = ", constraints="
            r0.append(r1)
            long r1 = r3.f18865b
            java.lang.String r3 = O1.a.k(r1)
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
