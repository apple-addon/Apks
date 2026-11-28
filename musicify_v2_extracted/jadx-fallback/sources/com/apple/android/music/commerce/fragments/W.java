package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class W implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.DialogFragment f40183b;

    public /* synthetic */ W(androidx.fragment.app.DialogFragment r1, int r2) {
            r0 = this;
            r0.f40182a = r2
            r0.f40183b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            int r0 = r1.f40182a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            androidx.fragment.app.DialogFragment r1 = r1.f40183b
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r1 = (com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment) r1
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.e1(r1, r2)
            return
        Ld:
            androidx.fragment.app.DialogFragment r1 = r1.f40183b
            com.apple.android.music.commerce.fragments.WelcomeUpsellFragment r1 = (com.apple.android.music.commerce.fragments.WelcomeUpsellFragment) r1
            r2 = 2
            com.apple.android.music.commerce.fragments.AbstractC3382p.d1(r1, r2)
            return
    }
}
