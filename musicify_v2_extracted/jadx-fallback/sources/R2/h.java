package R2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.emoji2.text.c.d f16442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final R2.l f16443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final R2.c f16444c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements R2.h.b<R2.p> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public R2.p f16445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.emoji2.text.c.d f16446b;

        public a(R2.p r1, androidx.emoji2.text.c.d r2) {
                r0 = this;
                r0.<init>()
                r0.f16445a = r1
                r0.f16446b = r2
                return
        }

        @Override // R2.h.b
        public final boolean a(java.lang.CharSequence r4, int r5, int r6, R2.n r7) {
                r3 = this;
                int r0 = r7.f16476c
                r0 = r0 & 4
                r1 = 1
                if (r0 <= 0) goto L8
                return r1
            L8:
                R2.p r0 = r3.f16445a
                if (r0 != 0) goto L20
                R2.p r0 = new R2.p
                boolean r2 = r4 instanceof android.text.Spannable
                if (r2 == 0) goto L15
                android.text.Spannable r4 = (android.text.Spannable) r4
                goto L1b
            L15:
                android.text.SpannableString r2 = new android.text.SpannableString
                r2.<init>(r4)
                r4 = r2
            L1b:
                r0.<init>(r4)
                r3.f16445a = r0
            L20:
                androidx.emoji2.text.c$d r4 = r3.f16446b
                r4.getClass()
                R2.o r4 = new R2.o
                r4.<init>(r7)
                R2.p r3 = r3.f16445a
                r7 = 33
                r3.setSpan(r4, r5, r6, r7)
                return r1
        }

        @Override // R2.h.b
        public final R2.p getResult() {
                r0 = this;
                R2.p r0 = r0.f16445a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        boolean a(java.lang.CharSequence r1, int r2, int r3, R2.n r4);

        T getResult();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements R2.h.b<R2.h.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f16447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16448b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f16449c;

        public c(int r2) {
                r1 = this;
                r1.<init>()
                r0 = -1
                r1.f16448b = r0
                r1.f16449c = r0
                r1.f16447a = r2
                return
        }

        @Override // R2.h.b
        public final boolean a(java.lang.CharSequence r1, int r2, int r3, R2.n r4) {
                r0 = this;
                r1 = 0
                int r4 = r0.f16447a
                if (r2 > r4) goto Lc
                if (r4 >= r3) goto Lc
                r0.f16448b = r2
                r0.f16449c = r3
                return r1
            Lc:
                if (r3 > r4) goto L10
                r0 = 1
                return r0
            L10:
                return r1
        }

        @Override // R2.h.b
        public final R2.h.c getResult() {
                r0 = this;
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements R2.h.b<R2.h.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f16450a;

        public d(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f16450a = r1
                return
        }

        @Override // R2.h.b
        public final boolean a(java.lang.CharSequence r1, int r2, int r3, R2.n r4) {
                r0 = this;
                java.lang.CharSequence r1 = r1.subSequence(r2, r3)
                java.lang.String r0 = r0.f16450a
                boolean r0 = android.text.TextUtils.equals(r1, r0)
                if (r0 == 0) goto L16
                int r0 = r4.f16476c
                r0 = r0 & 3
                r0 = r0 | 4
                r4.f16476c = r0
                r0 = 0
                return r0
            L16:
                r0 = 1
                return r0
        }

        @Override // R2.h.b
        public final R2.h.d getResult() {
                r0 = this;
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final R2.l.a f16452b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public R2.l.a f16453c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public R2.l.a f16454d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f16455e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f16456f;

        public e(R2.l.a r2) {
                r1 = this;
                r1.<init>()
                r0 = 1
                r1.f16451a = r0
                r1.f16452b = r2
                r1.f16453c = r2
                return
        }

        public final void a() {
                r1 = this;
                r0 = 1
                r1.f16451a = r0
                R2.l$a r0 = r1.f16452b
                r1.f16453c = r0
                r0 = 0
                r1.f16456f = r0
                return
        }

        public final boolean b() {
                r4 = this;
                R2.l$a r0 = r4.f16453c
                R2.n r0 = r0.f16468b
                S2.a r0 = r0.b()
                r1 = 6
                int r1 = r0.a(r1)
                r2 = 1
                if (r1 == 0) goto L1c
                java.nio.ByteBuffer r3 = r0.f19099b
                int r0 = r0.f19098a
                int r1 = r1 + r0
                byte r0 = r3.get(r1)
                if (r0 == 0) goto L1c
                return r2
            L1c:
                int r4 = r4.f16455e
                r0 = 65039(0xfe0f, float:9.1139E-41)
                if (r4 != r0) goto L24
                return r2
            L24:
                r4 = 0
                return r4
        }
    }

    public h(R2.l r8, androidx.emoji2.text.c.d r9, R2.c r10, java.util.Set r11) {
            r7 = this;
            r7.<init>()
            r7.f16442a = r9
            r7.f16443b = r8
            r7.f16444c = r10
            boolean r8 = r11.isEmpty()
            if (r8 == 0) goto L10
            goto L38
        L10:
            java.util.Iterator r8 = r11.iterator()
        L14:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L38
            java.lang.Object r9 = r8.next()
            int[] r9 = (int[]) r9
            java.lang.String r1 = new java.lang.String
            int r10 = r9.length
            r11 = 0
            r1.<init>(r9, r11, r10)
            R2.h$d r6 = new R2.h$d
            r6.<init>(r1)
            int r3 = r1.length()
            r2 = 0
            r4 = 1
            r5 = 1
            r0 = r7
            r0.c(r1, r2, r3, r4, r5, r6)
            goto L14
        L38:
            return
    }

    public static boolean a(android.text.Editable r6, android.view.KeyEvent r7, boolean r8) {
            int r7 = r7.getMetaState()
            boolean r7 = android.view.KeyEvent.metaStateHasNoModifiers(r7)
            r0 = 0
            if (r7 != 0) goto Lc
            goto L4b
        Lc:
            int r7 = android.text.Selection.getSelectionStart(r6)
            int r1 = android.text.Selection.getSelectionEnd(r6)
            r2 = -1
            if (r7 == r2) goto L4b
            if (r1 == r2) goto L4b
            if (r7 == r1) goto L1c
            goto L4b
        L1c:
            java.lang.Class<R2.i> r2 = R2.i.class
            java.lang.Object[] r1 = r6.getSpans(r7, r1, r2)
            R2.i[] r1 = (R2.i[]) r1
            if (r1 == 0) goto L4b
            int r2 = r1.length
            if (r2 <= 0) goto L4b
            int r2 = r1.length
            r3 = r0
        L2b:
            if (r3 >= r2) goto L4b
            r4 = r1[r3]
            int r5 = r6.getSpanStart(r4)
            int r4 = r6.getSpanEnd(r4)
            if (r8 == 0) goto L3b
            if (r5 == r7) goto L43
        L3b:
            if (r8 != 0) goto L3f
            if (r4 == r7) goto L43
        L3f:
            if (r7 <= r5) goto L48
            if (r7 >= r4) goto L48
        L43:
            r6.delete(r5, r4)
            r6 = 1
            return r6
        L48:
            int r3 = r3 + 1
            goto L2b
        L4b:
            return r0
    }

    public final boolean b(java.lang.CharSequence r7, int r8, int r9, R2.n r10) {
            r6 = this;
            r0 = 1
            int r1 = r10.f16476c
            r1 = r1 & 3
            r2 = 2
            r3 = 0
            if (r1 != 0) goto L5f
            R2.c r6 = r6.f16444c
            S2.a r1 = r10.b()
            r4 = 8
            int r4 = r1.a(r4)
            if (r4 == 0) goto L1f
            java.nio.ByteBuffer r5 = r1.f19099b
            int r1 = r1.f19098a
            int r4 = r4 + r1
            r5.getShort(r4)
        L1f:
            r6.getClass()
            java.lang.ThreadLocal<java.lang.StringBuilder> r1 = R2.c.f16435b
            java.lang.Object r4 = r1.get()
            if (r4 != 0) goto L32
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r1.set(r4)
        L32:
            java.lang.Object r1 = r1.get()
            java.lang.StringBuilder r1 = (java.lang.StringBuilder) r1
            r1.setLength(r3)
        L3b:
            if (r8 >= r9) goto L46
            char r4 = r7.charAt(r8)
            r1.append(r4)
            int r8 = r8 + r0
            goto L3b
        L46:
            android.text.TextPaint r6 = r6.f16436a
            java.lang.String r7 = r1.toString()
            int r8 = p272n2.c.f65674a
            boolean r6 = r6.hasGlyph(r7)
            int r7 = r10.f16476c
            r7 = r7 & 4
            if (r6 == 0) goto L5b
            r6 = r7 | 2
            goto L5d
        L5b:
            r6 = r7 | 1
        L5d:
            r10.f16476c = r6
        L5f:
            int r6 = r10.f16476c
            r6 = r6 & 3
            if (r6 != r2) goto L66
            return r0
        L66:
            return r3
    }

    public final <T> T c(java.lang.CharSequence r17, int r18, int r19, int r20, boolean r21, R2.h.b<T> r22) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r19
            r3 = r20
            r4 = r22
            R2.h$e r5 = new R2.h$e
            R2.l r6 = r0.f16443b
            R2.l$a r6 = r6.f16465c
            r5.<init>(r6)
            int r6 = java.lang.Character.codePointAt(r17, r18)
            r7 = 1
            r8 = 0
            r9 = r6
            r11 = r7
            r10 = r8
            r6 = r18
        L1e:
            r8 = r6
        L1f:
            r12 = 2
            if (r6 >= r2) goto Lca
            if (r10 >= r3) goto Lca
            if (r11 == 0) goto Lca
            R2.l$a r13 = r5.f16453c
            android.util.SparseArray<R2.l$a> r13 = r13.f16467a
            if (r13 != 0) goto L2e
            r13 = 0
            goto L34
        L2e:
            java.lang.Object r13 = r13.get(r9)
            R2.l$a r13 = (R2.l.a) r13
        L34:
            int r14 = r5.f16451a
            r15 = 3
            if (r14 == r12) goto L48
            if (r13 != 0) goto L40
            r5.a()
        L3e:
            r13 = r7
            goto L88
        L40:
            r5.f16451a = r12
            r5.f16453c = r13
            r5.f16456f = r7
        L46:
            r13 = r12
            goto L88
        L48:
            if (r13 == 0) goto L52
            r5.f16453c = r13
            int r13 = r5.f16456f
            int r13 = r13 + r7
            r5.f16456f = r13
            goto L46
        L52:
            r13 = 65038(0xfe0e, float:9.1138E-41)
            if (r9 != r13) goto L5b
            r5.a()
            goto L3e
        L5b:
            r13 = 65039(0xfe0f, float:9.1139E-41)
            if (r9 != r13) goto L61
            goto L46
        L61:
            R2.l$a r13 = r5.f16453c
            R2.n r14 = r13.f16468b
            if (r14 == 0) goto L84
            int r14 = r5.f16456f
            if (r14 != r7) goto L7e
            boolean r13 = r5.b()
            if (r13 == 0) goto L7a
            R2.l$a r13 = r5.f16453c
            r5.f16454d = r13
            r5.a()
        L78:
            r13 = r15
            goto L88
        L7a:
            r5.a()
            goto L3e
        L7e:
            r5.f16454d = r13
            r5.a()
            goto L78
        L84:
            r5.a()
            goto L3e
        L88:
            r5.f16455e = r9
            if (r13 == r7) goto Lb8
            if (r13 == r12) goto La9
            if (r13 == r15) goto L91
            goto L1f
        L91:
            if (r21 != 0) goto L9d
            R2.l$a r12 = r5.f16454d
            R2.n r12 = r12.f16468b
            boolean r12 = r0.b(r1, r8, r6, r12)
            if (r12 != 0) goto L1e
        L9d:
            R2.l$a r11 = r5.f16454d
            R2.n r11 = r11.f16468b
            boolean r11 = r4.a(r1, r8, r6, r11)
            int r10 = r10 + 1
            goto L1e
        La9:
            int r12 = java.lang.Character.charCount(r9)
            int r12 = r12 + r6
            if (r12 >= r2) goto Lb5
            int r6 = java.lang.Character.codePointAt(r1, r12)
            r9 = r6
        Lb5:
            r6 = r12
            goto L1f
        Lb8:
            int r6 = java.lang.Character.codePointAt(r1, r8)
            int r6 = java.lang.Character.charCount(r6)
            int r6 = r6 + r8
            if (r6 >= r2) goto L1e
            int r8 = java.lang.Character.codePointAt(r1, r6)
            r9 = r8
            goto L1e
        Lca:
            int r2 = r5.f16451a
            if (r2 != r12) goto Lf5
            R2.l$a r2 = r5.f16453c
            R2.n r2 = r2.f16468b
            if (r2 == 0) goto Lf5
            int r2 = r5.f16456f
            if (r2 > r7) goto Lde
            boolean r2 = r5.b()
            if (r2 == 0) goto Lf5
        Lde:
            if (r10 >= r3) goto Lf5
            if (r11 == 0) goto Lf5
            if (r21 != 0) goto Lee
            R2.l$a r2 = r5.f16453c
            R2.n r2 = r2.f16468b
            boolean r0 = r0.b(r1, r8, r6, r2)
            if (r0 != 0) goto Lf5
        Lee:
            R2.l$a r0 = r5.f16453c
            R2.n r0 = r0.f16468b
            r4.a(r1, r8, r6, r0)
        Lf5:
            java.lang.Object r0 = r4.getResult()
            return r0
    }
}
