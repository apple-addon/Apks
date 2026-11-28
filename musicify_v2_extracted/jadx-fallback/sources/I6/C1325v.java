package I6;

/* JADX INFO: renamed from: I6.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1325v extends I6.V<p472x6.a> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final java.lang.String f7357i = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7358f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f7359g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f7360h;

    /* JADX INFO: renamed from: I6.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            java.lang.Class<I6.v$a> r0 = I6.C1325v.a.class
            java.lang.String r0 = r0.getSimpleName()
            I6.C1325v.f7357i = r0
            return
    }

    public C1325v(int r2, com.apple.android.medialibrary.library.a r3, com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r4, java.lang.String r5, java.lang.String r6) {
            r1 = this;
            java.lang.String r0 = I6.C1325v.f7357i
            r1.<init>(r2, r0, r3)
            r1.f7358f = r4
            r1.f7359g = r5
            r1.f7360h = r6
            return
    }

    @Override // I6.V
    public final void u(p522zh.o<? super p472x6.a> r4) {
            r3 = this;
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.JoinCollaborationCallback r0 = new com.apple.android.medialibrary.javanative.medialibrary.callbacks.JoinCollaborationCallback
            Ah.b r1 = r3.f7272d
            G6.g r2 = r3.f7271c
            r0.<init>(r4, r1, r2)
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r4 = r3.f7358f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r4 = r4.get()
            java.lang.String r1 = r3.f7359g
            java.lang.String r3 = r3.f7360h
            r4.joinCollaboration(r1, r3, r0)
            r0.deallocate()
            return
    }
}
