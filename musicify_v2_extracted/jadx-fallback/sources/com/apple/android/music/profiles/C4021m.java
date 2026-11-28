package com.apple.android.music.profiles;

/* JADX INFO: renamed from: com.apple.android.music.profiles.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4021m implements android.widget.CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.epoxy.r f47784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f47785c;

    public /* synthetic */ C4021m(com.airbnb.epoxy.r r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3) {
            r0 = this;
            r0.f47783a = r3
            r0.f47784b = r1
            r0.f47785c = r2
            r0.<init>()
            return
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(android.widget.CompoundButton r2, boolean r3) {
            r1 = this;
            int r0 = r1.f47783a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            com.airbnb.epoxy.r r0 = r1.f47784b
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f47785c
            com.apple.android.music.mediaapi.models.Playlist r1 = (com.apple.android.music.mediaapi.models.Playlist) r1
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.N(r0, r1, r2, r3)
            return
        L11:
            com.airbnb.epoxy.r r0 = r1.f47784b
            com.apple.android.music.profiles.BaseProfileEpoxyController r0 = (com.apple.android.music.profiles.BaseProfileEpoxyController) r0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f47785c
            com.apple.android.music.profiles.BaseProfileEpoxyController.C(r0, r1, r2, r3)
            return
    }
}
