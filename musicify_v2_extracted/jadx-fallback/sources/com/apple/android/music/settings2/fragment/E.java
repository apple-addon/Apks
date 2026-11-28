package com.apple.android.music.settings2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class E implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f49373b;

    public /* synthetic */ E(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f49372a = r2
            r0.f49373b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            java.lang.Object r2 = r1.f49373b
            int r1 = r1.f49372a
            switch(r1) {
                case 0: goto L1e;
                default: goto L7;
            }
        L7:
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r2 = (com.apple.android.music.collection.mediaapi.controller.AlbumPageController) r2
            android.os.Bundle r1 = com.apple.android.music.collection.mediaapi.controller.AlbumPageController.access$getArguments$p(r2)
            if (r1 == 0) goto L14
            java.lang.String r0 = "intent_key_filter_by_entity"
            r1.remove(r0)
        L14:
            o7.A r1 = com.apple.android.music.collection.mediaapi.controller.AlbumPageController.access$getCallbacks$p(r2)
            if (r1 == 0) goto L1d
            r1.b()
        L1d:
            return
        L1e:
            int r1 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
            com.apple.android.music.settings2.fragment.SettingsFragment r2 = (com.apple.android.music.settings2.fragment.SettingsFragment) r2
            r2.s1()
            return
    }
}
