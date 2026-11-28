package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;

/* JADX INFO: renamed from: I6.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2284S extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: f */
    public SVMediaLibrary.SVMediaLibraryPtr f7339f;

    /* JADX INFO: renamed from: g */
    public C3651d f7340g;

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: t */
    public final boolean mo3636t() {
        return this.f7346c.mo2673z();
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        SVMediaError sVMediaError = new SVMediaError();
        MediaErr.MediaError mediaErrorIncrementPlayCount = this.f7339f.get().incrementPlayCount(this.f7340g.f12459a);
        if (mediaErrorIncrementPlayCount != null) {
            sVMediaError = new SVMediaError(mediaErrorIncrementPlayCount.errorCode());
            mediaErrorIncrementPlayCount.deallocate();
        }
        m1455r(interfaceC25929o, sVMediaError, null);
    }
}
