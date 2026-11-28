package I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.StartCollaborationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I extends V<p472x6.a> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f7235i = a.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f7236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7237g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7238h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public I(int i10, com.apple.android.medialibrary.library.a aVar, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, M6.d dVar, boolean z10) {
        super(i10, f7235i, aVar);
        this.f7236f = sVMediaLibraryPtr;
        this.f7237g = dVar;
        this.f7238h = z10;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super p472x6.a> oVar) {
        StartCollaborationCallback startCollaborationCallback = new StartCollaborationCallback(oVar, this.f7272d, this.f7271c);
        this.f7236f.get().startCollaboration(this.f7237g.f12307a, this.f7238h, startCollaborationCallback);
        startCollaborationCallback.deallocate();
    }
}
