package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import p1000zh.InterfaceC25929o;

/* JADX INFO: renamed from: I6.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2280N extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: f */
    public SVMediaLibrary.SVMediaLibraryPtr f7328f;

    /* JADX INFO: renamed from: g */
    public String f7329g;

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        MediaErr.MediaError mediaErrorUpdateEntitiesMetadata = this.f7328f.get().updateEntitiesMetadata(this.f7329g);
        SVMediaError sVMediaError = new SVMediaError(mediaErrorUpdateEntitiesMetadata.errorCode());
        mediaErrorUpdateEntitiesMetadata.deallocate();
        m1455r(interfaceC25929o, sVMediaError, null);
    }
}
