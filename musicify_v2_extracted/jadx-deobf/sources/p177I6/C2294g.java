package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.SVMediaError;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;

/* JADX INFO: renamed from: I6.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2294g extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f7373i = 0;

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f7374f;

    /* JADX INFO: renamed from: g */
    public final C3651d f7375g;

    /* JADX INFO: renamed from: h */
    public final String f7376h;

    public C2294g(int i10, C3651d c3651d, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, C10503a c10503a, String str) {
        super(i10, "g", c10503a);
        this.f7374f = sVMediaLibraryPtr;
        this.f7375g = c3651d;
        this.f7376h = str;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        MediaErr.MediaError mediaErrorAddArtworkRecipeToPlaylist = this.f7374f.get().addArtworkRecipeToPlaylist(this.f7375g.f12459a, this.f7376h, false);
        SVMediaError sVMediaError = new SVMediaError(mediaErrorAddArtworkRecipeToPlaylist.errorCode());
        mediaErrorAddArtworkRecipeToPlaylist.deallocate();
        m1455r(interfaceC25929o, sVMediaError, null);
    }
}
