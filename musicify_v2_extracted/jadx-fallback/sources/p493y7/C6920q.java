package p493y7;

/* JADX INFO: renamed from: y7.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6920q implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U4.e<D7.p> f85044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Wb.s f85045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Sb.C2332z5 f85046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Sb.B5 f85047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f85048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D7.q f85049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ D7.r f85050g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p493y7.H, kotlin.Unit> f85051h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<D7.n, D7.d, kotlin.Unit> f85052j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<D7.n, D7.g, kotlin.Unit> f85053k;
    public final /* synthetic */ p506z0.InterfaceC7000t0 l;

    public C6920q(U4.e r1, Wb.s r2, Sb.C2332z5 r3, Sb.B5 r4, boolean r5, D7.q r6, D7.r r7, p308oi.l r8, p308oi.p r9, p308oi.p r10, p506z0.InterfaceC7000t0 r11) {
            r0 = this;
            r0.<init>()
            r0.f85044a = r1
            r0.f85045b = r2
            r0.f85046c = r3
            r0.f85047d = r4
            r0.f85048e = r5
            r0.f85049f = r6
            r0.f85050g = r7
            r0.f85051h = r8
            r0.f85052j = r9
            r0.f85053k = r10
            r0.l = r11
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(U.InterfaceC2404d r20, java.lang.Integer r21, p506z0.InterfaceC6988n r22, java.lang.Integer r23) {
            r19 = this;
            r0 = r19
            r1 = r20
            U.d r1 = (U.InterfaceC2404d) r1
            r2 = r21
            java.lang.Number r2 = (java.lang.Number) r2
            int r10 = r2.intValue()
            r6 = r22
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            r2 = r23
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$items"
            kotlin.jvm.internal.l.g(r1, r3)
            r3 = r2 & 6
            r4 = 2
            if (r3 != 0) goto L2f
            boolean r3 = r6.O(r1)
            if (r3 == 0) goto L2c
            r3 = 4
            goto L2d
        L2c:
            r3 = r4
        L2d:
            r3 = r3 | r2
            goto L30
        L2f:
            r3 = r2
        L30:
            r2 = r2 & 48
            if (r2 != 0) goto L40
            boolean r2 = r6.e(r10)
            if (r2 == 0) goto L3d
            r2 = 32
            goto L3f
        L3d:
            r2 = 16
        L3f:
            r3 = r3 | r2
        L40:
            r2 = r3 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            if (r2 != r5) goto L52
            boolean r2 = r6.j()
            if (r2 != 0) goto L4d
            goto L52
        L4d:
            r6.I()
            goto L2a7
        L52:
            U4.e<D7.p> r2 = r0.f85044a
            U4.e$a r5 = r2.f22066c
            Qj.y0 r7 = r5.f32667j
        L58:
            java.lang.Object r8 = r7.getValue()
            r9 = r8
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            r9.getClass()
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            boolean r8 = r7.compareAndSet(r8, r9)
            if (r8 == 0) goto L58
            r7 = 1
            r5.f32665h = r7
            r5.f32666i = r10
            java.lang.String r8 = android.os.Build.ID
            if (r8 == 0) goto L93
            java.lang.String r8 = "Paging"
            boolean r4 = android.util.Log.isLoggable(r8, r4)
            if (r4 == 0) goto L93
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r8 = "Accessing item index["
            r4.<init>(r8)
            r4.append(r10)
            r8 = 93
            r4.append(r8)
            java.lang.String r4 = r4.toString()
            java.lang.String r8 = "message"
            kotlin.jvm.internal.l.g(r4, r8)
        L93:
            androidx.paging.F$b r4 = r5.f32659b
            if (r4 == 0) goto La0
            androidx.paging.S<T> r8 = r5.f32661d
            androidx.paging.o0$a r8 = r8.a(r10)
            r4.a(r8)
        La0:
            androidx.paging.S<T> r4 = r5.f32661d
            if (r10 < 0) goto L2b9
            int r8 = r4.getSize()
            if (r10 >= r8) goto L2bc
            int r8 = r4.f32601c
            int r8 = r10 - r8
            if (r8 < 0) goto Lb8
            int r9 = r4.f32600b
            if (r8 < r9) goto Lb5
            goto Lb8
        Lb5:
            r4.getItem(r8)
        Lb8:
            Qj.y0 r5 = r5.f32667j
        Lba:
            java.lang.Object r4 = r5.getValue()
            r8 = r4
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            r8.getClass()
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            boolean r4 = r5.compareAndSet(r4, r8)
            if (r4 == 0) goto Lba
            z0.C0 r2 = r2.f22067d
            java.lang.Object r2 = r2.getValue()
            T4.B r2 = (T4.B) r2
            java.lang.Object r2 = r2.get(r10)
            D7.p r2 = (D7.p) r2
            boolean r4 = r2 instanceof D7.p.b
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            O0.i$a r8 = O0.i.a.f14365a
            if (r4 == 0) goto L179
            r4 = -1582951687(0xffffffffa1a612f9, float:-1.125362E-18)
            r6.P(r4)
            r4 = r2
            D7.p$b r4 = (D7.p.b) r4
            D7.h r9 = r4.f2734a
            D7.n r9 = r9.f2693c
            java.lang.String r9 = r9.f2711a
            r11 = -1436528086(0xffffffffaa60522a, float:-1.9923703E-13)
            r6.P(r11)
            boolean r9 = r6.O(r9)
            z0.t0 r11 = r0.l
            java.lang.Object r12 = r6.A()
            if (r9 != 0) goto L105
            if (r12 != r5) goto L114
        L105:
            b9.h r5 = new b9.h
            D7.p$b r2 = (D7.p.b) r2
            r9 = 2
            r5.<init>(r11, r9, r2)
            z0.M r12 = C4.f.f(r5)
            r6.t(r12)
        L114:
            z0.D1 r12 = (p506z0.D1) r12
            r6.J()
            U4.e<D7.p> r2 = r0.f85044a
            z0.C0 r2 = r2.f22067d
            java.lang.Object r2 = r2.getValue()
            T4.B r2 = (T4.B) r2
            int r2 = r2.d()
            int r2 = r2 - r7
            if (r10 != r2) goto L12b
            goto L12c
        L12b:
            r7 = 0
        L12c:
            D7.h r2 = r4.f2734a
            boolean r2 = r2.f2696f
            if (r7 == 0) goto L136
            Sb.A5$a r2 = Sb.A5.a.f19343a
        L134:
            r9 = r3
            goto L13e
        L136:
            if (r2 == 0) goto L13b
            Sb.A5$c r2 = Sb.A5.c.f19345a
            goto L134
        L13b:
            Sb.A5$b r2 = Sb.A5.b.f19344a
            goto L134
        L13e:
            O0.i r3 = U.InterfaceC2404d.b(r1, r8)
            D7.h r4 = r4.f2734a
            java.lang.Object r1 = r12.getValue()
            r5 = r1
            D7.u r5 = (D7.u) r5
            Wb.s r7 = r0.f85045b
            Sb.z5 r8 = r0.f85046c
            r11 = r9
            Sb.B5 r9 = r0.f85047d
            r12 = r11
            boolean r11 = r0.f85048e
            r13 = r12
            D7.q r12 = r0.f85049f
            r14 = r13
            D7.r r13 = r0.f85050g
            r15 = r14
            oi.l<y7.H, kotlin.Unit> r14 = r0.f85051h
            r16 = r15
            oi.p<D7.n, D7.d, kotlin.Unit> r15 = r0.f85052j
            oi.p<D7.n, D7.g, kotlin.Unit> r0 = r0.f85053k
            int r1 = r16 << 18
            r16 = 29360128(0x1c00000, float:7.052966E-38)
            r18 = r1 & r16
            r16 = r0
            r17 = r6
            r6 = r2
            p493y7.C6916m.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r6 = r17
            r6.J()
            goto L2a7
        L179:
            boolean r3 = r2 instanceof D7.p.a
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r3 == 0) goto L1f3
            r3 = -1581322358(0xffffffffa1beef8a, float:-1.2938306E-18)
            r6.P(r3)
            r3 = -1436483350(0xffffffffaa6100ea, float:-1.9984332E-13)
            r6.P(r3)
            r3 = r2
            D7.p$a r3 = (D7.p.a) r3
            boolean r7 = r3.f2733c
            if (r7 == 0) goto L1a3
            O0.i r4 = S.C2062f1.e(r8, r4)
            float r7 = p493y7.G.f84908b
            O0.i r4 = S.C2062f1.f(r4, r7)
            O0.i r4 = U.InterfaceC2404d.b(r1, r4)
            E1.M.c(r4, r6)
        L1a3:
            r6.J()
            O0.i r1 = U.InterfaceC2404d.b(r1, r8)
            int r3 = r3.f2731a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r4 = 2132018279(0x7f140467, float:1.967486E38)
            java.lang.String r3 = O1.q.r(r4, r3, r6)
            Sb.z5 r4 = r0.f85046c
            r7 = -1436466935(0xffffffffaa614109, float:-2.0006578E-13)
            r6.P(r7)
            oi.l<y7.H, kotlin.Unit> r7 = r0.f85051h
            boolean r7 = r6.O(r7)
            boolean r8 = r6.C(r2)
            r7 = r7 | r8
            oi.l<y7.H, kotlin.Unit> r0 = r0.f85051h
            java.lang.Object r8 = r6.A()
            if (r7 != 0) goto L1d8
            if (r8 != r5) goto L1e3
        L1d8:
            com.apple.android.music.common.fragment.e r8 = new com.apple.android.music.common.fragment.e
            D7.p$a r2 = (D7.p.a) r2
            r5 = 2
            r8.<init>(r0, r2, r5)
            r6.t(r8)
        L1e3:
            r5 = r8
            oi.a r5 = (p308oi.a) r5
            r6.J()
            r7 = 0
            r2 = r1
            Sb.R0.a(r2, r3, r4, r5, r6, r7)
            r6.J()
            goto L2a7
        L1f3:
            boolean r3 = r2 instanceof D7.p.c
            if (r3 == 0) goto L29c
            r3 = -1580566423(0xffffffffa1ca7869, float:-1.3719925E-18)
            r6.P(r3)
            r3 = -1436459094(0xffffffffaa615faa, float:-2.0017205E-13)
            r6.P(r3)
            r3 = r2
            D7.p$c r3 = (D7.p.c) r3
            boolean r7 = r3.f2737c
            if (r7 == 0) goto L21b
            O0.i r4 = S.C2062f1.e(r8, r4)
            float r7 = p493y7.C6905b.f84944a
            O0.i r4 = S.C2062f1.f(r4, r7)
            O0.i r4 = U.InterfaceC2404d.b(r1, r4)
            E1.M.c(r4, r6)
        L21b:
            r6.J()
            O0.i r1 = U.InterfaceC2404d.b(r1, r8)
            D7.a r3 = r3.f2735a
            java.lang.String r4 = r3.f2674b
            java.lang.String r7 = r3.f2675c
            java.util.List<java.lang.String> r8 = r3.f2677e
            java.lang.Object r8 = p042bi.v.B0(r8)
            java.lang.String r8 = (java.lang.String) r8
            r9 = 0
            if (r8 == 0) goto L244
            java.lang.String r10 = r3.f2676d
            boolean r10 = r8.equals(r10)
            if (r10 != 0) goto L244
            java.lang.String r3 = r3.f2675c
            boolean r3 = r8.equals(r3)
            if (r3 != 0) goto L244
            goto L245
        L244:
            r8 = r9
        L245:
            r3 = 353794245(0x151678c5, float:3.038753E-26)
            r6.P(r3)
            if (r7 == 0) goto L25b
            if (r8 == 0) goto L25b
            java.lang.Object[] r3 = new java.lang.Object[]{r7, r8}
            r7 = 2132017919(0x7f1402ff, float:1.967413E38)
            java.lang.String r7 = O1.q.r(r7, r3, r6)
            goto L25e
        L25b:
            if (r7 != 0) goto L25e
            r7 = r8
        L25e:
            r6.J()
            Sb.z5 r3 = r0.f85046c
            r8 = -1436438551(0xffffffffaa61afe9, float:-2.0045046E-13)
            r6.P(r8)
            oi.l<y7.H, kotlin.Unit> r8 = r0.f85051h
            boolean r8 = r6.O(r8)
            boolean r9 = r6.C(r2)
            r8 = r8 | r9
            oi.l<y7.H, kotlin.Unit> r0 = r0.f85051h
            java.lang.Object r9 = r6.A()
            if (r8 != 0) goto L27e
            if (r9 != r5) goto L289
        L27e:
            b9.i r9 = new b9.i
            D7.p$c r2 = (D7.p.c) r2
            r5 = 6
            r9.<init>(r0, r5, r2)
            r6.t(r9)
        L289:
            oi.a r9 = (p308oi.a) r9
            r6.J()
            r8 = 48
            r2 = r1
            r5 = r7
            r7 = r6
            r6 = r9
            Sb.g6.a(r2, r3, r4, r5, r6, r7, r8)
            r6 = r7
            r6.J()
            goto L2a7
        L29c:
            if (r2 != 0) goto L2aa
            r0 = -1579593271(0xffffffffa1d951c9, float:-1.472614E-18)
            r6.P(r0)
            r6.J()
        L2a7:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L2aa:
            r0 = -1436537076(0xffffffffaa602f0c, float:-1.9911519E-13)
            r6.P(r0)
            r6.J()
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L2b9:
            r4.getClass()
        L2bc:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Index: "
            java.lang.String r2 = ", Size: "
            java.lang.StringBuilder r1 = J3.C1334e.c(r10, r1, r2)
            int r2 = r4.getSize()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }
}
