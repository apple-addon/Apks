package com.apple.mediaservices.amsuikit.pageview;

import com.apple.android.music.playback.BR;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.PageViewContext$makeWebContainerPageContentsHandlerFactory$1", f = "PageViewContext.kt", l = {BR.imageAspectRatio}, m = "handleAuthentication")
public final class PageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1 extends p150gi.c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PageViewContext.AnonymousClass1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1(PageViewContext.AnonymousClass1 anonymousClass1, Continuation<? super PageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.handleAuthentication(null, this);
    }
}
