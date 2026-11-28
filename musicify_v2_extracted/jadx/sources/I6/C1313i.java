package I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.ChangeCollaborationInviteTypeCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;

/* JADX INFO: renamed from: I6.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1313i extends V<p472x6.a> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f7306i = a.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f7307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7309h;

    /* JADX INFO: renamed from: I6.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C1313i(int i10, com.apple.android.medialibrary.library.a aVar, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, M6.d dVar, boolean z10) {
        super(i10, f7306i, aVar);
        this.f7307f = sVMediaLibraryPtr;
        this.f7308g = dVar;
        this.f7309h = z10;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super p472x6.a> oVar) {
        ChangeCollaborationInviteTypeCallback changeCollaborationInviteTypeCallback = new ChangeCollaborationInviteTypeCallback(oVar, this.f7272d, this.f7271c);
        this.f7307f.get().changeCollaborationInviteType(this.f7308g.f12307a, this.f7309h, changeCollaborationInviteTypeCallback);
        changeCollaborationInviteTypeCallback.deallocate();
    }
}
