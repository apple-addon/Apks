package I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.LeaveCollaborationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w extends V<p472x6.a> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f7361h = a.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f7362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7363g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public w(int i10, M6.d dVar, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, com.apple.android.medialibrary.library.a aVar) {
        super(i10, f7361h, aVar);
        this.f7362f = sVMediaLibraryPtr;
        this.f7363g = dVar;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super p472x6.a> oVar) {
        LeaveCollaborationCallback leaveCollaborationCallback = new LeaveCollaborationCallback(oVar, this.f7272d, this.f7271c);
        this.f7362f.get().leaveCollaboration(this.f7363g.f12307a, leaveCollaborationCallback);
        leaveCollaborationCallback.deallocate();
    }
}
