package p430v2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements android.text.Spannable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.Object f77195c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static java.util.concurrent.ExecutorService f77196d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.text.Spannable f77197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.text.PrecomputedText f77198b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.text.TextPaint f77199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.text.TextDirectionHeuristic f77200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f77201c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f77202d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final android.text.PrecomputedText.Params f77203e;

        public a(android.text.PrecomputedText.Params r2) {
                r1 = this;
                r1.<init>()
                android.text.TextPaint r0 = r2.getTextPaint()
                r1.f77199a = r0
                android.text.TextDirectionHeuristic r0 = r2.getTextDirection()
                r1.f77200b = r0
                int r0 = r2.getBreakStrategy()
                r1.f77201c = r0
                int r0 = r2.getHyphenationFrequency()
                r1.f77202d = r0
                r1.f77203e = r2
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                if (r5 != r4) goto L4
                goto La1
            L4:
                boolean r0 = r5 instanceof v2.b.a
                if (r0 != 0) goto La
                goto La3
            La:
                v2.b$a r5 = (v2.b.a) r5
                int r0 = r5.f77201c
                int r1 = r4.f77201c
                if (r1 == r0) goto L14
                goto La3
            L14:
                int r0 = r4.f77202d
                int r1 = r5.f77202d
                if (r0 == r1) goto L1c
                goto La3
            L1c:
                android.text.TextPaint r0 = r4.f77199a
                float r1 = r0.getTextSize()
                android.text.TextPaint r2 = r5.f77199a
                float r3 = r2.getTextSize()
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 == 0) goto L2e
                goto La3
            L2e:
                float r1 = r0.getTextScaleX()
                float r3 = r2.getTextScaleX()
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 == 0) goto L3c
                goto La3
            L3c:
                float r1 = r0.getTextSkewX()
                float r3 = r2.getTextSkewX()
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 == 0) goto L49
                goto La3
            L49:
                float r1 = r0.getLetterSpacing()
                float r3 = r2.getLetterSpacing()
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 == 0) goto L56
                goto La3
            L56:
                java.lang.String r1 = r0.getFontFeatureSettings()
                java.lang.String r3 = r2.getFontFeatureSettings()
                boolean r1 = android.text.TextUtils.equals(r1, r3)
                if (r1 != 0) goto L65
                goto La3
            L65:
                int r1 = r0.getFlags()
                int r3 = r2.getFlags()
                if (r1 == r3) goto L70
                goto La3
            L70:
                android.os.LocaleList r1 = r0.getTextLocales()
                android.os.LocaleList r3 = r2.getTextLocales()
                boolean r1 = r1.equals(r3)
                if (r1 != 0) goto L7f
                goto La3
            L7f:
                android.graphics.Typeface r1 = r0.getTypeface()
                if (r1 != 0) goto L8c
                android.graphics.Typeface r0 = r2.getTypeface()
                if (r0 == 0) goto L9b
                goto La3
            L8c:
                android.graphics.Typeface r0 = r0.getTypeface()
                android.graphics.Typeface r1 = r2.getTypeface()
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L9b
                goto La3
            L9b:
                android.text.TextDirectionHeuristic r4 = r4.f77200b
                android.text.TextDirectionHeuristic r5 = r5.f77200b
                if (r4 != r5) goto La3
            La1:
                r4 = 1
                return r4
            La3:
                r4 = 0
                return r4
        }

        public final int hashCode() {
                r13 = this;
                android.text.TextPaint r0 = r13.f77199a
                float r1 = r0.getTextSize()
                java.lang.Float r2 = java.lang.Float.valueOf(r1)
                float r1 = r0.getTextScaleX()
                java.lang.Float r3 = java.lang.Float.valueOf(r1)
                float r1 = r0.getTextSkewX()
                java.lang.Float r4 = java.lang.Float.valueOf(r1)
                float r1 = r0.getLetterSpacing()
                java.lang.Float r5 = java.lang.Float.valueOf(r1)
                int r1 = r0.getFlags()
                java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
                android.os.LocaleList r7 = r0.getTextLocales()
                android.graphics.Typeface r8 = r0.getTypeface()
                boolean r0 = r0.isElegantTextHeight()
                java.lang.Boolean r9 = java.lang.Boolean.valueOf(r0)
                int r0 = r13.f77201c
                java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
                int r0 = r13.f77202d
                java.lang.Integer r12 = java.lang.Integer.valueOf(r0)
                android.text.TextDirectionHeuristic r10 = r13.f77200b
                java.lang.Object[] r13 = new java.lang.Object[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12}
                int r13 = java.util.Objects.hash(r13)
                return r13
        }

        public final java.lang.String toString() {
                r4 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "{"
                r0.<init>(r1)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "textSize="
                r1.<init>(r2)
                android.text.TextPaint r2 = r4.f77199a
                float r3 = r2.getTextSize()
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                r0.append(r1)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r3 = ", textScaleX="
                r1.<init>(r3)
                float r3 = r2.getTextScaleX()
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                r0.append(r1)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r3 = ", textSkewX="
                r1.<init>(r3)
                float r3 = r2.getTextSkewX()
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                r0.append(r1)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r3 = ", letterSpacing="
                r1.<init>(r3)
                float r3 = r2.getLetterSpacing()
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                r0.append(r1)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r3 = ", elegantTextHeight="
                r1.<init>(r3)
                boolean r3 = r2.isElegantTextHeight()
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                r0.append(r1)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r3 = ", textLocale="
                r1.<init>(r3)
                android.os.LocaleList r3 = r2.getTextLocales()
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                r0.append(r1)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r3 = ", typeface="
                r1.<init>(r3)
                android.graphics.Typeface r3 = r2.getTypeface()
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                r0.append(r1)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r3 = ", variationSettings="
                r1.<init>(r3)
                java.lang.String r2 = r2.getFontVariationSettings()
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.append(r1)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = ", textDir="
                r1.<init>(r2)
                android.text.TextDirectionHeuristic r2 = r4.f77200b
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.append(r1)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = ", breakStrategy="
                r1.<init>(r2)
                int r2 = r4.f77201c
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.append(r1)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = ", hyphenationFrequency="
                r1.<init>(r2)
                int r4 = r4.f77202d
                r1.append(r4)
                java.lang.String r4 = r1.toString()
                r0.append(r4)
                java.lang.String r4 = "}"
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                return r4
        }
    }

    /* JADX INFO: renamed from: v2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0846b extends java.util.concurrent.FutureTask<p430v2.b> {

        /* JADX INFO: renamed from: v2.b$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a implements java.util.concurrent.Callable<p430v2.b> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public v2.b.a f77204a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public java.lang.CharSequence f77205b;

            @Override // java.util.concurrent.Callable
            public final p430v2.b call() throws java.lang.Exception {
                    r6 = this;
                    java.lang.CharSequence r0 = r6.f77205b
                    r0.getClass()
                    v2.b$a r6 = r6.f77204a
                    java.lang.String r1 = "PrecomputedText"
                    android.os.Trace.beginSection(r1)     // Catch: java.lang.Throwable -> L85
                    android.text.PrecomputedText$Params r1 = r6.f77203e     // Catch: java.lang.Throwable -> L85
                    if (r1 == 0) goto L1d
                    v2.b r2 = new v2.b     // Catch: java.lang.Throwable -> L85
                    android.text.PrecomputedText r0 = android.text.PrecomputedText.create(r0, r1)     // Catch: java.lang.Throwable -> L85
                    r2.<init>(r0, r6)     // Catch: java.lang.Throwable -> L85
                    android.os.Trace.endSection()
                    return r2
                L1d:
                    java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L85
                    r1.<init>()     // Catch: java.lang.Throwable -> L85
                    int r2 = r0.length()     // Catch: java.lang.Throwable -> L85
                    r3 = 0
                    r4 = r3
                L28:
                    if (r4 >= r2) goto L3e
                    r5 = 10
                    int r4 = android.text.TextUtils.indexOf(r0, r5, r4, r2)     // Catch: java.lang.Throwable -> L85
                    if (r4 >= 0) goto L34
                    r4 = r2
                    goto L36
                L34:
                    int r4 = r4 + 1
                L36:
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L85
                    r1.add(r5)     // Catch: java.lang.Throwable -> L85
                    goto L28
                L3e:
                    int r2 = r1.size()     // Catch: java.lang.Throwable -> L85
                    int[] r2 = new int[r2]     // Catch: java.lang.Throwable -> L85
                    r4 = r3
                L45:
                    int r5 = r1.size()     // Catch: java.lang.Throwable -> L85
                    if (r4 >= r5) goto L5a
                    java.lang.Object r5 = r1.get(r4)     // Catch: java.lang.Throwable -> L85
                    java.lang.Integer r5 = (java.lang.Integer) r5     // Catch: java.lang.Throwable -> L85
                    int r5 = r5.intValue()     // Catch: java.lang.Throwable -> L85
                    r2[r4] = r5     // Catch: java.lang.Throwable -> L85
                    int r4 = r4 + 1
                    goto L45
                L5a:
                    int r1 = r0.length()     // Catch: java.lang.Throwable -> L85
                    android.text.TextPaint r2 = r6.f77199a     // Catch: java.lang.Throwable -> L85
                    r4 = 2147483647(0x7fffffff, float:NaN)
                    android.text.StaticLayout$Builder r1 = android.text.StaticLayout.Builder.obtain(r0, r3, r1, r2, r4)     // Catch: java.lang.Throwable -> L85
                    int r2 = r6.f77201c     // Catch: java.lang.Throwable -> L85
                    android.text.StaticLayout$Builder r1 = r1.setBreakStrategy(r2)     // Catch: java.lang.Throwable -> L85
                    int r2 = r6.f77202d     // Catch: java.lang.Throwable -> L85
                    android.text.StaticLayout$Builder r1 = r1.setHyphenationFrequency(r2)     // Catch: java.lang.Throwable -> L85
                    android.text.TextDirectionHeuristic r2 = r6.f77200b     // Catch: java.lang.Throwable -> L85
                    android.text.StaticLayout$Builder r1 = r1.setTextDirection(r2)     // Catch: java.lang.Throwable -> L85
                    r1.build()     // Catch: java.lang.Throwable -> L85
                    v2.b r1 = new v2.b     // Catch: java.lang.Throwable -> L85
                    r1.<init>(r0, r6)     // Catch: java.lang.Throwable -> L85
                    android.os.Trace.endSection()
                    return r1
                L85:
                    r6 = move-exception
                    android.os.Trace.endSection()
                    throw r6
            }
        }
    }

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p430v2.b.f77195c = r0
            return
    }

    public b(android.text.PrecomputedText r1, v2.b.a r2) {
            r0 = this;
            r0.<init>()
            r0.f77197a = r1
            r0.f77198b = r1
            return
    }

    public b(java.lang.CharSequence r1, v2.b.a r2) {
            r0 = this;
            r0.<init>()
            android.text.SpannableString r2 = new android.text.SpannableString
            r2.<init>(r1)
            r0.f77197a = r2
            r1 = 0
            r0.f77198b = r1
            return
    }

    public static p430v2.b.C0846b a(java.lang.CharSequence r2, v2.b.a r3) {
            v2.b$b r0 = new v2.b$b
            v2.b$b$a r1 = new v2.b$b$a
            r1.<init>()
            r1.f77204a = r3
            r1.f77205b = r2
            r0.<init>(r1)
            java.lang.Object r2 = p430v2.b.f77195c
            monitor-enter(r2)
            java.util.concurrent.ExecutorService r3 = p430v2.b.f77196d     // Catch: java.lang.Throwable -> L1d
            if (r3 != 0) goto L1f
            r3 = 1
            java.util.concurrent.ExecutorService r3 = java.util.concurrent.Executors.newFixedThreadPool(r3)     // Catch: java.lang.Throwable -> L1d
            p430v2.b.f77196d = r3     // Catch: java.lang.Throwable -> L1d
            goto L1f
        L1d:
            r3 = move-exception
            goto L26
        L1f:
            java.util.concurrent.ExecutorService r3 = p430v2.b.f77196d     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            r3.execute(r0)
            return r0
        L26:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            throw r3
    }

    @Override // java.lang.CharSequence
    public final char charAt(int r1) {
            r0 = this;
            android.text.Spannable r0 = r0.f77197a
            char r0 = r0.charAt(r1)
            return r0
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(java.lang.Object r1) {
            r0 = this;
            android.text.Spannable r0 = r0.f77197a
            int r0 = r0.getSpanEnd(r1)
            return r0
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(java.lang.Object r1) {
            r0 = this;
            android.text.Spannable r0 = r0.f77197a
            int r0 = r0.getSpanFlags(r1)
            return r0
    }

    @Override // android.text.Spanned
    public final int getSpanStart(java.lang.Object r1) {
            r0 = this;
            android.text.Spannable r0 = r0.f77197a
            int r0 = r0.getSpanStart(r1)
            return r0
    }

    @Override // android.text.Spanned
    public final <T> T[] getSpans(int r1, int r2, java.lang.Class<T> r3) {
            r0 = this;
            android.text.PrecomputedText r0 = r0.f77198b
            java.lang.Object[] r0 = r0.getSpans(r1, r2, r3)
            return r0
    }

    @Override // java.lang.CharSequence
    public final int length() {
            r0 = this;
            android.text.Spannable r0 = r0.f77197a
            int r0 = r0.length()
            return r0
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int r1, int r2, java.lang.Class r3) {
            r0 = this;
            android.text.Spannable r0 = r0.f77197a
            int r0 = r0.nextSpanTransition(r1, r2, r3)
            return r0
    }

    @Override // android.text.Spannable
    public final void removeSpan(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof android.text.style.MetricAffectingSpan
            if (r0 != 0) goto La
            android.text.PrecomputedText r1 = r1.f77198b
            r1.removeSpan(r2)
            return
        La:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "MetricAffectingSpan can not be removed from PrecomputedText."
            r1.<init>(r2)
            throw r1
    }

    @Override // android.text.Spannable
    public final void setSpan(java.lang.Object r2, int r3, int r4, int r5) {
            r1 = this;
            boolean r0 = r2 instanceof android.text.style.MetricAffectingSpan
            if (r0 != 0) goto La
            android.text.PrecomputedText r1 = r1.f77198b
            r1.setSpan(r2, r3, r4, r5)
            return
        La:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "MetricAffectingSpan can not be set to PrecomputedText."
            r1.<init>(r2)
            throw r1
    }

    @Override // java.lang.CharSequence
    public final java.lang.CharSequence subSequence(int r1, int r2) {
            r0 = this;
            android.text.Spannable r0 = r0.f77197a
            java.lang.CharSequence r0 = r0.subSequence(r1, r2)
            return r0
    }

    @Override // java.lang.CharSequence
    public final java.lang.String toString() {
            r0 = this;
            android.text.Spannable r0 = r0.f77197a
            java.lang.String r0 = r0.toString()
            return r0
    }
}
