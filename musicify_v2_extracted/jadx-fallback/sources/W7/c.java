package W7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public static p522zh.g<java.lang.String> a(android.content.Context r3, com.apple.android.music.model.CollectionItemView r4, boolean r5) {
            if (r5 == 0) goto L26
            gc.d r5 = p144gc.d.d()
            r5.getClass()
            boolean r5 = p144gc.d.f(r3)
            if (r5 != 0) goto L26
            gc.d r4 = p144gc.d.d()
            r4.getClass()
            p144gc.d.i(r3)
            java.lang.Throwable r3 = new java.lang.Throwable
            java.lang.String r4 = "ShareUrlHelper Not connected to Internet"
            r3.<init>(r4)
            Jh.d r4 = new Jh.d
            r4.<init>(r3)
            return r4
        L26:
            boolean r3 = r4 instanceof com.apple.android.music.model.PlaylistCollectionItem
            if (r3 == 0) goto Lcf
            r3 = r4
            com.apple.android.music.model.PlaylistCollectionItem r3 = (com.apple.android.music.model.PlaylistCollectionItem) r3
            boolean r3 = r3.isOwner()
            if (r3 == 0) goto Lcf
            com.apple.android.medialibrary.library.MediaLibrary$e r3 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r5 = M6.d.b.ID_TYPE_PID
            long r0 = r4.getPersistentId()
            M6.d r4 = new M6.d
            r4.<init>(r3, r5, r0)
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            if (r3 != 0) goto L53
            java.lang.Throwable r3 = new java.lang.Throwable
            java.lang.String r4 = "ShareUrlHelper MediaLibrary instance is null"
            r3.<init>(r4)
            Jh.d r4 = new Jh.d
            r4.<init>(r3)
            return r4
        L53:
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            boolean r5 = r3.isReady()
            if (r5 == 0) goto La0
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r5 = r3.f37778g
            I6.y r0 = new I6.y
            E5.b r1 = r3.f37776e
            java.lang.Object r1 = r1.f3194a
            java.util.concurrent.atomic.AtomicInteger r1 = (java.util.concurrent.atomic.AtomicInteger) r1
            int r1 = r1.getAndIncrement()
            java.lang.String r2 = "y"
            r0.<init>(r1, r2, r3)
            r0.f7365f = r5
            r0.f7366g = r4
            java.util.concurrent.ExecutorService r4 = I6.V.f7270e
            Oh.o r5 = Wh.a.f25060a
            Oh.d r5 = new Oh.d
            r5.<init>(r4)
            Mh.o r4 = r0.l(r5)
            G6.i r5 = new G6.i
            E6.a r3 = r3.f37775d
            r5.<init>(r0, r3)
            Mh.f r1 = new Mh.f
            r1.<init>(r4, r5)
            G6.h r4 = new G6.h
            r4.<init>(r0, r3)
            Mh.d r5 = new Mh.d
            r5.<init>(r1, r4)
            G6.j r4 = new G6.j
            r4.<init>(r0, r3)
            Mh.g r3 = new Mh.g
            r3.<init>(r5, r4)
            goto Lb9
        La0:
            A6.b r4 = new A6.b
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "publishPlaylist error, state = "
            r5.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = r3.f37779h
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r4.<init>(r3)
            Mh.h r3 = p522zh.m.e(r4)
        Lb9:
            G4.c r4 = new G4.c
            r4.<init>()
            Jh.e r5 = new Jh.e
            r5.<init>(r3, r4)
            G4.f r3 = new G4.f
            r4 = 3
            r3.<init>(r4)
            Jh.g r4 = new Jh.g
            r4.<init>(r5, r3)
            return r4
        Lcf:
            java.lang.String r3 = r4.getId()
            boolean r5 = r4 instanceof com.apple.android.music.model.Song
            if (r5 == 0) goto Le4
            com.apple.android.music.model.Song r4 = (com.apple.android.music.model.Song) r4
            int r5 = r4.getPlaybackEndpointType()
            r0 = 2
            if (r5 != r0) goto Le4
            java.lang.String r3 = r4.getSubscriptionStoreId()
        Le4:
            if (r3 == 0) goto L117
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto Led
            goto L117
        Led:
            J3.n r4 = new J3.n
            r5 = 6
            r4.<init>(r3, r5)
            Mh.a r3 = new Mh.a
            r3.<init>(r4)
            boolean r4 = r3 instanceof Gh.b
            if (r4 == 0) goto L103
            Gh.b r3 = (Gh.b) r3
            zh.g r3 = r3.a()
            goto L109
        L103:
            Jh.f r4 = new Jh.f
            r4.<init>(r3)
            r3 = r4
        L109:
            J3.C r4 = new J3.C
            r4.<init>()
            r3.getClass()
            Jh.g r5 = new Jh.g
            r5.<init>(r3, r4)
            return r5
        L117:
            Jh.c r3 = Jh.c.f9387a
            return r3
    }
}
