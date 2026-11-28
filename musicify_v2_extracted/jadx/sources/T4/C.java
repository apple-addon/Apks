package T4;

import androidx.paging.LivePagedList;
import com.apple.android.music.groupings.EditorialGroupingViewFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20846b;

    public /* synthetic */ C(Object obj, int i10) {
        this.f20845a = i10;
        this.f20846b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f20846b;
        switch (this.f20845a) {
            case 0:
                LivePagedList.refreshRetryCallback$lambda$0((LivePagedList) obj);
                break;
            default:
                int i10 = EditorialGroupingViewFragment.f43256j;
                EditorialGroupingViewFragment editorialGroupingViewFragment = (EditorialGroupingViewFragment) obj;
                if (editorialGroupingViewFragment.getContext() != null) {
                    editorialGroupingViewFragment.showLoader(false);
                    editorialGroupingViewFragment.showResponseErrorPage(true);
                }
                break;
        }
    }
}
