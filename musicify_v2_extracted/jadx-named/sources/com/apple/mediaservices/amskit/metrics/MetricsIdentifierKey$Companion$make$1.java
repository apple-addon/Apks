package com.apple.mediaservices.amskit.metrics;

import com.apple.mediaservices.amskit.accounts.AccountIdentity;
import com.apple.mediaservices.amskit.bag.BagService;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey$Companion", m24904f = "MetricsIdentifierKey.kt", m24905l = {50}, m24906m = "make")
public final class MetricsIdentifierKey$Companion$make$1 extends AbstractC18775c {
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

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.make((BagService) null, (String) null, (AccountIdentity) null, (String) null, this);
    }
}
