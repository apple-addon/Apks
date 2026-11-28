package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P2 implements J4.C1373a3.g, J4.i4.f, Dh.c, com.google.android.exoplayer2.trackselection.TrackSelectionUtil.AdaptiveTrackSelectionFactory, Ve.InterfaceC2599b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8225a;

    public /* synthetic */ P2(java.lang.Object r1) {
            r0 = this;
            r0.f8225a = r1
            r0.<init>()
            return
    }

    @Override // Dh.c
    public java.lang.Object apply(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r0 = r0.f8225a
            com.apple.android.music.library.LibraryPrimaryViewModel r0 = (com.apple.android.music.library.LibraryPrimaryViewModel) r0
            java.lang.Boolean r0 = com.apple.android.music.library.LibraryPrimaryViewModel.u(r0, r1, r2)
            return r0
    }

    @Override // Ve.InterfaceC2599b
    public java.lang.Object c(Ve.k r1) {
            r0 = this;
            java.lang.Object r0 = r0.f8225a
            vg.p r0 = (p443vg.CallableC6361p) r0
            java.lang.Object r0 = r0.call()
            Ve.k r0 = (Ve.k) r0
            return r0
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelectionUtil.AdaptiveTrackSelectionFactory
    public com.google.android.exoplayer2.trackselection.TrackSelection createAdaptiveTrackSelection(com.google.android.exoplayer2.trackselection.TrackSelection.Definition r1) {
            r0 = this;
            java.lang.Object r0 = r0.f8225a
            com.google.android.exoplayer2.trackselection.FixedTrackSelection$Factory r0 = (com.google.android.exoplayer2.trackselection.FixedTrackSelection.Factory) r0
            com.google.android.exoplayer2.trackselection.TrackSelection r0 = com.google.android.exoplayer2.trackselection.FixedTrackSelection.Factory.a(r0, r1)
            return r0
    }

    @Override // J4.C1373a3.g
    public void f(J4.C1452q2.e r2) {
            r1 = this;
            java.lang.Object r1 = r1.f8225a
            J4.a3 r1 = (J4.C1373a3) r1
            J4.G2 r1 = r1.f8389f
            r0 = 1
            r1.m(r2, r0)
            return
    }

    @Override // J4.i4.f
    public java.lang.Object g(J4.G2 r3, J4.C1452q2.e r4, int r5) {
            r2 = this;
            J4.b2 r3 = (J4.C1377b2) r3
            J4.q2$e r5 = r3.z(r4)
            J4.A1$b$b r0 = r3.f8440H
            J4.A1$b r1 = r3.f8439G
            java.lang.Object r2 = r2.f8225a
            java.lang.String r2 = (java.lang.String) r2
            Zf.o r2 = r0.o(r1, r5, r2)
            J4.W1 r5 = new J4.W1
            r0 = 0
            r5.<init>(r3, r2, r4, r0)
            J4.U1 r4 = new J4.U1
            r4.<init>(r3)
            r2.o(r5, r4)
            return r2
    }
}
