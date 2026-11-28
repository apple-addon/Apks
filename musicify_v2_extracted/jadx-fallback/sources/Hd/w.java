package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w implements Ed.j, C3.C1004w.a, C3.InterfaceC0997o, Tf.e, Dh.e, com.google.android.exoplayer2.util.EventDispatcher.Event, Z3.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6295a;

    public /* synthetic */ w(int r1) {
            r0 = this;
            r0.f6295a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ w(J3.InterfaceC1328b.a r1, I3.C1284e r2) {
            r0 = this;
            r1 = 1
            r0.f6295a = r1
            r0.<init>()
            return
    }

    public static void c(android.content.SharedPreferences r0, java.lang.String r1, boolean r2) {
            android.content.SharedPreferences$Editor r0 = r0.edit()
            android.content.SharedPreferences$Editor r0 = r0.putBoolean(r1, r2)
            r0.apply()
            return
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f6295a
            switch(r0) {
                case 2: goto La;
                default: goto L5;
            }
        L5:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            return
        La:
            J4.n4 r1 = (J4.n4) r1
            r1.p()
            return
    }

    @Override // Tf.e
    public java.lang.Object apply(java.lang.Object r1) {
            r0 = this;
            R3.u r1 = (R3.InterfaceC1870u) r1
            R3.T r0 = r1.getTrackGroups()
            A6.m r1 = new A6.m
            r1.<init>()
            Uf.l0 r0 = r0.f16697b
            java.util.AbstractList r0 = Uf.S.a(r1, r0)
            Uf.E r0 = Uf.E.y(r0)
            return r0
    }

    @Override // Ed.j
    public void b(java.lang.Exception r1) {
            r0 = this;
            return
    }

    @Override // Z3.r
    public Z3.InterfaceC2806n[] createExtractors() {
            r2 = this;
            f4.b r2 = new f4.b
            r2.<init>()
            r0 = 1
            Z3.n[] r0 = new Z3.InterfaceC2806n[r0]
            r1 = 0
            r0[r1] = r2
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }

    @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
    public void sendTo(java.lang.Object r1) {
            r0 = this;
            com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener r1 = (com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener) r1
            r1.onDrmKeysLoaded()
            return
    }
}
