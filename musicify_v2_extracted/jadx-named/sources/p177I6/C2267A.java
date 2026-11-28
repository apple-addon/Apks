package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.RemoveCollaborationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;
import p947x6.C24914a;

/* JADX INFO: renamed from: I6.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2267A extends AbstractC2287V<C24914a> {

    /* JADX INFO: renamed from: i */
    public static final String f7282i = a.class.getSimpleName();

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f7283f;

    /* JADX INFO: renamed from: g */
    public final C3651d f7284g;

    /* JADX INFO: renamed from: h */
    public final String f7285h;

    /* JADX INFO: renamed from: I6.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C2267A(int i10, C3651d c3651d, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, C10503a c10503a, String str) {
        super(i10, f7282i, c10503a);
        this.f7283f = sVMediaLibraryPtr;
        this.f7284g = c3651d;
        this.f7285h = str;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super C24914a> interfaceC25929o) {
        RemoveCollaborationCallback removeCollaborationCallback = new RemoveCollaborationCallback(interfaceC25929o, this.f7347d, this.f7346c);
        this.f7283f.get().removeCollaboration(this.f7284g.f12459a, this.f7285h, removeCollaborationCallback);
        removeCollaborationCallback.deallocate();
    }
}
