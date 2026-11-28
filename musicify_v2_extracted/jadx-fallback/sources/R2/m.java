package R2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m extends android.text.SpannableStringBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Class<?> f16469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f16470b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements android.text.TextWatcher, android.text.SpanWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f16471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicInteger f16472b;

        public a(java.lang.Object r3) {
                r2 = this;
                r2.<init>()
                java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
                r1 = 0
                r0.<init>(r1)
                r2.f16472b = r0
                r2.f16471a = r3
                return
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(android.text.Editable r1) {
                r0 = this;
                java.lang.Object r0 = r0.f16471a
                android.text.TextWatcher r0 = (android.text.TextWatcher) r0
                r0.afterTextChanged(r1)
                return
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
                r0 = this;
                java.lang.Object r0 = r0.f16471a
                android.text.TextWatcher r0 = (android.text.TextWatcher) r0
                r0.beforeTextChanged(r1, r2, r3, r4)
                return
        }

        @Override // android.text.SpanWatcher
        public final void onSpanAdded(android.text.Spannable r2, java.lang.Object r3, int r4, int r5) {
                r1 = this;
                java.util.concurrent.atomic.AtomicInteger r0 = r1.f16472b
                int r0 = r0.get()
                if (r0 <= 0) goto Ld
                boolean r0 = r3 instanceof R2.i
                if (r0 == 0) goto Ld
                return
            Ld:
                java.lang.Object r1 = r1.f16471a
                android.text.SpanWatcher r1 = (android.text.SpanWatcher) r1
                r1.onSpanAdded(r2, r3, r4, r5)
                return
        }

        @Override // android.text.SpanWatcher
        public final void onSpanChanged(android.text.Spannable r8, java.lang.Object r9, int r10, int r11, int r12, int r13) {
                r7 = this;
                java.util.concurrent.atomic.AtomicInteger r0 = r7.f16472b
                int r0 = r0.get()
                if (r0 <= 0) goto Ld
                boolean r0 = r9 instanceof R2.i
                if (r0 == 0) goto Ld
                return
            Ld:
                java.lang.Object r7 = r7.f16471a
                r0 = r7
                android.text.SpanWatcher r0 = (android.text.SpanWatcher) r0
                r1 = r8
                r2 = r9
                r3 = r10
                r4 = r11
                r5 = r12
                r6 = r13
                r0.onSpanChanged(r1, r2, r3, r4, r5, r6)
                return
        }

        @Override // android.text.SpanWatcher
        public final void onSpanRemoved(android.text.Spannable r2, java.lang.Object r3, int r4, int r5) {
                r1 = this;
                java.util.concurrent.atomic.AtomicInteger r0 = r1.f16472b
                int r0 = r0.get()
                if (r0 <= 0) goto Ld
                boolean r0 = r3 instanceof R2.i
                if (r0 == 0) goto Ld
                return
            Ld:
                java.lang.Object r1 = r1.f16471a
                android.text.SpanWatcher r1 = (android.text.SpanWatcher) r1
                r1.onSpanRemoved(r2, r3, r4, r5)
                return
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
                r0 = this;
                java.lang.Object r0 = r0.f16471a
                android.text.TextWatcher r0 = (android.text.TextWatcher) r0
                r0.onTextChanged(r1, r2, r3, r4)
                return
        }
    }

    public m(java.lang.Class r1, R2.m r2, int r3, int r4) {
            r0 = this;
            r0.<init>(r2, r3, r4)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.f16470b = r2
            java.lang.String r2 = "watcherClass cannot be null"
            p133g1.c.f(r1, r2)
            r0.f16469a = r1
            return
    }

    public m(java.lang.Class<?> r1, java.lang.CharSequence r2) {
            r0 = this;
            r0.<init>(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.f16470b = r2
            java.lang.String r2 = "watcherClass cannot be null"
            p133g1.c.f(r1, r2)
            r0.f16469a = r1
            return
    }

    public final void a() {
            r3 = this;
            r0 = 0
        L1:
            java.util.ArrayList r1 = r3.f16470b
            int r2 = r1.size()
            if (r0 >= r2) goto L17
            java.lang.Object r1 = r1.get(r0)
            R2.m$a r1 = (R2.m.a) r1
            java.util.concurrent.atomic.AtomicInteger r1 = r1.f16472b
            r1.incrementAndGet()
            int r0 = r0 + 1
            goto L1
        L17:
            return
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final android.text.Editable append(char r1) {
            r0 = this;
            super.append(r1)
            return r0
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final android.text.Editable append(@android.annotation.SuppressLint({"UnknownNullness"}) java.lang.CharSequence r1) {
            r0 = this;
            super.append(r1)
            return r0
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final android.text.Editable append(@android.annotation.SuppressLint({"UnknownNullness"}) java.lang.CharSequence r1, int r2, int r3) {
            r0 = this;
            super.append(r1, r2, r3)
            return r0
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final android.text.SpannableStringBuilder append(char r1) {
            r0 = this;
            super.append(r1)
            return r0
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final android.text.SpannableStringBuilder append(@android.annotation.SuppressLint({"UnknownNullness"}) java.lang.CharSequence r1) {
            r0 = this;
            super.append(r1)
            return r0
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final android.text.SpannableStringBuilder append(@android.annotation.SuppressLint({"UnknownNullness"}) java.lang.CharSequence r1, int r2, int r3) {
            r0 = this;
            super.append(r1, r2, r3)
            return r0
    }

    @Override // android.text.SpannableStringBuilder
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final android.text.SpannableStringBuilder append(java.lang.CharSequence r1, java.lang.Object r2, int r3) {
            r0 = this;
            super.append(r1, r2, r3)
            return r0
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final java.lang.Appendable append(char r1) throws java.io.IOException {
            r0 = this;
            super.append(r1)
            return r0
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final java.lang.Appendable append(@android.annotation.SuppressLint({"UnknownNullness"}) java.lang.CharSequence r1) throws java.io.IOException {
            r0 = this;
            super.append(r1)
            return r0
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final java.lang.Appendable append(@android.annotation.SuppressLint({"UnknownNullness"}) java.lang.CharSequence r1, int r2, int r3) throws java.io.IOException {
            r0 = this;
            super.append(r1, r2, r3)
            return r0
    }

    public final void b() {
            r5 = this;
            r5.e()
            r0 = 0
            r1 = r0
        L5:
            java.util.ArrayList r2 = r5.f16470b
            int r3 = r2.size()
            if (r1 >= r3) goto L21
            java.lang.Object r2 = r2.get(r1)
            R2.m$a r2 = (R2.m.a) r2
            int r3 = r5.length()
            int r4 = r5.length()
            r2.onTextChanged(r5, r0, r3, r4)
            int r1 = r1 + 1
            goto L5
        L21:
            return
    }

    public final R2.m.a c(java.lang.Object r4) {
            r3 = this;
            r0 = 0
        L1:
            java.util.ArrayList r1 = r3.f16470b
            int r2 = r1.size()
            if (r0 >= r2) goto L17
            java.lang.Object r1 = r1.get(r0)
            R2.m$a r1 = (R2.m.a) r1
            java.lang.Object r2 = r1.f16471a
            if (r2 != r4) goto L14
            return r1
        L14:
            int r0 = r0 + 1
            goto L1
        L17:
            r3 = 0
            return r3
    }

    public final boolean d(java.lang.Object r1) {
            r0 = this;
            if (r1 == 0) goto Lc
            java.lang.Class r1 = r1.getClass()
            java.lang.Class<?> r0 = r0.f16469a
            if (r0 != r1) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final android.text.Editable delete(int r1, int r2) {
            r0 = this;
            super.delete(r1, r2)
            return r0
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final android.text.SpannableStringBuilder delete(int r1, int r2) {
            r0 = this;
            super.delete(r1, r2)
            return r0
    }

    public final void e() {
            r3 = this;
            r0 = 0
        L1:
            java.util.ArrayList r1 = r3.f16470b
            int r2 = r1.size()
            if (r0 >= r2) goto L17
            java.lang.Object r1 = r1.get(r0)
            R2.m$a r1 = (R2.m.a) r1
            java.util.concurrent.atomic.AtomicInteger r1 = r1.f16472b
            r1.decrementAndGet()
            int r0 = r0 + 1
            goto L1
        L17:
            return
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanEnd(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r1.d(r2)
            if (r0 == 0) goto Ld
            R2.m$a r0 = r1.c(r2)
            if (r0 == 0) goto Ld
            r2 = r0
        Ld:
            int r1 = super.getSpanEnd(r2)
            return r1
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanFlags(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r1.d(r2)
            if (r0 == 0) goto Ld
            R2.m$a r0 = r1.c(r2)
            if (r0 == 0) goto Ld
            r2 = r0
        Ld:
            int r1 = super.getSpanFlags(r2)
            return r1
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanStart(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r1.d(r2)
            if (r0 == 0) goto Ld
            R2.m$a r0 = r1.c(r2)
            if (r0 == 0) goto Ld
            r2 = r0
        Ld:
            int r1 = super.getSpanStart(r2)
            return r1
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final <T> T[] getSpans(int r2, int r3, java.lang.Class<T> r4) {
            r1 = this;
            java.lang.Class<?> r0 = r1.f16469a
            if (r0 != r4) goto L21
            java.lang.Class<R2.m$a> r0 = R2.m.a.class
            java.lang.Object[] r1 = super.getSpans(r2, r3, r0)
            R2.m$a[] r1 = (R2.m.a[]) r1
            int r2 = r1.length
            java.lang.Object r2 = java.lang.reflect.Array.newInstance(r4, r2)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r3 = 0
        L14:
            int r4 = r1.length
            if (r3 >= r4) goto L20
            r4 = r1[r3]
            java.lang.Object r4 = r4.f16471a
            r2[r3] = r4
            int r3 = r3 + 1
            goto L14
        L20:
            return r2
        L21:
            java.lang.Object[] r1 = super.getSpans(r2, r3, r4)
            return r1
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final android.text.Editable insert(int r1, java.lang.CharSequence r2) {
            r0 = this;
            super.insert(r1, r2)
            return r0
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final android.text.Editable insert(int r1, java.lang.CharSequence r2, int r3, int r4) {
            r0 = this;
            super.insert(r1, r2, r3, r4)
            return r0
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final android.text.SpannableStringBuilder insert(int r1, java.lang.CharSequence r2) {
            r0 = this;
            super.insert(r1, r2)
            return r0
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final android.text.SpannableStringBuilder insert(int r1, java.lang.CharSequence r2, int r3, int r4) {
            r0 = this;
            super.insert(r1, r2, r3, r4)
            return r0
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int nextSpanTransition(int r2, int r3, java.lang.Class r4) {
            r1 = this;
            if (r4 == 0) goto L6
            java.lang.Class<?> r0 = r1.f16469a
            if (r0 != r4) goto L8
        L6:
            java.lang.Class<R2.m$a> r4 = R2.m.a.class
        L8:
            int r1 = super.nextSpanTransition(r2, r3, r4)
            return r1
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void removeSpan(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r1.d(r2)
            if (r0 == 0) goto Le
            R2.m$a r0 = r1.c(r2)
            if (r0 == 0) goto Lf
            r2 = r0
            goto Lf
        Le:
            r0 = 0
        Lf:
            super.removeSpan(r2)
            if (r0 == 0) goto L19
            java.util.ArrayList r1 = r1.f16470b
            r1.remove(r0)
        L19:
            return
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final /* bridge */ /* synthetic */ android.text.Editable replace(int r1, int r2, java.lang.CharSequence r3) {
            r0 = this;
            r0.replace(r1, r2, r3)
            return r0
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final /* bridge */ /* synthetic */ android.text.Editable replace(int r1, int r2, java.lang.CharSequence r3, int r4, int r5) {
            r0 = this;
            r0.replace(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final android.text.SpannableStringBuilder replace(int r1, int r2, java.lang.CharSequence r3) {
            r0 = this;
            r0.a()
            super.replace(r1, r2, r3)
            r0.e()
            return r0
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final android.text.SpannableStringBuilder replace(int r1, int r2, java.lang.CharSequence r3, int r4, int r5) {
            r0 = this;
            r0.a()
            super.replace(r1, r2, r3, r4, r5)
            r0.e()
            return r0
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(java.lang.Object r2, int r3, int r4, int r5) {
            r1 = this;
            boolean r0 = r1.d(r2)
            if (r0 == 0) goto L11
            R2.m$a r0 = new R2.m$a
            r0.<init>(r2)
            java.util.ArrayList r2 = r1.f16470b
            r2.add(r0)
            r2 = r0
        L11:
            super.setSpan(r2, r3, r4, r5)
            return
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final java.lang.CharSequence subSequence(int r3, int r4) {
            r2 = this;
            R2.m r0 = new R2.m
            java.lang.Class<?> r1 = r2.f16469a
            r0.<init>(r1, r2, r3, r4)
            return r0
    }
}
