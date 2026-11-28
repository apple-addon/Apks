package F6;

import com.airbnb.epoxy.C3241s;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3919b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f3918a = i10;
        this.f3919b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3241s adapter;
        Object obj = this.f3919b;
        switch (this.f3918a) {
            case 0:
                ((com.apple.android.medialibrary.results.i) obj).release();
                break;
            default:
                int i10 = LibraryRecyclerContentFragment.f44101d0;
                LibraryRecyclerContentFragment libraryRecyclerContentFragment = (LibraryRecyclerContentFragment) obj;
                if (libraryRecyclerContentFragment.getContext() != null && libraryRecyclerContentFragment.isAdded()) {
                    libraryRecyclerContentFragment.showLoader(false);
                    LibraryMainContentEpoxyController libraryMainContentEpoxyController = libraryRecyclerContentFragment.f44122y;
                    if (libraryMainContentEpoxyController != null && (adapter = libraryMainContentEpoxyController.getAdapter()) != null && adapter.l == 0) {
                        libraryRecyclerContentFragment.a1(SVMediaError.a.Unknown);
                        break;
                    }
                }
                break;
        }
    }
}
