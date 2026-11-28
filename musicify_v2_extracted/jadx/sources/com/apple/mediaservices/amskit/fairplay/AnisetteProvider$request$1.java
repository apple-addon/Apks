package com.apple.mediaservices.amskit.fairplay;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.apple.mediaservices.amskit.fairplay.AnisetteProvider", f = "AnisetteProvider.kt", l = {20}, m = "request-4PLdz1A")
public final class AnisetteProvider$request$1 extends c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AnisetteProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnisetteProvider$request$1(AnisetteProvider anisetteProvider, Continuation<? super AnisetteProvider$request$1> continuation) {
        super(continuation);
        this.this$0 = anisetteProvider;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo216request4PLdz1A(0L, this);
    }
}
