package com.apple.android.music.profiles;

/* JADX INFO: renamed from: com.apple.android.music.profiles.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4013e implements com.airbnb.epoxy.i0, com.airbnb.epoxy.e0, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f47720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f47721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f47722c;

    public /* synthetic */ C4013e(com.airbnb.epoxy.r r1, java.io.Serializable r2, java.io.Serializable r3) {
            r0 = this;
            r0.f47721b = r1
            r0.f47720a = r2
            r0.f47722c = r3
            r0.<init>()
            return
    }

    public /* synthetic */ C4013e(com.apple.android.music.common.C3492t0 r1, com.apple.android.music.mediaapi.models.internals.Relationship r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f47721b = r1
            r0.f47722c = r2
            r0.f47720a = r3
            return
    }

    @Override // com.airbnb.epoxy.i0
    public void g(com.airbnb.epoxy.AbstractC3245w r7, java.lang.Object r8, int r9) {
            r6 = this;
            r3 = r7
            com.apple.android.music.a0 r3 = (com.apple.android.music.C3250a0) r3
            r4 = r8
            com.airbnb.epoxy.l$a r4 = (com.airbnb.epoxy.AbstractC3235l.a) r4
            java.lang.Object r7 = r6.f47721b
            r0 = r7
            com.apple.android.music.profiles.BaseProfileEpoxyController r0 = (com.apple.android.music.profiles.BaseProfileEpoxyController) r0
            java.io.Serializable r7 = r6.f47722c
            r2 = r7
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            java.io.Serializable r6 = r6.f47720a
            r1 = r6
            java.lang.String r1 = (java.lang.String) r1
            r5 = r9
            com.apple.android.music.profiles.BaseProfileEpoxyController.l(r0, r1, r2, r3, r4, r5)
            return
    }

    @Override // com.airbnb.epoxy.e0
    public void i(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, android.view.View r3, int r4) {
            r0 = this;
            com.apple.android.music.F0 r1 = (com.apple.android.music.F0) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r2 = "intent_key_is_from_top_songs"
            r4 = 1
            r1.putBoolean(r2, r4)
            java.lang.Object r2 = r0.f47721b
            com.apple.android.music.common.t0 r2 = (com.apple.android.music.common.C3492t0) r2
            java.io.Serializable r4 = r0.f47722c
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            java.io.Serializable r0 = r0.f47720a
            java.lang.String r0 = (java.lang.String) r0
            r2.B0(r4, r3, r0, r1)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r7, java.lang.Object r8, int r9) {
            r6 = this;
            r3 = r7
            com.apple.android.music.L r3 = (com.apple.android.music.L) r3
            r4 = r8
            com.airbnb.epoxy.l$a r4 = (com.airbnb.epoxy.AbstractC3235l.a) r4
            java.lang.Object r7 = r6.f47721b
            r0 = r7
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0 = (com.apple.android.music.collection.mediaapi.controller.AlbumPageController) r0
            java.io.Serializable r7 = r6.f47720a
            r1 = r7
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            java.io.Serializable r6 = r6.f47722c
            r2 = r6
            java.lang.Integer r2 = (java.lang.Integer) r2
            r5 = r9
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.c(r0, r1, r2, r3, r4, r5)
            return
    }
}
