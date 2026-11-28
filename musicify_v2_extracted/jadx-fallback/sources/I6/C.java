package I6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C extends I6.V<p472x6.a> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.String f7216h = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7218g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            java.lang.Class<I6.C$a> r0 = I6.C.a.class
            java.lang.String r0 = r0.getSimpleName()
            I6.C.f7216h = r0
            return
    }

    public C(int r2, M6.d r3, com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r4, com.apple.android.medialibrary.library.a r5) {
            r1 = this;
            java.lang.String r0 = I6.C.f7216h
            r1.<init>(r2, r0, r5)
            r1.f7217f = r4
            r1.f7218g = r3
            return
    }

    @Override // I6.V
    public final void u(p522zh.o<? super p472x6.a> r4) {
            r3 = this;
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.ResetCollaborationInviteUrlCallback r0 = new com.apple.android.medialibrary.javanative.medialibrary.callbacks.ResetCollaborationInviteUrlCallback
            Ah.b r1 = r3.f7272d
            G6.g r2 = r3.f7271c
            r0.<init>(r4, r1, r2)
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r4 = r3.f7217f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r4 = r4.get()
            M6.d r3 = r3.f7218g
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r3 = r3.f12307a
            r4.resetCollaborationInviteUrl(r3, r0)
            r0.deallocate()
            return
    }
}
