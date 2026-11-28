package p900uf;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.Rect;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.navigation.NavigationView;
import p855rf.C22972l;

/* JADX INFO: renamed from: uf.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC23525k implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NavigationView f78727a;

    public ViewTreeObserverOnGlobalLayoutListenerC23525k(NavigationView navigationView) {
        this.f78727a = navigationView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Activity activity;
        NavigationView navigationView = this.f78727a;
        int[] iArr = navigationView.f56385x;
        navigationView.getLocationOnScreen(iArr);
        boolean z10 = true;
        boolean z11 = iArr[1] == 0;
        C22972l c22972l = navigationView.f56382j;
        if (c22972l.f76787Z != z11) {
            c22972l.f76787Z = z11;
            int i10 = (c22972l.f76790b.getChildCount() <= 0 && c22972l.f76787Z) ? c22972l.f76791b0 : 0;
            NavigationMenuView navigationMenuView = c22972l.f76788a;
            navigationMenuView.setPadding(0, i10, 0, navigationMenuView.getPaddingBottom());
        }
        navigationView.setDrawTopInsetForeground(z11 && navigationView.f56372L);
        int i11 = iArr[0];
        navigationView.setDrawLeftInsetForeground(i11 == 0 || navigationView.getWidth() + i11 == 0);
        Context context = navigationView.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activity = null;
                break;
            } else {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        if (activity != null) {
            Rect bounds = ((WindowManager) activity.getSystemService("window")).getCurrentWindowMetrics().getBounds();
            navigationView.setDrawBottomInsetForeground((bounds.height() - navigationView.getHeight() == iArr[1]) && (Color.alpha(activity.getWindow().getNavigationBarColor()) != 0) && navigationView.f56373M);
            if (bounds.width() != iArr[0] && bounds.width() - navigationView.getWidth() != iArr[0]) {
                z10 = false;
            }
            navigationView.setDrawRightInsetForeground(z10);
        }
    }
}
