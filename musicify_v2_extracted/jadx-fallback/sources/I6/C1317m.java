package I6;

/* JADX INFO: renamed from: I6.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1317m extends I6.V<com.apple.android.medialibrary.results.SVMediaError> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.ArrayList f7328g;

    public static Mh.g v(com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r2, java.util.ArrayList r3, com.apple.android.medialibrary.library.a r4, E6.a r5, E5.b r6) {
            I6.m r0 = new I6.m
            java.lang.Object r6 = r6.f3194a
            java.util.concurrent.atomic.AtomicInteger r6 = (java.util.concurrent.atomic.AtomicInteger) r6
            int r6 = r6.getAndIncrement()
            java.lang.String r1 = "m"
            r0.<init>(r6, r1, r4)
            r0.f7327f = r2
            r0.f7328g = r3
            Oh.o r2 = Wh.a.f25060a
            Oh.d r2 = new Oh.d
            java.util.concurrent.ExecutorService r3 = I6.V.f7270e
            r2.<init>(r3)
            Mh.o r2 = r0.l(r2)
            G6.i r3 = new G6.i
            r3.<init>(r0, r5)
            Mh.f r4 = new Mh.f
            r4.<init>(r2, r3)
            G6.h r2 = new G6.h
            r2.<init>(r0, r5)
            Mh.d r3 = new Mh.d
            r3.<init>(r4, r2)
            G6.j r2 = new G6.j
            r2.<init>(r0, r5)
            Mh.g r4 = new Mh.g
            r4.<init>(r3, r2)
            return r4
    }

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.SVMediaError> r5) {
            r4 = this;
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r4.f7327f
            com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector$ItemInfoVectorNative r1 = new com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector$ItemInfoVectorNative
            r1.<init>()
            java.util.ArrayList r2 = r4.f7328g
            if (r2 == 0) goto L2b
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L2b
            java.util.Iterator r2 = r2.iterator()
        L15:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2b
            java.lang.Object r3 = r2.next()
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            M6.d r3 = M6.d.a(r3)
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r3 = r3.f12307a
            r1.pushBack(r3)
            goto L15
        L2b:
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r0 = r0.get()
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r0 = r0.clearDownloadedItems(r1)
            r1.deallocate()
            com.apple.android.medialibrary.results.SVMediaError r1 = new com.apple.android.medialibrary.results.SVMediaError
            int r2 = r0.errorCode()
            r1.<init>(r2)
            r0.deallocate()
            r0 = 0
            r4.r(r5, r1, r0)
            return
    }
}
