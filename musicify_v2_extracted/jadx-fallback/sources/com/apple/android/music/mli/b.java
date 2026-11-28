package com.apple.android.music.mli;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f45477b;

    public /* synthetic */ b(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f45476a = r2
            r0.f45477b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            java.lang.Object r3 = r2.f45477b
            int r2 = r2.f45476a
            switch(r2) {
                case 0: goto L2c;
                case 1: goto L25;
                default: goto L7;
            }
        L7:
            com.apple.android.music.settings.fragment.NotificationsSettingsFragment r3 = (com.apple.android.music.settings.fragment.NotificationsSettingsFragment) r3
            androidx.fragment.app.t r2 = r3.getActivity()
            if (r2 == 0) goto L14
            java.lang.String r2 = r2.getPackageName()
            goto L15
        L14:
            r2 = 0
        L15:
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.settings.APP_NOTIFICATION_SETTINGS"
            r0.<init>(r1)
            java.lang.String r1 = "android.provider.extra.APP_PACKAGE"
            r0.putExtra(r1, r2)
            r3.startActivity(r0)
            return
        L25:
            r2 = 1
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r3
            r3.release(r2)
            return
        L2c:
            com.apple.android.music.mli.MLIFragment r3 = (com.apple.android.music.mli.MLIFragment) r3
            com.apple.android.music.mli.MLIViewModel r2 = r3.d1()
            r2.close()
            return
    }
}
