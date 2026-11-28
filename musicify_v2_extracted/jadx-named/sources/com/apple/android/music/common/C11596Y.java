package com.apple.android.music.common;

import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import com.apple.android.music.R;
import eightbitlab.com.blurview.BlurView;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22174S;

/* JADX INFO: renamed from: com.apple.android.music.common.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11596Y extends DrawerLayout.AbstractC8968h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MainActivity f41906a;

    public C11596Y(MainActivity mainActivity) {
        this.f41906a = mainActivity;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC8968h, androidx.drawerlayout.widget.DrawerLayout.InterfaceC8965e
    /* JADX INFO: renamed from: b */
    public final void mo12113b(View drawerView) {
        C19981l.m26525g(drawerView, "drawerView");
        AbstractC22174S abstractC22174S = this.f41906a.f41691c1;
        if (abstractC22174S == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        BlurView blurView = abstractC22174S.f72757Z;
        if (blurView != null) {
            blurView.setVisibility(8);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC8968h, androidx.drawerlayout.widget.DrawerLayout.InterfaceC8965e
    /* JADX INFO: renamed from: c */
    public final void mo12114c(View drawerView, float f10) {
        C19981l.m26525g(drawerView, "drawerView");
        MainActivity mainActivity = this.f41906a;
        AbstractC22174S abstractC22174S = mainActivity.f41691c1;
        if (abstractC22174S == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        BlurView blurView = abstractC22174S.f72757Z;
        if (blurView != null) {
            if (blurView.getVisibility() != 0) {
                blurView.setVisibility(0);
            }
            blurView.setTranslationX((1 - f10) * blurView.getWidth() * (mainActivity.getResources().getBoolean(R.bool.isrtl) ? 1 : -1));
        }
    }
}
