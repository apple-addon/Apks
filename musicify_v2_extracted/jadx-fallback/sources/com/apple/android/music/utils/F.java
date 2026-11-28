package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.utils.F f51085a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.apple.android.music.utils.F.b f51086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.apple.android.music.utils.F.b f51087b;

        public a(com.apple.android.music.utils.F.b r1, com.apple.android.music.utils.F.b r2) {
                r0 = this;
                r0.<init>()
                r0.f51086a = r1
                r0.f51087b = r2
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.utils.F.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.utils.F$a r5 = (com.apple.android.music.utils.F.a) r5
                com.apple.android.music.utils.F$b r1 = r5.f51086a
                com.apple.android.music.utils.F$b r3 = r4.f51086a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                com.apple.android.music.utils.F$b r4 = r4.f51087b
                com.apple.android.music.utils.F$b r5 = r5.f51087b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                com.apple.android.music.utils.F$b r0 = r1.f51086a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                com.apple.android.music.utils.F$b r1 = r1.f51087b
                if (r1 != 0) goto Le
                r1 = 0
                goto L12
            Le:
                int r1 = r1.hashCode()
            L12:
                int r0 = r0 + r1
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ColorAdjustmentResult(original="
                r0.<init>(r1)
                com.apple.android.music.utils.F$b r1 = r2.f51086a
                r0.append(r1)
                java.lang.String r1 = ", adjusted="
                r0.append(r1)
                com.apple.android.music.utils.F$b r2 = r2.f51087b
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f51088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.apple.android.music.utils.F.e f51089b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.apple.android.music.utils.F.c f51090c;

        public b(java.lang.String r1, com.apple.android.music.utils.F.e r2, com.apple.android.music.utils.F.c r3) {
                r0 = this;
                r0.<init>()
                r0.f51088a = r1
                r0.f51089b = r2
                r0.f51090c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.utils.F.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.utils.F$b r5 = (com.apple.android.music.utils.F.b) r5
                java.lang.String r1 = r5.f51088a
                java.lang.String r3 = r4.f51088a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                com.apple.android.music.utils.F$e r1 = r4.f51089b
                com.apple.android.music.utils.F$e r3 = r5.f51089b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                com.apple.android.music.utils.F$c r4 = r4.f51090c
                com.apple.android.music.utils.F$c r5 = r5.f51090c
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L2d
                return r2
            L2d:
                return r0
        }

        public final int hashCode() {
                r2 = this;
                java.lang.String r0 = r2.f51088a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                com.apple.android.music.utils.F$e r1 = r2.f51089b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                int r1 = r1 * 31
                com.apple.android.music.utils.F$c r2 = r2.f51090c
                int r2 = r2.hashCode()
                int r2 = r2 + r1
                return r2
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ColorData(hex="
                r0.<init>(r1)
                java.lang.String r1 = r2.f51088a
                r0.append(r1)
                java.lang.String r1 = ", rgb="
                r0.append(r1)
                com.apple.android.music.utils.F$e r1 = r2.f51089b
                r0.append(r1)
                java.lang.String r1 = ", hcl="
                r0.append(r1)
                com.apple.android.music.utils.F$c r2 = r2.f51090c
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f51091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f51092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f51093c;

        public c(float r1, float r2, float r3) {
                r0 = this;
                r0.<init>()
                r0.f51091a = r1
                r0.f51092b = r2
                r0.f51093c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.utils.F.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.utils.F$c r5 = (com.apple.android.music.utils.F.c) r5
                float r1 = r5.f51091a
                float r3 = r4.f51091a
                int r1 = java.lang.Float.compare(r3, r1)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.f51092b
                float r3 = r5.f51092b
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                float r4 = r4.f51093c
                float r5 = r5.f51093c
                int r4 = java.lang.Float.compare(r4, r5)
                if (r4 == 0) goto L2d
                return r2
            L2d:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                float r0 = r3.f51091a
                int r0 = java.lang.Float.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                float r2 = r3.f51092b
                int r0 = F9.g.b(r2, r0, r1)
                float r3 = r3.f51093c
                int r3 = java.lang.Float.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "HCL(h="
                r0.<init>(r1)
                float r1 = r2.f51091a
                r0.append(r1)
                java.lang.String r1 = ", c="
                r0.append(r1)
                float r1 = r2.f51092b
                r0.append(r1)
                java.lang.String r1 = ", l="
                r0.append(r1)
                float r2 = r2.f51093c
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f51094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f51095b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f51096c;

        public d(float r1, float r2, float r3) {
                r0 = this;
                r0.<init>()
                r0.f51094a = r1
                r0.f51095b = r2
                r0.f51096c = r3
                return
        }

        public static com.apple.android.music.utils.F.d a(com.apple.android.music.utils.F.d r3) {
                float r0 = r3.f51094a
                float r1 = r3.f51095b
                float r3 = r3.f51096c
                com.apple.android.music.utils.F$d r2 = new com.apple.android.music.utils.F$d
                r2.<init>(r0, r1, r3)
                return r2
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.utils.F.d
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.utils.F$d r5 = (com.apple.android.music.utils.F.d) r5
                float r1 = r4.f51094a
                float r3 = r5.f51094a
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.f51095b
                float r3 = r5.f51095b
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                float r4 = r4.f51096c
                float r5 = r5.f51096c
                int r4 = java.lang.Float.compare(r4, r5)
                if (r4 == 0) goto L2d
                return r2
            L2d:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                float r0 = r3.f51094a
                int r0 = java.lang.Float.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                float r2 = r3.f51095b
                int r0 = F9.g.b(r2, r0, r1)
                float r3 = r3.f51096c
                int r3 = java.lang.Float.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r4 = this;
                float r0 = r4.f51094a
                float r1 = r4.f51095b
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "Oklch(l="
                r2.<init>(r3)
                r2.append(r0)
                java.lang.String r0 = ", c="
                r2.append(r0)
                r2.append(r1)
                java.lang.String r0 = ", h="
                r2.append(r0)
                float r4 = r4.f51096c
                r2.append(r4)
                java.lang.String r4 = ")"
                r2.append(r4)
                java.lang.String r4 = r2.toString()
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f51097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f51098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f51099c;

        public e(int r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f51097a = r1
                r0.f51098b = r2
                r0.f51099c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.utils.F.e
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.utils.F$e r5 = (com.apple.android.music.utils.F.e) r5
                int r1 = r5.f51097a
                int r3 = r4.f51097a
                if (r3 == r1) goto L13
                return r2
            L13:
                int r1 = r4.f51098b
                int r3 = r5.f51098b
                if (r1 == r3) goto L1a
                return r2
            L1a:
                int r4 = r4.f51099c
                int r5 = r5.f51099c
                if (r4 == r5) goto L21
                return r2
            L21:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                int r0 = r3.f51097a
                int r0 = java.lang.Integer.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                int r2 = r3.f51098b
                int r0 = I.W.a(r2, r0, r1)
                int r3 = r3.f51099c
                int r3 = java.lang.Integer.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RGB(r="
                r0.<init>(r1)
                int r1 = r2.f51097a
                r0.append(r1)
                java.lang.String r1 = ", g="
                r0.append(r1)
                int r1 = r2.f51098b
                r0.append(r1)
                java.lang.String r1 = ", b="
                r0.append(r1)
                int r2 = r2.f51099c
                java.lang.String r1 = ")"
                java.lang.String r2 = G8.m.b(r2, r1, r0)
                return r2
        }
    }

    static {
            com.apple.android.music.utils.F r0 = new com.apple.android.music.utils.F
            r0.<init>()
            com.apple.android.music.utils.F.f51085a = r0
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r1 = 2131099905(0x7f060101, float:1.7812176E38)
            r0.getColor(r1)
            return
    }

    public static int a(int r7, int r8, boolean r9) {
            int r0 = r8 >> 24
            r1 = 255(0xff, float:3.57E-43)
            r0 = r0 & r1
            float r0 = (float) r0
            r2 = 1132396544(0x437f0000, float:255.0)
            float r0 = r0 / r2
            com.apple.android.music.utils.F r3 = com.apple.android.music.utils.F.f51085a
            if (r9 == 0) goto L58
            r3.getClass()
            int r9 = android.graphics.Color.red(r7)
            float r9 = (float) r9
            float r9 = r9 / r2
            int r3 = android.graphics.Color.green(r7)
            float r3 = (float) r3
            float r3 = r3 / r2
            int r4 = android.graphics.Color.blue(r7)
            float r4 = (float) r4
            float r4 = r4 / r2
            int r7 = android.graphics.Color.alpha(r7)
            int r5 = android.graphics.Color.red(r8)
            float r5 = (float) r5
            float r5 = r5 / r2
            float r5 = r5 * r0
            int r6 = android.graphics.Color.green(r8)
            float r6 = (float) r6
            float r6 = r6 / r2
            float r6 = r6 * r0
            int r8 = android.graphics.Color.blue(r8)
            float r8 = (float) r8
            float r8 = r8 / r2
            float r8 = r8 * r0
            float r9 = r9 + r5
            r0 = 1065353216(0x3f800000, float:1.0)
            float r9 = java.lang.Math.min(r0, r9)
            float r3 = r3 + r6
            float r2 = java.lang.Math.min(r0, r3)
            float r4 = r4 + r8
            float r8 = java.lang.Math.min(r0, r4)
            float r0 = (float) r1
            float r9 = r9 * r0
            int r9 = (int) r9
            float r2 = r2 * r0
            int r1 = (int) r2
            float r8 = r8 * r0
            int r8 = (int) r8
            int r7 = android.graphics.Color.argb(r7, r9, r1, r8)
            return r7
        L58:
            r3.getClass()
            int r7 = l(r0, r7, r8)
            return r7
    }

    public static float b(int r4) {
            int r0 = android.graphics.Color.red(r4)
            int r1 = android.graphics.Color.green(r4)
            int r4 = android.graphics.Color.blue(r4)
            float r0 = n(r0)
            float r1 = n(r1)
            float r4 = n(r4)
            r2 = 3
            float[] r2 = new float[r2]
            r3 = 0
            r2[r3] = r0
            r0 = 1
            r2[r0] = r1
            r1 = 2
            r2[r1] = r4
            r4 = r2[r3]
            r3 = 1046730184(0x3e63d5c8, float:0.2224952)
            float r4 = r4 * r3
            r0 = r2[r0]
            r3 = 1060603503(0x3f37866f, float:0.71689504)
            float r0 = r0 * r3
            float r0 = r0 + r4
            r4 = r2[r1]
            r1 = 1031291376(0x3d7841f0, float:0.060609758)
            float r4 = r4 * r1
            float r4 = r4 + r0
            return r4
    }

    public static float c(int r2) {
            int r0 = android.graphics.Color.red(r2)
            int r1 = android.graphics.Color.green(r2)
            int r2 = android.graphics.Color.blue(r2)
            int r0 = r0 * 299
            int r1 = r1 * 587
            int r1 = r1 + r0
            int r2 = r2 * 144
            int r2 = r2 + r1
            float r2 = (float) r2
            r0 = 1148846080(0x447a0000, float:1000.0)
            float r2 = r2 / r0
            return r2
    }

    public static float d(int r5, int r6) {
            int r0 = android.graphics.Color.red(r5)
            int r1 = android.graphics.Color.green(r5)
            int r5 = android.graphics.Color.blue(r5)
            int r2 = android.graphics.Color.red(r6)
            int r3 = android.graphics.Color.green(r6)
            int r6 = android.graphics.Color.blue(r6)
            int r4 = java.lang.Math.max(r0, r2)
            int r0 = java.lang.Math.min(r0, r2)
            int r4 = r4 - r0
            int r0 = java.lang.Math.max(r1, r3)
            int r1 = java.lang.Math.min(r1, r3)
            int r0 = r0 - r1
            int r0 = r0 + r4
            int r1 = java.lang.Math.max(r5, r6)
            int r5 = java.lang.Math.min(r5, r6)
            int r1 = r1 - r5
            int r1 = r1 + r0
            float r5 = (float) r1
            return r5
    }

    public static final int e(float r2, int r3) {
            int r0 = android.graphics.Color.alpha(r3)
            float r0 = (float) r0
            float r0 = r0 * r2
            r2 = 1132396544(0x437f0000, float:255.0)
            float r2 = java.lang.Math.min(r0, r2)
            int r2 = (int) r2
            int r0 = android.graphics.Color.red(r3)
            int r1 = android.graphics.Color.green(r3)
            int r3 = android.graphics.Color.blue(r3)
            int r2 = android.graphics.Color.argb(r2, r0, r1, r3)
            return r2
    }

    public static final int f(float r5, int r6) {
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            int r1 = android.graphics.Color.red(r0)
            int r2 = android.graphics.Color.red(r6)
            int r1 = r1 - r2
            int r2 = android.graphics.Color.green(r0)
            int r3 = android.graphics.Color.green(r6)
            int r2 = r2 - r3
            int r3 = android.graphics.Color.blue(r0)
            int r4 = android.graphics.Color.blue(r6)
            int r3 = r3 - r4
            int r0 = android.graphics.Color.alpha(r0)
            int r4 = android.graphics.Color.alpha(r6)
            int r0 = r0 - r4
            float r1 = (float) r1
            float r1 = r1 * r5
            int r4 = android.graphics.Color.red(r6)
            float r4 = (float) r4
            float r1 = r1 + r4
            int r1 = (int) r1
            float r2 = (float) r2
            float r2 = r2 * r5
            int r4 = android.graphics.Color.green(r6)
            float r4 = (float) r4
            float r2 = r2 + r4
            int r2 = (int) r2
            float r3 = (float) r3
            float r3 = r3 * r5
            int r4 = android.graphics.Color.blue(r6)
            float r4 = (float) r4
            float r3 = r3 + r4
            int r3 = (int) r3
            float r0 = (float) r0
            float r0 = r0 * r5
            int r5 = android.graphics.Color.alpha(r6)
            float r5 = (float) r5
            float r0 = r0 + r5
            int r5 = (int) r0
            int r5 = android.graphics.Color.argb(r5, r1, r2, r3)
            return r5
    }

    public static final java.lang.String g(int r1) {
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r0 = 1
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            java.lang.String r0 = "%08X"
            java.lang.String r1 = java.lang.String.format(r0, r1)
            return r1
    }

    public static boolean h(java.lang.String r4) {
            int r4 = o(r4)
            double r0 = p272n2.a.e(r4)
            r2 = 4595653204011646976(0x3fc70a3d80000000, double:0.18000000715255737)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L13
            r4 = 1
            return r4
        L13:
            r4 = 0
            return r4
    }

    public static final boolean i(int r5) {
            com.apple.android.music.utils.F r0 = com.apple.android.music.utils.F.f51085a
            r0.getClass()
            float r0 = c(r5)
            r1 = -1
            float r2 = c(r1)
            float r0 = r0 - r2
            float r0 = java.lang.Math.abs(r0)
            int r0 = (int) r0
            float r1 = d(r5, r1)
            int r1 = (int) r1
            float r2 = c(r5)
            r3 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            float r4 = c(r3)
            float r2 = r2 - r4
            float r2 = java.lang.Math.abs(r2)
            int r2 = (int) r2
            float r5 = d(r5, r3)
            int r5 = (int) r5
            int r0 = r0 + r1
            int r2 = r2 + r5
            if (r0 < r2) goto L34
            r5 = 1
            return r5
        L34:
            r5 = 0
            return r5
    }

    public static final java.lang.String j(long r2) {
            r0 = 16777215(0xffffff, double:8.2890456E-317)
            long r2 = r2 & r0
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r3 = 1
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)
            java.lang.String r3 = "%06X"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            return r2
    }

    public static com.apple.android.music.utils.F.e k(com.apple.android.music.utils.F.d r12) {
            r0 = 1078530011(0x40490fdb, float:3.1415927)
            float r1 = r12.f51096c
            float r1 = r1 * r0
            r0 = 1127481344(0x43340000, float:180.0)
            float r1 = r1 / r0
            float r0 = r12.f51095b
            double r1 = (double) r1
            double r3 = java.lang.Math.cos(r1)
            float r3 = (float) r3
            float r0 = r0 * r3
            float r3 = r12.f51095b
            double r1 = java.lang.Math.sin(r1)
            float r1 = (float) r1
            float r3 = r3 * r1
            float r12 = r12.f51094a
            r1 = 1053486281(0x3ecaecc9, float:0.39633778)
            float r1 = r1 * r0
            float r1 = r1 + r12
            r2 = 1046281129(0x3e5cfba9, float:0.21580376)
            float r2 = r2 * r3
            float r2 = r2 + r1
            r1 = 1037578380(0x3dd8308c, float:0.105561346)
            float r1 = r1 * r0
            float r1 = r12 - r1
            r4 = 1031980538(0x3d82c5fa, float:0.06385417)
            float r4 = r4 * r3
            float r1 = r1 - r4
            r4 = 1035420539(0x3db7437b, float:0.08948418)
            float r0 = r0 * r4
            float r12 = r12 - r0
            r0 = 1067798374(0x3fa54f66, float:1.2914855)
            float r3 = r3 * r0
            float r12 = r12 - r3
            float r0 = r2 * r2
            float r0 = r0 * r2
            float r2 = r1 * r1
            float r2 = r2 * r1
            float r1 = r12 * r12
            float r1 = r1 * r12
            r12 = 1082291371(0x408274ab, float:4.0767417)
            float r12 = r12 * r0
            r3 = 1079226764(0x4053b18c, float:3.3077116)
            float r3 = r3 * r2
            float r12 = r12 - r3
            r3 = 1047298914(0x3e6c8362, float:0.23096994)
            float r3 = r3 * r1
            float r3 = r3 + r12
            r12 = -1079878611(0xffffffffbfa25c2d, float:-1.268438)
            float r12 = r12 * r0
            r4 = 1076299332(0x40270644, float:2.6097574)
            float r4 = r4 * r2
            float r4 = r4 + r12
            r12 = 1051640170(0x3eaec16a, float:0.34131938)
            float r12 = r12 * r1
            float r4 = r4 - r12
            r12 = -1148616877(0xffffffffbb897f53, float:-0.0041960864)
            float r0 = r0 * r12
            r12 = 1060377406(0x3f34133e, float:0.7034186)
            float r2 = r2 * r12
            float r0 = r0 - r2
            r12 = 1071289118(0x3fda931e, float:1.7076147)
            float r1 = r1 * r12
            float r1 = r1 + r0
            r12 = 994913820(0x3b4d2e1c, float:0.0031308)
            int r0 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            r2 = 1029785518(0x3d6147ae, float:0.055)
            r5 = 1054168405(0x3ed55555, float:0.41666666)
            r6 = 1065814589(0x3f870a3d, float:1.055)
            r7 = 1095678034(0x414eb852, float:12.92)
            if (r0 > 0) goto L83
            float r3 = r3 * r7
            goto L8d
        L83:
            double r8 = (double) r3
            double r10 = (double) r5
            double r8 = java.lang.Math.pow(r8, r10)
            float r0 = (float) r8
            float r0 = r0 * r6
            float r3 = r0 - r2
        L8d:
            int r0 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r0 > 0) goto L93
            float r4 = r4 * r7
            goto L9d
        L93:
            double r8 = (double) r4
            double r10 = (double) r5
            double r8 = java.lang.Math.pow(r8, r10)
            float r0 = (float) r8
            float r0 = r0 * r6
            float r4 = r0 - r2
        L9d:
            int r12 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r12 > 0) goto La3
            float r1 = r1 * r7
            goto Lad
        La3:
            double r0 = (double) r1
            double r7 = (double) r5
            double r0 = java.lang.Math.pow(r0, r7)
            float r12 = (float) r0
            float r12 = r12 * r6
            float r1 = r12 - r2
        Lad:
            com.apple.android.music.utils.F$e r12 = new com.apple.android.music.utils.F$e
            r0 = 0
            float r2 = java.lang.Math.max(r0, r3)
            r3 = 1065353216(0x3f800000, float:1.0)
            float r2 = java.lang.Math.min(r2, r3)
            r5 = 255(0xff, float:3.57E-43)
            float r5 = (float) r5
            float r2 = r2 * r5
            int r2 = p347qi.a.b(r2)
            float r4 = java.lang.Math.max(r0, r4)
            float r4 = java.lang.Math.min(r4, r3)
            float r4 = r4 * r5
            int r4 = p347qi.a.b(r4)
            float r0 = java.lang.Math.max(r0, r1)
            float r0 = java.lang.Math.min(r0, r3)
            float r0 = r0 * r5
            int r0 = p347qi.a.b(r0)
            r12.<init>(r2, r4, r0)
            return r12
    }

    public static final int l(float r6, int r7, int r8) {
            int r0 = android.graphics.Color.red(r7)
            float r0 = (float) r0
            r1 = 1132396544(0x437f0000, float:255.0)
            float r0 = r0 / r1
            int r2 = android.graphics.Color.green(r7)
            float r2 = (float) r2
            float r2 = r2 / r1
            int r3 = android.graphics.Color.blue(r7)
            float r3 = (float) r3
            float r3 = r3 / r1
            int r7 = android.graphics.Color.alpha(r7)
            int r4 = android.graphics.Color.red(r8)
            float r4 = (float) r4
            float r4 = r4 / r1
            float r4 = r4 * r6
            int r5 = android.graphics.Color.green(r8)
            float r5 = (float) r5
            float r5 = r5 / r1
            float r5 = r5 * r6
            int r8 = android.graphics.Color.blue(r8)
            float r8 = (float) r8
            float r8 = r8 / r1
            float r8 = r8 * r6
            float r0 = r0 + r4
            float r0 = r0 - r6
            r1 = 0
            float r0 = java.lang.Math.max(r1, r0)
            float r2 = r2 + r5
            float r2 = r2 - r6
            float r2 = java.lang.Math.max(r1, r2)
            float r3 = r3 + r8
            float r3 = r3 - r6
            float r6 = java.lang.Math.max(r1, r3)
            r8 = 255(0xff, float:3.57E-43)
            float r1 = (float) r8
            float r0 = r0 * r1
            int r0 = p347qi.a.b(r0)
            r3 = 0
            int r0 = p425ui.j.h(r0, r3, r8)
            float r2 = r2 * r1
            int r2 = p347qi.a.b(r2)
            int r2 = p425ui.j.h(r2, r3, r8)
            float r6 = r6 * r1
            int r6 = p347qi.a.b(r6)
            int r6 = p425ui.j.h(r6, r3, r8)
            int r6 = android.graphics.Color.argb(r7, r0, r2, r6)
            return r6
    }

    public static com.apple.android.music.utils.F.d m(com.apple.android.music.utils.F.e r7) {
            com.apple.android.music.utils.F r0 = com.apple.android.music.utils.F.f51085a
            r0.getClass()
            int r0 = r7.f51097a
            float r0 = n(r0)
            int r1 = r7.f51098b
            float r1 = n(r1)
            int r7 = r7.f51099c
            float r7 = n(r7)
            r2 = 1054019249(0x3ed30eb1, float:0.41222146)
            float r2 = r2 * r0
            r3 = 1057574167(0x3f094d17, float:0.53633255)
            float r3 = r3 * r1
            float r3 = r3 + r2
            r2 = 1028831497(0x3d52b909, float:0.051445995)
            float r2 = r2 * r7
            float r2 = r2 + r3
            r3 = 1046019387(0x3e58fd3b, float:0.2119035)
            float r3 = r3 * r0
            r4 = 1059996243(0x3f2e4253, float:0.6806995)
            float r4 = r4 * r1
            float r4 = r4 + r3
            r3 = 1037824752(0x3ddbf2f0, float:0.10739696)
            float r3 = r3 * r7
            float r3 = r3 + r4
            r4 = 1035261932(0x3db4d7ec, float:0.08830246)
            float r0 = r0 * r4
            r4 = 1049640308(0x3e903d74, float:0.28171885)
            float r1 = r1 * r4
            float r1 = r1 + r0
            r0 = 1059145289(0x3f214649, float:0.6299787)
            float r7 = r7 * r0
            float r7 = r7 + r1
            float r0 = Mf.e.d(r2)
            float r1 = Mf.e.d(r3)
            float r7 = Mf.e.d(r7)
            r2 = 1045922130(0x3e578152, float:0.21045426)
            float r2 = r2 * r0
            r3 = 1061890697(0x3f4b2a89, float:0.7936178)
            float r3 = r3 * r1
            float r3 = r3 + r2
            r2 = 998600398(0x3b856ece, float:0.004072047)
            float r2 = r2 * r7
            float r3 = r3 - r2
            r2 = 1073557262(0x3ffd2f0e, float:1.9779985)
            float r2 = r2 * r0
            r4 = 1075539470(0x401b6e0e, float:2.4285922)
            float r4 = r4 * r1
            float r2 = r2 - r4
            r4 = 1055306808(0x3ee6b438, float:0.4505937)
            float r4 = r4 * r7
            float r4 = r4 + r2
            r2 = 1020540084(0x3cd434b4, float:0.025904037)
            float r0 = r0 * r2
            r2 = 1061708731(0x3f4863bb, float:0.78277177)
            float r1 = r1 * r2
            float r1 = r1 + r0
            r0 = 1062143328(0x3f4f0560, float:0.80867577)
            float r7 = r7 * r0
            float r1 = r1 - r7
            float r7 = r4 * r4
            float r0 = r1 * r1
            float r0 = r0 + r7
            double r5 = (double) r0
            double r5 = java.lang.Math.sqrt(r5)
            float r7 = (float) r5
            double r0 = (double) r1
            double r4 = (double) r4
            double r0 = java.lang.Math.atan2(r0, r4)
            float r0 = (float) r0
            r1 = 1127481344(0x43340000, float:180.0)
            float r0 = r0 * r1
            r1 = 1078530011(0x40490fdb, float:3.1415927)
            float r0 = r0 / r1
            r1 = 0
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 >= 0) goto L98
            r1 = 1135869952(0x43b40000, float:360.0)
            float r0 = r0 + r1
        L98:
            com.apple.android.music.utils.F$d r1 = new com.apple.android.music.utils.F$d
            r1.<init>(r3, r7, r0)
            return r1
    }

    public static float n(int r4) {
            float r4 = (float) r4
            r0 = 1132396544(0x437f0000, float:255.0)
            float r4 = r4 / r0
            r0 = 1025879782(0x3d25aee6, float:0.04045)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 > 0) goto L10
            r0 = 1095678034(0x414eb852, float:12.92)
            float r4 = r4 / r0
            return r4
        L10:
            r0 = 1029785518(0x3d6147ae, float:0.055)
            float r4 = r4 + r0
            r0 = 1065814589(0x3f870a3d, float:1.055)
            float r4 = r4 / r0
            double r0 = (double) r4
            r4 = 1075419546(0x4019999a, float:2.4)
            double r2 = (double) r4
            double r0 = java.lang.Math.pow(r0, r2)
            float r4 = (float) r0
            return r4
    }

    public static final int o(java.lang.String r2) {
            com.apple.android.music.utils.F r0 = com.apple.android.music.utils.F.f51085a
            r0.getClass()
            if (r2 != 0) goto L8
            goto L1b
        L8:
            java.lang.String r0 = "#"
            r1 = 0
            boolean r1 = Gj.w.E(r2, r0, r1)
            if (r1 == 0) goto L12
            goto L16
        L12:
            java.lang.String r2 = r0.concat(r2)
        L16:
            int r2 = android.graphics.Color.parseColor(r2)     // Catch: java.lang.IllegalArgumentException -> L1b
            return r2
        L1b:
            r2 = -1
            return r2
    }
}
