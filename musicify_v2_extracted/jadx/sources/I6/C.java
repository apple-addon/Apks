package I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.ResetCollaborationInviteUrlCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C extends V<p472x6.a> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f7216h = a.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f7217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7218g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C(int i10, M6.d dVar, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, com.apple.android.medialibrary.library.a aVar) {
        super(i10, f7216h, aVar);
        this.f7217f = sVMediaLibraryPtr;
        this.f7218g = dVar;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super p472x6.a> oVar) {
        ResetCollaborationInviteUrlCallback resetCollaborationInviteUrlCallback = new ResetCollaborationInviteUrlCallback(oVar, this.f7272d, this.f7271c);
        this.f7217f.get().resetCollaborationInviteUrl(this.f7218g.f12307a, resetCollaborationInviteUrlCallback);
        resetCollaborationInviteUrlCallback.deallocate();
    }
}
