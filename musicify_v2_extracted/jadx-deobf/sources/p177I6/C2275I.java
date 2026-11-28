package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.StartCollaborationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;
import p947x6.C24914a;

/* JADX INFO: renamed from: I6.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2275I extends AbstractC2287V<C24914a> {

    /* JADX INFO: renamed from: i */
    public static final String f7309i = a.class.getSimpleName();

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f7310f;

    /* JADX INFO: renamed from: g */
    public final C3651d f7311g;

    /* JADX INFO: renamed from: h */
    public final boolean f7312h;

    /* JADX INFO: renamed from: I6.I$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C2275I(int i10, C10503a c10503a, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, C3651d c3651d, boolean z10) {
        super(i10, f7309i, c10503a);
        this.f7310f = sVMediaLibraryPtr;
        this.f7311g = c3651d;
        this.f7312h = z10;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super C24914a> interfaceC25929o) {
        StartCollaborationCallback startCollaborationCallback = new StartCollaborationCallback(interfaceC25929o, this.f7347d, this.f7346c);
        this.f7310f.get().startCollaboration(this.f7311g.f12459a, this.f7312h, startCollaborationCallback);
        startCollaborationCallback.deallocate();
    }
}
