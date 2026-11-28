package I6;

/* JADX INFO: renamed from: I6.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1316l extends I6.V<p434v6.b> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f7325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.callbacks.ContextCheckCallback f7326h;

    @Override // I6.V
    public final void u(p522zh.o<? super p434v6.b> r5) {
            r4 = this;
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.ContextCheckCallback r0 = new com.apple.android.medialibrary.javanative.medialibrary.callbacks.ContextCheckCallback
            Ah.b r1 = r4.f7272d
            G6.g r2 = r4.f7271c
            r0.<init>(r5, r1, r2)
            r4.f7326h = r0
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r5 = r4.f7324f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r5 = r5.get()
            org.bytedeco.javacpp.BytePointer r0 = new org.bytedeco.javacpp.BytePointer
            byte[] r1 = r4.f7325g
            r0.<init>(r1)
            int r1 = r1.length
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.ContextCheckCallback r2 = r4.f7326h
            r3 = 0
            r5.checkContext(r3, r0, r1, r2)
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.ContextCheckCallback r5 = r4.f7326h
            r5.deallocate()
            r5 = 0
            r4.f7326h = r5
            return
    }
}
