package I6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L extends I6.V<com.apple.android.medialibrary.results.c> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f7245j = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.List<M6.d> f7247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.List<com.apple.android.music.model.CollectionItemView> f7248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f7249i;

    public L(com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r2, java.util.List r3, java.util.List r4, com.apple.android.medialibrary.library.a r5, int r6) {
            r1 = this;
            java.lang.String r0 = "L"
            r1.<init>(r6, r0, r5)
            r1.f7246f = r2
            r1.f7247g = r3
            r1.f7248h = r4
            r2 = 1
            r1.f7249i = r2
            return
    }

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.c> r5) {
            r4 = this;
            com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector$ItemInfoVectorNative r0 = new com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector$ItemInfoVectorNative
            r0.<init>()
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtrVector r1 = new com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtrVector
            r1.<init>()
            java.util.List<M6.d> r2 = r4.f7247g
            java.util.Iterator r2 = r2.iterator()
        L10:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L22
            java.lang.Object r3 = r2.next()
            M6.d r3 = (M6.d) r3
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r3 = r3.f12307a
            r0.pushBack(r3)
            goto L10
        L22:
            java.util.List<com.apple.android.music.model.CollectionItemView> r2 = r4.f7248h
            java.util.Iterator r2 = r2.iterator()
        L28:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L40
            java.lang.Object r3 = r2.next()
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr r3 = com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.a.a(r3)
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr[] r3 = new com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr[]{r3}
            r1.put(r3)
            goto L28
        L40:
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r2 = r4.f7246f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r2 = r2.get()
            boolean r3 = r4.f7249i
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult$ChangeRequestResult r0 = r2.setEntitiesLikeState(r0, r1, r3)
            com.apple.android.medialibrary.results.c r1 = new com.apple.android.medialibrary.results.c
            r1.<init>(r0)
            r0.deallocate()
            r0 = 0
            r4.r(r5, r1, r0)
            return
    }
}
