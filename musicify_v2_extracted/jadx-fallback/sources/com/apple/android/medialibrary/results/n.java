package com.apple.android.medialibrary.results;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f37831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector f37832b;

    public final com.apple.android.medialibrary.results.l a(int r7) {
            r6 = this;
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector r0 = r6.f37832b
            r1 = 0
            if (r0 == 0) goto Ld5
            long r2 = (long) r7
            long r4 = r0.size()
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 >= 0) goto Ld5
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector r6 = r6.f37832b
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r6 = r6.get(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r7 = r6.get()
            int r7 = r7.resultsType()
            com.apple.android.medialibrary.results.l$a r0 = com.apple.android.medialibrary.results.l.a.ITEMS
            int r0 = r0.a()
            java.lang.String r2 = "n"
            r3 = 0
            if (r7 == r0) goto Ld0
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r7 = r6.get()
            int r7 = r7.resultsType()
            com.apple.android.medialibrary.results.l$a r0 = com.apple.android.medialibrary.results.l.a.PLAYLIST_ITEMS
            int r0 = r0.a()
            if (r7 != r0) goto L39
            goto Ld0
        L39:
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r7 = r6.get()
            int r7 = r7.resultsType()
            com.apple.android.medialibrary.results.l$a r0 = com.apple.android.medialibrary.results.l.a.ALBUMS
            int r0 = r0.a()
            if (r7 != r0) goto L4e
            com.apple.android.medialibrary.results.a r6 = com.apple.android.medialibrary.results.a.o(r6, r3, r2)
            return r6
        L4e:
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r7 = r6.get()
            int r7 = r7.resultsType()
            com.apple.android.medialibrary.results.l$a r0 = com.apple.android.medialibrary.results.l.a.ARTISTS
            int r0 = r0.a()
            if (r7 != r0) goto L63
            com.apple.android.medialibrary.results.b r6 = com.apple.android.medialibrary.results.b.o(r6, r3, r2)
            return r6
        L63:
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r7 = r6.get()
            int r7 = r7.resultsType()
            com.apple.android.medialibrary.results.l$a r0 = com.apple.android.medialibrary.results.l.a.PLAYLISTS
            int r0 = r0.a()
            if (r7 != r0) goto L78
            com.apple.android.medialibrary.results.k r6 = com.apple.android.medialibrary.results.k.o(r6, r3, r2)
            return r6
        L78:
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r7 = r6.get()
            int r7 = r7.resultsType()
            com.apple.android.medialibrary.results.l$a r0 = com.apple.android.medialibrary.results.l.a.GENRES
            int r0 = r0.a()
            if (r7 != r0) goto L8d
            com.apple.android.medialibrary.results.g r6 = com.apple.android.medialibrary.results.g.o(r6, r3, r2)
            return r6
        L8d:
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r7 = r6.get()
            int r7 = r7.resultsType()
            com.apple.android.medialibrary.results.l$a r0 = com.apple.android.medialibrary.results.l.a.COMPOSERS
            int r0 = r0.a()
            if (r7 != r0) goto La2
            com.apple.android.medialibrary.results.e r6 = com.apple.android.medialibrary.results.e.o(r6, r3, r2)
            return r6
        La2:
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r7 = r6.get()
            int r7 = r7.resultsType()
            com.apple.android.medialibrary.results.l$a r0 = com.apple.android.medialibrary.results.l.a.COLLECTION
            int r0 = r0.a()
            if (r7 == r0) goto Lcb
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r7 = r6.get()
            int r7 = r7.resultsType()
            com.apple.android.medialibrary.results.l$a r0 = com.apple.android.medialibrary.results.l.a.ENTITIES
            int r0 = r0.a()
            if (r7 != r0) goto Lc3
            goto Lcb
        Lc3:
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r6 = r6.get()
            r6.resultsType()
            return r1
        Lcb:
            com.apple.android.medialibrary.results.f r6 = com.apple.android.medialibrary.results.f.o(r6, r3, r2)
            return r6
        Ld0:
            com.apple.android.medialibrary.results.i r6 = com.apple.android.medialibrary.results.i.o(r6, r3, r2)
            return r6
        Ld5:
            return r1
    }
}
