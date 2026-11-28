package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class F implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1023c;

    public /* synthetic */ F(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f1021a = r2
            r0.f1022b = r1
            r0.f1023c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            r0 = 3
            r1 = 0
            java.lang.Object r2 = r9.f1023c
            java.lang.Object r3 = r9.f1022b
            int r9 = r9.f1021a
            switch(r9) {
                case 0: goto Le2;
                case 1: goto L65;
                case 2: goto L59;
                case 3: goto L50;
                case 4: goto L38;
                case 5: goto L15;
                default: goto Lb;
            }
        Lb:
            com.apple.android.music.player2.FullScreenVideoActivity r3 = (com.apple.android.music.player2.FullScreenVideoActivity) r3
            com.apple.android.music.player2.FullScreenVideoActivity$c$a r2 = (com.apple.android.music.player2.FullScreenVideoActivity.c.a) r2
            r3.a(r2)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L15:
            java.util.HashMap<java.lang.String, java.lang.String> r9 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r3 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r3
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r9 = r3.A1()
            J9.a r9 = r9.getPlaylistSession()
            if (r9 == 0) goto L32
            boolean r9 = r9.B()
            r0 = 1
            if (r9 != r0) goto L32
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            r2.setValue(r9)
            goto L35
        L32:
            r3.onBackPressed()
        L35:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L38:
            com.apple.android.music.browse.m$a r9 = new com.apple.android.music.browse.m$a
            w0.n4 r2 = (p446w0.C6461n4) r2
            r9.<init>(r2, r1)
            Nj.G r3 = (Nj.G) r3
            Nj.J0 r9 = Nj.C1699g.c(r3, r1, r1, r9, r0)
            com.apple.android.music.browse.l r0 = new com.apple.android.music.browse.l
            r1 = 0
            r0.<init>(r2, r1)
            Nj.a0 r9 = r9.G(r0)
            return r9
        L50:
            oi.l r3 = (p308oi.l) r3
            com.apple.android.music.icloud2.model.a$c r2 = (com.apple.android.music.icloud2.model.a.c) r2
            kotlin.Unit r9 = com.apple.android.music.icloud2.model.FamilyInfoViewModel.b(r3, r2)
            return r9
        L59:
            W.v0 r9 = new W.v0
            bi.y r0 = p042bi.y.f36259a
            L0.l r2 = (L0.l) r2
            L0.n r3 = (L0.n) r3
            r9.<init>(r3, r0, r2)
            return r9
        L65:
            Ck.t r3 = (Ck.C1034t) r3
            Ck.K<?> r9 = r3.f2402a
            Ck.l r3 = r9.d()
            if (r3 == 0) goto L79
            long r3 = r3.d()
            O1.j r5 = new O1.j
            r5.<init>(r3)
            goto L7a
        L79:
            r5 = r1
        L7a:
            Ck.l r3 = r9.d()
            if (r3 == 0) goto L89
            int r3 = r3.getIndex()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L8a
        L89:
            r3 = r1
        L8a:
            z0.C0 r4 = r9.f2228k
            if (r3 == 0) goto La4
            java.lang.Object r3 = r4.getValue()
            z0.C0 r6 = r9.f2235s
            r6.setValue(r3)
            r9.e()
            Ck.U r3 = new Ck.U
            r3.<init>(r9, r1)
            Nj.G r6 = r9.f2219b
            Nj.C1699g.c(r6, r1, r1, r3, r0)
        La4:
            U0.c r3 = new U0.c
            r6 = 0
            r3.<init>(r6)
            z0.C0 r8 = r9.f2229m
            r8.setValue(r3)
            r4.setValue(r1)
            if (r5 == 0) goto Lb7
            long r6 = r5.f14400a
        Lb7:
            O1.j r3 = new O1.j
            r3.<init>(r6)
            z0.C0 r4 = r9.f2230n
            r4.setValue(r3)
            Ck.u0 r3 = r9.f2223f
            r3.getClass()
            Ck.y0 r4 = new Ck.y0
            r4.<init>(r3, r1)
            Nj.G r3 = r3.f2413b
            Nj.C1699g.c(r3, r1, r1, r4, r0)
            z0.C0 r0 = r9.f2231o
            r0.setValue(r1)
            z0.C0 r9 = r9.f2232p
            r9.setValue(r1)
            oi.a r2 = (p308oi.a) r2
            r2.invoke()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Le2:
            Ba.C$d r3 = (Ba.C.d) r3
            oi.a<kotlin.Unit> r9 = r3.f1006e
            r9.invoke()
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            r2.setValue(r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
