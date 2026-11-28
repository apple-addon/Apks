package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class B implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41144b;

    public /* synthetic */ B(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f41143a = r2
            r0.f41144b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            int r0 = r1.f41143a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f41144b
            com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment r1 = (com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment) r1
            com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment.r1(r1, r2)
            return
        Ld:
            java.lang.Object r1 = r1.f41144b
            com.apple.android.music.common.activity.ConsumptionOnlyActivity r1 = (com.apple.android.music.common.activity.ConsumptionOnlyActivity) r1
            java.lang.String r2 = r1.f41203Y0
            r1.finish()
            return
    }
}
