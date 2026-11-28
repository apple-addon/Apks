package com.apple.android.music.playback.player.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion$release$1", f = "MediaAssetCacheManager.kt", l = {242}, m = "invokeSuspend")
public final class MediaAssetCacheManager$Companion$release$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    int label;

    public MediaAssetCacheManager$Companion$release$1(kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion$release$1> r2) {
            r1 = this;
            r0 = 2
            r1.<init>(r0, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion$release$1 r0 = new com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion$release$1
            r0.<init>(r2)
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion$release$1 r0 = (com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion$release$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L2d
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager r4 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getInstance$cp()
            if (r4 == 0) goto L30
            Nj.r0 r4 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.access$getScanJob$p(r4)
            if (r4 == 0) goto L30
            r3.label = r2
            java.lang.Object r3 = r4.L(r3)
            if (r3 != r0) goto L2d
            return r0
        L2d:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L30:
            r3 = 0
            return r3
    }
}
