package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.SVMediaError;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;

/* JADX INFO: renamed from: I6.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2268B extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f7286i = 0;

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f7287f;

    /* JADX INFO: renamed from: g */
    public final C3651d f7288g;

    /* JADX INFO: renamed from: h */
    public final int f7289h;

    public C2268B(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, C3651d c3651d, int i10, C10503a c10503a, int i11) {
        super(i11, "B", c10503a);
        this.f7287f = sVMediaLibraryPtr;
        this.f7288g = c3651d;
        this.f7289h = i10;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        MediaErr.MediaError mediaErrorRemoveItemFromPlaylist = this.f7287f.get().removeItemFromPlaylist(this.f7288g.f12459a, this.f7289h);
        SVMediaError sVMediaError = new SVMediaError(mediaErrorRemoveItemFromPlaylist.errorCode());
        mediaErrorRemoveItemFromPlaylist.deallocate();
        m1455r(interfaceC25929o, sVMediaError, null);
    }
}
