package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface B5 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Sb.B5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p507z1.X f19362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p507z1.X f19363b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f19364c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f19365d;

        public a(p507z1.X r1, p507z1.X r2, int r3, int r4) {
                r0 = this;
                r0.<init>()
                r0.f19362a = r1
                r0.f19363b = r2
                r0.f19364c = r3
                r0.f19365d = r4
                return
        }

        @Override // Sb.B5
        public final boolean a() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // Sb.B5
        public final p507z1.X b() {
                r0 = this;
                z1.X r0 = r0.f19363b
                return r0
        }

        @Override // Sb.B5
        public final p507z1.X c() {
                r0 = this;
                z1.X r0 = r0.f19362a
                return r0
        }

        @Override // Sb.B5
        public final int d() {
                r0 = this;
                int r0 = r0.f19365d
                return r0
        }

        @Override // Sb.B5
        public final int e() {
                r0 = this;
                int r0 = r0.f19364c
                return r0
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof Sb.B5.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                Sb.B5$a r5 = (Sb.B5.a) r5
                z1.X r1 = r5.f19362a
                z1.X r3 = r4.f19362a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                z1.X r1 = r4.f19363b
                z1.X r3 = r5.f19363b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                int r1 = r4.f19364c
                int r3 = r5.f19364c
                if (r1 == r3) goto L29
                return r2
            L29:
                int r4 = r4.f19365d
                int r5 = r5.f19365d
                if (r4 == r5) goto L30
                return r2
            L30:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                z1.X r0 = r3.f19362a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                z1.X r2 = r3.f19363b
                int r0 = J3.C.c(r0, r1, r2)
                int r2 = r3.f19364c
                int r0 = I.W.a(r2, r0, r1)
                int r3 = r3.f19365d
                int r3 = java.lang.Integer.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Compact(titleStyle="
                r0.<init>(r1)
                z1.X r1 = r2.f19362a
                r0.append(r1)
                java.lang.String r1 = ", subtitleStyle="
                r0.append(r1)
                z1.X r1 = r2.f19363b
                r0.append(r1)
                java.lang.String r1 = ", titleMaxLines="
                r0.append(r1)
                int r1 = r2.f19364c
                r0.append(r1)
                java.lang.String r1 = ", subtitleMaxLines="
                r0.append(r1)
                int r2 = r2.f19365d
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        static {
                return
        }

        public static Sb.B5.a a(p506z0.InterfaceC6988n r4, int r5) {
                r5 = 1166908338(0x458d9bb2, float:4531.462)
                r4.P(r5)
                z0.E1 r5 = Rb.n.f17010e
                java.lang.Object r0 = r4.y(r5)
                bc.g r0 = (p036bc.g) r0
                g8.a r0 = r0.f35713q
                z1.X r0 = r0.d(r4)
                java.lang.Object r5 = r4.y(r5)
                bc.g r5 = (p036bc.g) r5
                g8.a r5 = r5.w
                z1.X r5 = r5.d(r4)
                r1 = 343757927(0x147d5467, float:1.2789881E-26)
                r4.P(r1)
                boolean r1 = com.apple.android.music.utils.ExtensionsKt.n(r4)
                if (r1 == 0) goto L2e
                r1 = 2
                goto L2f
            L2e:
                r1 = 1
            L2f:
                r4.J()
                r2 = 1930539153(0x7311b091, float:1.1542728E31)
                r4.P(r2)
                boolean r2 = r4.O(r0)
                boolean r3 = r4.O(r5)
                r2 = r2 | r3
                boolean r3 = r4.e(r1)
                r2 = r2 | r3
                java.lang.Object r3 = r4.A()
                if (r2 != 0) goto L50
                z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
                if (r3 != r2) goto L58
            L50:
                Sb.B5$a r3 = new Sb.B5$a
                r3.<init>(r0, r5, r1, r1)
                r4.t(r3)
            L58:
                Sb.B5$a r3 = (Sb.B5.a) r3
                r4.J()
                r4.J()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Sb.B5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p507z1.X f19366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p507z1.X f19367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f19368c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f19369d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f19370e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f19371f;

        public c(p507z1.X r1, p507z1.X r2, int r3, int r4, boolean r5, float r6) {
                r0 = this;
                r0.<init>()
                r0.f19366a = r1
                r0.f19367b = r2
                r0.f19368c = r3
                r0.f19369d = r4
                r0.f19370e = r5
                r0.f19371f = r6
                return
        }

        @Override // Sb.B5
        public final boolean a() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // Sb.B5
        public final p507z1.X b() {
                r0 = this;
                z1.X r0 = r0.f19367b
                return r0
        }

        @Override // Sb.B5
        public final p507z1.X c() {
                r0 = this;
                z1.X r0 = r0.f19366a
                return r0
        }

        @Override // Sb.B5
        public final int d() {
                r0 = this;
                int r0 = r0.f19369d
                return r0
        }

        @Override // Sb.B5
        public final int e() {
                r0 = this;
                int r0 = r0.f19368c
                return r0
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L41
            L3:
                boolean r0 = r3 instanceof Sb.B5.c
                if (r0 != 0) goto L8
                goto L3f
            L8:
                Sb.B5$c r3 = (Sb.B5.c) r3
                z1.X r0 = r3.f19366a
                z1.X r1 = r2.f19366a
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L15
                goto L3f
            L15:
                z1.X r0 = r2.f19367b
                z1.X r1 = r3.f19367b
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L20
                goto L3f
            L20:
                int r0 = r2.f19368c
                int r1 = r3.f19368c
                if (r0 == r1) goto L27
                goto L3f
            L27:
                int r0 = r2.f19369d
                int r1 = r3.f19369d
                if (r0 == r1) goto L2e
                goto L3f
            L2e:
                boolean r0 = r2.f19370e
                boolean r1 = r3.f19370e
                if (r0 == r1) goto L35
                goto L3f
            L35:
                float r2 = r2.f19371f
                float r3 = r3.f19371f
                boolean r2 = O1.f.e(r2, r3)
                if (r2 != 0) goto L41
            L3f:
                r2 = 0
                return r2
            L41:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                z1.X r0 = r3.f19366a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                z1.X r2 = r3.f19367b
                int r0 = J3.C.c(r0, r1, r2)
                int r2 = r3.f19368c
                int r0 = I.W.a(r2, r0, r1)
                int r2 = r3.f19369d
                int r0 = I.W.a(r2, r0, r1)
                boolean r2 = r3.f19370e
                int r0 = F9.j.b(r0, r1, r2)
                float r3 = r3.f19371f
                int r3 = java.lang.Float.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r3 = this;
                float r0 = r3.f19371f
                java.lang.String r0 = O1.f.g(r0)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Wide(titleStyle="
                r1.<init>(r2)
                z1.X r2 = r3.f19366a
                r1.append(r2)
                java.lang.String r2 = ", subtitleStyle="
                r1.append(r2)
                z1.X r2 = r3.f19367b
                r1.append(r2)
                java.lang.String r2 = ", titleMaxLines="
                r1.append(r2)
                int r2 = r3.f19368c
                r1.append(r2)
                java.lang.String r2 = ", subtitleMaxLines="
                r1.append(r2)
                int r2 = r3.f19369d
                r1.append(r2)
                java.lang.String r2 = ", showAlbum="
                r1.append(r2)
                boolean r3 = r3.f19370e
                r1.append(r3)
                java.lang.String r3 = ", rowWidth="
                r1.append(r3)
                r1.append(r0)
                java.lang.String r3 = ")"
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                return r3
        }
    }

    boolean a();

    p507z1.X b();

    p507z1.X c();

    int d();

    int e();
}
