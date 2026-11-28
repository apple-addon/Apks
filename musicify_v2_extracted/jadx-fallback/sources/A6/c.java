package A6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Dh.c, C3.C1004w.a, com.airbnb.epoxy.i0, Ve.g, Dh.e, p522zh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f329a;

    public /* synthetic */ c(X8.m0 r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r0 = this;
            r0.<init>()
            r0.f329a = r1
            return
    }

    public /* synthetic */ c(java.lang.Object r1) {
            r0 = this;
            r0.f329a = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.Object r1 = r1.f329a
            com.apple.android.music.video.VideoDetailFragment r1 = (com.apple.android.music.video.VideoDetailFragment) r1
            com.apple.android.music.common.views.Loader r0 = r1.f51530d
            r0.b()
            r1.onResponseError(r2)
            return
    }

    @Override // Dh.c
    public java.lang.Object apply(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.medialibrary.results.SVMediaError r2 = (com.apple.android.medialibrary.results.SVMediaError) r2
            java.lang.Object r0 = r0.f329a
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            Xh.b r0 = r0.f37790t
            r0.c(r1)
            return r2
    }

    @Override // p522zh.e
    public void d(Ih.e.b r1) {
            r0 = this;
            java.lang.Object r0 = r0.f329a
            s8.g r0 = (p379s8.g) r0
            r0.f75475c = r1
            return
    }

    @Override // com.airbnb.epoxy.i0
    public void g(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.s1 r1 = (com.apple.android.music.s1) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            r1 = 4
            java.lang.Object r0 = r0.f329a
            X8.m0 r0 = (X8.m0) r0
            if (r3 != r1) goto Lf
            r0.getClass()
            return
        Lf:
            r0.getClass()
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f329a
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            z3.y r0 = r0.f31702S
            r1.onPlaylistMetadataChanged(r0)
            return
    }

    @Override // Ve.g
    public void onSuccess(java.lang.Object r2) {
            r1 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            java.lang.Object r1 = r1.f329a
            Ba.g r1 = (Ba.C0964g) r1
            r1.invoke(r2)
            return
    }
}
