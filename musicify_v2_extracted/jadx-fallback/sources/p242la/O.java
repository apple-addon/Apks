package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N8.d f63686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f63687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<java.lang.String, java.lang.Boolean> f63688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f63689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p242la.C5328d f63691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f63693h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f63694j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f63695k;
    public final /* synthetic */ p268mh.C5525w l;

    public O(N8.d r1, com.apple.android.music.mediaapi.models.MediaEntity r2, java.util.Map<java.lang.String, java.lang.Boolean> r3, com.apple.android.music.profiles2.ArtistViewModel r4, java.lang.String r5, p242la.C5328d r6, java.lang.String r7, p308oi.a<kotlin.Unit> r8, boolean r9, boolean r10, p268mh.C5525w r11) {
            r0 = this;
            r0.<init>()
            r0.f63686a = r1
            r0.f63687b = r2
            r0.f63688c = r3
            r0.f63689d = r4
            r0.f63690e = r5
            r0.f63691f = r6
            r0.f63692g = r7
            r0.f63693h = r8
            r0.f63694j = r9
            r0.f63695k = r10
            r0.l = r11
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r25, p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
            r24 = this;
            r0 = r24
            r1 = r25
            U.d r1 = (U.InterfaceC2404d) r1
            r6 = r26
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            r2 = r27
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$item"
            kotlin.jvm.internal.l.g(r1, r3)
            r1 = r2 & 17
            r2 = 16
            if (r1 != r2) goto L29
            boolean r1 = r6.j()
            if (r1 != 0) goto L24
            goto L29
        L24:
            r6.I()
            goto L132
        L29:
            N8.d r1 = r0.f63686a
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r0.f63687b
            java.util.Map<java.lang.String, java.lang.Boolean> r3 = r0.f63688c
            r4 = 0
            p242la.I.d(r1, r2, r3, r6, r4)
            com.apple.android.music.profiles2.ArtistViewModel r1 = r0.f63689d
            z0.t0 r1 = p242la.I.m(r1, r6)
            boolean r19 = Rb.I.d(r6)
            java.lang.String r9 = r2.getImageUrl()
            java.lang.String r13 = r2.getTitle()
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r17 = r1.booleanValue()
            boolean r18 = p242la.C5335f0.C(r2)
            r1 = -792938007(0xffffffffd0bcb9e9, float:-2.5330403E10)
            r6.P(r1)
            la.d r1 = r0.f63691f
            boolean r3 = r6.O(r1)
            boolean r5 = r6.C(r2)
            r3 = r3 | r5
            java.lang.Object r5 = r6.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto L6e
            if (r5 != r7) goto L77
        L6e:
            Ba.u r5 = new Ba.u
            r3 = 3
            r5.<init>(r1, r3, r2)
            r6.t(r5)
        L77:
            r14 = r5
            oi.a r14 = (p308oi.a) r14
            r6.J()
            r3 = -792935927(0xffffffffd0bcc209, float:-2.5334663E10)
            r6.P(r3)
            boolean r3 = r6.O(r1)
            boolean r5 = r6.C(r2)
            r3 = r3 | r5
            java.lang.Object r5 = r6.A()
            if (r3 != 0) goto L94
            if (r5 != r7) goto L9d
        L94:
            F7.z r5 = new F7.z
            r3 = 4
            r5.<init>(r1, r3, r2)
            r6.t(r5)
        L9d:
            r15 = r5
            oi.a r15 = (p308oi.a) r15
            r6.J()
            r3 = -792933715(0xffffffffd0bccaad, float:-2.5339193E10)
            r6.P(r3)
            boolean r3 = r6.O(r1)
            boolean r5 = r6.C(r2)
            r3 = r3 | r5
            java.lang.Object r5 = r6.A()
            if (r3 != 0) goto Lba
            if (r5 != r7) goto Lc3
        Lba:
            F7.G r5 = new F7.G
            r3 = 2
            r5.<init>(r1, r3, r2)
            r6.t(r5)
        Lc3:
            r16 = r5
            oi.a r16 = (p308oi.a) r16
            r6.J()
            la.v0 r3 = new la.v0
            java.lang.String r1 = r0.f63692g
            oi.a<kotlin.Unit> r2 = r0.f63693h
            r8 = 0
            r10 = 0
            r11 = 0
            java.lang.String r12 = r0.f63690e
            r22 = 13
            r20 = r1
            r21 = r2
            r7 = r3
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            z0.T r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r1 = r6.y(r1)
            android.content.res.Configuration r1 = (android.content.res.Configuration) r1
            int r1 = r1.screenWidthDp
            float r1 = (float) r1
            boolean r2 = r0.f63694j
            if (r2 == 0) goto Lf1
            r5 = 1056964608(0x3f000000, float:0.5)
            goto Lf3
        Lf1:
            r5 = 1065353216(0x3f800000, float:1.0)
        Lf3:
            float r1 = r1 * r5
            boolean r5 = r0.f63695k
            mh.w r0 = r0.l
            if (r5 == 0) goto L10d
            r2 = 1189263256(0x46e2b798, float:29019.797)
            r6.P(r2)
            la.i2 r5 = p242la.i2.Landscape
            r7 = 3072(0xc00, float:4.305E-42)
            r2 = r0
            r4 = r1
            p242la.T0.h(r2, r3, r4, r5, r6, r7)
            r6.J()
            goto L132
        L10d:
            r23 = r2
            r2 = r0
            r0 = r23
            if (r0 == 0) goto L126
            r0 = 1189514201(0x46e68bd9, float:29509.924)
            r6.P(r0)
            la.i2 r5 = p242la.i2.Portrait
            r7 = 3072(0xc00, float:4.305E-42)
            r4 = r1
            p242la.T0.h(r2, r3, r4, r5, r6, r7)
            r6.J()
            goto L132
        L126:
            r0 = -792904695(0xffffffffd0bd3c09, float:-2.5398626E10)
            r6.P(r0)
            p242la.C0.f(r3, r2, r1, r6, r4)
            r6.J()
        L132:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
