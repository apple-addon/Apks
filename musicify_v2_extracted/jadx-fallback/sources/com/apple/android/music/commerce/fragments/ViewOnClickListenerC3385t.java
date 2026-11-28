package com.apple.android.music.commerce.fragments;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3385t implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.DialogFragment f40282b;

    public /* synthetic */ ViewOnClickListenerC3385t(androidx.fragment.app.DialogFragment r1, int r2) {
            r0 = this;
            r0.f40281a = r2
            r0.f40282b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            androidx.fragment.app.DialogFragment r3 = r2.f40282b
            int r2 = r2.f40281a
            switch(r2) {
                case 0: goto Ld;
                default: goto L7;
            }
        L7:
            com.apple.android.music.common.ReactionsFragment r3 = (com.apple.android.music.common.ReactionsFragment) r3
            com.apple.android.music.utils.ExtensionsKt.w(r3)
            return
        Ld:
            com.apple.android.music.commerce.fragments.OffersFragment r3 = (com.apple.android.music.commerce.fragments.OffersFragment) r3
            r3.getClass()
            androidx.lifecycle.x r2 = E.a.g(r3)
            com.apple.android.music.commerce.fragments.u r0 = new com.apple.android.music.commerce.fragments.u
            r1 = 0
            r0.<init>(r3, r1)
            r3 = 3
            Nj.C1699g.c(r2, r1, r1, r0, r3)
            return
    }
}
