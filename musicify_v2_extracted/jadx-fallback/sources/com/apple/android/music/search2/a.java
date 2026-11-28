package com.apple.android.music.search2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.search2.RecentlySearchedEpoxyController f49078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f49079b;

    public /* synthetic */ a(com.apple.android.music.search2.RecentlySearchedEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r0 = this;
            r0.<init>()
            r0.f49078a = r1
            r0.f49079b = r2
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, int r4) {
            r1 = this;
            Fa.l r2 = (Fa.l) r2
            Fa.c r3 = (Fa.c) r3
            com.apple.android.music.search2.RecentlySearchedEpoxyController r0 = r1.f49078a
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f49079b
            com.apple.android.music.search2.RecentlySearchedEpoxyController.b(r0, r1, r2, r3, r4)
            return
    }
}
