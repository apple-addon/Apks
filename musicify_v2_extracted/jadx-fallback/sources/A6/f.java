package A6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Dh.g, Z3.r, C3.C1004w.a, com.airbnb.epoxy.g0, p506z0.InterfaceC6968f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f333a;

    public /* synthetic */ f(int r1) {
            r0 = this;
            r0.f333a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ f(J3.InterfaceC1328b.a r1, boolean r2) {
            r0 = this;
            r1 = 2
            r0.f333a = r1
            r0.<init>()
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r2) {
            r1 = this;
            com.apple.android.medialibrary.results.SVMediaError r2 = (com.apple.android.medialibrary.results.SVMediaError) r2
            Xh.c r1 = com.apple.android.medialibrary.library.a.f37767F
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.c(r0)
            r1 = 0
            com.apple.android.medialibrary.library.a.f37766E = r1
            return r2
    }

    @Override // p506z0.InterfaceC6968f
    public void cancel() {
            r0 = this;
            return
    }

    @Override // Z3.r
    public Z3.InterfaceC2806n[] createExtractors() {
            r2 = this;
            G4.a r2 = new G4.a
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
            int r0 = r0.f333a
            switch(r0) {
                case 3: goto Ld;
                default: goto L5;
            }
        L5:
            com.apple.android.music.Z r1 = (com.apple.android.music.Z) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.W(r1, r2)
            return
        Ld:
            com.apple.android.music.J r1 = (com.apple.android.music.J) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.g(r1, r2)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
