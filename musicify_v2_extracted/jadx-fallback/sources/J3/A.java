package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements C3.C1004w.a, Dh.e, com.google.android.exoplayer2.util.Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7862a;

    public /* synthetic */ A(int r1) {
            r0 = this;
            r0.f7862a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ A(J3.InterfaceC1328b.a r1, p509z3.y r2) {
            r0 = this;
            r1 = 0
            r0.f7862a = r1
            r0.<init>()
            return
    }

    public static p020ai.n a(int r0, p506z0.C6994q r1, boolean r2) {
            r1.P(r0)
            r1.Y(r2)
            ai.n r0 = new ai.n
            r0.<init>()
            return r0
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f7862a
            switch(r0) {
                case 3: goto Lb;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            com.apple.android.music.library.LibraryPrimaryViewModel.r(r1)
            return
        Lb:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            int r0 = com.apple.android.music.common.AbstractC3407a.f40723k
            return
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(java.lang.Object r1) {
            r0 = this;
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = com.google.android.exoplayer2.upstream.HttpDataSource.a(r1)
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f7862a
            switch(r0) {
                case 0: goto L12;
                case 1: goto Lb;
                default: goto L5;
            }
        L5:
            K3.h$a r1 = (K3.InterfaceC1605h.a) r1
            r1.onReleased()
            return
        Lb:
            z3.F$c r1 = (z3.F.c) r1
            r0 = 1
            r1.onPlaybackStateChanged(r0)
            return
        L12:
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
