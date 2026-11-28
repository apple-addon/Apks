package com.apple.android.music.common;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;

/* JADX INFO: renamed from: com.apple.android.music.common.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogInterfaceOnClickListenerC3493u implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f41784a;

    public DialogInterfaceOnClickListenerC3493u(r rVar) {
        this.f41784a = rVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        BaseActivity baseActivityK = this.f41784a.K();
        if (baseActivityK == null) {
            return;
        }
        baseActivityK.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(baseActivityK.getString(R.string.digital_master_kb_link))));
    }
}
