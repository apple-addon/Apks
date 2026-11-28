package F9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements Dh.g, C3.C1004w.a, p326pg.d, Dh.e, com.google.android.exoplayer2.extractor.ExtractorsFactory, Z3.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4119a;

    public /* synthetic */ e(int r1) {
            r0 = this;
            r0.f4119a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ e(J3.InterfaceC1328b.a r1, p509z3.z r2) {
            r0 = this;
            r1 = 1
            r0.f4119a = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.a(r1)
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            if (r1 == 0) goto L14
            int r0 = r1.getItemCount()
            if (r0 <= 0) goto L14
            r0 = 0
            r1.getItemAtIndex(r0)
            com.apple.android.mediaservices.utils.b r0 = new com.apple.android.mediaservices.utils.b
            r0.<init>(r1)
            return r0
        L14:
            if (r1 == 0) goto L19
            r1.release()
        L19:
            com.apple.android.mediaservices.utils.b r0 = new com.apple.android.mediaservices.utils.b
            r1 = 0
            r0.<init>(r1)
            return r0
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r1) {
            r0 = this;
            bh.f r0 = com.google.firebase.sessions.FirebaseSessionsRegistrar.c(r1)
            return r0
    }

    @Override // Z3.r
    public Z3.InterfaceC2806n[] createExtractors() {
            r4 = this;
            r0 = 0
            r1 = 1
            int r4 = r4.f4119a
            switch(r4) {
                case 5: goto L15;
                default: goto L7;
            }
        L7:
            t4.g r4 = new t4.g
            w4.n$a$a r2 = w4.n.a.f80233a
            r3 = 16
            r4.<init>(r2, r3)
            Z3.n[] r1 = new Z3.InterfaceC2806n[r1]
            r1[r0] = r4
            return r1
        L15:
            e4.b r4 = new e4.b
            r4.<init>()
            Z3.n[] r1 = new Z3.InterfaceC2806n[r1]
            r1[r0] = r4
            return r1
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors, reason: collision with other method in class */
    public com.google.android.exoplayer2.extractor.Extractor[] mo2createExtractors() {
            r0 = this;
            com.google.android.exoplayer2.extractor.Extractor[] r0 = com.google.android.exoplayer2.extractor.ts.TsExtractor.a()
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
