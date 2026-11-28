package com.apple.android.music.settings.fragment;

import android.view.View;
import com.apple.android.music.utils.ExtensionsKt;

/* JADX INFO: renamed from: com.apple.android.music.settings.fragment.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewOnClickListenerC14797d implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ GiftCardRedeemDialog f50541a;

    public ViewOnClickListenerC14797d(GiftCardRedeemDialog giftCardRedeemDialog) {
        this.f50541a = giftCardRedeemDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        GiftCardRedeemDialog giftCardRedeemDialog = this.f50541a;
        giftCardRedeemDialog.dismiss();
        ExtensionsKt.m19317w(giftCardRedeemDialog);
    }
}
