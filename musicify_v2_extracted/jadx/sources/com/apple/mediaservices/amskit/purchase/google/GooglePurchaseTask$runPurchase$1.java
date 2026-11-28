package com.apple.mediaservices.amskit.purchase.google;

import com.apple.android.music.playback.BR;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask", f = "GooglePurchaseTask.kt", l = {BR.isPlayerVisible, BR.isPlaylist, BR.isPreviewPlaying, BR.isSelectAllChecked, BR.lineText, BR.onClickListener, 338}, m = "runPurchase-nV0Vn4s")
public final class GooglePurchaseTask$runPurchase$1 extends p150gi.c {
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

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m315runPurchasenV0Vn4s(null, null, null, null, null, 0, null, this);
    }
}
