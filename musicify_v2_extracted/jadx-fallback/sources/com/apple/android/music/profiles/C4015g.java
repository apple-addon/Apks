package com.apple.android.music.profiles;

/* JADX INFO: renamed from: com.apple.android.music.profiles.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4015g implements com.airbnb.epoxy.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles.BaseProfileEpoxyController f47736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f47738d;

    public /* synthetic */ C4015g(com.apple.android.music.profiles.BaseProfileEpoxyController r1, java.lang.String r2, com.apple.android.music.mediaapi.models.MediaEntity r3, int r4) {
            r0 = this;
            r0.f47735a = r4
            r0.f47736b = r1
            r0.f47737c = r2
            r0.f47738d = r3
            r0.<init>()
            return
    }

    @Override // com.airbnb.epoxy.i0
    public final void g(com.airbnb.epoxy.AbstractC3245w r7, java.lang.Object r8, int r9) {
            r6 = this;
            int r0 = r6.f47735a
            switch(r0) {
                case 0: goto L28;
                default: goto L5;
            }
        L5:
            com.apple.android.music.s1 r7 = (com.apple.android.music.s1) r7
            com.airbnb.epoxy.l$a r8 = (com.airbnb.epoxy.AbstractC3235l.a) r8
            com.apple.android.music.profiles.BaseProfileEpoxyController r7 = r6.f47736b
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r6.f47738d
            r0 = 4
            if (r9 != r0) goto L1d
            java.lang.String r6 = r6.f47737c
            r7.onConfigureImpressions(r6, r8)
            java.lang.String r6 = r8.getId()
            r7.onAddToCurrentlyVisibleIds(r6)
            goto L27
        L1d:
            r7.onLogItemDurationOnScreen(r8)
            java.lang.String r6 = r8.getId()
            r7.onRemoveFromCurrentlyVisibleIds(r6)
        L27:
            return
        L28:
            r3 = r7
            com.apple.android.music.s1 r3 = (com.apple.android.music.s1) r3
            r4 = r8
            com.airbnb.epoxy.l$a r4 = (com.airbnb.epoxy.AbstractC3235l.a) r4
            com.apple.android.music.profiles.BaseProfileEpoxyController r0 = r6.f47736b
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r6.f47738d
            java.lang.String r1 = r6.f47737c
            r5 = r9
            com.apple.android.music.profiles.BaseProfileEpoxyController.w(r0, r1, r2, r3, r4, r5)
            return
    }
}
