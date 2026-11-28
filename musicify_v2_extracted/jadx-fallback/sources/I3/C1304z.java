package I3;

/* JADX INFO: renamed from: I3.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1304z implements C3.C1004w.a, Ve.g, com.google.android.exoplayer2.trackselection.TrackSelectionUtil.AdaptiveTrackSelectionFactory, Ve.InterfaceC2599b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7189a;

    public /* synthetic */ C1304z(java.lang.Object r1) {
            r0 = this;
            r0.f7189a = r1
            r0.<init>()
            return
    }

    @Override // Ve.InterfaceC2599b
    public java.lang.Object c(Ve.k r1) {
            r0 = this;
            java.lang.Object r0 = r0.f7189a
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r0.run()
            r0 = 0
            Ve.F r0 = Ve.n.e(r0)
            return r0
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelectionUtil.AdaptiveTrackSelectionFactory
    public com.google.android.exoplayer2.trackselection.TrackSelection createAdaptiveTrackSelection(com.google.android.exoplayer2.trackselection.TrackSelection.Definition r1) {
            r0 = this;
            java.lang.Object r0 = r0.f7189a
            com.google.android.exoplayer2.trackselection.RandomTrackSelection$Factory r0 = (com.google.android.exoplayer2.trackselection.RandomTrackSelection.Factory) r0
            com.google.android.exoplayer2.trackselection.TrackSelection r0 = com.google.android.exoplayer2.trackselection.RandomTrackSelection.Factory.a(r0, r1)
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f7189a
            z3.P r0 = (p509z3.P) r0
            r1.onTrackSelectionParametersChanged(r0)
            return
    }

    @Override // Ve.g
    public void onSuccess(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f7189a
            K.y0 r0 = (K.C1570y0) r0
            r0.invoke(r1)
            return
    }
}
