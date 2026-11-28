package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;

/* JADX INFO: renamed from: I6.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1321q extends V<SVMediaError> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f7336h = C1322s.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f7337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7338g;

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        MediaErr.MediaError privateListening = this.f7337f.get().setPrivateListening(this.f7338g);
        SVMediaError sVMediaError = new SVMediaError(privateListening.errorCode());
        privateListening.deallocate();
        r(oVar, sVMediaError, null);
    }
}
