package com.apple.android.music.listennow;

import ai.C8535l;
import ai.C8543t;
import ai.InterfaceC8534k;
import android.app.Application;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.MediatorLiveData;
import bi.C10056H;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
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
import kotlin.jvm.internal.C19981l;
import p047C3.C0496J;
import p067D1.C0767v;
import p116F7.C1318a;
import p129G.C1477b;
import p170I.C2165y0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p710j8.C19328B;
import p710j8.C19336J;
import p712ja.C19458r;
import p712ja.C19464u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 !2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b0\nH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\tR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R)\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b0\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, m26487d2 = {"Lcom/apple/android/music/listennow/ListenNowRoomViewModel;", "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "onCleared", "()V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "getLiveResult", "()Landroidx/lifecycle/H;", "load", "notifyRecommendationRelationshipsUpdated", "", "requestForceRefresh", "Ljava/lang/Boolean;", "getRequestForceRefresh", "()Ljava/lang/Boolean;", "setRequestForceRefresh", "(Ljava/lang/Boolean;)V", "Landroidx/lifecycle/MediatorLiveData;", "mSeeAllRecommendationResult$delegate", "Lai/k;", "getMSeeAllRecommendationResult", "()Landroidx/lifecycle/MediatorLiveData;", "mSeeAllRecommendationResult", "", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "mSeeAllRecommendationsSources", "Ljava/util/Set;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ListenNowRoomViewModel extends BaseMediaApiRoomViewModel<Recommendation> {
    public static final int $stable = 8;
    private static final String TAG = "ListenNowRoomViewModel";

    /* JADX INFO: renamed from: mSeeAllRecommendationResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mSeeAllRecommendationResult;
    private final Set<AbstractC9138H<MediaApiResponse>> mSeeAllRecommendationsSources;
    private Boolean requestForceRefresh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenNowRoomViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.mSeeAllRecommendationResult = C8535l.m11031b(new C1318a(2));
        this.mSeeAllRecommendationsSources = new LinkedHashSet();
    }

    private final MediatorLiveData<C11590T0<Recommendation>> getMSeeAllRecommendationResult() {
        return (MediatorLiveData) this.mSeeAllRecommendationResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit load$lambda$6(ListenNowRoomViewModel listenNowRoomViewModel, AbstractC9138H abstractC9138H, MediaApiResponse mediaApiResponse) {
        Error[] errors;
        Error error;
        Error[] errors2;
        MediaEntity[] data;
        MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
        Recommendation recommendation = mediaEntity instanceof Recommendation ? (Recommendation) mediaEntity : null;
        if (recommendation != null) {
            listenNowRoomViewModel.getMSeeAllRecommendationResult().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, recommendation, null));
        } else {
            Exception exc = new Exception("Unable to find a single Recommendation in the response: " + (mediaApiResponse != null ? mediaApiResponse.getData() : null) + "   Error: " + ((mediaApiResponse == null || (errors2 = mediaApiResponse.getErrors()) == null) ? null : (Error) C10075n.m14359S(errors2)));
            exc.getMessage();
            if (mediaApiResponse == null || (errors = mediaApiResponse.getErrors()) == null || (error = (Error) C10075n.m14359S(errors)) == null) {
                listenNowRoomViewModel.getMSeeAllRecommendationResult().postValue(new C11590T0<>(listenNowRoomViewModel.canLoadContent() ? EnumC11592U0.FAIL : EnumC11592U0.NETWORK_FAIL, null, exc));
            } else {
                Integer status = error.getStatus();
                listenNowRoomViewModel.getMSeeAllRecommendationResult().postValue(new C11590T0<>(((status != null && status.intValue() == 500) || (status != null && status.intValue() == 408) || (status != null && status.intValue() == 504)) ? EnumC11592U0.FAIL_RETRY_SUGGESTED : EnumC11592U0.FAIL, null, exc));
            }
        }
        if (mediaApiResponse != null && mediaApiResponse.isCommandCompleted()) {
            listenNowRoomViewModel.getMSeeAllRecommendationResult().removeSource(abstractC9138H);
            listenNowRoomViewModel.mSeeAllRecommendationsSources.remove(abstractC9138H);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediatorLiveData mSeeAllRecommendationResult_delegate$lambda$0() {
        return new MediatorLiveData();
    }

    @Override // com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public AbstractC9138H<C11590T0<Recommendation>> getLiveResult() {
        return getMSeeAllRecommendationResult();
    }

    public final Boolean getRequestForceRefresh() {
        return this.requestForceRefresh;
    }

    @Override // com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public AbstractC9138H<C11590T0<Recommendation>> load() {
        if (getRecommendationId() == null) {
            throw new IllegalArgumentException("recommendationId MUST be set to a non-null value first before attempting to load the result!");
        }
        MediaApiQueryCmd.Builder builderWithMergeStrategy = new MediaApiQueryCmd.Builder().forEntity(new Recommendation(getRecommendationId(), Relationship.SEE_ALL_RELATIONSHIP_KEY)).withSources(C1477b.m2539m(1)).withMergeStrategy(C1477b.m2539m(8));
        C8543t c8543t = RecommendationHelper.f46428c;
        RecommendationHelper.C13173b.m16859a().getClass();
        C19458r c19458r = C19458r.f62485a;
        C7858c c7858c = C4087Y.f13770a;
        String strM25651f = C19336J.m25651f((C19328B) C4101g.m6222d(ExecutorC7857b.f26834b, new C19464u(2, null)));
        String strStoreFrontLanguageOrDefault = C0767v.m1394e().m26792d().storeFrontLanguageOrDefault();
        long jConvert = TimeUnit.HOURS.convert(Calendar.getInstance().getTimeZone().getRawOffset(), TimeUnit.MILLISECONDS);
        HashMap mapM14323r = C10056H.m14323r(new Pair("name", "listen-now"), new Pair("l", strStoreFrontLanguageOrDefault), new Pair("platform", "android"), new Pair("timezone", jConvert >= 0 ? C0496J.m865b(jConvert, "+") : String.valueOf(jConvert)), new Pair("relate[editorial-items]", "contents"), new Pair("include[personal-recommendation]", "contents"), new Pair("with", "library,friendsMix,social"), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "editorialCard,editorialVideo"), new Pair("omit[resource]", "autos"), new Pair("sparse", "library-playlists,library-albums"), new Pair("relate[albums]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("relate[playlists]", "curator"), new Pair("displayFilter[kind]", C10075n.m14368b0(new String[]{Recommendation.DisplayKind.MUSIC_COVER_GRID, Recommendation.DisplayKind.MUSIC_COVER_SHELF, Recommendation.DisplayKind.MUSIC_CIRCLE_COVER_GRID}, ",", null, null, null, 62)), new Pair("include[concerts]", C10083v.m14454j0(C10076o.m14390t(Relationship.ARTISTS_RELATIONSHIP_KEY, Relationship.VENUES_RELATIONSHIP_KEY), ",", null, null, null, 62)), new Pair("extend[concerts]", "tickets,eventDataProviders"));
        if (strM25651f != null) {
            mapM14323r.put("geoHashLocation", strM25651f);
        }
        MediaApiQueryCmd mediaApiQueryCmdBuild = builderWithMergeStrategy.withUrlQueryParams(mapM14323r).withSeeAll(true).shouldEmitExpiredResponse(true).ignoreCache(false).forceRefresh(C19981l.m26521c(this.requestForceRefresh, Boolean.TRUE)).build();
        getRecommendationId();
        AbstractC9138H abstractC9138HQueryEntity = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntity(mediaApiQueryCmdBuild);
        this.mSeeAllRecommendationsSources.add((AbstractC9138H<MediaApiResponse>) abstractC9138HQueryEntity);
        getMSeeAllRecommendationResult().addSource(abstractC9138HQueryEntity, new ListenNowRoomViewModel$sam$androidx_lifecycle_Observer$0(new C2165y0(this, 2, abstractC9138HQueryEntity)));
        return getMSeeAllRecommendationResult();
    }

    public final void notifyRecommendationRelationshipsUpdated() {
        getMSeeAllRecommendationResult().postValue(getMSeeAllRecommendationResult().getValue());
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        Iterator<AbstractC9138H<MediaApiResponse>> it = this.mSeeAllRecommendationsSources.iterator();
        while (it.hasNext()) {
            getMSeeAllRecommendationResult().removeSource((AbstractC9138H) it.next());
            it.remove();
        }
    }

    public final void setRequestForceRefresh(Boolean bool) {
        this.requestForceRefresh = bool;
    }
}
