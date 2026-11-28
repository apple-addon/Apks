package p025b1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34874b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p025b1.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34875c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34876d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f34877e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f34878f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f34879g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f34880h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final float f34881i;

        public a(float r2, float r3, float r4, boolean r5, boolean r6, float r7, float r8) {
                r1 = this;
                r0 = 3
                r1.<init>(r0)
                r1.f34875c = r2
                r1.f34876d = r3
                r1.f34877e = r4
                r1.f34878f = r5
                r1.f34879g = r6
                r1.f34880h = r7
                r1.f34881i = r8
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof b1.g.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                b1.g$a r5 = (b1.g.a) r5
                float r1 = r5.f34875c
                float r3 = r4.f34875c
                int r1 = java.lang.Float.compare(r3, r1)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.f34876d
                float r3 = r5.f34876d
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                float r1 = r4.f34877e
                float r3 = r5.f34877e
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L2d
                return r2
            L2d:
                boolean r1 = r4.f34878f
                boolean r3 = r5.f34878f
                if (r1 == r3) goto L34
                return r2
            L34:
                boolean r1 = r4.f34879g
                boolean r3 = r5.f34879g
                if (r1 == r3) goto L3b
                return r2
            L3b:
                float r1 = r4.f34880h
                float r3 = r5.f34880h
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L46
                return r2
            L46:
                float r4 = r4.f34881i
                float r5 = r5.f34881i
                int r4 = java.lang.Float.compare(r4, r5)
                if (r4 == 0) goto L51
                return r2
            L51:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                float r0 = r3.f34875c
                int r0 = java.lang.Float.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                float r2 = r3.f34876d
                int r0 = F9.g.b(r2, r0, r1)
                float r2 = r3.f34877e
                int r0 = F9.g.b(r2, r0, r1)
                boolean r2 = r3.f34878f
                int r0 = F9.j.b(r0, r1, r2)
                boolean r2 = r3.f34879g
                int r0 = F9.j.b(r0, r1, r2)
                float r2 = r3.f34880h
                int r0 = F9.g.b(r2, r0, r1)
                float r3 = r3.f34881i
                int r3 = java.lang.Float.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ArcTo(horizontalEllipseRadius="
                r0.<init>(r1)
                float r1 = r2.f34875c
                r0.append(r1)
                java.lang.String r1 = ", verticalEllipseRadius="
                r0.append(r1)
                float r1 = r2.f34876d
                r0.append(r1)
                java.lang.String r1 = ", theta="
                r0.append(r1)
                float r1 = r2.f34877e
                r0.append(r1)
                java.lang.String r1 = ", isMoreThanHalf="
                r0.append(r1)
                boolean r1 = r2.f34878f
                r0.append(r1)
                java.lang.String r1 = ", isPositiveArc="
                r0.append(r1)
                boolean r1 = r2.f34879g
                r0.append(r1)
                java.lang.String r1 = ", arcStartX="
                r0.append(r1)
                float r1 = r2.f34880h
                r0.append(r1)
                java.lang.String r1 = ", arcStartY="
                r0.append(r1)
                float r2 = r2.f34881i
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p025b1.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b1.g.b f34882c = null;

        static {
                b1.g$b r0 = new b1.g$b
                r1 = 3
                r0.<init>(r1)
                b1.g.b.f34882c = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p025b1.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34883c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34884d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f34885e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f34886f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float f34887g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f34888h;

        public c(float r2, float r3, float r4, float r5, float r6, float r7) {
                r1 = this;
                r0 = 2
                r1.<init>(r0)
                r1.f34883c = r2
                r1.f34884d = r3
                r1.f34885e = r4
                r1.f34886f = r5
                r1.f34887g = r6
                r1.f34888h = r7
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof b1.g.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                b1.g$c r5 = (b1.g.c) r5
                float r1 = r5.f34883c
                float r3 = r4.f34883c
                int r1 = java.lang.Float.compare(r3, r1)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.f34884d
                float r3 = r5.f34884d
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                float r1 = r4.f34885e
                float r3 = r5.f34885e
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L2d
                return r2
            L2d:
                float r1 = r4.f34886f
                float r3 = r5.f34886f
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L38
                return r2
            L38:
                float r1 = r4.f34887g
                float r3 = r5.f34887g
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L43
                return r2
            L43:
                float r4 = r4.f34888h
                float r5 = r5.f34888h
                int r4 = java.lang.Float.compare(r4, r5)
                if (r4 == 0) goto L4e
                return r2
            L4e:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                float r0 = r3.f34883c
                int r0 = java.lang.Float.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                float r2 = r3.f34884d
                int r0 = F9.g.b(r2, r0, r1)
                float r2 = r3.f34885e
                int r0 = F9.g.b(r2, r0, r1)
                float r2 = r3.f34886f
                int r0 = F9.g.b(r2, r0, r1)
                float r2 = r3.f34887g
                int r0 = F9.g.b(r2, r0, r1)
                float r3 = r3.f34888h
                int r3 = java.lang.Float.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "CurveTo(x1="
                r0.<init>(r1)
                float r1 = r2.f34883c
                r0.append(r1)
                java.lang.String r1 = ", y1="
                r0.append(r1)
                float r1 = r2.f34884d
                r0.append(r1)
                java.lang.String r1 = ", x2="
                r0.append(r1)
                float r1 = r2.f34885e
                r0.append(r1)
                java.lang.String r1 = ", y2="
                r0.append(r1)
                float r1 = r2.f34886f
                r0.append(r1)
                java.lang.String r1 = ", x3="
                r0.append(r1)
                float r1 = r2.f34887g
                r0.append(r1)
                java.lang.String r1 = ", y3="
                r0.append(r1)
                float r2 = r2.f34888h
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p025b1.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34889c;

        public d(float r2) {
                r1 = this;
                r0 = 3
                r1.<init>(r0)
                r1.f34889c = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof b1.g.d
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                b1.g$d r4 = (b1.g.d) r4
                float r3 = r3.f34889c
                float r4 = r4.f34889c
                int r3 = java.lang.Float.compare(r3, r4)
                if (r3 == 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                float r0 = r0.f34889c
                int r0 = java.lang.Float.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "HorizontalTo(x="
                r0.<init>(r1)
                float r2 = r2.f34889c
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends p025b1.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34890c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34891d;

        public e(float r2, float r3) {
                r1 = this;
                r0 = 3
                r1.<init>(r0)
                r1.f34890c = r2
                r1.f34891d = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof b1.g.e
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                b1.g$e r5 = (b1.g.e) r5
                float r1 = r5.f34890c
                float r3 = r4.f34890c
                int r1 = java.lang.Float.compare(r3, r1)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r4 = r4.f34891d
                float r5 = r5.f34891d
                int r4 = java.lang.Float.compare(r4, r5)
                if (r4 == 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                float r0 = r1.f34890c
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r1.f34891d
                int r1 = java.lang.Float.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "LineTo(x="
                r0.<init>(r1)
                float r1 = r2.f34890c
                r0.append(r1)
                java.lang.String r1 = ", y="
                r0.append(r1)
                float r2 = r2.f34891d
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends p025b1.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34892c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34893d;

        public f(float r2, float r3) {
                r1 = this;
                r0 = 3
                r1.<init>(r0)
                r1.f34892c = r2
                r1.f34893d = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof b1.g.f
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                b1.g$f r5 = (b1.g.f) r5
                float r1 = r5.f34892c
                float r3 = r4.f34892c
                int r1 = java.lang.Float.compare(r3, r1)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r4 = r4.f34893d
                float r5 = r5.f34893d
                int r4 = java.lang.Float.compare(r4, r5)
                if (r4 == 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                float r0 = r1.f34892c
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r1.f34893d
                int r1 = java.lang.Float.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "MoveTo(x="
                r0.<init>(r1)
                float r1 = r2.f34892c
                r0.append(r1)
                java.lang.String r1 = ", y="
                r0.append(r1)
                float r2 = r2.f34893d
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: renamed from: b1.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0416g extends p025b1.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34894c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34895d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f34896e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f34897f;

        public C0416g(float r2, float r3, float r4, float r5) {
                r1 = this;
                r0 = 1
                r1.<init>(r0)
                r1.f34894c = r2
                r1.f34895d = r3
                r1.f34896e = r4
                r1.f34897f = r5
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof p025b1.g.C0416g
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                b1.g$g r5 = (p025b1.g.C0416g) r5
                float r1 = r5.f34894c
                float r3 = r4.f34894c
                int r1 = java.lang.Float.compare(r3, r1)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.f34895d
                float r3 = r5.f34895d
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                float r1 = r4.f34896e
                float r3 = r5.f34896e
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L2d
                return r2
            L2d:
                float r4 = r4.f34897f
                float r5 = r5.f34897f
                int r4 = java.lang.Float.compare(r4, r5)
                if (r4 == 0) goto L38
                return r2
            L38:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                float r0 = r3.f34894c
                int r0 = java.lang.Float.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                float r2 = r3.f34895d
                int r0 = F9.g.b(r2, r0, r1)
                float r2 = r3.f34896e
                int r0 = F9.g.b(r2, r0, r1)
                float r3 = r3.f34897f
                int r3 = java.lang.Float.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "QuadTo(x1="
                r0.<init>(r1)
                float r1 = r2.f34894c
                r0.append(r1)
                java.lang.String r1 = ", y1="
                r0.append(r1)
                float r1 = r2.f34895d
                r0.append(r1)
                java.lang.String r1 = ", x2="
                r0.append(r1)
                float r1 = r2.f34896e
                r0.append(r1)
                java.lang.String r1 = ", y2="
                r0.append(r1)
                float r2 = r2.f34897f
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends p025b1.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34898c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34899d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f34900e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f34901f;

        public h(float r2, float r3, float r4, float r5) {
                r1 = this;
                r0 = 2
                r1.<init>(r0)
                r1.f34898c = r2
                r1.f34899d = r3
                r1.f34900e = r4
                r1.f34901f = r5
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof b1.g.h
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                b1.g$h r5 = (b1.g.h) r5
                float r1 = r5.f34898c
                float r3 = r4.f34898c
                int r1 = java.lang.Float.compare(r3, r1)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.f34899d
                float r3 = r5.f34899d
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                float r1 = r4.f34900e
                float r3 = r5.f34900e
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L2d
                return r2
            L2d:
                float r4 = r4.f34901f
                float r5 = r5.f34901f
                int r4 = java.lang.Float.compare(r4, r5)
                if (r4 == 0) goto L38
                return r2
            L38:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                float r0 = r3.f34898c
                int r0 = java.lang.Float.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                float r2 = r3.f34899d
                int r0 = F9.g.b(r2, r0, r1)
                float r2 = r3.f34900e
                int r0 = F9.g.b(r2, r0, r1)
                float r3 = r3.f34901f
                int r3 = java.lang.Float.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ReflectiveCurveTo(x1="
                r0.<init>(r1)
                float r1 = r2.f34898c
                r0.append(r1)
                java.lang.String r1 = ", y1="
                r0.append(r1)
                float r1 = r2.f34899d
                r0.append(r1)
                java.lang.String r1 = ", x2="
                r0.append(r1)
                float r1 = r2.f34900e
                r0.append(r1)
                java.lang.String r1 = ", y2="
                r0.append(r1)
                float r2 = r2.f34901f
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends p025b1.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34902c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34903d;

        public i(float r2, float r3) {
                r1 = this;
                r0 = 1
                r1.<init>(r0)
                r1.f34902c = r2
                r1.f34903d = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof b1.g.i
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                b1.g$i r5 = (b1.g.i) r5
                float r1 = r5.f34902c
                float r3 = r4.f34902c
                int r1 = java.lang.Float.compare(r3, r1)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r4 = r4.f34903d
                float r5 = r5.f34903d
                int r4 = java.lang.Float.compare(r4, r5)
                if (r4 == 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                float r0 = r1.f34902c
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r1.f34903d
                int r1 = java.lang.Float.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ReflectiveQuadTo(x="
                r0.<init>(r1)
                float r1 = r2.f34902c
                r0.append(r1)
                java.lang.String r1 = ", y="
                r0.append(r1)
                float r2 = r2.f34903d
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends p025b1.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34904c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34905d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f34906e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f34907f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f34908g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f34909h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final float f34910i;

        public j(float r2, float r3, float r4, boolean r5, boolean r6, float r7, float r8) {
                r1 = this;
                r0 = 3
                r1.<init>(r0)
                r1.f34904c = r2
                r1.f34905d = r3
                r1.f34906e = r4
                r1.f34907f = r5
                r1.f34908g = r6
                r1.f34909h = r7
                r1.f34910i = r8
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof b1.g.j
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                b1.g$j r5 = (b1.g.j) r5
                float r1 = r5.f34904c
                float r3 = r4.f34904c
                int r1 = java.lang.Float.compare(r3, r1)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.f34905d
                float r3 = r5.f34905d
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                float r1 = r4.f34906e
                float r3 = r5.f34906e
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L2d
                return r2
            L2d:
                boolean r1 = r4.f34907f
                boolean r3 = r5.f34907f
                if (r1 == r3) goto L34
                return r2
            L34:
                boolean r1 = r4.f34908g
                boolean r3 = r5.f34908g
                if (r1 == r3) goto L3b
                return r2
            L3b:
                float r1 = r4.f34909h
                float r3 = r5.f34909h
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L46
                return r2
            L46:
                float r4 = r4.f34910i
                float r5 = r5.f34910i
                int r4 = java.lang.Float.compare(r4, r5)
                if (r4 == 0) goto L51
                return r2
            L51:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                float r0 = r3.f34904c
                int r0 = java.lang.Float.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                float r2 = r3.f34905d
                int r0 = F9.g.b(r2, r0, r1)
                float r2 = r3.f34906e
                int r0 = F9.g.b(r2, r0, r1)
                boolean r2 = r3.f34907f
                int r0 = F9.j.b(r0, r1, r2)
                boolean r2 = r3.f34908g
                int r0 = F9.j.b(r0, r1, r2)
                float r2 = r3.f34909h
                int r0 = F9.g.b(r2, r0, r1)
                float r3 = r3.f34910i
                int r3 = java.lang.Float.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RelativeArcTo(horizontalEllipseRadius="
                r0.<init>(r1)
                float r1 = r2.f34904c
                r0.append(r1)
                java.lang.String r1 = ", verticalEllipseRadius="
                r0.append(r1)
                float r1 = r2.f34905d
                r0.append(r1)
                java.lang.String r1 = ", theta="
                r0.append(r1)
                float r1 = r2.f34906e
                r0.append(r1)
                java.lang.String r1 = ", isMoreThanHalf="
                r0.append(r1)
                boolean r1 = r2.f34907f
                r0.append(r1)
                java.lang.String r1 = ", isPositiveArc="
                r0.append(r1)
                boolean r1 = r2.f34908g
                r0.append(r1)
                java.lang.String r1 = ", arcStartDx="
                r0.append(r1)
                float r1 = r2.f34909h
                r0.append(r1)
                java.lang.String r1 = ", arcStartDy="
                r0.append(r1)
                float r2 = r2.f34910i
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends p025b1.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34912d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f34913e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f34914f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float f34915g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f34916h;

        public k(float r2, float r3, float r4, float r5, float r6, float r7) {
                r1 = this;
                r0 = 2
                r1.<init>(r0)
                r1.f34911c = r2
                r1.f34912d = r3
                r1.f34913e = r4
                r1.f34914f = r5
                r1.f34915g = r6
                r1.f34916h = r7
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof b1.g.k
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                b1.g$k r5 = (b1.g.k) r5
                float r1 = r5.f34911c
                float r3 = r4.f34911c
                int r1 = java.lang.Float.compare(r3, r1)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.f34912d
                float r3 = r5.f34912d
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                float r1 = r4.f34913e
                float r3 = r5.f34913e
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L2d
                return r2
            L2d:
                float r1 = r4.f34914f
                float r3 = r5.f34914f
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L38
                return r2
            L38:
                float r1 = r4.f34915g
                float r3 = r5.f34915g
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L43
                return r2
            L43:
                float r4 = r4.f34916h
                float r5 = r5.f34916h
                int r4 = java.lang.Float.compare(r4, r5)
                if (r4 == 0) goto L4e
                return r2
            L4e:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                float r0 = r3.f34911c
                int r0 = java.lang.Float.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                float r2 = r3.f34912d
                int r0 = F9.g.b(r2, r0, r1)
                float r2 = r3.f34913e
                int r0 = F9.g.b(r2, r0, r1)
                float r2 = r3.f34914f
                int r0 = F9.g.b(r2, r0, r1)
                float r2 = r3.f34915g
                int r0 = F9.g.b(r2, r0, r1)
                float r3 = r3.f34916h
                int r3 = java.lang.Float.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RelativeCurveTo(dx1="
                r0.<init>(r1)
                float r1 = r2.f34911c
                r0.append(r1)
                java.lang.String r1 = ", dy1="
                r0.append(r1)
                float r1 = r2.f34912d
                r0.append(r1)
                java.lang.String r1 = ", dx2="
                r0.append(r1)
                float r1 = r2.f34913e
                r0.append(r1)
                java.lang.String r1 = ", dy2="
                r0.append(r1)
                float r1 = r2.f34914f
                r0.append(r1)
                java.lang.String r1 = ", dx3="
                r0.append(r1)
                float r1 = r2.f34915g
                r0.append(r1)
                java.lang.String r1 = ", dy3="
                r0.append(r1)
                float r2 = r2.f34916h
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends p025b1.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34917c;

        public l(float r2) {
                r1 = this;
                r0 = 3
                r1.<init>(r0)
                r1.f34917c = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof b1.g.l
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                b1.g$l r4 = (b1.g.l) r4
                float r3 = r3.f34917c
                float r4 = r4.f34917c
                int r3 = java.lang.Float.compare(r3, r4)
                if (r3 == 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                float r0 = r0.f34917c
                int r0 = java.lang.Float.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RelativeHorizontalTo(dx="
                r0.<init>(r1)
                float r2 = r2.f34917c
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends p025b1.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34918c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34919d;

        public m(float r2, float r3) {
                r1 = this;
                r0 = 3
                r1.<init>(r0)
                r1.f34918c = r2
                r1.f34919d = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof b1.g.m
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                b1.g$m r5 = (b1.g.m) r5
                float r1 = r5.f34918c
                float r3 = r4.f34918c
                int r1 = java.lang.Float.compare(r3, r1)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r4 = r4.f34919d
                float r5 = r5.f34919d
                int r4 = java.lang.Float.compare(r4, r5)
                if (r4 == 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                float r0 = r1.f34918c
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r1.f34919d
                int r1 = java.lang.Float.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RelativeLineTo(dx="
                r0.<init>(r1)
                float r1 = r2.f34918c
                r0.append(r1)
                java.lang.String r1 = ", dy="
                r0.append(r1)
                float r2 = r2.f34919d
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends p025b1.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34920c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34921d;

        public n(float r2, float r3) {
                r1 = this;
                r0 = 3
                r1.<init>(r0)
                r1.f34920c = r2
                r1.f34921d = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof b1.g.n
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                b1.g$n r5 = (b1.g.n) r5
                float r1 = r5.f34920c
                float r3 = r4.f34920c
                int r1 = java.lang.Float.compare(r3, r1)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r4 = r4.f34921d
                float r5 = r5.f34921d
                int r4 = java.lang.Float.compare(r4, r5)
                if (r4 == 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                float r0 = r1.f34920c
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r1.f34921d
                int r1 = java.lang.Float.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RelativeMoveTo(dx="
                r0.<init>(r1)
                float r1 = r2.f34920c
                r0.append(r1)
                java.lang.String r1 = ", dy="
                r0.append(r1)
                float r2 = r2.f34921d
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends p025b1.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34922c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34923d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f34924e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f34925f;

        public o(float r2, float r3, float r4, float r5) {
                r1 = this;
                r0 = 1
                r1.<init>(r0)
                r1.f34922c = r2
                r1.f34923d = r3
                r1.f34924e = r4
                r1.f34925f = r5
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof b1.g.o
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                b1.g$o r5 = (b1.g.o) r5
                float r1 = r5.f34922c
                float r3 = r4.f34922c
                int r1 = java.lang.Float.compare(r3, r1)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.f34923d
                float r3 = r5.f34923d
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                float r1 = r4.f34924e
                float r3 = r5.f34924e
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L2d
                return r2
            L2d:
                float r4 = r4.f34925f
                float r5 = r5.f34925f
                int r4 = java.lang.Float.compare(r4, r5)
                if (r4 == 0) goto L38
                return r2
            L38:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                float r0 = r3.f34922c
                int r0 = java.lang.Float.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                float r2 = r3.f34923d
                int r0 = F9.g.b(r2, r0, r1)
                float r2 = r3.f34924e
                int r0 = F9.g.b(r2, r0, r1)
                float r3 = r3.f34925f
                int r3 = java.lang.Float.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RelativeQuadTo(dx1="
                r0.<init>(r1)
                float r1 = r2.f34922c
                r0.append(r1)
                java.lang.String r1 = ", dy1="
                r0.append(r1)
                float r1 = r2.f34923d
                r0.append(r1)
                java.lang.String r1 = ", dx2="
                r0.append(r1)
                float r1 = r2.f34924e
                r0.append(r1)
                java.lang.String r1 = ", dy2="
                r0.append(r1)
                float r2 = r2.f34925f
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends p025b1.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34927d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f34928e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f34929f;

        public p(float r2, float r3, float r4, float r5) {
                r1 = this;
                r0 = 2
                r1.<init>(r0)
                r1.f34926c = r2
                r1.f34927d = r3
                r1.f34928e = r4
                r1.f34929f = r5
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof b1.g.p
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                b1.g$p r5 = (b1.g.p) r5
                float r1 = r5.f34926c
                float r3 = r4.f34926c
                int r1 = java.lang.Float.compare(r3, r1)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r4.f34927d
                float r3 = r5.f34927d
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                float r1 = r4.f34928e
                float r3 = r5.f34928e
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L2d
                return r2
            L2d:
                float r4 = r4.f34929f
                float r5 = r5.f34929f
                int r4 = java.lang.Float.compare(r4, r5)
                if (r4 == 0) goto L38
                return r2
            L38:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                float r0 = r3.f34926c
                int r0 = java.lang.Float.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                float r2 = r3.f34927d
                int r0 = F9.g.b(r2, r0, r1)
                float r2 = r3.f34928e
                int r0 = F9.g.b(r2, r0, r1)
                float r3 = r3.f34929f
                int r3 = java.lang.Float.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RelativeReflectiveCurveTo(dx1="
                r0.<init>(r1)
                float r1 = r2.f34926c
                r0.append(r1)
                java.lang.String r1 = ", dy1="
                r0.append(r1)
                float r1 = r2.f34927d
                r0.append(r1)
                java.lang.String r1 = ", dx2="
                r0.append(r1)
                float r1 = r2.f34928e
                r0.append(r1)
                java.lang.String r1 = ", dy2="
                r0.append(r1)
                float r2 = r2.f34929f
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends p025b1.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34930c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34931d;

        public q(float r2, float r3) {
                r1 = this;
                r0 = 1
                r1.<init>(r0)
                r1.f34930c = r2
                r1.f34931d = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof b1.g.q
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                b1.g$q r5 = (b1.g.q) r5
                float r1 = r5.f34930c
                float r3 = r4.f34930c
                int r1 = java.lang.Float.compare(r3, r1)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r4 = r4.f34931d
                float r5 = r5.f34931d
                int r4 = java.lang.Float.compare(r4, r5)
                if (r4 == 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                float r0 = r1.f34930c
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                float r1 = r1.f34931d
                int r1 = java.lang.Float.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RelativeReflectiveQuadTo(dx="
                r0.<init>(r1)
                float r1 = r2.f34930c
                r0.append(r1)
                java.lang.String r1 = ", dy="
                r0.append(r1)
                float r2 = r2.f34931d
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends p025b1.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34932c;

        public r(float r2) {
                r1 = this;
                r0 = 3
                r1.<init>(r0)
                r1.f34932c = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof b1.g.r
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                b1.g$r r4 = (b1.g.r) r4
                float r3 = r3.f34932c
                float r4 = r4.f34932c
                int r3 = java.lang.Float.compare(r3, r4)
                if (r3 == 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                float r0 = r0.f34932c
                int r0 = java.lang.Float.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "RelativeVerticalTo(dy="
                r0.<init>(r1)
                float r2 = r2.f34932c
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends p025b1.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34933c;

        public s(float r2) {
                r1 = this;
                r0 = 3
                r1.<init>(r0)
                r1.f34933c = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof b1.g.s
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                b1.g$s r4 = (b1.g.s) r4
                float r3 = r3.f34933c
                float r4 = r4.f34933c
                int r3 = java.lang.Float.compare(r3, r4)
                if (r3 == 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                float r0 = r0.f34933c
                int r0 = java.lang.Float.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "VerticalTo(y="
                r0.<init>(r1)
                float r2 = r2.f34933c
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    public g(int r4) {
            r3 = this;
            r0 = r4 & 1
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            r4 = r4 & 2
            if (r4 == 0) goto Le
            r1 = r2
        Le:
            r3.<init>()
            r3.f34873a = r0
            r3.f34874b = r1
            return
    }
}
