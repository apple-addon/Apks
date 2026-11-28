package com.apple.mediaservices.amsuikit.pageview;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.PageViewContext$makeWebContainerPageContentsHandlerFactory$1", m24904f = "PageViewContext.kt", m24905l = {C13449BR.imageAspectRatio}, m24906m = "handleAuthentication")
public final class C15989xa4d0b437 extends AbstractC18775c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PageViewContext.C159881 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15989xa4d0b437(PageViewContext.C159881 c159881, Continuation<? super C15989xa4d0b437> continuation) {
        super(continuation);
        this.this$0 = c159881;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.handleAuthentication(null, this);
    }
}
