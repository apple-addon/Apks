package com.apple.android.music.mediaapi.repository;

import com.apple.android.music.playback.BR;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.apple.android.music.mediaapi.repository.Search2Utils$Companion", f = "Search2Utils.kt", l = {142, 144, BR.footnote, BR.foregroundDrawable, BR.friendsSetting, BR.gradientColorOverride, BR.hasCollab, BR.hasOwnerRequestedToFollow}, m = "mergeSearchResponses")
public final class Search2Utils$Companion$mergeSearchResponses$1 extends p150gi.c {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Search2Utils.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Search2Utils$Companion$mergeSearchResponses$1(Search2Utils.Companion companion, Continuation<? super Search2Utils$Companion$mergeSearchResponses$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mergeSearchResponses(null, null, null, this);
    }
}
