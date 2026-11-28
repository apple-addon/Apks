package com.apple.android.music.settings.fragment;

import android.view.View;
import com.apple.android.music.utils.ExtensionsKt;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GiftCardRedeemDialog f49174a;

    public d(GiftCardRedeemDialog giftCardRedeemDialog) {
        this.f49174a = giftCardRedeemDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        GiftCardRedeemDialog giftCardRedeemDialog = this.f49174a;
        giftCardRedeemDialog.dismiss();
        ExtensionsKt.w(giftCardRedeemDialog);
    }
}
