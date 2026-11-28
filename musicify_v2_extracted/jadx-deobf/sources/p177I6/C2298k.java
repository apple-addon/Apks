package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.SVMediaError;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;
import p280N6.C3924l;

/* JADX INFO: renamed from: I6.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2298k extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f7395j = 0;

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f7396f;

    /* JADX INFO: renamed from: g */
    public final C3651d f7397g;

    /* JADX INFO: renamed from: h */
    public final int f7398h;

    /* JADX INFO: renamed from: i */
    public final C3924l.b f7399i;

    public C2298k(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, C3651d c3651d, int i10, C3924l.b bVar, C10503a c10503a, int i11) {
        super(i11, "ChangePlistSortDesc", c10503a);
        this.f7396f = sVMediaLibraryPtr;
        this.f7397g = c3651d;
        this.f7398h = i10;
        this.f7399i = bVar;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        MediaErr.MediaError mediaErrorChangePlaylistSortDescriptor = this.f7396f.get().changePlaylistSortDescriptor(this.f7397g.f12459a, this.f7398h, this.f7399i.ordinal());
        SVMediaError sVMediaError = new SVMediaError(mediaErrorChangePlaylistSortDescriptor.errorCode());
        mediaErrorChangePlaylistSortDescriptor.deallocate();
        m1455r(interfaceC25929o, sVMediaError, null);
    }
}
