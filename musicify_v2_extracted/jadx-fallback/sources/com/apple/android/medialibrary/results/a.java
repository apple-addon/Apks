package com.apple.android.medialibrary.results;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends com.apple.android.medialibrary.results.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37814f;

    public static com.apple.android.medialibrary.results.a o(com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr r2, boolean r3, java.lang.String r4) {
            com.apple.android.medialibrary.results.a r0 = new com.apple.android.medialibrary.results.a
            com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.ALBUMS
            if (r3 == 0) goto L8
            r3 = 0
            goto La
        L8:
            r3 = 128(0x80, float:1.8E-43)
        La:
            r0.<init>(r1, r2, r3, r4)
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r2 = r2.get()
            r3 = 400(0x190, float:5.6E-43)
            boolean r2 = r2.getBooleanProperty(r3)
            r0.f37814f = r2
            return r0
    }

    @Override // com.apple.android.medialibrary.results.l
    public final synchronized B6.f a(int r3) {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.h()     // Catch: java.lang.Throwable -> L1c
            r1 = 0
            if (r0 != 0) goto L33
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r0 = r2.m()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r0 = r0.get()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef r3 = r0.getItemAtIdx(r3)     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            B6.b r1 = B6.b.a(r3)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
        L18:
            r3.deallocate()     // Catch: java.lang.Throwable -> L1c
            goto L33
        L1c:
            r3 = move-exception
            goto L35
        L1e:
            r0 = move-exception
            r1 = r3
            goto L2d
        L21:
            r0 = move-exception
            goto L27
        L23:
            r0 = move-exception
            goto L2d
        L25:
            r0 = move-exception
            r3 = r1
        L27:
            r0.getMessage()     // Catch: java.lang.Throwable -> L1e
            if (r3 == 0) goto L33
            goto L18
        L2d:
            if (r1 == 0) goto L32
            r1.deallocate()     // Catch: java.lang.Throwable -> L1c
        L32:
            throw r0     // Catch: java.lang.Throwable -> L1c
        L33:
            monitor-exit(r2)
            return r1
        L35:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
            throw r3
    }

    @Override // com.apple.android.medialibrary.results.l, Z6.c, Z6.f
    public final synchronized com.apple.android.music.model.CollectionItemView getItemAtIndex(int r5) {
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.h()     // Catch: java.lang.Throwable -> L15
            r1 = 0
            if (r0 != 0) goto L64
            boolean r0 = r4.f()     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L17
            com.apple.android.medialibrary.results.m r0 = r4.f37828d     // Catch: java.lang.Throwable -> L15
            com.apple.android.music.model.CollectionItemView r0 = r0.b(r5)     // Catch: java.lang.Throwable -> L15
            goto L18
        L15:
            r5 = move-exception
            goto L66
        L17:
            r0 = r1
        L18:
            if (r0 != 0) goto L56
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r2 = r4.m()     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r2 = r2.get()     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef r1 = r2.getItemAtIdx(r5)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            boolean r2 = r4.f37814f     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            if (r2 != 0) goto L42
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r1.get()     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            r3 = 202(0xca, float:2.83E-43)
            int r2 = r2.get32BitNumericProperty(r3)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            r3 = 512(0x200, float:7.17E-43)
            if (r2 != r3) goto L39
            goto L42
        L39:
            com.apple.android.music.model.Album r0 = C6.a.b(r1)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            goto L46
        L3e:
            r5 = move-exception
            goto L5e
        L40:
            r5 = move-exception
            goto L58
        L42:
            com.apple.android.music.model.TvSeason r0 = C6.a.k(r1)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
        L46:
            boolean r2 = r4.f()     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            if (r2 == 0) goto L51
            com.apple.android.medialibrary.results.m r2 = r4.f37828d     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
            r2.a(r5, r0)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
        L51:
            if (r1 == 0) goto L56
        L53:
            r1.deallocate()     // Catch: java.lang.Throwable -> L15
        L56:
            r1 = r0
            goto L64
        L58:
            r5.getMessage()     // Catch: java.lang.Throwable -> L3e
            if (r1 == 0) goto L56
            goto L53
        L5e:
            if (r1 == 0) goto L63
            r1.deallocate()     // Catch: java.lang.Throwable -> L15
        L63:
            throw r5     // Catch: java.lang.Throwable -> L15
        L64:
            monitor-exit(r4)
            return r1
        L66:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L15
            throw r5
    }
}
