package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogInterfaceOnClickListenerC3489s implements android.content.DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.r f41763a;

    public DialogInterfaceOnClickListenerC3489s(com.apple.android.music.common.r r1) {
            r0 = this;
            r0.<init>()
            r0.f41763a = r1
            return
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(android.content.DialogInterface r2, int r3) {
            r1 = this;
            com.apple.android.music.common.r r1 = r1.f41763a
            com.apple.android.music.common.activity.BaseActivity r1 = r1.K()
            if (r1 != 0) goto L9
            return
        L9:
            r2 = 2132018756(0x7f140644, float:1.9675828E38)
            java.lang.String r2 = r1.getString(r2)
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.VIEW"
            android.net.Uri r2 = android.net.Uri.parse(r2)
            r3.<init>(r0, r2)
            r1.startActivity(r3)
            return
    }
}
