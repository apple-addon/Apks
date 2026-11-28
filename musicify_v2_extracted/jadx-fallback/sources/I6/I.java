package I6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I extends I6.V<p472x6.a> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final java.lang.String f7235i = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7237g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7238h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            java.lang.Class<I6.I$a> r0 = I6.I.a.class
            java.lang.String r0 = r0.getSimpleName()
            I6.I.f7235i = r0
            return
    }

    public I(int r2, com.apple.android.medialibrary.library.a r3, com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r4, M6.d r5, boolean r6) {
            r1 = this;
            java.lang.String r0 = I6.I.f7235i
            r1.<init>(r2, r0, r3)
            r1.f7236f = r4
            r1.f7237g = r5
            r1.f7238h = r6
            return
    }

    @Override // I6.V
    public final void u(p522zh.o<? super p472x6.a> r4) {
            r3 = this;
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.StartCollaborationCallback r0 = new com.apple.android.medialibrary.javanative.medialibrary.callbacks.StartCollaborationCallback
            Ah.b r1 = r3.f7272d
            G6.g r2 = r3.f7271c
            r0.<init>(r4, r1, r2)
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r4 = r3.f7236f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r4 = r4.get()
            M6.d r1 = r3.f7237g
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r1 = r1.f12307a
            boolean r3 = r3.f7238h
            r4.startCollaboration(r1, r3, r0)
            r0.deallocate()
            return
    }
}
