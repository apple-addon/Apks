package Ta;

/* JADX INFO: renamed from: Ta.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2377b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f21258a = 0;

    /* JADX INFO: renamed from: Ta.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Ta.AbstractC2377b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f21259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final I.C1231c<java.lang.Float, I.C1255o> f21260c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.List<java.lang.Float> f21261d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.util.List<java.lang.Float> f21262e;

        public a() {
                r2 = this;
                r0 = 15
                r1 = 0
                r2.<init>(r1, r1, r0)
                return
        }

        public a(float r2, I.C1231c<java.lang.Float, I.C1255o> r3, java.util.List<java.lang.Float> r4, java.util.List<java.lang.Float> r5) {
                r1 = this;
                java.lang.String r0 = "xValues"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "yValues"
                kotlin.jvm.internal.l.g(r5, r0)
                r1.<init>()
                r1.f21259b = r2
                r1.f21260c = r3
                r1.f21261d = r4
                r1.f21262e = r5
                return
        }

        public /* synthetic */ a(I.C1231c r2, java.util.List r3, int r4) {
                r1 = this;
                r0 = r4 & 2
                if (r0 == 0) goto L5
                r2 = 0
            L5:
                bi.x r0 = p042bi.x.f36258a
                r4 = r4 & 8
                if (r4 == 0) goto Lc
                r3 = r0
            Lc:
                r4 = 0
                r1.<init>(r4, r2, r0, r3)
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof Ta.AbstractC2377b.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                Ta.b$a r5 = (Ta.AbstractC2377b.a) r5
                float r1 = r5.f21259b
                float r3 = r4.f21259b
                int r1 = java.lang.Float.compare(r3, r1)
                if (r1 == 0) goto L17
                return r2
            L17:
                I.c<java.lang.Float, I.o> r1 = r4.f21260c
                I.c<java.lang.Float, I.o> r3 = r5.f21260c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                java.util.List<java.lang.Float> r1 = r4.f21261d
                java.util.List<java.lang.Float> r3 = r5.f21261d
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                java.util.List<java.lang.Float> r4 = r4.f21262e
                java.util.List<java.lang.Float> r5 = r5.f21262e
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L38
                return r2
            L38:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                float r0 = r3.f21259b
                int r0 = java.lang.Float.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                I.c<java.lang.Float, I.o> r2 = r3.f21260c
                if (r2 != 0) goto Lf
                r2 = 0
                goto L13
            Lf:
                int r2 = r2.hashCode()
            L13:
                int r0 = r0 + r2
                int r0 = r0 * r1
                java.util.List<java.lang.Float> r2 = r3.f21261d
                int r0 = F9.i.d(r0, r1, r2)
                java.util.List<java.lang.Float> r3 = r3.f21262e
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Derived(defaultValue="
                r0.<init>(r1)
                float r1 = r2.f21259b
                r0.append(r1)
                java.lang.String r1 = ", timeline="
                r0.append(r1)
                I.c<java.lang.Float, I.o> r1 = r2.f21260c
                r0.append(r1)
                java.lang.String r1 = ", xValues="
                r0.append(r1)
                java.util.List<java.lang.Float> r1 = r2.f21261d
                r0.append(r1)
                java.lang.String r1 = ", yValues="
                r0.append(r1)
                java.util.List<java.lang.Float> r2 = r2.f21262e
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: renamed from: Ta.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0220b extends Ta.AbstractC2377b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f21263b;

        public C0220b() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public C0220b(float r1) {
                r0 = this;
                r0.<init>()
                r0.f21263b = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof Ta.AbstractC2377b.C0220b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                Ta.b$b r4 = (Ta.AbstractC2377b.C0220b) r4
                float r3 = r3.f21263b
                float r4 = r4.f21263b
                int r3 = java.lang.Float.compare(r3, r4)
                if (r3 == 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                float r0 = r0.f21263b
                int r0 = java.lang.Float.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "None(defaultValue="
                r0.<init>(r1)
                float r2 = r2.f21263b
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: renamed from: Ta.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Ta.AbstractC2377b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f21264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final I.C1231c<java.lang.Float, I.C1255o> f21265c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.Float f21266d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final I.InterfaceC1249l<java.lang.Float> f21267e;

        public c() {
                r2 = this;
                r0 = 127(0x7f, float:1.78E-43)
                r1 = 0
                r2.<init>(r1, r1, r1, r0)
                return
        }

        public c(I.C1231c r3, java.lang.Float r4, I.Z r5, int r6) {
                r2 = this;
                r0 = r6 & 4
                r1 = 0
                if (r0 == 0) goto L6
                r3 = r1
            L6:
                r0 = r6 & 16
                if (r0 == 0) goto Lb
                r4 = r1
            Lb:
                r6 = r6 & 64
                if (r6 == 0) goto L10
                r5 = r1
            L10:
                r2.<init>()
                r6 = 0
                r2.f21264b = r6
                r2.f21265c = r3
                r2.f21266d = r4
                r2.f21267e = r5
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L37
            L3:
                boolean r0 = r3 instanceof Ta.AbstractC2377b.c
                if (r0 != 0) goto L8
                goto L35
            L8:
                Ta.b$c r3 = (Ta.AbstractC2377b.c) r3
                float r0 = r3.f21264b
                float r1 = r2.f21264b
                int r0 = java.lang.Float.compare(r1, r0)
                if (r0 == 0) goto L15
                goto L35
            L15:
                I.c<java.lang.Float, I.o> r0 = r2.f21265c
                I.c<java.lang.Float, I.o> r1 = r3.f21265c
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L20
                goto L35
            L20:
                java.lang.Float r0 = r2.f21266d
                java.lang.Float r1 = r3.f21266d
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L2b
                goto L35
            L2b:
                I.l<java.lang.Float> r2 = r2.f21267e
                I.l<java.lang.Float> r3 = r3.f21267e
                boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                if (r2 != 0) goto L37
            L35:
                r2 = 0
                return r2
            L37:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                float r0 = r3.f21264b
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 961
                r1 = 0
                I.c<java.lang.Float, I.o> r2 = r3.f21265c
                if (r2 != 0) goto Lf
                r2 = r1
                goto L13
            Lf:
                int r2 = r2.hashCode()
            L13:
                int r0 = r0 + r2
                int r0 = r0 * 961
                java.lang.Float r2 = r3.f21266d
                if (r2 != 0) goto L1c
                r2 = r1
                goto L20
            L1c:
                int r2 = r2.hashCode()
            L20:
                int r0 = r0 + r2
                int r0 = r0 * 961
                I.l<java.lang.Float> r3 = r3.f21267e
                if (r3 != 0) goto L28
                goto L2c
            L28:
                int r1 = r3.hashCode()
            L2c:
                int r0 = r0 + r1
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Separate(defaultValue="
                r0.<init>(r1)
                float r1 = r2.f21264b
                r0.append(r1)
                java.lang.String r1 = ", animX=null, animY="
                r0.append(r1)
                I.c<java.lang.Float, I.o> r1 = r2.f21265c
                r0.append(r1)
                java.lang.String r1 = ", targetValueX=null, targetValueY="
                r0.append(r1)
                java.lang.Float r1 = r2.f21266d
                r0.append(r1)
                java.lang.String r1 = ", animSpecX=null, animSpecY="
                r0.append(r1)
                I.l<java.lang.Float> r2 = r2.f21267e
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: renamed from: Ta.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends Ta.AbstractC2377b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f21268b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final I.C1231c<java.lang.Float, I.C1255o> f21269c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f21270d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final I.A f21271e;

        public d(float r1, I.C1231c r2, float r3, I.A r4) {
                r0 = this;
                r0.<init>()
                r0.f21268b = r1
                r0.f21269c = r2
                r0.f21270d = r3
                r0.f21271e = r4
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L37
            L3:
                boolean r0 = r3 instanceof Ta.AbstractC2377b.d
                if (r0 != 0) goto L8
                goto L35
            L8:
                Ta.b$d r3 = (Ta.AbstractC2377b.d) r3
                float r0 = r3.f21268b
                float r1 = r2.f21268b
                int r0 = java.lang.Float.compare(r1, r0)
                if (r0 == 0) goto L15
                goto L35
            L15:
                I.c<java.lang.Float, I.o> r0 = r2.f21269c
                I.c<java.lang.Float, I.o> r1 = r3.f21269c
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L20
                goto L35
            L20:
                float r0 = r2.f21270d
                float r1 = r3.f21270d
                int r0 = java.lang.Float.compare(r0, r1)
                if (r0 == 0) goto L2b
                goto L35
            L2b:
                I.A r2 = r2.f21271e
                I.A r3 = r3.f21271e
                boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                if (r2 != 0) goto L37
            L35:
                r2 = 0
                return r2
            L37:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                float r0 = r3.f21268b
                int r0 = java.lang.Float.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                I.c<java.lang.Float, I.o> r2 = r3.f21269c
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                float r0 = r3.f21270d
                int r0 = F9.g.b(r0, r2, r1)
                I.A r3 = r3.f21271e
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Uniform(defaultValue="
                r0.<init>(r1)
                float r1 = r2.f21268b
                r0.append(r1)
                java.lang.String r1 = ", anim="
                r0.append(r1)
                I.c<java.lang.Float, I.o> r1 = r2.f21269c
                r0.append(r1)
                java.lang.String r1 = ", targetValue="
                r0.append(r1)
                float r1 = r2.f21270d
                r0.append(r1)
                java.lang.String r1 = ", animSpec="
                r0.append(r1)
                I.A r2 = r2.f21271e
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public AbstractC2377b() {
            r0 = this;
            r0.<init>()
            return
    }

    public final kotlin.Pair<I.InterfaceC1249l<java.lang.Float>, I.InterfaceC1249l<java.lang.Float>> a() {
            r5 = this;
            boolean r0 = r5 instanceof Ta.AbstractC2377b.C0220b
            r1 = 6
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L15
            kotlin.Pair r5 = new kotlin.Pair
            I.R0 r0 = I.C1251m.f(r3, r3, r2, r1)
            I.R0 r1 = I.C1251m.f(r3, r3, r2, r1)
            r5.<init>(r0, r1)
            return r5
        L15:
            boolean r0 = r5 instanceof Ta.AbstractC2377b.c
            if (r0 == 0) goto L2d
            kotlin.Pair r0 = new kotlin.Pair
            Ta.b$c r5 = (Ta.AbstractC2377b.c) r5
            I.R0 r4 = I.C1251m.f(r3, r3, r2, r1)
            I.l<java.lang.Float> r5 = r5.f21267e
            if (r5 != 0) goto L29
            I.R0 r5 = I.C1251m.f(r3, r3, r2, r1)
        L29:
            r0.<init>(r4, r5)
            return r0
        L2d:
            boolean r0 = r5 instanceof Ta.AbstractC2377b.d
            if (r0 == 0) goto L3b
            kotlin.Pair r0 = new kotlin.Pair
            Ta.b$d r5 = (Ta.AbstractC2377b.d) r5
            I.A r5 = r5.f21271e
            r0.<init>(r5, r5)
            return r0
        L3b:
            boolean r5 = r5 instanceof Ta.AbstractC2377b.a
            if (r5 == 0) goto L4d
            kotlin.Pair r5 = new kotlin.Pair
            I.R0 r0 = I.C1251m.f(r3, r3, r2, r1)
            I.R0 r1 = I.C1251m.f(r3, r3, r2, r1)
            r5.<init>(r0, r1)
            return r5
        L4d:
            ai.n r5 = new ai.n
            r5.<init>()
            throw r5
    }

    public final kotlin.Pair<java.lang.Float, java.lang.Float> b() {
            r4 = this;
            boolean r0 = r4 instanceof Ta.AbstractC2377b.C0220b
            if (r0 == 0) goto L16
            kotlin.Pair r0 = new kotlin.Pair
            Ta.b$b r4 = (Ta.AbstractC2377b.C0220b) r4
            float r4 = r4.f21263b
            java.lang.Float r1 = java.lang.Float.valueOf(r4)
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            r0.<init>(r1, r4)
            return r0
        L16:
            boolean r0 = r4 instanceof Ta.AbstractC2377b.c
            if (r0 == 0) goto L3a
            kotlin.Pair r0 = new kotlin.Pair
            Ta.b$c r4 = (Ta.AbstractC2377b.c) r4
            float r1 = r4.f21264b
            java.lang.Float r2 = java.lang.Float.valueOf(r1)
            I.c<java.lang.Float, I.o> r4 = r4.f21265c
            if (r4 == 0) goto L32
            java.lang.Object r4 = r4.d()
            java.lang.Number r4 = (java.lang.Number) r4
            float r1 = r4.floatValue()
        L32:
            java.lang.Float r4 = java.lang.Float.valueOf(r1)
            r0.<init>(r2, r4)
            return r0
        L3a:
            boolean r0 = r4 instanceof Ta.AbstractC2377b.d
            if (r0 == 0) goto L50
            kotlin.Pair r0 = new kotlin.Pair
            Ta.b$d r4 = (Ta.AbstractC2377b.d) r4
            I.c<java.lang.Float, I.o> r4 = r4.f21269c
            java.lang.Object r1 = r4.d()
            java.lang.Object r4 = r4.d()
            r0.<init>(r1, r4)
            return r0
        L50:
            boolean r0 = r4 instanceof Ta.AbstractC2377b.a
            if (r0 == 0) goto L82
            Ta.b$a r4 = (Ta.AbstractC2377b.a) r4
            I.c<java.lang.Float, I.o> r0 = r4.f21260c
            if (r0 == 0) goto L65
            java.lang.Object r0 = r0.d()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            goto L66
        L65:
            r0 = 0
        L66:
            kotlin.Pair r1 = new kotlin.Pair
            java.util.List<java.lang.Float> r2 = r4.f21261d
            float r3 = r4.f21259b
            float r2 = L0.a.m(r0, r2, r3)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.util.List<java.lang.Float> r4 = r4.f21262e
            float r4 = L0.a.m(r0, r4, r3)
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            r1.<init>(r2, r4)
            return r1
        L82:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
    }

    public final kotlin.Pair<java.lang.Float, java.lang.Float> c() {
            r3 = this;
            boolean r0 = r3 instanceof Ta.AbstractC2377b.C0220b
            if (r0 == 0) goto L16
            kotlin.Pair r0 = new kotlin.Pair
            Ta.b$b r3 = (Ta.AbstractC2377b.C0220b) r3
            float r3 = r3.f21263b
            java.lang.Float r1 = java.lang.Float.valueOf(r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r0.<init>(r1, r3)
            return r0
        L16:
            boolean r0 = r3 instanceof Ta.AbstractC2377b.c
            if (r0 == 0) goto L34
            kotlin.Pair r0 = new kotlin.Pair
            Ta.b$c r3 = (Ta.AbstractC2377b.c) r3
            float r1 = r3.f21264b
            java.lang.Float r2 = java.lang.Float.valueOf(r1)
            java.lang.Float r3 = r3.f21266d
            if (r3 == 0) goto L2c
            float r1 = r3.floatValue()
        L2c:
            java.lang.Float r3 = java.lang.Float.valueOf(r1)
            r0.<init>(r2, r3)
            return r0
        L34:
            boolean r0 = r3 instanceof Ta.AbstractC2377b.d
            if (r0 == 0) goto L4a
            kotlin.Pair r0 = new kotlin.Pair
            Ta.b$d r3 = (Ta.AbstractC2377b.d) r3
            float r3 = r3.f21270d
            java.lang.Float r1 = java.lang.Float.valueOf(r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r0.<init>(r1, r3)
            return r0
        L4a:
            boolean r0 = r3 instanceof Ta.AbstractC2377b.a
            if (r0 == 0) goto L62
            kotlin.Pair r0 = new kotlin.Pair
            Ta.b$a r3 = (Ta.AbstractC2377b.a) r3
            java.util.List<java.lang.Float> r1 = r3.f21261d
            java.lang.Object r1 = p042bi.v.l0(r1)
            java.util.List<java.lang.Float> r3 = r3.f21262e
            java.lang.Object r3 = p042bi.v.l0(r3)
            r0.<init>(r1, r3)
            return r0
        L62:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
    }
}
