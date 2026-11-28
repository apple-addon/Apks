package com.apple.android.music.common.actionsheet;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3410b implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40920c;

    public /* synthetic */ ViewOnClickListenerC3410b(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f40918a = r2
            r0.f40919b = r1
            r0.f40920c = r3
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            int r0 = r2.f40918a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f40919b
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r0
            java.lang.Object r2 = r2.f40920c
            com.apple.android.music.mediaapi.models.Playlist r2 = (com.apple.android.music.mediaapi.models.Playlist) r2
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.P(r0, r2, r3)
            return
        L11:
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            r0 = 0
            if (r3 != 0) goto L1a
            r3 = r0
            goto L24
        L1a:
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            boolean r3 = r3.isReady()
        L24:
            java.lang.Object r1 = r2.f40919b
            com.apple.android.music.common.activity.BaseActivity r1 = (com.apple.android.music.common.activity.BaseActivity) r1
            if (r3 != 0) goto L2e
            com.apple.android.music.common.r.u0(r1)
            goto L46
        L2e:
            java.lang.Object r2 = r2.f40920c
            com.apple.android.music.model.BaseContentItem r2 = (com.apple.android.music.model.BaseContentItem) r2
            r2.setInLibrary(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = C9.C1012e.i(r2)
            java.lang.String r0 = "contextualAction"
            com.apple.android.music.metrics.b.S(r1, r3, r0)
            r3 = 1
            com.apple.android.medialibrary.library.MediaLibrary$f r0 = com.apple.android.medialibrary.library.MediaLibrary.f.a(r3)
            F9.o.v(r2, r0, r3, r3)
        L46:
            return
    }
}
