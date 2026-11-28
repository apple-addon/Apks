package F6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends F6.n<com.apple.android.medialibrary.results.l> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.String f3920g = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f3921f;

    static {
            java.lang.Class<I6.b> r0 = I6.C1306b.class
            java.lang.String r0 = r0.getSimpleName()
            F6.e.f3920g = r0
            return
    }

    @Override // F6.n
    public final void t(p522zh.o<? super com.apple.android.medialibrary.results.l> r4) {
            r3 = this;
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r3.f3921f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r0 = r0.get()
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r0 = r0.queryItemsFromHistoryPlaylist()
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r1 = r0.get()
            r1.numOfItems()
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            java.lang.String r1 = r1.getName()
            r2 = 0
            com.apple.android.medialibrary.results.i r0 = com.apple.android.medialibrary.results.i.o(r0, r2, r1)
            F6.d r1 = new F6.d
            r1.<init>(r0, r2)
            r3.r(r4, r0, r1)
            return
    }
}
