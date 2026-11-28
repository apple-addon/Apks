package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements C3.C1004w.a, J4.C1391e1.c, J4.C1373a3.g, com.airbnb.epoxy.i0, Ve.InterfaceC2603f, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6969a;

    public /* synthetic */ B(X8.m0 r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r0 = this;
            r0.<init>()
            r0.f6969a = r1
            return
    }

    public /* synthetic */ B(java.lang.Object r1) {
            r0 = this;
            r0.f6969a = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f6969a
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = (com.apple.android.music.player.mediarouter.cast.CastRemoteClient) r0
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient.f(r0, r1)
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.f6969a
            J4.e1 r0 = (J4.C1391e1) r0
            J4.z1 r0 = r0.f8499c
            r1.d1(r0, r2)
            return
    }

    @Override // J4.C1373a3.g
    public void f(J4.C1452q2.e r1) {
            r0 = this;
            java.lang.Object r0 = r0.f6969a
            J4.a3 r0 = (J4.C1373a3) r0
            J4.G2 r0 = r0.f8389f
            J4.n4 r0 = r0.f8095t
            r0.stop()
            return
    }

    @Override // com.airbnb.epoxy.i0
    public void g(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.G1 r1 = (com.apple.android.music.G1) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            r1 = 4
            java.lang.Object r0 = r0.f6969a
            X8.m0 r0 = (X8.m0) r0
            if (r3 != r1) goto Lf
            r0.getClass()
            return
        Lf:
            r0.getClass()
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f6969a
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            z3.F$a r0 = r0.f31700Q
            r1.onAvailableCommandsChanged(r0)
            return
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(java.lang.Exception r2) {
            r1 = this;
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            O.H r2 = new O.H
            r0 = 3
            r2.<init>(r0)
            java.lang.Object r1 = r1.f6969a
            com.apple.android.music.AppleMusicApplication r1 = (com.apple.android.music.AppleMusicApplication) r1
            C3.C0984b.j(r1, r2)
            ja.b r1 = p202ja.C5105b.f60694a
            r1.getClass()
            ja.E0 r1 = p202ja.C5105b.a()
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            O2.e$a<java.lang.Integer> r0 = p202ja.C5105b.f60699f
            r1.h(r0, r2)
            return
    }
}
