package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.LeaveCollaborationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;
import p947x6.C24914a;

/* JADX INFO: renamed from: I6.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2310w extends AbstractC2287V<C24914a> {

    /* JADX INFO: renamed from: h */
    public static final String f7438h = a.class.getSimpleName();

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f7439f;

    /* JADX INFO: renamed from: g */
    public final C3651d f7440g;

    /* JADX INFO: renamed from: I6.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C2310w(int i10, C3651d c3651d, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, C10503a c10503a) {
        super(i10, f7438h, c10503a);
        this.f7439f = sVMediaLibraryPtr;
        this.f7440g = c3651d;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super C24914a> interfaceC25929o) {
        LeaveCollaborationCallback leaveCollaborationCallback = new LeaveCollaborationCallback(interfaceC25929o, this.f7347d, this.f7346c);
        this.f7439f.get().leaveCollaboration(this.f7440g.f12459a, leaveCollaborationCallback);
        leaveCollaborationCallback.deallocate();
    }
}
