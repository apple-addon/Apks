package com.apple.mediaservices.amskit.network;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder$Companion", f = "EncodeHTTPRequestTask.kt", l = {110}, m = "make")
public final class EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1 extends p150gi.c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EncodeHTTPRequestTask.OptionsBuilder.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1(EncodeHTTPRequestTask.OptionsBuilder.Companion companion, Continuation<? super EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.make(null, null, this);
    }
}
