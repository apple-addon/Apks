package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;

/* JADX INFO: renamed from: I6.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1315k extends V<SVMediaError> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f7319j = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f7320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7322h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final N6.l.b f7323i;

    public C1315k(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, M6.d dVar, int i10, N6.l.b bVar, com.apple.android.medialibrary.library.a aVar, int i11) {
        super(i11, "ChangePlistSortDesc", aVar);
        this.f7320f = sVMediaLibraryPtr;
        this.f7321g = dVar;
        this.f7322h = i10;
        this.f7323i = bVar;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        MediaErr.MediaError mediaErrorChangePlaylistSortDescriptor = this.f7320f.get().changePlaylistSortDescriptor(this.f7321g.f12307a, this.f7322h, this.f7323i.ordinal());
        SVMediaError sVMediaError = new SVMediaError(mediaErrorChangePlaylistSortDescriptor.errorCode());
        mediaErrorChangePlaylistSortDescriptor.deallocate();
        r(oVar, sVMediaError, null);
    }
}
