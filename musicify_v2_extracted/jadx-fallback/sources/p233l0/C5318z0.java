package p233l0;

/* JADX INFO: renamed from: l0.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5318z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p233l0.C5270b.a.C0749b f63389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p233l0.C5306t0 f63390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f63391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f63392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f63393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f63394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f63395g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f63396h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f63397i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public E1.L f63398j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p507z1.Q f63399k;
    public E1.B l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public U0.d f63400m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public U0.d f63401n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final android.view.inputmethod.CursorAnchorInfo.Builder f63402o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float[] f63403p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final android.graphics.Matrix f63404q;

    public C5318z0(p233l0.C5270b.a.C0749b r1, p233l0.C5306t0 r2) {
            r0 = this;
            r0.<init>()
            r0.f63389a = r1
            r0.f63390b = r2
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.f63391c = r1
            android.view.inputmethod.CursorAnchorInfo$Builder r1 = new android.view.inputmethod.CursorAnchorInfo$Builder
            r1.<init>()
            r0.f63402o = r1
            float[] r1 = V0.T.a()
            r0.f63403p = r1
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            r0.f63404q = r1
            return
    }

    public final void a() {
            r26 = this;
            r0 = r26
            l0.t0 r2 = r0.f63390b
            android.view.inputmethod.InputMethodManager r3 = r2.a()
            android.view.View r4 = r2.f63377a
            boolean r3 = r3.isActive(r4)
            if (r3 == 0) goto L1f2
            E1.L r3 = r0.f63398j
            if (r3 == 0) goto L1f2
            E1.B r3 = r0.l
            if (r3 == 0) goto L1f2
            z1.Q r3 = r0.f63399k
            if (r3 == 0) goto L1f2
            U0.d r3 = r0.f63400m
            if (r3 == 0) goto L1f2
            U0.d r3 = r0.f63401n
            if (r3 != 0) goto L26
            goto L1f2
        L26:
            float[] r3 = r0.f63403p
            V0.T.d(r3)
            l0.b$a$b r5 = r0.f63389a
            l0.w0 r5 = r5.f63152a
            z0.C0 r5 = r5.f63388T
            java.lang.Object r5 = r5.getValue()
            m1.A r5 = (p252m1.A) r5
            if (r5 == 0) goto L47
            boolean r6 = r5.b()
            if (r6 == 0) goto L40
            goto L41
        L40:
            r5 = 0
        L41:
            if (r5 != 0) goto L44
            goto L47
        L44:
            r5.u(r3)
        L47:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            U0.d r5 = r0.f63401n
            kotlin.jvm.internal.l.d(r5)
            float r5 = r5.f21745a
            float r5 = -r5
            U0.d r6 = r0.f63401n
            kotlin.jvm.internal.l.d(r6)
            float r6 = r6.f21746b
            float r6 = -r6
            V0.T.f(r3, r5, r6)
            android.graphics.Matrix r5 = r0.f63404q
            P0.o.n(r5, r3)
            E1.L r3 = r0.f63398j
            kotlin.jvm.internal.l.d(r3)
            E1.B r6 = r0.l
            kotlin.jvm.internal.l.d(r6)
            z1.Q r7 = r0.f63399k
            kotlin.jvm.internal.l.d(r7)
            U0.d r8 = r0.f63400m
            kotlin.jvm.internal.l.d(r8)
            U0.d r9 = r0.f63401n
            kotlin.jvm.internal.l.d(r9)
            boolean r10 = r0.f63394f
            boolean r11 = r0.f63395g
            boolean r12 = r0.f63396h
            boolean r13 = r0.f63397i
            android.view.inputmethod.CursorAnchorInfo$Builder r14 = r0.f63402o
            r14.reset()
            r14.setMatrix(r5)
            r21 = r2
            r5 = 1
            long r1 = r3.f3072b
            int r15 = p507z1.W.g(r1)
            int r1 = p507z1.W.f(r1)
            r14.setSelectionRange(r15, r1)
            if (r10 == 0) goto Lf4
            if (r15 >= 0) goto L9f
            goto Lf4
        L9f:
            int r2 = r6.b(r15)
            U0.d r10 = r7.c(r2)
            r15 = 32
            r23 = r5
            r22 = r6
            long r5 = r7.f86315c
            long r5 = r5 >> r15
            int r5 = (int) r5
            float r5 = (float) r5
            float r6 = r10.f21745a
            r15 = 0
            float r15 = p425ui.j.g(r6, r15, r5)
            float r5 = r10.f21746b
            boolean r5 = p233l0.C5316y0.a(r8, r15, r5)
            float r6 = r10.f21748d
            boolean r6 = p233l0.C5316y0.a(r8, r15, r6)
            K1.g r2 = r7.a(r2)
            K1.g r1 = K1.g.Rtl
            if (r2 != r1) goto Ld0
            r1 = r23
            goto Ld1
        Ld0:
            r1 = 0
        Ld1:
            if (r5 != 0) goto Ld8
            if (r6 == 0) goto Ld6
            goto Ld8
        Ld6:
            r2 = 0
            goto Lda
        Ld8:
            r2 = r23
        Lda:
            if (r5 == 0) goto Lde
            if (r6 != 0) goto Le0
        Lde:
            r2 = r2 | 2
        Le0:
            if (r1 == 0) goto Le4
            r2 = r2 | 4
        Le4:
            r19 = r2
            float r1 = r10.f21746b
            float r2 = r10.f21748d
            r18 = r2
            r16 = r1
            r17 = r2
            r14.setInsertionMarkerLocation(r15, r16, r17, r18, r19)
            goto Lf8
        Lf4:
            r23 = r5
            r22 = r6
        Lf8:
            if (r11 == 0) goto L1b8
            r1 = -1
            z1.W r2 = r3.f3073c
            if (r2 == 0) goto L106
            long r5 = r2.f86329a
            int r5 = p507z1.W.g(r5)
            goto L107
        L106:
            r5 = r1
        L107:
            if (r2 == 0) goto L10f
            long r1 = r2.f86329a
            int r1 = p507z1.W.f(r1)
        L10f:
            if (r5 < 0) goto L1b8
            if (r5 >= r1) goto L1b8
            z1.c r2 = r3.f3071a
            java.lang.String r2 = r2.f86347b
            java.lang.CharSequence r2 = r2.subSequence(r5, r1)
            r14.setComposingText(r5, r2)
            r2 = r22
            int r3 = r2.b(r5)
            int r6 = r2.b(r1)
            int r10 = r6 - r3
            int r10 = r10 * 4
            float[] r10 = new float[r10]
            r11 = r5
            long r5 = Nj.C1727u0.d(r3, r6)
            z1.s r15 = r7.f86314b
            r15.a(r5, r10)
            r15 = r11
        L139:
            if (r15 >= r1) goto L1b8
            int r5 = r2.b(r15)
            int r6 = r5 - r3
            int r6 = r6 * 4
            r11 = r10[r6]
            int r16 = r6 + 1
            r22 = r1
            r1 = r10[r16]
            int r16 = r6 + 2
            r24 = r2
            r2 = r10[r16]
            int r6 = r6 + 3
            r6 = r10[r6]
            r25 = r3
            float r3 = r8.f21745a
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 >= 0) goto L160
            r16 = r23
            goto L162
        L160:
            r16 = 0
        L162:
            float r3 = r8.f21747c
            int r3 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r3 >= 0) goto L16b
            r3 = r23
            goto L16c
        L16b:
            r3 = 0
        L16c:
            r3 = r16 & r3
            r16 = r3
            float r3 = r8.f21746b
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 >= 0) goto L179
            r3 = r23
            goto L17a
        L179:
            r3 = 0
        L17a:
            r3 = r16 & r3
            r16 = r3
            float r3 = r8.f21748d
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 >= 0) goto L187
            r3 = r23
            goto L188
        L187:
            r3 = 0
        L188:
            r3 = r16 & r3
            boolean r16 = p233l0.C5316y0.a(r8, r11, r1)
            if (r16 == 0) goto L196
            boolean r16 = p233l0.C5316y0.a(r8, r2, r6)
            if (r16 != 0) goto L198
        L196:
            r3 = r3 | 2
        L198:
            K1.g r5 = r7.a(r5)
            r17 = r1
            K1.g r1 = K1.g.Rtl
            if (r5 != r1) goto L1a4
            r3 = r3 | 4
        L1a4:
            r18 = r2
            r20 = r3
            r19 = r6
            r16 = r11
            r14.addCharacterBounds(r15, r16, r17, r18, r19, r20)
            int r15 = r15 + 1
            r1 = r22
            r2 = r24
            r3 = r25
            goto L139
        L1b8:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r1 < r2) goto L1db
            if (r12 == 0) goto L1db
            android.view.inputmethod.EditorBoundsInfo$Builder r2 = p233l0.C5307u.a()
            android.graphics.RectF r3 = com.apple.android.music.library3.librarypin.q.q(r9)
            android.view.inputmethod.EditorBoundsInfo$Builder r2 = p233l0.C5309v.a(r2, r3)
            android.graphics.RectF r3 = com.apple.android.music.library3.librarypin.q.q(r9)
            android.view.inputmethod.EditorBoundsInfo$Builder r2 = p233l0.C5311w.a(r2, r3)
            android.view.inputmethod.EditorBoundsInfo r2 = p233l0.C5313x.a(r2)
            p233l0.C5315y.a(r14, r2)
        L1db:
            r2 = 34
            if (r1 < r2) goto L1e4
            if (r13 == 0) goto L1e4
            p233l0.C5317z.a(r14, r7, r8)
        L1e4:
            android.view.inputmethod.CursorAnchorInfo r1 = r14.build()
            android.view.inputmethod.InputMethodManager r2 = r21.a()
            r2.updateCursorAnchorInfo(r4, r1)
            r1 = 0
            r0.f63393e = r1
        L1f2:
            return
    }
}
