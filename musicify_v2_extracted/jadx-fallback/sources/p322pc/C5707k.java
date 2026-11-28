package p322pc;

/* JADX INFO: renamed from: pc.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5707k implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f68511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f68512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f68513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f68514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f68515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f68516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f68517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f68518h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f68519j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f68520k;
    public final /* synthetic */ H0.h l;

    public C5707k(android.content.Context r1, boolean r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4, p506z0.InterfaceC7000t0 r5, boolean r6, java.lang.String r7, float r8, boolean r9, java.lang.String r10, H0.h r11) {
            r0 = this;
            r0.<init>()
            r0.f68511a = r1
            r0.f68512b = r2
            r0.f68513c = r3
            r0.f68514d = r4
            r0.f68515e = r5
            r0.f68516f = r6
            r0.f68517g = r7
            r0.f68518h = r8
            r0.f68519j = r9
            r0.f68520k = r10
            r0.l = r11
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r21, java.lang.Integer r22) {
            r20 = this;
            r0 = r20
            r3 = r21
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            r1 = r22
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r7 = 2
            if (r1 != r7) goto L1f
            boolean r1 = r3.j()
            if (r1 != 0) goto L1a
            goto L1f
        L1a:
            r3.I()
            goto L171
        L1f:
            z0.t0 r1 = r0.f68513c
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r8 = r1.booleanValue()
            z0.t0 r9 = r0.f68514d
            java.lang.Object r1 = r9.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r10 = r1.booleanValue()
            z0.t0 r1 = r0.f68515e
            java.lang.Object r1 = r1.getValue()
            r11 = r1
            mc.O$d r11 = (mc.O.d) r11
            java.lang.String r1 = "context"
            android.content.Context r2 = r0.f68511a
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "playbackInfo"
            kotlin.jvm.internal.l.g(r11, r1)
            r1 = 903788654(0x35deb86e, float:1.6593965E-6)
            r3.P(r1)
            X2.s$a r12 = X2.s.a.f25535a
            X2.a r1 = new X2.a
            r13 = 2131231569(0x7f080351, float:1.8079223E38)
            r1.<init>(r13)
            r2 = 6
            r14 = 0
            X2.s r15 = X2.C2701c.a(r12, r1, r14, r2)
            r1 = -652050046(0xffffffffd9228182, float:-2.8588338E15)
            r3.P(r1)
            java.lang.Object r1 = r3.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L77
            Qj.b0 r1 = p202ja.h1.a()
            r3.t(r1)
        L77:
            Qj.g r1 = (Qj.InterfaceC1832g) r1
            r3.J()
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r2 = p202ja.h1.f60831f
            java.lang.Object r4 = r2.get()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            if (r4 == 0) goto L8b
            boolean r2 = r4.booleanValue()
            goto Lb9
        L8b:
            Xj.c r4 = Nj.Y.f13596a
            Xj.b r4 = Xj.b.f26480b
            ja.g1 r5 = new ja.g1
            r5.<init>(r7, r14)
            java.lang.Object r4 = Nj.C1699g.d(r4, r5)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r5 = r4.booleanValue()
        L9e:
            boolean r6 = r2.compareAndSet(r14, r4)
            if (r6 == 0) goto La5
            goto Lab
        La5:
            java.lang.Object r6 = r2.get()
            if (r6 == 0) goto L9e
        Lab:
            java.lang.Object r2 = r2.get()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            if (r2 == 0) goto Lb8
            boolean r2 = r2.booleanValue()
            goto Lb9
        Lb8:
            r2 = r5
        Lb9:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r5 = 0
            r6 = 2
            r4 = r3
            r3 = 0
            z0.t0 r1 = C4.f.b(r1, r2, r3, r4, r5, r6)
            if (r8 == 0) goto L11a
            boolean r2 = r0.f68512b
            if (r2 == 0) goto L11a
            android.graphics.Bitmap r2 = r11.f65290g
            int r3 = android.os.Build.VERSION.SDK_INT
            r5 = 31
            if (r3 < r5) goto Lf4
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto Lf4
            if (r2 == 0) goto Lf4
            android.graphics.Bitmap r1 = r11.f65291h
            if (r1 == 0) goto Lf4
            X2.e r2 = new X2.e
            r2.<init>(r1)
            r1 = 4
            X2.s r15 = X2.C2701c.a(r12, r2, r14, r1)
            r4.J()
        Lf2:
            r10 = r15
            goto L13d
        Lf4:
            int r1 = r11.f65289f
            X2.a r2 = new X2.a
            r2.<init>(r13)
            long r5 = F3.m.c(r1)
            long r10 = F3.m.c(r1)
            f3.c r1 = new f3.c
            r1.<init>(r5, r10)
            X2.f r3 = new X2.f
            X2.F r5 = new X2.F
            r5.<init>(r1)
            r3.<init>(r5)
            X2.s r15 = X2.C2701c.a(r12, r2, r3, r7)
            r4.J()
            goto Lf2
        L11a:
            if (r10 == 0) goto L139
            X2.a r1 = new X2.a
            r1.<init>(r13)
            z0.E1 r2 = X2.j.f25520e
            java.lang.Object r2 = r4.y(r2)
            f3.a r2 = (p114f3.a) r2
            m3.a r2 = r2.f57844A
            X2.f r3 = new X2.f
            X2.F r5 = new X2.F
            r5.<init>(r2)
            r3.<init>(r5)
            X2.s r15 = X2.C2701c.a(r12, r1, r3, r7)
        L139:
            r4.J()
            goto Lf2
        L13d:
            X2.s r1 = p135g3.B.b(r12)
            r2 = r1
            g3.a r1 = p135g3.C4987a.f58548e
            r18 = r9
            pc.j r9 = new pc.j
            H0.h r3 = r0.l
            boolean r11 = r0.f68516f
            android.content.Context r12 = r0.f68511a
            java.lang.String r13 = r0.f68517g
            float r14 = r0.f68518h
            boolean r15 = r0.f68519j
            java.lang.String r0 = r0.f68520k
            r16 = r0
            r17 = r3
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r0 = -876189993(0xffffffffcbc666d7, float:-2.600491E7)
            r3 = 1
            H0.h r0 = H0.i.c(r0, r3, r9, r4)
            r3 = r4
            r4 = 384(0x180, float:5.38E-43)
            r5 = 0
            r19 = r2
            r2 = r0
            r0 = r19
            p135g3.f.a(r0, r1, r2, r3, r4, r5)
        L171:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
