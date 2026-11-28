package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N8.d f63651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f63652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<java.lang.String, java.lang.Boolean> f63653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f63654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p242la.C5328d f63656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63657g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f63658h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p268mh.C5525w f63659j;

    public N(N8.d r1, com.apple.android.music.mediaapi.models.MediaEntity r2, java.util.Map<java.lang.String, java.lang.Boolean> r3, com.apple.android.music.profiles2.ArtistViewModel r4, java.lang.String r5, p242la.C5328d r6, java.lang.String r7, p308oi.a<kotlin.Unit> r8, p268mh.C5525w r9) {
            r0 = this;
            r0.<init>()
            r0.f63651a = r1
            r0.f63652b = r2
            r0.f63653c = r3
            r0.f63654d = r4
            r0.f63655e = r5
            r0.f63656f = r6
            r0.f63657g = r7
            r0.f63658h = r8
            r0.f63659j = r9
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r23, p506z0.InterfaceC6988n r24, java.lang.Integer r25) {
            r22 = this;
            r0 = r22
            r1 = r23
            U.d r1 = (U.InterfaceC2404d) r1
            r2 = r24
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            r3 = r25
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "$this$item"
            kotlin.jvm.internal.l.g(r1, r4)
            r1 = r3 & 17
            r3 = 16
            if (r1 != r3) goto L29
            boolean r1 = r2.j()
            if (r1 != 0) goto L24
            goto L29
        L24:
            r2.I()
            goto Le0
        L29:
            java.util.Map<java.lang.String, java.lang.Boolean> r1 = r0.f63653c
            N8.d r3 = r0.f63651a
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r0.f63652b
            r5 = 0
            p242la.I.d(r3, r4, r1, r2, r5)
            com.apple.android.music.profiles2.ArtistViewModel r1 = r0.f63654d
            z0.t0 r1 = p242la.I.m(r1, r2)
            boolean r18 = Rb.I.d(r2)
            java.lang.String r12 = r4.getTitle()
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r16 = r1.booleanValue()
            boolean r17 = p242la.C5335f0.C(r4)
            r1 = -792972599(0xffffffffd0bc32c9, float:-2.5259559E10)
            r2.P(r1)
            la.d r1 = r0.f63656f
            boolean r3 = r2.O(r1)
            boolean r6 = r2.C(r4)
            r3 = r3 | r6
            java.lang.Object r6 = r2.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto L6a
            if (r6 != r7) goto L73
        L6a:
            Sb.U1 r6 = new Sb.U1
            r3 = 1
            r6.<init>(r1, r3, r4)
            r2.t(r6)
        L73:
            r13 = r6
            oi.a r13 = (p308oi.a) r13
            r2.J()
            r3 = -792970391(0xffffffffd0bc3b69, float:-2.526408E10)
            r2.P(r3)
            boolean r3 = r2.O(r1)
            boolean r6 = r2.C(r4)
            r3 = r3 | r6
            java.lang.Object r6 = r2.A()
            if (r3 != 0) goto L90
            if (r6 != r7) goto L99
        L90:
            V.t r6 = new V.t
            r3 = 3
            r6.<init>(r1, r3, r4)
            r2.t(r6)
        L99:
            r14 = r6
            oi.a r14 = (p308oi.a) r14
            r2.J()
            r3 = -792968051(0xffffffffd0bc448d, float:-2.5268873E10)
            r2.P(r3)
            boolean r3 = r2.O(r1)
            boolean r6 = r2.C(r4)
            r3 = r3 | r6
            java.lang.Object r6 = r2.A()
            if (r3 != 0) goto Lb6
            if (r6 != r7) goto Lbf
        Lb6:
            Sb.X r6 = new Sb.X
            r3 = 2
            r6.<init>(r1, r3, r4)
            r2.t(r6)
        Lbf:
            r15 = r6
            oi.a r15 = (p308oi.a) r15
            r2.J()
            la.v0 r6 = new la.v0
            java.lang.String r1 = r0.f63657g
            oi.a<kotlin.Unit> r3 = r0.f63658h
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            java.lang.String r11 = r0.f63655e
            r21 = 15
            r19 = r1
            r20 = r3
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            mh.w r0 = r0.f63659j
            r1 = 0
            p242la.C0.d(r6, r0, r1, r2, r5)
        Le0:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
