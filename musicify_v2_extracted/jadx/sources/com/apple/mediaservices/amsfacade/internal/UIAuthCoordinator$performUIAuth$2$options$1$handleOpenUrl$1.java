package com.apple.mediaservices.amsfacade.internal;

import com.apple.android.music.playback.BR;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1", f = "UIAuthCoordinator.kt", l = {100, BR.isDarkArtwork}, m = "handleOpenUrl")
public final class UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1 extends c {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UIAuthCoordinator$performUIAuth$2$options$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1(UIAuthCoordinator$performUIAuth$2$options$1 uIAuthCoordinator$performUIAuth$2$options$1, Continuation<? super UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1> continuation) {
        super(continuation);
        this.this$0 = uIAuthCoordinator$performUIAuth$2$options$1;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.handleOpenUrl(null, this);
    }
}
