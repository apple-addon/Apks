package U3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends U3.t implements androidx.media3.exoplayer.k.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Uf.j0<java.lang.Integer> f21931k = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f21932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.content.Context f21933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final U3.a.b f21934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public U3.n.d f21935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.Thread f21936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public W3.j f21937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p509z3.C7043f f21938i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.lang.Boolean f21939j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends U3.n.g<U3.n.a> implements java.lang.Comparable<U3.n.a> {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public final boolean f21940H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public final boolean f21941L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public final int f21942M;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public final int f21943Q;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public final boolean f21944T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public final int f21945U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public final int f21946V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public final int f21947W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public final int f21948X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public final boolean f21949Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public final boolean f21950Z;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public final boolean f21951a0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f21952e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f21953f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final java.lang.String f21954g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final U3.n.d f21955h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f21956j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f21957k;
        public final int l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final int f21958x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final int f21959y;

        public a(int r8, p509z3.N r9, int r10, U3.n.d r11, int r12, boolean r13, U3.e r14, int r15) {
                r7 = this;
                r15 = 64
                r0 = 2
                r1 = -1
                r2 = 0
                r3 = 1
                r7.<init>(r8, r9, r10)
                r7.f21955h = r11
                boolean r8 = r11.f21992z0
                if (r8 == 0) goto L12
                r8 = 24
                goto L14
            L12:
                r8 = 16
            L14:
                r7.f21940H = r2
                z3.r r9 = r7.f22017d
                java.lang.String r9 = r9.f86905d
                java.lang.String r9 = U3.n.p(r9)
                r7.f21954g = r9
                boolean r9 = androidx.media3.exoplayer.k.c(r12, r2)
                r7.f21956j = r9
                r9 = r2
            L27:
                Uf.l0 r10 = r11.f86622q
                int r4 = r10.f22822d
                r5 = 2147483647(0x7fffffff, float:NaN)
                if (r9 >= r4) goto L41
                z3.r r4 = r7.f22017d
                java.lang.Object r10 = r10.get(r9)
                java.lang.String r10 = (java.lang.String) r10
                int r10 = U3.n.n(r4, r10, r2)
                if (r10 <= 0) goto L3f
                goto L43
            L3f:
                int r9 = r9 + r3
                goto L27
            L41:
                r10 = r2
                r9 = r5
            L43:
                r7.l = r9
                r7.f21957k = r10
                z3.r r9 = r7.f22017d
                int r9 = r9.f86907f
                int r10 = r11.f86624s
                if (r9 == 0) goto L53
                if (r9 != r10) goto L53
                r9 = r5
                goto L58
            L53:
                r9 = r9 & r10
                int r9 = java.lang.Integer.bitCount(r9)
            L58:
                r7.f21958x = r9
                z3.r r9 = r7.f22017d
                Uf.l0 r10 = r11.f86623r
                int r9 = U3.n.h(r9, r10)
                r7.f21959y = r9
                z3.r r9 = r7.f22017d
                int r10 = r9.f86907f
                if (r10 == 0) goto L70
                r10 = r10 & r3
                if (r10 == 0) goto L6e
                goto L70
            L6e:
                r10 = r2
                goto L71
            L70:
                r10 = r3
            L71:
                r7.f21941L = r10
                int r10 = r9.f86906e
                r10 = r10 & r3
                if (r10 == 0) goto L7a
                r10 = r3
                goto L7b
            L7a:
                r10 = r2
            L7b:
                r7.f21944T = r10
                java.lang.String r10 = r9.f86915o
                if (r10 != 0) goto L82
                goto Lae
            L82:
                int r4 = r10.hashCode()
                switch(r4) {
                    case -2123537834: goto La1;
                    case 187078297: goto L96;
                    case 1504698186: goto L8b;
                    default: goto L89;
                }
            L89:
                r10 = r1
                goto Lab
            L8b:
                java.lang.String r4 = "audio/iamf"
                boolean r10 = r10.equals(r4)
                if (r10 != 0) goto L94
                goto L89
            L94:
                r10 = r0
                goto Lab
            L96:
                java.lang.String r4 = "audio/ac4"
                boolean r10 = r10.equals(r4)
                if (r10 != 0) goto L9f
                goto L89
            L9f:
                r10 = r3
                goto Lab
            La1:
                java.lang.String r4 = "audio/eac3-joc"
                boolean r10 = r10.equals(r4)
                if (r10 != 0) goto Laa
                goto L89
            Laa:
                r10 = r2
            Lab:
                switch(r10) {
                    case 0: goto Lb0;
                    case 1: goto Lb0;
                    case 2: goto Lb0;
                    default: goto Lae;
                }
            Lae:
                r10 = r2
                goto Lb1
            Lb0:
                r10 = r3
            Lb1:
                r7.f21951a0 = r10
                int r10 = r9.f86885G
                r7.f21945U = r10
                int r4 = r9.f86886H
                r7.f21946V = r4
                int r4 = r9.f86911j
                r7.f21947W = r4
                if (r4 == r1) goto Lc5
                int r6 = r11.f86626u
                if (r4 > r6) goto Ld3
            Lc5:
                if (r10 == r1) goto Lcb
                int r4 = r11.f86625t
                if (r10 > r4) goto Ld3
            Lcb:
                boolean r9 = r14.apply(r9)
                if (r9 == 0) goto Ld3
                r9 = r3
                goto Ld4
            Ld3:
                r9 = r2
            Ld4:
                r7.f21953f = r9
                android.content.res.Resources r9 = android.content.res.Resources.getSystem()
                android.content.res.Configuration r9 = r9.getConfiguration()
                android.os.LocaleList r9 = r9.getLocales()
                java.lang.String r9 = r9.toLanguageTags()
                java.lang.String r10 = ","
                java.lang.String[] r9 = r9.split(r10, r1)
                r10 = r2
            Led:
                int r14 = r9.length
                if (r10 >= r14) goto Lfa
                r14 = r9[r10]
                java.lang.String r14 = C3.d0.O(r14)
                r9[r10] = r14
                int r10 = r10 + r3
                goto Led
            Lfa:
                r10 = r2
            Lfb:
                int r14 = r9.length
                if (r10 >= r14) goto L10b
                z3.r r14 = r7.f22017d
                r4 = r9[r10]
                int r14 = U3.n.n(r14, r4, r2)
                if (r14 <= 0) goto L109
                goto L10d
            L109:
                int r10 = r10 + r3
                goto Lfb
            L10b:
                r14 = r2
                r10 = r5
            L10d:
                r7.f21942M = r10
                r7.f21943Q = r14
                r9 = r2
            L112:
                Uf.l0 r10 = r11.f86627v
                int r14 = r10.f22822d
                if (r9 >= r14) goto L12c
                z3.r r14 = r7.f22017d
                java.lang.String r14 = r14.f86915o
                if (r14 == 0) goto L12a
                java.lang.Object r10 = r10.get(r9)
                boolean r10 = r14.equals(r10)
                if (r10 == 0) goto L12a
                r5 = r9
                goto L12c
            L12a:
                int r9 = r9 + r3
                goto L112
            L12c:
                r7.f21948X = r5
                r9 = r12 & 384(0x180, float:5.38E-43)
                r10 = 128(0x80, float:1.8E-43)
                if (r9 != r10) goto L136
                r9 = r3
                goto L137
            L136:
                r9 = r2
            L137:
                r7.f21949Y = r9
                r9 = r12 & 64
                if (r9 != r15) goto L13f
                r9 = r3
                goto L140
            L13f:
                r9 = r2
            L140:
                r7.f21950Z = r9
                int r9 = r11.f86621p
                r9 = r9 & 16384(0x4000, float:2.2959E-41)
                if (r9 == 0) goto L14a
            L148:
                r0 = r2
                goto L190
            L14a:
                U3.n$d r9 = r7.f21955h
                boolean r10 = r9.f21985B0
                boolean r10 = androidx.media3.exoplayer.k.c(r12, r10)
                if (r10 != 0) goto L155
                goto L148
            L155:
                boolean r10 = r7.f21953f
                if (r10 != 0) goto L15e
                boolean r11 = r9.f21991y0
                if (r11 != 0) goto L15e
                goto L148
            L15e:
                z3.P$a r11 = r9.w
                int r14 = r11.f86635a
                z3.r r15 = r7.f22017d
                if (r14 != r0) goto L16d
                boolean r14 = U3.n.q(r9, r12, r15)
                if (r14 != 0) goto L16d
                goto L148
            L16d:
                boolean r14 = androidx.media3.exoplayer.k.c(r12, r2)
                if (r14 == 0) goto L18f
                if (r10 == 0) goto L18f
                int r10 = r15.f86911j
                if (r10 == r1) goto L18f
                boolean r10 = r9.f86604G
                if (r10 != 0) goto L18f
                boolean r10 = r9.f86603F
                if (r10 != 0) goto L18f
                boolean r9 = r9.f21986C0
                if (r9 != 0) goto L187
                if (r13 != 0) goto L18f
            L187:
                int r9 = r11.f86635a
                if (r9 == r0) goto L18f
                r8 = r8 & r12
                if (r8 == 0) goto L18f
                goto L190
            L18f:
                r0 = r3
            L190:
                r7.f21952e = r0
                return
        }

        @Override // U3.n.g
        public final int a() {
                r0 = this;
                int r0 = r0.f21952e
                return r0
        }

        @Override // java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(U3.n.a r1) {
                r0 = this;
                U3.n$a r1 = (U3.n.a) r1
                int r0 = r0.g(r1)
                return r0
        }

        @Override // U3.n.g
        public final boolean e(U3.n.g r6) {
                r5 = this;
                U3.n$a r6 = (U3.n.a) r6
                U3.n$d r0 = r5.f21955h
                r0.getClass()
                z3.r r0 = r5.f22017d
                int r1 = r0.f86885G
                r2 = -1
                if (r1 == r2) goto L3a
                z3.r r3 = r6.f22017d
                int r4 = r3.f86885G
                if (r1 != r4) goto L3a
                boolean r1 = r5.f21940H
                if (r1 != 0) goto L24
                java.lang.String r1 = r0.f86915o
                if (r1 == 0) goto L3a
                java.lang.String r4 = r3.f86915o
                boolean r1 = android.text.TextUtils.equals(r1, r4)
                if (r1 == 0) goto L3a
            L24:
                int r0 = r0.f86886H
                if (r0 == r2) goto L3a
                int r1 = r3.f86886H
                if (r0 != r1) goto L3a
                boolean r0 = r6.f21949Y
                boolean r1 = r5.f21949Y
                if (r1 != r0) goto L3a
                boolean r5 = r5.f21950Z
                boolean r6 = r6.f21950Z
                if (r5 != r6) goto L3a
                r5 = 1
                return r5
            L3a:
                r5 = 0
                return r5
        }

        public final int g(U3.n.a r8) {
                r7 = this;
                boolean r0 = r7.f21956j
                boolean r1 = r7.f21953f
                if (r1 == 0) goto Lb
                if (r0 == 0) goto Lb
                Uf.j0<java.lang.Integer> r2 = U3.n.f21931k
                goto L11
            Lb:
                Uf.j0<java.lang.Integer> r2 = U3.n.f21931k
                Uf.j0 r2 = r2.a()
            L11:
                Uf.v$a r3 = Uf.AbstractC2495v.f22895a
                boolean r4 = r8.f21956j
                Uf.v r0 = r3.c(r0, r4)
                int r3 = r7.l
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                int r4 = r8.l
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                Uf.h0 r5 = Uf.h0.f22792a
                r5.getClass()
                Uf.p0 r5 = Uf.p0.f22856a
                Uf.v r0 = r0.b(r3, r4, r5)
                int r3 = r7.f21957k
                int r4 = r8.f21957k
                Uf.v r0 = r0.a(r3, r4)
                int r3 = r7.f21958x
                int r4 = r8.f21958x
                Uf.v r0 = r0.a(r3, r4)
                int r3 = r7.f21959y
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                int r4 = r8.f21959y
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                Uf.v r0 = r0.b(r3, r4, r5)
                boolean r3 = r7.f21944T
                boolean r4 = r8.f21944T
                Uf.v r0 = r0.c(r3, r4)
                boolean r3 = r7.f21941L
                boolean r4 = r8.f21941L
                Uf.v r0 = r0.c(r3, r4)
                int r3 = r7.f21942M
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                int r4 = r8.f21942M
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                Uf.v r0 = r0.b(r3, r4, r5)
                int r3 = r7.f21943Q
                int r4 = r8.f21943Q
                Uf.v r0 = r0.a(r3, r4)
                boolean r3 = r8.f21953f
                Uf.v r0 = r0.c(r1, r3)
                int r1 = r7.f21948X
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r3 = r8.f21948X
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                Uf.v r0 = r0.b(r1, r3, r5)
                U3.n$d r1 = r7.f21955h
                boolean r1 = r1.f86603F
                int r3 = r7.f21947W
                int r4 = r8.f21947W
                if (r1 == 0) goto Laa
                java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
                java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
                Uf.j0<java.lang.Integer> r6 = U3.n.f21931k
                Uf.j0 r6 = r6.a()
                Uf.v r0 = r0.b(r1, r5, r6)
            Laa:
                boolean r1 = r7.f21949Y
                boolean r5 = r8.f21949Y
                Uf.v r0 = r0.c(r1, r5)
                boolean r1 = r7.f21950Z
                boolean r5 = r8.f21950Z
                Uf.v r0 = r0.c(r1, r5)
                boolean r1 = r7.f21951a0
                boolean r5 = r8.f21951a0
                Uf.v r0 = r0.c(r1, r5)
                int r1 = r7.f21945U
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r5 = r8.f21945U
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                Uf.v r0 = r0.b(r1, r5, r2)
                int r1 = r7.f21946V
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r5 = r8.f21946V
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                Uf.v r0 = r0.b(r1, r5, r2)
                java.lang.String r7 = r7.f21954g
                java.lang.String r8 = r8.f21954g
                boolean r7 = java.util.Objects.equals(r7, r8)
                if (r7 == 0) goto Lf8
                java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
                Uf.v r0 = r0.b(r7, r8, r2)
            Lf8:
                int r7 = r0.e()
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends U3.n.g<U3.n.b> implements java.lang.Comparable<U3.n.b> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f21960e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f21961f;

        public b(int r1, p509z3.N r2, int r3, U3.n.d r4, int r5) {
                r0 = this;
                r0.<init>(r1, r2, r3)
                boolean r1 = r4.f21985B0
                boolean r1 = androidx.media3.exoplayer.k.c(r5, r1)
                r0.f21960e = r1
                z3.r r1 = r0.f22017d
                int r2 = r1.f86922v
                r3 = -1
                if (r2 == r3) goto L19
                int r1 = r1.w
                if (r1 != r3) goto L17
                goto L19
            L17:
                int r3 = r2 * r1
            L19:
                r0.f21961f = r3
                return
        }

        @Override // U3.n.g
        public final int a() {
                r0 = this;
                int r0 = r0.f21960e
                return r0
        }

        @Override // java.lang.Comparable
        public final int compareTo(U3.n.b r1) {
                r0 = this;
                U3.n$b r1 = (U3.n.b) r1
                int r0 = r0.f21961f
                int r1 = r1.f21961f
                int r0 = java.lang.Integer.compare(r0, r1)
                return r0
        }

        @Override // U3.n.g
        public final /* bridge */ /* synthetic */ boolean e(U3.n.g r1) {
                r0 = this;
                U3.n$b r1 = (U3.n.b) r1
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements java.lang.Comparable<U3.n.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f21962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f21963b;

        public c(p509z3.r r3, int r4) {
                r2 = this;
                r2.<init>()
                int r3 = r3.f86906e
                r0 = 1
                r3 = r3 & r0
                r1 = 0
                if (r3 == 0) goto Lb
                goto Lc
            Lb:
                r0 = r1
            Lc:
                r2.f21962a = r0
                boolean r3 = androidx.media3.exoplayer.k.c(r4, r1)
                r2.f21963b = r3
                return
        }

        @Override // java.lang.Comparable
        public final int compareTo(U3.n.c r4) {
                r3 = this;
                U3.n$c r4 = (U3.n.c) r4
                Uf.v$a r0 = Uf.AbstractC2495v.f22895a
                boolean r1 = r4.f21963b
                boolean r2 = r3.f21963b
                Uf.v r0 = r0.c(r2, r1)
                boolean r3 = r3.f21962a
                boolean r4 = r4.f21962a
                Uf.v r3 = r0.c(r3, r4)
                int r3 = r3.e()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p509z3.P {

        /* JADX INFO: renamed from: F0, reason: collision with root package name */
        public static final U3.n.d f21964F0 = null;

        /* JADX INFO: renamed from: G0, reason: collision with root package name */
        public static final java.lang.String f21965G0 = null;

        /* JADX INFO: renamed from: H0, reason: collision with root package name */
        public static final java.lang.String f21966H0 = null;

        /* JADX INFO: renamed from: I0, reason: collision with root package name */
        public static final java.lang.String f21967I0 = null;

        /* JADX INFO: renamed from: J0, reason: collision with root package name */
        public static final java.lang.String f21968J0 = null;

        /* JADX INFO: renamed from: K0, reason: collision with root package name */
        public static final java.lang.String f21969K0 = null;

        /* JADX INFO: renamed from: L0, reason: collision with root package name */
        public static final java.lang.String f21970L0 = null;

        /* JADX INFO: renamed from: M0, reason: collision with root package name */
        public static final java.lang.String f21971M0 = null;

        /* JADX INFO: renamed from: N0, reason: collision with root package name */
        public static final java.lang.String f21972N0 = null;

        /* JADX INFO: renamed from: O0, reason: collision with root package name */
        public static final java.lang.String f21973O0 = null;

        /* JADX INFO: renamed from: P0, reason: collision with root package name */
        public static final java.lang.String f21974P0 = null;

        /* JADX INFO: renamed from: Q0, reason: collision with root package name */
        public static final java.lang.String f21975Q0 = null;

        /* JADX INFO: renamed from: R0, reason: collision with root package name */
        public static final java.lang.String f21976R0 = null;

        /* JADX INFO: renamed from: S0, reason: collision with root package name */
        public static final java.lang.String f21977S0 = null;

        /* JADX INFO: renamed from: T0, reason: collision with root package name */
        public static final java.lang.String f21978T0 = null;

        /* JADX INFO: renamed from: U0, reason: collision with root package name */
        public static final java.lang.String f21979U0 = null;

        /* JADX INFO: renamed from: V0, reason: collision with root package name */
        public static final java.lang.String f21980V0 = null;

        /* JADX INFO: renamed from: W0, reason: collision with root package name */
        public static final java.lang.String f21981W0 = null;

        /* JADX INFO: renamed from: X0, reason: collision with root package name */
        public static final java.lang.String f21982X0 = null;

        /* JADX INFO: renamed from: Y0, reason: collision with root package name */
        public static final java.lang.String f21983Y0 = null;

        /* JADX INFO: renamed from: A0, reason: collision with root package name */
        public final boolean f21984A0;

        /* JADX INFO: renamed from: B0, reason: collision with root package name */
        public final boolean f21985B0;

        /* JADX INFO: renamed from: C0, reason: collision with root package name */
        public final boolean f21986C0;

        /* JADX INFO: renamed from: D0, reason: collision with root package name */
        public final android.util.SparseArray<java.util.Map<R3.T, U3.n.e>> f21987D0;

        /* JADX INFO: renamed from: E0, reason: collision with root package name */
        public final android.util.SparseBooleanArray f21988E0;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public final boolean f21989w0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        public final boolean f21990x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        public final boolean f21991y0;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        public final boolean f21992z0;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends z3.P.b {

            /* JADX INFO: renamed from: J, reason: collision with root package name */
            public final boolean f21993J;

            /* JADX INFO: renamed from: K, reason: collision with root package name */
            public final boolean f21994K;

            /* JADX INFO: renamed from: L, reason: collision with root package name */
            public final boolean f21995L;

            /* JADX INFO: renamed from: M, reason: collision with root package name */
            public final boolean f21996M;

            /* JADX INFO: renamed from: N, reason: collision with root package name */
            public final boolean f21997N;

            /* JADX INFO: renamed from: O, reason: collision with root package name */
            public final boolean f21998O;

            /* JADX INFO: renamed from: P, reason: collision with root package name */
            public final boolean f21999P;

            /* JADX INFO: renamed from: Q, reason: collision with root package name */
            public final android.util.SparseArray<java.util.Map<R3.T, U3.n.e>> f22000Q;

            /* JADX INFO: renamed from: R, reason: collision with root package name */
            public final android.util.SparseBooleanArray f22001R;

            public a() {
                    r1 = this;
                    r1.<init>()
                    android.util.SparseArray r0 = new android.util.SparseArray
                    r0.<init>()
                    r1.f22000Q = r0
                    android.util.SparseBooleanArray r0 = new android.util.SparseBooleanArray
                    r0.<init>()
                    r1.f22001R = r0
                    r0 = 1
                    r1.f21993J = r0
                    r1.f21994K = r0
                    r1.f21995L = r0
                    r1.f21996M = r0
                    r1.f21997N = r0
                    r1.f21998O = r0
                    r1.f21999P = r0
                    return
            }

            public a(U3.n.d r6) {
                    r5 = this;
                    r5.<init>()
                    r5.d(r6)
                    boolean r0 = r6.f21989w0
                    r5.f21993J = r0
                    boolean r0 = r6.f21990x0
                    r5.f21994K = r0
                    boolean r0 = r6.f21991y0
                    r5.f21995L = r0
                    boolean r0 = r6.f21992z0
                    r5.f21996M = r0
                    boolean r0 = r6.f21984A0
                    r5.f21997N = r0
                    boolean r0 = r6.f21985B0
                    r5.f21998O = r0
                    boolean r0 = r6.f21986C0
                    r5.f21999P = r0
                    android.util.SparseArray r0 = new android.util.SparseArray
                    r0.<init>()
                    r1 = 0
                L28:
                    android.util.SparseArray<java.util.Map<R3.T, U3.n$e>> r2 = r6.f21987D0
                    int r3 = r2.size()
                    if (r1 >= r3) goto L45
                    int r3 = r2.keyAt(r1)
                    java.util.HashMap r4 = new java.util.HashMap
                    java.lang.Object r2 = r2.valueAt(r1)
                    java.util.Map r2 = (java.util.Map) r2
                    r4.<init>(r2)
                    r0.put(r3, r4)
                    int r1 = r1 + 1
                    goto L28
                L45:
                    r5.f22000Q = r0
                    android.util.SparseBooleanArray r6 = r6.f21988E0
                    android.util.SparseBooleanArray r6 = r6.clone()
                    r5.f22001R = r6
                    return
            }

            @Override // z3.P.b
            public final void a(p509z3.O r2) {
                    r1 = this;
                    java.util.HashMap<z3.N, z3.O> r1 = r1.f86648H
                    z3.N r0 = r2.f86557a
                    r1.put(r0, r2)
                    return
            }

            @Override // z3.P.b
            public final p509z3.P b() {
                    r1 = this;
                    U3.n$d r0 = new U3.n$d
                    r0.<init>(r1)
                    return r0
            }

            @Override // z3.P.b
            public final z3.P.b c() {
                    r0 = this;
                    super.c()
                    return r0
            }

            @Override // z3.P.b
            public final z3.P.b f(java.util.Set r1) {
                    r0 = this;
                    super.f(r1)
                    return r0
            }

            @Override // z3.P.b
            public final z3.P.b g(int r1, int r2) {
                    r0 = this;
                    r0.f86650a = r1
                    r0.f86651b = r2
                    return r0
            }

            @Override // z3.P.b
            public final z3.P.b h(int r1, boolean r2) {
                    r0 = this;
                    super.h(r1, r2)
                    return r0
            }
        }

        static {
                U3.n$d$a r0 = new U3.n$d$a
                r0.<init>()
                U3.n$d r1 = new U3.n$d
                r1.<init>(r0)
                U3.n.d.f21964F0 = r1
                int r0 = C3.d0.f1720a
                r0 = 1000(0x3e8, float:1.401E-42)
                r1 = 36
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.d.f21965G0 = r0
                r0 = 1001(0x3e9, float:1.403E-42)
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.d.f21966H0 = r0
                r0 = 1002(0x3ea, float:1.404E-42)
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.d.f21967I0 = r0
                r0 = 1003(0x3eb, float:1.406E-42)
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.d.f21968J0 = r0
                r0 = 1004(0x3ec, float:1.407E-42)
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.d.f21969K0 = r0
                r0 = 1005(0x3ed, float:1.408E-42)
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.d.f21970L0 = r0
                r0 = 1006(0x3ee, float:1.41E-42)
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.d.f21971M0 = r0
                r0 = 1007(0x3ef, float:1.411E-42)
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.d.f21972N0 = r0
                r0 = 1008(0x3f0, float:1.413E-42)
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.d.f21973O0 = r0
                r0 = 1009(0x3f1, float:1.414E-42)
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.d.f21974P0 = r0
                r0 = 1010(0x3f2, float:1.415E-42)
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.d.f21975Q0 = r0
                r0 = 1011(0x3f3, float:1.417E-42)
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.d.f21976R0 = r0
                r0 = 1012(0x3f4, float:1.418E-42)
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.d.f21977S0 = r0
                r0 = 1013(0x3f5, float:1.42E-42)
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.d.f21978T0 = r0
                r0 = 1014(0x3f6, float:1.421E-42)
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.d.f21979U0 = r0
                r0 = 1015(0x3f7, float:1.422E-42)
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.d.f21980V0 = r0
                r0 = 1016(0x3f8, float:1.424E-42)
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.d.f21981W0 = r0
                r0 = 1017(0x3f9, float:1.425E-42)
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.d.f21982X0 = r0
                r0 = 1018(0x3fa, float:1.427E-42)
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.d.f21983Y0 = r0
                return
        }

        public d(U3.n.d.a r2) {
                r1 = this;
                r1.<init>(r2)
                boolean r0 = r2.f21993J
                r1.f21989w0 = r0
                boolean r0 = r2.f21994K
                r1.f21990x0 = r0
                boolean r0 = r2.f21995L
                r1.f21991y0 = r0
                boolean r0 = r2.f21996M
                r1.f21992z0 = r0
                boolean r0 = r2.f21997N
                r1.f21984A0 = r0
                boolean r0 = r2.f21998O
                r1.f21985B0 = r0
                boolean r0 = r2.f21999P
                r1.f21986C0 = r0
                android.util.SparseArray<java.util.Map<R3.T, U3.n$e>> r0 = r2.f22000Q
                r1.f21987D0 = r0
                android.util.SparseBooleanArray r2 = r2.f22001R
                r1.f21988E0 = r2
                return
        }

        @Override // p509z3.P
        public final z3.P.b a() {
                r1 = this;
                U3.n$d$a r0 = new U3.n$d$a
                r0.<init>(r1)
                return r0
        }

        @Override // p509z3.P
        public final android.os.Bundle c() {
                r12 = this;
                android.os.Bundle r0 = super.c()
                java.lang.String r1 = U3.n.d.f21965G0
                boolean r2 = r12.f21989w0
                r0.putBoolean(r1, r2)
                java.lang.String r1 = U3.n.d.f21966H0
                r2 = 0
                r0.putBoolean(r1, r2)
                java.lang.String r1 = U3.n.d.f21967I0
                boolean r3 = r12.f21990x0
                r0.putBoolean(r1, r3)
                java.lang.String r1 = U3.n.d.f21979U0
                r0.putBoolean(r1, r2)
                java.lang.String r1 = U3.n.d.f21968J0
                boolean r3 = r12.f21991y0
                r0.putBoolean(r1, r3)
                java.lang.String r1 = U3.n.d.f21969K0
                r0.putBoolean(r1, r2)
                java.lang.String r1 = U3.n.d.f21970L0
                r0.putBoolean(r1, r2)
                java.lang.String r1 = U3.n.d.f21971M0
                r0.putBoolean(r1, r2)
                java.lang.String r1 = U3.n.d.f21980V0
                r0.putBoolean(r1, r2)
                java.lang.String r1 = U3.n.d.f21983Y0
                boolean r3 = r12.f21992z0
                r0.putBoolean(r1, r3)
                java.lang.String r1 = U3.n.d.f21981W0
                boolean r3 = r12.f21984A0
                r0.putBoolean(r1, r3)
                java.lang.String r1 = U3.n.d.f21972N0
                boolean r3 = r12.f21985B0
                r0.putBoolean(r1, r3)
                java.lang.String r1 = U3.n.d.f21973O0
                r0.putBoolean(r1, r2)
                java.lang.String r1 = U3.n.d.f21974P0
                boolean r3 = r12.f21986C0
                r0.putBoolean(r1, r3)
                java.lang.String r1 = U3.n.d.f21982X0
                r0.putBoolean(r1, r2)
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                android.util.SparseArray r4 = new android.util.SparseArray
                r4.<init>()
                r5 = r2
            L6e:
                android.util.SparseArray<java.util.Map<R3.T, U3.n$e>> r6 = r12.f21987D0
                int r7 = r6.size()
                if (r5 >= r7) goto L10d
                int r7 = r6.keyAt(r5)
                java.lang.Object r6 = r6.valueAt(r5)
                java.util.Map r6 = (java.util.Map) r6
                java.util.Set r6 = r6.entrySet()
                java.util.Iterator r6 = r6.iterator()
            L88:
                boolean r8 = r6.hasNext()
                if (r8 == 0) goto Lb4
                java.lang.Object r8 = r6.next()
                java.util.Map$Entry r8 = (java.util.Map.Entry) r8
                java.lang.Object r9 = r8.getValue()
                U3.n$e r9 = (U3.n.e) r9
                if (r9 == 0) goto La3
                int r10 = r3.size()
                r4.put(r10, r9)
            La3:
                java.lang.Object r8 = r8.getKey()
                R3.T r8 = (R3.T) r8
                r3.add(r8)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
                r1.add(r8)
                goto L88
            Lb4:
                java.lang.String r6 = U3.n.d.f21975Q0
                int[] r7 = Yf.b.n1(r1)
                r0.putIntArray(r6, r7)
                J3.m r6 = new J3.m
                r7 = 2
                r6.<init>(r7)
                java.util.ArrayList r6 = C3.C0990h.b(r3, r6)
                java.lang.String r7 = U3.n.d.f21976R0
                r0.putParcelableArrayList(r7, r6)
                android.util.SparseArray r6 = new android.util.SparseArray
                int r7 = r4.size()
                r6.<init>(r7)
                r7 = r2
            Ld6:
                int r8 = r4.size()
                if (r7 >= r8) goto L104
                int r8 = r4.keyAt(r7)
                java.lang.Object r9 = r4.valueAt(r7)
                U3.n$e r9 = (U3.n.e) r9
                r9.getClass()
                android.os.Bundle r9 = new android.os.Bundle
                r9.<init>()
                java.lang.String r10 = U3.n.e.f22002a
                r9.putInt(r10, r2)
                java.lang.String r10 = U3.n.e.f22003b
                r11 = 0
                r9.putIntArray(r10, r11)
                java.lang.String r10 = U3.n.e.f22004c
                r9.putInt(r10, r2)
                r6.put(r8, r9)
                int r7 = r7 + 1
                goto Ld6
            L104:
                java.lang.String r7 = U3.n.d.f21977S0
                r0.putSparseParcelableArray(r7, r6)
                int r5 = r5 + 1
                goto L6e
            L10d:
                android.util.SparseBooleanArray r12 = r12.f21988E0
                int r1 = r12.size()
                int[] r1 = new int[r1]
            L115:
                int r3 = r12.size()
                if (r2 >= r3) goto L124
                int r3 = r12.keyAt(r2)
                r1[r2] = r3
                int r2 = r2 + 1
                goto L115
            L124:
                java.lang.String r12 = U3.n.d.f21978T0
                r0.putIntArray(r12, r1)
                return r0
        }

        @Override // p509z3.P
        public final boolean equals(java.lang.Object r9) {
                r8 = this;
                if (r8 != r9) goto L4
                goto Lca
            L4:
                r0 = 0
                if (r9 == 0) goto Lcc
                java.lang.Class r1 = r9.getClass()
                java.lang.Class<U3.n$d> r2 = U3.n.d.class
                if (r2 == r1) goto L11
                goto Lcc
            L11:
                U3.n$d r9 = (U3.n.d) r9
                boolean r1 = super.equals(r9)
                if (r1 == 0) goto Lcc
                boolean r1 = r8.f21989w0
                boolean r2 = r9.f21989w0
                if (r1 != r2) goto Lcc
                boolean r1 = r8.f21990x0
                boolean r2 = r9.f21990x0
                if (r1 != r2) goto Lcc
                boolean r1 = r8.f21991y0
                boolean r2 = r9.f21991y0
                if (r1 != r2) goto Lcc
                boolean r1 = r8.f21992z0
                boolean r2 = r9.f21992z0
                if (r1 != r2) goto Lcc
                boolean r1 = r8.f21984A0
                boolean r2 = r9.f21984A0
                if (r1 != r2) goto Lcc
                boolean r1 = r8.f21985B0
                boolean r2 = r9.f21985B0
                if (r1 != r2) goto Lcc
                boolean r1 = r8.f21986C0
                boolean r2 = r9.f21986C0
                if (r1 != r2) goto Lcc
                android.util.SparseBooleanArray r1 = r8.f21988E0
                int r2 = r1.size()
                android.util.SparseBooleanArray r3 = r9.f21988E0
                int r4 = r3.size()
                if (r4 == r2) goto L53
                goto Lcc
            L53:
                r4 = r0
            L54:
                if (r4 >= r2) goto L65
                int r5 = r1.keyAt(r4)
                int r5 = r3.indexOfKey(r5)
                if (r5 >= 0) goto L62
                goto Lcc
            L62:
                int r4 = r4 + 1
                goto L54
            L65:
                android.util.SparseArray<java.util.Map<R3.T, U3.n$e>> r8 = r8.f21987D0
                int r1 = r8.size()
                android.util.SparseArray<java.util.Map<R3.T, U3.n$e>> r9 = r9.f21987D0
                int r2 = r9.size()
                if (r2 == r1) goto L74
                goto Lcc
            L74:
                r2 = r0
            L75:
                if (r2 >= r1) goto Lca
                int r3 = r8.keyAt(r2)
                int r3 = r9.indexOfKey(r3)
                if (r3 < 0) goto Lcc
                java.lang.Object r4 = r8.valueAt(r2)
                java.util.Map r4 = (java.util.Map) r4
                java.lang.Object r3 = r9.valueAt(r3)
                java.util.Map r3 = (java.util.Map) r3
                int r5 = r4.size()
                int r6 = r3.size()
                if (r6 == r5) goto L98
                goto Lcc
            L98:
                java.util.Set r4 = r4.entrySet()
                java.util.Iterator r4 = r4.iterator()
            La0:
                boolean r5 = r4.hasNext()
                if (r5 == 0) goto Lc7
                java.lang.Object r5 = r4.next()
                java.util.Map$Entry r5 = (java.util.Map.Entry) r5
                java.lang.Object r6 = r5.getKey()
                R3.T r6 = (R3.T) r6
                boolean r7 = r3.containsKey(r6)
                if (r7 == 0) goto Lcc
                java.lang.Object r5 = r5.getValue()
                java.lang.Object r6 = r3.get(r6)
                boolean r5 = java.util.Objects.equals(r5, r6)
                if (r5 != 0) goto La0
                goto Lcc
            Lc7:
                int r2 = r2 + 1
                goto L75
            Lca:
                r8 = 1
                return r8
            Lcc:
                return r0
        }

        @Override // p509z3.P
        public final int hashCode() {
                r3 = this;
                int r0 = super.hashCode()
                r1 = 31
                int r0 = r0 + r1
                int r0 = r0 * r1
                boolean r2 = r3.f21989w0
                int r0 = r0 + r2
                int r0 = r0 * 961
                boolean r2 = r3.f21990x0
                int r0 = r0 + r2
                int r0 = r0 * 961
                boolean r2 = r3.f21991y0
                int r0 = r0 + r2
                r2 = 28629151(0x1b4d89f, float:6.6432393E-38)
                int r0 = r0 * r2
                boolean r2 = r3.f21992z0
                int r0 = r0 + r2
                int r0 = r0 * r1
                boolean r2 = r3.f21984A0
                int r0 = r0 + r2
                int r0 = r0 * r1
                boolean r2 = r3.f21985B0
                int r0 = r0 + r2
                int r0 = r0 * 961
                boolean r3 = r3.f21986C0
                int r0 = r0 + r3
                int r0 = r0 * r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final java.lang.String f22002a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final java.lang.String f22003b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final java.lang.String f22004c = null;

        static {
                int r0 = C3.d0.f1720a
                r0 = 0
                r1 = 36
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.e.f22002a = r0
                r0 = 1
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.e.f22003b = r0
                r0 = 2
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                U3.n.e.f22004c = r0
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                r3 = 0
                if (r4 == 0) goto L1a
                java.lang.Class r1 = r4.getClass()
                java.lang.Class<U3.n$e> r2 = U3.n.e.class
                if (r2 == r1) goto L10
                goto L1a
            L10:
                U3.n$e r4 = (U3.n.e) r4
                r4 = 0
                boolean r4 = java.util.Arrays.equals(r4, r4)
                if (r4 == 0) goto L1a
                return r0
            L1a:
                return r3
        }

        public final int hashCode() {
                r0 = this;
                r0 = 0
                int r0 = java.util.Arrays.hashCode(r0)
                int r0 = r0 * 31
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends U3.n.g<U3.n.f> implements java.lang.Comparable<U3.n.f> {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public final boolean f22005H;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f22006e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f22007f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f22008g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f22009h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f22010j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f22011k;
        public final int l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final int f22012x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final int f22013y;

        public f(int r8, p509z3.N r9, int r10, U3.n.d r11, int r12, java.lang.String r13, java.lang.String r14) {
                r7 = this;
                r7.<init>(r8, r9, r10)
                r8 = 0
                boolean r9 = androidx.media3.exoplayer.k.c(r12, r8)
                r7.f22007f = r9
                z3.r r9 = r7.f22017d
                int r9 = r9.f86906e
                int r10 = r11.f86600C
                int r10 = ~r10
                r9 = r9 & r10
                r10 = 1
                r0 = r9 & 1
                if (r0 == 0) goto L19
                r0 = r10
                goto L1a
            L19:
                r0 = r8
            L1a:
                r7.f22008g = r0
                r0 = 2
                r9 = r9 & r0
                if (r9 == 0) goto L22
                r9 = r10
                goto L23
            L22:
                r9 = r8
            L23:
                r7.f22009h = r9
                Uf.l0 r9 = r11.f86629y
                if (r14 == 0) goto L2e
                Uf.l0 r1 = Uf.E.E(r14)
                goto L3c
            L2e:
                boolean r1 = r9.isEmpty()
                if (r1 == 0) goto L3b
                java.lang.String r1 = ""
                Uf.l0 r1 = Uf.E.E(r1)
                goto L3c
            L3b:
                r1 = r9
            L3c:
                r2 = r8
            L3d:
                int r3 = r1.f22822d
                r4 = 2147483647(0x7fffffff, float:NaN)
                if (r2 >= r3) goto L57
                z3.r r3 = r7.f22017d
                java.lang.Object r5 = r1.get(r2)
                java.lang.String r5 = (java.lang.String) r5
                boolean r6 = r11.f86601D
                int r3 = U3.n.n(r3, r5, r6)
                if (r3 <= 0) goto L55
                goto L59
            L55:
                int r2 = r2 + r10
                goto L3d
            L57:
                r3 = r8
                r2 = r4
            L59:
                r7.f22010j = r2
                r7.f22011k = r3
                if (r14 == 0) goto L62
                r14 = 1088(0x440, float:1.525E-42)
                goto L64
            L62:
                int r14 = r11.f86598A
            L64:
                z3.r r1 = r7.f22017d
                int r1 = r1.f86907f
                Uf.j0<java.lang.Integer> r2 = U3.n.f21931k
                if (r1 == 0) goto L70
                if (r1 != r14) goto L70
                r14 = r4
                goto L75
            L70:
                r14 = r14 & r1
                int r14 = java.lang.Integer.bitCount(r14)
            L75:
                r7.l = r14
                z3.r r1 = r7.f22017d
                int r2 = r1.f86907f
                r2 = r2 & 5184(0x1440, float:7.264E-42)
                if (r2 == 0) goto L81
                r2 = r10
                goto L82
            L81:
                r2 = r8
            L82:
                r7.f22005H = r2
                Uf.l0 r2 = r11.f86630z
                int r1 = U3.n.h(r1, r2)
                r7.f22012x = r1
                java.lang.String r2 = U3.n.p(r13)
                if (r2 != 0) goto L94
                r2 = r10
                goto L95
            L94:
                r2 = r8
            L95:
                z3.r r5 = r7.f22017d
                int r13 = U3.n.n(r5, r13, r2)
                r7.f22013y = r13
                if (r3 > 0) goto Lbf
                boolean r2 = r9.isEmpty()
                if (r2 == 0) goto La7
                if (r14 > 0) goto Lbf
            La7:
                boolean r9 = r9.isEmpty()
                if (r9 == 0) goto Laf
                if (r1 != r4) goto Lbf
            Laf:
                boolean r9 = r7.f22008g
                if (r9 != 0) goto Lbf
                boolean r9 = r7.f22009h
                if (r9 == 0) goto Lb9
                if (r13 > 0) goto Lbf
            Lb9:
                boolean r9 = r11.f86628x
                if (r9 == 0) goto Lbe
                goto Lbf
            Lbe:
                r10 = r8
            Lbf:
                boolean r9 = r11.f21985B0
                boolean r9 = androidx.media3.exoplayer.k.c(r12, r9)
                if (r9 == 0) goto Lca
                if (r10 == 0) goto Lca
                r8 = r0
            Lca:
                r7.f22006e = r8
                return
        }

        @Override // U3.n.g
        public final int a() {
                r0 = this;
                int r0 = r0.f22006e
                return r0
        }

        @Override // java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(U3.n.f r1) {
                r0 = this;
                U3.n$f r1 = (U3.n.f) r1
                int r0 = r0.g(r1)
                return r0
        }

        @Override // U3.n.g
        public final boolean e(U3.n.g r5) {
                r4 = this;
                U3.n$f r5 = (U3.n.f) r5
                z3.r r0 = r4.f22017d
                java.lang.String r1 = r0.f86915o
                z3.r r2 = r5.f22017d
                java.lang.String r3 = r2.f86915o
                boolean r1 = java.util.Objects.equals(r1, r3)
                if (r1 == 0) goto L2e
                java.lang.String r1 = r2.f86905d
                java.lang.String r3 = r0.f86905d
                boolean r1 = java.util.Objects.equals(r3, r1)
                if (r1 == 0) goto L2e
                int r0 = r0.f86907f
                int r1 = r2.f86907f
                if (r0 != r1) goto L2e
                boolean r0 = r4.f22009h
                boolean r1 = r5.f22009h
                if (r0 != r1) goto L2e
                boolean r4 = r4.f22008g
                boolean r5 = r5.f22008g
                if (r4 != r5) goto L2e
                r4 = 1
                return r4
            L2e:
                r4 = 0
                return r4
        }

        public final int g(U3.n.f r8) {
                r7 = this;
                Uf.v$a r0 = Uf.AbstractC2495v.f22895a
                boolean r1 = r8.f22007f
                boolean r2 = r7.f22007f
                Uf.v r0 = r0.c(r2, r1)
                int r1 = r7.f22010j
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r2 = r8.f22010j
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                Uf.h0 r3 = Uf.h0.f22792a
                r3.getClass()
                Uf.p0 r4 = Uf.p0.f22856a
                Uf.v r0 = r0.b(r1, r2, r4)
                int r1 = r7.f22011k
                int r2 = r8.f22011k
                Uf.v r0 = r0.a(r1, r2)
                int r2 = r7.l
                int r5 = r8.l
                Uf.v r0 = r0.a(r2, r5)
                int r5 = r7.f22012x
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                int r6 = r8.f22012x
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                Uf.v r0 = r0.b(r5, r6, r4)
                boolean r5 = r7.f22008g
                boolean r6 = r8.f22008g
                Uf.v r0 = r0.c(r5, r6)
                boolean r5 = r7.f22009h
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
                boolean r6 = r8.f22009h
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
                if (r1 != 0) goto L58
                goto L59
            L58:
                r3 = r4
            L59:
                Uf.v r0 = r0.b(r5, r6, r3)
                int r1 = r7.f22013y
                int r3 = r8.f22013y
                Uf.v r0 = r0.a(r1, r3)
                if (r2 != 0) goto L6f
                boolean r7 = r7.f22005H
                boolean r8 = r8.f22005H
                Uf.v r0 = r0.d(r7, r8)
            L6f:
                int r7 = r0.e()
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class g<T extends U3.n.g<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f22014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p509z3.N f22015b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f22016c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p509z3.r f22017d;

        /* JADX INFO: compiled from: MusicApp */
        public interface a<T extends U3.n.g<T>> {
            Uf.l0 a(int r1, p509z3.N r2, int[] r3);
        }

        public g(int r1, p509z3.N r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f22014a = r1
                r0.f22015b = r2
                r0.f22016c = r3
                z3.r[] r1 = r2.f86553d
                r1 = r1[r3]
                r0.f22017d = r1
                return
        }

        public abstract int a();

        public abstract boolean e(T r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends U3.n.g<U3.n.h> {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public final int f22018H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public final int f22019L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public final int f22020M;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public final boolean f22021Q;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public final int f22022T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public final boolean f22023U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public final int f22024V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public final boolean f22025W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public final boolean f22026X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public final boolean f22027Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public final int f22028Z;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public final boolean f22029a0;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public final java.lang.String f22030b0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f22031e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final U3.n.d f22032f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f22033g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f22034h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f22035j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f22036k;
        public final int l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final int f22037x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final int f22038y;

        public h(int r18, p509z3.N r19, int r20, U3.n.d r21, int r22, java.lang.String r23, int r24, boolean r25) {
                r17 = this;
                r0 = r17
                r1 = r19
                r2 = r21
                r3 = r22
                r6 = 64
                r8 = -1
                r9 = 0
                r10 = 1
                r17.<init>(r18, r19, r20)
                r0.f22032f = r2
                boolean r11 = r2.f21990x0
                if (r11 == 0) goto L19
                r11 = 24
                goto L1b
            L19:
                r11 = 16
            L1b:
                r0.f22023U = r9
                r12 = -1082130432(0xffffffffbf800000, float:-1.0)
                if (r25 == 0) goto L4a
                z3.r r13 = r0.f22017d
                int r14 = r13.f86922v
                if (r14 == r8) goto L2b
                int r15 = r2.f86607a
                if (r14 > r15) goto L4a
            L2b:
                int r14 = r13.w
                if (r14 == r8) goto L33
                int r15 = r2.f86608b
                if (r14 > r15) goto L4a
            L33:
                float r14 = r13.f86925z
                int r15 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
                if (r15 == 0) goto L40
                int r15 = r2.f86609c
                float r15 = (float) r15
                int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
                if (r14 > 0) goto L4a
            L40:
                int r13 = r13.f86911j
                if (r13 == r8) goto L48
                int r14 = r2.f86610d
                if (r13 > r14) goto L4a
            L48:
                r13 = r10
                goto L4b
            L4a:
                r13 = r9
            L4b:
                r0.f22031e = r13
                if (r25 == 0) goto L78
                z3.r r13 = r0.f22017d
                int r14 = r13.f86922v
                if (r14 == r8) goto L59
                int r15 = r2.f86611e
                if (r14 < r15) goto L78
            L59:
                int r14 = r13.w
                if (r14 == r8) goto L61
                int r15 = r2.f86612f
                if (r14 < r15) goto L78
            L61:
                float r14 = r13.f86925z
                int r15 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
                if (r15 == 0) goto L6e
                int r15 = r2.f86613g
                float r15 = (float) r15
                int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
                if (r14 < 0) goto L78
            L6e:
                int r13 = r13.f86911j
                if (r13 == r8) goto L76
                int r14 = r2.f86614h
                if (r13 < r14) goto L78
            L76:
                r13 = r10
                goto L79
            L78:
                r13 = r9
            L79:
                r0.f22033g = r13
                boolean r13 = androidx.media3.exoplayer.k.c(r3, r9)
                r0.f22034h = r13
                z3.r r13 = r0.f22017d
                float r14 = r13.f86925z
                int r12 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
                if (r12 == 0) goto L91
                r12 = 1092616192(0x41200000, float:10.0)
                int r12 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
                if (r12 < 0) goto L91
                r12 = r10
                goto L92
            L91:
                r12 = r9
            L92:
                r0.f22035j = r12
                int r12 = r13.f86911j
                r0.f22036k = r12
                int r12 = r13.f86922v
                if (r12 == r8) goto La3
                int r13 = r13.w
                if (r13 != r8) goto La1
                goto La3
            La1:
                int r12 = r12 * r13
                goto La4
            La3:
                r12 = r8
            La4:
                r0.l = r12
                r12 = r9
            La7:
                Uf.l0 r13 = r2.f86620o
                int r14 = r13.f22822d
                r15 = 2147483647(0x7fffffff, float:NaN)
                if (r12 >= r14) goto Lc1
                z3.r r14 = r0.f22017d
                java.lang.Object r13 = r13.get(r12)
                java.lang.String r13 = (java.lang.String) r13
                int r13 = U3.n.n(r14, r13, r9)
                if (r13 <= 0) goto Lbf
                goto Lc3
            Lbf:
                int r12 = r12 + r10
                goto La7
            Lc1:
                r13 = r9
                r12 = r15
            Lc3:
                r0.f22038y = r12
                r0.f22018H = r13
                z3.r r12 = r0.f22017d
                int r12 = r12.f86907f
                Uf.j0<java.lang.Integer> r13 = U3.n.f21931k
                int r13 = r2.f86621p
                if (r12 == 0) goto Ld5
                if (r12 != r13) goto Ld5
                r12 = r15
                goto Lda
            Ld5:
                r12 = r12 & r13
                int r12 = java.lang.Integer.bitCount(r12)
            Lda:
                r0.f22019L = r12
                z3.r r12 = r0.f22017d
                int r12 = r12.f86907f
                if (r12 == 0) goto Le8
                r12 = r12 & r10
                if (r12 == 0) goto Le6
                goto Le8
            Le6:
                r12 = r9
                goto Le9
            Le8:
                r12 = r10
            Le9:
                r0.f22021Q = r12
                java.lang.String r12 = U3.n.p(r23)
                if (r12 != 0) goto Lf3
                r12 = r10
                goto Lf4
            Lf3:
                r12 = r9
            Lf4:
                z3.r r14 = r0.f22017d
                r4 = r23
                int r4 = U3.n.n(r14, r4, r12)
                r0.f22022T = r4
                z3.r r4 = r0.f22017d
                java.lang.String r12 = r4.f86915o
                r14 = r3 & 384(0x180, float:5.38E-43)
                r5 = 256(0x100, float:3.59E-43)
                if (r14 != r5) goto L10f
                java.lang.String r4 = O3.y.c(r4)
                if (r4 == 0) goto L10f
                r12 = r4
            L10f:
                r4 = r9
            L110:
                Uf.l0 r7 = r2.f86618m
                r16 = r10
                int r10 = r7.f22822d
                if (r4 >= r10) goto L12b
                if (r12 == 0) goto L126
                java.lang.Object r7 = r7.get(r4)
                boolean r7 = r12.equals(r7)
                if (r7 == 0) goto L126
                r15 = r4
                goto L12b
            L126:
                int r4 = r4 + 1
                r10 = r16
                goto L110
            L12b:
                r0.f22037x = r15
                z3.r r4 = r0.f22017d
                Uf.l0 r2 = r2.f86619n
                int r2 = U3.n.h(r4, r2)
                r0.f22020M = r2
                r2 = 128(0x80, float:1.8E-43)
                if (r14 == r2) goto L140
                if (r14 != r5) goto L13e
                goto L140
            L13e:
                r4 = r9
                goto L142
            L140:
                r4 = r16
            L142:
                r0.f22025W = r4
                if (r14 != r2) goto L149
                r2 = r16
                goto L14a
            L149:
                r2 = r9
            L14a:
                r0.f22026X = r2
                r4 = r3 & 64
                if (r4 != r6) goto L153
                r4 = r16
                goto L154
            L153:
                r4 = r9
            L154:
                r0.f22027Y = r4
                r0.f22030b0 = r12
                if (r12 != 0) goto L15c
            L15a:
                r4 = r9
                goto L1aa
            L15c:
                int r4 = r12.hashCode()
                switch(r4) {
                    case -1851077871: goto L192;
                    case -1662735862: goto L186;
                    case -1662541442: goto L17b;
                    case 1331836730: goto L170;
                    case 1599127257: goto L165;
                    default: goto L163;
                }
            L163:
                r4 = r8
                goto L19c
            L165:
                java.lang.String r4 = "video/x-vnd.on2.vp9"
                boolean r4 = r12.equals(r4)
                if (r4 != 0) goto L16e
                goto L163
            L16e:
                r4 = 4
                goto L19c
            L170:
                java.lang.String r4 = "video/avc"
                boolean r4 = r12.equals(r4)
                if (r4 != 0) goto L179
                goto L163
            L179:
                r4 = 3
                goto L19c
            L17b:
                java.lang.String r4 = "video/hevc"
                boolean r4 = r12.equals(r4)
                if (r4 != 0) goto L184
                goto L163
            L184:
                r4 = 2
                goto L19c
            L186:
                java.lang.String r4 = "video/av01"
                boolean r4 = r12.equals(r4)
                if (r4 != 0) goto L18f
                goto L163
            L18f:
                r4 = r16
                goto L19c
            L192:
                java.lang.String r4 = "video/dolby-vision"
                boolean r4 = r12.equals(r4)
                if (r4 != 0) goto L19b
                goto L163
            L19b:
                r4 = r9
            L19c:
                switch(r4) {
                    case 0: goto L1a9;
                    case 1: goto L1a7;
                    case 2: goto L1a5;
                    case 3: goto L1a2;
                    case 4: goto L1a0;
                    default: goto L19f;
                }
            L19f:
                goto L15a
            L1a0:
                r4 = 2
                goto L1aa
            L1a2:
                r4 = r16
                goto L1aa
            L1a5:
                r4 = 3
                goto L1aa
            L1a7:
                r4 = 4
                goto L1aa
            L1a9:
                r4 = 5
            L1aa:
                r0.f22028Z = r4
                if (r2 == 0) goto L1c1
                z3.r r2 = r0.f22017d
                z3.l r2 = r2.f86883E
                if (r2 == 0) goto L1bf
                r4 = 7
                int r2 = r2.f86779c
                if (r2 == r4) goto L1bc
                r4 = 6
                if (r2 != r4) goto L1c1
            L1bc:
                r2 = r16
                goto L1c2
            L1bf:
                z3.l r2 = p509z3.C7049l.f86771h
            L1c1:
                r2 = r9
            L1c2:
                r0.f22029a0 = r2
                r2 = r13 & 16384(0x4000, float:2.2959E-41)
                if (r2 == 0) goto L1e5
                z3.r[] r2 = r1.f86553d
                r4 = r2[r20]
                int r4 = r4.f86907f
                r4 = r4 & 16384(0x4000, float:2.2959E-41)
                if (r4 != 0) goto L1e5
                r4 = r9
            L1d3:
                int r5 = r1.f86550a
                if (r4 >= r5) goto L1e5
                r5 = r2[r4]
                int r5 = r5.f86907f
                r5 = r5 & 16384(0x4000, float:2.2959E-41)
                if (r5 == 0) goto L1e2
                r0.f22024V = r9
                return
            L1e2:
                int r4 = r4 + 1
                goto L1d3
            L1e5:
                U3.n$d r1 = r0.f22032f
                boolean r2 = r1.f21985B0
                boolean r2 = androidx.media3.exoplayer.k.c(r3, r2)
                if (r2 != 0) goto L1f0
                goto L1f8
            L1f0:
                boolean r2 = r0.f22031e
                if (r2 != 0) goto L1fa
                boolean r4 = r1.f21989w0
                if (r4 != 0) goto L1fa
            L1f8:
                r7 = r9
                goto L21c
            L1fa:
                boolean r4 = androidx.media3.exoplayer.k.c(r3, r9)
                if (r4 == 0) goto L21a
                boolean r4 = r0.f22033g
                if (r4 == 0) goto L21a
                if (r2 == 0) goto L21a
                z3.r r2 = r0.f22017d
                int r2 = r2.f86911j
                if (r2 == r8) goto L21a
                boolean r2 = r1.f86604G
                if (r2 != 0) goto L21a
                boolean r1 = r1.f86603F
                if (r1 != 0) goto L21a
                r1 = r3 & r11
                if (r1 == 0) goto L21a
                r7 = 2
                goto L21c
            L21a:
                r7 = r16
            L21c:
                r0.f22024V = r7
                return
        }

        public static int g(U3.n.h r4, U3.n.h r5) {
                Uf.v$a r0 = Uf.AbstractC2495v.f22895a
                boolean r1 = r4.f22034h
                boolean r2 = r5.f22034h
                Uf.v r0 = r0.c(r1, r2)
                int r1 = r4.f22038y
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r2 = r5.f22038y
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                Uf.h0 r3 = Uf.h0.f22792a
                r3.getClass()
                Uf.p0 r3 = Uf.p0.f22856a
                Uf.v r0 = r0.b(r1, r2, r3)
                int r1 = r4.f22018H
                int r2 = r5.f22018H
                Uf.v r0 = r0.a(r1, r2)
                int r1 = r4.f22019L
                int r2 = r5.f22019L
                Uf.v r0 = r0.a(r1, r2)
                int r1 = r4.f22020M
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r2 = r5.f22020M
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                Uf.v r0 = r0.b(r1, r2, r3)
                boolean r1 = r4.f22021Q
                boolean r2 = r5.f22021Q
                Uf.v r0 = r0.c(r1, r2)
                int r1 = r4.f22022T
                int r2 = r5.f22022T
                Uf.v r0 = r0.a(r1, r2)
                boolean r1 = r4.f22035j
                boolean r2 = r5.f22035j
                Uf.v r0 = r0.c(r1, r2)
                boolean r1 = r4.f22031e
                boolean r2 = r5.f22031e
                Uf.v r0 = r0.c(r1, r2)
                boolean r1 = r4.f22033g
                boolean r2 = r5.f22033g
                Uf.v r0 = r0.c(r1, r2)
                int r1 = r4.f22037x
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r2 = r5.f22037x
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                Uf.v r0 = r0.b(r1, r2, r3)
                boolean r1 = r4.f22025W
                boolean r2 = r5.f22025W
                Uf.v r0 = r0.c(r1, r2)
                boolean r4 = r4.f22027Y
                boolean r5 = r5.f22027Y
                Uf.v r4 = r0.c(r4, r5)
                int r4 = r4.e()
                return r4
        }

        @Override // U3.n.g
        public final int a() {
                r0 = this;
                int r0 = r0.f22024V
                return r0
        }

        @Override // U3.n.g
        public final boolean e(U3.n.g r3) {
                r2 = this;
                U3.n$h r3 = (U3.n.h) r3
                boolean r0 = r2.f22023U
                if (r0 != 0) goto L10
                java.lang.String r0 = r2.f22030b0
                java.lang.String r1 = r3.f22030b0
                boolean r0 = java.util.Objects.equals(r0, r1)
                if (r0 == 0) goto L31
            L10:
                U3.n$d r0 = r2.f22032f
                r0.getClass()
                boolean r0 = r3.f22025W
                boolean r1 = r2.f22025W
                if (r1 != r0) goto L31
                boolean r0 = r2.f22027Y
                boolean r1 = r3.f22027Y
                if (r0 != r1) goto L31
                z3.r r2 = r2.f22017d
                java.lang.String r2 = r2.f86895Q
                z3.r r3 = r3.f22017d
                java.lang.String r3 = r3.f86895Q
                boolean r2 = java.util.Objects.equals(r2, r3)
                if (r2 == 0) goto L31
                r2 = 1
                return r2
            L31:
                r2 = 0
                return r2
        }
    }

    static {
            U3.d r0 = new U3.d
            r0.<init>()
            Uf.u r1 = new Uf.u
            r1.<init>(r0)
            U3.n.f21931k = r1
            return
    }

    public n(android.content.Context r4) {
            r3 = this;
            U3.a$b r0 = new U3.a$b
            r0.<init>()
            U3.n$d r1 = U3.n.d.f21964F0
            r3.<init>()
            java.lang.Object r2 = new java.lang.Object
            r2.<init>()
            r3.f21932c = r2
            if (r4 == 0) goto L18
            android.content.Context r2 = r4.getApplicationContext()
            goto L19
        L18:
            r2 = 0
        L19:
            r3.f21933d = r2
            r3.f21934e = r0
            if (r1 == 0) goto L22
            r3.f21935f = r1
            goto L34
        L22:
            r1.getClass()
            U3.n$d$a r0 = new U3.n$d$a
            r0.<init>(r1)
            r0.d(r1)
            U3.n$d r1 = new U3.n$d
            r1.<init>(r0)
            r3.f21935f = r1
        L34:
            z3.f r0 = p509z3.C7043f.f86736i
            r3.f21938i = r0
            U3.n$d r3 = r3.f21935f
            boolean r3 = r3.f21984A0
            if (r3 == 0) goto L45
            if (r4 != 0) goto L45
            java.lang.String r3 = "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument."
            C3.C1005x.g(r3)
        L45:
            return
    }

    public static int h(p509z3.r r5, Uf.l0 r6) {
            r0 = 0
            r1 = r0
        L2:
            int r2 = r6.f22822d
            if (r1 >= r2) goto L2a
            r2 = r0
        L7:
            Uf.E r3 = r5.f86904c
            int r3 = r3.size()
            if (r2 >= r3) goto L27
            Uf.E r3 = r5.f86904c
            java.lang.Object r3 = r3.get(r2)
            z3.v r3 = (p509z3.C7058v) r3
            java.lang.String r3 = r3.f86982b
            java.lang.Object r4 = r6.get(r1)
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L24
            return r1
        L24:
            int r2 = r2 + 1
            goto L7
        L27:
            int r1 = r1 + 1
            goto L2
        L2a:
            r5 = 2147483647(0x7fffffff, float:NaN)
            return r5
    }

    public static void i(U3.t.a r4, U3.n.d r5, U3.q.a[] r6) {
            r0 = 0
        L1:
            int r1 = r4.f22043a
            if (r0 >= r1) goto L35
            R3.T[] r1 = r4.f22045c
            r1 = r1[r0]
            android.util.SparseArray<java.util.Map<R3.T, U3.n$e>> r2 = r5.f21987D0
            java.lang.Object r2 = r2.get(r0)
            java.util.Map r2 = (java.util.Map) r2
            if (r2 == 0) goto L32
            boolean r2 = r2.containsKey(r1)
            if (r2 == 0) goto L32
            android.util.SparseArray<java.util.Map<R3.T, U3.n$e>> r2 = r5.f21987D0
            java.lang.Object r2 = r2.get(r0)
            java.util.Map r2 = (java.util.Map) r2
            r3 = 0
            if (r2 == 0) goto L2b
            java.lang.Object r1 = r2.get(r1)
            U3.n$e r1 = (U3.n.e) r1
            goto L2c
        L2b:
            r1 = r3
        L2c:
            if (r1 != 0) goto L31
            r6[r0] = r3
            goto L32
        L31:
            throw r3
        L32:
            int r0 = r0 + 1
            goto L1
        L35:
            return
    }

    public static void j(U3.t.a r3, U3.n.d r4, U3.q.a[] r5) {
            r0 = 0
        L1:
            int r1 = r3.f22043a
            if (r0 >= r1) goto L23
            int[] r1 = r3.f22044b
            r1 = r1[r0]
            android.util.SparseBooleanArray r2 = r4.f21988E0
            boolean r2 = r2.get(r0)
            if (r2 != 0) goto L1d
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            Uf.L<java.lang.Integer> r2 = r4.f86606I
            boolean r1 = r2.contains(r1)
            if (r1 == 0) goto L20
        L1d:
            r1 = 0
            r5[r0] = r1
        L20:
            int r0 = r0 + 1
            goto L1
        L23:
            return
    }

    public static void k(U3.t.a r7, U3.n.d r8, U3.q.a[] r9) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1 = 0
            r2 = r1
        L7:
            R3.T[] r3 = r7.f22045c
            int r4 = r7.f22043a
            if (r2 >= r4) goto L15
            r3 = r3[r2]
            l(r3, r8, r0)
            int r2 = r2 + 1
            goto L7
        L15:
            R3.T r2 = r7.f22048f
            l(r2, r8, r0)
        L1a:
            if (r1 >= r4) goto L50
            int[] r8 = r7.f22044b
            r8 = r8[r1]
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object r8 = r0.get(r8)
            z3.O r8 = (p509z3.O) r8
            if (r8 != 0) goto L2d
            goto L4d
        L2d:
            Uf.E<java.lang.Integer> r2 = r8.f86558b
            boolean r5 = r2.isEmpty()
            if (r5 != 0) goto L4a
            r5 = r3[r1]
            z3.N r8 = r8.f86557a
            int r5 = r5.b(r8)
            r6 = -1
            if (r5 == r6) goto L4a
            U3.q$a r5 = new U3.q$a
            int[] r2 = Yf.b.n1(r2)
            r5.<init>(r8, r2)
            goto L4b
        L4a:
            r5 = 0
        L4b:
            r9[r1] = r5
        L4d:
            int r1 = r1 + 1
            goto L1a
        L50:
            return
    }

    public static void l(R3.T r4, U3.n.d r5, java.util.HashMap r6) {
            r0 = 0
        L1:
            int r1 = r4.f16696a
            if (r0 >= r1) goto L40
            z3.N r1 = r4.a(r0)
            Uf.G<z3.N, z3.O> r2 = r5.f86605H
            java.lang.Object r1 = r2.get(r1)
            z3.O r1 = (p509z3.O) r1
            if (r1 != 0) goto L14
            goto L3d
        L14:
            z3.N r2 = r1.f86557a
            int r3 = r2.f86552c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r6.get(r3)
            z3.O r3 = (p509z3.O) r3
            if (r3 == 0) goto L34
            Uf.E<java.lang.Integer> r3 = r3.f86558b
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L3d
            Uf.E<java.lang.Integer> r3 = r1.f86558b
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L3d
        L34:
            int r2 = r2.f86552c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r6.put(r2, r1)
        L3d:
            int r0 = r0 + 1
            goto L1
        L40:
            return
    }

    public static android.util.Pair<U3.q.a, java.lang.Integer> m(U3.q.a[] r3, int r4) {
            r0 = 0
        L1:
            int r1 = r3.length
            if (r0 >= r1) goto L1a
            r1 = r3[r0]
            if (r1 == 0) goto L17
            z3.N r2 = r1.f22040a
            int r2 = r2.f86552c
            if (r2 != r4) goto L17
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            android.util.Pair r3 = android.util.Pair.create(r1, r3)
            return r3
        L17:
            int r0 = r0 + 1
            goto L1
        L1a:
            r3 = 0
            return r3
    }

    public static int n(p509z3.r r2, java.lang.String r3, boolean r4) {
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L10
            java.lang.String r0 = r2.f86905d
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L10
            r2 = 4
            return r2
        L10:
            java.lang.String r3 = p(r3)
            java.lang.String r2 = r2.f86905d
            java.lang.String r2 = p(r2)
            r0 = 0
            if (r2 == 0) goto L48
            if (r3 != 0) goto L20
            goto L48
        L20:
            boolean r4 = r2.startsWith(r3)
            if (r4 != 0) goto L46
            boolean r4 = r3.startsWith(r2)
            if (r4 == 0) goto L2d
            goto L46
        L2d:
            int r4 = C3.d0.f1720a
            java.lang.String r4 = "-"
            r1 = 2
            java.lang.String[] r2 = r2.split(r4, r1)
            r2 = r2[r0]
            java.lang.String[] r3 = r3.split(r4, r1)
            r3 = r3[r0]
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L45
            return r1
        L45:
            return r0
        L46:
            r2 = 3
            return r2
        L48:
            if (r4 == 0) goto L4e
            if (r2 != 0) goto L4e
            r2 = 1
            return r2
        L4e:
            return r0
    }

    public static java.lang.String p(java.lang.String r1) {
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L10
            java.lang.String r0 = "und"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto Lf
            goto L10
        Lf:
            return r1
        L10:
            r1 = 0
            return r1
    }

    public static boolean q(U3.n.d r2, int r3, p509z3.r r4) {
            r0 = r3 & 3584(0xe00, float:5.022E-42)
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            z3.P$a r2 = r2.w
            boolean r0 = r2.f86637c
            if (r0 == 0) goto L11
            r0 = r3 & 2048(0x800, float:2.87E-42)
            if (r0 != 0) goto L11
            return r1
        L11:
            boolean r2 = r2.f86636b
            r0 = 1
            if (r2 == 0) goto L2f
            int r2 = r4.f86888J
            if (r2 != 0) goto L21
            int r2 = r4.f86889K
            if (r2 == 0) goto L1f
            goto L21
        L1f:
            r2 = r1
            goto L22
        L21:
            r2 = r0
        L22:
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L28
            r3 = r0
            goto L29
        L28:
            r3 = r1
        L29:
            if (r2 == 0) goto L2f
            if (r3 == 0) goto L2e
            goto L2f
        L2e:
            return r1
        L2f:
            return r0
    }

    public static U3.q.a r(R3.T r13, int[][] r14, U3.n.d r15) throws I3.C1290k {
            z3.P$a r0 = r15.w
            int r0 = r0.f86635a
            r1 = 2
            r2 = 0
            if (r0 != r1) goto L9
            goto L57
        L9:
            r0 = 0
            r1 = r0
            r4 = r1
            r3 = r2
            r5 = r3
        Le:
            int r6 = r13.f16696a
            if (r1 >= r6) goto L55
            z3.N r6 = r13.a(r1)
            r7 = r14[r1]
            r8 = r0
        L19:
            int r9 = r6.f86550a
            if (r8 >= r9) goto L52
            r9 = r7[r8]
            boolean r10 = r15.f21985B0
            boolean r9 = androidx.media3.exoplayer.k.c(r9, r10)
            if (r9 == 0) goto L4f
            z3.r[] r9 = r6.f86553d
            r9 = r9[r8]
            U3.n$c r10 = new U3.n$c
            r11 = r7[r8]
            r10.<init>(r9, r11)
            if (r5 == 0) goto L4c
            Uf.v$a r9 = Uf.AbstractC2495v.f22895a
            boolean r11 = r5.f21963b
            boolean r12 = r10.f21963b
            Uf.v r9 = r9.c(r12, r11)
            boolean r11 = r10.f21962a
            boolean r12 = r5.f21962a
            Uf.v r9 = r9.c(r11, r12)
            int r9 = r9.e()
            if (r9 <= 0) goto L4f
        L4c:
            r3 = r6
            r4 = r8
            r5 = r10
        L4f:
            int r8 = r8 + 1
            goto L19
        L52:
            int r1 = r1 + 1
            goto Le
        L55:
            if (r3 != 0) goto L58
        L57:
            return r2
        L58:
            U3.q$a r13 = new U3.q$a
            int[] r14 = new int[]{r4}
            r13.<init>(r3, r14)
            return r13
    }

    public static android.util.Pair s(int r18, U3.t.a r19, int[][][] r20, U3.n.g.a r21, java.util.Comparator r22) {
            r0 = r19
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r3 = 0
        L8:
            int r4 = r0.f22043a
            if (r3 >= r4) goto L90
            int[] r4 = r0.f22044b
            r4 = r4[r3]
            r5 = r18
            if (r5 != r4) goto L88
            R3.T[] r4 = r0.f22045c
            r4 = r4[r3]
            r6 = 0
        L19:
            int r7 = r4.f16696a
            if (r6 >= r7) goto L88
            z3.N r7 = r4.a(r6)
            r8 = r20[r3]
            r8 = r8[r6]
            r9 = r21
            Uf.l0 r8 = r9.a(r3, r7, r8)
            int r7 = r7.f86550a
            boolean[] r10 = new boolean[r7]
            r11 = 0
        L30:
            if (r11 >= r7) goto L83
            java.lang.Object r12 = r8.get(r11)
            U3.n$g r12 = (U3.n.g) r12
            int r13 = r12.a()
            boolean r14 = r10[r11]
            if (r14 != 0) goto L7e
            if (r13 != 0) goto L43
            goto L7e
        L43:
            r14 = 1
            if (r13 != r14) goto L4b
            Uf.l0 r12 = Uf.E.E(r12)
            goto L7b
        L4b:
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            r13.add(r12)
            int r15 = r11 + 1
        L55:
            if (r15 >= r7) goto L7a
            java.lang.Object r16 = r8.get(r15)
            r17 = r14
            r14 = r16
            U3.n$g r14 = (U3.n.g) r14
            int r2 = r14.a()
            r0 = 2
            if (r2 != r0) goto L73
            boolean r0 = r12.e(r14)
            if (r0 == 0) goto L73
            r13.add(r14)
            r10[r15] = r17
        L73:
            int r15 = r15 + 1
            r0 = r19
            r14 = r17
            goto L55
        L7a:
            r12 = r13
        L7b:
            r1.add(r12)
        L7e:
            int r11 = r11 + 1
            r0 = r19
            goto L30
        L83:
            int r6 = r6 + 1
            r0 = r19
            goto L19
        L88:
            r9 = r21
            int r3 = r3 + 1
            r0 = r19
            goto L8
        L90:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L98
            r0 = 0
            return r0
        L98:
            r0 = r22
            java.lang.Object r0 = java.util.Collections.max(r1, r0)
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            int[] r1 = new int[r1]
            r2 = 0
        La7:
            int r3 = r0.size()
            if (r2 >= r3) goto Lba
            java.lang.Object r3 = r0.get(r2)
            U3.n$g r3 = (U3.n.g) r3
            int r3 = r3.f22016c
            r1[r2] = r3
            int r2 = r2 + 1
            goto La7
        Lba:
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            U3.n$g r0 = (U3.n.g) r0
            U3.q$a r2 = new U3.q$a
            z3.N r3 = r0.f22015b
            r2.<init>(r3, r1)
            int r0 = r0.f22014a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            android.util.Pair r0 = android.util.Pair.create(r2, r0)
            return r0
    }

    @Override // U3.v
    public final p509z3.P a() {
            r1 = this;
            java.lang.Object r0 = r1.f21932c
            monitor-enter(r0)
            U3.n$d r1 = r1.f21935f     // Catch: java.lang.Throwable -> L7
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
            return r1
        L7:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
            throw r1
    }

    @Override // U3.v
    public final androidx.media3.exoplayer.k.a b() {
            r0 = this;
            return r0
    }

    @Override // U3.v
    public final void d() {
            r4 = this;
            java.lang.Object r0 = r4.f21932c
            monitor-enter(r0)
            java.lang.Thread r1 = r4.f21936g     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L18
            java.lang.Thread r2 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L16
            if (r1 != r2) goto Lf
            r1 = 1
            goto L10
        Lf:
            r1 = 0
        L10:
            java.lang.String r2 = "DefaultTrackSelector is accessed on the wrong thread."
            F3.m.x(r2, r1)     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r4 = move-exception
            goto L3d
        L18:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 32
            if (r0 < r1) goto L39
            W3.j r0 = r4.f21937h
            if (r0 == 0) goto L39
            android.media.Spatializer r1 = r0.f24737a
            r2 = 0
            if (r1 == 0) goto L37
            W3.j$a r3 = r0.f24740d
            if (r3 == 0) goto L37
            android.os.Handler r0 = r0.f24739c
            if (r0 != 0) goto L31
            goto L37
        L31:
            W3.g.a(r1, r3)
            r0.removeCallbacksAndMessages(r2)
        L37:
            r4.f21937h = r2
        L39:
            super.d()
            return
        L3d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            throw r4
    }

    @Override // U3.v
    public final void f(p509z3.C7043f r2) {
            r1 = this;
            z3.f r0 = r1.f21938i
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L9
            return
        L9:
            r1.f21938i = r2
            r1.o()
            return
    }

    @Override // U3.v
    public final void g(p509z3.P r4) {
            r3 = this;
            boolean r0 = r4 instanceof U3.n.d
            if (r0 == 0) goto La
            r0 = r4
            U3.n$d r0 = (U3.n.d) r0
            r3.t(r0)
        La:
            U3.n$d$a r0 = new U3.n$d$a
            java.lang.Object r1 = r3.f21932c
            monitor-enter(r1)
            U3.n$d r2 = r3.f21935f     // Catch: java.lang.Throwable -> L21
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L21
            r0.<init>(r2)
            r0.d(r4)
            U3.n$d r4 = new U3.n$d
            r4.<init>(r0)
            r3.t(r4)
            return
        L21:
            r3 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L21
            throw r3
    }

    public final void o() {
            r3 = this;
            java.lang.Object r0 = r3.f21932c
            monitor-enter(r0)
            U3.n$d r1 = r3.f21935f     // Catch: java.lang.Throwable -> L19
            boolean r1 = r1.f21984A0     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L1b
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L19
            r2 = 32
            if (r1 < r2) goto L1b
            W3.j r1 = r3.f21937h     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L1b
            boolean r1 = r1.f24738b     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L1b
            r1 = 1
            goto L1c
        L19:
            r3 = move-exception
            goto L2b
        L1b:
            r1 = 0
        L1c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L2a
            androidx.media3.exoplayer.d r3 = r3.f22049a
            if (r3 == 0) goto L2a
            C3.t r3 = r3.f31798h
            r0 = 10
            r3.sendEmptyMessage(r0)
        L2a:
            return
        L2b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r3
    }

    public final void t(U3.n.d r3) {
            r2 = this;
            java.lang.Object r0 = r2.f21932c
            monitor-enter(r0)
            U3.n$d r1 = r2.f21935f     // Catch: java.lang.Throwable -> L27
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Throwable -> L27
            r2.f21935f = r3     // Catch: java.lang.Throwable -> L27
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            if (r1 != 0) goto L26
            boolean r3 = r3.f21984A0
            if (r3 == 0) goto L1b
            android.content.Context r3 = r2.f21933d
            if (r3 != 0) goto L1b
            java.lang.String r3 = "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument."
            C3.C1005x.g(r3)
        L1b:
            androidx.media3.exoplayer.d r2 = r2.f22049a
            if (r2 == 0) goto L26
            C3.t r2 = r2.f31798h
            r3 = 10
            r2.sendEmptyMessage(r3)
        L26:
            return
        L27:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            throw r2
    }
}
