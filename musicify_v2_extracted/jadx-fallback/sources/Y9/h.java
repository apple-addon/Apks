package Y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26885c;

    public /* synthetic */ h(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f26883a = r2
            r0.f26884b = r1
            r0.f26885c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            java.lang.Object r0 = r4.f26885c
            java.lang.Object r1 = r4.f26884b
            int r4 = r4.f26883a
            switch(r4) {
                case 0: goto L4c;
                case 1: goto L22;
                case 2: goto L17;
                default: goto L9;
            }
        L9:
            byte[] r5 = (byte[]) r5
            kotlin.jvm.internal.F r1 = (kotlin.jvm.internal.F) r1
            r1.f62969a = r5
            java.util.concurrent.Semaphore r0 = (java.util.concurrent.Semaphore) r0
            r0.release()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L17:
            com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse r5 = (com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse) r5
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider r1 = (com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider) r1
            com.apple.android.music.playback.model.RadioMediaItem r0 = (com.apple.android.music.playback.model.RadioMediaItem) r0
            kotlin.Unit r4 = com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider.c(r1, r0, r5)
            return r4
        L22:
            java.lang.String[] r5 = (java.lang.String[]) r5
            w7.q0 r4 = new w7.q0
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            java.lang.String r2 = r1.getId()
            if (r5 == 0) goto L36
            r3 = 0
            java.lang.Object r5 = p042bi.n.W(r3, r5)
            java.lang.String r5 = (java.lang.String) r5
            goto L37
        L36:
            r5 = 0
        L37:
            java.lang.String r1 = r1.getArtworkBGColor()
            r4.<init>(r2, r5, r1)
            java.util.HashMap<java.lang.String, java.lang.String> r5 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment) r0
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r5 = r0.x1()
            r5.onFirstTrackInfoChanged(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L4c:
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r5 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r5
            java.lang.String r4 = "listener"
            kotlin.jvm.internal.l.g(r5, r4)
            Y9.f r1 = (Y9.f) r1
            java.util.List r0 = (java.util.List) r0
            r5.onPlaybackQueueChanged(r1, r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
