package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 implements android.view.View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.view.View f40235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.commerce.fragments.WelcomeUpsellFragment f40236b;

    public c0(android.view.View r1, com.apple.android.music.commerce.fragments.WelcomeUpsellFragment r2) {
            r0 = this;
            r0.<init>()
            r0.f40235a = r1
            r0.f40236b = r2
            return
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            r0 = this;
            android.view.View r1 = r0.f40235a
            r1.removeOnLayoutChangeListener(r0)
            int r5 = r5 - r3
            int r5 = r5 * 100
            android.util.DisplayMetrics r2 = com.apple.android.music.utils.f1.g()
            int r2 = r2.heightPixels
            int r5 = r5 / r2
            com.apple.android.music.commerce.fragments.WelcomeUpsellFragment r0 = r0.f40236b
            java.lang.String r2 = r0.f40184H
            r2 = 25
            if (r5 >= r2) goto L40
            r2 = 8
            r1.setVisibility(r2)
            com.apple.android.music.common.views.CustomTextView r2 = r0.f40192j
            if (r2 == 0) goto L2e
            android.content.Context r3 = r1.getContext()
            r4 = 2131099777(0x7f060081, float:1.7811917E38)
            int r3 = r3.getColor(r4)
            r2.setTextColor(r3)
        L2e:
            android.widget.ImageView r0 = r0.f40195y
            if (r0 == 0) goto L40
            android.content.Context r1 = r1.getContext()
            r2 = 2131232332(0x7f08064c, float:1.808077E38)
            android.graphics.drawable.Drawable r1 = r1.getDrawable(r2)
            r0.setImageDrawable(r1)
        L40:
            return
    }
}
