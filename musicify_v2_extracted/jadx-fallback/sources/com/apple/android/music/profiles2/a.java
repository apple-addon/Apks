package com.apple.android.music.profiles2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f47941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p242la.C5328d f47942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.b f47943c;

    public a(com.apple.android.music.profiles2.ArtistViewModel r1, p242la.C5328d r2, com.apple.android.music.collection.mediaapi.controller.b r3) {
            r0 = this;
            r0.<init>()
            r0.f47941a = r1
            r0.f47942b = r2
            r0.f47943c = r3
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r23, java.lang.Integer r24) {
            r22 = this;
            r0 = r22
            r1 = 2
            r2 = r23
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            r3 = r24
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r3 = r3 & 3
            if (r3 != r1) goto L1f
            boolean r3 = r2.j()
            if (r3 != 0) goto L1a
            goto L1f
        L1a:
            r2.I()
            goto L218
        L1f:
            com.apple.android.music.profiles2.ArtistViewModel r3 = r0.f47941a
            Qj.x0 r4 = r3.getUiStateFlow()
            z0.t0 r4 = p333q3.b.c(r4, r2)
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.profiles2.d r4 = (com.apple.android.music.profiles2.d) r4
            boolean r5 = r4 instanceof com.apple.android.music.profiles2.d.b
            r6 = 0
            if (r5 == 0) goto L4a
            r0 = 531797377(0x1fb29581, float:7.5633266E-20)
            r2.P(r0)
            O0.i$a r0 = O0.i.a.f14365a
            java.lang.String r1 = "artist_details_loading_state"
            O0.i r0 = com.apple.android.music.utils.ExtensionsKt.b(r0, r1, r2)
            Sb.E1.a(r0, r2, r6, r6)
            r2.J()
            goto L218
        L4a:
            boolean r5 = r4 instanceof com.apple.android.music.profiles2.d.a
            r7 = 0
            if (r5 == 0) goto L61
            r0 = 532071231(0x1fb6c33f, float:7.7403006E-20)
            r2.P(r0)
            com.apple.android.music.profiles2.d$a r4 = (com.apple.android.music.profiles2.d.a) r4
            java.util.List<com.apple.android.music.mediaapi.models.Error> r0 = r4.f47951a
            Sb.C2189f1.d(r0, r7, r2, r6, r1)
            r2.J()
            goto L218
        L61:
            boolean r5 = r4 instanceof com.apple.android.music.profiles2.d.c
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            la.d r9 = r0.f47942b
            if (r5 == 0) goto L9c
            r0 = 532287673(0x1fba10b9, float:7.880173E-20)
            r2.P(r0)
            com.apple.android.music.profiles2.d$c r4 = (com.apple.android.music.profiles2.d.c) r4
            java.util.List<com.apple.android.music.mediaapi.models.Error> r0 = r4.f47953a
            r1 = -1091204262(0xffffffffbef58b5a, float:-0.4795788)
            r2.P(r1)
            boolean r1 = r2.O(r9)
            java.lang.Object r3 = r2.A()
            if (r1 != 0) goto L85
            if (r3 != r8) goto L8f
        L85:
            N5.Y r3 = new N5.Y
            r1 = 9
            r3.<init>(r9, r1)
            r2.t(r3)
        L8f:
            oi.a r3 = (p308oi.a) r3
            r2.J()
            Sb.C2189f1.d(r0, r3, r2, r6, r6)
            r2.J()
            goto L218
        L9c:
            boolean r5 = r4 instanceof com.apple.android.music.profiles2.d.C0559d
            if (r5 == 0) goto L223
            r5 = 532869295(0x1fc2f0af, float:8.2560373E-20)
            r2.P(r5)
            com.apple.android.music.profiles2.d$d r4 = (com.apple.android.music.profiles2.d.C0559d) r4
            com.apple.android.music.mediaapi.models.MediaEntity r14 = r4.f47958e
            com.apple.android.music.collection.mediaapi.controller.b r4 = r0.f47943c
            com.apple.android.music.collection.mediaapi.controller.b$a r5 = r4.s(r14)
            if (r5 == 0) goto Lbb
            com.apple.android.music.mediaapi.models.internals.Artwork r6 = r5.f38576a
            if (r6 == 0) goto Lbb
            java.lang.String r6 = r6.getUrl()
            goto Lbc
        Lbb:
            r6 = r7
        Lbc:
            la.m2 r10 = new la.m2
            if (r5 == 0) goto Lc3
            java.lang.String r11 = r5.f38578c
            goto Lc4
        Lc3:
            r11 = r7
        Lc4:
            r10.<init>(r6, r11)
            java.lang.String r11 = r14.getId()
            java.lang.Long r12 = r14.getPersistentId()
            r13 = -1091175612(0xffffffffbef5fb44, float:-0.48043263)
            r2.P(r13)
            boolean r13 = r2.C(r4)
            boolean r15 = r2.C(r14)
            r13 = r13 | r15
            boolean r15 = r2.C(r3)
            r13 = r13 | r15
            java.lang.Object r15 = r2.A()
            if (r13 != 0) goto Leb
            if (r15 != r8) goto Lf3
        Leb:
            la.B r15 = new la.B
            r15.<init>(r4, r14, r3, r7)
            r2.t(r15)
        Lf3:
            oi.p r15 = (p308oi.p) r15
            r2.J()
            p506z0.V.e(r11, r12, r6, r15, r2)
            java.lang.String r4 = r14.getId()
            r11 = -1091169018(0xffffffffbef61506, float:-0.48062915)
            r2.P(r11)
            boolean r11 = r2.O(r9)
            java.lang.Object r12 = r2.A()
            if (r11 != 0) goto L111
            if (r12 != r8) goto L11b
        L111:
            D0.g r12 = new D0.g
            r11 = 8
            r12.<init>(r9, r11)
            r2.t(r12)
        L11b:
            oi.l r12 = (p308oi.l) r12
            r2.J()
            p506z0.V.c(r4, r12, r2)
            Qj.x0 r3 = r3.getArtworkColorSchemeState()
            z0.t0 r3 = p333q3.b.c(r3, r2)
            java.lang.Object r3 = r3.getValue()
            r12 = r3
            la.a r12 = (p242la.C5319a) r12
            if (r12 != 0) goto L139
            r2.J()
            goto L218
        L139:
            java.lang.String r3 = r14.getId()
            java.lang.Long r4 = r14.getPersistentId()
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r14.getAttributes()
            if (r11 == 0) goto L14c
            java.util.Map r11 = r11.getEditorialArtwork()
            goto L14d
        L14c:
            r11 = r7
        L14d:
            com.apple.android.music.mediaapi.models.internals.Attributes r13 = r14.getAttributes()
            if (r13 == 0) goto L158
            com.apple.android.music.mediaapi.models.internals.Artwork r13 = r13.getHero()
            goto L159
        L158:
            r13 = r7
        L159:
            r15 = -1091158846(0xffffffffbef63cc2, float:-0.4809323)
            r2.P(r15)
            boolean r3 = r2.O(r3)
            boolean r4 = r2.O(r4)
            r3 = r3 | r4
            boolean r4 = r2.O(r11)
            r3 = r3 | r4
            boolean r4 = r2.O(r13)
            r3 = r3 | r4
            java.lang.Object r4 = r2.A()
            if (r3 != 0) goto L17a
            if (r4 != r8) goto L18c
        L17a:
            ai.t r3 = p223ka.d.f62653a
            java.lang.String r3 = "musicContentColorLogoTrimmed"
            com.apple.android.music.mediaapi.models.internals.Artwork r3 = ka.d.a.b(r14, r3)
            if (r3 == 0) goto L188
            java.lang.String r7 = r3.getUrl()
        L188:
            r2.t(r7)
            r4 = r7
        L18c:
            r21 = r4
            java.lang.String r21 = (java.lang.String) r21
            r2.J()
            mh.w r11 = Gj.f.m(r2)
            mh.w r15 = Gj.f.m(r2)
            androidx.lifecycle.g0 r3 = p393t3.a.a(r2)
            if (r3 == 0) goto L21b
            boolean r4 = r3 instanceof androidx.lifecycle.InterfaceC2919q
            if (r4 == 0) goto L1ad
            r4 = r3
            androidx.lifecycle.q r4 = (androidx.lifecycle.InterfaceC2919q) r4
            s3.a r4 = r4.getDefaultViewModelCreationExtras()
            goto L1af
        L1ad:
            s3.a$a r4 = p374s3.a.C0822a.f75177b
        L1af:
            kotlin.jvm.internal.H r7 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.viewmodel.FloatingElementsViewModel> r13 = com.apple.android.music.viewmodel.FloatingElementsViewModel.class
            vi.d r7 = r7.b(r13)
            androidx.lifecycle.b0 r3 = p393t3.b.a(r7, r3, r4, r2)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = (com.apple.android.music.viewmodel.FloatingElementsViewModel) r3
            r4 = -1091141636(0xffffffffbef67ffc, float:-0.4814452)
            r2.P(r4)
            boolean r4 = r2.C(r3)
            boolean r7 = r2.C(r12)
            r4 = r4 | r7
            boolean r7 = r2.O(r9)
            r4 = r4 | r7
            java.lang.Object r7 = r2.A()
            if (r4 != 0) goto L1d9
            if (r7 != r8) goto L1e1
        L1d9:
            com.apple.android.music.social.fragments.onboarding.v r7 = new com.apple.android.music.social.fragments.onboarding.v
            r7.<init>(r3, r12, r9, r1)
            r2.t(r7)
        L1e1:
            oi.l r7 = (p308oi.l) r7
            r2.J()
            p506z0.V.c(r12, r7, r2)
            z0.E1 r1 = Rb.n.l
            Rb.b r3 = Rb.C1874c.c(r12, r2)
            z0.P0 r1 = r1.b(r3)
            r20 = r10
            la.E r10 = new la.E
            com.apple.android.music.collection.mediaapi.controller.b r3 = r0.f47943c
            com.apple.android.music.profiles2.ArtistViewModel r4 = r0.f47941a
            la.d r13 = r0.f47942b
            r16 = r3
            r19 = r4
            r18 = r5
            r17 = r6
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r0 = -484006291(0xffffffffe326a66d, float:-3.0741518E21)
            r3 = 1
            H0.h r0 = H0.i.c(r0, r3, r10, r2)
            r3 = 56
            p506z0.F.a(r1, r0, r2, r3)
            r2.J()
        L218:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L21b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
        L223:
            r0 = -1091215913(0xffffffffbef55dd7, float:-0.47923157)
            r2.P(r0)
            r2.J()
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
    }
}
