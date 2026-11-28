package F6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends F6.n<java.lang.Boolean> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f3928g = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f3929f;

    public h(com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r2, com.apple.android.medialibrary.library.a r3, int r4) {
            r1 = this;
            java.lang.String r0 = "h"
            r1.<init>(r4, r0, r3)
            r1.f3929f = r2
            return
    }

    @Override // F6.n
    public final void t(p522zh.o<? super java.lang.Boolean> r3) {
            r2 = this;
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r2.f3929f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r0 = r0.get()
            boolean r0 = r0.pinLimitReached()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 0
            r2.r(r3, r0, r1)
            return
    }
}
