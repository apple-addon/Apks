package p481X3;

import androidx.appcompat.view.menu.C8608h;
import androidx.appcompat.widget.Toolbar;
import androidx.media3.exoplayer.drm.C9202a;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.library2.C12782H;
import com.apple.android.music.library2.LibraryTabbedContentFragment;

/* JADX INFO: renamed from: X3.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7657x implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26116a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f26117b;

    public /* synthetic */ RunnableC7657x(Object obj, int i10) {
        this.f26116a = i10;
        this.f26117b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f26117b;
        switch (this.f26116a) {
            case 0:
                C7650q.c cVar = (C7650q.c) obj;
                cVar.f26111a.postVsyncCallback(cVar);
                break;
            case 1:
                ((C9202a) obj).mo12962d(null);
                break;
            case 2:
                int i10 = LibraryTabbedContentFragment.f45366W;
                LibraryTabbedContentFragment libraryTabbedContentFragment = (LibraryTabbedContentFragment) obj;
                if (libraryTabbedContentFragment.getContext() != null && libraryTabbedContentFragment.isAdded()) {
                    libraryTabbedContentFragment.showLoader(false);
                    C12782H c12782h = libraryTabbedContentFragment.f45380g;
                    int size = c12782h != null ? c12782h.f45285l.size() : 0;
                    if (!libraryTabbedContentFragment.mo16563V() || size <= 0) {
                        libraryTabbedContentFragment.m16571a1(SVMediaError.EnumC10513a.Unknown);
                    }
                    break;
                }
                break;
            default:
                Toolbar.C8652f c8652f = ((Toolbar) obj).f30199r0;
                C8608h c8608h = c8652f != null ? c8652f.f30214b : null;
                if (c8608h != null) {
                    c8608h.collapseActionView();
                }
                break;
        }
    }
}
