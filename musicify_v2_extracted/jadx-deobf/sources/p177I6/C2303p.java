package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.download.C12349b;
import java.io.File;
import p098Ea.C1054m;
import p1000zh.InterfaceC25929o;

/* JADX INFO: renamed from: I6.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2303p extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: f */
    public SVMediaLibrary.SVMediaLibraryPtr f7409f;

    /* JADX INFO: renamed from: g */
    public C12349b f7410g;

    /* JADX INFO: renamed from: h */
    public UpdateLibraryOperationCallback f7411h;

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        C12349b c12349b = this.f7410g;
        File fileM16291d = c12349b.m16291d();
        String str = (fileM16291d == null || !fileM16291d.isDirectory()) ? "" : (String) c12349b.m16292e(false).first;
        this.f7411h = new UpdateLibraryOperationCallback(new C1054m(this, 3));
        SVMediaError sVMediaError = new SVMediaError(SVMediaError.EnumC10513a.NoError);
        if (!str.isEmpty()) {
            MediaErr.MediaError mediaErrorDeorphanLibraryItems = this.f7409f.get().deorphanLibraryItems(str, true, this.f7411h);
            sVMediaError = new SVMediaError(mediaErrorDeorphanLibraryItems.errorCode());
            mediaErrorDeorphanLibraryItems.deallocate();
        }
        m1455r(interfaceC25929o, sVMediaError, null);
        this.f7411h.deallocate();
    }
}
