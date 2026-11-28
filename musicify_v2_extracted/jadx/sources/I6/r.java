package I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.EndCollaborationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r extends V<p472x6.a> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f7339h = a.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f7340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7341g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public r(int i10, M6.d dVar, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, com.apple.android.medialibrary.library.a aVar) {
        super(i10, f7339h, aVar);
        this.f7340f = sVMediaLibraryPtr;
        this.f7341g = dVar;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super p472x6.a> oVar) {
        EndCollaborationCallback endCollaborationCallback = new EndCollaborationCallback(oVar, this.f7272d, this.f7271c);
        this.f7340f.get().endCollaboration(this.f7341g.f12307a, endCollaborationCallback);
        endCollaborationCallback.deallocate();
    }
}
