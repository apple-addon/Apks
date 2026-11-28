package T2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements android.text.InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.widget.TextView f20797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T2.d.a f20798b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends androidx.emoji2.text.c.e implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.ref.WeakReference f20799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.ref.WeakReference f20800b;

        public a(android.widget.TextView r2, T2.d r3) {
                r1 = this;
                r1.<init>()
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                r0.<init>(r2)
                r1.f20799a = r0
                java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
                r2.<init>(r3)
                r1.f20800b = r2
                return
        }

        @Override // androidx.emoji2.text.c.e
        public final void b() {
                r1 = this;
                java.lang.ref.WeakReference r0 = r1.f20799a
                java.lang.Object r0 = r0.get()
                android.widget.TextView r0 = (android.widget.TextView) r0
                if (r0 != 0) goto Lb
                goto L14
            Lb:
                android.os.Handler r0 = r0.getHandler()
                if (r0 == 0) goto L14
                r0.post(r1)
            L14:
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r5 = this;
                java.lang.ref.WeakReference r0 = r5.f20799a
                java.lang.Object r0 = r0.get()
                android.widget.TextView r0 = (android.widget.TextView) r0
                java.lang.ref.WeakReference r5 = r5.f20800b
                java.lang.Object r5 = r5.get()
                android.text.InputFilter r5 = (android.text.InputFilter) r5
                if (r5 == 0) goto L6d
                if (r0 != 0) goto L15
                goto L6d
            L15:
                android.text.InputFilter[] r1 = r0.getFilters()
                if (r1 != 0) goto L1c
                goto L6d
            L1c:
                r2 = 0
                r3 = r2
            L1e:
                int r4 = r1.length
                if (r3 >= r4) goto L6d
                r4 = r1[r3]
                if (r4 != r5) goto L6a
                boolean r5 = r0.isAttachedToWindow()
                if (r5 == 0) goto L6d
                java.lang.CharSequence r5 = r0.getText()
                androidx.emoji2.text.c r1 = androidx.emoji2.text.c.a()
                if (r5 != 0) goto L37
                r3 = r2
                goto L3e
            L37:
                r1.getClass()
                int r3 = r5.length()
            L3e:
                java.lang.CharSequence r1 = r1.g(r2, r3, r2, r5)
                if (r5 != r1) goto L45
                goto L6d
            L45:
                int r5 = android.text.Selection.getSelectionStart(r1)
                int r2 = android.text.Selection.getSelectionEnd(r1)
                r0.setText(r1)
                boolean r0 = r1 instanceof android.text.Spannable
                if (r0 == 0) goto L6d
                android.text.Spannable r1 = (android.text.Spannable) r1
                if (r5 < 0) goto L5e
                if (r2 < 0) goto L5e
                android.text.Selection.setSelection(r1, r5, r2)
                return
            L5e:
                if (r5 < 0) goto L64
                android.text.Selection.setSelection(r1, r5)
                return
            L64:
                if (r2 < 0) goto L6d
                android.text.Selection.setSelection(r1, r2)
                return
            L6a:
                int r3 = r3 + 1
                goto L1e
            L6d:
                return
        }
    }

    public d(android.widget.TextView r1) {
            r0 = this;
            r0.<init>()
            r0.f20797a = r1
            return
    }

    @Override // android.text.InputFilter
    public final java.lang.CharSequence filter(java.lang.CharSequence r4, int r5, int r6, android.text.Spanned r7, int r8, int r9) {
            r3 = this;
            android.widget.TextView r0 = r3.f20797a
            boolean r1 = r0.isInEditMode()
            if (r1 == 0) goto L9
            goto L48
        L9:
            androidx.emoji2.text.c r1 = androidx.emoji2.text.c.a()
            int r1 = r1.c()
            if (r1 == 0) goto L49
            r2 = 1
            if (r1 == r2) goto L1a
            r5 = 3
            if (r1 == r5) goto L49
            goto L48
        L1a:
            if (r9 != 0) goto L2b
            if (r8 != 0) goto L2b
            int r3 = r7.length()
            if (r3 != 0) goto L2b
            java.lang.CharSequence r3 = r0.getText()
            if (r4 != r3) goto L2b
            goto L48
        L2b:
            if (r4 == 0) goto L48
            if (r5 != 0) goto L36
            int r3 = r4.length()
            if (r6 != r3) goto L36
            goto L3a
        L36:
            java.lang.CharSequence r4 = r4.subSequence(r5, r6)
        L3a:
            androidx.emoji2.text.c r3 = androidx.emoji2.text.c.a()
            int r5 = r4.length()
            r6 = 0
            java.lang.CharSequence r3 = r3.g(r6, r5, r6, r4)
            return r3
        L48:
            return r4
        L49:
            androidx.emoji2.text.c r5 = androidx.emoji2.text.c.a()
            T2.d$a r6 = r3.f20798b
            if (r6 != 0) goto L58
            T2.d$a r6 = new T2.d$a
            r6.<init>(r0, r3)
            r3.f20798b = r6
        L58:
            T2.d$a r3 = r3.f20798b
            r5.h(r3)
            return r4
    }
}
