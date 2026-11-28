package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3320t implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39289b;

    public /* synthetic */ ViewOnClickListenerC3320t(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f39288a = r2
            r0.f39289b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            java.lang.Object r0 = r1.f39289b
            int r1 = r1.f39288a
            switch(r1) {
                case 0: goto Ld;
                default: goto L7;
            }
        L7:
            com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController r0 = (com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController) r0
            com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController$addHeader$1$1.a(r0, r2)
            return
        Ld:
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment) r0
            com.apple.android.music.utils.ExtensionsKt.w(r0)
            return
    }
}
