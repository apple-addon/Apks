package com.apple.android.music.profiles;

/* JADX INFO: renamed from: com.apple.android.music.profiles.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4027t implements com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles.BaseProfileEpoxyController f47842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f47844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f47846e;

    public /* synthetic */ C4027t(com.apple.android.music.profiles.BaseProfileEpoxyController r1, java.lang.String r2, com.apple.android.music.mediaapi.models.MediaEntity r3, java.lang.String r4, int r5) {
            r0 = this;
            r0.<init>()
            r0.f47842a = r1
            r0.f47843b = r2
            r0.f47844c = r3
            r0.f47845d = r4
            r0.f47846e = r5
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r9, java.lang.Object r10, int r11) {
            r8 = this;
            r5 = r9
            com.apple.android.music.m1 r5 = (com.apple.android.music.m1) r5
            r6 = r10
            com.airbnb.epoxy.l$a r6 = (com.airbnb.epoxy.AbstractC3235l.a) r6
            com.apple.android.music.profiles.BaseProfileEpoxyController r0 = r8.f47842a
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r8.f47844c
            java.lang.String r3 = r8.f47845d
            int r4 = r8.f47846e
            java.lang.String r1 = r8.f47843b
            r7 = r11
            com.apple.android.music.profiles.BaseProfileEpoxyController.v(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }
}
