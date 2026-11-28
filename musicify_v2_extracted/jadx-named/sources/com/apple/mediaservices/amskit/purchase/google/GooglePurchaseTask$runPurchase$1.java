package com.apple.mediaservices.amskit.purchase.google;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask", m24904f = "GooglePurchaseTask.kt", m24905l = {C13449BR.isPlayerVisible, C13449BR.isPlaylist, C13449BR.isPreviewPlaying, C13449BR.isSelectAllChecked, C13449BR.lineText, C13449BR.onClickListener, 338}, m24906m = "runPurchase-nV0Vn4s")
public final class GooglePurchaseTask$runPurchase$1 extends AbstractC18775c {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GooglePurchaseTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GooglePurchaseTask$runPurchase$1(GooglePurchaseTask googlePurchaseTask, Continuation<? super GooglePurchaseTask$runPurchase$1> continuation) {
        super(continuation);
        this.this$0 = googlePurchaseTask;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m32620runPurchasenV0Vn4s(null, null, null, null, null, 0, null, this);
    }
}
