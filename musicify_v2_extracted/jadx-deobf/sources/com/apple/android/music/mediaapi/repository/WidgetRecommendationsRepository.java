package com.apple.android.music.mediaapi.repository;

import bi.C10086y;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H¦@¢\u0006\u0002\u0010\tJ.\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H¦@¢\u0006\u0002\u0010\tJ\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\fJ$\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H¦@¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0011H&¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;", "", "queryRecommendationsByType", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "recommendationType", "Lcom/apple/android/music/mediaapi/repository/RecommendationType;", "queryParams", "", "", "(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshRecommendationsByType", "queryRecommendationByTypeFromCache", "(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryTopCharts", "Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reset", "", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface WidgetRecommendationsRepository {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object queryRecommendationsByType$default(WidgetRecommendationsRepository widgetRecommendationsRepository, RecommendationType recommendationType, Map map, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queryRecommendationsByType");
            }
            if ((i10 & 2) != 0) {
                map = C10086y.f36820a;
            }
            return widgetRecommendationsRepository.queryRecommendationsByType(recommendationType, map, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object refreshRecommendationsByType$default(WidgetRecommendationsRepository widgetRecommendationsRepository, RecommendationType recommendationType, Map map, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshRecommendationsByType");
            }
            if ((i10 & 2) != 0) {
                map = C10086y.f36820a;
            }
            return widgetRecommendationsRepository.refreshRecommendationsByType(recommendationType, map, continuation);
        }
    }

    Object queryRecommendationByTypeFromCache(RecommendationType recommendationType, Continuation<? super MediaApiResponse> continuation);

    Object queryRecommendationsByType(RecommendationType recommendationType, Map<String, String> map, Continuation<? super MediaApiResponse> continuation);

    Object queryTopCharts(Map<String, String> map, Continuation<? super MediaApiTopChartsResponse> continuation);

    Object refreshRecommendationsByType(RecommendationType recommendationType, Map<String, String> map, Continuation<? super MediaApiResponse> continuation);

    void reset();
}
