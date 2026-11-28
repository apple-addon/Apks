package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K0 implements android.view.inputmethod.InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p233l0.C5284i.c f63054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B0.c<p308oi.l<java.lang.Object, kotlin.Unit>> f63055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p508z2.b f63056c;

    public K0(p233l0.C5284i.c r3, android.view.inputmethod.EditorInfo r4) {
            r2 = this;
            r2.<init>()
            r2.f63054a = r3
            B0.c r3 = new B0.c
            r0 = 16
            oi.l[] r0 = new p308oi.l[r0]
            r1 = 0
            r3.<init>(r1, r0)
            r2.f63055b = r3
            l0.J0 r3 = new l0.J0
            r3.<init>(r2, r1)
            l0.I0 r0 = new l0.I0
            r0.<init>(r2)
            if (r4 == 0) goto L25
            z2.b r4 = new z2.b
            r4.<init>(r3, r0)
            r2.f63056c = r4
            return
        L25:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = "editorInfo must be non-null"
            r2.<init>(r3)
            throw r2
    }

    public final void b(int r3) {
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
    public final boolean beginBatchEdit() {
            r0 = this;
            l0.i$c r0 = r0.f63054a
            l0.E r0 = r0.f63262a
            r0.a()
            r0 = 1
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
            r0 = this;
            B0.c<oi.l<java.lang.Object, kotlin.Unit>> r0 = r0.f63055b
            r0.o()
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(android.view.inputmethod.CompletionInfo r1) {
            r0 = this;
            if (r1 == 0) goto L7
            java.lang.CharSequence r0 = r1.getText()
            goto L8
        L7:
            r0 = 0
        L8:
            java.util.Objects.toString(r0)
            r0 = 0
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(android.view.inputmethod.InputContentInfo r1, int r2, android.os.Bundle r3) {
            r0 = this;
            java.util.Objects.toString(r1)
            java.util.Objects.toString(r3)
            z2.b r0 = r0.f63056c
            boolean r0 = r0.commitContent(r1, r2, r3)
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(android.view.inputmethod.CorrectionInfo r1) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(java.lang.CharSequence r4, int r5) {
            r3 = this;
            java.util.Objects.toString(r4)
            r0 = 1
            if (r4 != 0) goto L7
            return r0
        L7:
            java.lang.String r4 = r4.toString()
            U5.P r1 = new U5.P
            r2 = 1
            r1.<init>(r5, r2, r4)
            l0.i$c r3 = r3.f63054a
            r3.a(r1)
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int r2, int r3) {
            r1 = this;
            l0.p0 r0 = new l0.p0
            l0.i$c r1 = r1.f63054a
            r0.<init>(r2, r3, r1)
            r1.a(r0)
            r1 = 1
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int r2, int r3) {
            r1 = this;
            l0.m0 r0 = new l0.m0
            r0.<init>(r2, r3)
            l0.i$c r1 = r1.f63054a
            r1.a(r0)
            r1 = 1
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
            r0 = this;
            l0.i$c r0 = r0.f63054a
            l0.E r0 = r0.f63262a
            boolean r0 = r0.b()
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
            r2 = this;
            I.d1 r0 = new I.d1
            r1 = 7
            r0.<init>(r1)
            l0.i$c r2 = r2.f63054a
            r2.a(r0)
            r2 = 1
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int r4) {
            r3 = this;
            l0.i$c r3 = r3.f63054a
            l0.m1 r3 = r3.f63263b
            k0.b r0 = r3.d()
            k0.b r3 = r3.d()
            long r1 = r3.f61739d
            int r3 = p507z1.W.g(r1)
            int r3 = android.text.TextUtils.getCapsMode(r0, r3, r4)
            return r3
    }

    @Override // android.view.inputmethod.InputConnection
    public final android.view.inputmethod.ExtractedText getExtractedText(android.view.inputmethod.ExtractedTextRequest r3, int r4) {
            r2 = this;
            java.util.Objects.toString(r3)
            l0.i$c r2 = r2.f63054a
            l0.m1 r2 = r2.f63263b
            k0.b r2 = r2.d()
            android.view.inputmethod.ExtractedText r3 = new android.view.inputmethod.ExtractedText
            r3.<init>()
            r3.text = r2
            r4 = 0
            r3.startOffset = r4
            java.lang.CharSequence r4 = r2.f61738c
            int r4 = r4.length()
            r3.partialEndOffset = r4
            r4 = -1
            r3.partialStartOffset = r4
            long r0 = r2.f61739d
            int r4 = p507z1.W.g(r0)
            r3.selectionStart = r4
            int r4 = p507z1.W.f(r0)
            r3.selectionEnd = r4
            r4 = 10
            boolean r2 = Gj.A.G(r2, r4)
            r2 = r2 ^ 1
            r3.flags = r2
            return r3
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
            l0.i$c r2 = r2.f63054a
            l0.m1 r2 = r2.f63263b
            k0.b r3 = r2.d()
            long r0 = r3.f61739d
            boolean r3 = p507z1.W.d(r0)
            if (r3 == 0) goto L12
            r2 = 0
            return r2
        L12:
            k0.b r2 = r2.d()
            long r0 = r2.f61739d
            int r3 = p507z1.W.g(r0)
            long r0 = r2.f61739d
            int r0 = p507z1.W.f(r0)
            java.lang.CharSequence r2 = r2.f61738c
            java.lang.CharSequence r2 = r2.subSequence(r3, r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final java.lang.CharSequence getTextAfterCursor(int r3, int r4) {
            r2 = this;
            l0.i$c r2 = r2.f63054a
            l0.m1 r2 = r2.f63263b
            k0.b r2 = r2.d()
            long r0 = r2.f61739d
            int r4 = p507z1.W.f(r0)
            long r0 = r2.f61739d
            int r0 = p507z1.W.f(r0)
            int r1 = r0 + r3
            r0 = r0 ^ r1
            r3 = r3 ^ r1
            r3 = r3 & r0
            java.lang.CharSequence r2 = r2.f61738c
            if (r3 >= 0) goto L21
            int r1 = r2.length()
        L21:
            int r3 = r2.length()
            int r3 = java.lang.Math.min(r1, r3)
            java.lang.CharSequence r2 = r2.subSequence(r4, r3)
            java.lang.String r2 = r2.toString()
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final java.lang.CharSequence getTextBeforeCursor(int r3, int r4) {
            r2 = this;
            l0.i$c r2 = r2.f63054a
            l0.m1 r2 = r2.f63263b
            k0.b r2 = r2.d()
            long r0 = r2.f61739d
            int r4 = p507z1.W.g(r0)
            int r0 = r4 - r3
            r3 = r3 ^ r4
            r4 = r4 ^ r0
            r3 = r3 & r4
            r4 = 0
            if (r3 >= 0) goto L17
            r0 = r4
        L17:
            int r3 = java.lang.Math.max(r4, r0)
            long r0 = r2.f61739d
            int r4 = p507z1.W.g(r0)
            java.lang.CharSequence r2 = r2.f61738c
            java.lang.CharSequence r2 = r2.subSequence(r3, r4)
            java.lang.String r2 = r2.toString()
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int r3) {
            r2 = this;
            r0 = 0
            switch(r3) {
                case 16908319: goto L17;
                case 16908320: goto L11;
                case 16908321: goto Lb;
                case 16908322: goto L5;
                default: goto L4;
            }
        L4:
            return r0
        L5:
            r3 = 279(0x117, float:3.91E-43)
            r2.b(r3)
            return r0
        Lb:
            r3 = 278(0x116, float:3.9E-43)
            r2.b(r3)
            return r0
        L11:
            r3 = 277(0x115, float:3.88E-43)
            r2.b(r3)
            return r0
        L17:
            l0.i$c r2 = r2.f63054a
            l0.m1 r3 = r2.f63263b
            k0.b r3 = r3.d()
            java.lang.CharSequence r3 = r3.f61738c
            int r3 = r3.length()
            l0.n0 r1 = new l0.n0
            r1.<init>(r0, r3, r2)
            r2.a(r1)
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int r6) {
            r5 = this;
            r0 = 2
            r1 = 6
            r2 = 7
            r3 = 5
            r4 = 1
            if (r6 == 0) goto La
            switch(r6) {
                case 2: goto L16;
                case 3: goto L14;
                case 4: goto L12;
                case 5: goto L10;
                case 6: goto Le;
                case 7: goto Lc;
                default: goto La;
            }
        La:
            r6 = r4
            goto L17
        Lc:
            r6 = r3
            goto L17
        Le:
            r6 = r2
            goto L17
        L10:
            r6 = r1
            goto L17
        L12:
            r6 = 4
            goto L17
        L14:
            r6 = 3
            goto L17
        L16:
            r6 = r0
        L17:
            l0.i$c r5 = r5.f63054a
            l0.b1$e$a$a r5 = r5.f63265d
            if (r5 == 0) goto L4b
            java.lang.Object r5 = r5.f62973a
            l0.b1 r5 = (p233l0.b1) r5
            r5.getClass()
            if (r6 != r1) goto L32
            z0.E1 r6 = p312p1.C5675o0.f67967i
            java.lang.Object r5 = p291o1.C5567i.a(r5, r6)
            T0.o r5 = (T0.InterfaceC2347o) r5
            r5.d(r4)
            goto L49
        L32:
            if (r6 != r3) goto L40
            z0.E1 r6 = p312p1.C5675o0.f67967i
            java.lang.Object r5 = p291o1.C5567i.a(r5, r6)
            T0.o r5 = (T0.InterfaceC2347o) r5
            r5.d(r0)
            goto L49
        L40:
            if (r6 != r2) goto L49
            p1.a1 r5 = r5.x2()
            r5.b()
        L49:
            kotlin.Unit r5 = kotlin.Unit.f62964a
        L4b:
            return r4
    }

    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(android.view.inputmethod.HandwritingGesture r20, java.util.concurrent.Executor r21, java.util.function.IntConsumer r22) {
            r19 = this;
            r0 = r21
            r1 = r22
            java.util.Objects.toString(r20)
            java.util.Objects.toString(r0)
            java.util.Objects.toString(r1)
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 34
            if (r2 >= r3) goto L15
            goto L279
        L15:
            r4 = r19
            l0.i$c r4 = r4.f63054a
            if (r2 < r3) goto L276
            boolean r2 = p233l0.P.a(r20)
            l0.m1 r5 = r4.f63263b
            l0.l1 r3 = r4.f63268g
            Ba.i r6 = r4.f63269h
            r7 = 0
            r11 = 1
            if (r2 == 0) goto L5b
            android.view.inputmethod.SelectGesture r2 = p233l0.Q.a(r20)
            android.graphics.RectF r4 = p233l0.L.a(r2)
            U0.d r4 = com.apple.android.music.library3.librarypin.q.s(r4)
            int r8 = p233l0.M.a(r2)
            if (r8 == r11) goto L3c
            goto L3d
        L3c:
            r7 = r11
        L3d:
            long r3 = p233l0.C5291l0.k(r3, r4, r7)
            boolean r7 = p507z1.W.d(r3)
            if (r7 == 0) goto L51
            android.view.inputmethod.HandwritingGesture r2 = p132g0.w.b(r2)
            int r11 = p233l0.C5287j0.a(r5, r2)
            goto L277
        L51:
            r5.j(r3)
            if (r6 == 0) goto L277
            r6.invoke()
            goto L277
        L5b:
            boolean r2 = p233l0.S.a(r20)
            if (r2 == 0) goto L9e
            android.view.inputmethod.DeleteGesture r2 = p233l0.U.a(r20)
            int r4 = p233l0.J.a(r2)
            if (r4 == r11) goto L6c
            goto L6d
        L6c:
            r7 = r11
        L6d:
            android.graphics.RectF r4 = p233l0.K.a(r2)
            U0.d r4 = com.apple.android.music.library3.librarypin.q.s(r4)
            long r3 = p233l0.C5291l0.k(r3, r4, r7)
            boolean r6 = p507z1.W.d(r3)
            if (r6 == 0) goto L89
            android.view.inputmethod.HandwritingGesture r2 = p132g0.w.b(r2)
            int r11 = p233l0.C5287j0.a(r5, r2)
            goto L277
        L89:
            if (r7 != r11) goto L93
            k0.b r2 = r5.d()
            long r3 = p233l0.C5291l0.a(r3, r2)
        L93:
            r7 = r3
            r10 = 12
            java.lang.String r6 = ""
            r9 = 0
            p233l0.m1.i(r5, r6, r7, r9, r10)
            goto L277
        L9e:
            boolean r2 = p233l0.V.a(r20)
            if (r2 == 0) goto Lde
            android.view.inputmethod.SelectRangeGesture r2 = p233l0.W.a(r20)
            android.graphics.RectF r4 = p215k2.b.a(r2)
            U0.d r4 = com.apple.android.music.library3.librarypin.q.s(r4)
            android.graphics.RectF r8 = p233l0.T.a(r2)
            U0.d r8 = com.apple.android.music.library3.librarypin.q.s(r8)
            int r9 = p233l0.C5275d0.a(r2)
            if (r9 == r11) goto Lbf
            goto Lc0
        Lbf:
            r7 = r11
        Lc0:
            long r3 = p233l0.C5291l0.d(r3, r4, r8, r7)
            boolean r7 = p507z1.W.d(r3)
            if (r7 == 0) goto Ld4
            android.view.inputmethod.HandwritingGesture r2 = p132g0.w.b(r2)
            int r11 = p233l0.C5287j0.a(r5, r2)
            goto L277
        Ld4:
            r5.j(r3)
            if (r6 == 0) goto L277
            r6.invoke()
            goto L277
        Lde:
            boolean r2 = L4.n.b(r20)
            if (r2 == 0) goto L129
            android.view.inputmethod.DeleteRangeGesture r2 = p233l0.X.b(r20)
            int r4 = p132g0.x.a(r2)
            if (r4 == r11) goto Lef
            goto Lf0
        Lef:
            r7 = r11
        Lf0:
            android.graphics.RectF r4 = p233l0.C5279f0.a(r2)
            U0.d r4 = com.apple.android.music.library3.librarypin.q.s(r4)
            android.graphics.RectF r6 = p233l0.C5281g0.a(r2)
            U0.d r6 = com.apple.android.music.library3.librarypin.q.s(r6)
            long r3 = p233l0.C5291l0.d(r3, r4, r6, r7)
            boolean r6 = p507z1.W.d(r3)
            if (r6 == 0) goto L114
            android.view.inputmethod.HandwritingGesture r2 = p132g0.w.b(r2)
            int r11 = p233l0.C5287j0.a(r5, r2)
            goto L277
        L114:
            if (r7 != r11) goto L11e
            k0.b r2 = r5.d()
            long r3 = p233l0.C5291l0.a(r3, r2)
        L11e:
            r7 = r3
            r10 = 12
            java.lang.String r6 = ""
            r9 = 0
            p233l0.m1.i(r5, r6, r7, r9, r10)
            goto L277
        L129:
            boolean r2 = p233l0.C5273c0.b(r20)
            r6 = -1
            p1.p1 r4 = r4.f63270i
            if (r2 == 0) goto L19c
            android.view.inputmethod.JoinOrSplitGesture r2 = p233l0.C5277e0.a(r20)
            k0.e r7 = r5.f63325a
            k0.b r7 = r7.b()
            k0.e r8 = r5.f63325a
            k0.b r8 = r8.b()
            if (r7 == r8) goto L147
            r11 = 3
            goto L277
        L147:
            android.graphics.PointF r7 = p233l0.N.a(r2)
            long r7 = p233l0.C5291l0.g(r7)
            z1.Q r9 = r3.c()
            if (r9 == 0) goto L160
            z1.s r9 = r9.f86314b
            m1.A r10 = r3.e()
            int r4 = p233l0.C5291l0.i(r9, r7, r10, r4)
            goto L161
        L160:
            r4 = r6
        L161:
            if (r4 == r6) goto L192
            z1.Q r3 = r3.c()
            if (r3 == 0) goto L170
            boolean r3 = p233l0.C5291l0.e(r3, r4)
            if (r3 != r11) goto L170
            goto L192
        L170:
            k0.b r2 = r5.d()
            long r7 = p233l0.C5291l0.f(r4, r2)
            boolean r2 = p507z1.W.d(r7)
            if (r2 == 0) goto L188
            r9 = 0
            r10 = 12
            java.lang.String r6 = " "
            p233l0.m1.i(r5, r6, r7, r9, r10)
            goto L277
        L188:
            r10 = 12
            r9 = 0
            java.lang.String r6 = ""
            p233l0.m1.i(r5, r6, r7, r9, r10)
            goto L277
        L192:
            android.view.inputmethod.HandwritingGesture r2 = p132g0.w.b(r2)
            int r11 = p233l0.C5287j0.a(r5, r2)
            goto L277
        L19c:
            boolean r2 = p233l0.Y.a(r20)
            if (r2 == 0) goto L1dc
            android.view.inputmethod.InsertGesture r2 = p233l0.Z.a(r20)
            android.graphics.PointF r7 = K3.B.b(r2)
            long r7 = p233l0.C5291l0.g(r7)
            z1.Q r9 = r3.c()
            if (r9 == 0) goto L1bf
            z1.s r9 = r9.f86314b
            m1.A r3 = r3.e()
            int r3 = p233l0.C5291l0.i(r9, r7, r3, r4)
            goto L1c0
        L1bf:
            r3 = r6
        L1c0:
            if (r3 != r6) goto L1cc
            android.view.inputmethod.HandwritingGesture r2 = p132g0.w.b(r2)
            int r11 = p233l0.C5287j0.a(r5, r2)
            goto L277
        L1cc:
            java.lang.String r6 = K3.C.b(r2)
            long r7 = Nj.C1727u0.d(r3, r3)
            r10 = 12
            r9 = 0
            p233l0.m1.i(r5, r6, r7, r9, r10)
            goto L277
        L1dc:
            boolean r2 = p233l0.C5269a0.b(r20)
            if (r2 == 0) goto L276
            android.view.inputmethod.RemoveSpaceGesture r2 = p233l0.C5271b0.a(r20)
            z1.Q r12 = r3.c()
            android.graphics.PointF r7 = K3.D.a(r2)
            long r13 = p233l0.C5291l0.g(r7)
            android.graphics.PointF r7 = p233l0.I.a(r2)
            long r15 = p233l0.C5291l0.g(r7)
            m1.A r17 = r3.e()
            r18 = r4
            long r3 = p233l0.C5291l0.b(r12, r13, r15, r17, r18)
            boolean r7 = p507z1.W.d(r3)
            if (r7 == 0) goto L213
            android.view.inputmethod.HandwritingGesture r2 = p132g0.w.b(r2)
            int r11 = p233l0.C5287j0.a(r5, r2)
            goto L277
        L213:
            kotlin.jvm.internal.D r7 = new kotlin.jvm.internal.D
            r7.<init>()
            r7.f62967a = r6
            kotlin.jvm.internal.D r8 = new kotlin.jvm.internal.D
            r8.<init>()
            r8.f62967a = r6
            k0.b r9 = r5.d()
            java.lang.String r9 = Nj.C1727u0.o(r3, r9)
            Gj.n r10 = new Gj.n
            java.lang.String r12 = "\\s+"
            r10.<init>(r12)
            X.G r12 = new X.G
            r13 = 2
            r12.<init>(r7, r13, r8)
            java.lang.String r9 = r10.g(r9, r12)
            int r10 = r7.f62967a
            if (r10 == r6) goto L26d
            int r12 = r8.f62967a
            if (r12 != r6) goto L243
            goto L26d
        L243:
            r2 = 32
            long r13 = r3 >> r2
            int r2 = (int) r13
            int r10 = r10 + r2
            int r2 = r2 + r12
            long r12 = Nj.C1727u0.d(r10, r2)
            int r2 = r7.f62967a
            int r6 = r9.length()
            int r3 = p507z1.W.e(r3)
            int r4 = r8.f62967a
            int r3 = r3 - r4
            int r6 = r6 - r3
            java.lang.String r6 = r9.substring(r2, r6)
            java.lang.String r2 = "substring(...)"
            kotlin.jvm.internal.l.f(r6, r2)
            r10 = 12
            r9 = 0
            r7 = r12
            p233l0.m1.i(r5, r6, r7, r9, r10)
            goto L277
        L26d:
            android.view.inputmethod.HandwritingGesture r2 = p132g0.w.b(r2)
            int r11 = p233l0.C5287j0.a(r5, r2)
            goto L277
        L276:
            r11 = 2
        L277:
            if (r1 != 0) goto L27a
        L279:
            return
        L27a:
            if (r0 == 0) goto L285
            l0.l r2 = new l0.l
            r2.<init>(r1, r11)
            r0.execute(r2)
            return
        L285:
            r1.accept(r11)
            return
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(java.lang.String r1, android.os.Bundle r2) {
            r0 = this;
            java.util.Objects.toString(r2)
            z2.b r0 = r0.f63056c
            boolean r0 = r0.performPrivateCommand(r1, r2)
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(android.view.inputmethod.PreviewableHandwritingGesture r6, android.os.CancellationSignal r7) {
            r5 = this;
            java.util.Objects.toString(r6)
            java.util.Objects.toString(r7)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 0
            r2 = 34
            if (r0 >= r2) goto Le
            return r1
        Le:
            l0.i$c r5 = r5.f63054a
            if (r0 < r2) goto Lbc
            boolean r0 = p233l0.P.a(r6)
            l0.m1 r2 = r5.f63263b
            l0.l1 r5 = r5.f63268g
            r3 = 1
            if (r0 == 0) goto L3b
            android.view.inputmethod.SelectGesture r6 = p233l0.Q.a(r6)
            android.graphics.RectF r0 = p233l0.L.a(r6)
            U0.d r0 = com.apple.android.music.library3.librarypin.q.s(r0)
            int r6 = p233l0.M.a(r6)
            if (r6 == r3) goto L31
            r6 = r1
            goto L32
        L31:
            r6 = r3
        L32:
            long r5 = p233l0.C5291l0.k(r5, r0, r6)
            p233l0.C5287j0.c(r2, r5, r1)
            goto Lb1
        L3b:
            boolean r0 = p233l0.S.a(r6)
            if (r0 == 0) goto L5d
            android.view.inputmethod.DeleteGesture r6 = p233l0.U.a(r6)
            android.graphics.RectF r0 = p233l0.K.a(r6)
            U0.d r0 = com.apple.android.music.library3.librarypin.q.s(r0)
            int r6 = p233l0.J.a(r6)
            if (r6 == r3) goto L54
            goto L55
        L54:
            r1 = r3
        L55:
            long r5 = p233l0.C5291l0.k(r5, r0, r1)
            p233l0.C5287j0.c(r2, r5, r3)
            goto Lb1
        L5d:
            boolean r0 = p233l0.V.a(r6)
            if (r0 == 0) goto L88
            android.view.inputmethod.SelectRangeGesture r6 = p233l0.W.a(r6)
            android.graphics.RectF r0 = p215k2.b.a(r6)
            U0.d r0 = com.apple.android.music.library3.librarypin.q.s(r0)
            android.graphics.RectF r4 = p233l0.T.a(r6)
            U0.d r4 = com.apple.android.music.library3.librarypin.q.s(r4)
            int r6 = p233l0.C5275d0.a(r6)
            if (r6 == r3) goto L7f
            r6 = r1
            goto L80
        L7f:
            r6 = r3
        L80:
            long r5 = p233l0.C5291l0.d(r5, r0, r4, r6)
            p233l0.C5287j0.c(r2, r5, r1)
            goto Lb1
        L88:
            boolean r0 = L4.n.b(r6)
            if (r0 == 0) goto Lbc
            android.view.inputmethod.DeleteRangeGesture r6 = p233l0.X.b(r6)
            android.graphics.RectF r0 = p233l0.C5279f0.a(r6)
            U0.d r0 = com.apple.android.music.library3.librarypin.q.s(r0)
            android.graphics.RectF r4 = p233l0.C5281g0.a(r6)
            U0.d r4 = com.apple.android.music.library3.librarypin.q.s(r4)
            int r6 = p132g0.x.a(r6)
            if (r6 == r3) goto La9
            goto Laa
        La9:
            r1 = r3
        Laa:
            long r5 = p233l0.C5291l0.d(r5, r0, r4, r1)
            p233l0.C5287j0.c(r2, r5, r3)
        Lb1:
            if (r7 == 0) goto Lbb
            l0.i0 r5 = new l0.i0
            r5.<init>(r2)
            r7.setOnCancelListener(r5)
        Lbb:
            return r3
        Lbc:
            return r1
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
            l0.i$c r9 = r9.f63054a
            l0.B r9 = r9.f63267f
            r0 = r10 & 1
            r1 = 1
            r2 = 0
            if (r0 == 0) goto Lc
            r0 = r1
            goto Ld
        Lc:
            r0 = r2
        Ld:
            r3 = r10 & 2
            if (r3 == 0) goto L13
            r3 = r1
            goto L14
        L13:
            r3 = r2
        L14:
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 33
            if (r4 < r5) goto L4f
            r5 = r10 & 16
            if (r5 == 0) goto L20
            r5 = r1
            goto L21
        L20:
            r5 = r2
        L21:
            r6 = r10 & 8
            if (r6 == 0) goto L27
            r6 = r1
            goto L28
        L27:
            r6 = r2
        L28:
            r7 = r10 & 4
            if (r7 == 0) goto L2e
            r7 = r1
            goto L2f
        L2e:
            r7 = r2
        L2f:
            r8 = 34
            if (r4 < r8) goto L38
            r10 = r10 & 32
            if (r10 == 0) goto L38
            r2 = r1
        L38:
            if (r5 != 0) goto L4c
            if (r6 != 0) goto L4c
            if (r7 != 0) goto L4c
            if (r2 != 0) goto L4c
            if (r4 < r8) goto L47
            r10 = r1
            r2 = r10
            r5 = r2
            r6 = r5
            goto L52
        L47:
            r5 = r1
            r6 = r5
            r10 = r2
            r2 = r6
            goto L52
        L4c:
            r10 = r2
            r2 = r7
            goto L52
        L4f:
            r5 = r1
            r6 = r5
            r10 = r2
        L52:
            r9.f62998f = r5
            r9.f62999g = r6
            r9.f63000h = r2
            r9.f63001i = r10
            if (r0 == 0) goto L67
            android.view.inputmethod.CursorAnchorInfo r10 = r9.a()
            if (r10 == 0) goto L67
            l0.p r0 = r9.f62995c
            r0.c(r10)
        L67:
            r10 = 0
            if (r3 == 0) goto L85
            Nj.J0 r0 = r9.f62997e
            if (r0 == 0) goto L75
            boolean r0 = r0.isActive()
            if (r0 != r1) goto L75
            goto L8e
        L75:
            Nj.I r0 = Nj.I.UNDISPATCHED
            l0.A r2 = new l0.A
            r2.<init>(r9, r10)
            Nj.G r3 = r9.f62996d
            Nj.J0 r10 = Nj.C1699g.c(r3, r10, r0, r2, r1)
            r9.f62997e = r10
            goto L8e
        L85:
            Nj.J0 r0 = r9.f62997e
            if (r0 == 0) goto L8c
            r0.a(r10)
        L8c:
            r9.f62997e = r10
        L8e:
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(android.view.KeyEvent r2) {
            r1 = this;
            java.util.Objects.toString(r2)
            l0.i$c r1 = r1.f63054a
            l0.p r1 = r1.f63264c
            android.view.inputmethod.InputMethodManager r0 = r1.a()
            android.view.View r1 = r1.f63351a
            r0.dispatchKeyEventFromInputMethod(r1, r2)
            r1 = 1
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int r2, int r3) {
            r1 = this;
            l0.q0 r0 = new l0.q0
            r0.<init>(r2, r3)
            l0.i$c r1 = r1.f63054a
            r1.a(r0)
            r1 = 1
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(java.lang.CharSequence r35, int r36) {
            r34 = this;
            r0 = r35
            java.util.Objects.toString(r0)
            r1 = 1
            if (r0 != 0) goto L9
            return r1
        L9:
            java.lang.String r2 = r0.toString()
            boolean r3 = r0 instanceof android.text.Spanned
            r4 = 0
            if (r3 == 0) goto L15
            android.text.Spanned r0 = (android.text.Spanned) r0
            goto L16
        L15:
            r0 = r4
        L16:
            if (r0 == 0) goto L221
            int r3 = r0.length()
            java.lang.Class<java.lang.Object> r5 = java.lang.Object.class
            r6 = 0
            java.lang.Object[] r3 = r0.getSpans(r6, r3, r5)
            int r5 = r3.length
            r8 = r4
            r7 = r6
        L26:
            if (r7 >= r5) goto L220
            r9 = r3[r7]
            boolean r10 = r9 instanceof android.text.style.BackgroundColorSpan
            if (r10 == 0) goto L5d
            z1.L r11 = new z1.L
            r10 = r9
            android.text.style.BackgroundColorSpan r10 = (android.text.style.BackgroundColorSpan) r10
            int r10 = r10.getBackgroundColor()
            long r26 = F3.m.c(r10)
            r28 = 0
            r29 = 0
            r12 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r30 = 63487(0xf7ff, float:8.8964E-41)
            r11.<init>(r12, r14, r16, r17, r18, r19, r20, r21, r23, r24, r25, r26, r28, r29, r30)
            goto L203
        L5d:
            boolean r10 = r9 instanceof android.text.style.ForegroundColorSpan
            if (r10 == 0) goto L90
            z1.L r11 = new z1.L
            r10 = r9
            android.text.style.ForegroundColorSpan r10 = (android.text.style.ForegroundColorSpan) r10
            int r10 = r10.getForegroundColor()
            long r12 = F3.m.c(r10)
            r28 = 0
            r29 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r30 = 65534(0xfffe, float:9.1833E-41)
            r11.<init>(r12, r14, r16, r17, r18, r19, r20, r21, r23, r24, r25, r26, r28, r29, r30)
            goto L203
        L90:
            boolean r10 = r9 instanceof android.text.style.StrikethroughSpan
            if (r10 == 0) goto Lba
            z1.L r11 = new z1.L
            K1.i r28 = K1.i.f9877d
            r26 = 0
            r29 = 0
            r12 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r30 = 61439(0xefff, float:8.6094E-41)
            r11.<init>(r12, r14, r16, r17, r18, r19, r20, r21, r23, r24, r25, r26, r28, r29, r30)
            goto L203
        Lba:
            boolean r10 = r9 instanceof android.text.style.StyleSpan
            if (r10 == 0) goto L14f
            r10 = r9
            android.text.style.StyleSpan r10 = (android.text.style.StyleSpan) r10
            int r10 = r10.getStyle()
            if (r10 == r1) goto L128
            r11 = 2
            if (r10 == r11) goto Lfc
            r11 = 3
            if (r10 == r11) goto Ld0
        Lcd:
            r11 = r4
            goto L203
        Ld0:
            z1.L r12 = new z1.L
            D1.p r17 = D1.p.f2519f
            D1.n r10 = new D1.n
            r10.<init>(r1)
            r30 = 0
            r31 = 65523(0xfff3, float:9.1817E-41)
            r13 = 0
            r15 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r29 = 0
            r18 = r10
            r12.<init>(r13, r15, r17, r18, r19, r20, r21, r22, r24, r25, r26, r27, r29, r30, r31)
            r11 = r12
            goto L203
        Lfc:
            z1.L r13 = new z1.L
            D1.n r10 = new D1.n
            r10.<init>(r1)
            r31 = 0
            r32 = 65527(0xfff7, float:9.1823E-41)
            r14 = 0
            r16 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r30 = 0
            r19 = r10
            r13.<init>(r14, r16, r18, r19, r20, r21, r22, r23, r25, r26, r27, r28, r30, r31, r32)
        L125:
            r11 = r13
            goto L203
        L128:
            z1.L r14 = new z1.L
            D1.p r19 = D1.p.f2519f
            r32 = 0
            r33 = 65531(0xfffb, float:9.1828E-41)
            r15 = 0
            r17 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r31 = 0
            r14.<init>(r15, r17, r19, r20, r21, r22, r23, r24, r26, r27, r28, r29, r31, r32, r33)
            r11 = r14
            goto L203
        L14f:
            boolean r10 = r9 instanceof android.text.style.TypefaceSpan
            if (r10 == 0) goto L1db
            r10 = r9
            android.text.style.TypefaceSpan r10 = (android.text.style.TypefaceSpan) r10
            java.lang.String r11 = r10.getFamily()
            D1.r r12 = D1.f.f2500e
            java.lang.String r13 = r12.f2523f
            boolean r13 = kotlin.jvm.internal.l.c(r11, r13)
            if (r13 == 0) goto L167
        L164:
            r21 = r12
            goto L1b7
        L167:
            D1.r r12 = D1.f.f2499d
            java.lang.String r13 = r12.f2523f
            boolean r13 = kotlin.jvm.internal.l.c(r11, r13)
            if (r13 == 0) goto L172
            goto L164
        L172:
            D1.r r12 = D1.f.f2497b
            java.lang.String r13 = r12.f2523f
            boolean r13 = kotlin.jvm.internal.l.c(r11, r13)
            if (r13 == 0) goto L17d
            goto L164
        L17d:
            D1.r r12 = D1.f.f2498c
            java.lang.String r13 = r12.f2523f
            boolean r11 = kotlin.jvm.internal.l.c(r11, r13)
            if (r11 == 0) goto L188
            goto L164
        L188:
            java.lang.String r10 = r10.getFamily()
            if (r10 == 0) goto L1b5
            int r11 = r10.length()
            if (r11 != 0) goto L195
            goto L1b5
        L195:
            android.graphics.Typeface r10 = android.graphics.Typeface.create(r10, r6)
            android.graphics.Typeface r11 = android.graphics.Typeface.DEFAULT
            boolean r12 = kotlin.jvm.internal.l.c(r10, r11)
            if (r12 != 0) goto L1ac
            android.graphics.Typeface r11 = android.graphics.Typeface.create(r11, r6)
            boolean r11 = kotlin.jvm.internal.l.c(r10, r11)
            if (r11 != 0) goto L1ac
            goto L1ad
        L1ac:
            r10 = r4
        L1ad:
            if (r10 == 0) goto L1b5
            D1.s r10 = D1.b.b(r10)
            r12 = r10
            goto L164
        L1b5:
            r12 = r4
            goto L164
        L1b7:
            z1.L r13 = new z1.L
            r31 = 0
            r32 = 65503(0xffdf, float:9.1789E-41)
            r14 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r30 = 0
            r13.<init>(r14, r16, r18, r19, r20, r21, r22, r23, r25, r26, r27, r28, r30, r31, r32)
            goto L125
        L1db:
            boolean r10 = r9 instanceof android.text.style.UnderlineSpan
            if (r10 == 0) goto Lcd
            z1.L r11 = new z1.L
            K1.i r28 = K1.i.f9876c
            r26 = 0
            r29 = 0
            r12 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r30 = 61439(0xefff, float:8.6094E-41)
            r11.<init>(r12, r14, r16, r17, r18, r19, r20, r21, r23, r24, r25, r26, r28, r29, r30)
        L203:
            if (r11 == 0) goto L21c
            if (r8 != 0) goto L20c
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        L20c:
            z1.c$d r10 = new z1.c$d
            int r12 = r0.getSpanStart(r9)
            int r9 = r0.getSpanEnd(r9)
            r10.<init>(r12, r9, r11)
            r8.add(r10)
        L21c:
            int r7 = r7 + 1
            goto L26
        L220:
            r4 = r8
        L221:
            l0.o0 r0 = new l0.o0
            r3 = r36
            r0.<init>(r3, r2, r4)
            r2 = r34
            l0.i$c r2 = r2.f63054a
            r2.a(r0)
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int r2, int r3) {
            r1 = this;
            l0.i$c r1 = r1.f63054a
            l0.n0 r0 = new l0.n0
            r0.<init>(r2, r3, r1)
            r1.a(r0)
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            S.g0 r1 = r1.f63271j
            r1.invoke(r2)
            r1 = 1
            return r1
    }
}
