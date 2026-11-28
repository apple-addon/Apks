package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class P implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38833b;

    public /* synthetic */ P(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f38832a = r2
            r0.f38833b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r4) {
            r3 = this;
            int r0 = r3.f38832a
            switch(r0) {
                case 0: goto L30;
                default: goto L5;
            }
        L5:
            java.lang.Exception r4 = new java.lang.Exception
            java.lang.String r0 = "User is going to check background settings"
            r4.<init>(r0)
            p080dc.c.c(r4)
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r0 = "android.settings.APPLICATION_DETAILS_SETTINGS"
            r4.<init>(r0)
            java.lang.Object r3 = r3.f38833b
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = r3.getPackageName()
            r1 = 0
            java.lang.String r2 = "package"
            android.net.Uri r0 = android.net.Uri.fromParts(r2, r0, r1)
            r4.setData(r0)
            com.apple.android.music.common.activity.BaseActivity r3 = (com.apple.android.music.common.activity.BaseActivity) r3
            r0 = 4915(0x1333, float:6.887E-42)
            r3.startActivityForResult(r4, r0)
            return
        L30:
            java.lang.Object r3 = r3.f38833b
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r3 = (com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController) r3
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController.e(r3, r4)
            return
    }
}
