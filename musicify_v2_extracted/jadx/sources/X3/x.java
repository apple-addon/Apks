package X3;

import androidx.appcompat.widget.Toolbar;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.library2.LibraryTabbedContentFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25769b;

    public /* synthetic */ x(Object obj, int i10) {
        this.f25768a = i10;
        this.f25769b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f25769b;
        switch (this.f25768a) {
            case 0:
                q.c cVar = (q.c) obj;
                cVar.f25763a.postVsyncCallback(cVar);
                break;
            case 1:
                ((androidx.media3.exoplayer.drm.a) obj).d(null);
                break;
            case 2:
                int i10 = LibraryTabbedContentFragment.f44138W;
                LibraryTabbedContentFragment libraryTabbedContentFragment = (LibraryTabbedContentFragment) obj;
                if (libraryTabbedContentFragment.getContext() != null && libraryTabbedContentFragment.isAdded()) {
                    libraryTabbedContentFragment.showLoader(false);
                    com.apple.android.music.library2.H h3 = libraryTabbedContentFragment.f44152g;
                    int size = h3 != null ? h3.l.size() : 0;
                    if (!libraryTabbedContentFragment.V() || size <= 0) {
                        libraryTabbedContentFragment.a1(SVMediaError.a.Unknown);
                    }
                    break;
                }
                break;
            default:
                Toolbar.f fVar = ((Toolbar) obj).f29766r0;
                androidx.appcompat.view.menu.h hVar = fVar != null ? fVar.f29781b : null;
                if (hVar != null) {
                    hVar.collapseActionView();
                }
                break;
        }
    }
}
