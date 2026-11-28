package C2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Ve.g, Dh.c, C3.C1004w.a, J4.C1391e1.c, C3.InterfaceC0997o, Dh.e, com.airbnb.epoxy.b0, com.airbnb.epoxy.i0, D3.j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1597b;

    public /* synthetic */ c(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f1596a = r2
            r0.f1597b = r1
            r0.<init>()
            return
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r12) {
            r11 = this;
            r0 = 1
            java.lang.Object r1 = r11.f1597b
            int r11 = r11.f1596a
            switch(r11) {
                case 5: goto L1bc;
                case 6: goto L10;
                default: goto L8;
            }
        L8:
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider r1 = (com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider) r1
            java.lang.Throwable r12 = (java.lang.Throwable) r12
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.l(r1, r12)
            return
        L10:
            com.apple.android.medialibrary.results.l r12 = (com.apple.android.medialibrary.results.l) r12
            int r11 = com.apple.android.music.settings.services.DownloadManagerMigrationStepService.f49216c
            com.apple.android.music.settings.services.DownloadManagerMigrationStepService r1 = (com.apple.android.music.settings.services.DownloadManagerMigrationStepService) r1
            int r11 = r12.getItemCount()
            if (r11 <= 0) goto L1b9
            java.io.File r11 = new java.io.File
            android.content.Context r2 = r1.getApplicationContext()
            java.io.File r2 = r2.getCacheDir()
            java.lang.String r3 = "downloaded_asset_file_size_migration.json"
            r11.<init>(r2, r3)
            r1.f49218b = r11
            android.content.Context r11 = r1.getApplicationContext()
            gk.r r2 = com.apple.android.music.utils.B0.f51059a
            java.lang.String r2 = "context"
            kotlin.jvm.internal.l.g(r11, r2)
            int r2 = r12.getItemCount()
            gk.e r3 = new gk.e
            r3.<init>()
            r4 = 0
            r5 = r4
        L43:
            if (r5 >= r2) goto Ldd
            com.apple.android.music.model.CollectionItemView r6 = r12.getItemAtIndex(r5)
            boolean r7 = r6 instanceof com.apple.android.music.model.PlaybackItem
            if (r7 == 0) goto Ld1
            com.apple.android.music.model.PlaybackItem r6 = (com.apple.android.music.model.PlaybackItem) r6
            int r7 = r6.getContentType()
            com.apple.android.music.download.controller.a r8 = com.apple.android.music.download.controller.a.f43025a
            r8 = 2
            if (r7 == r8) goto L66
            r8 = 30
            if (r7 == r8) goto L66
            r8 = 27
            if (r7 != r8) goto L61
            goto L66
        L61:
            java.io.File r7 = com.apple.android.music.download.a.a(r11, r6)
            goto L79
        L66:
            java.io.File r7 = new java.io.File
            java.io.File r8 = com.apple.android.music.download.a.b(r11)
            java.lang.String r9 = r6.getId()
            java.lang.String r10 = ".m4v"
            java.lang.String r9 = A.c.d(r9, r10)
            r7.<init>(r8, r9)
        L79:
            if (r7 == 0) goto Lc7
            boolean r8 = r7.exists()
            if (r8 == 0) goto Lc7
            r6.getId()
            r6.getPersistentId()
            r6.getContentType()
            r7.getName()
            long r8 = r7.length()
            android.text.format.Formatter.formatFileSize(r11, r8)
            gk.z r8 = new gk.z
            r8.<init>()
            long r9 = r6.getPersistentId()
            java.lang.String r6 = java.lang.String.valueOf(r9)
            gk.B r6 = gk.m.c(r6)
            java.lang.String r9 = "item_pid"
            r8.b(r6, r9)
            long r6 = r7.length()
            r9 = 1000(0x3e8, float:1.401E-42)
            long r9 = (long) r9
            long r6 = r6 / r9
            java.lang.String r6 = java.lang.String.valueOf(r6)
            gk.B r6 = gk.m.c(r6)
            java.lang.String r7 = "file_size"
            r8.b(r6, r7)
            gk.y r6 = r8.a()
            r3.a(r6)
            goto Lda
        Lc7:
            r6.getId()
            r6.getPersistentId()
            r6.getContentType()
            goto Lda
        Ld1:
            r6.getId()
            r6.getPersistentId()
            r6.getContentType()
        Lda:
            int r5 = r5 + r0
            goto L43
        Ldd:
            gk.d r11 = r3.b()
            gk.z r2 = new gk.z
            r2.<init>()
            java.lang.String r3 = "assets"
            r2.b(r11, r3)
            gk.y r11 = r2.a()
            java.lang.String r11 = r11.toString()
            java.io.BufferedWriter r2 = new java.io.BufferedWriter     // Catch: java.lang.Throwable -> L10e java.io.IOException -> L111
            java.io.FileWriter r3 = new java.io.FileWriter     // Catch: java.lang.Throwable -> L10e java.io.IOException -> L111
            java.io.File r5 = r1.f49218b     // Catch: java.lang.Throwable -> L10e java.io.IOException -> L111
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L10e java.io.IOException -> L111
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L10e java.io.IOException -> L111
            r2.write(r11)     // Catch: java.lang.Throwable -> L10e java.io.IOException -> L111
            r2.flush()     // Catch: java.lang.Throwable -> L10e java.io.IOException -> L111
            r2.close()     // Catch: java.lang.Throwable -> L10e java.io.IOException -> L111
            r1.f49217a = r0     // Catch: java.lang.Throwable -> L10e java.io.IOException -> L111
        L10a:
            r12.release()
            goto L118
        L10e:
            r11 = move-exception
            goto L1b5
        L111:
            r11 = move-exception
            r11.getMessage()     // Catch: java.lang.Throwable -> L10e
            r1.f49217a = r4     // Catch: java.lang.Throwable -> L10e
            goto L10a
        L118:
            boolean r11 = r1.f49217a
            if (r11 == 0) goto L1a3
            java.io.File r12 = r1.f49218b
            if (r12 == 0) goto L1a3
            r12.getAbsolutePath()
            com.apple.android.medialibrary.library.MediaLibrary r11 = com.apple.android.medialibrary.library.a.d0()
            if (r11 != 0) goto L12b
            goto L1bb
        L12b:
            java.io.File r12 = r1.f49218b
            java.lang.String r12 = r12.getAbsolutePath()
            com.apple.android.medialibrary.library.a r11 = (com.apple.android.medialibrary.library.a) r11
            boolean r0 = r11.isReady()
            if (r0 == 0) goto L17e
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r11.f37778g
            I6.N r1 = new I6.N
            E5.b r2 = r11.f37776e
            java.lang.Object r2 = r2.f3194a
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.getAndIncrement()
            java.lang.String r3 = "N"
            r1.<init>(r2, r3, r11)
            r1.f7254f = r0
            r1.f7255g = r12
            java.util.concurrent.ExecutorService r12 = I6.V.f7270e
            Oh.o r0 = Wh.a.f25060a
            Oh.d r0 = new Oh.d
            r0.<init>(r12)
            Mh.o r12 = r1.l(r0)
            G6.i r0 = new G6.i
            E6.a r11 = r11.f37775d
            r0.<init>(r1, r11)
            Mh.f r2 = new Mh.f
            r2.<init>(r12, r0)
            G6.h r12 = new G6.h
            r12.<init>(r1, r11)
            Mh.d r0 = new Mh.d
            r0.<init>(r2, r12)
            G6.j r12 = new G6.j
            r12.<init>(r1, r11)
            Mh.g r11 = new Mh.g
            r11.<init>(r0, r12)
            goto L197
        L17e:
            A6.b r12 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "updateEntitiesMetadata error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r11 = r11.f37779h
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            r12.<init>(r11)
            Mh.h r11 = p522zh.m.e(r12)
        L197:
            F9.b r12 = new F9.b
            r0 = 4
            r12.<init>(r0)
            Fh.a$j r0 = Fh.a.f4432e
            r11.j(r12, r0)
            goto L1bb
        L1a3:
            if (r11 == 0) goto L1bb
            ja.J r11 = p202ja.J.f60481a
            Xj.c r11 = Nj.Y.f13596a
            Xj.b r11 = Xj.b.f26480b
            ja.H r12 = new ja.H
            r1 = 0
            r12.<init>(r0, r1)
            Nj.C1699g.d(r11, r12)
            goto L1bb
        L1b5:
            r12.release()
            throw r11
        L1b9:
            r1.f49217a = r0
        L1bb:
            return
        L1bc:
            J4.n4 r12 = (J4.n4) r12
            z3.y r1 = (p509z3.y) r1
            r12.E(r1)
            return
    }

    @Override // Dh.c
    public java.lang.Object apply(java.lang.Object r7, java.lang.Object r8) {
            r6 = this;
            r1 = r7
            H8.b r1 = (H8.b) r1
            z8.f r8 = (p514z8.f) r8
            java.lang.String r7 = "queueItem"
            kotlin.jvm.internal.l.g(r1, r7)
            java.lang.String r7 = "assetDownloadable"
            kotlin.jvm.internal.l.g(r8, r7)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            boolean r7 = r8 instanceof p514z8.d
            r0 = 0
            if (r7 == 0) goto L1d
            r7 = r8
            z8.d r7 = (p514z8.d) r7
            goto L1e
        L1d:
            r7 = r0
        L1e:
            if (r7 == 0) goto L23
            z8.a r7 = r7.f87267y
            goto L24
        L23:
            r7 = r0
        L24:
            if (r7 == 0) goto L2d
            F8.h r3 = r7.f87258m
            if (r3 != 0) goto L2b
            goto L2d
        L2b:
            r4 = r3
            goto L30
        L2d:
            F8.h r3 = F8.h.STORE_ERROR
            goto L2b
        L30:
            if (r7 == 0) goto L35
            java.lang.String r3 = r7.f87253g
            goto L36
        L35:
            r3 = r0
        L36:
            if (r3 == 0) goto L3f
            r2.add(r8)
            java.lang.String r8 = r7.f87253g
        L3d:
            r8 = r0
            goto L43
        L3f:
            java.util.Objects.toString(r4)
            goto L3d
        L43:
            z8.h r0 = new z8.h
            if (r7 == 0) goto L4b
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r7 = r7.f87259n
            r5 = r7
            goto L4c
        L4b:
            r5 = r8
        L4c:
            java.lang.Object r6 = r6.f1597b
            r3 = r6
            s8.a r3 = (p379s8.a) r3
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // D3.j.b
    public void b(long r1, C3.K r3) {
            r0 = this;
            java.lang.Object r0 = r0.f1597b
            t4.d r0 = (p394t4.d) r0
            Z3.M[] r0 = r0.f75922J
            Z3.C2798f.a(r1, r3, r0)
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.f1597b
            J4.e1 r0 = (J4.C1391e1) r0
            J4.z1 r0 = r0.f8499c
            r1.X2(r0, r2)
            return
    }

    @Override // com.airbnb.epoxy.i0
    public void g(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.L r1 = (com.apple.android.music.L) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f1597b
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0 = (com.apple.android.music.collection.mediaapi.controller.AlbumPageController) r0
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.k(r0, r1, r2, r3)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f1596a
            z3.F$c r2 = (z3.F.c) r2
            switch(r0) {
                case 2: goto L14;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r1.f1597b
            J4.o1$c r1 = (J4.C1441o1.c) r1
            J4.m4 r1 = r1.f8863a
            boolean r1 = r1.f8817v
            r0 = 4
            r2.onPlayWhenReadyChanged(r1, r0)
            return
        L14:
            java.lang.Object r1 = r1.f1597b
            z3.W r1 = (p509z3.W) r1
            r2.onVideoSizeChanged(r1)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.I r1 = (com.apple.android.music.I) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f1597b
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r0 = (com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController) r0
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController.c(r0, r1, r2, r3)
            return
    }

    @Override // Ve.g
    public void onSuccess(java.lang.Object r2) {
            r1 = this;
            int r0 = androidx.credentials.playservices.HiddenActivity.f30545c
            java.lang.Object r1 = r1.f1597b
            C2.j r1 = (C2.j) r1
            r1.invoke(r2)
            return
    }
}
