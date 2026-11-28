package J4;

/* JADX INFO: renamed from: J4.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1411i1 implements C3.C1004w.a, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f8621b;

    public /* synthetic */ C1411i1(java.io.Serializable r1, java.lang.Object r2) {
            r0 = this;
            r0.f8620a = r2
            r0.f8621b = r1
            r0.<init>()
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            z3.F$c r2 = (z3.F.c) r2
            java.lang.Object r0 = r1.f8620a
            J4.o1$c r0 = (J4.C1441o1.c) r0
            J4.m4 r0 = r0.f8863a
            z3.w r0 = r0.s()
            java.io.Serializable r1 = r1.f8621b
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r2.onMediaItemTransition(r0, r1)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, int r4) {
            r1 = this;
            com.apple.android.music.g0 r2 = (com.apple.android.music.C3592g0) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r0 = r1.f8620a
            com.apple.android.music.profiles.ArtistEpoxyController r0 = (com.apple.android.music.profiles.ArtistEpoxyController) r0
            java.io.Serializable r1 = r1.f8621b
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            com.apple.android.music.profiles.ArtistEpoxyController.I(r0, r1, r2, r3, r4)
            return
    }
}
