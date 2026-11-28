package p827q6;

import android.view.View;
import android.view.ViewTreeObserver;
import com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager;

/* JADX INFO: renamed from: q6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC21856a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f71104a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ StickyHeaderLinearLayoutManager f71105b;

    public ViewTreeObserverOnGlobalLayoutListenerC21856a(View view, StickyHeaderLinearLayoutManager stickyHeaderLinearLayoutManager) {
        this.f71104a = view;
        this.f71105b = stickyHeaderLinearLayoutManager;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f71104a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        StickyHeaderLinearLayoutManager stickyHeaderLinearLayoutManager = this.f71105b;
        int i10 = stickyHeaderLinearLayoutManager.f38134n0;
        if (i10 != -1) {
            stickyHeaderLinearLayoutManager.mo13417u1(i10, stickyHeaderLinearLayoutManager.f38135o0);
            stickyHeaderLinearLayoutManager.f38134n0 = -1;
            stickyHeaderLinearLayoutManager.f38135o0 = Integer.MIN_VALUE;
        }
    }
}
