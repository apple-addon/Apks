package com.apple.mediaservices.amskit.metrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p150gi.e(c = "com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey$Companion", f = "MetricsIdentifierKey.kt", l = {50}, m = "make")
public final class MetricsIdentifierKey$Companion$make$1 extends p150gi.c {
    java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey.Companion this$0;

    public MetricsIdentifierKey$Companion$make$1(com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey.Companion r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey$Companion$make$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            r6.result = r7
            int r7 = r6.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r7 | r0
            r6.label = r7
            com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey$Companion r0 = r6.this$0
            r3 = 0
            r4 = 0
            r1 = 0
            r2 = 0
            r5 = r6
            java.lang.Object r6 = r0.make(r1, r2, r3, r4, r5)
            return r6
    }
}
