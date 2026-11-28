package com.apple.android.music.common.actionsheet;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3411c implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40925c;

    public /* synthetic */ ViewOnClickListenerC3411c(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f40923a = r2
            r0.f40924b = r1
            r0.f40925c = r3
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            int r0 = r1.f40923a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r1.f40924b
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r0
            java.lang.Object r1 = r1.f40925c
            com.apple.android.music.mediaapi.models.Playlist r1 = (com.apple.android.music.mediaapi.models.Playlist) r1
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.y(r0, r1, r2)
            return
        L11:
            java.lang.Object r2 = r1.f40924b
            com.apple.android.music.common.activity.BaseActivity r2 = (com.apple.android.music.common.activity.BaseActivity) r2
            java.lang.Object r1 = r1.f40925c
            com.apple.android.music.model.BaseContentItem r1 = (com.apple.android.music.model.BaseContentItem) r1
            com.apple.android.music.metrics.b.N(r2, r1)
            r0 = 0
            F9.o.y(r2, r1, r0)
            return
    }
}
