package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H¦@¢\u0006\u0002\u0010\tJ.\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H¦@¢\u0006\u0002\u0010\tJ\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\fJ$\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H¦@¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0011H&¨\u0006\u0012"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;", "", "queryRecommendationsByType", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "recommendationType", "Lcom/apple/android/music/mediaapi/repository/RecommendationType;", "queryParams", "", "", "(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshRecommendationsByType", "queryRecommendationByTypeFromCache", "(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryTopCharts", "Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reset", "", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface WidgetRecommendationsRepository {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ java.lang.Object queryRecommendationsByType$default(com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository r0, com.apple.android.music.mediaapi.repository.RecommendationType r1, java.util.Map r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
                if (r5 != 0) goto Ld
                r4 = r4 & 2
                if (r4 == 0) goto L8
                bi.y r2 = p042bi.y.f36259a
            L8:
                java.lang.Object r0 = r0.queryRecommendationsByType(r1, r2, r3)
                return r0
            Ld:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: queryRecommendationsByType"
                r0.<init>(r1)
                throw r0
        }

        public static /* synthetic */ java.lang.Object refreshRecommendationsByType$default(com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository r0, com.apple.android.music.mediaapi.repository.RecommendationType r1, java.util.Map r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
                if (r5 != 0) goto Ld
                r4 = r4 & 2
                if (r4 == 0) goto L8
                bi.y r2 = p042bi.y.f36259a
            L8:
                java.lang.Object r0 = r0.refreshRecommendationsByType(r1, r2, r3)
                return r0
            Ld:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: refreshRecommendationsByType"
                r0.<init>(r1)
                throw r0
        }
    }

    java.lang.Object queryRecommendationByTypeFromCache(com.apple.android.music.mediaapi.repository.RecommendationType r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2);

    java.lang.Object queryRecommendationsByType(com.apple.android.music.mediaapi.repository.RecommendationType r1, java.util.Map<java.lang.String, java.lang.String> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r3);

    java.lang.Object queryTopCharts(java.util.Map<java.lang.String, java.lang.String> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse> r2);

    java.lang.Object refreshRecommendationsByType(com.apple.android.music.mediaapi.repository.RecommendationType r1, java.util.Map<java.lang.String, java.lang.String> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r3);

    void reset();
}
