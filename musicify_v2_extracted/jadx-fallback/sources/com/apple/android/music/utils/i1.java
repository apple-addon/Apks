package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i1 extends com.apple.android.music.utils.f1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.apple.android.music.utils.i1 f51301b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.Map<com.apple.android.music.utils.i1.a, android.graphics.Typeface> f51302c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.concurrent.ConcurrentHashMap<java.lang.Integer, android.graphics.fonts.Font> f51303d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Sb.C2177d3 f51304e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p020ai.t f51305f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p020ai.t f51306g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p020ai.t f51307h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p020ai.t f51308i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final p020ai.t f51309j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final p020ai.t f51310k = null;
    public static final android.graphics.fonts.FontStyle[] l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final java.lang.Object f51311m = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f51312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f51313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f51314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f51315d;

        public a(int r1, int r2, boolean r3, boolean r4) {
                r0 = this;
                r0.<init>()
                r0.f51312a = r1
                r0.f51313b = r2
                r0.f51314c = r3
                r0.f51315d = r4
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.utils.i1.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.utils.i1$a r5 = (com.apple.android.music.utils.i1.a) r5
                int r1 = r5.f51312a
                int r3 = r4.f51312a
                if (r3 == r1) goto L13
                return r2
            L13:
                int r1 = r4.f51313b
                int r3 = r5.f51313b
                if (r1 == r3) goto L1a
                return r2
            L1a:
                boolean r1 = r4.f51314c
                boolean r3 = r5.f51314c
                if (r1 == r3) goto L21
                return r2
            L21:
                boolean r4 = r4.f51315d
                boolean r5 = r5.f51315d
                if (r4 == r5) goto L28
                return r2
            L28:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                int r0 = r3.f51312a
                int r0 = java.lang.Integer.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                int r2 = r3.f51313b
                int r0 = I.W.a(r2, r0, r1)
                boolean r2 = r3.f51314c
                int r0 = F9.j.b(r0, r1, r2)
                boolean r3 = r3.f51315d
                int r3 = java.lang.Boolean.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "FontKey(weight="
                r0.<init>(r1)
                int r1 = r2.f51312a
                r0.append(r1)
                java.lang.String r1 = ", opticalSize="
                r0.append(r1)
                int r1 = r2.f51313b
                r0.append(r1)
                java.lang.String r1 = ", isRounded="
                r0.append(r1)
                boolean r1 = r2.f51314c
                r0.append(r1)
                java.lang.String r1 = ", isNastaliqForArabic="
                r0.append(r1)
                boolean r2 = r2.f51315d
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.TextureView f51316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f51317b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f51318c;

        public b(android.view.TextureView r1, float r2, float r3) {
                r0 = this;
                r0.<init>()
                r0.f51316a = r1
                r0.f51317b = r2
                r0.f51318c = r3
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                android.graphics.Matrix r1 = new android.graphics.Matrix
                r1.<init>()
                float r2 = r0.f51317b
                float r3 = r0.f51318c
                int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                r5 = 1065353216(0x3f800000, float:1.0)
                r6 = 1073741824(0x40000000, float:2.0)
                android.view.TextureView r0 = r0.f51316a
                if (r4 <= 0) goto L27
                float r2 = r2 / r3
                int r3 = r0.getWidth()
                float r3 = (float) r3
                float r3 = r3 / r6
                int r4 = r0.getHeight()
                float r4 = (float) r4
                float r4 = r4 / r6
                r1.setScale(r2, r5, r3, r4)
                goto L4b
            L27:
                int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r4 >= 0) goto L3c
                float r3 = r3 / r2
                int r2 = r0.getWidth()
                float r2 = (float) r2
                float r2 = r2 / r6
                int r4 = r0.getHeight()
                float r4 = (float) r4
                float r4 = r4 / r6
                r1.setScale(r5, r3, r2, r4)
                goto L4b
            L3c:
                int r2 = r0.getWidth()
                float r2 = (float) r2
                float r2 = r2 / r6
                int r3 = r0.getHeight()
                float r3 = (float) r3
                float r3 = r3 / r6
                r1.setScale(r5, r5, r2, r3)
            L4b:
                r0.setTransform(r1)
                r0.invalidate()
                com.apple.android.music.utils.i1 r1 = com.apple.android.music.utils.i1.f51301b
                r0.getWidth()
                r0.getHeight()
                return
        }
    }

    static {
            com.apple.android.music.utils.i1 r0 = new com.apple.android.music.utils.i1
            r0.<init>()
            com.apple.android.music.utils.i1.f51301b = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Map r0 = java.util.Collections.synchronizedMap(r0)
            com.apple.android.music.utils.i1.f51302c = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            com.apple.android.music.utils.i1.f51303d = r0
            Sb.d3 r0 = new Sb.d3
            r1 = 2
            r0.<init>(r1)
            com.apple.android.music.utils.i1.f51304e = r0
            Qa.a r0 = new Qa.a
            r1 = 3
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            com.apple.android.music.utils.i1.f51305f = r0
            Qa.b r0 = new Qa.b
            r1 = 4
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            com.apple.android.music.utils.i1.f51306g = r0
            N5.U r0 = new N5.U
            r1 = 5
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            com.apple.android.music.utils.i1.f51307h = r0
            Sa.A r0 = new Sa.A
            r1 = 2
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            com.apple.android.music.utils.i1.f51308i = r0
            Sa.B r0 = new Sa.B
            r1 = 3
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            com.apple.android.music.utils.i1.f51309j = r0
            F7.a r0 = new F7.a
            r1 = 3
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            com.apple.android.music.utils.i1.f51310k = r0
            android.graphics.fonts.FontStyle r0 = new android.graphics.fonts.FontStyle
            r1 = 400(0x190, float:5.6E-43)
            r2 = 0
            r0.<init>(r1, r2)
            android.graphics.fonts.FontStyle[] r0 = new android.graphics.fonts.FontStyle[]{r0}
            com.apple.android.music.utils.i1.l = r0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0 = r0[r2]
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r1, r0)
            r0 = 510(0x1fe, float:7.15E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            android.graphics.fonts.FontStyle r1 = new android.graphics.fonts.FontStyle
            r4 = 500(0x1f4, float:7.0E-43)
            r1.<init>(r4, r2)
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r0, r1)
            r0 = 590(0x24e, float:8.27E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            android.graphics.fonts.FontStyle r1 = new android.graphics.fonts.FontStyle
            r5 = 600(0x258, float:8.41E-43)
            r1.<init>(r5, r2)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r0, r1)
            r0 = 700(0x2bc, float:9.81E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            android.graphics.fonts.FontStyle r6 = new android.graphics.fonts.FontStyle
            r6.<init>(r0, r2)
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r1, r6)
            r1 = 1000(0x3e8, float:1.401E-42)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            android.graphics.fonts.FontStyle r6 = new android.graphics.fonts.FontStyle
            r7 = 900(0x384, float:1.261E-42)
            r6.<init>(r7, r2)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r1, r6)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r3, r4, r5, r0, r2}
            java.util.Map r0 = p042bi.H.s(r0)
            com.apple.android.music.utils.i1.f51311m = r0
            return
    }

    @android.annotation.SuppressLint({"ResourceType"})
    public static final float A(android.content.Context r8, android.util.AttributeSet r9, p140g8.a r10, java.lang.Float r11, boolean r12) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r8, r0)
            if (r12 != 0) goto L9
            r8 = 0
            return r8
        L9:
            android.content.res.Resources r12 = r8.getResources()
            r0 = 2131427355(0x7f0b001b, float:1.8476324E38)
            int r12 = r12.getInteger(r0)
            android.content.res.Resources r0 = r8.getResources()
            r1 = 2131427356(0x7f0b001c, float:1.8476326E38)
            int r0 = r0.getInteger(r1)
            android.content.res.Resources r1 = r8.getResources()
            r2 = 2131427354(0x7f0b001a, float:1.8476322E38)
            int r1 = r1.getInteger(r2)
            android.content.res.Resources r2 = r8.getResources()
            r3 = 2131427353(0x7f0b0019, float:1.847632E38)
            int r2 = r2.getInteger(r3)
            r3 = 0
            r4 = 0
            if (r9 != 0) goto L3e
            if (r10 == 0) goto L3c
            goto L3e
        L3c:
            r12 = r3
            goto L97
        L3e:
            if (r9 == 0) goto L48
            int r4 = r9.getStyleAttribute()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
        L48:
            r5 = 2130969785(0x7f0404b9, float:1.7548262E38)
            r6 = 2130969236(0x7f040294, float:1.7547148E38)
            r7 = 16844095(0x101053f, float:2.3697322E-38)
            int[] r5 = new int[]{r6, r7, r5}
            if (r4 == 0) goto L66
            int r6 = r4.intValue()
            if (r6 == 0) goto L66
            int r4 = r4.intValue()
            android.content.res.TypedArray r4 = r8.obtainStyledAttributes(r4, r5)
            goto L6a
        L66:
            android.content.res.TypedArray r4 = r8.obtainStyledAttributes(r9, r5)
        L6a:
            kotlin.jvm.internal.l.d(r4)
            r5 = -1
            int r6 = r4.getInt(r3, r5)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            if (r6 != r5) goto L81
            r5 = 1
            int r12 = r4.getInt(r5, r12)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r12)
        L81:
            r12 = 2
            boolean r12 = r4.getBoolean(r12, r3)
            r4.recycle()
            if (r10 == 0) goto L92
            int r4 = r10.f58668f
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L93
        L92:
            r4 = r7
        L93:
            if (r10 == 0) goto L97
            boolean r12 = r10.f58665c
        L97:
            if (r10 == 0) goto La0
            long r8 = r10.f58664b
            float r8 = O1.p.c(r8)
            goto Lc6
        La0:
            int[] r10 = p191j.a.f59966y
            android.content.res.TypedArray r9 = r8.obtainStyledAttributes(r9, r10)
            java.lang.String r10 = "obtainStyledAttributes(...)"
            kotlin.jvm.internal.l.f(r9, r10)
            if (r11 == 0) goto Lb2
            float r10 = r11.floatValue()
            goto Lbb
        Lb2:
            android.widget.TextView r10 = new android.widget.TextView
            r10.<init>(r8)
            float r10 = r10.getTextSize()
        Lbb:
            float r10 = r9.getDimension(r3, r10)
            r9.recycle()
            float r8 = com.apple.android.music.utils.f1.c(r10, r8)
        Lc6:
            int r8 = p347qi.a.b(r8)
            com.apple.android.music.utils.i1 r9 = com.apple.android.music.utils.i1.f51301b
            if (r4 != 0) goto Lcf
            goto Lf0
        Lcf:
            int r10 = r4.intValue()
            if (r10 != r0) goto Lf0
            if (r12 == 0) goto Le4
            r9.getClass()
            ai.t r9 = com.apple.android.music.utils.i1.f51309j
            java.lang.Object r9 = r9.getValue()
            java.util.NavigableMap r9 = (java.util.NavigableMap) r9
            goto L14b
        Le4:
            r9.getClass()
            ai.t r9 = com.apple.android.music.utils.i1.f51306g
            java.lang.Object r9 = r9.getValue()
            java.util.NavigableMap r9 = (java.util.NavigableMap) r9
            goto L14b
        Lf0:
            ai.t r10 = com.apple.android.music.utils.i1.f51308i
            if (r4 != 0) goto Lf5
            goto L113
        Lf5:
            int r11 = r4.intValue()
            if (r11 != r1) goto L113
            if (r12 == 0) goto L107
            r9.getClass()
            java.lang.Object r9 = r10.getValue()
            java.util.NavigableMap r9 = (java.util.NavigableMap) r9
            goto L14b
        L107:
            r9.getClass()
            ai.t r9 = com.apple.android.music.utils.i1.f51307h
            java.lang.Object r9 = r9.getValue()
            java.util.NavigableMap r9 = (java.util.NavigableMap) r9
            goto L14b
        L113:
            ai.t r11 = com.apple.android.music.utils.i1.f51305f
            if (r4 != 0) goto L118
            goto L136
        L118:
            int r0 = r4.intValue()
            if (r0 != r2) goto L136
            if (r12 == 0) goto L12c
            r9.getClass()
            ai.t r9 = com.apple.android.music.utils.i1.f51310k
            java.lang.Object r9 = r9.getValue()
            java.util.NavigableMap r9 = (java.util.NavigableMap) r9
            goto L14b
        L12c:
            r9.getClass()
            java.lang.Object r9 = r11.getValue()
            java.util.NavigableMap r9 = (java.util.NavigableMap) r9
            goto L14b
        L136:
            if (r12 == 0) goto L142
            r9.getClass()
            java.lang.Object r9 = r10.getValue()
            java.util.NavigableMap r9 = (java.util.NavigableMap) r9
            goto L14b
        L142:
            r9.getClass()
            java.lang.Object r9 = r11.getValue()
            java.util.NavigableMap r9 = (java.util.NavigableMap) r9
        L14b:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r8)
            boolean r10 = r9.containsKey(r10)
            if (r10 == 0) goto L16b
            java.lang.Integer r10 = java.lang.Integer.valueOf(r8)
            java.lang.Object r10 = r9.get(r10)
            java.lang.Float r10 = (java.lang.Float) r10
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object r8 = r9.get(r8)
            java.lang.Float r8 = (java.lang.Float) r8
            goto L20a
        L16b:
            java.lang.Object r10 = r9.firstKey()
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            if (r10 <= r8) goto L194
            java.lang.Object r8 = r9.firstKey()
            java.lang.Object r10 = r9.firstKey()
            java.lang.Object r10 = r9.get(r10)
            java.lang.Float r10 = (java.lang.Float) r10
            java.util.Objects.toString(r8)
            java.lang.Object r8 = r9.firstKey()
            java.lang.Object r8 = r9.get(r8)
            java.lang.Float r8 = (java.lang.Float) r8
            goto L20a
        L194:
            java.lang.Object r10 = r9.lastKey()
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            if (r10 >= r8) goto L1bc
            java.lang.Object r8 = r9.lastKey()
            java.lang.Object r10 = r9.lastKey()
            java.lang.Object r10 = r9.get(r10)
            java.lang.Float r10 = (java.lang.Float) r10
            java.util.Objects.toString(r8)
            java.lang.Object r8 = r9.lastKey()
            java.lang.Object r8 = r9.get(r8)
            java.lang.Float r8 = (java.lang.Float) r8
            goto L20a
        L1bc:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r8)
            java.lang.Object r10 = r9.floorKey(r10)
            java.lang.Integer r10 = (java.lang.Integer) r10
            java.lang.Integer r11 = java.lang.Integer.valueOf(r8)
            java.lang.Object r11 = r9.ceilingKey(r11)
            java.lang.Integer r11 = (java.lang.Integer) r11
            if (r10 == 0) goto L24c
            if (r11 == 0) goto L24c
            java.lang.Object r12 = r9.get(r10)
            java.lang.Float r12 = (java.lang.Float) r12
            java.lang.Object r9 = r9.get(r11)
            java.lang.Float r9 = (java.lang.Float) r9
            if (r12 == 0) goto L219
            if (r9 == 0) goto L219
            float r9 = r9.floatValue()
            float r0 = r12.floatValue()
            float r9 = r9 - r0
            int r11 = r11.intValue()
            int r0 = r10.intValue()
            int r11 = r11 - r0
            float r11 = (float) r11
            float r9 = r9 / r11
            float r11 = r12.floatValue()
            int r10 = r10.intValue()
            float r10 = (float) r10
            float r10 = r10 * r9
            float r11 = r11 - r10
            float r8 = (float) r8
            float r9 = r9 * r8
            float r9 = r9 + r11
            java.lang.Float r8 = java.lang.Float.valueOf(r9)
        L20a:
            if (r8 == 0) goto L211
            float r8 = r8.floatValue()
            return r8
        L211:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "getSfLetterSpacing(): calculated letter spacing is null. This should never happen!"
            r8.<init>(r9)
            throw r8
        L219:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getSfLetterSpacing(): unable to find values within sLetterSpacingMap: "
            r0.<init>(r1)
            r0.append(r10)
            java.lang.String r10 = " -> "
            r0.append(r10)
            r0.append(r12)
            java.lang.String r12 = "    "
            r0.append(r12)
            r0.append(r11)
            r0.append(r10)
            r0.append(r9)
            java.lang.String r9 = ". This should never happen!"
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L24c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "getSfLetterSpacing(): textSize ("
            r12.<init>(r0)
            r12.append(r8)
            java.lang.String r8 = ") is not within a defined range: ["
            r12.append(r8)
            r12.append(r10)
            java.lang.String r8 = " .. "
            r12.append(r8)
            r12.append(r11)
            java.lang.String r8 = "]. This should never happen!"
            r12.append(r8)
            java.lang.String r8 = r12.toString()
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
    }

    @android.annotation.SuppressLint({"ResourceType"})
    public static android.graphics.Typeface B(android.content.Context r25, android.util.AttributeSet r26, p140g8.a r27, p308oi.a r28) {
            r0 = r25
            r1 = r26
            r2 = r27
            java.lang.String r3 = "build(...)"
            java.lang.String r4 = "context"
            kotlin.jvm.internal.l.g(r0, r4)
            r4 = 0
            r5 = 0
            if (r2 == 0) goto L1e
            android.content.res.Resources r6 = r0.getResources()
            int r7 = r2.f58663a
            android.graphics.Typeface r6 = r6.getFont(r7)
            boolean r2 = r2.f58665c
            goto L56
        L1e:
            if (r1 == 0) goto L54
            int r2 = r1.getStyleAttribute()
            r6 = 2130969785(0x7f0404b9, float:1.7548262E38)
            r7 = 2130969227(0x7f04028b, float:1.754713E38)
            r8 = 16843692(0x10103ac, float:2.3696192E-38)
            int[] r6 = new int[]{r7, r8, r6}
            if (r2 == 0) goto L38
            android.content.res.TypedArray r2 = r0.obtainStyledAttributes(r2, r6)
            goto L3c
        L38:
            android.content.res.TypedArray r2 = r0.obtainStyledAttributes(r1, r6)
        L3c:
            kotlin.jvm.internal.l.d(r2)
            android.graphics.Typeface r6 = r2.getFont(r5)
            if (r6 != 0) goto L4a
            r6 = 1
            android.graphics.Typeface r6 = r2.getFont(r6)
        L4a:
            r7 = 2
            boolean r7 = r2.getBoolean(r7, r5)
            r2.recycle()
            r2 = r7
            goto L56
        L54:
            r6 = r4
            r2 = r5
        L56:
            if (r6 == 0) goto L5d
            int r1 = r6.getWeight()
            goto L80
        L5d:
            r7 = 16842960(0x10100d0, float:2.369414E-38)
            int[] r7 = new int[]{r7}
            android.content.res.TypedArray r1 = r0.obtainStyledAttributes(r1, r7)
            java.lang.String r7 = "obtainStyledAttributes(...)"
            kotlin.jvm.internal.l.f(r1, r7)
            r7 = -1
            int r8 = r1.getResourceId(r5, r7)
            r1.recycle()
            if (r8 == r7) goto L7e
            android.content.res.Resources r1 = r0.getResources()
            r1.getResourceName(r8)
        L7e:
            r1 = 400(0x190, float:5.6E-43)
        L80:
            java.lang.Object r7 = r28.invoke()
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            android.content.res.Resources r8 = r0.getResources()
            r9 = 2131034131(0x7f050013, float:1.767877E38)
            boolean r8 = r8.getBoolean(r9)
            com.apple.android.music.utils.i1$a r9 = new com.apple.android.music.utils.i1$a
            r9.<init>(r1, r7, r2, r8)
            java.util.Map<com.apple.android.music.utils.i1$a, android.graphics.Typeface> r10 = com.apple.android.music.utils.i1.f51302c
            boolean r11 = r10.containsKey(r9)
            if (r11 == 0) goto La9
            java.lang.Object r0 = r10.get(r9)
            android.graphics.Typeface r0 = (android.graphics.Typeface) r0
            return r0
        La9:
            android.graphics.fonts.FontVariationAxis r11 = new android.graphics.fonts.FontVariationAxis
            java.lang.String r12 = "wght"
            float r13 = (float) r1
            r11.<init>(r12, r13)
            android.graphics.fonts.FontVariationAxis r12 = new android.graphics.fonts.FontVariationAxis
            java.lang.String r13 = "opsz"
            float r7 = (float) r7
            r12.<init>(r13, r7)
            android.graphics.fonts.FontVariationAxis[] r7 = new android.graphics.fonts.FontVariationAxis[]{r11, r12}
            if (r2 == 0) goto Lc3
            r11 = 2131296352(0x7f090060, float:1.8210618E38)
            goto Lc6
        Lc3:
            r11 = 2131296351(0x7f09005f, float:1.8210616E38)
        Lc6:
            android.graphics.fonts.Font r11 = t(r0, r11, r7, r1)     // Catch: java.io.IOException -> L205
            android.graphics.fonts.FontFamily$Builder r12 = new android.graphics.fonts.FontFamily$Builder     // Catch: java.io.IOException -> L205
            r12.<init>(r11)     // Catch: java.io.IOException -> L205
            android.graphics.fonts.FontFamily r11 = r12.build()     // Catch: java.io.IOException -> L205
            kotlin.jvm.internal.l.f(r11, r3)     // Catch: java.io.IOException -> L205
            if (r2 == 0) goto Ldc
            r12 = 2131296339(0x7f090053, float:1.8210592E38)
            goto Ldf
        Ldc:
            r12 = 2131296338(0x7f090052, float:1.821059E38)
        Ldf:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r12)     // Catch: java.io.IOException -> L205
            if (r2 == 0) goto Le9
            r12 = 2131296343(0x7f090057, float:1.82106E38)
            goto Lec
        Le9:
            r12 = 2131296342(0x7f090056, float:1.8210598E38)
        Lec:
            java.lang.Integer r14 = java.lang.Integer.valueOf(r12)     // Catch: java.io.IOException -> L205
            if (r2 == 0) goto Lf6
            r12 = 2131296347(0x7f09005b, float:1.8210608E38)
            goto Lf9
        Lf6:
            r12 = 2131296346(0x7f09005a, float:1.8210606E38)
        Lf9:
            java.lang.Integer r15 = java.lang.Integer.valueOf(r12)     // Catch: java.io.IOException -> L205
            r12 = 2131296340(0x7f090054, float:1.8210594E38)
            java.lang.Integer r16 = java.lang.Integer.valueOf(r12)     // Catch: java.io.IOException -> L205
            r12 = 2131296341(0x7f090055, float:1.8210596E38)
            java.lang.Integer r17 = java.lang.Integer.valueOf(r12)     // Catch: java.io.IOException -> L205
            r12 = 2131296344(0x7f090058, float:1.8210602E38)
            java.lang.Integer r18 = java.lang.Integer.valueOf(r12)     // Catch: java.io.IOException -> L205
            r12 = 2131296345(0x7f090059, float:1.8210604E38)
            java.lang.Integer r19 = java.lang.Integer.valueOf(r12)     // Catch: java.io.IOException -> L205
            r12 = 2131296348(0x7f09005c, float:1.821061E38)
            java.lang.Integer r20 = java.lang.Integer.valueOf(r12)     // Catch: java.io.IOException -> L205
            r12 = 2131296349(0x7f09005d, float:1.8210612E38)
            java.lang.Integer r21 = java.lang.Integer.valueOf(r12)     // Catch: java.io.IOException -> L205
            r12 = 2131296350(0x7f09005e, float:1.8210614E38)
            java.lang.Integer r22 = java.lang.Integer.valueOf(r12)     // Catch: java.io.IOException -> L205
            r12 = 2131296353(0x7f090061, float:1.821062E38)
            java.lang.Integer r23 = java.lang.Integer.valueOf(r12)     // Catch: java.io.IOException -> L205
            r12 = 2131296354(0x7f090062, float:1.8210622E38)
            java.lang.Integer r24 = java.lang.Integer.valueOf(r12)     // Catch: java.io.IOException -> L205
            java.lang.Integer[] r12 = new java.lang.Integer[]{r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24}     // Catch: java.io.IOException -> L205
            java.util.ArrayList r12 = p042bi.o.v(r12)     // Catch: java.io.IOException -> L205
            if (r8 != 0) goto L156
            if (r2 == 0) goto L14c
            r2 = 2131296337(0x7f090051, float:1.8210588E38)
            goto L14f
        L14c:
            r2 = 2131296336(0x7f090050, float:1.8210586E38)
        L14f:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.io.IOException -> L205
            r12.add(r2)     // Catch: java.io.IOException -> L205
        L156:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.io.IOException -> L205
            r13 = 10
            int r13 = p042bi.p.A(r12, r13)     // Catch: java.io.IOException -> L205
            r2.<init>(r13)     // Catch: java.io.IOException -> L205
            java.util.Iterator r12 = r12.iterator()     // Catch: java.io.IOException -> L205
        L165:
            boolean r13 = r12.hasNext()     // Catch: java.io.IOException -> L205
            if (r13 == 0) goto L18b
            java.lang.Object r13 = r12.next()     // Catch: java.io.IOException -> L205
            java.lang.Number r13 = (java.lang.Number) r13     // Catch: java.io.IOException -> L205
            int r13 = r13.intValue()     // Catch: java.io.IOException -> L205
            com.apple.android.music.utils.i1 r14 = com.apple.android.music.utils.i1.f51301b     // Catch: java.io.IOException -> L205
            r14.getClass()     // Catch: java.io.IOException -> L205
            android.graphics.fonts.Font r13 = t(r0, r13, r7, r1)     // Catch: java.io.IOException -> L205
            android.graphics.fonts.FontFamily$Builder r14 = new android.graphics.fonts.FontFamily$Builder     // Catch: java.io.IOException -> L205
            r14.<init>(r13)     // Catch: java.io.IOException -> L205
            android.graphics.fonts.FontFamily r13 = r14.build()     // Catch: java.io.IOException -> L205
            r2.add(r13)     // Catch: java.io.IOException -> L205
            goto L165
        L18b:
            if (r8 == 0) goto L1bc
            r4 = 700(0x2bc, float:9.81E-43)
            if (r1 != r4) goto L195
            r4 = 2131296303(0x7f09002f, float:1.8210519E38)
            goto L198
        L195:
            r4 = 2131296302(0x7f09002e, float:1.8210517E38)
        L198:
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, android.graphics.fonts.Font> r7 = com.apple.android.music.utils.i1.f51303d     // Catch: java.io.IOException -> L205
            java.lang.Integer r8 = java.lang.Integer.valueOf(r4)     // Catch: java.io.IOException -> L205
            com.apple.android.music.utils.h1 r12 = new com.apple.android.music.utils.h1     // Catch: java.io.IOException -> L205
            r12.<init>(r0, r4)     // Catch: java.io.IOException -> L205
            com.apple.android.music.utils.g1 r0 = new com.apple.android.music.utils.g1     // Catch: java.io.IOException -> L205
            r0.<init>(r12)     // Catch: java.io.IOException -> L205
            java.lang.Object r0 = r7.computeIfAbsent(r8, r0)     // Catch: java.io.IOException -> L205
            java.lang.String r4 = "computeIfAbsent(...)"
            kotlin.jvm.internal.l.f(r0, r4)     // Catch: java.io.IOException -> L205
            android.graphics.fonts.Font r0 = (android.graphics.fonts.Font) r0     // Catch: java.io.IOException -> L205
            android.graphics.fonts.FontFamily$Builder r4 = new android.graphics.fonts.FontFamily$Builder     // Catch: java.io.IOException -> L205
            r4.<init>(r0)     // Catch: java.io.IOException -> L205
            android.graphics.fonts.FontFamily r4 = r4.build()     // Catch: java.io.IOException -> L205
        L1bc:
            android.graphics.Typeface$CustomFallbackBuilder r0 = new android.graphics.Typeface$CustomFallbackBuilder     // Catch: java.io.IOException -> L205
            r0.<init>(r11)     // Catch: java.io.IOException -> L205
            java.util.Iterator r2 = r2.iterator()     // Catch: java.io.IOException -> L205
        L1c5:
            boolean r7 = r2.hasNext()     // Catch: java.io.IOException -> L205
            if (r7 == 0) goto L1db
            java.lang.Object r7 = r2.next()     // Catch: java.io.IOException -> L205
            java.lang.String r8 = "next(...)"
            kotlin.jvm.internal.l.f(r7, r8)     // Catch: java.io.IOException -> L205
            android.graphics.fonts.FontFamily r7 = (android.graphics.fonts.FontFamily) r7     // Catch: java.io.IOException -> L205
            android.graphics.Typeface$CustomFallbackBuilder r0 = r0.addCustomFallback(r7)     // Catch: java.io.IOException -> L205
            goto L1c5
        L1db:
            if (r4 == 0) goto L1e1
            android.graphics.Typeface$CustomFallbackBuilder r0 = r0.addCustomFallback(r4)     // Catch: java.io.IOException -> L205
        L1e1:
            java.lang.Object r2 = com.apple.android.music.utils.i1.f51311m     // Catch: java.io.IOException -> L205
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.io.IOException -> L205
            java.lang.Object r1 = r2.get(r1)     // Catch: java.io.IOException -> L205
            android.graphics.fonts.FontStyle r1 = (android.graphics.fonts.FontStyle) r1     // Catch: java.io.IOException -> L205
            if (r1 != 0) goto L1f3
            android.graphics.fonts.FontStyle[] r1 = com.apple.android.music.utils.i1.l     // Catch: java.io.IOException -> L205
            r1 = r1[r5]     // Catch: java.io.IOException -> L205
        L1f3:
            android.graphics.Typeface$CustomFallbackBuilder r0 = r0.setStyle(r1)     // Catch: java.io.IOException -> L205
            android.graphics.Typeface r0 = r0.build()     // Catch: java.io.IOException -> L205
            kotlin.jvm.internal.l.f(r0, r3)     // Catch: java.io.IOException -> L205
            r10.put(r9, r0)     // Catch: java.io.IOException -> L204
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.io.IOException -> L204
            return r0
        L204:
            r6 = r0
        L205:
            return r6
    }

    public static final android.graphics.drawable.Drawable C(android.view.View r4, int r5) {
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            android.content.Context r1 = r4.getContext()
            android.content.res.Resources$Theme r1 = r1.getTheme()
            r2 = 16843534(0x101030e, float:2.369575E-38)
            r3 = 1
            r1.resolveAttribute(r2, r0, r3)
            android.content.Context r4 = r4.getContext()
            int r0 = r0.resourceId
            android.graphics.drawable.Drawable r4 = r4.getDrawable(r0)
            boolean r0 = r4 instanceof android.graphics.drawable.RippleDrawable
            if (r0 == 0) goto L2d
            r0 = r4
            android.graphics.drawable.RippleDrawable r0 = (android.graphics.drawable.RippleDrawable) r0
            android.content.res.ColorStateList r5 = android.content.res.ColorStateList.valueOf(r5)
            r0.setColor(r5)
            return r4
        L2d:
            if (r4 == 0) goto L38
            android.graphics.drawable.Drawable r0 = r4.mutate()
            if (r0 == 0) goto L38
            r0.setTint(r5)
        L38:
            return r4
    }

    public static final void p(android.widget.TextView r3, android.util.AttributeSet r4) {
            r0 = 0
            r1 = 0
            r2 = 12
            q(r3, r4, r0, r1, r2)
            return
    }

    public static void q(android.widget.TextView r2, android.util.AttributeSet r3, p140g8.a r4, boolean r5, int r6) {
            r0 = r6 & 2
            r1 = 0
            if (r0 == 0) goto L6
            r3 = r1
        L6:
            r0 = r6 & 4
            if (r0 == 0) goto Lb
            r4 = r1
        Lb:
            r6 = r6 & 8
            if (r6 == 0) goto L1e
            android.content.Context r5 = r2.getContext()
            android.content.res.Resources r5 = r5.getResources()
            r6 = 2131034141(0x7f05001d, float:1.7678791E38)
            boolean r5 = r5.getBoolean(r6)
        L1e:
            java.lang.String r6 = "v"
            kotlin.jvm.internal.l.g(r2, r6)
            android.content.Context r6 = r2.getContext()
            android.content.res.Resources r0 = r6.getResources()
            r1 = 2131034126(0x7f05000e, float:1.767876E38)
            boolean r0 = r0.getBoolean(r1)
            r2.setElegantTextHeight(r0)
            K.k0 r0 = new K.k0
            r1 = 2
            r0.<init>(r2, r1, r6)
            com.apple.android.music.utils.i1 r1 = com.apple.android.music.utils.i1.f51301b
            r1.getClass()
            android.graphics.Typeface r6 = B(r6, r3, r4, r0)
            r2.setTypeface(r6)
            android.content.Context r6 = r2.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.l.f(r6, r0)
            float r0 = r2.getTextSize()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            float r3 = A(r6, r3, r4, r0, r5)
            r2.setLetterSpacing(r3)
            return
    }

    public static final void r(android.view.TextureView r4, float r5, float r6) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r4.isLaidOut()
            if (r0 == 0) goto L60
            boolean r0 = r4.isLayoutRequested()
            if (r0 != 0) goto L60
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            int r1 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 1073741824(0x40000000, float:2.0)
            if (r1 <= 0) goto L2f
            float r5 = r5 / r6
            int r6 = r4.getWidth()
            float r6 = (float) r6
            float r6 = r6 / r3
            int r1 = r4.getHeight()
            float r1 = (float) r1
            float r1 = r1 / r3
            r0.setScale(r5, r2, r6, r1)
            goto L53
        L2f:
            int r1 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r1 >= 0) goto L44
            float r6 = r6 / r5
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r5 = r5 / r3
            int r1 = r4.getHeight()
            float r1 = (float) r1
            float r1 = r1 / r3
            r0.setScale(r2, r6, r5, r1)
            goto L53
        L44:
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r5 = r5 / r3
            int r6 = r4.getHeight()
            float r6 = (float) r6
            float r6 = r6 / r3
            r0.setScale(r2, r2, r5, r6)
        L53:
            r4.setTransform(r0)
            r4.invalidate()
            r4.getWidth()
            r4.getHeight()
            return
        L60:
            com.apple.android.music.utils.i1$b r0 = new com.apple.android.music.utils.i1$b
            r0.<init>(r4, r5, r6)
            r4.addOnLayoutChangeListener(r0)
            return
    }

    public static void s(com.apple.android.music.common.views.CustomTextView r2, java.lang.String r3, boolean r4) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.setText(r3)
            if (r3 == 0) goto L6b
            r0 = 0
            r2.setExplicitBadgeColor(r0)
            r2.f42247j = r4
            r2.f42245g = r3
            android.text.Layout r0 = r2.getLayout()
            if (r0 == 0) goto L1c
            r2.i()
            goto L2a
        L1c:
            Sb.w r0 = new Sb.w
            r1 = 1
            r0.<init>(r2, r1)
            Ve.p r1 = new Ve.p
            r1.<init>(r0, r2)
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r2, r1)
        L2a:
            r0 = 0
            r2.f42242L = r0
            r2.f42245g = r3
            android.text.Layout r0 = r2.getLayout()
            if (r0 == 0) goto L39
            r2.i()
            goto L47
        L39:
            I.E0 r0 = new I.E0
            r1 = 4
            r0.<init>(r2, r1)
            Ve.p r1 = new Ve.p
            r1.<init>(r0, r2)
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r2, r1)
        L47:
            if (r4 == 0) goto L6b
            android.content.Context r4 = r2.getContext()
            r0 = 2132018467(0x7f140523, float:1.9675241E38)
            java.lang.String r4 = r4.getString(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r3)
            java.lang.String r3 = " "
            r0.append(r3)
            r0.append(r4)
            java.lang.String r3 = r0.toString()
            r2.setContentDescription(r3)
        L6b:
            return
    }

    public static android.graphics.fonts.Font t(android.content.Context r3, int r4, android.graphics.fonts.FontVariationAxis[] r5, int r6) {
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, android.graphics.fonts.Font> r0 = com.apple.android.music.utils.i1.f51303d
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            com.apple.android.music.utils.h1 r2 = new com.apple.android.music.utils.h1
            r2.<init>(r3, r4)
            com.apple.android.music.utils.g1 r3 = new com.apple.android.music.utils.g1
            r3.<init>(r2)
            java.lang.Object r3 = r0.computeIfAbsent(r1, r3)
            java.lang.String r4 = "computeIfAbsent(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            android.graphics.fonts.Font r3 = (android.graphics.fonts.Font) r3
            int r4 = android.os.Build.VERSION.SDK_INT
            r0 = 31
            if (r4 < r0) goto L26
            android.graphics.fonts.Font$Builder r3 = J3.C1353n0.b(r3)
            goto L30
        L26:
            android.graphics.fonts.Font$Builder r4 = new android.graphics.fonts.Font$Builder
            java.nio.ByteBuffer r3 = r3.getBuffer()
            r4.<init>(r3)
            r3 = r4
        L30:
            android.graphics.fonts.Font$Builder r3 = r3.setFontVariationSettings(r5)
            android.graphics.fonts.Font$Builder r3 = r3.setWeight(r6)
            android.graphics.fonts.Font r3 = r3.build()
            java.lang.String r4 = "build(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            return r3
    }

    public static final android.graphics.Bitmap u(int r5, int r6, java.lang.String r7) {
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r7, r0)
            int r0 = r7.length()
            r1 = 0
            if (r0 <= 0) goto L51
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<eh.b> r2 = p107eh.b.class
            r0.<init>(r2)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            eh.b r2 = p107eh.b.MARGIN
            r0.put(r2, r6)
            eh.a r6 = p107eh.a.QR_CODE     // Catch: java.lang.Exception -> L51
            fh.b r6 = p168hh.a.a(r7, r6, r5, r5, r0)     // Catch: java.lang.Exception -> L51
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.RGB_565     // Catch: java.lang.Exception -> L51
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r5, r5, r7)     // Catch: java.lang.Exception -> L51
            r7 = 0
            r0 = r7
        L2a:
            if (r0 >= r5) goto L51
            r2 = r7
        L2d:
            if (r2 >= r5) goto L4e
            int r3 = r6.f58162c     // Catch: java.lang.Exception -> L51
            int r3 = r3 * r2
            int r4 = r0 / 32
            int r4 = r4 + r3
            int[] r3 = r6.f58163d     // Catch: java.lang.Exception -> L51
            r3 = r3[r4]     // Catch: java.lang.Exception -> L51
            r4 = r0 & 31
            int r3 = r3 >>> r4
            r4 = 1
            r3 = r3 & r4
            if (r3 == 0) goto L41
            goto L42
        L41:
            r4 = r7
        L42:
            if (r4 == 0) goto L47
            r3 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            goto L48
        L47:
            r3 = -1
        L48:
            r1.setPixel(r0, r2, r3)     // Catch: java.lang.Exception -> L51
            int r2 = r2 + 1
            goto L2d
        L4e:
            int r0 = r0 + 1
            goto L2a
        L51:
            return r1
    }

    public static android.graphics.Bitmap v(android.view.View r4, int r5, int r6) {
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r5 = android.graphics.Bitmap.createBitmap(r5, r6, r0)
            java.lang.String r6 = "createBitmap(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            android.graphics.Canvas r6 = new android.graphics.Canvas
            r6.<init>(r5)
            int r0 = r4.getLeft()
            int r1 = r4.getTop()
            int r2 = r4.getRight()
            int r3 = r4.getBottom()
            r4.layout(r0, r1, r2, r3)
            r4.draw(r6)
            return r5
    }

    public static final android.util.Pair<android.util.Pair<java.lang.Float, java.lang.Float>, android.util.Pair<java.lang.Float, java.lang.Float>> w(float r7, float r8, int r9) {
            double r0 = (double) r7
            r2 = 2
            double r3 = (double) r2
            double r0 = java.lang.Math.pow(r0, r3)
            float r0 = (float) r0
            double r5 = (double) r8
            double r3 = java.lang.Math.pow(r5, r3)
            float r1 = (float) r3
            float r0 = r0 + r1
            double r0 = (double) r0
            double r0 = java.lang.Math.sqrt(r0)
            float r0 = (float) r0
            double r3 = (double) r9
            double r3 = java.lang.Math.toRadians(r3)
            float r1 = (float) r3
            float r3 = r7 / r0
            double r3 = (double) r3
            double r3 = java.lang.Math.acos(r3)
            float r3 = (float) r3
            r4 = 90
            if (r9 <= r4) goto L2b
            r4 = 180(0xb4, float:2.52E-43)
            if (r9 < r4) goto L33
        L2b:
            r4 = 270(0x10e, float:3.78E-43)
            if (r9 <= r4) goto L39
            r4 = 360(0x168, float:5.04E-43)
            if (r9 >= r4) goto L39
        L33:
            r9 = 1078530011(0x40490fdb, float:3.1415927)
            float r9 = r9 - r1
            float r9 = r9 - r3
            goto L3b
        L39:
            float r9 = r1 - r3
        L3b:
            double r3 = (double) r9
            double r3 = java.lang.Math.cos(r3)
            float r9 = (float) r3
            float r9 = r9 * r0
            float r9 = java.lang.Math.abs(r9)
            float r0 = (float) r2
            float r9 = r9 / r0
            double r1 = (double) r1
            double r3 = java.lang.Math.cos(r1)
            float r3 = (float) r3
            float r3 = r3 * r9
            double r1 = java.lang.Math.sin(r1)
            float r1 = (float) r1
            float r9 = r9 * r1
            android.util.Pair r1 = new android.util.Pair
            float r7 = r7 / r0
            float r2 = r7 + r3
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            float r8 = r8 / r0
            float r0 = -r9
            float r0 = r0 + r8
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1.<init>(r2, r0)
            android.util.Pair r0 = new android.util.Pair
            float r2 = -r3
            float r7 = r7 + r2
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            float r8 = r8 + r9
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            r0.<init>(r7, r8)
            android.util.Pair r7 = new android.util.Pair
            r7.<init>(r1, r0)
            return r7
    }

    public static com.apple.android.music.utils.K x() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            java.lang.String r1 = "android.hardware.sensor.hinge_angle"
            boolean r0 = r0.hasSystemFeature(r1)
            if (r0 == 0) goto L15
            com.apple.android.music.utils.K r0 = com.apple.android.music.utils.K.FOLDABLE
            return r0
        L15:
            java.lang.Integer r0 = y()
            if (r0 == 0) goto L29
            int r0 = r0.intValue()
            r1 = 600(0x258, float:8.41E-43)
            if (r0 < r1) goto L26
            com.apple.android.music.utils.K r0 = com.apple.android.music.utils.K.TABLET
            return r0
        L26:
            com.apple.android.music.utils.K r0 = com.apple.android.music.utils.K.PHONE
            return r0
        L29:
            com.apple.android.music.utils.K r0 = com.apple.android.music.utils.K.TABLET
            return r0
    }

    public static java.lang.Integer y() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.String r1 = "display"
            java.lang.Object r1 = r0.getSystemService(r1)
            boolean r2 = r1 instanceof android.hardware.display.DisplayManager
            r3 = 0
            if (r2 == 0) goto L14
            android.hardware.display.DisplayManager r1 = (android.hardware.display.DisplayManager) r1
            goto L15
        L14:
            r1 = r3
        L15:
            if (r1 == 0) goto L1d
            r2 = 0
            android.view.Display r1 = r1.getDisplay(r2)
            goto L1e
        L1d:
            r1 = r3
        L1e:
            if (r1 == 0) goto L44
            android.graphics.Point r2 = new android.graphics.Point
            r2.<init>()
            android.graphics.Point r3 = new android.graphics.Point
            r3.<init>()
            r1.getCurrentSizeRange(r2, r3)
            int r1 = r2.x
            float r1 = (float) r1
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            float r1 = r1 / r0
            int r0 = p347qi.a.b(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L44:
            return r3
    }

    public static final kotlin.Pair z(com.apple.android.music.common.views.CustomTextView r4, com.google.android.flexbox.FlexboxLayout r5) {
            java.lang.String r0 = "ancestor"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 2
            int[] r0 = new int[r0]
            r4.getLocationOnScreen(r0)
            r4 = 0
            r1 = r0[r4]
            r2 = 1
            r3 = r0[r2]
            r5.getLocationOnScreen(r0)
            r4 = r0[r4]
            r5 = r0[r2]
            kotlin.Pair r0 = new kotlin.Pair
            int r1 = r1 - r4
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            int r3 = r3 - r5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            r0.<init>(r4, r5)
            return r0
    }
}
