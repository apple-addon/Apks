package p024b0;

/* JADX INFO: renamed from: b0.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3020l0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f34589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l f34590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f34591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34595h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34596j;

    public /* synthetic */ C3020l0(java.lang.String r2, boolean r3, java.util.Set r4, p308oi.l r5, com.apple.android.music.mediaapi.models.MediaEntity[] r6, p308oi.a r7, p308oi.a r8, int r9) {
            r1 = this;
            r0 = 1
            r1.f34588a = r0
            r1.<init>()
            r1.f34592e = r2
            r1.f34589b = r3
            r1.f34593f = r4
            r1.f34590c = r5
            r1.f34594g = r6
            r1.f34595h = r7
            r1.f34596j = r8
            r1.f34591d = r9
            return
    }

    public /* synthetic */ C3020l0(p311p0.p0 r2, p024b0.U0 r3, boolean r4, p308oi.l r5, E1.L r6, E1.B r7, O1.c r8, int r9) {
            r1 = this;
            r0 = 0
            r1.f34588a = r0
            r1.<init>()
            r1.f34592e = r2
            r1.f34593f = r3
            r1.f34589b = r4
            r1.f34590c = r5
            r1.f34594g = r6
            r1.f34595h = r7
            r1.f34596j = r8
            r1.f34591d = r9
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r12, java.lang.Object r13) {
            r11 = this;
            int r0 = r11.f34588a
            switch(r0) {
                case 0: goto L38;
                default: goto L5;
            }
        L5:
            r8 = r12
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Integer r13 = (java.lang.Integer) r13
            r13.intValue()
            int r12 = r11.f34591d
            r12 = r12 | 1
            int r9 = com.apple.android.music.library3.librarypin.o.m(r12)
            java.lang.Object r12 = r11.f34592e
            r1 = r12
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = r11.f34589b
            java.lang.Object r12 = r11.f34593f
            r3 = r12
            java.util.Set r3 = (java.util.Set) r3
            oi.l r4 = r11.f34590c
            java.lang.Object r12 = r11.f34594g
            r5 = r12
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r5
            java.lang.Object r12 = r11.f34595h
            r6 = r12
            oi.a r6 = (p308oi.a) r6
            java.lang.Object r11 = r11.f34596j
            r7 = r11
            oi.a r7 = (p308oi.a) r7
            p221k8.M0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L38:
            z0.n r12 = (p506z0.InterfaceC6988n) r12
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            r0 = r13 & 3
            r1 = 2
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L49
            r0 = r2
            goto L4a
        L49:
            r0 = r3
        L4a:
            r13 = r13 & r2
            boolean r13 = r12.s(r13, r0)
            if (r13 == 0) goto L108
            b0.w0 r4 = new b0.w0
            java.lang.Object r13 = r11.f34593f
            r5 = r13
            b0.U0 r5 = (p024b0.U0) r5
            java.lang.Object r13 = r11.f34596j
            r9 = r13
            O1.c r9 = (O1.c) r9
            int r10 = r11.f34591d
            oi.l r6 = r11.f34590c
            java.lang.Object r13 = r11.f34594g
            r7 = r13
            E1.L r7 = (E1.L) r7
            java.lang.Object r13 = r11.f34595h
            r8 = r13
            E1.B r8 = (E1.B) r8
            r4.<init>(r5, r6, r7, r8, r9, r10)
            O0.i$a r13 = O0.i.a.f14365a
            long r0 = r12.m()
            int r0 = java.lang.Long.hashCode(r0)
            z0.J0 r1 = r12.q()
            O0.i r13 = O0.h.c(r13, r12)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r7 = r12.k()
            if (r7 == 0) goto L103
            r12.G()
            boolean r7 = r12.g()
            if (r7 == 0) goto L9a
            r12.H(r6)
            goto L9d
        L9a:
            r12.r()
        L9d:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r6, r12)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r1, r4, r12)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r12, r0, r1)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r12, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r13, r0, r12)
            r12.u()
            b0.G0 r13 = r5.a()
            b0.G0 r0 = p024b0.G0.None
            boolean r1 = r11.f34589b
            if (r13 == r0) goto Ldd
            m1.A r13 = r5.c()
            if (r13 == 0) goto Ldd
            m1.A r13 = r5.c()
            kotlin.jvm.internal.l.d(r13)
            boolean r13 = r13.b()
            if (r13 == 0) goto Ldd
            if (r1 == 0) goto Ldd
            goto Lde
        Ldd:
            r2 = r3
        Lde:
            java.lang.Object r11 = r11.f34592e
            p0.p0 r11 = (p311p0.p0) r11
            p024b0.B0.c(r11, r2, r12, r3)
            b0.G0 r13 = r5.a()
            b0.G0 r0 = p024b0.G0.Cursor
            if (r13 != r0) goto Lfc
            if (r1 == 0) goto Lfc
            r13 = -714666198(0xffffffffd5670f2a, float:-1.587827E13)
            r12.P(r13)
            p024b0.B0.d(r11, r12, r3)
        Lf8:
            r12.J()
            goto L10b
        Lfc:
            r11 = -747377894(0xffffffffd373eb1a, float:-1.0476214E12)
            r12.P(r11)
            goto Lf8
        L103:
            Nj.K.g()
            r11 = 0
            throw r11
        L108:
            r12.I()
        L10b:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
