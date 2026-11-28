package E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p020ai.InterfaceC2824d
public final class F implements android.view.inputmethod.InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E1.S f3055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E1.L f3058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList f3061g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3062h;

    public F(E1.L r1, E1.S r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f3055a = r2
            r0.f3056b = r3
            r0.f3058d = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f3061g = r1
            r1 = 1
            r0.f3062h = r1
            return
    }

    public final void b(E1.InterfaceC1051j r2) {
            r1 = this;
            int r0 = r1.f3057c
            int r0 = r0 + 1
            r1.f3057c = r0
            java.util.ArrayList r0 = r1.f3061g     // Catch: java.lang.Throwable -> Lf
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
            boolean r0 = r2.f3062h
            if (r0 == 0) goto Lb
            int r0 = r2.f3057c
            r1 = 1
            int r0 = r0 + r1
            r2.f3057c = r0
            return r1
        Lb:
            return r0
    }

    public final boolean c() {
            r3 = this;
            int r0 = r3.f3057c
            int r0 = r0 + (-1)
            r3.f3057c = r0
            if (r0 != 0) goto L22
            java.util.ArrayList r0 = r3.f3061g
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L22
            java.util.ArrayList r1 = p042bi.v.O0(r0)
            E1.S r2 = r3.f3055a
            java.lang.Object r2 = r2.f3096a
            E1.P r2 = (E1.P) r2
            oi.l<? super java.util.List<? extends E1.j>, kotlin.Unit> r2 = r2.f3082e
            r2.invoke(r1)
            r0.clear()
        L22:
            int r3 = r3.f3057c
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
            boolean r0 = r0.f3062h
            if (r0 == 0) goto L5
            r0 = 0
        L5:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
            r4 = this;
            java.util.ArrayList r0 = r4.f3061g
            r0.clear()
            r0 = 0
            r4.f3057c = r0
            r4.f3062h = r0
            E1.S r1 = r4.f3055a
            java.lang.Object r1 = r1.f3096a
            E1.P r1 = (E1.P) r1
            java.util.ArrayList r2 = r1.f3086i
            int r2 = r2.size()
        L16:
            if (r0 >= r2) goto L33
            java.util.ArrayList r3 = r1.f3086i
            java.lang.Object r3 = r3.get(r0)
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3
            java.lang.Object r3 = r3.get()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L30
            java.util.ArrayList r4 = r1.f3086i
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
            boolean r0 = r0.f3062h
            if (r0 == 0) goto L5
            r0 = 0
        L5:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(android.view.inputmethod.InputContentInfo r1, int r2, android.os.Bundle r3) {
            r0 = this;
            boolean r0 = r0.f3062h
            if (r0 == 0) goto L5
            r0 = 0
        L5:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(android.view.inputmethod.CorrectionInfo r1) {
            r0 = this;
            boolean r1 = r0.f3062h
            if (r1 == 0) goto L7
            boolean r0 = r0.f3056b
            return r0
        L7:
            return r1
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(java.lang.CharSequence r3, int r4) {
            r2 = this;
            boolean r0 = r2.f3062h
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
            boolean r0 = r1.f3062h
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
            boolean r0 = r1.f3062h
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
            boolean r0 = r1.f3062h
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
            E1.L r3 = r3.f3058d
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
            r2.f3060f = r0
            if (r0 == 0) goto L11
            if (r3 == 0) goto Lf
            int r1 = r3.token
        Lf:
            r2.f3059e = r1
        L11:
            E1.L r2 = r2.f3058d
            android.view.inputmethod.ExtractedText r2 = E1.C1059s.g(r2)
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
            E1.L r3 = r2.f3058d
            long r0 = r3.f3072b
            boolean r3 = p507z1.W.d(r0)
            if (r3 == 0) goto Lc
            r2 = 0
            return r2
        Lc:
            E1.L r2 = r2.f3058d
            z1.c r2 = E1.M.h(r2)
            java.lang.String r2 = r2.f86347b
            return r2
    }

    @Override // android.view.inputmethod.InputConnection
    public final java.lang.CharSequence getTextAfterCursor(int r1, int r2) {
            r0 = this;
            E1.L r0 = r0.f3058d
            z1.c r0 = E1.M.i(r0, r1)
            java.lang.String r0 = r0.f86347b
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final java.lang.CharSequence getTextBeforeCursor(int r1, int r2) {
            r0 = this;
            E1.L r0 = r0.f3058d
            z1.c r0 = E1.M.j(r0, r1)
            java.lang.String r0 = r0.f86347b
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int r3) {
            r2 = this;
            boolean r0 = r2.f3062h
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
            E1.L r1 = r2.f3058d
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
            boolean r0 = r2.f3062h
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
            E1.S r2 = r2.f3055a
            java.lang.Object r2 = r2.f3096a
            E1.P r2 = (E1.P) r2
            oi.l<? super E1.p, kotlin.Unit> r2 = r2.f3083f
            E1.p r1 = new E1.p
            r1.<init>(r3)
            r2.invoke(r1)
        L27:
            return r0
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(java.lang.String r1, android.os.Bundle r2) {
            r0 = this;
            boolean r0 = r0.f3062h
            if (r0 == 0) goto L5
            r0 = 1
        L5:
            return r0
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
            boolean r1 = r9.f3062h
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
            E1.S r9 = r9.f3055a
            java.lang.Object r9 = r9.f3096a
            E1.P r9 = (E1.P) r9
            E1.f r9 = r9.l
            java.lang.Object r4 = r9.f3113c
            monitor-enter(r4)
            r9.f3116f = r5     // Catch: java.lang.Throwable -> L71
            r9.f3117g = r6     // Catch: java.lang.Throwable -> L71
            r9.f3118h = r2     // Catch: java.lang.Throwable -> L71
            r9.f3119i = r10     // Catch: java.lang.Throwable -> L71
            if (r1 == 0) goto L73
            r9.f3115e = r0     // Catch: java.lang.Throwable -> L71
            E1.L r10 = r9.f3120j     // Catch: java.lang.Throwable -> L71
            if (r10 == 0) goto L73
            r9.a()     // Catch: java.lang.Throwable -> L71
            goto L73
        L71:
            r9 = move-exception
            goto L79
        L73:
            r9.f3114d = r3     // Catch: java.lang.Throwable -> L71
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
            boolean r0 = r1.f3062h
            if (r0 == 0) goto L17
            E1.S r1 = r1.f3055a
            java.lang.Object r1 = r1.f3096a
            E1.P r1 = (E1.P) r1
            java.lang.Object r1 = r1.f3087j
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
            boolean r0 = r2.f3062h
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
            boolean r0 = r2.f3062h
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
            boolean r0 = r1.f3062h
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
