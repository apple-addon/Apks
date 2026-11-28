package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W implements android.view.View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.MainActivity f40707a;

    public W(com.apple.android.music.common.MainActivity r1) {
            r0 = this;
            r0.<init>()
            r0.f40707a = r1
            return
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            r0 = this;
            r1.removeOnLayoutChangeListener(r0)
            com.apple.android.music.common.MainActivity r0 = r0.f40707a
            android.content.res.Resources r2 = r0.getResources()
            r3 = 2131034134(0x7f050016, float:1.7678777E38)
            boolean r2 = r2.getBoolean(r3)
            q8.S r3 = r0.f40505c1
            r4 = 0
            java.lang.String r5 = "binding"
            if (r3 == 0) goto L6e
            eightbitlab.com.blurview.BlurView r3 = r3.f71049Z
            if (r3 == 0) goto L43
            androidx.drawerlayout.widget.DrawerLayout r6 = r0.f1()
            r7 = 1
            if (r6 == 0) goto L35
            r8 = 8388611(0x800003, float:1.1754948E-38)
            android.view.View r6 = r6.e(r8)
            if (r6 == 0) goto L30
            boolean r6 = androidx.drawerlayout.widget.DrawerLayout.l(r6)
            goto L31
        L30:
            r6 = 0
        L31:
            if (r6 != r7) goto L35
            r2 = 0
            goto L40
        L35:
            int r6 = r1.getWidth()
            float r6 = (float) r6
            if (r2 == 0) goto L3d
            goto L3e
        L3d:
            r7 = -1
        L3e:
            float r2 = (float) r7
            float r2 = r2 * r6
        L40:
            r3.setTranslationX(r2)
        L43:
            q8.S r0 = r0.f40505c1
            if (r0 == 0) goto L6a
            eightbitlab.com.blurview.BlurView r0 = r0.f71049Z
            if (r0 == 0) goto L69
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            if (r2 == 0) goto L61
            int r3 = r1.getWidth()
            r2.width = r3
            int r1 = r1.getHeight()
            r2.height = r1
            r0.setLayoutParams(r2)
            return
        L61:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r0.<init>(r1)
            throw r0
        L69:
            return
        L6a:
            kotlin.jvm.internal.l.m(r5)
            throw r4
        L6e:
            kotlin.jvm.internal.l.m(r5)
            throw r4
    }
}
