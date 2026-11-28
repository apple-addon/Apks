package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lw0/S1;", "Lo1/Y;", "Lw0/T1;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class S1 extends p291o1.Y<p446w0.T1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f78565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f78566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Q.k f78567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p446w0.C6510u5 f78568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V0.f0 f78569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f78570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f78571g;

    public S1(boolean r1, boolean r2, Q.k r3, p446w0.C6510u5 r4, V0.f0 r5, float r6, float r7) {
            r0 = this;
            r0.<init>()
            r0.f78565a = r1
            r0.f78566b = r2
            r0.f78567c = r3
            r0.f78568d = r4
            r0.f78569e = r5
            r0.f78570f = r6
            r0.f78571g = r7
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r8 = this;
            w0.T1 r0 = new w0.T1
            w0.u5 r4 = r8.f78568d
            float r7 = r8.f78571g
            boolean r1 = r8.f78565a
            boolean r2 = r8.f78566b
            Q.k r3 = r8.f78567c
            V0.f0 r5 = r8.f78569e
            float r6 = r8.f78570f
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r7) {
            r6 = this;
            w0.T1 r7 = (p446w0.T1) r7
            boolean r0 = r7.f78587Q
            boolean r1 = r6.f78565a
            r2 = 1
            if (r0 == r1) goto Ld
            r7.f78587Q = r1
            r0 = r2
            goto Le
        Ld:
            r0 = 0
        Le:
            boolean r1 = r7.f78588T
            boolean r3 = r6.f78566b
            if (r1 == r3) goto L17
            r7.f78588T = r3
            r0 = r2
        L17:
            Q.k r1 = r7.f78589U
            Q.k r3 = r6.f78567c
            if (r1 == r3) goto L37
            r7.f78589U = r3
            Nj.J0 r1 = r7.f78593Y
            r3 = 0
            if (r1 == 0) goto L27
            r1.a(r3)
        L27:
            Nj.G r1 = r7.f2()
            w0.V1 r4 = new w0.V1
            r4.<init>(r7, r3)
            r5 = 3
            Nj.J0 r1 = Nj.C1699g.c(r1, r3, r3, r4, r5)
            r7.f78593Y = r1
        L37:
            w0.u5 r1 = r7.f78594Z
            w0.u5 r3 = r6.f78568d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L44
            r7.f78594Z = r3
            r0 = r2
        L44:
            V0.f0 r1 = r7.f78596b0
            V0.f0 r3 = r6.f78569e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L5e
            V0.f0 r0 = r7.f78596b0
            boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
            if (r0 != 0) goto L5d
            r7.f78596b0 = r3
            S0.c r0 = r7.f78598d0
            r0.W0()
        L5d:
            r0 = r2
        L5e:
            float r1 = r7.f78590V
            float r3 = r6.f78570f
            boolean r1 = O1.f.e(r1, r3)
            if (r1 != 0) goto L6b
            r7.f78590V = r3
            r0 = r2
        L6b:
            float r1 = r7.f78591W
            float r6 = r6.f78571g
            boolean r1 = O1.f.e(r1, r6)
            if (r1 != 0) goto L78
            r7.f78591W = r6
            goto L79
        L78:
            r2 = r0
        L79:
            if (r2 == 0) goto L7e
            r7.v2()
        L7e:
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L50
        L3:
            boolean r0 = r3 instanceof p446w0.S1
            if (r0 != 0) goto L8
            goto L4e
        L8:
            w0.S1 r3 = (p446w0.S1) r3
            boolean r0 = r3.f78565a
            boolean r1 = r2.f78565a
            if (r1 == r0) goto L11
            goto L4e
        L11:
            boolean r0 = r2.f78566b
            boolean r1 = r3.f78566b
            if (r0 == r1) goto L18
            goto L4e
        L18:
            Q.k r0 = r2.f78567c
            Q.k r1 = r3.f78567c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L23
            goto L4e
        L23:
            w0.u5 r0 = r2.f78568d
            w0.u5 r1 = r3.f78568d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2e
            goto L4e
        L2e:
            V0.f0 r0 = r2.f78569e
            V0.f0 r1 = r3.f78569e
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L39
            goto L4e
        L39:
            float r0 = r2.f78570f
            float r1 = r3.f78570f
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L44
            goto L4e
        L44:
            float r2 = r2.f78571g
            float r3 = r3.f78571g
            boolean r2 = O1.f.e(r2, r3)
            if (r2 != 0) goto L50
        L4e:
            r2 = 0
            return r2
        L50:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r4 = this;
            boolean r0 = r4.f78565a
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r4.f78566b
            int r0 = F9.j.b(r0, r1, r2)
            Q.k r2 = r4.f78567c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            r0 = 0
            w0.u5 r3 = r4.f78568d
            if (r3 != 0) goto L1e
            r3 = r0
            goto L22
        L1e:
            int r3 = r3.hashCode()
        L22:
            int r2 = r2 + r3
            int r2 = r2 * r1
            V0.f0 r3 = r4.f78569e
            if (r3 != 0) goto L29
            goto L2d
        L29:
            int r0 = r3.hashCode()
        L2d:
            int r2 = r2 + r0
            int r2 = r2 * r1
            float r0 = r4.f78570f
            int r0 = F9.g.b(r0, r2, r1)
            float r4 = r4.f78571g
            int r4 = java.lang.Float.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IndicatorLineElement(enabled="
            r0.<init>(r1)
            boolean r1 = r3.f78565a
            r0.append(r1)
            java.lang.String r1 = ", isError="
            r0.append(r1)
            boolean r1 = r3.f78566b
            r0.append(r1)
            java.lang.String r1 = ", interactionSource="
            r0.append(r1)
            Q.k r1 = r3.f78567c
            r0.append(r1)
            java.lang.String r1 = ", colors="
            r0.append(r1)
            w0.u5 r1 = r3.f78568d
            r0.append(r1)
            java.lang.String r1 = ", textFieldShape="
            r0.append(r1)
            V0.f0 r1 = r3.f78569e
            r0.append(r1)
            java.lang.String r1 = ", focusedIndicatorLineThickness="
            r0.append(r1)
            float r1 = r3.f78570f
            java.lang.String r2 = ", unfocusedIndicatorLineThickness="
            J3.C1358q.e(r1, r2, r0)
            float r3 = r3.f78571g
            java.lang.String r3 = O1.f.g(r3)
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
