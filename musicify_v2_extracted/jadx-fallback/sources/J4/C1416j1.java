package J4;

/* JADX INFO: renamed from: J4.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1416j1 implements C3.C1004w.a, Ve.g, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8643a;

    public /* synthetic */ C1416j1(java.lang.Object r1) {
            r0 = this;
            r0.f8643a = r1
            r0.<init>()
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f8643a
            z3.D r0 = (p509z3.D) r0
            r1.onPlayerErrorChanged(r0)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.q1 r1 = (com.apple.android.music.q1) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f8643a
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r0
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.l(r0, r1, r2, r3)
            return
    }

    @Override // Ve.g
    public void onSuccess(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f8643a
            Aa.a r0 = (Aa.a) r0
            com.apple.android.music.concerts.ConcertHubLocationViewModel.e(r0, r1)
            return
    }
}
