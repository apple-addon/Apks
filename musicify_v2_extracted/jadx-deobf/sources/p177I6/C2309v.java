package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.JoinCollaborationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import p1000zh.InterfaceC25929o;
import p947x6.C24914a;

/* JADX INFO: renamed from: I6.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2309v extends AbstractC2287V<C24914a> {

    /* JADX INFO: renamed from: i */
    public static final String f7434i = a.class.getSimpleName();

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f7435f;

    /* JADX INFO: renamed from: g */
    public final String f7436g;

    /* JADX INFO: renamed from: h */
    public final String f7437h;

    /* JADX INFO: renamed from: I6.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C2309v(int i10, C10503a c10503a, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, String str, String str2) {
        super(i10, f7434i, c10503a);
        this.f7435f = sVMediaLibraryPtr;
        this.f7436g = str;
        this.f7437h = str2;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super C24914a> interfaceC25929o) {
        JoinCollaborationCallback joinCollaborationCallback = new JoinCollaborationCallback(interfaceC25929o, this.f7347d, this.f7346c);
        this.f7435f.get().joinCollaboration(this.f7436g, this.f7437h, joinCollaborationCallback);
        joinCollaborationCallback.deallocate();
    }
}
