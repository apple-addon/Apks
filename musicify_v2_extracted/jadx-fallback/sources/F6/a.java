package F6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends F6.n<p434v6.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final java.util.concurrent.ThreadPoolExecutor f3908k = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.content.Context f3909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f3910g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.util.ArrayList f3911h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.apple.android.medialibrary.library.MediaLibrary.c f3912i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3913j;

    static {
            java.util.concurrent.ThreadPoolExecutor r0 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS
            G6.b r6 = new G6.b
            r6.<init>()
            r2 = 7
            r3 = 0
            r1 = 7
            r0.<init>(r1, r2, r3, r5, r6)
            F6.a.f3908k = r0
            return
    }

    @Override // F6.n
    public final void t(p522zh.o<? super p434v6.a> r24) {
            r23 = this;
            r0 = r23
            mb.a r1 = p262mb.a.f()
            android.content.Context r2 = r0.f3909f
            mb.b r1 = (p262mb.b) r1
            boolean r1 = r1.g(r2)
            r2 = 0
            if (r1 != 0) goto L13
            r0.f3913j = r2
        L13:
            v6.a r1 = new v6.a
            r1.<init>()
            com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector$ItemInfoVectorNative r3 = new com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector$ItemInfoVectorNative
            r3.<init>()
            java.util.ArrayList r4 = r0.f3911h
            java.util.Iterator r5 = r4.iterator()
        L23:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L38
            java.lang.Object r6 = r5.next()
            M6.d r6 = (M6.d) r6
            r6.toString()
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r6 = r6.f12307a
            r3.pushBack(r6)
            goto L23
        L38:
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r5 = r0.f3910g
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r5 = r5.get()
            com.apple.android.medialibrary.library.MediaLibrary$c r6 = r0.f3912i
            int r6 = r6.a()
            boolean r7 = r0.f3913j
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.ArtworkTokenQueryResultsNative$ArtworkTokenQueryResultsPtr r5 = r5.queryArtworkTokens(r3, r6, r7)
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.ArtworkTokenQueryResultsNative$ArtworkTokenQueryResultsInstance r6 = r5.get()
            r6.numOfTokens()
            java.util.Iterator r4 = r4.iterator()
        L55:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L13a
            java.lang.Object r6 = r4.next()
            M6.d r6 = (M6.d) r6
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.ArtworkTokenQueryResultsNative$ArtworkTokenQueryResultsInstance r7 = r5.get()
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r8 = r6.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r8 = r8.get()
            long r8 = r8.itemID()
            com.apple.android.medialibrary.javanative.medialibrary.utils.SVArtworkInfoVector$SVArtworkInfoVectorPtr r7 = r7.getArtworkInfoForPersistentID(r8)
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.ArtworkTokenQueryResultsNative$ArtworkTokenQueryResultsInstance r8 = r5.get()
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorPtr r8 = r8.getAlbumPids()
            java.util.Vector r9 = new java.util.Vector
            r9.<init>()
            java.util.LinkedList r10 = new java.util.LinkedList
            r10.<init>()
            if (r8 == 0) goto Lb1
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r11 = r8.get()
            if (r11 == 0) goto Lb1
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r11 = r8.get()
            long r11 = r11.size()
            r13 = r2
        L96:
            long r14 = (long) r13
            int r16 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            if (r16 >= 0) goto Lae
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r2 = r8.get()
            long r14 = r2.get(r14)
            java.lang.Long r2 = java.lang.Long.valueOf(r14)
            r10.add(r2)
            int r13 = r13 + 1
            r2 = 0
            goto L96
        Lae:
            r8.deallocate()
        Lb1:
            r10.size()
            if (r7 == 0) goto L126
            com.apple.android.medialibrary.javanative.medialibrary.utils.SVArtworkInfoVector$SVArtworkInfoVectorNative r2 = r7.get()
            if (r2 == 0) goto L126
            com.apple.android.medialibrary.javanative.medialibrary.utils.SVArtworkInfoVector$SVArtworkInfoVectorNative r2 = r7.get()
            long r11 = r2.size()
            r13 = 0
            int r2 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r2 <= 0) goto Ld5
            int r2 = r10.size()
            long r13 = (long) r2
            int r2 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r2 != 0) goto Ld5
            r2 = 1
            goto Ld6
        Ld5:
            r2 = 0
        Ld6:
            r8 = 0
        Ld7:
            long r13 = (long) r8
            int r15 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r15 >= 0) goto L123
            com.apple.android.medialibrary.javanative.medialibrary.utils.SVArtworkInfoVector$SVArtworkInfoVectorNative r15 = r7.get()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVArtworkInfo$SVArtworkInfoPtr r13 = r15.get(r13)
            v6.a$a r17 = new v6.a$a
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVArtworkInfo$SVArtworkInfoNative r14 = r13.get()
            java.lang.String r18 = r14._artworkCloudToken()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVArtworkInfo$SVArtworkInfoNative r14 = r13.get()
            java.lang.String r19 = r14._artworkURL()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVArtworkInfo$SVArtworkInfoNative r14 = r13.get()
            int r14 = r14._variantType()
            com.apple.android.music.model.ArtworkVariantType r20 = com.apple.android.music.model.ArtworkVariantType.fromValue(r14)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVArtworkInfo$SVArtworkInfoNative r13 = r13.get()
            long r21 = r13._artworkPid()
            r17.<init>(r18, r19, r20, r21)
            r13 = r17
            if (r2 == 0) goto L11d
            java.lang.Object r14 = r10.get(r8)
            java.lang.Long r14 = (java.lang.Long) r14
            long r14 = r14.longValue()
            r13.f77399e = r14
        L11d:
            r9.add(r13)
            int r8 = r8 + 1
            goto Ld7
        L123:
            r7.deallocate()
        L126:
            r6.toString()
            r9.size()
            java.util.HashMap<M6.d, java.util.Vector<v6.a$a>> r2 = r1.f77394a
            boolean r7 = r2.containsKey(r6)
            if (r7 != 0) goto L137
            r2.put(r6, r9)
        L137:
            r2 = 0
            goto L55
        L13a:
            r3.deallocate()
            r5.deallocate()
            r2 = 0
            r3 = r24
            r0.r(r3, r1, r2)
            return
    }
}
