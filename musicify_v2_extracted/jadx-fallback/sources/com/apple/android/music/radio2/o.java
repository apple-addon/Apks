package com.apple.android.music.radio2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements android.view.View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f48204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f48205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f48206d;

    public /* synthetic */ o(java.lang.Object r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, int r4) {
            r0 = this;
            r0.f48203a = r4
            r0.f48205c = r1
            r0.f48206d = r2
            r0.f48204b = r3
            r0.<init>()
            return
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(android.view.View r4) {
            r3 = this;
            int r0 = r3.f48203a
            switch(r0) {
                case 0: goto L12;
                default: goto L5;
            }
        L5:
            int r0 = r3.f48204b
            java.lang.Object r1 = r3.f48205c
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1 = (com.apple.android.music.collection.mediaapi.controller.AlbumPageController) r1
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.f48206d
            boolean r3 = com.apple.android.music.collection.mediaapi.controller.AlbumPageController.i(r1, r3, r0, r4)
            return r3
        L12:
            kotlin.jvm.internal.l.d(r4)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.f48206d
            com.apple.android.music.mediaapi.models.RadioStation r0 = (com.apple.android.music.mediaapi.models.RadioStation) r0
            r1 = 0
            java.lang.Object r2 = r3.f48205c
            com.apple.android.music.common.S0 r2 = (com.apple.android.music.common.S0) r2
            int r3 = r3.f48204b
            boolean r3 = r2.q(r0, r4, r3, r1)
            return r3
    }
}
