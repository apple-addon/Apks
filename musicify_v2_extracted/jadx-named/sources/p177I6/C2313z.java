package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.SVMediaError;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;

/* JADX INFO: renamed from: I6.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2313z extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f7445k = 0;

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f7446f;

    /* JADX INFO: renamed from: g */
    public final C3651d f7447g;

    /* JADX INFO: renamed from: h */
    public final C3651d f7448h;

    /* JADX INFO: renamed from: i */
    public final String f7449i;

    /* JADX INFO: renamed from: j */
    public final String f7450j;

    public C2313z(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, C3651d c3651d, C3651d c3651d2, String str, String str2, C10503a c10503a, int i10) {
        super(i10, "z", c10503a);
        this.f7446f = sVMediaLibraryPtr;
        this.f7447g = c3651d;
        this.f7448h = c3651d2;
        this.f7449i = str;
        this.f7450j = str2;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        MediaErr.MediaError mediaErrorReactionToPlaylistItem = this.f7446f.get().reactionToPlaylistItem(this.f7447g.f12459a, this.f7448h.f12459a, this.f7449i, this.f7450j);
        SVMediaError sVMediaError = new SVMediaError(mediaErrorReactionToPlaylistItem.errorCode());
        mediaErrorReactionToPlaylistItem.deallocate();
        m1455r(interfaceC25929o, sVMediaError, null);
    }
}
