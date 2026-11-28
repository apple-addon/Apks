package com.apple.android.music.commerce.fragments;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3384s implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40280c;

    public /* synthetic */ ViewOnClickListenerC3384s(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f40278a = r2
            r0.f40279b = r1
            r0.f40280c = r3
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r4) {
            r3 = this;
            java.lang.Object r0 = r3.f40280c
            java.lang.Object r1 = r3.f40279b
            int r3 = r3.f40278a
            switch(r3) {
                case 0: goto L34;
                case 1: goto L11;
                default: goto L9;
            }
        L9:
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r1
            com.apple.android.music.mediaapi.models.Playlist r0 = (com.apple.android.music.mediaapi.models.Playlist) r0
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.b(r1, r0, r4)
            return
        L11:
            Dh.e r1 = (Dh.e) r1
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r3 = com.apple.android.music.common.activity.BaseActivity.f41145R0
            java.lang.Boolean r3 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L2f
            r1.accept(r3)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r3 = "CastRemoteQueueOverwrite"
            com.apple.android.music.metrics.b r4 = com.apple.android.music.metrics.b.INSTANCE     // Catch: java.lang.Throwable -> L2f
            L9.a r4 = new L9.a     // Catch: java.lang.Throwable -> L2f
            r1 = 0
            r2 = 0
            r4.<init>(r3, r0, r1, r2)     // Catch: java.lang.Throwable -> L2f
            N8.j r3 = N8.j.c()     // Catch: java.lang.Throwable -> L2f
            r3.d(r4)     // Catch: java.lang.Throwable -> L2f
            goto L33
        L2f:
            r3 = move-exception
            r3.printStackTrace()
        L33:
            return
        L34:
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r0 = (com.apple.android.music.commerce.model.FuseSkuDetailsResponse) r0
            kotlin.jvm.internal.l.d(r0)
            com.apple.android.music.commerce.fragments.OffersFragment r1 = (com.apple.android.music.commerce.fragments.OffersFragment) r1
            r1.p1(r0)
            return
    }
}
