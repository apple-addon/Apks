package com.apple.android.music.mediaapi.repository;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache", m24904f = "WidgetRecommendationsRepositoryImpl.kt", m24905l = {C13449BR.isDarkArtwork, C13449BR.isDescriptionVisible}, m24906m = "appendLibraryAttributesForLibraryItems")
public final class C13296x7117cbc4 extends AbstractC18775c {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13296x7117cbc4(WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache recentlyPlayedCache, Continuation<? super C13296x7117cbc4> continuation) {
        super(continuation);
        this.this$0 = recentlyPlayedCache;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.appendLibraryAttributesForLibraryItems(null, this);
    }
}
