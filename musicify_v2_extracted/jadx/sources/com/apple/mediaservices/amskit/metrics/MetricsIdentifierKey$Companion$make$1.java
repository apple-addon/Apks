package com.apple.mediaservices.amskit.metrics;

import com.apple.mediaservices.amskit.accounts.AccountIdentity;
import com.apple.mediaservices.amskit.bag.BagService;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey$Companion", f = "MetricsIdentifierKey.kt", l = {50}, m = "make")
public final class MetricsIdentifierKey$Companion$make$1 extends c {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MetricsIdentifierKey.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetricsIdentifierKey$Companion$make$1(MetricsIdentifierKey.Companion companion, Continuation<? super MetricsIdentifierKey$Companion$make$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.make((BagService) null, (String) null, (AccountIdentity) null, (String) null, this);
    }
}
