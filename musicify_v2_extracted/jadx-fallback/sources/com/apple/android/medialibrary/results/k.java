package com.apple.android.medialibrary.results;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends com.apple.android.medialibrary.results.l {
    public static com.apple.android.medialibrary.results.k o(com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr r2, boolean r3, java.lang.String r4) {
            com.apple.android.medialibrary.results.k r0 = new com.apple.android.medialibrary.results.k
            com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.PLAYLISTS
            if (r3 == 0) goto L8
            r3 = 0
            goto La
        L8:
            r3 = 64
        La:
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    @Override // com.apple.android.medialibrary.results.l
    public final synchronized B6.f a(int r3) {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.h()     // Catch: java.lang.Throwable -> L2c
            r1 = 0
            if (r0 != 0) goto L3e
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r0 = r2.m()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r0 = r0.get()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef r3 = r0.getItemAtIdx(r3)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            if (r3 == 0) goto L26
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r3.get()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L24
            if (r0 == 0) goto L26
            B6.k r1 = B6.k.a(r3)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L24
            goto L26
        L21:
            r0 = move-exception
            r1 = r3
            goto L38
        L24:
            r0 = move-exception
            goto L32
        L26:
            if (r3 == 0) goto L3e
        L28:
            r3.deallocate()     // Catch: java.lang.Throwable -> L2c
            goto L3e
        L2c:
            r3 = move-exception
            goto L40
        L2e:
            r0 = move-exception
            goto L38
        L30:
            r0 = move-exception
            r3 = r1
        L32:
            r0.getMessage()     // Catch: java.lang.Throwable -> L21
            if (r3 == 0) goto L3e
            goto L28
        L38:
            if (r1 == 0) goto L3d
            r1.deallocate()     // Catch: java.lang.Throwable -> L2c
        L3d:
            throw r0     // Catch: java.lang.Throwable -> L2c
        L3e:
            monitor-exit(r2)
            return r1
        L40:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2c
            throw r3
    }

    @Override // com.apple.android.medialibrary.results.l, Z6.c, Z6.f
    public final synchronized com.apple.android.music.model.CollectionItemView getItemAtIndex(int r4) {
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.h()     // Catch: java.lang.Throwable -> L15
            r1 = 0
            if (r0 != 0) goto L55
            boolean r0 = r3.f()     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L17
            com.apple.android.medialibrary.results.m r0 = r3.f37828d     // Catch: java.lang.Throwable -> L15
            com.apple.android.music.model.CollectionItemView r0 = r0.b(r4)     // Catch: java.lang.Throwable -> L15
            goto L18
        L15:
            r4 = move-exception
            goto L57
        L17:
            r0 = r1
        L18:
            if (r0 != 0) goto L47
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r2 = r3.m()     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r2 = r2.get()     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef r1 = r2.getItemAtIdx(r4)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            if (r1 == 0) goto L42
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r1.get()     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            if (r2 == 0) goto L42
            com.apple.android.music.model.Playlist r0 = C6.a.i(r1)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            boolean r2 = r3.f()     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            if (r2 == 0) goto L42
            com.apple.android.medialibrary.results.m r2 = r3.f37828d     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            r2.a(r4, r0)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            goto L42
        L3e:
            r4 = move-exception
            goto L4f
        L40:
            r4 = move-exception
            goto L49
        L42:
            if (r1 == 0) goto L47
        L44:
            r1.deallocate()     // Catch: java.lang.Throwable -> L15
        L47:
            r1 = r0
            goto L55
        L49:
            r4.getMessage()     // Catch: java.lang.Throwable -> L3e
            if (r1 == 0) goto L47
            goto L44
        L4f:
            if (r1 == 0) goto L54
            r1.deallocate()     // Catch: java.lang.Throwable -> L15
        L54:
            throw r4     // Catch: java.lang.Throwable -> L15
        L55:
            monitor-exit(r3)
            return r1
        L57:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L15
            throw r4
    }

    @Override // com.apple.android.medialibrary.results.l
    public final synchronized java.util.Vector<N6.k> n() {
            r1 = this;
            monitor-enter(r1)
            java.util.Vector r0 = super.n()     // Catch: java.lang.Throwable -> L7
            monitor-exit(r1)
            return r0
        L7:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7
            throw r0
    }
}
