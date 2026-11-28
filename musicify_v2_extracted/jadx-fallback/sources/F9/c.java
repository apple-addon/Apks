package F9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Dh.g, p326pg.d, Dh.e, com.google.android.exoplayer2.extractor.ExtractorsFactory {
    public static java.lang.String a(int r1, java.lang.String r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static kotlin.Pair b(int r1, Z2.e1 r2) {
            Z2.B0 r0 = new Z2.B0
            r0.<init>(r1)
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r2, r0)
            return r1
    }

    public static void d(int r0, int r1, int r2, int r3, int r4) {
            E1.M.b(r0)
            E1.M.b(r1)
            E1.M.b(r2)
            E1.M.b(r3)
            E1.M.b(r4)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            com.apple.android.medialibrary.results.SVMediaError r1 = (com.apple.android.medialibrary.results.SVMediaError) r1
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.j(r1)
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            if (r1 == 0) goto L10
            int r0 = r1.getItemCount()
            if (r0 <= 0) goto L10
            r0 = 0
            com.apple.android.music.model.CollectionItemView r0 = r1.getItemAtIndex(r0)
            goto L11
        L10:
            r0 = 0
        L11:
            if (r1 == 0) goto L16
            r1.release()
        L16:
            com.apple.android.mediaservices.utils.b r1 = new com.apple.android.mediaservices.utils.b
            r1.<init>(r0)
            return r1
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r1) {
            r0 = this;
            Zg.C r0 = com.google.firebase.sessions.FirebaseSessionsRegistrar.e(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public com.google.android.exoplayer2.extractor.Extractor[] mo2createExtractors() {
            r0 = this;
            com.google.android.exoplayer2.extractor.Extractor[] r0 = com.google.android.exoplayer2.extractor.ts.AdtsExtractor.a()
            return r0
    }
}
