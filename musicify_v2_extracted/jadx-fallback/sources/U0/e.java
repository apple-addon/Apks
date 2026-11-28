package U0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f21749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f21750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f21751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f21752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f21753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f21754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f21755g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f21756h;

    static {
            r3 = 0
            r4 = 0
            r0 = 0
            r1 = 0
            r2 = 0
            Ei.N.b(r0, r1, r2, r3, r4)
            return
    }

    public e(float r1, float r2, float r3, float r4, long r5, long r7, long r9, long r11) {
            r0 = this;
            r0.<init>()
            r0.f21749a = r1
            r0.f21750b = r2
            r0.f21751c = r3
            r0.f21752d = r4
            r0.f21753e = r5
            r0.f21754f = r7
            r0.f21755g = r9
            r0.f21756h = r11
            return
    }

    public final float a() {
            r1 = this;
            float r0 = r1.f21752d
            float r1 = r1.f21750b
            float r0 = r0 - r1
            return r0
    }

    public final float b() {
            r1 = this;
            float r0 = r1.f21751c
            float r1 = r1.f21749a
            float r0 = r0 - r1
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L63
        L3:
            boolean r0 = r5 instanceof U0.e
            if (r0 != 0) goto L8
            goto L61
        L8:
            U0.e r5 = (U0.e) r5
            float r0 = r5.f21749a
            float r1 = r4.f21749a
            int r0 = java.lang.Float.compare(r1, r0)
            if (r0 == 0) goto L15
            goto L61
        L15:
            float r0 = r4.f21750b
            float r1 = r5.f21750b
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L20
            goto L61
        L20:
            float r0 = r4.f21751c
            float r1 = r5.f21751c
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L2b
            goto L61
        L2b:
            float r0 = r4.f21752d
            float r1 = r5.f21752d
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L36
            goto L61
        L36:
            long r0 = r4.f21753e
            long r2 = r5.f21753e
            boolean r0 = U0.a.a(r0, r2)
            if (r0 != 0) goto L41
            goto L61
        L41:
            long r0 = r4.f21754f
            long r2 = r5.f21754f
            boolean r0 = U0.a.a(r0, r2)
            if (r0 != 0) goto L4c
            goto L61
        L4c:
            long r0 = r4.f21755g
            long r2 = r5.f21755g
            boolean r0 = U0.a.a(r0, r2)
            if (r0 != 0) goto L57
            goto L61
        L57:
            long r0 = r4.f21756h
            long r4 = r5.f21756h
            boolean r4 = U0.a.a(r0, r4)
            if (r4 != 0) goto L63
        L61:
            r4 = 0
            return r4
        L63:
            r4 = 1
            return r4
    }

    public final int hashCode() {
            r4 = this;
            float r0 = r4.f21749a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r4.f21750b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r4.f21751c
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r4.f21752d
            int r0 = F9.g.b(r2, r0, r1)
            long r2 = r4.f21753e
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f21754f
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f21755g
            int r0 = F9.h.b(r0, r1, r2)
            long r1 = r4.f21756h
            int r4 = java.lang.Long.hashCode(r1)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r12 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            float r1 = r12.f21749a
            java.lang.String r1 = G4.L.f(r1)
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            float r2 = r12.f21750b
            java.lang.String r2 = G4.L.f(r2)
            r0.append(r2)
            r0.append(r1)
            float r2 = r12.f21751c
            java.lang.String r2 = G4.L.f(r2)
            r0.append(r2)
            r0.append(r1)
            float r1 = r12.f21752d
            java.lang.String r1 = G4.L.f(r1)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            long r1 = r12.f21753e
            long r3 = r12.f21754f
            boolean r5 = U0.a.a(r1, r3)
            r6 = 41
            java.lang.String r7 = "RoundRect(rect="
            long r8 = r12.f21755g
            long r10 = r12.f21756h
            if (r5 == 0) goto Lb0
            boolean r12 = U0.a.a(r3, r8)
            if (r12 == 0) goto Lb0
            boolean r12 = U0.a.a(r8, r10)
            if (r12 == 0) goto Lb0
            r12 = 32
            long r3 = r1 >> r12
            int r12 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r12)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r4
            int r1 = (int) r1
            float r2 = java.lang.Float.intBitsToFloat(r1)
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 != 0) goto L87
            java.lang.String r1 = ", radius="
            java.lang.StringBuilder r0 = H.C1151a.h(r7, r0, r1)
            float r12 = java.lang.Float.intBitsToFloat(r12)
            java.lang.String r12 = G4.L.f(r12)
            r0.append(r12)
            r0.append(r6)
            java.lang.String r12 = r0.toString()
            return r12
        L87:
            java.lang.String r2 = ", x="
            java.lang.StringBuilder r0 = H.C1151a.h(r7, r0, r2)
            float r12 = java.lang.Float.intBitsToFloat(r12)
            java.lang.String r12 = G4.L.f(r12)
            r0.append(r12)
            java.lang.String r12 = ", y="
            r0.append(r12)
            float r12 = java.lang.Float.intBitsToFloat(r1)
            java.lang.String r12 = G4.L.f(r12)
            r0.append(r12)
            r0.append(r6)
            java.lang.String r12 = r0.toString()
            return r12
        Lb0:
            java.lang.String r12 = ", topLeft="
            java.lang.StringBuilder r12 = H.C1151a.h(r7, r0, r12)
            java.lang.String r0 = U0.a.b(r1)
            r12.append(r0)
            java.lang.String r0 = ", topRight="
            r12.append(r0)
            java.lang.String r0 = U0.a.b(r3)
            r12.append(r0)
            java.lang.String r0 = ", bottomRight="
            r12.append(r0)
            java.lang.String r0 = U0.a.b(r8)
            r12.append(r0)
            java.lang.String r0 = ", bottomLeft="
            r12.append(r0)
            java.lang.String r0 = U0.a.b(r10)
            r12.append(r0)
            r12.append(r6)
            java.lang.String r12 = r12.toString()
            return r12
    }
}
