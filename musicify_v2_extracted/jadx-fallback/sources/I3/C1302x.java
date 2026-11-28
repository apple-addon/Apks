package I3;

/* JADX INFO: renamed from: I3.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1302x implements C3.C1004w.a, C3.C1004w.b, J4.C1373a3.g, Ve.g, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7180b;

    public /* synthetic */ C1302x(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f7179a = r2
            r0.f7180b = r1
            r0.<init>()
            return
    }

    @Override // C3.C1004w.b
    public void a(java.lang.Object r2, p509z3.C7054q r3) {
            r1 = this;
            z3.F$c r2 = (z3.F.c) r2
            java.lang.Object r1 = r1.f7180b
            J4.e1 r1 = (J4.C1391e1) r1
            J4.B r1 = r1.t0()
            z3.F$b r0 = new z3.F$b
            r0.<init>(r3)
            r2.onEvents(r1, r0)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            java.lang.Object r0 = r1.f7180b
            int r1 = r1.f7179a
            switch(r1) {
                case 4: goto L2d;
                case 5: goto Lf;
                default: goto L7;
            }
        L7:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            com.apple.android.music.utils.C r0 = (com.apple.android.music.utils.C) r0
            r0.a()
            return
        Lf:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.String r1 = com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.f46482J0
            java.lang.String r1 = "throwable"
            kotlin.jvm.internal.l.g(r2, r1)
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r0 = (com.apple.android.music.player.fragment.NewPlayerQueueViewFragment) r0
            r1 = 1
            r0.f46495n0 = r1
            java.lang.Boolean r1 = r0.f46496o0
            if (r1 == 0) goto L29
            boolean r1 = r0.f46494m0
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.f46496o0 = r1
        L29:
            r2.getMessage()
            return
        L2d:
            com.apple.android.music.library.LibraryPrimaryViewModel r0 = (com.apple.android.music.library.LibraryPrimaryViewModel) r0
            w6.c r2 = (p452w6.c) r2
            com.apple.android.music.library.LibraryPrimaryViewModel.q(r0, r2)
            return
    }

    @Override // J4.C1373a3.g
    public void f(J4.C1452q2.e r1) {
            r0 = this;
            java.lang.Object r0 = r0.f7180b
            J4.a3 r0 = (J4.C1373a3) r0
            J4.G2 r0 = r0.f8389f
            J4.n4 r0 = r0.f8095t
            r0.h0()
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            z3.F$c r2 = (z3.F.c) r2
            java.lang.Object r1 = r1.f7180b
            I3.s0 r1 = (I3.s0) r1
            boolean r0 = r1.l
            int r1 = r1.f7151m
            r2.onPlayWhenReadyChanged(r0, r1)
            return
    }

    @Override // Ve.g
    public void onSuccess(java.lang.Object r2) {
            r1 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            java.lang.Object r1 = r1.f7180b
            Sa.E r1 = (Sa.E) r1
            r1.invoke(r2)
            return
    }
}
