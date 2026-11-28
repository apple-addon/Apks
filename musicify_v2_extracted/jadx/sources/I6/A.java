package I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.RemoveCollaborationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A extends V<p472x6.a> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f7208i = a.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f7209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f7211h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public A(int i10, M6.d dVar, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, com.apple.android.medialibrary.library.a aVar, String str) {
        super(i10, f7208i, aVar);
        this.f7209f = sVMediaLibraryPtr;
        this.f7210g = dVar;
        this.f7211h = str;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super p472x6.a> oVar) {
        RemoveCollaborationCallback removeCollaborationCallback = new RemoveCollaborationCallback(oVar, this.f7272d, this.f7271c);
        this.f7209f.get().removeCollaboration(this.f7210g.f12307a, this.f7211h, removeCollaborationCallback);
        removeCollaborationCallback.deallocate();
    }
}
