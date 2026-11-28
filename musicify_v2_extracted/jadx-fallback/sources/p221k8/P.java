package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f62117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> f62118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> f62119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N8.d f62120d;

    public P(com.apple.android.music.mediaapi.models.MediaEntity r1, p308oi.l<? super com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r2, p308oi.l<? super com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r3, N8.d r4) {
            r0 = this;
            r0.<init>()
            r0.f62117a = r1
            r0.f62118b = r2
            r0.f62119c = r3
            r0.f62120d = r4
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r12, p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r11 = this;
            U.d r12 = (U.InterfaceC2404d) r12
            r5 = r13
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r14 = (java.lang.Number) r14
            int r13 = r14.intValue()
            java.lang.String r14 = "$this$item"
            kotlin.jvm.internal.l.g(r12, r14)
            r12 = r13 & 17
            r13 = 16
            if (r12 != r13) goto L22
            boolean r12 = r5.j()
            if (r12 != 0) goto L1d
            goto L22
        L1d:
            r5.I()
            goto Lf5
        L22:
            com.apple.android.music.mediaapi.models.MediaEntity r12 = r11.f62117a
            java.lang.String r13 = r12.getArtworkBGColor()
            r14 = 0
            if (r13 == 0) goto L39
            int r13 = com.apple.android.music.utils.F.o(r13)
            long r0 = F3.m.c(r13)
            V0.y r13 = new V0.y
            r13.<init>(r0)
            goto L3a
        L39:
            r13 = r14
        L3a:
            r0 = 2132019475(0x7f140913, float:1.9677286E38)
            java.lang.String r1 = O1.q.s(r5, r0)
            r6 = 24576(0x6000, float:3.4438E-41)
            r7 = 45
            r0 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            Sb.Z3.a(r0, r1, r2, r3, r4, r5, r6, r7)
            java.lang.String r1 = r12.getImageUrl()
            int r3 = com.apple.android.music.utils.C4170q0.c(r12)
            java.lang.String r4 = r12.getTitle()
            r8 = r5
            java.lang.String r5 = r12.getSubtitle()
            r0 = 798680144(0x2f9ae450, float:2.8174663E-10)
            r8.P(r0)
            oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r0 = r11.f62118b
            boolean r2 = r8.O(r0)
            boolean r6 = r8.C(r12)
            r2 = r2 | r6
            java.lang.Object r6 = r8.A()
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != 0) goto L78
            if (r6 != r10) goto L81
        L78:
            b0.D r6 = new b0.D
            r2 = 1
            r6.<init>(r0, r2, r12)
            r8.t(r6)
        L81:
            oi.a r6 = (p308oi.a) r6
            r8.J()
            r0 = 798685427(0x2f9af8f3, float:2.8189326E-10)
            r8.P(r0)
            oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r0 = r11.f62119c
            boolean r2 = r8.O(r0)
            boolean r7 = r8.C(r12)
            r2 = r2 | r7
            java.lang.Object r7 = r8.A()
            if (r2 != 0) goto L9f
            if (r7 != r10) goto La7
        L9f:
            k8.N r7 = new k8.N
            r7.<init>(r12, r0)
            r8.t(r7)
        La7:
            oi.a r7 = (p308oi.a) r7
            r8.J()
            r0 = 0
            r9 = 0
            r2 = r13
            p221k8.c2.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r5 = r8
            O0.i$a r13 = O0.i.a.f14365a
            z0.E1 r0 = Rb.n.f17008c
            java.lang.Object r0 = r5.y(r0)
            bc.l r0 = (p036bc.l) r0
            float r0 = r0.f35823h
            O0.i r13 = S.C2062f1.f(r13, r0)
            E1.M.c(r13, r5)
            N8.d r11 = r11.f62120d
            if (r11 == 0) goto Lf5
            java.lang.String r13 = r12.getId()
            r0 = 798698194(0x2f9b2ad2, float:2.8224761E-10)
            r5.P(r0)
            boolean r0 = r5.C(r12)
            boolean r1 = r5.C(r11)
            r0 = r0 | r1
            java.lang.Object r1 = r5.A()
            if (r0 != 0) goto Le5
            if (r1 != r10) goto Led
        Le5:
            k8.O r1 = new k8.O
            r1.<init>(r12, r11, r14)
            r5.t(r1)
        Led:
            oi.p r1 = (p308oi.p) r1
            r5.J()
            p506z0.V.g(r13, r1, r5)
        Lf5:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
