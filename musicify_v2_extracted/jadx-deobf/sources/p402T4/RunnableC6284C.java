package p402T4;

import androidx.paging.LivePagedList;
import com.apple.android.music.groupings.EditorialGroupingViewFragment;

/* JADX INFO: renamed from: T4.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC6284C implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21108a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f21109b;

    public /* synthetic */ RunnableC6284C(Object obj, int i10) {
        this.f21108a = i10;
        this.f21109b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f21109b;
        switch (this.f21108a) {
            case 0:
                LivePagedList.refreshRetryCallback$lambda$0((LivePagedList) obj);
                break;
            default:
                int i10 = EditorialGroupingViewFragment.f44472j;
                EditorialGroupingViewFragment editorialGroupingViewFragment = (EditorialGroupingViewFragment) obj;
                if (editorialGroupingViewFragment.getContext() != null) {
                    editorialGroupingViewFragment.showLoader(false);
                    editorialGroupingViewFragment.showResponseErrorPage(true);
                }
                break;
        }
    }
}
