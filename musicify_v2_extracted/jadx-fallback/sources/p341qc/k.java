package p341qc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements p308oi.q<p135g3.z, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f74209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f74210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f74211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f74212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f74213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f74214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f74215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ mc.O.c f74216h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f74217j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f74218k;
    public final /* synthetic */ boolean l;

    public k(float r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, mc.O.c r5, boolean r6, boolean r7, boolean r8, boolean r9, boolean r10, boolean r11) {
            r0 = this;
            r0.<init>()
            r0.f74209a = r2
            r0.f74210b = r3
            r0.f74211c = r1
            r0.f74212d = r6
            r0.f74213e = r4
            r0.f74214f = r7
            r0.f74215g = r8
            r0.f74216h = r5
            r0.f74217j = r9
            r0.f74218k = r10
            r0.l = r11
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p135g3.z r20, p506z0.InterfaceC6988n r21, java.lang.Integer r22) {
            r19 = this;
            r0 = r19
            r1 = r20
            g3.z r1 = (p135g3.z) r1
            r8 = r21
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            r2 = r22
            java.lang.Number r2 = (java.lang.Number) r2
            r2.intValue()
            java.lang.String r2 = "$this$Row"
            kotlin.jvm.internal.l.g(r1, r2)
            z0.E1 r2 = X2.j.f25517b
            java.lang.Object r2 = r8.y(r2)
            android.content.Context r2 = (android.content.Context) r2
            r3 = 368270297(0x15f35bd9, float:9.829183E-26)
            r8.P(r3)
            java.lang.String r11 = r0.f74209a
            boolean r3 = r8.O(r11)
            java.lang.Object r4 = r8.A()
            if (r3 != 0) goto L34
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r3) goto L5a
        L34:
            int r3 = r11.length()
            if (r3 <= 0) goto L45
            mc.O r3 = p263mc.O.f65263a
            r3.getClass()
            android.content.Intent r3 = p263mc.O.g(r2)
        L43:
            r4 = r3
            goto L57
        L45:
            mc.O r3 = p263mc.O.f65263a
            r3.getClass()
            java.lang.String r3 = "context"
            kotlin.jvm.internal.l.g(r2, r3)
            android.content.Intent r3 = new android.content.Intent
            java.lang.Class<com.apple.android.music.common.MainActivity> r4 = com.apple.android.music.common.MainActivity.class
            r3.<init>(r2, r4)
            goto L43
        L57:
            r8.t(r4)
        L5a:
            r13 = r4
            android.content.Intent r13 = (android.content.Intent) r13
            r8.J()
            java.lang.String r3 = r0.f74210b
            int r4 = r3.length()
            if (r4 != 0) goto L69
            r3 = 0
        L69:
            r4 = r3
            float r3 = p341qc.s.f74257c
            X2.s$a r12 = X2.s.a.f25535a
            a3.m r5 = p005a3.n.a(r13)
            X2.s r5 = G4.L.b(r12, r5)
            r6 = 2132017704(0x7f140228, float:1.9673694E38)
            java.lang.String r7 = r2.getString(r6)
            O1.f r6 = new O1.f
            r6.<init>(r3)
            r9 = 27648(0x6c00, float:3.8743E-41)
            r10 = 0
            float r3 = r0.f74211c
            r2 = r5
            r5 = 2131232650(0x7f08078a, float:1.8081415E38)
            p322pc.I.b(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            boolean r2 = r0.f74212d
            if (r2 == 0) goto Lc9
            r2 = -1467798147(0xffffffffa8832d7d, float:-1.4563649E-14)
            r8.P(r2)
            X2.s r2 = p135g3.B.c(r12)
            X2.s r6 = r1.a(r2)
            a3.m r7 = p005a3.n.a(r13)
            java.lang.String r3 = r0.f74213e
            r4 = 1
            boolean r5 = r0.f74214f
            r9 = 384(0x180, float:5.38E-43)
            r2 = r11
            p341qc.r.a(r2, r3, r4, r5, r6, r7, r8, r9)
            X2.s r2 = p135g3.B.a(r12)
            X2.s r7 = r1.a(r2)
            boolean r5 = r0.f74218k
            boolean r6 = r0.l
            boolean r2 = r0.f74215g
            mc.O$c r3 = r0.f74216h
            boolean r4 = r0.f74217j
            r9 = 0
            p341qc.r.c(r2, r3, r4, r5, r6, r7, r8, r9)
            r8.J()
            goto L104
        Lc9:
            r2 = r11
            r1 = -1466950080(0xffffffffa8901e40, float:-1.600033E-14)
            r8.P(r1)
            X2.s r1 = p135g3.B.a(r12)
            qc.j r9 = new qc.j
            boolean r3 = r0.f74218k
            boolean r4 = r0.l
            java.lang.String r11 = r0.f74213e
            boolean r12 = r0.f74214f
            boolean r14 = r0.f74215g
            mc.O$c r15 = r0.f74216h
            boolean r0 = r0.f74217j
            r16 = r0
            r10 = r2
            r17 = r3
            r18 = r4
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r0 = 988177706(0x3ae6652a, float:0.0017577757)
            r2 = 1
            H0.h r5 = H0.i.c(r0, r2, r9, r8)
            r7 = 3072(0xc00, float:4.305E-42)
            r6 = r8
            r8 = 6
            r3 = 0
            r4 = 0
            r2 = r1
            p135g3.j.a(r2, r3, r4, r5, r6, r7, r8)
            r8 = r6
            r8.J()
        L104:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
