package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E implements C3.C1004w.a, C3.InterfaceC0997o, com.airbnb.epoxy.b0, Dh.e, com.google.android.exoplayer2.extractor.ExtractorsFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7866a;

    public /* synthetic */ E(int r1) {
            r0 = this;
            r0.f7866a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ E(J3.InterfaceC1328b.a r1, long r2) {
            r0 = this;
            r1 = 0
            r0.f7866a = r1
            r0.<init>()
            return
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f7866a
            switch(r0) {
                case 1: goto L16;
                case 2: goto L5;
                case 3: goto L11;
                case 4: goto Lb;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.c(r1)
            return
        Lb:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            com.apple.android.music.listennow.ListenNowEpoxyController.n(r1)
            return
        L11:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            int r0 = com.apple.android.music.library.fragments.LibraryActivityFragment.f43778j
            return
        L16:
            R3.I$b r1 = (R3.I.b) r1
            androidx.media3.exoplayer.drm.k$b r0 = r1.f16639b
            r0.release()
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public com.google.android.exoplayer2.extractor.Extractor[] mo2createExtractors() {
            r0 = this;
            com.google.android.exoplayer2.extractor.Extractor[] r0 = com.google.android.exoplayer2.extractor.flac.FlacExtractor.a()
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            c8.a r1 = (p054c8.a) r1
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
            return
    }
}
