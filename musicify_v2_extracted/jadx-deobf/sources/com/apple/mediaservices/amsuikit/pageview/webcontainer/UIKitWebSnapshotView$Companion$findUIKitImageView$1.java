package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$Companion", m24904f = "UIKitWebSnapshotView.kt", m24905l = {43}, m24906m = "findUIKitImageView")
public final class UIKitWebSnapshotView$Companion$findUIKitImageView$1 extends AbstractC18775c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UIKitWebSnapshotView.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitWebSnapshotView$Companion$findUIKitImageView$1(UIKitWebSnapshotView.Companion companion, Continuation<? super UIKitWebSnapshotView$Companion$findUIKitImageView$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.findUIKitImageView(null, this);
    }
}
