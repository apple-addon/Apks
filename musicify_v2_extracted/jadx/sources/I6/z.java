package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z extends V<SVMediaError> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f7368k = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f7369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final M6.d f7371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f7372i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f7373j;

    public z(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, M6.d dVar, M6.d dVar2, String str, String str2, com.apple.android.medialibrary.library.a aVar, int i10) {
        super(i10, "z", aVar);
        this.f7369f = sVMediaLibraryPtr;
        this.f7370g = dVar;
        this.f7371h = dVar2;
        this.f7372i = str;
        this.f7373j = str2;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        MediaErr.MediaError mediaErrorReactionToPlaylistItem = this.f7369f.get().reactionToPlaylistItem(this.f7370g.f12307a, this.f7371h.f12307a, this.f7372i, this.f7373j);
        SVMediaError sVMediaError = new SVMediaError(mediaErrorReactionToPlaylistItem.errorCode());
        mediaErrorReactionToPlaylistItem.deallocate();
        r(oVar, sVMediaError, null);
    }
}
