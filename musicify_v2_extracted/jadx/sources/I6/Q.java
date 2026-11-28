package I6;

import android.content.Context;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateProgressEventCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends V<SVMediaError> {
    public static final /* synthetic */ int l = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f7258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f7259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MediaLibrary.g f7260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Xh.c f7261i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public UpdateLibraryOperationCallback f7262j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public UpdateProgressEventCallback f7263k;

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        this.f7262j = new UpdateLibraryOperationCallback(new O(this, oVar));
        this.f7263k = new UpdateProgressEventCallback(new P());
        this.f7259g.get().updateLibrary(this.f7260h.a(), this.f7262j, this.f7263k).deallocate();
        this.f7262j.deallocate();
    }
}
