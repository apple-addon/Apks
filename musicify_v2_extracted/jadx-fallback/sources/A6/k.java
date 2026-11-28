package A6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Dh.c, C3.C1004w.a, Dh.e, com.airbnb.epoxy.i0, com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekTimestampConverter, rf.A.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f344a;

    public /* synthetic */ k(java.lang.Object r1) {
            r0 = this;
            r0.f344a = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f344a
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider r0 = (com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider) r0
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.j(r0, r1)
            return
    }

    @Override // Dh.c
    public java.lang.Object apply(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.medialibrary.results.SVMediaError r2 = (com.apple.android.medialibrary.results.SVMediaError) r2
            java.lang.Object r0 = r0.f344a
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            Xh.b r0 = r0.f37790t
            r0.c(r1)
            return r2
    }

    @Override // rf.A.b
    public p468x2.V b(android.view.View r4, p468x2.V r5, rf.A.c r6) {
            r3 = this;
            java.lang.Object r3 = r3.f344a
            com.google.android.material.search.SearchView r3 = (com.google.android.material.search.SearchView) r3
            com.google.android.material.appbar.MaterialToolbar r3 = r3.f54967g
            boolean r4 = p365rf.A.d(r3)
            if (r4 == 0) goto Lf
            int r0 = r6.f74953c
            goto L11
        Lf:
            int r0 = r6.f74951a
        L11:
            if (r4 == 0) goto L16
            int r4 = r6.f74951a
            goto L18
        L16:
            int r4 = r6.f74953c
        L18:
            int r1 = r5.b()
            int r1 = r1 + r0
            int r0 = r6.f74952b
            int r2 = r5.c()
            int r2 = r2 + r4
            int r4 = r6.f74954d
            r3.setPadding(r1, r0, r2, r4)
            return r5
    }

    @Override // com.airbnb.epoxy.i0
    public void g(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.l r1 = (com.apple.android.music.C3615l) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f344a
            com.apple.android.music.profiles.ArtistEpoxyController r0 = (com.apple.android.music.profiles.ArtistEpoxyController) r0
            com.apple.android.music.profiles.ArtistEpoxyController.E(r0, r1, r2, r3)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            z3.F$c r2 = (z3.F.c) r2
            java.lang.Object r1 = r1.f344a
            J4.o1$c r1 = (J4.C1441o1.c) r1
            J4.m4 r1 = r1.f8863a
            z3.M r0 = r1.f8806j
            int r1 = r1.f8807k
            r2.onTimelineChanged(r0, r1)
            return
    }

    @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekTimestampConverter
    public long timeUsToTargetTime(long r1) {
            r0 = this;
            java.lang.Object r0 = r0.f344a
            com.google.android.exoplayer2.util.FlacStreamMetadata r0 = (com.google.android.exoplayer2.util.FlacStreamMetadata) r0
            long r0 = r0.getSampleNumber(r1)
            return r0
    }
}
