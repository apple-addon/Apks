package com.apple.android.music.common;

import android.content.DialogInterface;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import p262M9.C3671p;

/* JADX INFO: renamed from: com.apple.android.music.common.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogInterfaceOnClickListenerC11949t implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11931r f42960a;

    public DialogInterfaceOnClickListenerC11949t(C11931r c11931r) {
        this.f42960a = c11931r;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        BaseActivity baseActivityM16067K = this.f42960a.m16067K();
        if (baseActivityM16067K != null) {
            C3671p.m5684a(baseActivityM16067K, R.id.action_settings);
        }
    }
}
