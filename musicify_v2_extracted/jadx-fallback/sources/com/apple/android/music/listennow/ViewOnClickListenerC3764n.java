package com.apple.android.music.listennow;

/* JADX INFO: renamed from: com.apple.android.music.listennow.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3764n implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f45248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f45249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f45250d;

    public /* synthetic */ ViewOnClickListenerC3764n(com.apple.android.music.common.S0 r2, com.apple.android.music.mediaapi.models.MediaEntity r3, int r4) {
            r1 = this;
            r0 = 0
            r1.f45247a = r0
            r1.<init>()
            r1.f45250d = r2
            r1.f45248b = r3
            r1.f45249c = r4
            return
    }

    public /* synthetic */ ViewOnClickListenerC3764n(com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.profiles.BaseProfileEpoxyController r3, int r4) {
            r1 = this;
            r0 = 1
            r1.f45247a = r0
            r1.<init>()
            r1.f45248b = r2
            r1.f45250d = r3
            r1.f45249c = r4
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r4) {
            r3 = this;
            int r0 = r3.f45247a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f45250d
            com.apple.android.music.profiles.BaseProfileEpoxyController r0 = (com.apple.android.music.profiles.BaseProfileEpoxyController) r0
            int r1 = r3.f45249c
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.f45248b
            com.apple.android.music.profiles.BaseProfileEpoxyController.u(r3, r0, r1, r4)
            return
        L11:
            kotlin.jvm.internal.l.d(r4)
            java.lang.Object r0 = r3.f45250d
            com.apple.android.music.common.S0 r0 = (com.apple.android.music.common.S0) r0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f45248b
            int r3 = r3.f45249c
            r2 = 0
            r0.j(r1, r4, r3, r2)
            return
    }
}
