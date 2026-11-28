package com.apple.mediaservices.amskit.network;

import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.bag.BagService;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = C13449BR.hideTitle)
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options$Companion", m24904f = "EncodeHTTPRequestTask.kt", m24905l = {C13449BR.likeState}, m24906m = "build")
public final class EncodeHTTPRequestTask$Options$Companion$build$1 extends AbstractC18775c {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EncodeHTTPRequestTask.Options.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EncodeHTTPRequestTask$Options$Companion$build$1(EncodeHTTPRequestTask.Options.Companion companion, Continuation<? super EncodeHTTPRequestTask$Options$Companion$build$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.build((URL) null, (BagService) null, (InterfaceC21233l<? super EncodeHTTPRequestTask.OptionsBuilder, Unit>) null, this);
    }
}
