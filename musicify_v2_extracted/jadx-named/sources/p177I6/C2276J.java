package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.SVMediaError;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;

/* JADX INFO: renamed from: I6.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2276J extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f7313h = 0;

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f7314f;

    /* JADX INFO: renamed from: g */
    public final C3651d f7315g;

    public C2276J(int i10, C3651d c3651d, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, C10503a c10503a) {
        super(i10, "J", c10503a);
        this.f7314f = sVMediaLibraryPtr;
        this.f7315g = c3651d;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        MediaErr.MediaError mediaErrorSyncPlaylistToCloud = this.f7314f.get().syncPlaylistToCloud(this.f7315g.f12459a);
        SVMediaError sVMediaError = new SVMediaError(mediaErrorSyncPlaylistToCloud.errorCode());
        mediaErrorSyncPlaylistToCloud.deallocate();
        m1455r(interfaceC25929o, sVMediaError, null);
    }
}
