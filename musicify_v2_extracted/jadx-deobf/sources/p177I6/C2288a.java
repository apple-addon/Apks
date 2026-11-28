package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;

/* JADX INFO: renamed from: I6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2288a extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f7348i = 0;

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f7349f;

    /* JADX INFO: renamed from: g */
    public final C3651d f7350g;

    /* JADX INFO: renamed from: h */
    public final String f7351h;

    public C2288a(int i10, C3651d c3651d, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, C10503a c10503a, String str) {
        super(i10, CarrierLinkQueryParameters.ADAM_ID, c10503a);
        this.f7349f = sVMediaLibraryPtr;
        this.f7350g = c3651d;
        this.f7351h = str;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        MediaErr.MediaError mediaErrorAddArtworkURLToPlaylist = this.f7349f.get().addArtworkURLToPlaylist(this.f7350g.f12459a, this.f7351h);
        SVMediaError sVMediaError = new SVMediaError(mediaErrorAddArtworkURLToPlaylist.errorCode());
        mediaErrorAddArtworkURLToPlaylist.deallocate();
        m1455r(interfaceC25929o, sVMediaError, null);
    }
}
