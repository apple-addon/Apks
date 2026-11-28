package com.apple.mediaservices.amskit.fairplay;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p150gi.e(c = "com.apple.mediaservices.amskit.fairplay.AnisetteProvider", f = "AnisetteProvider.kt", l = {20}, m = "request-4PLdz1A")
public final class AnisetteProvider$request$1 extends p150gi.c {
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ com.apple.mediaservices.amskit.fairplay.AnisetteProvider this$0;

    public AnisetteProvider$request$1(com.apple.mediaservices.amskit.fairplay.AnisetteProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.fairplay.AnisetteProvider$request$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            r2.result = r3
            int r3 = r2.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 | r0
            r2.label = r3
            com.apple.mediaservices.amskit.fairplay.AnisetteProvider r3 = r2.this$0
            r0 = 0
            java.lang.Object r2 = r3.mo216request4PLdz1A(r0, r2)
            return r2
    }
}
