package com.apple.android.music.listennow;

import F7.C1122a;
import I.C1275y0;
import Nj.C1699g;
import Nj.Y;
import android.app.Application;
import androidx.lifecycle.MediatorLiveData;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import p202ja.C5142u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 !2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b0\nH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\tR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R)\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b0\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/apple/android/music/listennow/ListenNowRoomViewModel;", "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "onCleared", "()V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "getLiveResult", "()Landroidx/lifecycle/H;", "load", "notifyRecommendationRelationshipsUpdated", "", "requestForceRefresh", "Ljava/lang/Boolean;", "getRequestForceRefresh", "()Ljava/lang/Boolean;", "setRequestForceRefresh", "(Ljava/lang/Boolean;)V", "Landroidx/lifecycle/MediatorLiveData;", "mSeeAllRecommendationResult$delegate", "Lai/k;", "getMSeeAllRecommendationResult", "()Landroidx/lifecycle/MediatorLiveData;", "mSeeAllRecommendationResult", "", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "mSeeAllRecommendationsSources", "Ljava/util/Set;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListenNowRoomViewModel extends BaseMediaApiRoomViewModel<Recommendation> {
    public static final int $stable = 8;
    private static final String TAG = "ListenNowRoomViewModel";

    /* JADX INFO: renamed from: mSeeAllRecommendationResult$delegate, reason: from kotlin metadata */
    private final p020ai.k mSeeAllRecommendationResult;
    private final Set<androidx.lifecycle.H<MediaApiResponse>> mSeeAllRecommendationsSources;
    private Boolean requestForceRefresh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenNowRoomViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.mSeeAllRecommendationResult = p020ai.l.b(new C1122a(2));
        this.mSeeAllRecommendationsSources = new LinkedHashSet();
    }

    private final MediatorLiveData<T0<Recommendation>> getMSeeAllRecommendationResult() {
        return (MediatorLiveData) this.mSeeAllRecommendationResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit load$lambda$6(ListenNowRoomViewModel listenNowRoomViewModel, androidx.lifecycle.H h3, MediaApiResponse mediaApiResponse) {
        Error[] errors;
        Error error;
        Error[] errors2;
        MediaEntity[] data;
        MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) p042bi.n.S(data);
        Recommendation recommendation = mediaEntity instanceof Recommendation ? (Recommendation) mediaEntity : null;
        if (recommendation != null) {
            listenNowRoomViewModel.getMSeeAllRecommendationResult().postValue(new T0<>(U0.SUCCESS, recommendation, null));
        } else {
            Exception exc = new Exception("Unable to find a single Recommendation in the response: " + (mediaApiResponse != null ? mediaApiResponse.getData() : null) + "   Error: " + ((mediaApiResponse == null || (errors2 = mediaApiResponse.getErrors()) == null) ? null : (Error) p042bi.n.S(errors2)));
            exc.getMessage();
            if (mediaApiResponse == null || (errors = mediaApiResponse.getErrors()) == null || (error = (Error) p042bi.n.S(errors)) == null) {
                listenNowRoomViewModel.getMSeeAllRecommendationResult().postValue(new T0<>(listenNowRoomViewModel.canLoadContent() ? U0.FAIL : U0.NETWORK_FAIL, null, exc));
            } else {
                Integer status = error.getStatus();
                listenNowRoomViewModel.getMSeeAllRecommendationResult().postValue(new T0<>(((status != null && status.intValue() == 500) || (status != null && status.intValue() == 408) || (status != null && status.intValue() == 504)) ? U0.FAIL_RETRY_SUGGESTED : U0.FAIL, null, exc));
            }
        }
        if (mediaApiResponse != null && mediaApiResponse.isCommandCompleted()) {
            listenNowRoomViewModel.getMSeeAllRecommendationResult().removeSource(h3);
            listenNowRoomViewModel.mSeeAllRecommendationsSources.remove(h3);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediatorLiveData mSeeAllRecommendationResult_delegate$lambda$0() {
        return new MediatorLiveData();
    }

    @Override // com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public androidx.lifecycle.H<T0<Recommendation>> getLiveResult() {
        return getMSeeAllRecommendationResult();
    }

    public final Boolean getRequestForceRefresh() {
        return this.requestForceRefresh;
    }

    @Override // com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public androidx.lifecycle.H<T0<Recommendation>> load() {
        if (getRecommendationId() == null) {
            throw new IllegalArgumentException("recommendationId MUST be set to a non-null value first before attempting to load the result!");
        }
        MediaApiQueryCmd.Builder builderWithMergeStrategy = new MediaApiQueryCmd.Builder().forEntity(new Recommendation(getRecommendationId(), Relationship.SEE_ALL_RELATIONSHIP_KEY)).withSources(G.b.m(1)).withMergeStrategy(G.b.m(8));
        p020ai.t tVar = RecommendationHelper.f45194c;
        RecommendationHelper.b.a().getClass();
        p202ja.r rVar = p202ja.r.f60901a;
        Xj.c cVar = Y.f13596a;
        String strF = p200j8.J.f((p200j8.B) C1699g.d(Xj.b.f26480b, new C5142u(2, null)));
        String strStoreFrontLanguageOrDefault = D1.v.e().d().storeFrontLanguageOrDefault();
        long jConvert = TimeUnit.HOURS.convert(Calendar.getInstance().getTimeZone().getRawOffset(), TimeUnit.MILLISECONDS);
        HashMap mapR = p042bi.H.r(new Pair("name", "listen-now"), new Pair("l", strStoreFrontLanguageOrDefault), new Pair("platform", "android"), new Pair("timezone", jConvert >= 0 ? C3.J.b(jConvert, "+") : String.valueOf(jConvert)), new Pair("relate[editorial-items]", "contents"), new Pair("include[personal-recommendation]", "contents"), new Pair("with", "library,friendsMix,social"), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "editorialCard,editorialVideo"), new Pair("omit[resource]", "autos"), new Pair("sparse", "library-playlists,library-albums"), new Pair("relate[albums]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("relate[playlists]", "curator"), new Pair("displayFilter[kind]", p042bi.n.b0(new String[]{Recommendation.DisplayKind.MUSIC_COVER_GRID, Recommendation.DisplayKind.MUSIC_COVER_SHELF, Recommendation.DisplayKind.MUSIC_CIRCLE_COVER_GRID}, ",", null, null, null, 62)), new Pair("include[concerts]", p042bi.v.j0(p042bi.o.t(Relationship.ARTISTS_RELATIONSHIP_KEY, Relationship.VENUES_RELATIONSHIP_KEY), ",", null, null, null, 62)), new Pair("extend[concerts]", "tickets,eventDataProviders"));
        if (strF != null) {
            mapR.put("geoHashLocation", strF);
        }
        MediaApiQueryCmd mediaApiQueryCmdBuild = builderWithMergeStrategy.withUrlQueryParams(mapR).withSeeAll(true).shouldEmitExpiredResponse(true).ignoreCache(false).forceRefresh(kotlin.jvm.internal.l.c(this.requestForceRefresh, Boolean.TRUE)).build();
        getRecommendationId();
        androidx.lifecycle.H hQueryEntity = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntity(mediaApiQueryCmdBuild);
        this.mSeeAllRecommendationsSources.add((androidx.lifecycle.H<MediaApiResponse>) hQueryEntity);
        getMSeeAllRecommendationResult().addSource(hQueryEntity, new ListenNowRoomViewModel$sam$androidx_lifecycle_Observer$0(new C1275y0(this, 2, hQueryEntity)));
        return getMSeeAllRecommendationResult();
    }

    public final void notifyRecommendationRelationshipsUpdated() {
        getMSeeAllRecommendationResult().postValue(getMSeeAllRecommendationResult().getValue());
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        Iterator<androidx.lifecycle.H<MediaApiResponse>> it = this.mSeeAllRecommendationsSources.iterator();
        while (it.hasNext()) {
            getMSeeAllRecommendationResult().removeSource((androidx.lifecycle.H) it.next());
            it.remove();
        }
    }

    public final void setRequestForceRefresh(Boolean bool) {
        this.requestForceRefresh = bool;
    }
}
