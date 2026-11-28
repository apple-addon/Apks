package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F0 implements android.view.inputmethod.InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.l1 f63035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f63036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p024b0.U0 f63037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p311p0.p0 f63038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p312p1.p1 f63039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f63040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public E1.L f63041g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f63042h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f63043i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.ArrayList f63044j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f63045k;

    public F0(E1.L r1, I.l1 r2, boolean r3, p024b0.U0 r4, p311p0.p0 r5, p312p1.p1 r6) {
            r0 = this;
            r0.<init>()
            r0.f63035a = r2
            r0.f63036b = r3
            r0.f63037c = r4
            r0.f63038d = r5
            r0.f63039e = r6
            r0.f63041g = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f63044j = r1
            r1 = 1
            r0.f63045k = r1
            return
    }

    public final void b(E1.InterfaceC1051j r2) {
            r1 = this;
            int r0 = r1.f63040f
            int r0 = r0 + 1
            r1.f63040f = r0
            java.util.ArrayList r0 = r1.f63044j     // Catch: java.lang.Throwable -> Lf
            r0.add(r2)     // Catch: java.lang.Throwable -> Lf
            r1.c()
            return
        Lf:
            r2 = move-exception
            r1.c()
            throw r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
            r2 = this;
            boolean r0 = r2.f63045k
            if (r0 == 0) goto Lb
            int r0 = r2.f63040f
            r1 = 1
            int r0 = r0 + r1
            r2.f63040f = r0
            return r1
        Lb:
            return r0
    }

    public final boolean c() {
            r3 = this;
            int r0 = r3.f63040f
            int r0 = r0 + (-1)
            r3.f63040f = r0
            if (r0 != 0) goto L22
            java.util.ArrayList r0 = r3.f63044j
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L22
            java.util.ArrayList r1 = p042bi.v.O0(r0)
            I.l1 r2 = r3.f63035a
            java.lang.Object r2 = r2.f6796a
            l0.C0 r2 = (p233l0.C0) r2
            oi.l<? super java.util.List<? extends E1.j>, kotlin.Unit> r2 = r2.f63013c
            r2.invoke(r1)
            r0.clear()
        L22:
            int r3 = r3.f63040f
            if (r3 <= 0) goto L28
            r3 = 1
            return r3
        L28:
            r3 = 0
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int r1) {
            r0 = this;
            boolean r0 = r0.f63045k
            if (r0 == 0) goto L5
            r0 = 0
        L5:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
            r4 = this;
            java.util.ArrayList r0 = r4.f63044j
            r0.clear()
            r0 = 0
            r4.f63040f = r0
            r4.f63045k = r0
            I.l1 r1 = r4.f63035a
            java.lang.Object r1 = r1.f6796a
            l0.C0 r1 = (p233l0.C0) r1
            java.util.ArrayList r2 = r1.f63020j
            int r2 = r2.size()
        L16:
            if (r0 >= r2) goto L33
            java.util.ArrayList r3 = r1.f63020j
            java.lang.Object r3 = r3.get(r0)
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3
            java.lang.Object r3 = r3.get()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L30
            java.util.ArrayList r4 = r1.f63020j
            r4.remove(r0)
            return
        L30:
            int r0 = r0 + 1
            goto L16
        L33:
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(android.view.inputmethod.CompletionInfo r1) {
            r0 = this;
            boolean r0 = r0.f63045k
            if (r0 == 0) goto L5
            r0 = 0
        L5:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(android.view.inputmethod.InputContentInfo r1, int r2, android.os.Bundle r3) {
            r0 = this;
            boolean r0 = r0.f63045k
            if (r0 == 0) goto L5
            r0 = 0
        L5:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(android.view.inputmethod.CorrectionInfo r1) {
            r0 = this;
            boolean r1 = r0.f63045k
            if (r1 == 0) goto L7
            boolean r0 = r0.f63036b
            return r0
        L7:
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(java.lang.CharSequence r3, int r4) {
            r2 = this;
            boolean r0 = r2.f63045k
            if (r0 == 0) goto L10
            E1.b r1 = new E1.b
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r1.<init>(r3, r4)
            r2.b(r1)
        L10:
            return r0
    }

    public final void d(int r3) {
            r2 = this;
            android.view.KeyEvent r0 = new android.view.KeyEvent
            r1 = 0
            r0.<init>(r1, r3)
            r2.sendKeyEvent(r0)
            android.view.KeyEvent r0 = new android.view.KeyEvent
            r1 = 1
            r0.<init>(r1, r3)
            r2.sendKeyEvent(r0)
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int r2, int r3) {
            r1 = this;
            boolean r0 = r1.f63045k
            if (r0 == 0) goto Le
            E1.h r0 = new E1.h
            r0.<init>(r2, r3)
            r1.b(r0)
            r1 = 1
            return r1
        Le:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int r2, int r3) {
            r1 = this;
            boolean r0 = r1.f63045k
            if (r0 == 0) goto Le
            E1.i r0 = new E1.i
            r0.<init>(r2, r3)
            r1.b(r0)
            r1 = 1
            return r1
        Le:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
            r0 = this;
            boolean r0 = r0.c()
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
            r1 = this;
            boolean r0 = r1.f63045k
            if (r0 == 0) goto Le
            E1.n r0 = new E1.n
            r0.<init>()
            r1.b(r0)
            r1 = 1
            return r1
        Le:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int r4) {
            r3 = this;
            E1.L r3 = r3.f63041g
            z1.c r0 = r3.f3071a
            java.lang.String r0 = r0.f86347b
            long r1 = r3.f3072b
            int r3 = p507z1.W.g(r1)
            int r3 = android.text.TextUtils.getCapsMode(r0, r3, r4)
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public final android.view.inputmethod.ExtractedText getExtractedText(android.view.inputmethod.ExtractedTextRequest r3, int r4) {
            r2 = this;
            r0 = 1
            r4 = r4 & r0
            r1 = 0
            if (r4 == 0) goto L6
            goto L7
        L6:
            r0 = r1
        L7:
            r2.f63043i = r0
            if (r0 == 0) goto L11
            if (r3 == 0) goto Lf
            int r1 = r3.token
        Lf:
            r2.f63042h = r1
        L11:
            E1.L r2 = r2.f63041g
            android.view.inputmethod.ExtractedText r2 = E5.c.c(r2)
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final android.os.Handler getHandler() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final java.lang.CharSequence getSelectedText(int r3) {
            r2 = this;
            E1.L r3 = r2.f63041g
            long r0 = r3.f3072b
            boolean r3 = p507z1.W.d(r0)
            if (r3 == 0) goto Lc
            r2 = 0
            return r2
        Lc:
            E1.L r2 = r2.f63041g
            z1.c r2 = E1.M.h(r2)
            java.lang.String r2 = r2.f86347b
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final java.lang.CharSequence getTextAfterCursor(int r1, int r2) {
            r0 = this;
            E1.L r0 = r0.f63041g
            z1.c r0 = E1.M.i(r0, r1)
            java.lang.String r0 = r0.f86347b
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final java.lang.CharSequence getTextBeforeCursor(int r1, int r2) {
            r0 = this;
            E1.L r0 = r0.f63041g
            z1.c r0 = E1.M.j(r0, r1)
            java.lang.String r0 = r0.f86347b
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int r3) {
            r2 = this;
            boolean r0 = r2.f63045k
            if (r0 == 0) goto L2d
            r0 = 0
            switch(r3) {
                case 16908319: goto L1b;
                case 16908320: goto L15;
                case 16908321: goto Lf;
                case 16908322: goto L9;
                default: goto L8;
            }
        L8:
            return r0
        L9:
            r3 = 279(0x117, float:3.91E-43)
            r2.d(r3)
            return r0
        Lf:
            r3 = 278(0x116, float:3.9E-43)
            r2.d(r3)
            return r0
        L15:
            r3 = 277(0x115, float:3.88E-43)
            r2.d(r3)
            return r0
        L1b:
            E1.I r3 = new E1.I
            E1.L r1 = r2.f63041g
            z1.c r1 = r1.f3071a
            java.lang.String r1 = r1.f86347b
            int r1 = r1.length()
            r3.<init>(r0, r1)
            r2.b(r3)
        L2d:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int r3) {
            r2 = this;
            boolean r0 = r2.f63045k
            if (r0 == 0) goto L27
            r0 = 1
            if (r3 == 0) goto La
            switch(r3) {
                case 2: goto L16;
                case 3: goto L14;
                case 4: goto L12;
                case 5: goto L10;
                case 6: goto Le;
                case 7: goto Lc;
                default: goto La;
            }
        La:
            r3 = r0
            goto L17
        Lc:
            r3 = 5
            goto L17
        Le:
            r3 = 7
            goto L17
        L10:
            r3 = 6
            goto L17
        L12:
            r3 = 4
            goto L17
        L14:
            r3 = 3
            goto L17
        L16:
            r3 = 2
        L17:
            I.l1 r2 = r2.f63035a
            java.lang.Object r2 = r2.f6796a
            l0.C0 r2 = (p233l0.C0) r2
            oi.l<? super E1.p, kotlin.Unit> r2 = r2.f63014d
            E1.p r1 = new E1.p
            r1.<init>(r3)
            r2.invoke(r1)
        L27:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(android.view.inputmethod.HandwritingGesture r21, java.util.concurrent.Executor r22, java.util.function.IntConsumer r23) {
            r20 = this;
            r0 = r20
            r1 = r22
            r2 = r23
            r3 = 2
            r4 = 1
            r5 = 0
            int r6 = android.os.Build.VERSION.SDK_INT
            r7 = 34
            if (r6 < r7) goto L2e4
            Ba.c0 r6 = new Ba.c0
            r7 = 9
            r6.<init>(r0, r7)
            b0.U0 r7 = r0.f63037c
            r8 = 3
            if (r7 == 0) goto L2d3
            z1.c r9 = r7.f34399j
            if (r9 != 0) goto L22
        L1f:
            r3 = r8
            goto L2d2
        L22:
            b0.O1 r10 = r7.d()
            r11 = 0
            if (r10 == 0) goto L30
            z1.Q r10 = r10.f34333a
            z1.P r10 = r10.f86313a
            z1.c r10 = r10.f86303a
            goto L31
        L30:
            r10 = r11
        L31:
            boolean r10 = r9.equals(r10)
            if (r10 != 0) goto L38
            goto L1f
        L38:
            boolean r8 = p233l0.P.a(r21)
            r12 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r10 = 32
            p0.p0 r14 = r0.f63038d
            if (r8 == 0) goto L84
            android.view.inputmethod.SelectGesture r0 = p233l0.Q.a(r21)
            android.graphics.RectF r3 = p233l0.L.a(r0)
            U0.d r3 = com.apple.android.music.library3.librarypin.q.s(r3)
            int r8 = p233l0.M.a(r0)
            if (r8 == r4) goto L5a
            goto L5b
        L5a:
            r5 = r4
        L5b:
            long r7 = p233l0.C5291l0.j(r7, r3, r5)
            boolean r3 = p507z1.W.d(r7)
            if (r3 == 0) goto L6f
            android.view.inputmethod.HandwritingGesture r0 = p132g0.w.b(r0)
            int r3 = p233l0.C5287j0.b(r0, r6)
            goto L2d2
        L6f:
            E1.I r0 = new E1.I
            long r9 = r7 >> r10
            int r3 = (int) r9
            long r7 = r7 & r12
            int r5 = (int) r7
            r0.<init>(r3, r5)
            r6.invoke(r0)
            if (r14 == 0) goto L81
            r14.h(r4)
        L81:
            r3 = r4
            goto L2d2
        L84:
            boolean r8 = p233l0.S.a(r21)
            if (r8 == 0) goto Lba
            android.view.inputmethod.DeleteGesture r0 = p233l0.U.a(r21)
            int r3 = p233l0.J.a(r0)
            if (r3 == r4) goto L96
            r3 = r5
            goto L97
        L96:
            r3 = r4
        L97:
            android.graphics.RectF r8 = p233l0.K.a(r0)
            U0.d r8 = com.apple.android.music.library3.librarypin.q.s(r8)
            long r7 = p233l0.C5291l0.j(r7, r8, r3)
            boolean r10 = p507z1.W.d(r7)
            if (r10 == 0) goto Lb3
            android.view.inputmethod.HandwritingGesture r0 = p132g0.w.b(r0)
            int r3 = p233l0.C5287j0.b(r0, r6)
            goto L2d2
        Lb3:
            if (r3 != r4) goto Lb6
            r5 = r4
        Lb6:
            p233l0.C5287j0.d(r7, r9, r5, r6)
            goto L81
        Lba:
            boolean r8 = p233l0.V.a(r21)
            if (r8 == 0) goto L104
            android.view.inputmethod.SelectRangeGesture r0 = p233l0.W.a(r21)
            android.graphics.RectF r3 = p215k2.b.a(r0)
            U0.d r3 = com.apple.android.music.library3.librarypin.q.s(r3)
            android.graphics.RectF r8 = p233l0.T.a(r0)
            U0.d r8 = com.apple.android.music.library3.librarypin.q.s(r8)
            int r9 = p233l0.C5275d0.a(r0)
            if (r9 == r4) goto Ldb
            goto Ldc
        Ldb:
            r5 = r4
        Ldc:
            long r7 = p233l0.C5291l0.c(r7, r3, r8, r5)
            boolean r3 = p507z1.W.d(r7)
            if (r3 == 0) goto Lf0
            android.view.inputmethod.HandwritingGesture r0 = p132g0.w.b(r0)
            int r3 = p233l0.C5287j0.b(r0, r6)
            goto L2d2
        Lf0:
            E1.I r0 = new E1.I
            long r9 = r7 >> r10
            int r3 = (int) r9
            long r7 = r7 & r12
            int r5 = (int) r7
            r0.<init>(r3, r5)
            r6.invoke(r0)
            if (r14 == 0) goto L81
            r14.h(r4)
            goto L81
        L104:
            boolean r8 = L4.n.b(r21)
            if (r8 == 0) goto L143
            android.view.inputmethod.DeleteRangeGesture r0 = p233l0.X.b(r21)
            int r3 = p132g0.x.a(r0)
            if (r3 == r4) goto L116
            r3 = r5
            goto L117
        L116:
            r3 = r4
        L117:
            android.graphics.RectF r8 = p233l0.C5279f0.a(r0)
            U0.d r8 = com.apple.android.music.library3.librarypin.q.s(r8)
            android.graphics.RectF r10 = p233l0.C5281g0.a(r0)
            U0.d r10 = com.apple.android.music.library3.librarypin.q.s(r10)
            long r7 = p233l0.C5291l0.c(r7, r8, r10, r3)
            boolean r10 = p507z1.W.d(r7)
            if (r10 == 0) goto L13b
            android.view.inputmethod.HandwritingGesture r0 = p132g0.w.b(r0)
            int r3 = p233l0.C5287j0.b(r0, r6)
            goto L2d2
        L13b:
            if (r3 != r4) goto L13e
            r5 = r4
        L13e:
            p233l0.C5287j0.d(r7, r9, r5, r6)
            goto L81
        L143:
            boolean r8 = p233l0.C5273c0.b(r21)
            r12 = -1
            p1.p1 r0 = r0.f63039e
            if (r8 == 0) goto L1c0
            android.view.inputmethod.JoinOrSplitGesture r8 = p233l0.C5277e0.a(r21)
            if (r0 != 0) goto L15c
            android.view.inputmethod.HandwritingGesture r0 = p132g0.w.b(r8)
            int r3 = p233l0.C5287j0.b(r0, r6)
            goto L2d2
        L15c:
            android.graphics.PointF r11 = p233l0.N.a(r8)
            long r13 = p233l0.C5291l0.g(r11)
            b0.O1 r11 = r7.d()
            if (r11 == 0) goto L177
            z1.Q r11 = r11.f34333a
            z1.s r11 = r11.f86314b
            m1.A r15 = r7.c()
            int r0 = p233l0.C5291l0.i(r11, r13, r15, r0)
            goto L178
        L177:
            r0 = r12
        L178:
            if (r0 == r12) goto L1b6
            b0.O1 r7 = r7.d()
            if (r7 == 0) goto L189
            z1.Q r7 = r7.f34333a
            boolean r7 = p233l0.C5291l0.e(r7, r0)
            if (r7 != r4) goto L189
            goto L1b6
        L189:
            long r7 = p233l0.C5291l0.f(r0, r9)
            boolean r0 = p507z1.W.d(r7)
            if (r0 == 0) goto L1b1
            long r7 = r7 >> r10
            int r0 = (int) r7
            E1.I r7 = new E1.I
            r7.<init>(r0, r0)
            E1.b r0 = new E1.b
            java.lang.String r8 = " "
            r0.<init>(r8, r4)
            E1.j[] r3 = new E1.InterfaceC1051j[r3]
            r3[r5] = r7
            r3[r4] = r0
            l0.k0 r0 = new l0.k0
            r0.<init>(r3)
            r6.invoke(r0)
            goto L81
        L1b1:
            p233l0.C5287j0.d(r7, r9, r5, r6)
            goto L81
        L1b6:
            android.view.inputmethod.HandwritingGesture r0 = p132g0.w.b(r8)
            int r3 = p233l0.C5287j0.b(r0, r6)
            goto L2d2
        L1c0:
            boolean r8 = p233l0.Y.a(r21)
            if (r8 == 0) goto L22b
            android.view.inputmethod.InsertGesture r8 = p233l0.Z.a(r21)
            if (r0 != 0) goto L1d6
            android.view.inputmethod.HandwritingGesture r0 = p132g0.w.b(r8)
            int r3 = p233l0.C5287j0.b(r0, r6)
            goto L2d2
        L1d6:
            android.graphics.PointF r9 = K3.B.b(r8)
            long r9 = p233l0.C5291l0.g(r9)
            b0.O1 r11 = r7.d()
            if (r11 == 0) goto L1f1
            z1.Q r11 = r11.f34333a
            z1.s r11 = r11.f86314b
            m1.A r13 = r7.c()
            int r0 = p233l0.C5291l0.i(r11, r9, r13, r0)
            goto L1f2
        L1f1:
            r0 = r12
        L1f2:
            if (r0 == r12) goto L221
            b0.O1 r7 = r7.d()
            if (r7 == 0) goto L203
            z1.Q r7 = r7.f34333a
            boolean r7 = p233l0.C5291l0.e(r7, r0)
            if (r7 != r4) goto L203
            goto L221
        L203:
            java.lang.String r7 = K3.C.b(r8)
            E1.I r8 = new E1.I
            r8.<init>(r0, r0)
            E1.b r0 = new E1.b
            r0.<init>(r7, r4)
            E1.j[] r3 = new E1.InterfaceC1051j[r3]
            r3[r5] = r8
            r3[r4] = r0
            l0.k0 r0 = new l0.k0
            r0.<init>(r3)
            r6.invoke(r0)
            goto L81
        L221:
            android.view.inputmethod.HandwritingGesture r0 = p132g0.w.b(r8)
            int r3 = p233l0.C5287j0.b(r0, r6)
            goto L2d2
        L22b:
            boolean r8 = p233l0.C5269a0.b(r21)
            if (r8 == 0) goto L2d2
            android.view.inputmethod.RemoveSpaceGesture r8 = p233l0.C5271b0.a(r21)
            b0.O1 r13 = r7.d()
            if (r13 == 0) goto L23d
            z1.Q r11 = r13.f34333a
        L23d:
            r13 = r11
            android.graphics.PointF r11 = K3.D.a(r8)
            long r14 = p233l0.C5291l0.g(r11)
            android.graphics.PointF r11 = p233l0.I.a(r8)
            long r16 = p233l0.C5291l0.g(r11)
            m1.A r18 = r7.c()
            r19 = r0
            long r13 = p233l0.C5291l0.b(r13, r14, r16, r18, r19)
            boolean r0 = p507z1.W.d(r13)
            if (r0 == 0) goto L267
            android.view.inputmethod.HandwritingGesture r0 = p132g0.w.b(r8)
            int r3 = p233l0.C5287j0.b(r0, r6)
            goto L2d2
        L267:
            kotlin.jvm.internal.D r0 = new kotlin.jvm.internal.D
            r0.<init>()
            r0.f62967a = r12
            kotlin.jvm.internal.D r7 = new kotlin.jvm.internal.D
            r7.<init>()
            r7.f62967a = r12
            java.lang.String r9 = Nj.C1727u0.o(r13, r9)
            Gj.n r11 = new Gj.n
            java.lang.String r15 = "\\s+"
            r11.<init>(r15)
            com.apple.android.music.common.e0 r15 = new com.apple.android.music.common.e0
            r16 = r5
            r5 = 4
            r15.<init>(r0, r5, r7)
            java.lang.String r5 = r11.g(r9, r15)
            int r0 = r0.f62967a
            if (r0 == r12) goto L2ca
            int r9 = r7.f62967a
            if (r9 != r12) goto L295
            goto L2ca
        L295:
            long r10 = r13 >> r10
            int r8 = (int) r10
            int r10 = r8 + r0
            int r8 = r8 + r9
            int r9 = r5.length()
            int r11 = p507z1.W.e(r13)
            int r7 = r7.f62967a
            int r11 = r11 - r7
            int r9 = r9 - r11
            java.lang.String r0 = r5.substring(r0, r9)
            java.lang.String r5 = "substring(...)"
            kotlin.jvm.internal.l.f(r0, r5)
            E1.I r5 = new E1.I
            r5.<init>(r10, r8)
            E1.b r7 = new E1.b
            r7.<init>(r0, r4)
            E1.j[] r0 = new E1.InterfaceC1051j[r3]
            r0[r16] = r5
            r0[r4] = r7
            l0.k0 r3 = new l0.k0
            r3.<init>(r0)
            r6.invoke(r3)
            goto L81
        L2ca:
            android.view.inputmethod.HandwritingGesture r0 = p132g0.w.b(r8)
            int r3 = p233l0.C5287j0.b(r0, r6)
        L2d2:
            r8 = r3
        L2d3:
            if (r2 != 0) goto L2d6
            goto L2e4
        L2d6:
            if (r1 == 0) goto L2e1
            l0.k r0 = new l0.k
            r0.<init>(r2, r8)
            r1.execute(r0)
            return
        L2e1:
            r2.accept(r8)
        L2e4:
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(java.lang.String r1, android.os.Bundle r2) {
            r0 = this;
            boolean r0 = r0.f63045k
            if (r0 == 0) goto L5
            r0 = 1
        L5:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(android.view.inputmethod.PreviewableHandwritingGesture r7, android.os.CancellationSignal r8) {
            r6 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            r2 = 0
            if (r0 < r1) goto L146
            b0.U0 r0 = r6.f63037c
            if (r0 == 0) goto L146
            z1.c r1 = r0.f34399j
            if (r1 != 0) goto L11
            goto L146
        L11:
            b0.O1 r3 = r0.d()
            if (r3 == 0) goto L1e
            z1.Q r3 = r3.f34333a
            z1.P r3 = r3.f86313a
            z1.c r3 = r3.f86303a
            goto L1f
        L1e:
            r3 = 0
        L1f:
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L27
            goto L146
        L27:
            boolean r1 = p233l0.P.a(r7)
            p0.p0 r6 = r6.f63038d
            r3 = 1
            if (r1 == 0) goto L6b
            android.view.inputmethod.SelectGesture r7 = p233l0.Q.a(r7)
            if (r6 == 0) goto L13b
            android.graphics.RectF r1 = p233l0.L.a(r7)
            U0.d r1 = com.apple.android.music.library3.librarypin.q.s(r1)
            int r7 = p233l0.M.a(r7)
            if (r7 == r3) goto L46
            r7 = r2
            goto L47
        L46:
            r7 = r3
        L47:
            long r0 = p233l0.C5291l0.j(r0, r1, r7)
            b0.U0 r7 = r6.f67661d
            if (r7 == 0) goto L52
            r7.f(r0)
        L52:
            b0.U0 r7 = r6.f67661d
            if (r7 == 0) goto L5b
            long r4 = p507z1.W.f86327b
            r7.e(r4)
        L5b:
            boolean r7 = p507z1.W.d(r0)
            if (r7 != 0) goto L13b
            r6.t(r2)
            b0.G0 r7 = p024b0.G0.None
            r6.q(r7)
            goto L13b
        L6b:
            boolean r1 = p233l0.S.a(r7)
            if (r1 == 0) goto Lac
            android.view.inputmethod.DeleteGesture r7 = p233l0.U.a(r7)
            if (r6 == 0) goto L13b
            android.graphics.RectF r1 = p233l0.K.a(r7)
            U0.d r1 = com.apple.android.music.library3.librarypin.q.s(r1)
            int r7 = p233l0.J.a(r7)
            if (r7 == r3) goto L87
            r7 = r2
            goto L88
        L87:
            r7 = r3
        L88:
            long r0 = p233l0.C5291l0.j(r0, r1, r7)
            b0.U0 r7 = r6.f67661d
            if (r7 == 0) goto L93
            r7.e(r0)
        L93:
            b0.U0 r7 = r6.f67661d
            if (r7 == 0) goto L9c
            long r4 = p507z1.W.f86327b
            r7.f(r4)
        L9c:
            boolean r7 = p507z1.W.d(r0)
            if (r7 != 0) goto L13b
            r6.t(r2)
            b0.G0 r7 = p024b0.G0.None
            r6.q(r7)
            goto L13b
        Lac:
            boolean r1 = p233l0.V.a(r7)
            if (r1 == 0) goto Lf4
            android.view.inputmethod.SelectRangeGesture r7 = p233l0.W.a(r7)
            if (r6 == 0) goto L13b
            android.graphics.RectF r1 = p215k2.b.a(r7)
            U0.d r1 = com.apple.android.music.library3.librarypin.q.s(r1)
            android.graphics.RectF r4 = p233l0.T.a(r7)
            U0.d r4 = com.apple.android.music.library3.librarypin.q.s(r4)
            int r7 = p233l0.C5275d0.a(r7)
            if (r7 == r3) goto Ld0
            r7 = r2
            goto Ld1
        Ld0:
            r7 = r3
        Ld1:
            long r0 = p233l0.C5291l0.c(r0, r1, r4, r7)
            b0.U0 r7 = r6.f67661d
            if (r7 == 0) goto Ldc
            r7.f(r0)
        Ldc:
            b0.U0 r7 = r6.f67661d
            if (r7 == 0) goto Le5
            long r4 = p507z1.W.f86327b
            r7.e(r4)
        Le5:
            boolean r7 = p507z1.W.d(r0)
            if (r7 != 0) goto L13b
            r6.t(r2)
            b0.G0 r7 = p024b0.G0.None
            r6.q(r7)
            goto L13b
        Lf4:
            boolean r1 = L4.n.b(r7)
            if (r1 == 0) goto L146
            android.view.inputmethod.DeleteRangeGesture r7 = p233l0.X.b(r7)
            if (r6 == 0) goto L13b
            android.graphics.RectF r1 = p233l0.C5279f0.a(r7)
            U0.d r1 = com.apple.android.music.library3.librarypin.q.s(r1)
            android.graphics.RectF r4 = p233l0.C5281g0.a(r7)
            U0.d r4 = com.apple.android.music.library3.librarypin.q.s(r4)
            int r7 = p132g0.x.a(r7)
            if (r7 == r3) goto L118
            r7 = r2
            goto L119
        L118:
            r7 = r3
        L119:
            long r0 = p233l0.C5291l0.c(r0, r1, r4, r7)
            b0.U0 r7 = r6.f67661d
            if (r7 == 0) goto L124
            r7.e(r0)
        L124:
            b0.U0 r7 = r6.f67661d
            if (r7 == 0) goto L12d
            long r4 = p507z1.W.f86327b
            r7.f(r4)
        L12d:
            boolean r7 = p507z1.W.d(r0)
            if (r7 != 0) goto L13b
            r6.t(r2)
            b0.G0 r7 = p024b0.G0.None
            r6.q(r7)
        L13b:
            if (r8 == 0) goto L145
            l0.h0 r7 = new l0.h0
            r7.<init>(r6)
            r8.setOnCancelListener(r7)
        L145:
            return r3
        L146:
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int r10) {
            r9 = this;
            r0 = 1
            boolean r1 = r9.f63045k
            if (r1 == 0) goto L7b
            r1 = r10 & 1
            r2 = 0
            if (r1 == 0) goto Lc
            r1 = r0
            goto Ld
        Lc:
            r1 = r2
        Ld:
            r3 = r10 & 2
            if (r3 == 0) goto L13
            r3 = r0
            goto L14
        L13:
            r3 = r2
        L14:
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 33
            if (r4 < r5) goto L4f
            r5 = r10 & 16
            if (r5 == 0) goto L20
            r5 = r0
            goto L21
        L20:
            r5 = r2
        L21:
            r6 = r10 & 8
            if (r6 == 0) goto L27
            r6 = r0
            goto L28
        L27:
            r6 = r2
        L28:
            r7 = r10 & 4
            if (r7 == 0) goto L2e
            r7 = r0
            goto L2f
        L2e:
            r7 = r2
        L2f:
            r8 = 34
            if (r4 < r8) goto L38
            r10 = r10 & 32
            if (r10 == 0) goto L38
            r2 = r0
        L38:
            if (r5 != 0) goto L4c
            if (r6 != 0) goto L4c
            if (r7 != 0) goto L4c
            if (r2 != 0) goto L4c
            if (r4 < r8) goto L47
            r10 = r0
            r2 = r10
            r5 = r2
            r6 = r5
            goto L52
        L47:
            r5 = r0
            r6 = r5
            r10 = r2
            r2 = r6
            goto L52
        L4c:
            r10 = r2
            r2 = r7
            goto L52
        L4f:
            r5 = r0
            r6 = r5
            r10 = r2
        L52:
            I.l1 r9 = r9.f63035a
            java.lang.Object r9 = r9.f6796a
            l0.C0 r9 = (p233l0.C0) r9
            l0.z0 r9 = r9.f63022m
            java.lang.Object r4 = r9.f63391c
            monitor-enter(r4)
            r9.f63394f = r5     // Catch: java.lang.Throwable -> L71
            r9.f63395g = r6     // Catch: java.lang.Throwable -> L71
            r9.f63396h = r2     // Catch: java.lang.Throwable -> L71
            r9.f63397i = r10     // Catch: java.lang.Throwable -> L71
            if (r1 == 0) goto L73
            r9.f63393e = r0     // Catch: java.lang.Throwable -> L71
            E1.L r10 = r9.f63398j     // Catch: java.lang.Throwable -> L71
            if (r10 == 0) goto L73
            r9.a()     // Catch: java.lang.Throwable -> L71
            goto L73
        L71:
            r9 = move-exception
            goto L79
        L73:
            r9.f63392d = r3     // Catch: java.lang.Throwable -> L71
            kotlin.Unit r9 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L71
            monitor-exit(r4)
            return r0
        L79:
            monitor-exit(r4)
            throw r9
        L7b:
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(android.view.KeyEvent r2) {
            r1 = this;
            boolean r0 = r1.f63045k
            if (r0 == 0) goto L17
            I.l1 r1 = r1.f63035a
            java.lang.Object r1 = r1.f6796a
            l0.C0 r1 = (p233l0.C0) r1
            java.lang.Object r1 = r1.f63021k
            java.lang.Object r1 = r1.getValue()
            android.view.inputmethod.BaseInputConnection r1 = (android.view.inputmethod.BaseInputConnection) r1
            r1.sendKeyEvent(r2)
            r1 = 1
            return r1
        L17:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int r3, int r4) {
            r2 = this;
            boolean r0 = r2.f63045k
            if (r0 == 0) goto Lc
            E1.G r1 = new E1.G
            r1.<init>(r3, r4)
            r2.b(r1)
        Lc:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(java.lang.CharSequence r3, int r4) {
            r2 = this;
            boolean r0 = r2.f63045k
            if (r0 == 0) goto L10
            E1.H r1 = new E1.H
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r1.<init>(r3, r4)
            r2.b(r1)
        L10:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int r2, int r3) {
            r1 = this;
            boolean r0 = r1.f63045k
            if (r0 == 0) goto Le
            E1.I r0 = new E1.I
            r0.<init>(r2, r3)
            r1.b(r0)
            r1 = 1
            return r1
        Le:
            return r0
    }
}
