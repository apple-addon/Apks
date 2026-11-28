package com.apple.android.music.common.fragment;

import android.view.View;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.drawerlayout.widget.DrawerLayout;
import eightbitlab.com.blurview.BlurView;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11902t extends DrawerLayout.AbstractC8968h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ComposeView f42787a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BlurView f42788b;

    public C11902t(ComposeView composeView, BlurView blurView) {
        this.f42787a = composeView;
        this.f42788b = blurView;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC8968h, androidx.drawerlayout.widget.DrawerLayout.InterfaceC8965e
    /* JADX INFO: renamed from: c */
    public final void mo12114c(View drawerView, float f10) {
        C19981l.m26525g(drawerView, "drawerView");
        ComposeView composeView = this.f42787a;
        if (composeView != null) {
            composeView.setAlpha(1 - f10);
        }
        BlurView blurView = this.f42788b;
        if (blurView != null) {
            blurView.setAlpha(1 - f10);
        }
    }
}
