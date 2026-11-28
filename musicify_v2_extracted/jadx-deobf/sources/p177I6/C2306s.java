package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import p1000zh.InterfaceC25929o;

/* JADX INFO: renamed from: I6.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2306s extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: f */
    public SVMediaLibrary.SVMediaLibraryPtr f7418f;

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        MediaErr.MediaError mediaErrorFlushPendingChanges = this.f7418f.get().flushPendingChanges();
        SVMediaError sVMediaError = new SVMediaError(mediaErrorFlushPendingChanges.errorCode());
        mediaErrorFlushPendingChanges.deallocate();
        m1455r(interfaceC25929o, sVMediaError, null);
    }
}
