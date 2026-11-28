package com.apple.mediaservices.amsfacade.internal;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1", m24904f = "UIAuthCoordinator.kt", m24905l = {100, C13449BR.isDarkArtwork}, m24906m = "handleOpenUrl")
public final class UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1 extends AbstractC18775c {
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

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.handleOpenUrl(null, this);
    }
}
