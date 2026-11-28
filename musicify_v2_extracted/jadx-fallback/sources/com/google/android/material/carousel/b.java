package com.google.android.material.carousel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f54515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<com.google.android.material.carousel.b.C0633b> f54516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f54517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f54518d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f54519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f54520b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayList f54521c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public com.google.android.material.carousel.b.C0633b f54522d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public com.google.android.material.carousel.b.C0633b f54523e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f54524f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f54525g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f54526h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f54527i;

        public a(float r3, float r4) {
                r2 = this;
                r2.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r2.f54521c = r0
                r0 = -1
                r2.f54524f = r0
                r2.f54525g = r0
                r1 = 0
                r2.f54526h = r1
                r2.f54527i = r0
                r2.f54519a = r3
                r2.f54520b = r4
                return
        }

        public final void a(float r11, float r12, float r13, boolean r14, boolean r15) {
                r10 = this;
                r0 = 1073741824(0x40000000, float:2.0)
                float r0 = r13 / r0
                float r1 = r11 - r0
                float r0 = r0 + r11
                float r2 = r10.f54520b
                int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r3 <= 0) goto L1a
                float r1 = r0 - r13
                float r1 = java.lang.Math.max(r1, r2)
                float r0 = r0 - r1
                float r0 = java.lang.Math.abs(r0)
            L18:
                r7 = r0
                goto L2b
            L1a:
                r0 = 0
                int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r2 >= 0) goto L18
                float r2 = r1 + r13
                float r0 = java.lang.Math.min(r2, r0)
                float r1 = r1 - r0
                float r0 = java.lang.Math.abs(r1)
                goto L18
            L2b:
                r8 = 0
                r9 = 0
                r1 = r10
                r2 = r11
                r3 = r12
                r4 = r13
                r5 = r14
                r6 = r15
                r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
                return
        }

        public final void b(float r12, float r13, float r14, boolean r15, boolean r16, float r17, float r18, float r19) {
                r11 = this;
                r0 = 0
                int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
                if (r0 > 0) goto L6
                return
            L6:
                java.util.ArrayList r0 = r11.f54521c
                r1 = -1
                if (r16 == 0) goto L2b
                if (r15 != 0) goto L23
                int r2 = r11.f54527i
                if (r2 == r1) goto L1c
                if (r2 != 0) goto L14
                goto L1c
            L14:
                java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
                java.lang.String r12 = "Anchor keylines must be either the first or last keyline."
                r11.<init>(r12)
                throw r11
            L1c:
                int r2 = r0.size()
                r11.f54527i = r2
                goto L2b
            L23:
                java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
                java.lang.String r12 = "Anchor keylines cannot be focal."
                r11.<init>(r12)
                throw r11
            L2b:
                com.google.android.material.carousel.b$b r2 = new com.google.android.material.carousel.b$b
                r3 = 1
                r4 = r12
                r5 = r13
                r6 = r14
                r7 = r16
                r8 = r17
                r9 = r18
                r10 = r19
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
                if (r15 == 0) goto L7a
                com.google.android.material.carousel.b$b r12 = r11.f54522d
                if (r12 != 0) goto L4a
                r11.f54522d = r2
                int r12 = r0.size()
                r11.f54524f = r12
            L4a:
                int r12 = r11.f54525g
                if (r12 == r1) goto L61
                int r12 = r0.size()
                int r13 = r11.f54525g
                int r12 = r12 - r13
                r13 = 1
                if (r12 > r13) goto L59
                goto L61
            L59:
                java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
                java.lang.String r12 = "Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines."
                r11.<init>(r12)
                throw r11
            L61:
                com.google.android.material.carousel.b$b r12 = r11.f54522d
                float r12 = r12.f54531d
                int r12 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
                if (r12 != 0) goto L72
                r11.f54523e = r2
                int r12 = r0.size()
                r11.f54525g = r12
                goto La0
            L72:
                java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
                java.lang.String r12 = "Keylines that are marked as focal must all have the same masked item size."
                r11.<init>(r12)
                throw r11
            L7a:
                com.google.android.material.carousel.b$b r12 = r11.f54522d
                if (r12 != 0) goto L8d
                float r12 = r11.f54526h
                int r12 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
                if (r12 < 0) goto L85
                goto L8d
            L85:
                java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
                java.lang.String r12 = "Keylines before the first focal keyline must be ordered by incrementing masked item size."
                r11.<init>(r12)
                throw r11
            L8d:
                com.google.android.material.carousel.b$b r12 = r11.f54523e
                if (r12 == 0) goto La0
                float r12 = r11.f54526h
                int r12 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
                if (r12 > 0) goto L98
                goto La0
            L98:
                java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
                java.lang.String r12 = "Keylines after the last focal keyline must be ordered by decreasing masked item size."
                r11.<init>(r12)
                throw r11
            La0:
                r11.f54526h = r14
                r0.add(r2)
                return
        }

        public final void c(float r9, float r10, float r11, int r12, boolean r13) {
                r8 = this;
                if (r12 <= 0) goto L1e
                r0 = 0
                int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
                if (r0 > 0) goto L8
                goto L1e
            L8:
                r0 = 0
            L9:
                if (r0 >= r12) goto L1e
                float r1 = (float) r0
                float r1 = r1 * r11
                float r3 = r1 + r9
                r7 = 0
                r2 = r8
                r4 = r10
                r5 = r11
                r6 = r13
                r2.a(r3, r4, r5, r6, r7)
                int r0 = r0 + 1
                r8 = r2
                r10 = r4
                r11 = r5
                r13 = r6
                goto L9
            L1e:
                return
        }

        public final com.google.android.material.carousel.b d() {
                r14 = this;
                com.google.android.material.carousel.b$b r0 = r14.f54522d
                if (r0 == 0) goto L49
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1 = 0
            La:
                java.util.ArrayList r2 = r14.f54521c
                int r3 = r2.size()
                float r4 = r14.f54519a
                if (r1 >= r3) goto L3f
                java.lang.Object r2 = r2.get(r1)
                com.google.android.material.carousel.b$b r2 = (com.google.android.material.carousel.b.C0633b) r2
                com.google.android.material.carousel.b$b r5 = new com.google.android.material.carousel.b$b
                com.google.android.material.carousel.b$b r3 = r14.f54522d
                float r3 = r3.f54529b
                int r6 = r14.f54524f
                float r6 = (float) r6
                float r6 = r6 * r4
                float r3 = r3 - r6
                float r6 = (float) r1
                float r6 = r6 * r4
                float r6 = r6 + r3
                float r7 = r2.f54529b
                boolean r10 = r2.f54532e
                float r11 = r2.f54533f
                float r8 = r2.f54530c
                float r9 = r2.f54531d
                float r12 = r2.f54534g
                float r13 = r2.f54535h
                r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
                r0.add(r5)
                int r1 = r1 + 1
                goto La
            L3f:
                com.google.android.material.carousel.b r1 = new com.google.android.material.carousel.b
                int r2 = r14.f54524f
                int r14 = r14.f54525g
                r1.<init>(r4, r0, r2, r14)
                return r1
            L49:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "There must be a keyline marked as focal."
                r14.<init>(r0)
                throw r14
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0633b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f54528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f54529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f54530c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f54531d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f54532e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f54533f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float f54534g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f54535h;

        public C0633b(float r1, float r2, float r3, float r4, boolean r5, float r6, float r7, float r8) {
                r0 = this;
                r0.<init>()
                r0.f54528a = r1
                r0.f54529b = r2
                r0.f54530c = r3
                r0.f54531d = r4
                r0.f54532e = r5
                r0.f54533f = r6
                r0.f54534g = r7
                r0.f54535h = r8
                return
        }
    }

    public b(float r1, java.util.ArrayList r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f54515a = r1
            java.util.List r1 = java.util.Collections.unmodifiableList(r2)
            r0.f54516b = r1
            r0.f54517c = r3
            r0.f54518d = r4
            return
    }

    public final com.google.android.material.carousel.b.C0633b a() {
            r1 = this;
            java.util.List<com.google.android.material.carousel.b$b> r0 = r1.f54516b
            int r1 = r1.f54517c
            java.lang.Object r1 = r0.get(r1)
            com.google.android.material.carousel.b$b r1 = (com.google.android.material.carousel.b.C0633b) r1
            return r1
    }

    public final com.google.android.material.carousel.b.C0633b b() {
            r1 = this;
            java.util.List<com.google.android.material.carousel.b$b> r1 = r1.f54516b
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
            com.google.android.material.carousel.b$b r1 = (com.google.android.material.carousel.b.C0633b) r1
            return r1
    }

    public final com.google.android.material.carousel.b.C0633b c() {
            r1 = this;
            java.util.List<com.google.android.material.carousel.b$b> r0 = r1.f54516b
            int r1 = r1.f54518d
            java.lang.Object r1 = r0.get(r1)
            com.google.android.material.carousel.b$b r1 = (com.google.android.material.carousel.b.C0633b) r1
            return r1
    }

    public final com.google.android.material.carousel.b.C0633b d() {
            r1 = this;
            java.util.List<com.google.android.material.carousel.b$b> r1 = r1.f54516b
            r0 = 1
            java.lang.Object r1 = J3.C1366x.b(r0, r1)
            com.google.android.material.carousel.b$b r1 = (com.google.android.material.carousel.b.C0633b) r1
            return r1
    }
}
