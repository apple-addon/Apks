package I6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E extends I6.V<com.apple.android.medialibrary.results.c> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static java.util.List<? extends com.apple.android.music.model.CollectionItemView> f7225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static java.util.List<java.lang.Long> f7226h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative.SVPlaylistSessionSRef f7227f;

    public E(com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative.SVPlaylistSessionSRef r2, com.apple.android.medialibrary.library.a r3, int r4, java.util.List r5, java.util.List r6) {
            r1 = this;
            java.lang.String r0 = "E"
            r1.<init>(r4, r0, r3)
            r1.f7227f = r2
            I6.E.f7225g = r6
            I6.E.f7226h = r5
            return
    }

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.c> r7) {
            r6 = this;
            java.util.List<java.lang.Long> r0 = I6.E.f7226h
            java.lang.String r1 = "playlistItemPersistentIdsToSaveList"
            r2 = 0
            if (r0 == 0) goto Lb3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r3 = r6.f7227f
            if (r0 != 0) goto L27
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r0 = new com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative
            java.util.List<java.lang.Long> r4 = I6.E.f7226h
            if (r4 == 0) goto L23
            r0.<init>(r4)
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r1 = r3.get()
            r4 = 1
            r1.setIdsToAdd(r0, r4)
            goto L8d
        L23:
            kotlin.jvm.internal.l.m(r1)
            throw r2
        L27:
            java.util.List<? extends com.apple.android.music.model.CollectionItemView> r0 = I6.E.f7225g
            java.lang.String r1 = "playlistItemsToSaveList"
            if (r0 == 0) goto Laf
            r0.size()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List<? extends com.apple.android.music.model.CollectionItemView> r4 = I6.E.f7225g
            if (r4 == 0) goto Lab
            java.util.Iterator r1 = r4.iterator()
        L3d:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L55
            java.lang.Object r4 = r1.next()
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            if (r4 == 0) goto L3d
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr r4 = com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.a.a(r4)
            if (r4 == 0) goto L3d
            r0.add(r4)
            goto L3d
        L55:
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtrVector r1 = new com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtrVector
            r4 = 0
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr[] r4 = new com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr[r4]
            java.lang.Object[] r4 = r0.toArray(r4)
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr[] r4 = (com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr[]) r4
            int r5 = r4.length
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r5)
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr[] r4 = (com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr[]) r4
            r1.<init>(r4)
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r4 = r3.get()
            r4.setItemsToSave(r1)
            r1.deallocate()
            java.util.Iterator r0 = r0.iterator()
            java.lang.String r1 = "iterator(...)"
            kotlin.jvm.internal.l.f(r0, r1)
        L7d:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L8d
            java.lang.Object r1 = r0.next()
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr r1 = (com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr) r1
            r1.deallocate()
            goto L7d
        L8d:
            java.lang.System.currentTimeMillis()
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r0 = r3.get()
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult$ChangeRequestResult r0 = r0.save()
            java.lang.System.currentTimeMillis()
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.getName()
            com.apple.android.medialibrary.results.c r1 = new com.apple.android.medialibrary.results.c
            r1.<init>(r0)
            r6.r(r7, r1, r2)
            return
        Lab:
            kotlin.jvm.internal.l.m(r1)
            throw r2
        Laf:
            kotlin.jvm.internal.l.m(r1)
            throw r2
        Lb3:
            kotlin.jvm.internal.l.m(r1)
            throw r2
    }
}
