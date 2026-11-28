package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.replayinapp.s f48514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f48515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> f48516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p252m1.A, kotlin.Unit> f48517d;

    public i(com.apple.android.music.replayinapp.s r1, com.apple.android.music.mediaapi.models.MediaEntity r2, p308oi.l<? super com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r3, p308oi.l<? super p252m1.A, kotlin.Unit> r4) {
            r0 = this;
            r0.<init>()
            r0.f48514a = r1
            r0.f48515b = r2
            r0.f48516c = r3
            r0.f48517d = r4
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r6 = this;
            U.d r7 = (U.InterfaceC2404d) r7
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            java.lang.String r9 = "$this$item"
            kotlin.jvm.internal.l.g(r7, r9)
            r7 = r8 & 17
            r8 = 16
            if (r7 != r8) goto L21
            boolean r7 = r4.j()
            if (r7 != 0) goto L1d
            goto L21
        L1d:
            r4.I()
            goto L30
        L21:
            com.apple.android.music.replayinapp.s r7 = r6.f48514a
            r0 = r7
            com.apple.android.music.replayinapp.s$d r0 = (com.apple.android.music.replayinapp.s.d) r0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r6.f48515b
            r5 = 0
            oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r2 = r6.f48516c
            oi.l<m1.A, kotlin.Unit> r3 = r6.f48517d
            com.apple.android.music.replayinapp.e.a(r0, r1, r2, r3, r4, r5)
        L30:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
