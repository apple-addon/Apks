package com.apple.android.music.common;

import android.view.View;
import android.view.ViewGroup;
import androidx.drawerlayout.widget.DrawerLayout;
import com.apple.android.music.R;
import eightbitlab.com.blurview.BlurView;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22174S;

/* JADX INFO: renamed from: com.apple.android.music.common.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC11594W implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MainActivity f41896a;

    public ViewOnLayoutChangeListenerC11594W(MainActivity mainActivity) {
        this.f41896a = mainActivity;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        float width;
        view.removeOnLayoutChangeListener(this);
        MainActivity mainActivity = this.f41896a;
        boolean z10 = mainActivity.getResources().getBoolean(R.bool.isrtl);
        AbstractC22174S abstractC22174S = mainActivity.f41691c1;
        if (abstractC22174S == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        BlurView blurView = abstractC22174S.f72757Z;
        if (blurView != null) {
            DrawerLayout drawerLayoutM15794f1 = mainActivity.m15794f1();
            if (drawerLayoutM15794f1 == null) {
                width = (z10 ? 1 : -1) * view.getWidth();
            } else {
                View viewM12098e = drawerLayoutM15794f1.m12098e(8388611);
                if (viewM12098e != null ? DrawerLayout.m12092l(viewM12098e) : false) {
                    width = 0.0f;
                } else {
                    width = (z10 ? 1 : -1) * view.getWidth();
                }
            }
            blurView.setTranslationX(width);
        }
        AbstractC22174S abstractC22174S2 = mainActivity.f41691c1;
        if (abstractC22174S2 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        BlurView blurView2 = abstractC22174S2.f72757Z;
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
