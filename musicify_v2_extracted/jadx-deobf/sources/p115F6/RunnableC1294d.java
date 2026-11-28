package p115F6;

import com.airbnb.epoxy.C10451s;
import com.apple.android.medialibrary.results.C10522i;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;

/* JADX INFO: renamed from: F6.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1294d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3931a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3932b;

    public /* synthetic */ RunnableC1294d(Object obj, int i10) {
        this.f3931a = i10;
        this.f3932b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10451s adapter;
        Object obj = this.f3932b;
        switch (this.f3931a) {
            case 0:
                ((C10522i) obj).release();
                break;
            default:
                int i10 = LibraryRecyclerContentFragment.f45328d0;
                LibraryRecyclerContentFragment libraryRecyclerContentFragment = (LibraryRecyclerContentFragment) obj;
                if (libraryRecyclerContentFragment.getContext() != null && libraryRecyclerContentFragment.isAdded()) {
                    libraryRecyclerContentFragment.showLoader(false);
                    LibraryMainContentEpoxyController libraryMainContentEpoxyController = libraryRecyclerContentFragment.f45350y;
                    if (libraryMainContentEpoxyController != null && (adapter = libraryMainContentEpoxyController.getAdapter()) != null && adapter.f38124l == 0) {
                        libraryRecyclerContentFragment.m16571a1(SVMediaError.EnumC10513a.Unknown);
                        break;
                    }
                }
                break;
        }
    }
}
