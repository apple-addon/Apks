package com.apple.android.music.common;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;

/* JADX INFO: renamed from: com.apple.android.music.common.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogInterfaceOnClickListenerC3489s implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f41763a;

    public DialogInterfaceOnClickListenerC3489s(r rVar) {
        this.f41763a = rVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        BaseActivity baseActivityK = this.f41763a.K();
        if (baseActivityK == null) {
            return;
        }
        baseActivityK.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(baseActivityK.getString(R.string.lossless_audio_kb_link))));
    }
}
