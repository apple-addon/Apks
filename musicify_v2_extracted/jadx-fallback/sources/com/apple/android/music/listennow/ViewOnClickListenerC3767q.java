package com.apple.android.music.listennow;

/* JADX INFO: renamed from: com.apple.android.music.listennow.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3767q implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.S0 f45257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f45258c;

    public /* synthetic */ ViewOnClickListenerC3767q(com.apple.android.music.common.S0 r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3) {
            r0 = this;
            r0.f45256a = r3
            r0.f45257b = r1
            r0.f45258c = r2
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r4) {
            r3 = this;
            int r0 = r3.f45256a
            switch(r0) {
                case 0: goto L14;
                default: goto L5;
            }
        L5:
            kotlin.jvm.internal.l.d(r4)
            com.apple.android.music.common.S0 r0 = r3.f45257b
            com.apple.android.music.common.t0 r0 = (com.apple.android.music.common.C3492t0) r0
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.f45258c
            r1 = 0
            r2 = 0
            r0.q(r3, r4, r1, r2)
            return
        L14:
            kotlin.jvm.internal.l.d(r4)
            com.apple.android.music.common.S0 r0 = r3.f45257b
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.f45258c
            com.apple.android.music.mediaapi.models.SocialProfile r3 = (com.apple.android.music.mediaapi.models.SocialProfile) r3
            r0.A(r3, r4)
            return
    }
}
