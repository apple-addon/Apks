package com.apple.android.music.common.activity;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3439e implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41314c;

    public /* synthetic */ ViewOnClickListenerC3439e(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f41312a = r2
            r0.f41313b = r1
            r0.f41314c = r3
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r4) {
            r3 = this;
            java.lang.Object r0 = r3.f41314c
            java.lang.Object r1 = r3.f41313b
            int r3 = r3.f41312a
            switch(r3) {
                case 0: goto L19;
                case 1: goto L11;
                default: goto L9;
            }
        L9:
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r1
            com.apple.android.music.mediaapi.models.Playlist r0 = (com.apple.android.music.mediaapi.models.Playlist) r0
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.g(r1, r0, r4)
            return
        L11:
            com.apple.android.music.library2.LibraryMainContentEpoxyController r1 = (com.apple.android.music.library2.LibraryMainContentEpoxyController) r1
            com.apple.android.music.e0 r0 = (com.apple.android.music.InterfaceC3586e0) r0
            com.apple.android.music.library2.LibraryMainContentEpoxyController.q(r1, r0, r4)
            return
        L19:
            Dh.e r1 = (Dh.e) r1
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r3 = com.apple.android.music.common.activity.BaseActivity.f41145R0
            java.lang.Boolean r3 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L37
            r1.accept(r3)     // Catch: java.lang.Throwable -> L37
            java.lang.String r3 = "CastRemoteQueueOverwrite"
            com.apple.android.music.metrics.b r4 = com.apple.android.music.metrics.b.INSTANCE     // Catch: java.lang.Throwable -> L37
            L9.a r4 = new L9.a     // Catch: java.lang.Throwable -> L37
            r1 = 1
            r2 = 0
            r4.<init>(r3, r0, r1, r2)     // Catch: java.lang.Throwable -> L37
            N8.j r3 = N8.j.c()     // Catch: java.lang.Throwable -> L37
            r3.d(r4)     // Catch: java.lang.Throwable -> L37
            goto L3b
        L37:
            r3 = move-exception
            r3.printStackTrace()
        L3b:
            return
    }
}
