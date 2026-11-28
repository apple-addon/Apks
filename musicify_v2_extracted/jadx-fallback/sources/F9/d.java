package F9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements Dh.g, C3.C1004w.a, Dh.e, p326pg.d, com.google.android.exoplayer2.extractor.ExtractorsFactory, Tf.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4118a;

    public /* synthetic */ d(int r1) {
            r0 = this;
            r0.f4118a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ d(J3.InterfaceC1328b.a r1, boolean r2, int r3) {
            r0 = this;
            r1 = 1
            r0.f4118a = r1
            r0.<init>()
            return
    }

    public static java.util.Map a(java.lang.String r1, java.lang.String r2) {
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r1, r2)
            java.util.Map r1 = p042bi.G.o(r0)
            return r1
    }

    public static kotlin.Pair b(Z2.E0 r1, Z2.E0 r2, java.lang.Integer r3) {
            Z2.l1 r0 = new Z2.l1
            r0.<init>(r1, r2)
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r0, r3)
            return r1
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            com.apple.android.medialibrary.results.SVMediaError r1 = (com.apple.android.medialibrary.results.SVMediaError) r1
            com.apple.android.music.download.g r0 = com.apple.android.music.settings.services.MediaTransferService.f49219e
            java.util.Objects.toString(r1)
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f4118a
            switch(r0) {
                case 0: goto L8;
                default: goto L5;
            }
        L5:
            t4.l r1 = (p394t4.l) r1
            return r1
        L8:
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            if (r1 == 0) goto L18
            int r0 = r1.getItemCount()
            if (r0 <= 0) goto L18
            r0 = 0
            com.apple.android.music.model.CollectionItemView r0 = r1.getItemAtIndex(r0)
            goto L19
        L18:
            r0 = 0
        L19:
            if (r1 == 0) goto L1e
            r1.release()
        L1e:
            if (r0 == 0) goto L25
            long r0 = r0.getPersistentId()
            goto L27
        L25:
            r0 = 0
        L27:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            return r0
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r1) {
            r0 = this;
            Zg.y r0 = com.google.firebase.sessions.FirebaseSessionsRegistrar.d(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public com.google.android.exoplayer2.extractor.Extractor[] mo2createExtractors() {
            r0 = this;
            com.google.android.exoplayer2.extractor.Extractor[] r0 = com.google.android.exoplayer2.extractor.ts.PsExtractor.a()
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
