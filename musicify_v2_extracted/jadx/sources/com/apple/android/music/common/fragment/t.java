package com.apple.android.music.common.fragment;

import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.drawerlayout.widget.DrawerLayout;
import eightbitlab.com.blurview.BlurView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends DrawerLayout.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ComposeView f41594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BlurView f41595b;

    public t(ComposeView composeView, BlurView blurView) {
        this.f41594a = composeView;
        this.f41595b = blurView;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.h, androidx.drawerlayout.widget.DrawerLayout.e
    public final void c(View drawerView, float f10) {
        kotlin.jvm.internal.l.g(drawerView, "drawerView");
        ComposeView composeView = this.f41594a;
        if (composeView != null) {
            composeView.setAlpha(1 - f10);
        }
        BlurView blurView = this.f41595b;
        if (blurView != null) {
            blurView.setAlpha(1 - f10);
        }
    }
}
