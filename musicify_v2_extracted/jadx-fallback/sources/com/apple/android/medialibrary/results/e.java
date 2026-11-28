package com.apple.android.medialibrary.results;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends com.apple.android.medialibrary.results.l {
    public static com.apple.android.medialibrary.results.e o(com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr r2, boolean r3, java.lang.String r4) {
            com.apple.android.medialibrary.results.e r0 = new com.apple.android.medialibrary.results.e
            com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.COMPOSERS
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
            boolean r0 = r2.h()     // Catch: java.lang.Throwable -> L1c
            r1 = 0
            if (r0 != 0) goto L33
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r0 = r2.m()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r0 = r0.get()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef r3 = r0.getItemAtIdx(r3)     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            B6.e r1 = B6.e.a(r3)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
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
            com.apple.android.music.model.Composer r0 = C6.a.e(r1)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L40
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
}
