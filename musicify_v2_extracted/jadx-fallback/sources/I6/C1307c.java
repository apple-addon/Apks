package I6;

/* JADX INFO: renamed from: I6.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1307c extends I6.V<com.apple.android.medialibrary.results.SVMediaError> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.ArrayList f7280g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7281h;

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.SVMediaError> r5) {
            r4 = this;
            com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector$ItemInfoVectorNative r0 = new com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector$ItemInfoVectorNative
            r0.<init>()
            java.util.ArrayList r1 = r4.f7280g
            java.util.Iterator r1 = r1.iterator()
        Lb:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1d
            java.lang.Object r2 = r1.next()
            M6.d r2 = (M6.d) r2
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r2 = r2.f12307a
            r0.pushBack(r2)
            goto Lb
        L1d:
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r1 = r4.f7279f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r1 = r1.get()
            boolean r2 = r4.f7281h
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r1 = r1.addStoreItemToLibrary(r0, r2)
            com.apple.android.medialibrary.results.SVMediaError r2 = new com.apple.android.medialibrary.results.SVMediaError
            int r3 = r1.errorCode()
            r2.<init>(r3)
            r1.deallocate()
            r0.deallocate()
            r0 = 0
            r4.r(r5, r2, r0)
            return
    }
}
