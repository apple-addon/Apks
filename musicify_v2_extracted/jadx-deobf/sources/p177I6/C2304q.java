package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import p1000zh.InterfaceC25929o;

/* JADX INFO: renamed from: I6.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2304q extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: h */
    public static final String f7412h = C2306s.class.getSimpleName();

    /* JADX INFO: renamed from: f */
    public SVMediaLibrary.SVMediaLibraryPtr f7413f;

    /* JADX INFO: renamed from: g */
    public boolean f7414g;

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        MediaErr.MediaError privateListening = this.f7413f.get().setPrivateListening(this.f7414g);
        SVMediaError sVMediaError = new SVMediaError(privateListening.errorCode());
        privateListening.deallocate();
        m1455r(interfaceC25929o, sVMediaError, null);
    }
}
