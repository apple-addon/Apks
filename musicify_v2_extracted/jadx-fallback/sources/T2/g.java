package T2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements android.text.TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.widget.EditText f20808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T2.g.a f20809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20810c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends androidx.emoji2.text.c.e implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.ref.WeakReference f20811a;

        public a(android.widget.EditText r2) {
                r1 = this;
                r1.<init>()
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                r0.<init>(r2)
                r1.f20811a = r0
                return
        }

        @Override // androidx.emoji2.text.c.e
        public final void b() {
                r1 = this;
                java.lang.ref.WeakReference r0 = r1.f20811a
                java.lang.Object r0 = r0.get()
                android.widget.EditText r0 = (android.widget.EditText) r0
                if (r0 != 0) goto Lb
                goto L11
            Lb:
                android.os.Handler r0 = r0.getHandler()
                if (r0 != 0) goto L12
            L11:
                return
            L12:
                r0.post(r1)
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                java.lang.ref.WeakReference r1 = r1.f20811a
                java.lang.Object r1 = r1.get()
                android.widget.EditText r1 = (android.widget.EditText) r1
                r0 = 1
                T2.g.a(r1, r0)
                return
        }
    }

    public g(android.widget.EditText r1) {
            r0 = this;
            r0.<init>()
            r0.f20808a = r1
            r1 = 1
            r0.f20810c = r1
            return
    }

    public static void a(android.widget.EditText r4, int r5) {
            r0 = 1
            if (r5 != r0) goto L3d
            if (r4 == 0) goto L3d
            boolean r5 = r4.isAttachedToWindow()
            if (r5 == 0) goto L3d
            android.text.Editable r4 = r4.getEditableText()
            int r5 = android.text.Selection.getSelectionStart(r4)
            int r0 = android.text.Selection.getSelectionEnd(r4)
            androidx.emoji2.text.c r1 = androidx.emoji2.text.c.a()
            r2 = 0
            if (r4 != 0) goto L20
            r3 = r2
            goto L27
        L20:
            r1.getClass()
            int r3 = r4.length()
        L27:
            r1.g(r2, r3, r2, r4)
            if (r5 < 0) goto L32
            if (r0 < 0) goto L32
            android.text.Selection.setSelection(r4, r5, r0)
            return
        L32:
            if (r5 < 0) goto L38
            android.text.Selection.setSelection(r4, r5)
            return
        L38:
            if (r0 < 0) goto L3d
            android.text.Selection.setSelection(r4, r0)
        L3d:
            return
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(android.text.Editable r1) {
            r0 = this;
            return
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
            r0 = this;
            return
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(java.lang.CharSequence r3, int r4, int r5, int r6) {
            r2 = this;
            android.widget.EditText r0 = r2.f20808a
            boolean r1 = r0.isInEditMode()
            if (r1 != 0) goto L4a
            boolean r1 = r2.f20810c
            if (r1 == 0) goto L4a
            boolean r1 = androidx.emoji2.text.c.d()
            if (r1 != 0) goto L13
            goto L4a
        L13:
            if (r5 > r6) goto L4a
            boolean r5 = r3 instanceof android.text.Spannable
            if (r5 == 0) goto L4a
            androidx.emoji2.text.c r5 = androidx.emoji2.text.c.a()
            int r5 = r5.c()
            if (r5 == 0) goto L36
            r1 = 1
            if (r5 == r1) goto L2a
            r3 = 3
            if (r5 == r3) goto L36
            goto L4a
        L2a:
            android.text.Spannable r3 = (android.text.Spannable) r3
            androidx.emoji2.text.c r2 = androidx.emoji2.text.c.a()
            int r6 = r6 + r4
            r5 = 0
            r2.g(r4, r6, r5, r3)
            return
        L36:
            androidx.emoji2.text.c r3 = androidx.emoji2.text.c.a()
            T2.g$a r4 = r2.f20809b
            if (r4 != 0) goto L45
            T2.g$a r4 = new T2.g$a
            r4.<init>(r0)
            r2.f20809b = r4
        L45:
            T2.g$a r2 = r2.f20809b
            r3.h(r2)
        L4a:
            return
    }
}
