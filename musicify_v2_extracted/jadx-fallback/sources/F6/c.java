package F6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends F6.n<com.apple.android.medialibrary.results.l> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f3916f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.Map<com.apple.android.medialibrary.library.MediaLibrary.e, N6.g> f3917g;

    public static Mh.g u(com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r2, java.util.Map r3, E6.a r4, com.apple.android.medialibrary.library.a r5, E5.b r6) {
            F6.c r0 = new F6.c
            java.lang.Object r6 = r6.f3194a
            java.util.concurrent.atomic.AtomicInteger r6 = (java.util.concurrent.atomic.AtomicInteger) r6
            int r6 = r6.getAndIncrement()
            java.lang.String r1 = "c"
            r0.<init>(r6, r1, r5)
            r0.f3916f = r2
            r0.f3917g = r3
            Oh.o r2 = Wh.a.f25060a
            Oh.d r2 = new Oh.d
            java.util.concurrent.ExecutorService r3 = F6.n.f3939e
            r2.<init>(r3)
            Mh.o r2 = r0.l(r2)
            G6.i r3 = new G6.i
            r3.<init>(r0, r4)
            Mh.f r5 = new Mh.f
            r5.<init>(r2, r3)
            G6.h r2 = new G6.h
            r2.<init>(r0, r4)
            Mh.d r3 = new Mh.d
            r3.<init>(r5, r2)
            G6.j r2 = new G6.j
            r2.<init>(r0, r4)
            Mh.g r4 = new Mh.g
            r4.<init>(r3, r2)
            return r4
    }

    @Override // F6.n
    public final void t(p522zh.o<? super com.apple.android.medialibrary.results.l> r9) {
            r8 = this;
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVEntitiesQueryParams r0 = new com.apple.android.medialibrary.javanative.medialibrary.query.params.SVEntitiesQueryParams
            r0.<init>()
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            java.util.Map<com.apple.android.medialibrary.library.MediaLibrary$e, N6.g> r2 = r8.f3917g
            java.util.Set r3 = r2.keySet()
            java.util.Iterator r3 = r3.iterator()
            r4 = 0
        L15:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L45
            java.lang.Object r5 = r3.next()
            com.apple.android.medialibrary.library.MediaLibrary$e r5 = (com.apple.android.medialibrary.library.MediaLibrary.e) r5
            java.lang.Object r6 = r2.get(r5)
            N6.g r6 = (N6.g) r6
            boolean r7 = r6.a()
            if (r7 == 0) goto L30
            if (r4 != 0) goto L30
            r4 = 1
        L30:
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr r6 = r6.i()
            r1.add(r6)
            int r5 = r5.e()
            java.lang.Object r6 = r1.getLast()
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr r6 = (com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr) r6
            r0.add(r5, r6)
            goto L15
        L45:
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r2 = r8.f3916f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r2 = r2.get()
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r2 = r2.queryEntitiesFromLibrary(r0)
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r3 = r2.get()
            r3.numOfItems()
            r0.deallocate()
        L59:
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L69
            java.lang.Object r0 = r1.removeLast()
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr r0 = (com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr) r0
            r0.deallocate()
            goto L59
        L69:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.String r0 = r0.getName()
            com.apple.android.medialibrary.results.f r0 = com.apple.android.medialibrary.results.f.o(r2, r4, r0)
            r1 = 0
            r8.r(r9, r0, r1)
            return
    }
}
