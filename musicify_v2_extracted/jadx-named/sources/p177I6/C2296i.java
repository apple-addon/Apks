package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.ChangeCollaborationInviteTypeCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;
import p947x6.C24914a;

/* JADX INFO: renamed from: I6.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2296i extends AbstractC2287V<C24914a> {

    /* JADX INFO: renamed from: i */
    public static final String f7381i = a.class.getSimpleName();

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f7382f;

    /* JADX INFO: renamed from: g */
    public final C3651d f7383g;

    /* JADX INFO: renamed from: h */
    public final boolean f7384h;

    /* JADX INFO: renamed from: I6.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C2296i(int i10, C10503a c10503a, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, C3651d c3651d, boolean z10) {
        super(i10, f7381i, c10503a);
        this.f7382f = sVMediaLibraryPtr;
        this.f7383g = c3651d;
        this.f7384h = z10;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super C24914a> interfaceC25929o) {
        ChangeCollaborationInviteTypeCallback changeCollaborationInviteTypeCallback = new ChangeCollaborationInviteTypeCallback(interfaceC25929o, this.f7347d, this.f7346c);
        this.f7382f.get().changeCollaborationInviteType(this.f7383g.f12459a, this.f7384h, changeCollaborationInviteTypeCallback);
        changeCollaborationInviteTypeCallback.deallocate();
    }
}
