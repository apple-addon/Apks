package com.apple.android.medialibrary.results;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends com.apple.android.medialibrary.results.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37815f;

    public static com.apple.android.medialibrary.results.b o(com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr r2, boolean r3, java.lang.String r4) {
            com.apple.android.medialibrary.results.b r0 = new com.apple.android.medialibrary.results.b
            com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.ARTISTS
            if (r3 == 0) goto L8
            r3 = 0
            goto La
        L8:
            r3 = 64
        La:
            r0.<init>(r1, r2, r3, r4)
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r2 = r2.get()
            r3 = 400(0x190, float:5.6E-43)
            boolean r2 = r2.getBooleanProperty(r3)
            r0.f37815f = r2
            return r0
    }

    @Override // com.apple.android.medialibrary.results.l
    public final synchronized B6.f a(int r3) {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.h()     // Catch: java.lang.Throwable -> L2e
            r1 = 0
            if (r0 != 0) goto L40
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r0 = r2.m()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r0 = r0.get()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef r3 = r0.getItemAtIdx(r3)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            if (r3 == 0) goto L28
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r3.get()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L26
            if (r0 == 0) goto L28
            boolean r0 = r2.f37815f     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L26
            B6.c r1 = B6.c.a(r3, r0)     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L26
            goto L28
        L23:
            r0 = move-exception
            r1 = r3
            goto L3a
        L26:
            r0 = move-exception
            goto L34
        L28:
            if (r3 == 0) goto L40
        L2a:
            r3.deallocate()     // Catch: java.lang.Throwable -> L2e
            goto L40
        L2e:
            r3 = move-exception
            goto L42
        L30:
            r0 = move-exception
            goto L3a
        L32:
            r0 = move-exception
            r3 = r1
        L34:
            r0.getMessage()     // Catch: java.lang.Throwable -> L23
            if (r3 == 0) goto L40
            goto L2a
        L3a:
            if (r1 == 0) goto L3f
            r1.deallocate()     // Catch: java.lang.Throwable -> L2e
        L3f:
            throw r0     // Catch: java.lang.Throwable -> L2e
        L40:
            monitor-exit(r2)
            return r1
        L42:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2e
            throw r3
    }

    @Override // com.apple.android.medialibrary.results.l, Z6.c, Z6.f
    public final synchronized com.apple.android.music.model.CollectionItemView getItemAtIndex(int r4) {
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.h()     // Catch: java.lang.Throwable -> L15
            r1 = 0
            if (r0 != 0) goto L5d
            boolean r0 = r3.f()     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L17
            com.apple.android.medialibrary.results.m r0 = r3.f37828d     // Catch: java.lang.Throwable -> L15
            com.apple.android.music.model.CollectionItemView r0 = r0.b(r4)     // Catch: java.lang.Throwable -> L15
            goto L18
        L15:
            r4 = move-exception
            goto L5f
        L17:
            r0 = r1
        L18:
            if (r0 != 0) goto L4f
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r2 = r3.m()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r2 = r2.get()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef r1 = r2.getItemAtIdx(r4)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            if (r1 == 0) goto L4a
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r1.get()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            if (r2 == 0) goto L4a
            boolean r2 = r3.f37815f     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            if (r2 == 0) goto L3b
            com.apple.android.music.model.Show r0 = C6.a.l(r1)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            goto L3f
        L37:
            r4 = move-exception
            goto L57
        L39:
            r4 = move-exception
            goto L51
        L3b:
            com.apple.android.music.model.ArtistCollectionItem r0 = C6.a.c(r1)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
        L3f:
            boolean r2 = r3.f()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            if (r2 == 0) goto L4a
            com.apple.android.medialibrary.results.m r2 = r3.f37828d     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            r2.a(r4, r0)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
        L4a:
            if (r1 == 0) goto L4f
        L4c:
            r1.deallocate()     // Catch: java.lang.Throwable -> L15
        L4f:
            r1 = r0
            goto L5d
        L51:
            r4.getMessage()     // Catch: java.lang.Throwable -> L37
            if (r1 == 0) goto L4f
            goto L4c
        L57:
            if (r1 == 0) goto L5c
            r1.deallocate()     // Catch: java.lang.Throwable -> L15
        L5c:
            throw r4     // Catch: java.lang.Throwable -> L15
        L5d:
            monitor-exit(r3)
            return r1
        L5f:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L15
            throw r4
    }
}
