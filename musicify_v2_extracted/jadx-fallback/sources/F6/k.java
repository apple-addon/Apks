package F6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends F6.n<com.apple.android.medialibrary.results.l> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f3933f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.List<M6.d> f3934g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public N6.g f3935h;

    @Override // F6.n
    public final void t(p522zh.o<? super com.apple.android.medialibrary.results.l> r6) {
            r5 = this;
            java.util.List<M6.d> r0 = r5.f3934g
            java.util.Iterator r1 = r0.iterator()
            com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector$ItemInfoVectorNative r2 = new com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector$ItemInfoVectorNative
            r2.<init>()
        Lb:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L22
            java.lang.Object r3 = r1.next()
            M6.d r3 = (M6.d) r3
            if (r3 == 0) goto Lb
            r3.toString()
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r3 = r3.f12307a
            r2.pushBack(r3)
            goto Lb
        L22:
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r1 = r5.f3933f
            N6.g r3 = r5.f3935h
            if (r3 == 0) goto L3c
            boolean r4 = r3.a()
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr r3 = r3.i()
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r1 = r1.get()
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r1 = r1.queryEntitiesMetadata(r2, r3)
            r3.deallocate()
            goto L45
        L3c:
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r1 = r1.get()
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r1 = r1.queryEntitiesMetadata(r2)
            r4 = 0
        L45:
            r2.deallocate()
            if (r1 == 0) goto Lcf
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r2 = r1.get()
            if (r2 != 0) goto L52
            goto Lcf
        L52:
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r0 = r1.get()
            int r0 = r0.resultsType()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.String r3 = r3.getName()
            r2.append(r3)
            java.lang.String r3 = " QueryEntityMetadata"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.apple.android.medialibrary.results.l$a r3 = com.apple.android.medialibrary.results.l.a.ITEMS
            int r3 = r3.a()
            if (r3 != r0) goto L80
            com.apple.android.medialibrary.results.i r0 = com.apple.android.medialibrary.results.i.o(r1, r4, r2)
            goto Lc2
        L80:
            com.apple.android.medialibrary.results.l$a r3 = com.apple.android.medialibrary.results.l.a.ALBUMS
            int r3 = r3.a()
            if (r3 != r0) goto L8d
            com.apple.android.medialibrary.results.a r0 = com.apple.android.medialibrary.results.a.o(r1, r4, r2)
            goto Lc2
        L8d:
            com.apple.android.medialibrary.results.l$a r3 = com.apple.android.medialibrary.results.l.a.ARTISTS
            int r3 = r3.a()
            if (r3 != r0) goto L9a
            com.apple.android.medialibrary.results.b r0 = com.apple.android.medialibrary.results.b.o(r1, r4, r2)
            goto Lc2
        L9a:
            com.apple.android.medialibrary.results.l$a r3 = com.apple.android.medialibrary.results.l.a.PLAYLISTS
            int r3 = r3.a()
            if (r3 != r0) goto La7
            com.apple.android.medialibrary.results.k r0 = com.apple.android.medialibrary.results.k.o(r1, r4, r2)
            goto Lc2
        La7:
            com.apple.android.medialibrary.results.l$a r3 = com.apple.android.medialibrary.results.l.a.GENRES
            int r3 = r3.a()
            if (r3 != r0) goto Lb4
            com.apple.android.medialibrary.results.g r0 = com.apple.android.medialibrary.results.g.o(r1, r4, r2)
            goto Lc2
        Lb4:
            com.apple.android.medialibrary.results.l$a r3 = com.apple.android.medialibrary.results.l.a.COMPOSERS
            int r3 = r3.a()
            if (r3 != r0) goto Lc1
            com.apple.android.medialibrary.results.e r0 = com.apple.android.medialibrary.results.e.o(r1, r4, r2)
            goto Lc2
        Lc1:
            r0 = 0
        Lc2:
            java.util.Objects.requireNonNull(r0)
            F6.f r1 = new F6.f
            r2 = 0
            r1.<init>(r0, r2)
            r5.r(r6, r0, r1)
            return
        Lcf:
            r0.size()
            Ah.b r5 = r5.f3941d
            if (r5 == 0) goto Le6
            boolean r5 = r5.e()
            if (r5 != 0) goto Le6
            A6.b r5 = new A6.b
            java.lang.String r0 = "native query returned null result"
            r5.<init>(r0)
            r6.onError(r5)
        Le6:
            return
    }
}
