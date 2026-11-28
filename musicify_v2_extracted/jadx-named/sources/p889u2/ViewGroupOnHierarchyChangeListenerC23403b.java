package p889u2;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.window.SplashScreenView;
import com.apple.android.music.common.MainActivity;
import com.google.android.exoplayer2.util.Log;
import kotlin.jvm.internal.C19981l;
import p195J3.C2482V;
import p195J3.C2483W;

/* JADX INFO: renamed from: u2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewGroupOnHierarchyChangeListenerC23403b implements ViewGroup.OnHierarchyChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23405d f78145a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MainActivity f78146b;

    public ViewGroupOnHierarchyChangeListenerC23403b(C23405d c23405d, MainActivity mainActivity) {
        this.f78145a = c23405d;
        this.f78146b = mainActivity;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        if (C2482V.m3959b(view2)) {
            SplashScreenView child = C2483W.m3960a(view2);
            this.f78145a.getClass();
            C19981l.m26525g(child, "child");
            WindowInsets windowInsetsBuild = new WindowInsets.Builder().build();
            C19981l.m26524f(windowInsetsBuild, "build(...)");
            Rect rect = new Rect(Integer.MIN_VALUE, Integer.MIN_VALUE, Log.LOG_LEVEL_OFF, Log.LOG_LEVEL_OFF);
            if (windowInsetsBuild == child.getRootView().computeSystemWindowInsets(windowInsetsBuild, rect)) {
                rect.isEmpty();
            }
            View decorView = this.f78146b.getWindow().getDecorView();
            C19981l.m26523e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) decorView).setOnHierarchyChangeListener(null);
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
    }
}
