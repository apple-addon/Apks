package I6;

/* JADX INFO: renamed from: I6.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1309e extends I6.V<com.apple.android.medialibrary.results.c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.ArrayList f7289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.callbacks.AddToLibraryCallback f7291i;

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.c> r8) {
            r7 = this;
            java.util.ArrayList r0 = r7.f7289g
            int r1 = r0.size()
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr[] r2 = new com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr[r1]
            java.util.Iterator r0 = r0.iterator()
            r3 = 0
            r4 = r3
        Le:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L23
            java.lang.Object r5 = r0.next()
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr r5 = com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.a.a(r5)
            r2[r4] = r5
            int r4 = r4 + 1
            goto Le
        L23:
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtrVector r0 = new com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtrVector
            r0.<init>(r2)
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.AddToLibraryCallback r4 = new com.apple.android.medialibrary.javanative.medialibrary.callbacks.AddToLibraryCallback
            Ah.b r5 = r7.f7272d
            G6.g r6 = r7.f7271c
            r4.<init>(r8, r5, r6)
            r7.f7291i = r4
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r8 = r7.f7288f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r8 = r8.get()
            boolean r4 = r7.f7290h
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.AddToLibraryCallback r5 = r7.f7291i
            r8.addItemsToLibrary(r0, r4, r5)
            r0.deallocate()
        L43:
            if (r3 >= r1) goto L4d
            r8 = r2[r3]
            r8.deallocate()
            int r3 = r3 + 1
            goto L43
        L4d:
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.AddToLibraryCallback r8 = r7.f7291i
            r8.deallocate()
            r8 = 0
            r7.f7291i = r8
            return
    }
}
