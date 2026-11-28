package S;

/* JADX INFO: renamed from: S.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2047a1 implements p252m1.InterfaceC5434a0, S.W0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S.C2057e.InterfaceC0196e f18719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O0.e.b f18720b;

    public C2047a1(S.C2057e.InterfaceC0196e r1, O0.e.b r2) {
            r0 = this;
            r0.<init>()
            r0.f18719a = r1
            r0.f18720b = r2
            return
    }

    @Override // S.W0
    public final int a(p252m1.y0 r1) {
            r0 = this;
            int r0 = r1.f65020b
            return r0
    }

    @Override // S.W0
    public final void b(int r7, int[] r8, int[] r9, p252m1.InterfaceC5440d0 r10) {
            r6 = this;
            O1.n r4 = r10.getLayoutDirection()
            S.e$e r0 = r6.f18719a
            r2 = r7
            r3 = r8
            r5 = r9
            r1 = r10
            r0.c(r1, r2, r3, r4, r5)
            return
    }

    @Override // S.W0
    public final long c(int r1, int r2, int r3, boolean r4) {
            r0 = this;
            S.a1 r0 = S.Y0.f18704a
            r0 = 0
            if (r4 != 0) goto La
            long r0 = O1.b.a(r1, r2, r0, r3)
            return r0
        La:
            long r0 = O1.a.C0145a.b(r1, r2, r0, r3)
            return r0
    }

    @Override // S.W0
    public final int d(p252m1.y0 r1) {
            r0 = this;
            int r0 = r1.f65019a
            return r0
    }

    @Override // S.W0
    public final p252m1.InterfaceC5436b0 e(p252m1.y0[] r7, p252m1.InterfaceC5440d0 r8, int r9, int[] r10, int r11, int r12, int[] r13, int r14, int r15, int r16) {
            r6 = this;
            S.Z0 r0 = new S.Z0
            r2 = r6
            r1 = r7
            r4 = r9
            r5 = r10
            r3 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            bi.y r6 = p042bi.y.f36259a
            m1.b0 r6 = r8.G0(r11, r12, r6, r0)
            return r6
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L21
        L3:
            boolean r0 = r3 instanceof S.C2047a1
            if (r0 != 0) goto L8
            goto L1f
        L8:
            S.a1 r3 = (S.C2047a1) r3
            S.e$e r0 = r3.f18719a
            S.e$e r1 = r2.f18719a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L1f
        L15:
            O0.e$b r2 = r2.f18720b
            O0.e$b r3 = r3.f18720b
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L21
        L1f:
            r2 = 0
            return r2
        L21:
            r2 = 1
            return r2
    }

    @Override // p252m1.InterfaceC5434a0
    public final int g(p252m1.InterfaceC5474v r9, java.util.List<? extends p252m1.InterfaceC5472u> r10, int r11) {
            r8 = this;
            S.e$e r8 = r8.f18719a
            float r8 = r8.a()
            int r8 = r9.x0(r8)
            boolean r9 = r10.isEmpty()
            r0 = 0
            if (r9 == 0) goto L12
            return r0
        L12:
            r9 = r10
            java.util.Collection r9 = (java.util.Collection) r9
            int r9 = r9.size()
            r1 = 0
            r2 = r0
            r3 = r2
            r4 = r1
        L1d:
            if (r0 >= r9) goto L49
            java.lang.Object r5 = r10.get(r0)
            m1.u r5 = (p252m1.InterfaceC5472u) r5
            S.X0 r6 = com.apple.android.music.library3.X0.d(r5)
            float r6 = com.apple.android.music.library3.X0.e(r6)
            int r5 = r5.v(r11)
            int r7 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r7 != 0) goto L37
            int r3 = r3 + r5
            goto L46
        L37:
            int r7 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r7 <= 0) goto L46
            float r4 = r4 + r6
            float r5 = (float) r5
            float r5 = r5 / r6
            int r5 = java.lang.Math.round(r5)
            int r2 = java.lang.Math.max(r2, r5)
        L46:
            int r0 = r0 + 1
            goto L1d
        L49:
            float r9 = (float) r2
            float r9 = r9 * r4
            int r9 = java.lang.Math.round(r9)
            int r9 = r9 + r3
            int r10 = r10.size()
            int r10 = r10 + (-1)
            int r10 = r10 * r8
            int r10 = r10 + r9
            return r10
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r14, java.util.List<? extends p252m1.Z> r15, long r16) {
            r13 = this;
            int r1 = O1.a.j(r16)
            int r2 = O1.a.i(r16)
            int r3 = O1.a.h(r16)
            int r4 = O1.a.g(r16)
            S.e$e r0 = r13.f18719a
            float r0 = r0.a()
            int r5 = r14.x0(r0)
            int r0 = r15.size()
            m1.y0[] r8 = new p252m1.y0[r0]
            int r10 = r15.size()
            r9 = 0
            r11 = 0
            r12 = 0
            r0 = r13
            r6 = r14
            r7 = r15
            m1.b0 r13 = Nj.C1727u0.n(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r13
    }

    public final int hashCode() {
            r1 = this;
            S.e$e r0 = r1.f18719a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            O0.e$b r1 = r1.f18720b
            float r1 = r1.f14358a
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    @Override // p252m1.InterfaceC5434a0
    public final int j(p252m1.InterfaceC5474v r11, java.util.List<? extends p252m1.InterfaceC5472u> r12, int r13) {
            r10 = this;
            S.e$e r10 = r10.f18719a
            float r10 = r10.a()
            int r10 = r11.x0(r10)
            boolean r11 = r12.isEmpty()
            r0 = 0
            if (r11 == 0) goto L12
            return r0
        L12:
            int r11 = r12.size()
            int r11 = r11 + (-1)
            int r11 = r11 * r10
            int r10 = java.lang.Math.min(r11, r13)
            r11 = r12
            java.util.Collection r11 = (java.util.Collection) r11
            int r1 = r11.size()
            r2 = 0
            r3 = r0
            r5 = r3
            r4 = r2
        L28:
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r3 >= r1) goto L5f
            java.lang.Object r7 = r12.get(r3)
            m1.u r7 = (p252m1.InterfaceC5472u) r7
            S.X0 r8 = com.apple.android.music.library3.X0.d(r7)
            float r8 = com.apple.android.music.library3.X0.e(r8)
            int r9 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r9 != 0) goto L57
            if (r13 != r6) goto L43
            r8 = r6
            goto L45
        L43:
            int r8 = r13 - r10
        L45:
            int r6 = r7.x(r6)
            int r6 = java.lang.Math.min(r6, r8)
            int r10 = r10 + r6
            int r6 = r7.o(r6)
            int r5 = java.lang.Math.max(r5, r6)
            goto L5c
        L57:
            int r6 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r6 <= 0) goto L5c
            float r4 = r4 + r8
        L5c:
            int r3 = r3 + 1
            goto L28
        L5f:
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 != 0) goto L65
            r10 = r0
            goto L74
        L65:
            if (r13 != r6) goto L69
            r10 = r6
            goto L74
        L69:
            int r13 = r13 - r10
            int r10 = java.lang.Math.max(r13, r0)
            float r10 = (float) r10
            float r10 = r10 / r4
            int r10 = java.lang.Math.round(r10)
        L74:
            int r11 = r11.size()
        L78:
            if (r0 >= r11) goto La2
            java.lang.Object r13 = r12.get(r0)
            m1.u r13 = (p252m1.InterfaceC5472u) r13
            S.X0 r1 = com.apple.android.music.library3.X0.d(r13)
            float r1 = com.apple.android.music.library3.X0.e(r1)
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 <= 0) goto L9f
            if (r10 == r6) goto L95
            float r3 = (float) r10
            float r3 = r3 * r1
            int r1 = java.lang.Math.round(r3)
            goto L96
        L95:
            r1 = r6
        L96:
            int r13 = r13.o(r1)
            int r13 = java.lang.Math.max(r5, r13)
            r5 = r13
        L9f:
            int r0 = r0 + 1
            goto L78
        La2:
            return r5
    }

    @Override // p252m1.InterfaceC5434a0
    public final int k(p252m1.InterfaceC5474v r11, java.util.List<? extends p252m1.InterfaceC5472u> r12, int r13) {
            r10 = this;
            S.e$e r10 = r10.f18719a
            float r10 = r10.a()
            int r10 = r11.x0(r10)
            boolean r11 = r12.isEmpty()
            r0 = 0
            if (r11 == 0) goto L12
            return r0
        L12:
            int r11 = r12.size()
            int r11 = r11 + (-1)
            int r11 = r11 * r10
            int r10 = java.lang.Math.min(r11, r13)
            r11 = r12
            java.util.Collection r11 = (java.util.Collection) r11
            int r1 = r11.size()
            r2 = 0
            r3 = r0
            r5 = r3
            r4 = r2
        L28:
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r3 >= r1) goto L5f
            java.lang.Object r7 = r12.get(r3)
            m1.u r7 = (p252m1.InterfaceC5472u) r7
            S.X0 r8 = com.apple.android.music.library3.X0.d(r7)
            float r8 = com.apple.android.music.library3.X0.e(r8)
            int r9 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r9 != 0) goto L57
            if (r13 != r6) goto L43
            r8 = r6
            goto L45
        L43:
            int r8 = r13 - r10
        L45:
            int r6 = r7.x(r6)
            int r6 = java.lang.Math.min(r6, r8)
            int r10 = r10 + r6
            int r6 = r7.f(r6)
            int r5 = java.lang.Math.max(r5, r6)
            goto L5c
        L57:
            int r6 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r6 <= 0) goto L5c
            float r4 = r4 + r8
        L5c:
            int r3 = r3 + 1
            goto L28
        L5f:
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 != 0) goto L65
            r10 = r0
            goto L74
        L65:
            if (r13 != r6) goto L69
            r10 = r6
            goto L74
        L69:
            int r13 = r13 - r10
            int r10 = java.lang.Math.max(r13, r0)
            float r10 = (float) r10
            float r10 = r10 / r4
            int r10 = java.lang.Math.round(r10)
        L74:
            int r11 = r11.size()
        L78:
            if (r0 >= r11) goto La2
            java.lang.Object r13 = r12.get(r0)
            m1.u r13 = (p252m1.InterfaceC5472u) r13
            S.X0 r1 = com.apple.android.music.library3.X0.d(r13)
            float r1 = com.apple.android.music.library3.X0.e(r1)
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 <= 0) goto L9f
            if (r10 == r6) goto L95
            float r3 = (float) r10
            float r3 = r3 * r1
            int r1 = java.lang.Math.round(r3)
            goto L96
        L95:
            r1 = r6
        L96:
            int r13 = r13.f(r1)
            int r13 = java.lang.Math.max(r5, r13)
            r5 = r13
        L9f:
            int r0 = r0 + 1
            goto L78
        La2:
            return r5
    }

    @Override // p252m1.InterfaceC5434a0
    public final int l(p252m1.InterfaceC5474v r9, java.util.List<? extends p252m1.InterfaceC5472u> r10, int r11) {
            r8 = this;
            S.e$e r8 = r8.f18719a
            float r8 = r8.a()
            int r8 = r9.x0(r8)
            boolean r9 = r10.isEmpty()
            r0 = 0
            if (r9 == 0) goto L12
            return r0
        L12:
            r9 = r10
            java.util.Collection r9 = (java.util.Collection) r9
            int r9 = r9.size()
            r1 = 0
            r2 = r0
            r3 = r2
            r4 = r1
        L1d:
            if (r0 >= r9) goto L49
            java.lang.Object r5 = r10.get(r0)
            m1.u r5 = (p252m1.InterfaceC5472u) r5
            S.X0 r6 = com.apple.android.music.library3.X0.d(r5)
            float r6 = com.apple.android.music.library3.X0.e(r6)
            int r5 = r5.x(r11)
            int r7 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r7 != 0) goto L37
            int r3 = r3 + r5
            goto L46
        L37:
            int r7 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r7 <= 0) goto L46
            float r4 = r4 + r6
            float r5 = (float) r5
            float r5 = r5 / r6
            int r5 = java.lang.Math.round(r5)
            int r2 = java.lang.Math.max(r2, r5)
        L46:
            int r0 = r0 + 1
            goto L1d
        L49:
            float r9 = (float) r2
            float r9 = r9 * r4
            int r9 = java.lang.Math.round(r9)
            int r9 = r9 + r3
            int r10 = r10.size()
            int r10 = r10 + (-1)
            int r10 = r10 * r8
            int r10 = r10 + r9
            return r10
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RowMeasurePolicy(horizontalArrangement="
            r0.<init>(r1)
            S.e$e r1 = r2.f18719a
            r0.append(r1)
            java.lang.String r1 = ", verticalAlignment="
            r0.append(r1)
            O0.e$b r2 = r2.f18720b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
