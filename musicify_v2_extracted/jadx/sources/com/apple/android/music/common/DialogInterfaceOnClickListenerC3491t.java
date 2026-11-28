package com.apple.android.music.common;

import android.content.DialogInterface;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;

/* JADX INFO: renamed from: com.apple.android.music.common.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogInterfaceOnClickListenerC3491t implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f41766a;

    public DialogInterfaceOnClickListenerC3491t(r rVar) {
        this.f41766a = rVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        BaseActivity baseActivityK = this.f41766a.K();
        if (baseActivityK != null) {
            M9.p.a(baseActivityK, R.id.action_settings);
        }
    }
}
