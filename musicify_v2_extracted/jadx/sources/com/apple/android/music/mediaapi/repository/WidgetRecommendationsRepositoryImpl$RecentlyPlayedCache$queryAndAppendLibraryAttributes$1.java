package com.apple.android.music.mediaapi.repository;

import com.apple.android.music.playback.BR;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache", f = "WidgetRecommendationsRepositoryImpl.kt", l = {BR.isShowOffYourPlaylistMode}, m = "queryAndAppendLibraryAttributes")
public final class WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1 extends p150gi.c {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1(WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache recentlyPlayedCache, Continuation<? super WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1> continuation) {
        super(continuation);
        this.this$0 = recentlyPlayedCache;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.queryAndAppendLibraryAttributes(null, null, this);
    }
}
