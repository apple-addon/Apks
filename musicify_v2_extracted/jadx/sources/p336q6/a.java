package p336q6;

import android.view.View;
import android.view.ViewTreeObserver;
import com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f69399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StickyHeaderLinearLayoutManager f69400b;

    public a(View view, StickyHeaderLinearLayoutManager stickyHeaderLinearLayoutManager) {
        this.f69399a = view;
        this.f69400b = stickyHeaderLinearLayoutManager;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f69399a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        StickyHeaderLinearLayoutManager stickyHeaderLinearLayoutManager = this.f69400b;
        int i10 = stickyHeaderLinearLayoutManager.f37545n0;
        if (i10 != -1) {
            stickyHeaderLinearLayoutManager.u1(i10, stickyHeaderLinearLayoutManager.f37546o0);
            stickyHeaderLinearLayoutManager.f37545n0 = -1;
            stickyHeaderLinearLayoutManager.f37546o0 = Integer.MIN_VALUE;
        }
    }
}
