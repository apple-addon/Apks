package com.apple.android.music.listennow;

import K.h1;
import androidx.lifecycle.MediatorLiveData;
import com.apple.android.music.common.T0;
import com.apple.android.music.events.RecentlyPlayedUpdateEvent;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.internals.EditorialCard;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import java.io.Serializable;
import java.util.Calendar;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RecommendationHelper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p020ai.t f45194c = p020ai.l.b(new h1(1));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f45195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p020ai.t f45196b = p020ai.l.b(new O4.C(this, 2));

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public a() {
        }

        public final void onEventMainThread(RecentlyPlayedUpdateEvent e10) {
            kotlin.jvm.internal.l.g(e10, "e");
            RecommendationHelper recommendationHelper = RecommendationHelper.this;
            String str = recommendationHelper.f45195a;
            if (str != null) {
                recommendationHelper.c(str);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static RecommendationHelper a() {
            return (RecommendationHelper) RecommendationHelper.f45194c.getValue();
        }
    }

    public RecommendationHelper() {
        p248lh.b.b().j(0, new a(), false);
    }

    public final MediatorLiveData<T0<Recommendation>> a() {
        return (MediatorLiveData) this.f45196b.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Serializable b(p150gi.c cVar) {
        X x10;
        RecommendationHelper recommendationHelper = this;
        if (cVar instanceof X) {
            x10 = (X) cVar;
            int i10 = x10.f45213d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                x10.f45213d = i10 - Integer.MIN_VALUE;
            } else {
                x10 = new X(recommendationHelper, cVar);
            }
        } else {
            x10 = new X(recommendationHelper, cVar);
        }
        Object objA = x10.f45211b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = x10.f45213d;
        if (i11 == 0) {
            p020ai.r.b(objA);
            x10.f45210a = recommendationHelper;
            x10.f45213d = 1;
            objA = p202ja.r.a(x10);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            recommendationHelper = x10.f45210a;
            p020ai.r.b(objA);
        }
        String strF = p200j8.J.f((p200j8.B) objA);
        recommendationHelper.getClass();
        String strStoreFrontLanguageOrDefault = D1.v.e().d().storeFrontLanguageOrDefault();
        long jConvert = TimeUnit.HOURS.convert(Calendar.getInstance().getTimeZone().getRawOffset(), TimeUnit.MILLISECONDS);
        HashMap mapR = p042bi.H.r(new Pair("name", "listen-now"), new Pair("l", strStoreFrontLanguageOrDefault), new Pair("platform", "android"), new Pair("timezone", jConvert >= 0 ? C3.J.b(jConvert, "+") : String.valueOf(jConvert)), new Pair("relate[editorial-items]", "contents"), new Pair("with", "library,friendsMix,social,generativePlaylist"), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "editorialCard,editorialVideo,editorialArtwork"), new Pair("extend[playlists]", "artistNames"), new Pair("sparse", "library-playlists,library-albums"), new Pair("omit[resource]", "autos"), new Pair("displayFilter[kind]", p042bi.n.b0(new String[]{Recommendation.DisplayKind.MUSIC_NOTES_HERO_SHELF, Recommendation.DisplayKind.MUSIC_SUPER_HERO_SHELF, Recommendation.DisplayKind.MUSIC_COVER_SHELF, Recommendation.DisplayKind.MUSIC_UPSELL_SHELF, Recommendation.DisplayKind.MUSIC_SOCIAL_CARD_SHELF, Recommendation.DisplayKind.MUSIC_CIRCLE_COVER_SHELF, Recommendation.DisplayKind.MUSIC_CONCERTS_EMPTY_SHELF}, ",", null, null, null, 62)), new Pair("relate[albums]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("relate[playlists]", "curator"), new Pair("displayFilter[card]", EditorialCard.KIND_MUSIC_SUPERHERO), new Pair("include[personal-recommendation]", Relationship.PRIMARY_CONTENT), new Pair("extend[personal-recommendation]", "canonicalKind"), new Pair("include[concerts]", "venues,artists"), new Pair("extend[concerts]", "tickets,eventDataProviders"));
        if (strF != null) {
            mapR.put("geoHashLocation", strF);
        }
        return mapR;
    }

    public final void c(String recommendationId) {
        kotlin.jvm.internal.l.g(recommendationId, "recommendationId");
        MediaApiQueryCmd.Builder builderWithSources = new MediaApiQueryCmd.Builder().forEntity(new Recommendation(recommendationId, "listen-now")).withSources(G.b.m(1));
        String strStoreFrontLanguageOrDefault = D1.v.e().d().storeFrontLanguageOrDefault();
        long jConvert = TimeUnit.HOURS.convert(Calendar.getInstance().getTimeZone().getRawOffset(), TimeUnit.MILLISECONDS);
        androidx.lifecycle.H hQueryEntity = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntity(builderWithSources.withUrlQueryParams(p042bi.H.s(new Pair("name", "listen-now"), new Pair("l", strStoreFrontLanguageOrDefault), new Pair("platform", "android"), new Pair("timezone", jConvert >= 0 ? C3.J.b(jConvert, "+") : String.valueOf(jConvert)), new Pair("relate[editorial-items]", "contents"), new Pair("with", "library,friendsMix,social"), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "editorialCard,editorialVideo"), new Pair("sparse", "library-playlists,library-albums"), new Pair("omit[resource]", "autos"), new Pair("displayFilter[kind]", p042bi.n.b0(new String[]{Recommendation.DisplayKind.MUSIC_COVER_SHELF, Recommendation.DisplayKind.MUSIC_SOCIAL_CARD_SHELF, Recommendation.DisplayKind.MUSIC_CONCERTS_EMPTY_SHELF}, ",", null, null, null, 62)), new Pair("relate[albums]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("relate[playlists]", "curator"), new Pair("displayFilter[card]", EditorialCard.KIND_MUSIC_SUPERHERO))).shouldEmitExpiredResponse(false).ignoreCache(true).forceRefresh(true).build());
        a().addSource(hQueryEntity, new RecommendationHelper$sam$androidx_lifecycle_Observer$0(new X.G(this, 1, hQueryEntity)));
    }
}
