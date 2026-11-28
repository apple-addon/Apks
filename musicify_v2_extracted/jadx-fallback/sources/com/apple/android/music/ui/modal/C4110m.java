package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4110m implements p308oi.q<H.U, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f50959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K.p1 f50960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.D1<java.lang.Float> f50961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p337q7.j f50962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ M0.q<p453w7.p0> f50963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50964f;

    public C4110m(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1, K.p1 r2, p506z0.D1 r3, p337q7.j r4, M0.q r5, p506z0.InterfaceC7000t0 r6) {
            r0 = this;
            r0.<init>()
            r0.f50959a = r1
            r0.f50960b = r2
            r0.f50961c = r3
            r0.f50962d = r4
            r0.f50963e = r5
            r0.f50964f = r6
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(H.U r17, p506z0.InterfaceC6988n r18, java.lang.Integer r19) {
            r16 = this;
            r0 = r16
            r1 = r17
            H.U r1 = (H.U) r1
            r6 = r18
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            r2 = r19
            java.lang.Number r2 = (java.lang.Number) r2
            r2.intValue()
            java.lang.String r2 = "$this$AnimatedVisibility"
            kotlin.jvm.internal.l.g(r1, r2)
            O0.i$a r1 = O0.i.a.f14365a
            S.e$l r2 = S.C2057e.f18733c
            O0.e$a r3 = O0.c.a.f14350m
            r4 = 0
            S.z r5 = S.C2099x.a(r2, r3, r6, r4)
            long r7 = r6.m()
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r6.q()
            O0.i r9 = O0.h.c(r1, r6)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r11 = r6.k()
            if (r11 == 0) goto L16f
            r6.G()
            boolean r11 = r6.g()
            if (r11 == 0) goto L4b
            r6.H(r10)
            goto L4e
        L4b:
            r6.r()
        L4e:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r11, r6)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r5, r6)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r6, r7, r8)
            o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r6, r7)
            o1.g$a$d r13 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r9, r13, r6)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r9 = r0.f50959a
            boolean r14 = r9.isFeatureInBeta()
            p453w7.C6574k.a(r14, r6, r4)
            K.p1 r14 = r0.f50960b
            r15 = 1
            O0.i r1 = K.i1.c(r1, r14, r15, r15)
            z0.D1<java.lang.Float> r14 = r0.f50961c
            java.lang.Object r14 = r14.getValue()
            java.lang.Number r14 = (java.lang.Number) r14
            float r14 = r14.floatValue()
            r17 = 0
            java.lang.String r12 = "<this>"
            kotlin.jvm.internal.l.g(r1, r12)
            I.c1 r12 = new I.c1
            r18 = r15
            r15 = 3
            r12.<init>(r15)
            O0.i r1 = V0.L.a(r1, r12)
            Ta.X r12 = new Ta.X
            r12.<init>(r14)
            O0.i r1 = S0.l.c(r1, r12)
            S.z r2 = S.C2099x.a(r2, r3, r6, r4)
            long r14 = r6.m()
            int r3 = java.lang.Long.hashCode(r14)
            z0.J0 r12 = r6.q()
            O0.i r1 = O0.h.c(r1, r6)
            z0.c r14 = r6.k()
            if (r14 == 0) goto L16b
            r6.G()
            boolean r14 = r6.g()
            if (r14 == 0) goto Lca
            r6.H(r10)
            goto Lcd
        Lca:
            r6.r()
        Lcd:
            p506z0.H1.c(r2, r11, r6)
            p506z0.H1.c(r12, r5, r6)
            F9.k.e(r3, r6, r8, r6, r7)
            p506z0.H1.c(r1, r13, r6)
            r1 = -709297408(0xffffffffd5b8fb00, float:-2.5423522E13)
            r6.P(r1)
            J9.a r1 = r9.getPlaylistSession()
            if (r1 == 0) goto Lea
            int r1 = r1.numOfItems()
            goto Leb
        Lea:
            r1 = r4
        Leb:
            z0.t0 r2 = r0.f50964f
            if (r1 != 0) goto L102
            M0.q r1 = r9.getIdeasList()
            java.lang.Object r3 = r2.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r3 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r3
            boolean r3 = Ta.a0.d(r3)
            r3 = r3 ^ 1
            p453w7.g0.a(r1, r3, r4, r6, r4)
        L102:
            r6.J()
            r1 = -709281225(0xffffffffd5b93a37, float:-2.545746E13)
            r6.P(r1)
            J9.a r1 = r9.getPlaylistSession()
            if (r1 == 0) goto L116
            int r1 = r1.numOfItems()
            goto L117
        L116:
            r1 = r4
        L117:
            if (r1 <= 0) goto L144
            Qj.x0 r1 = r9.getTitleToShow()
            z0.t0 r1 = C4.f.c(r1, r6)
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            int r1 = r1.length()
            if (r1 != 0) goto L130
            r1 = r18
            goto L131
        L130:
            r1 = r4
        L131:
            java.util.List r1 = r9.getQuickActionData(r1)
            java.lang.Object r3 = r2.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r3 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r3
            boolean r3 = Ta.a0.d(r3)
            r3 = r3 ^ 1
            p378s7.D.a(r1, r3, r6, r4)
        L144:
            r6.J()
            java.lang.Object r1 = r2.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r1 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r1
            boolean r1 = Ta.a0.d(r1)
            r5 = r1 ^ 1
            q7.j r2 = r0.f50962d
            r7 = 0
            M0.q<w7.p0> r3 = r0.f50963e
            r4 = 0
            p453w7.o0.a(r2, r3, r4, r5, r6, r7)
            Sb.v r0 = Sb.C2298v.f20504a
            r1 = 6
            r0.a(r6, r1)
            r6.u()
            r6.u()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L16b:
            Nj.K.g()
            throw r17
        L16f:
            r17 = 0
            Nj.K.g()
            throw r17
    }
}
