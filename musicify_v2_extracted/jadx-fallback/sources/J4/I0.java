package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I0 implements C3.C1004w.a, Dh.f, com.google.android.material.tabs.c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8132a;

    public /* synthetic */ I0(java.lang.Object r1) {
            r0 = this;
            r0.f8132a = r1
            r0.<init>()
            return
    }

    @Override // Dh.f
    public java.lang.Object a(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.medialibrary.results.l r2 = (com.apple.android.medialibrary.results.l) r2
            com.apple.android.medialibrary.results.l r3 = (com.apple.android.medialibrary.results.l) r3
            com.apple.android.medialibrary.results.l r4 = (com.apple.android.medialibrary.results.l) r4
            java.lang.Object r0 = r0.f8132a
            O7.g r0 = (O7.g) r0
            r0.getClass()
            java.util.LinkedList r0 = O7.g.b(r1)
            java.util.LinkedList r1 = O7.g.b(r2)
            java.util.LinkedList r2 = O7.g.b(r3)
            java.util.LinkedList r3 = O7.g.b(r4)
            O7.c r4 = new O7.c
            r4.<init>()
            r4.f14779a = r0
            r4.f14780b = r1
            r4.f14781c = r2
            r4.f14782d = r3
            return r4
    }

    @Override // com.google.android.material.tabs.c.b
    public void b(com.google.android.material.tabs.TabLayout.g r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.f8132a
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController) r0
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.f(r0, r1, r2)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f8132a
            J4.m4 r0 = (J4.m4) r0
            boolean r0 = r0.f8805i
            r1.onShuffleModeEnabledChanged(r0)
            return
    }
}
