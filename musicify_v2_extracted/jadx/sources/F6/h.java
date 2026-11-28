package F6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends n<Boolean> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f3928g = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f3929f;

    public h(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, com.apple.android.medialibrary.library.a aVar, int i10) {
        super(i10, "h", aVar);
        this.f3929f = sVMediaLibraryPtr;
    }

    @Override // F6.n
    public final void t(p522zh.o<? super Boolean> oVar) {
        r(oVar, Boolean.valueOf(this.f3929f.get().pinLimitReached()), null);
    }
}
