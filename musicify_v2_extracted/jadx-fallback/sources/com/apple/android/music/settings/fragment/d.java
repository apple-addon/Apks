package com.apple.android.music.settings.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.settings.fragment.GiftCardRedeemDialog f49174a;

    public d(com.apple.android.music.settings.fragment.GiftCardRedeemDialog r1) {
            r0 = this;
            r0.<init>()
            r0.f49174a = r1
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r1) {
            r0 = this;
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog r0 = r0.f49174a
            r0.dismiss()
            com.apple.android.music.utils.ExtensionsKt.w(r0)
            return
    }
}
