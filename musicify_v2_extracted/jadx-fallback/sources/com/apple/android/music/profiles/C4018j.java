package com.apple.android.music.profiles;

/* JADX INFO: renamed from: com.apple.android.music.profiles.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4018j implements com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles.BaseProfileEpoxyController f47761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f47763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f47764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f47766f;

    public /* synthetic */ C4018j(int r1, int r2, com.apple.android.music.mediaapi.models.MediaEntity r3, com.apple.android.music.profiles.BaseProfileEpoxyController r4, java.lang.String r5, java.lang.String r6) {
            r0 = this;
            r0.<init>()
            r0.f47761a = r4
            r0.f47762b = r5
            r0.f47763c = r3
            r0.f47764d = r1
            r0.f47765e = r6
            r0.f47766f = r2
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r10, java.lang.Object r11, int r12) {
            r9 = this;
            r6 = r10
            com.apple.android.music.m0 r6 = (com.apple.android.music.C3775m0) r6
            r7 = r11
            com.airbnb.epoxy.l$a r7 = (com.airbnb.epoxy.AbstractC3235l.a) r7
            com.apple.android.music.profiles.BaseProfileEpoxyController r0 = r9.f47761a
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r9.f47763c
            java.lang.String r4 = r9.f47765e
            int r5 = r9.f47766f
            java.lang.String r1 = r9.f47762b
            int r3 = r9.f47764d
            r8 = r12
            com.apple.android.music.profiles.BaseProfileEpoxyController.r(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }
}
