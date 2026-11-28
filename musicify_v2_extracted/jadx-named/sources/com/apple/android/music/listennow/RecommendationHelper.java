package com.apple.android.music.listennow;

import ai.C8535l;
import ai.C8541r;
import ai.C8543t;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.MediatorLiveData;
import bi.C10056H;
import bi.C10075n;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.events.RecentlyPlayedUpdateEvent;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.internals.EditorialCard;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Serializable;
import java.util.Calendar;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p047C3.C0496J;
import p067D1.C0767v;
import p129G.C1477b;
import p212K.C3015h1;
import p298O4.C4346C;
import p477X.C7519G;
import p710j8.C19328B;
import p710j8.C19336J;
import p712ja.C19458r;
import p753lh.C20390b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RecommendationHelper {

    /* JADX INFO: renamed from: c */
    public static final C8543t f46428c = C8535l.m11031b(new C3015h1(1));

    /* JADX INFO: renamed from: a */
    public String f46429a;

    /* JADX INFO: renamed from: b */
    public final C8543t f46430b = C8535l.m11031b(new C4346C(this, 2));

    /* JADX INFO: renamed from: com.apple.android.music.listennow.RecommendationHelper$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13172a {
        public C13172a() {
        }

        public final void onEventMainThread(RecentlyPlayedUpdateEvent e10) {
            C19981l.m26525g(e10, "e");
            RecommendationHelper recommendationHelper = RecommendationHelper.this;
            String str = recommendationHelper.f46429a;
            if (str != null) {
                recommendationHelper.m16858c(str);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.RecommendationHelper$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13173b {
        /* JADX INFO: renamed from: a */
        public static RecommendationHelper m16859a() {
            return (RecommendationHelper) RecommendationHelper.f46428c.getValue();
        }
    }

    public RecommendationHelper() {
        C20390b.m26863b().m26871j(0, new C13172a(), false);
    }

    /* JADX INFO: renamed from: a */
    public final MediatorLiveData<C11590T0<Recommendation>> m16856a() {
        return (MediatorLiveData) this.f46430b.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: b */
    public final Serializable m16857b(AbstractC18775c abstractC18775c) {
        C13179X c13179x;
        RecommendationHelper recommendationHelper = this;
        if (abstractC18775c instanceof C13179X) {
            c13179x = (C13179X) abstractC18775c;
            int i10 = c13179x.f46447d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c13179x.f46447d = i10 - Integer.MIN_VALUE;
            } else {
                c13179x = new C13179X(recommendationHelper, abstractC18775c);
            }
        } else {
            c13179x = new C13179X(recommendationHelper, abstractC18775c);
        }
        Object objM25807a = c13179x.f46445b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c13179x.f46447d;
        if (i11 == 0) {
            C8541r.m11034b(objM25807a);
            c13179x.f46444a = recommendationHelper;
            c13179x.f46447d = 1;
            objM25807a = C19458r.m25807a(c13179x);
            if (objM25807a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            recommendationHelper = c13179x.f46444a;
            C8541r.m11034b(objM25807a);
        }
        String strM25651f = C19336J.m25651f((C19328B) objM25807a);
        recommendationHelper.getClass();
        String strStoreFrontLanguageOrDefault = C0767v.m1394e().m26792d().storeFrontLanguageOrDefault();
        long jConvert = TimeUnit.HOURS.convert(Calendar.getInstance().getTimeZone().getRawOffset(), TimeUnit.MILLISECONDS);
        HashMap mapM14323r = C10056H.m14323r(new Pair("name", "listen-now"), new Pair("l", strStoreFrontLanguageOrDefault), new Pair("platform", "android"), new Pair("timezone", jConvert >= 0 ? C0496J.m865b(jConvert, "+") : String.valueOf(jConvert)), new Pair("relate[editorial-items]", "contents"), new Pair("with", "library,friendsMix,social,generativePlaylist"), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "editorialCard,editorialVideo,editorialArtwork"), new Pair("extend[playlists]", "artistNames"), new Pair("sparse", "library-playlists,library-albums"), new Pair("omit[resource]", "autos"), new Pair("displayFilter[kind]", C10075n.m14368b0(new String[]{Recommendation.DisplayKind.MUSIC_NOTES_HERO_SHELF, Recommendation.DisplayKind.MUSIC_SUPER_HERO_SHELF, Recommendation.DisplayKind.MUSIC_COVER_SHELF, Recommendation.DisplayKind.MUSIC_UPSELL_SHELF, Recommendation.DisplayKind.MUSIC_SOCIAL_CARD_SHELF, Recommendation.DisplayKind.MUSIC_CIRCLE_COVER_SHELF, Recommendation.DisplayKind.MUSIC_CONCERTS_EMPTY_SHELF}, ",", null, null, null, 62)), new Pair("relate[albums]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("relate[playlists]", "curator"), new Pair("displayFilter[card]", EditorialCard.KIND_MUSIC_SUPERHERO), new Pair("include[personal-recommendation]", Relationship.PRIMARY_CONTENT), new Pair("extend[personal-recommendation]", "canonicalKind"), new Pair("include[concerts]", "venues,artists"), new Pair("extend[concerts]", "tickets,eventDataProviders"));
        if (strM25651f != null) {
            mapM14323r.put("geoHashLocation", strM25651f);
        }
        return mapM14323r;
    }

    /* JADX INFO: renamed from: c */
    public final void m16858c(String recommendationId) {
        C19981l.m26525g(recommendationId, "recommendationId");
        MediaApiQueryCmd.Builder builderWithSources = new MediaApiQueryCmd.Builder().forEntity(new Recommendation(recommendationId, "listen-now")).withSources(C1477b.m2539m(1));
        String strStoreFrontLanguageOrDefault = C0767v.m1394e().m26792d().storeFrontLanguageOrDefault();
        long jConvert = TimeUnit.HOURS.convert(Calendar.getInstance().getTimeZone().getRawOffset(), TimeUnit.MILLISECONDS);
        AbstractC9138H abstractC9138HQueryEntity = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntity(builderWithSources.withUrlQueryParams(C10056H.m14324s(new Pair("name", "listen-now"), new Pair("l", strStoreFrontLanguageOrDefault), new Pair("platform", "android"), new Pair("timezone", jConvert >= 0 ? C0496J.m865b(jConvert, "+") : String.valueOf(jConvert)), new Pair("relate[editorial-items]", "contents"), new Pair("with", "library,friendsMix,social"), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "editorialCard,editorialVideo"), new Pair("sparse", "library-playlists,library-albums"), new Pair("omit[resource]", "autos"), new Pair("displayFilter[kind]", C10075n.m14368b0(new String[]{Recommendation.DisplayKind.MUSIC_COVER_SHELF, Recommendation.DisplayKind.MUSIC_SOCIAL_CARD_SHELF, Recommendation.DisplayKind.MUSIC_CONCERTS_EMPTY_SHELF}, ",", null, null, null, 62)), new Pair("relate[albums]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("relate[playlists]", "curator"), new Pair("displayFilter[card]", EditorialCard.KIND_MUSIC_SUPERHERO))).shouldEmitExpiredResponse(false).ignoreCache(true).forceRefresh(true).build());
        m16856a().addSource(abstractC9138HQueryEntity, new RecommendationHelper$sam$androidx_lifecycle_Observer$0(new C7519G(this, 1, abstractC9138HQueryEntity)));
    }
}
