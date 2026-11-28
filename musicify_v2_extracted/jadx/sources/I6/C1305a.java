package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;

/* JADX INFO: renamed from: I6.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1305a extends V<SVMediaError> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f7273i = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f7274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f7276h;

    public C1305a(int i10, M6.d dVar, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, com.apple.android.medialibrary.library.a aVar, String str) {
        super(i10, CarrierLinkQueryParameters.ADAM_ID, aVar);
        this.f7274f = sVMediaLibraryPtr;
        this.f7275g = dVar;
        this.f7276h = str;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        MediaErr.MediaError mediaErrorAddArtworkURLToPlaylist = this.f7274f.get().addArtworkURLToPlaylist(this.f7275g.f12307a, this.f7276h);
        SVMediaError sVMediaError = new SVMediaError(mediaErrorAddArtworkURLToPlaylist.errorCode());
        mediaErrorAddArtworkURLToPlaylist.deallocate();
        r(oVar, sVMediaError, null);
    }
}
