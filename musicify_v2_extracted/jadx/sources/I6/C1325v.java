package I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.JoinCollaborationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;

/* JADX INFO: renamed from: I6.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1325v extends V<p472x6.a> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f7357i = a.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f7358f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f7359g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f7360h;

    /* JADX INFO: renamed from: I6.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C1325v(int i10, com.apple.android.medialibrary.library.a aVar, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, String str, String str2) {
        super(i10, f7357i, aVar);
        this.f7358f = sVMediaLibraryPtr;
        this.f7359g = str;
        this.f7360h = str2;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super p472x6.a> oVar) {
        JoinCollaborationCallback joinCollaborationCallback = new JoinCollaborationCallback(oVar, this.f7272d, this.f7271c);
        this.f7358f.get().joinCollaboration(this.f7359g, this.f7360h, joinCollaborationCallback);
        joinCollaborationCallback.deallocate();
    }
}
