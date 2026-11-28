package com.apple.android.music.mediaapi.repository;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.Search2Utils$Companion", m24904f = "Search2Utils.kt", m24905l = {142, 144, C13449BR.footnote, C13449BR.foregroundDrawable, C13449BR.friendsSetting, C13449BR.gradientColorOverride, C13449BR.hasCollab, C13449BR.hasOwnerRequestedToFollow}, m24906m = "mergeSearchResponses")
public final class Search2Utils$Companion$mergeSearchResponses$1 extends AbstractC18775c {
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

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mergeSearchResponses(null, null, null, this);
    }
}
