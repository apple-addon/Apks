package J6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J6.c f9178a = null;

    static {
            J6.c r0 = new J6.c
            r0.<init>()
            J6.c.f9178a = r0
            return
    }

    public final synchronized J6.b a(com.apple.android.medialibrary.results.l r24, int r25, boolean r26) {
            r23 = this;
            r0 = r24
            monitor-enter(r23)
            java.lang.String r1 = "svQueryResults"
            kotlin.jvm.internal.l.g(r0, r1)     // Catch: java.lang.Throwable -> L3b
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3b
            r5.<init>()     // Catch: java.lang.Throwable -> L3b
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3b
            r3.<init>()     // Catch: java.lang.Throwable -> L3b
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3b
            r4.<init>()     // Catch: java.lang.Throwable -> L3b
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3b
            r6.<init>()     // Catch: java.lang.Throwable -> L3b
            J6.r r7 = new J6.r     // Catch: java.lang.Throwable -> L3b
            r7.<init>()     // Catch: java.lang.Throwable -> L3b
            boolean r1 = r0.h()     // Catch: java.lang.Throwable -> L3b
            if (r1 != 0) goto L129
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r1 = r0.f37826b     // Catch: java.lang.Throwable -> L3b
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVPlaylistItemsQueryResults$SVPlaylistItemsQueryResultsSRef r1 = com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVPlaylistItemsQueryResults.SVPlaylistItemsQueryResultsSRef.create(r1)     // Catch: java.lang.Throwable -> L3b
            r2 = 0
            if (r1 == 0) goto L3e
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVPlaylistItemsQueryResults$SVPlaylistItemsQueryResultsNative r1 = r1.get()     // Catch: java.lang.Throwable -> L3b
            if (r1 == 0) goto L3e
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorPtr r1 = r1.getPlaylistItemPersistentIDs()     // Catch: java.lang.Throwable -> L3b
            goto L3f
        L3b:
            r0 = move-exception
            goto L130
        L3e:
            r1 = r2
        L3f:
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r8 = r0.f37826b     // Catch: java.lang.Throwable -> L3b
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r8 = r8.get()     // Catch: java.lang.Throwable -> L3b
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorPtr r8 = r8.getItemsPersistentIDs()     // Catch: java.lang.Throwable -> L3b
            java.lang.String r9 = "getItemsPersistentIDs(...)"
            kotlin.jvm.internal.l.f(r8, r9)     // Catch: java.lang.Throwable -> L3b
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r9 = r0.f37826b     // Catch: java.lang.Throwable -> L3b
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r9 = r9.get()     // Catch: java.lang.Throwable -> L3b
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorPtr r9 = r9.getItemsSubscriptionStoreIDs()     // Catch: java.lang.Throwable -> L3b
            java.lang.String r10 = "getItemsSubscriptionStoreIDs(...)"
            kotlin.jvm.internal.l.f(r9, r10)     // Catch: java.lang.Throwable -> L3b
            boolean r10 = r0 instanceof com.apple.android.medialibrary.results.d     // Catch: java.lang.Throwable -> L3b
            if (r10 == 0) goto L65
            r10 = r0
            com.apple.android.medialibrary.results.d r10 = (com.apple.android.medialibrary.results.d) r10     // Catch: java.lang.Throwable -> L3b
            goto L66
        L65:
            r10 = r2
        L66:
            if (r10 == 0) goto L6b
            com.apple.android.music.model.CollectionItemView r10 = r10.f37818f     // Catch: java.lang.Throwable -> L3b
            goto L6c
        L6b:
            r10 = r2
        L6c:
            boolean r11 = r10 instanceof com.apple.android.music.model.Playlist     // Catch: java.lang.Throwable -> L3b
            if (r11 == 0) goto L73
            com.apple.android.music.model.Playlist r10 = (com.apple.android.music.model.Playlist) r10     // Catch: java.lang.Throwable -> L3b
            goto L74
        L73:
            r10 = r2
        L74:
            if (r10 == 0) goto L7b
            boolean r10 = r10.isSmart()     // Catch: java.lang.Throwable -> L3b
            goto L7c
        L7b:
            r10 = 0
        L7c:
            if (r1 == 0) goto L82
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r2 = r1.get()     // Catch: java.lang.Throwable -> L3b
        L82:
            if (r2 == 0) goto L121
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r2 = r8.get()     // Catch: java.lang.Throwable -> L3b
            if (r2 == 0) goto L121
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r2 = r9.get()     // Catch: java.lang.Throwable -> L3b
            if (r2 == 0) goto L121
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r2 = r9.get()     // Catch: java.lang.Throwable -> L3b
            long r12 = r2.size()     // Catch: java.lang.Throwable -> L3b
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r2 = r8.get()     // Catch: java.lang.Throwable -> L3b
            long r14 = r2.size()     // Catch: java.lang.Throwable -> L3b
            int r2 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r2 != 0) goto L121
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r2 = r8.get()     // Catch: java.lang.Throwable -> L3b
            long r12 = r2.size()     // Catch: java.lang.Throwable -> L3b
            int r2 = (int) r12     // Catch: java.lang.Throwable -> L3b
            r12 = 0
        Lae:
            if (r12 >= r2) goto Lff
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r13 = r9.get()     // Catch: java.lang.Throwable -> L3b
            long r14 = (long) r12     // Catch: java.lang.Throwable -> L3b
            long r16 = r13.get(r14)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r13 = java.lang.String.valueOf(r16)     // Catch: java.lang.Throwable -> L3b
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r11 = r8.get()     // Catch: java.lang.Throwable -> L3b
            r17 = r1
            r18 = r2
            long r1 = r11.get(r14)     // Catch: java.lang.Throwable -> L3b
            long r19 = java.lang.Long.parseLong(r13)     // Catch: java.lang.Throwable -> L3b
            r21 = 0
            int r11 = (r19 > r21 ? 1 : (r19 == r21 ? 0 : -1))
            if (r11 != 0) goto Ld7
            java.lang.String r13 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> L3b
        Ld7:
            r11 = 1
            r7.b(r11, r13, r1)     // Catch: java.lang.Throwable -> L3b
            r3.add(r13)     // Catch: java.lang.Throwable -> L3b
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L3b
            r4.add(r1)     // Catch: java.lang.Throwable -> L3b
            if (r26 != 0) goto Lf8
            if (r10 != 0) goto Lf8
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r1 = r17.get()     // Catch: java.lang.Throwable -> L3b
            long r1 = r1.get(r14)     // Catch: java.lang.Throwable -> L3b
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L3b
            r5.add(r1)     // Catch: java.lang.Throwable -> L3b
        Lf8:
            int r12 = r12 + 1
            r1 = r17
            r2 = r18
            goto Lae
        Lff:
            r17 = r1
            r17.deallocate()     // Catch: java.lang.Throwable -> L3b
            r8.deallocate()     // Catch: java.lang.Throwable -> L3b
            r9.deallocate()     // Catch: java.lang.Throwable -> L3b
            int r1 = r3.size()     // Catch: java.lang.Throwable -> L3b
            r2 = r25
            int r1 = java.lang.Math.min(r1, r2)     // Catch: java.lang.Throwable -> L3b
            r11 = 0
        L115:
            if (r11 >= r1) goto L129
            com.apple.android.music.model.CollectionItemView r2 = r0.getItemAtIndex(r11)     // Catch: java.lang.Throwable -> L3b
            r6.add(r2)     // Catch: java.lang.Throwable -> L3b
            int r11 = r11 + 1
            goto L115
        L121:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L3b
            java.lang.String r1 = "pids != storeIds size"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L3b
            throw r0     // Catch: java.lang.Throwable -> L3b
        L129:
            J6.b r2 = new J6.b     // Catch: java.lang.Throwable -> L3b
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r23)
            return r2
        L130:
            monitor-exit(r23)     // Catch: java.lang.Throwable -> L3b
            throw r0
    }
}
