package E1;

/* JADX INFO: renamed from: E1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p020ai.InterfaceC2824d
public final class C1047f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f3111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E1.r f3112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f3113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3119i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public E1.L f3120j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p507z1.Q f3121k;
    public E1.B l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p308oi.l<? super V0.T, kotlin.Unit> f3122m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public U0.d f3123n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public U0.d f3124o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final android.view.inputmethod.CursorAnchorInfo.Builder f3125p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float[] f3126q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final android.graphics.Matrix f3127r;

    public C1047f(androidx.compose.ui.platform.a r1, E1.r r2) {
            r0 = this;
            r0.<init>()
            r0.f3111a = r1
            r0.f3112b = r2
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.f3113c = r1
            E1.e r1 = E1.C1046e.f3110a
            r0.f3122m = r1
            android.view.inputmethod.CursorAnchorInfo$Builder r1 = new android.view.inputmethod.CursorAnchorInfo$Builder
            r1.<init>()
            r0.f3125p = r1
            float[] r1 = V0.T.a()
            r0.f3126q = r1
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            r0.f3127r = r1
            return
    }

    public final void a() {
            r27 = this;
            r0 = r27
            E1.r r1 = r0.f3112b
            java.lang.Object r2 = r1.f3155b
            java.lang.Object r3 = r2.getValue()
            android.view.inputmethod.InputMethodManager r3 = (android.view.inputmethod.InputMethodManager) r3
            android.view.View r1 = r1.f3154a
            boolean r3 = r3.isActive(r1)
            if (r3 != 0) goto L15
            return
        L15:
            oi.l<? super V0.T, kotlin.Unit> r3 = r0.f3122m
            V0.T r4 = new V0.T
            float[] r5 = r0.f3126q
            r4.<init>(r5)
            r3.invoke(r4)
            androidx.compose.ui.platform.a r3 = r0.f3111a
            r3.c(r5)
            android.graphics.Matrix r3 = r0.f3127r
            P0.o.n(r3, r5)
            E1.L r4 = r0.f3120j
            kotlin.jvm.internal.l.d(r4)
            E1.B r5 = r0.l
            kotlin.jvm.internal.l.d(r5)
            z1.Q r6 = r0.f3121k
            kotlin.jvm.internal.l.d(r6)
            U0.d r7 = r0.f3123n
            kotlin.jvm.internal.l.d(r7)
            U0.d r8 = r0.f3124o
            kotlin.jvm.internal.l.d(r8)
            boolean r9 = r0.f3116f
            boolean r10 = r0.f3117g
            boolean r11 = r0.f3118h
            boolean r12 = r0.f3119i
            android.view.inputmethod.CursorAnchorInfo$Builder r13 = r0.f3125p
            r13.reset()
            r13.setMatrix(r3)
            long r14 = r4.f3072b
            int r3 = p507z1.W.g(r14)
            int r14 = p507z1.W.f(r14)
            r13.setSelectionRange(r3, r14)
            r20 = 1
            if (r9 == 0) goto Lbd
            if (r3 >= 0) goto L68
            goto Lbd
        L68:
            int r3 = r5.b(r3)
            U0.d r9 = r6.c(r3)
            r17 = 32
            long r14 = r6.f86315c
            long r14 = r14 >> r17
            int r14 = (int) r14
            float r14 = (float) r14
            float r15 = r9.f21745a
            r21 = r2
            r2 = 0
            float r14 = p425ui.j.g(r15, r2, r14)
            float r2 = r9.f21746b
            boolean r2 = E1.C1044c.a(r7, r14, r2)
            float r15 = r9.f21748d
            boolean r15 = E1.C1044c.a(r7, r14, r15)
            K1.g r3 = r6.a(r3)
            r17 = r2
            K1.g r2 = K1.g.Rtl
            if (r3 != r2) goto L9a
            r2 = r20
            goto L9b
        L9a:
            r2 = 0
        L9b:
            if (r17 != 0) goto La2
            if (r15 == 0) goto La0
            goto La2
        La0:
            r3 = 0
            goto La4
        La2:
            r3 = r20
        La4:
            if (r17 == 0) goto La8
            if (r15 != 0) goto Laa
        La8:
            r3 = r3 | 2
        Laa:
            if (r2 == 0) goto Lae
            r3 = r3 | 4
        Lae:
            r18 = r3
            float r15 = r9.f21746b
            float r2 = r9.f21748d
            r17 = r2
            r16 = r2
            r2 = 0
            r13.setInsertionMarkerLocation(r14, r15, r16, r17, r18)
            goto Lc0
        Lbd:
            r21 = r2
            r2 = 0
        Lc0:
            z1.s r3 = r6.f86314b
            float r9 = r7.f21748d
            float r14 = r7.f21746b
            if (r10 == 0) goto L196
            z1.W r15 = r4.f3073c
            r22 = r11
            if (r15 == 0) goto Ld5
            long r10 = r15.f86329a
            int r10 = p507z1.W.g(r10)
            goto Ld6
        Ld5:
            r10 = -1
        Ld6:
            r23 = r3
            if (r15 == 0) goto Le1
            long r2 = r15.f86329a
            int r2 = p507z1.W.f(r2)
            goto Le2
        Le1:
            r2 = -1
        Le2:
            if (r10 < 0) goto L190
            if (r10 >= r2) goto L190
            z1.c r3 = r4.f3071a
            java.lang.String r3 = r3.f86347b
            java.lang.CharSequence r3 = r3.subSequence(r10, r2)
            r13.setComposingText(r10, r3)
            int r3 = r5.b(r10)
            int r4 = r5.b(r2)
            int r15 = r4 - r3
            int r15 = r15 * 4
            float[] r15 = new float[r15]
            r24 = r12
            long r11 = Nj.C1727u0.d(r3, r4)
            r4 = r23
            r4.a(r11, r15)
        L10a:
            if (r10 >= r2) goto L18e
            int r11 = r5.b(r10)
            int r12 = r11 - r3
            int r12 = r12 * 4
            r16 = r15
            r15 = r16[r12]
            int r17 = r12 + 1
            r23 = r2
            r2 = r16[r17]
            int r17 = r12 + 2
            r25 = r3
            r3 = r16[r17]
            int r12 = r12 + 3
            r12 = r16[r12]
            r26 = r5
            float r5 = r7.f21745a
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 >= 0) goto L133
            r17 = r20
            goto L135
        L133:
            r17 = 0
        L135:
            float r5 = r7.f21747c
            int r5 = (r15 > r5 ? 1 : (r15 == r5 ? 0 : -1))
            if (r5 >= 0) goto L13e
            r5 = r20
            goto L13f
        L13e:
            r5 = 0
        L13f:
            r5 = r17 & r5
            int r17 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r17 >= 0) goto L148
            r17 = r20
            goto L14a
        L148:
            r17 = 0
        L14a:
            r5 = r5 & r17
            int r17 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r17 >= 0) goto L153
            r17 = r20
            goto L155
        L153:
            r17 = 0
        L155:
            r5 = r5 & r17
            boolean r17 = E1.C1044c.a(r7, r15, r2)
            if (r17 == 0) goto L163
            boolean r17 = E1.C1044c.a(r7, r3, r12)
            if (r17 != 0) goto L165
        L163:
            r5 = r5 | 2
        L165:
            K1.g r11 = r6.a(r11)
            r17 = r2
            K1.g r2 = K1.g.Rtl
            if (r11 != r2) goto L171
            r5 = r5 | 4
        L171:
            r2 = r17
            r17 = r3
            r3 = r16
            r16 = r2
            r19 = r5
            r18 = r12
            r2 = r14
            r14 = r10
            r13.addCharacterBounds(r14, r15, r16, r17, r18, r19)
            int r10 = r14 + 1
            r14 = r2
            r15 = r3
            r2 = r23
            r3 = r25
            r5 = r26
            goto L10a
        L18e:
            r2 = r14
            goto L19c
        L190:
            r24 = r12
            r2 = r14
            r4 = r23
            goto L19c
        L196:
            r4 = r3
            r22 = r11
            r24 = r12
            goto L18e
        L19c:
            int r3 = android.os.Build.VERSION.SDK_INT
            r5 = 33
            if (r3 < r5) goto L1bf
            if (r22 == 0) goto L1bf
            android.view.inputmethod.EditorBoundsInfo$Builder r5 = p233l0.C5307u.a()
            android.graphics.RectF r10 = com.apple.android.music.library3.librarypin.q.q(r8)
            android.view.inputmethod.EditorBoundsInfo$Builder r5 = p233l0.C5309v.a(r5, r10)
            android.graphics.RectF r8 = com.apple.android.music.library3.librarypin.q.q(r8)
            android.view.inputmethod.EditorBoundsInfo$Builder r5 = p233l0.C5311w.a(r5, r8)
            android.view.inputmethod.EditorBoundsInfo r5 = p233l0.C5313x.a(r5)
            p233l0.C5315y.a(r13, r5)
        L1bf:
            r5 = 34
            if (r3 < r5) goto L1fd
            if (r24 == 0) goto L1fd
            boolean r3 = r7.h()
            if (r3 != 0) goto L1fd
            int r3 = r4.f86402f
            int r14 = r3 + (-1)
            if (r14 >= 0) goto L1d2
            r14 = 0
        L1d2:
            int r2 = r4.e(r2)
            r11 = 0
            int r2 = p425ui.j.h(r2, r11, r14)
            int r3 = r4.e(r9)
            int r3 = p425ui.j.h(r3, r11, r14)
            if (r2 > r3) goto L1fd
        L1e5:
            float r5 = r6.f(r2)
            float r7 = r4.f(r2)
            float r8 = r6.g(r2)
            float r9 = r4.b(r2)
            A1.C0938b.b(r13, r5, r7, r8, r9)
            if (r2 == r3) goto L1fd
            int r2 = r2 + 1
            goto L1e5
        L1fd:
            android.view.inputmethod.CursorAnchorInfo r2 = r13.build()
            java.lang.Object r3 = r21.getValue()
            android.view.inputmethod.InputMethodManager r3 = (android.view.inputmethod.InputMethodManager) r3
            r3.updateCursorAnchorInfo(r1, r2)
            r11 = 0
            r0.f3115e = r11
            return
    }
}
