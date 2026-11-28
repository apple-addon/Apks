package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.EndCollaborationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;
import p947x6.C24914a;

/* JADX INFO: renamed from: I6.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2305r extends AbstractC2287V<C24914a> {

    /* JADX INFO: renamed from: h */
    public static final String f7415h = a.class.getSimpleName();

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f7416f;

    /* JADX INFO: renamed from: g */
    public final C3651d f7417g;

    /* JADX INFO: renamed from: I6.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C2305r(int i10, C3651d c3651d, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, C10503a c10503a) {
        super(i10, f7415h, c10503a);
        this.f7416f = sVMediaLibraryPtr;
        this.f7417g = c3651d;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super C24914a> interfaceC25929o) {
        EndCollaborationCallback endCollaborationCallback = new EndCollaborationCallback(interfaceC25929o, this.f7347d, this.f7346c);
        this.f7416f.get().endCollaboration(this.f7417g.f12459a, endCollaborationCallback);
        endCollaborationCallback.deallocate();
    }
}
