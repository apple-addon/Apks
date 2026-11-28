package com.apple.android.music.listennow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class U implements com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f45203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController f45204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.Offer f45205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f45206d;

    public /* synthetic */ U(android.content.Context r1, com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController r2, com.apple.android.music.mediaapi.models.internals.Offer r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f45203a = r1
            r0.f45204b = r2
            r0.f45205c = r3
            r0.f45206d = r4
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r8, java.lang.Object r9, int r10) {
            r7 = this;
            r4 = r8
            com.apple.android.music.H1 r4 = (com.apple.android.music.H1) r4
            r5 = r9
            com.airbnb.epoxy.l$a r5 = (com.airbnb.epoxy.AbstractC3235l.a) r5
            android.content.Context r0 = r7.f45203a
            com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController r1 = r7.f45204b
            com.apple.android.music.mediaapi.models.internals.Offer r2 = r7.f45205c
            boolean r3 = r7.f45206d
            r6 = r10
            com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController.e(r0, r1, r2, r3, r4, r5, r6)
            return
    }
}
