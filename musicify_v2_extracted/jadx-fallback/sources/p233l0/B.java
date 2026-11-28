package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p233l0.m1 f62993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p233l0.l1 f62994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p233l0.C5298p f62995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Nj.G f62996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Nj.J0 f62997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f62998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f62999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f63000h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f63001i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final android.view.inputmethod.CursorAnchorInfo.Builder f63002j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float[] f63003k;
    public final android.graphics.Matrix l;

    public B(p233l0.m1 r1, p233l0.l1 r2, p233l0.C5298p r3, Nj.G r4) {
            r0 = this;
            r0.<init>()
            r0.f62993a = r1
            r0.f62994b = r2
            r0.f62995c = r3
            r0.f62996d = r4
            android.view.inputmethod.CursorAnchorInfo$Builder r1 = new android.view.inputmethod.CursorAnchorInfo$Builder
            r1.<init>()
            r0.f63002j = r1
            float[] r1 = V0.T.a()
            r0.f63003k = r1
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            r0.l = r1
            return
    }

    public final android.view.inputmethod.CursorAnchorInfo a() {
            r20 = this;
            r0 = r20
            l0.l1 r1 = r0.f62994b
            m1.A r2 = r1.e()
            r3 = 0
            if (r2 == 0) goto L1a4
            boolean r4 = r2.b()
            if (r4 == 0) goto L12
            goto L13
        L12:
            r2 = r3
        L13:
            if (r2 != 0) goto L17
            goto L1a4
        L17:
            z0.C0 r4 = r1.f63319d
            java.lang.Object r4 = r4.getValue()
            m1.A r4 = (p252m1.A) r4
            if (r4 == 0) goto L1a4
            boolean r5 = r4.b()
            if (r5 == 0) goto L28
            goto L29
        L28:
            r4 = r3
        L29:
            if (r4 != 0) goto L2d
            goto L1a4
        L2d:
            m1.A r5 = r1.b()
            if (r5 == 0) goto L1a4
            boolean r6 = r5.b()
            if (r6 == 0) goto L3a
            goto L3b
        L3a:
            r5 = r3
        L3b:
            if (r5 != 0) goto L3f
            goto L1a4
        L3f:
            z1.Q r1 = r1.c()
            if (r1 != 0) goto L47
            goto L1a4
        L47:
            l0.m1 r3 = r0.f62993a
            k0.b r3 = r3.d()
            float[] r6 = r0.f63003k
            V0.T.d(r6)
            r2.u(r6)
            android.graphics.Matrix r7 = r0.l
            P0.o.n(r7, r6)
            U0.d r6 = p311p0.Y.b(r4)
            r8 = 0
            long r10 = r2.q(r4, r8)
            U0.d r4 = r6.k(r10)
            U0.d r6 = p311p0.Y.b(r5)
            long r8 = r2.q(r5, r8)
            U0.d r2 = r6.k(r8)
            long r5 = r3.f61739d
            boolean r8 = r0.f62998f
            boolean r9 = r0.f62999g
            boolean r10 = r0.f63000h
            boolean r11 = r0.f63001i
            android.view.inputmethod.CursorAnchorInfo$Builder r12 = r0.f63002j
            r12.reset()
            r12.setMatrix(r7)
            int r0 = p507z1.W.g(r5)
            int r5 = p507z1.W.f(r5)
            r12.setSelectionRange(r0, r5)
            if (r8 == 0) goto Ldc
            if (r0 >= 0) goto L96
            goto Ldc
        L96:
            U0.d r7 = r1.c(r0)
            r8 = 32
            long r13 = r1.f86315c
            long r13 = r13 >> r8
            int r8 = (int) r13
            float r8 = (float) r8
            float r13 = r7.f21745a
            r14 = 0
            float r13 = p425ui.j.g(r13, r14, r8)
            float r8 = r7.f21746b
            boolean r8 = p233l0.C5316y0.a(r4, r13, r8)
            float r14 = r7.f21748d
            boolean r14 = p233l0.C5316y0.a(r4, r13, r14)
            K1.g r0 = r1.a(r0)
            K1.g r15 = K1.g.Rtl
            if (r0 != r15) goto Lbe
            r0 = 1
            goto Lbf
        Lbe:
            r0 = 0
        Lbf:
            if (r8 != 0) goto Lc6
            if (r14 == 0) goto Lc4
            goto Lc6
        Lc4:
            r15 = 0
            goto Lc7
        Lc6:
            r15 = 1
        Lc7:
            if (r8 == 0) goto Lcb
            if (r14 != 0) goto Lcd
        Lcb:
            r15 = r15 | 2
        Lcd:
            if (r0 == 0) goto Ld1
            r15 = r15 | 4
        Ld1:
            r17 = r15
            float r14 = r7.f21746b
            float r15 = r7.f21748d
            r16 = r15
            r12.setInsertionMarkerLocation(r13, r14, r15, r16, r17)
        Ldc:
            if (r9 == 0) goto L173
            z1.W r0 = r3.f61740e
            r7 = -1
            if (r0 == 0) goto Lea
            long r8 = r0.f86329a
            int r8 = p507z1.W.g(r8)
            goto Leb
        Lea:
            r8 = r7
        Leb:
            if (r0 == 0) goto Lf3
            long r13 = r0.f86329a
            int r7 = p507z1.W.f(r13)
        Lf3:
            if (r8 < 0) goto L173
            if (r8 >= r7) goto L173
            java.lang.CharSequence r0 = r3.f61738c
            java.lang.CharSequence r0 = r0.subSequence(r8, r7)
            r12.setComposingText(r8, r0)
            int r0 = r7 - r8
            int r0 = r0 * 4
            float[] r0 = new float[r0]
            long r13 = Nj.C1727u0.d(r8, r7)
            z1.s r3 = r1.f86314b
            r3.a(r13, r0)
            r13 = r8
        L110:
            if (r13 >= r7) goto L173
            int r3 = r13 - r8
            int r3 = r3 * 4
            r14 = r0[r3]
            int r9 = r3 + 1
            r15 = r0[r9]
            int r9 = r3 + 2
            r9 = r0[r9]
            int r3 = r3 + 3
            r3 = r0[r3]
            float r5 = r4.f21745a
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 >= 0) goto L12c
            r5 = 1
            goto L12d
        L12c:
            r5 = 0
        L12d:
            float r6 = r4.f21747c
            int r6 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r6 >= 0) goto L135
            r6 = 1
            goto L136
        L135:
            r6 = 0
        L136:
            r5 = r5 & r6
            float r6 = r4.f21746b
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 >= 0) goto L13f
            r6 = 1
            goto L140
        L13f:
            r6 = 0
        L140:
            r5 = r5 & r6
            float r6 = r4.f21748d
            int r6 = (r15 > r6 ? 1 : (r15 == r6 ? 0 : -1))
            if (r6 >= 0) goto L149
            r6 = 1
            goto L14a
        L149:
            r6 = 0
        L14a:
            r5 = r5 & r6
            boolean r6 = p233l0.C5316y0.a(r4, r14, r15)
            if (r6 == 0) goto L157
            boolean r6 = p233l0.C5316y0.a(r4, r9, r3)
            if (r6 != 0) goto L159
        L157:
            r5 = r5 | 2
        L159:
            K1.g r6 = r1.a(r13)
            r19 = r0
            K1.g r0 = K1.g.Rtl
            if (r6 != r0) goto L165
            r5 = r5 | 4
        L165:
            r17 = r3
            r18 = r5
            r16 = r9
            r12.addCharacterBounds(r13, r14, r15, r16, r17, r18)
            int r13 = r13 + 1
            r0 = r19
            goto L110
        L173:
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = 33
            if (r0 < r3) goto L196
            if (r10 == 0) goto L196
            android.view.inputmethod.EditorBoundsInfo$Builder r3 = p233l0.C5307u.a()
            android.graphics.RectF r5 = com.apple.android.music.library3.librarypin.q.q(r2)
            android.view.inputmethod.EditorBoundsInfo$Builder r3 = p233l0.C5309v.a(r3, r5)
            android.graphics.RectF r2 = com.apple.android.music.library3.librarypin.q.q(r2)
            android.view.inputmethod.EditorBoundsInfo$Builder r2 = p233l0.C5311w.a(r3, r2)
            android.view.inputmethod.EditorBoundsInfo r2 = p233l0.C5313x.a(r2)
            p233l0.C5315y.a(r12, r2)
        L196:
            r2 = 34
            if (r0 < r2) goto L19f
            if (r11 == 0) goto L19f
            p233l0.C5317z.a(r12, r1, r4)
        L19f:
            android.view.inputmethod.CursorAnchorInfo r0 = r12.build()
            return r0
        L1a4:
            return r3
    }
}
