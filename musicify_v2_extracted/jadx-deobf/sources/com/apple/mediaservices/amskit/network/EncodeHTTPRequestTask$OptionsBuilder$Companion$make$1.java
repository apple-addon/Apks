package com.apple.mediaservices.amskit.network;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder$Companion", m24904f = "EncodeHTTPRequestTask.kt", m24905l = {110}, m24906m = "make")
public final class EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1 extends AbstractC18775c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EncodeHTTPRequestTask.OptionsBuilder.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1(EncodeHTTPRequestTask.OptionsBuilder.Companion companion, Continuation<? super EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.make(null, null, this);
    }
}
