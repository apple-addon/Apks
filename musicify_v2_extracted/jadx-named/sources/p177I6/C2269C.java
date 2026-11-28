package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.ResetCollaborationInviteUrlCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;
import p947x6.C24914a;

/* JADX INFO: renamed from: I6.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2269C extends AbstractC2287V<C24914a> {

    /* JADX INFO: renamed from: h */
    public static final String f7290h = a.class.getSimpleName();

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f7291f;

    /* JADX INFO: renamed from: g */
    public final C3651d f7292g;

    /* JADX INFO: renamed from: I6.C$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C2269C(int i10, C3651d c3651d, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, C10503a c10503a) {
        super(i10, f7290h, c10503a);
        this.f7291f = sVMediaLibraryPtr;
        this.f7292g = c3651d;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super C24914a> interfaceC25929o) {
        ResetCollaborationInviteUrlCallback resetCollaborationInviteUrlCallback = new ResetCollaborationInviteUrlCallback(interfaceC25929o, this.f7347d, this.f7346c);
        this.f7291f.get().resetCollaborationInviteUrl(this.f7292g.f12459a, resetCollaborationInviteUrlCallback);
        resetCollaborationInviteUrlCallback.deallocate();
    }
}
