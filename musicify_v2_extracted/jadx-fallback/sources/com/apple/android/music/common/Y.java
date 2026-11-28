package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y extends androidx.drawerlayout.widget.DrawerLayout.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.MainActivity f40717a;

    public Y(com.apple.android.music.common.MainActivity r1) {
            r0 = this;
            r0.<init>()
            r0.f40717a = r1
            return
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.h, androidx.drawerlayout.widget.DrawerLayout.e
    public final void b(android.view.View r2) {
            r1 = this;
            java.lang.String r0 = "drawerView"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.common.MainActivity r1 = r1.f40717a
            q8.S r1 = r1.f40505c1
            if (r1 == 0) goto L15
            eightbitlab.com.blurview.BlurView r1 = r1.f71049Z
            if (r1 == 0) goto L14
            r2 = 8
            r1.setVisibility(r2)
        L14:
            return
        L15:
            java.lang.String r1 = "binding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.h, androidx.drawerlayout.widget.DrawerLayout.e
    public final void c(android.view.View r3, float r4) {
            r2 = this;
            java.lang.String r0 = "drawerView"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.common.MainActivity r2 = r2.f40717a
            q8.S r3 = r2.f40505c1
            if (r3 == 0) goto L38
            eightbitlab.com.blurview.BlurView r3 = r3.f71049Z
            if (r3 == 0) goto L37
            int r0 = r3.getVisibility()
            if (r0 != 0) goto L16
            goto L1a
        L16:
            r0 = 0
            r3.setVisibility(r0)
        L1a:
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2131034134(0x7f050016, float:1.7678777E38)
            boolean r2 = r2.getBoolean(r0)
            r0 = 1
            float r1 = (float) r0
            float r1 = r1 - r4
            int r4 = r3.getWidth()
            float r4 = (float) r4
            float r1 = r1 * r4
            if (r2 == 0) goto L31
            goto L32
        L31:
            r0 = -1
        L32:
            float r2 = (float) r0
            float r1 = r1 * r2
            r3.setTranslationX(r1)
        L37:
            return
        L38:
            java.lang.String r2 = "binding"
            kotlin.jvm.internal.l.m(r2)
            r2 = 0
            throw r2
    }
}
