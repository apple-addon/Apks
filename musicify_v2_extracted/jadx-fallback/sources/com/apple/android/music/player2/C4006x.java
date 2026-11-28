package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4006x implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f47482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f47483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f47484d;

    public /* synthetic */ C4006x(p020ai.InterfaceC2826f r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f47481a = r4
            r0.f47482b = r1
            r0.f47483c = r2
            r0.f47484d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f47481a
            switch(r0) {
                case 0: goto L1f;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f47483c
            Sb.i5 r0 = (Sb.C2214i5) r0
            if (r0 == 0) goto L11
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f()
            if (r0 != 0) goto L15
        L11:
            java.lang.Object r0 = r2.f47484d
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
        L15:
            ai.f r2 = r2.f47482b
            oi.l r2 = (p308oi.l) r2
            r2.invoke(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1f:
            java.lang.Object r0 = r2.f47484d
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r0 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r0
            int r0 = r0.getId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            ai.f r1 = r2.f47482b
            oi.p r1 = (p308oi.p) r1
            java.lang.Object r2 = r2.f47483c
            com.apple.android.music.player2.m r2 = (com.apple.android.music.player2.EnumC3996m) r2
            r1.invoke(r2, r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
