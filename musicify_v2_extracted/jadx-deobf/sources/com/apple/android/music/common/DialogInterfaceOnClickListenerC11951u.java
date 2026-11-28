package com.apple.android.music.common;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;

/* JADX INFO: renamed from: com.apple.android.music.common.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogInterfaceOnClickListenerC11951u implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11931r f42978a;

    public DialogInterfaceOnClickListenerC11951u(C11931r c11931r) {
        this.f42978a = c11931r;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        BaseActivity baseActivityM16067K = this.f42978a.m16067K();
        if (baseActivityM16067K == null) {
            return;
        }
        baseActivityM16067K.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(baseActivityM16067K.getString(R.string.digital_master_kb_link))));
    }
}
