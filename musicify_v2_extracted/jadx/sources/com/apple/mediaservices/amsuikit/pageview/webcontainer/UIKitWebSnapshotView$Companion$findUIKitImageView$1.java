package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$Companion", f = "UIKitWebSnapshotView.kt", l = {43}, m = "findUIKitImageView")
public final class UIKitWebSnapshotView$Companion$findUIKitImageView$1 extends p150gi.c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UIKitWebSnapshotView.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitWebSnapshotView$Companion$findUIKitImageView$1(UIKitWebSnapshotView.Companion companion, Continuation<? super UIKitWebSnapshotView$Companion$findUIKitImageView$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.findUIKitImageView(null, this);
    }
}
