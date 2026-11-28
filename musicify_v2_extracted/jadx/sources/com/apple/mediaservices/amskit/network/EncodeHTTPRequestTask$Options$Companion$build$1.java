package com.apple.mediaservices.amskit.network;

import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.bag.BagService;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = BR.hideTitle)
@e(c = "com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options$Companion", f = "EncodeHTTPRequestTask.kt", l = {BR.likeState}, m = "build")
public final class EncodeHTTPRequestTask$Options$Companion$build$1 extends p150gi.c {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EncodeHTTPRequestTask.Options.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EncodeHTTPRequestTask$Options$Companion$build$1(EncodeHTTPRequestTask.Options.Companion companion, Continuation<? super EncodeHTTPRequestTask$Options$Companion$build$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.build((URL) null, (BagService) null, (l<? super EncodeHTTPRequestTask.OptionsBuilder, Unit>) null, this);
    }
}
