package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"androidappmusic"})
public class SearchSessionCallback extends org.bytedeco.javacpp.FunctionPointer {
    private static final java.lang.String TAG = "SearchSessionCallback";
    private java.lang.ref.WeakReference<p522zh.k<? super P6.a>> weakSubscriber;

    public SearchSessionCallback(p522zh.k<? super P6.a> r2) {
            r1 = this;
            r1.<init>()
            r1.allocate()
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r1.weakSubscriber = r0
            return
    }

    private native void allocate();

    public void call(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const int r4, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr r5, boolean r6) {
            r3 = this;
            java.lang.String r4 = com.apple.android.medialibrary.javanative.medialibrary.callbacks.SearchSessionCallback.TAG
            java.lang.ref.WeakReference<zh.k<? super P6.a>> r3 = r3.weakSubscriber
            java.lang.Object r3 = r3.get()
            zh.k r3 = (p522zh.k) r3
            if (r3 == 0) goto L77
            P6.a r6 = new P6.a
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r0 = r5.get()
            int r0 = r0.resultsType()
            com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.ITEMS
            int r1 = r1.a()
            r2 = 0
            if (r0 != r1) goto L24
            com.apple.android.medialibrary.results.i r4 = com.apple.android.medialibrary.results.i.o(r5, r2, r4)
            goto L6f
        L24:
            com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.ALBUMS
            int r1 = r1.a()
            if (r0 != r1) goto L31
            com.apple.android.medialibrary.results.a r4 = com.apple.android.medialibrary.results.a.o(r5, r2, r4)
            goto L6f
        L31:
            com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.ARTISTS
            int r1 = r1.a()
            if (r0 == r1) goto L6b
            com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.ITEM_ARTIST
            int r1 = r1.a()
            if (r0 != r1) goto L42
            goto L6b
        L42:
            com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.PLAYLISTS
            int r1 = r1.a()
            if (r0 != r1) goto L4f
            com.apple.android.medialibrary.results.k r4 = com.apple.android.medialibrary.results.k.o(r5, r2, r4)
            goto L6f
        L4f:
            com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.GENRES
            int r1 = r1.a()
            if (r0 != r1) goto L5c
            com.apple.android.medialibrary.results.g r4 = com.apple.android.medialibrary.results.g.o(r5, r2, r4)
            goto L6f
        L5c:
            com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.COMPOSERS
            int r1 = r1.a()
            if (r0 != r1) goto L69
            com.apple.android.medialibrary.results.e r4 = com.apple.android.medialibrary.results.e.o(r5, r2, r4)
            goto L6f
        L69:
            r4 = 0
            goto L6f
        L6b:
            com.apple.android.medialibrary.results.b r4 = com.apple.android.medialibrary.results.b.o(r5, r2, r4)
        L6f:
            r6.<init>()
            r6.f15311a = r4
            r3.c(r6)
        L77:
            return
    }
}
