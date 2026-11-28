package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends androidx.drawerlayout.widget.DrawerLayout.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.platform.ComposeView f41594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ eightbitlab.com.blurview.BlurView f41595b;

    public t(androidx.compose.ui.platform.ComposeView r1, eightbitlab.com.blurview.BlurView r2) {
            r0 = this;
            r0.<init>()
            r0.f41594a = r1
            r0.f41595b = r2
            return
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.h, androidx.drawerlayout.widget.DrawerLayout.e
    public final void c(android.view.View r3, float r4) {
            r2 = this;
            java.lang.String r0 = "drawerView"
            kotlin.jvm.internal.l.g(r3, r0)
            r3 = 1
            androidx.compose.ui.platform.ComposeView r0 = r2.f41594a
            if (r0 == 0) goto Lf
            float r1 = (float) r3
            float r1 = r1 - r4
            r0.setAlpha(r1)
        Lf:
            eightbitlab.com.blurview.BlurView r2 = r2.f41595b
            if (r2 == 0) goto L18
            float r3 = (float) r3
            float r3 = r3 - r4
            r2.setAlpha(r3)
        L18:
            return
    }
}
