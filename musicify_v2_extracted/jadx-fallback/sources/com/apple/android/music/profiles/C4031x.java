package com.apple.android.music.profiles;

/* JADX INFO: renamed from: com.apple.android.music.profiles.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4031x implements com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles.BaseProfileEpoxyController f47858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f47860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f47862e;

    public /* synthetic */ C4031x(com.apple.android.music.profiles.BaseProfileEpoxyController r1, java.lang.String r2, com.apple.android.music.mediaapi.models.MediaEntity r3, java.lang.String r4, int r5) {
            r0 = this;
            r0.<init>()
            r0.f47858a = r1
            r0.f47859b = r2
            r0.f47860c = r3
            r0.f47861d = r4
            r0.f47862e = r5
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r9, java.lang.Object r10, int r11) {
            r8 = this;
            r5 = r9
            com.apple.android.music.N r5 = (com.apple.android.music.N) r5
            r6 = r10
            com.airbnb.epoxy.l$a r6 = (com.airbnb.epoxy.AbstractC3235l.a) r6
            com.apple.android.music.profiles.BaseProfileEpoxyController r0 = r8.f47858a
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r8.f47860c
            java.lang.String r3 = r8.f47861d
            int r4 = r8.f47862e
            java.lang.String r1 = r8.f47859b
            r7 = r11
            com.apple.android.music.profiles.BaseProfileEpoxyController.p(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }
}
