package com.apple.android.music.common;

import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import com.apple.android.music.R;
import eightbitlab.com.blurview.BlurView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y extends DrawerLayout.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f40717a;

    public Y(MainActivity mainActivity) {
        this.f40717a = mainActivity;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.h, androidx.drawerlayout.widget.DrawerLayout.e
    public final void b(View drawerView) {
        kotlin.jvm.internal.l.g(drawerView, "drawerView");
        p338q8.S s10 = this.f40717a.f40505c1;
        if (s10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        BlurView blurView = s10.f71049Z;
        if (blurView != null) {
            blurView.setVisibility(8);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.h, androidx.drawerlayout.widget.DrawerLayout.e
    public final void c(View drawerView, float f10) {
        kotlin.jvm.internal.l.g(drawerView, "drawerView");
        MainActivity mainActivity = this.f40717a;
        p338q8.S s10 = mainActivity.f40505c1;
        if (s10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        BlurView blurView = s10.f71049Z;
        if (blurView != null) {
            if (blurView.getVisibility() != 0) {
                blurView.setVisibility(0);
            }
            blurView.setTranslationX((1 - f10) * blurView.getWidth() * (mainActivity.getResources().getBoolean(R.bool.isrtl) ? 1 : -1));
        }
    }
}
