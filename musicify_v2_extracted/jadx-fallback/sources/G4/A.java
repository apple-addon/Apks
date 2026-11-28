package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements Z3.r, C3.C1004w.a, com.airbnb.epoxy.i0, Dh.e, p468x2.InterfaceC6773q, com.airbnb.epoxy.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4633a;

    public /* synthetic */ A(int r1) {
            r0 = this;
            r0.f4633a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ A(J3.InterfaceC1328b.a r1, long r2) {
            r0 = this;
            r1 = 1
            r0.f4633a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ A(X8.m0 r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r0 = this;
            r1 = 3
            r0.f4633a = r1
            r0.<init>()
            return
    }

    public static java.lang.String b(java.lang.Object r1, java.lang.String r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static void c(java.lang.StringBuilder r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r0.append(r1)
            r0.append(r2)
            r0.append(r3)
            r0.append(r4)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f4633a
            switch(r0) {
                case 5: goto La;
                default: goto L5;
            }
        L5:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            int r0 = com.apple.android.music.library.fragments.LibraryActivityFragment.f43778j
            return
        La:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            java.lang.String r0 = "throwable"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            r1.getMessage()
            return
    }

    @Override // Z3.r
    public Z3.InterfaceC2806n[] createExtractors() {
            r2 = this;
            G4.B r2 = new G4.B
            r2.<init>()
            r0 = 1
            Z3.n[] r0 = new Z3.InterfaceC2806n[r0]
            r1 = 0
            r0[r1] = r2
            return r0
    }

    @Override // com.airbnb.epoxy.g0
    public void d(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
            r0 = this;
            q7.c r1 = (p337q7.c) r1
            q7.a r2 = (p337q7.a) r2
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.x(r1, r2)
            return
    }

    @Override // p468x2.InterfaceC6773q
    public p468x2.V f(android.view.View r1, p468x2.V r2) {
            r0 = this;
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r0 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            java.lang.String r0 = "v"
            kotlin.jvm.internal.l.g(r1, r0)
            p468x2.E.g(r1, r2)
            return r2
    }

    @Override // com.airbnb.epoxy.i0
    public void g(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.K0 r1 = (com.apple.android.music.K0) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f4633a
            switch(r0) {
                case 1: goto Lb;
                default: goto L5;
            }
        L5:
            K3.h$a r1 = (K3.InterfaceC1605h.a) r1
            r1.b()
            return
        Lb:
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
