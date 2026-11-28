package com.apple.android.music.common;

import android.view.View;
import android.view.ViewGroup;
import androidx.drawerlayout.widget.DrawerLayout;
import com.apple.android.music.R;
import eightbitlab.com.blurview.BlurView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f40707a;

    public W(MainActivity mainActivity) {
        this.f40707a = mainActivity;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        float width;
        view.removeOnLayoutChangeListener(this);
        MainActivity mainActivity = this.f40707a;
        boolean z10 = mainActivity.getResources().getBoolean(R.bool.isrtl);
        p338q8.S s10 = mainActivity.f40505c1;
        if (s10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        BlurView blurView = s10.f71049Z;
        if (blurView != null) {
            DrawerLayout drawerLayoutF1 = mainActivity.f1();
            if (drawerLayoutF1 == null) {
                width = (z10 ? 1 : -1) * view.getWidth();
            } else {
                View viewE = drawerLayoutF1.e(8388611);
                if (viewE != null ? DrawerLayout.l(viewE) : false) {
                    width = 0.0f;
                } else {
                    width = (z10 ? 1 : -1) * view.getWidth();
                }
            }
            blurView.setTranslationX(width);
        }
        p338q8.S s11 = mainActivity.f40505c1;
        if (s11 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        BlurView blurView2 = s11.f71049Z;
        if (blurView2 != null) {
            ViewGroup.LayoutParams layoutParams = blurView2.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.width = view.getWidth();
            layoutParams.height = view.getHeight();
            blurView2.setLayoutParams(layoutParams);
        }
    }
}
