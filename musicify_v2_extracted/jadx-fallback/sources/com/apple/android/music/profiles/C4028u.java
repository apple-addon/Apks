package com.apple.android.music.profiles;

/* JADX INFO: renamed from: com.apple.android.music.profiles.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4028u implements com.airbnb.epoxy.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles.BaseProfileEpoxyController f47847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f47849c;

    public /* synthetic */ C4028u(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.profiles.BaseProfileEpoxyController r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f47847a = r2
            r0.f47848b = r3
            r0.f47849c = r1
            return
    }

    @Override // com.airbnb.epoxy.i0
    public final void g(com.airbnb.epoxy.AbstractC3245w r7, java.lang.Object r8, int r9) {
            r6 = this;
            r3 = r7
            com.apple.android.music.m1 r3 = (com.apple.android.music.m1) r3
            r4 = r8
            com.airbnb.epoxy.l$a r4 = (com.airbnb.epoxy.AbstractC3235l.a) r4
            com.apple.android.music.profiles.BaseProfileEpoxyController r0 = r6.f47847a
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r6.f47849c
            java.lang.String r1 = r6.f47848b
            r5 = r9
            com.apple.android.music.profiles.BaseProfileEpoxyController.k(r0, r1, r2, r3, r4, r5)
            return
    }
}
