package com.apple.mediaservices.amskit.fairplay;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.fairplay.AnisetteProvider", m24904f = "AnisetteProvider.kt", m24905l = {20}, m24906m = "request-4PLdz1A")
public final class AnisetteProvider$request$1 extends AbstractC18775c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AnisetteProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnisetteProvider$request$1(AnisetteProvider anisetteProvider, Continuation<? super AnisetteProvider$request$1> continuation) {
        super(continuation);
        this.this$0 = anisetteProvider;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo32521request4PLdz1A(0L, this);
    }
}
