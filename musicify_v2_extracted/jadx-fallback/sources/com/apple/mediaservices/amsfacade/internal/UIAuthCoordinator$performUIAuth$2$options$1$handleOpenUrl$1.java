package com.apple.mediaservices.amsfacade.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p150gi.e(c = "com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1", f = "UIAuthCoordinator.kt", l = {100, 211}, m = "handleOpenUrl")
public final class UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1 extends p150gi.c {
    java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1 this$0;

    public UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1(com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1 r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.result = r2
            int r2 = r1.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.label = r2
            com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1 r2 = r1.this$0
            r0 = 0
            java.lang.Object r1 = r2.handleOpenUrl(r0, r1)
            return r1
    }
}
