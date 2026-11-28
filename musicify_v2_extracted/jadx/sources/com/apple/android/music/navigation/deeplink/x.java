package com.apple.android.music.navigation.deeplink;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.R;
import com.apple.android.music.common.EnumC3570z;
import com.apple.android.music.connect.activity.ConnectPostDetailPageActivity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.player.X;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f45638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f45639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List<j> f45640c;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p308oi.l<Uri, Boolean> {
        @Override // p308oi.l
        public final Boolean invoke(Uri uri) {
            Uri p8 = uri;
            kotlin.jvm.internal.l.g(p8, "p0");
            ((N9.i) this.receiver).getClass();
            I.f45586a.getClass();
            return Boolean.valueOf(kotlin.jvm.internal.l.c(I.d(p8), "/join") && p8.getQueryParameter("p") != null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends C5267k implements p308oi.p<Uri, ActivityC2871t, Unit> {
        @Override // p308oi.p
        public final Unit invoke(Uri uri, ActivityC2871t activityC2871t) {
            Uri p8 = uri;
            ActivityC2871t p10 = activityC2871t;
            kotlin.jvm.internal.l.g(p8, "p0");
            kotlin.jvm.internal.l.g(p10, "p1");
            ((N9.i) this.receiver).getClass();
            if (X.a().b().k()) {
                p8.toString();
            } else if (!p10.M().Q()) {
                Bundle bundle = new Bundle();
                bundle.putString("intent_key_open_share_play_dialog_path", p8.getQueryParameter("p"));
                bundle.putString("intent_key_open_share_entry_url", p8.toString());
                String simpleName = com.apple.android.music.social.lightidentity.a.class.getSimpleName();
                ComponentCallbacksC2867o componentCallbacksC2867oE = p10.M().E(simpleName);
                com.apple.android.music.social.lightidentity.a aVar = componentCallbacksC2867oE instanceof com.apple.android.music.social.lightidentity.a ? (com.apple.android.music.social.lightidentity.a) componentCallbacksC2867oE : null;
                if (aVar != null) {
                    aVar.dismissAllowingStateLoss();
                }
                androidx.fragment.app.H hM = p10.M();
                hM.getClass();
                C2853a c2853a = new C2853a(hM);
                com.apple.android.music.social.lightidentity.a aVar2 = new com.apple.android.music.social.lightidentity.a();
                aVar2.setArguments(bundle);
                c2853a.d(0, aVar2, simpleName, 1);
                c2853a.h(true);
            }
            return Unit.f62964a;
        }
    }

    static {
        k kVar = new k();
        r rVar = new r();
        s sVar = new s();
        f45638a = sVar;
        t tVar = new t();
        f45639b = tVar;
        u uVar = new u();
        D7.l lVar = new D7.l(1);
        EnumC3570z enumC3570z = EnumC3570z.HOME;
        j jVar = new j(new String[]{"", "/foryou", "/for-you", "/forYou", "/listen-now", "/home"}, null, R.id.action_pop_to_root, enumC3570z, null, null, null, null, null, null, null, null, 4066);
        j jVar2 = new j(new String[]{"/search"}, null, R.id.action_pop_to_root, EnumC3570z.SEARCH, null, null, null, null, null, null, null, null, 4066);
        EnumC3570z enumC3570z2 = EnumC3570z.NEW;
        j jVar3 = new j(new String[]{"/browse", "/browse/new-music", "/browse-newMusic", "/new", "/newmusic"}, null, R.id.action_pop_to_root, enumC3570z2, null, null, null, null, null, null, null, null, 4066);
        j jVar4 = new j(new String[]{"/browse-genres", "/browse/genres"}, null, R.id.action_pop_to_root, enumC3570z2, null, null, null, null, null, null, null, null, 4066);
        j jVar5 = new j(new String[]{"/playlists", "/browse/curated-playlists", "/browse-curatedPlaylists", "/playlists/friends-mix"}, null, R.id.action_pop_to_root, enumC3570z2, null, null, null, null, null, null, null, null, 4066);
        j jVar6 = new j(new String[]{"/charts", "/browse/top-charts", "/browse-topCharts", "/browse/top-charts/{type}", "/WebObjects/MZStore.woa/wa/viewTop", "/WebObjects/MZStore.woa/wa/viewTopTensList", "/WebObjects/MZStore.woa/wa/viewTopFifty"}, null, R.id.action_top_chart, null, null, null, null, null, null, null, null, null, 4074);
        j jVar7 = new j(new String[]{"/video", "/browse/videos", "/browse-videos"}, null, R.id.action_pop_to_root, enumC3570z2, null, null, null, null, null, null, null, null, 4066);
        j jVar8 = new j(new String[]{"/library", "/mymusic"}, null, R.id.action_pop_to_root, EnumC3570z.LIBRARY, null, null, null, null, null, null, null, null, 4066);
        EnumC3570z enumC3570z3 = EnumC3570z.RADIO;
        j jVar9 = new j(new String[]{"/radio", "/applemusicradio"}, null, R.id.action_pop_to_root, enumC3570z3, null, null, null, null, null, null, null, null, 4066);
        j jVar10 = new j(new String[]{"/radio-beats1", "/radio/beats1", "/beats1"}, null, R.id.curator_label_fragment, null, null, null, null, null, null, null, null, lVar, 2026);
        j jVar11 = new j(new String[]{"/radio-allStations", "/radio/all-stations"}, null, R.id.action_pop_to_root, enumC3570z3, null, null, null, null, null, null, null, null, 4066);
        j jVar12 = new j(new String[]{"/replay"}, null, R.id.replay_in_app_fragment, null, null, null, null, p042bi.n.q0(new String[]{"replay.music.apple.com", "beta-replay.music.apple.com"}), null, null, null, null, 3962);
        j jVar13 = new j(new String[]{"/replay/{id}"}, null, R.id.replay_in_app_fragment, null, null, null, null, null, null, null, new v(), null, 3066);
        j jVar14 = new j(new String[]{"/library/album/{id}", "/library/albums/{id}", "/v1/me/library/album/{id}", "/v1/me/library/albums/{id}"}, null, R.id.action_album_compose, null, null, null, null, null, null, null, uVar, null, 3066);
        j jVar15 = new j(new String[]{"/library/playlist/{id}", "/v1/me/library/playlist/{id}", "/v1/me/library/playlists/{id}"}, null, R.id.action_playlist, null, null, null, null, null, null, null, uVar, null, 3066);
        j jVar16 = new j(new String[]{"/library/artist/{id}"}, null, R.id.library_details_fragment, null, null, null, null, null, null, null, new w(), null, 3066);
        j jVar17 = new j(new String[]{"/profile/{username}"}, null, R.id.action_social_profile, null, null, null, null, null, null, null, new l(), null, 3066);
        j jVar18 = new j(new String[]{"/WebObjects/MZStoreElements2.woa/wa/socialProfile"}, null, R.id.action_social_profile, null, null, null, null, null, null, null, tVar, null, 3066);
        j jVar19 = new j(new String[]{"/WebObjects/MZStoreElements2.woa/wa/followRequests"}, null, R.id.social_profile_follow_fragment, null, null, null, null, null, null, null, null, null, 4074);
        j jVar20 = new j(new String[]{"/accountSummary"}, null, R.id.action_account_settings, null, null, null, null, null, null, null, null, null, 4074);
        j jVar21 = new j(new String[]{"/manageNotifications"}, null, R.id.settings_notifications, null, null, null, null, null, null, null, null, null, 4074);
        j jVar22 = new j(new String[]{"/connect"}, null, 0, null, null, null, null, null, null, null, null, null, 4094);
        j jVar23 = new j(new String[]{"/upsell/return"}, null, 0, null, null, null, null, null, null, null, null, null, 4094);
        EnumC3832a enumC3832a = EnumC3832a.Subscribe;
        j jVarA = a(new String[]{"/subscribe", "/individual", "/subscribe/individual", "/subscribe-individual", "/subscribe/family", "/subscribe-family", "/family", "/upsell", "/subscribe/student", "/subscribe-student", "/subscribe-student/{reason}", "/commerce/subscription/{id}"}, enumC3832a);
        j jVarA2 = a(new String[]{"/studentSubscriptionOffers", "/student"}, EnumC3832a.StudentSubscriptionOffers);
        j jVarA3 = a(new String[]{"/redeem", "/includes/commerce/authenticate", "/WebObjects/MZFinance.woa/wa/com.apple.jingle.app.finance.DirectAction/freeProductCodeWizard", "/WebObjects/MZFinance.woa/wa/freeProductCodeWizard", "/WebObjects/MZFinance.woa/wa/redeemLandingPage"}, EnumC3832a.Redeem);
        y yVar = y.APP_ACTIVITY_LEVEL;
        j jVar24 = new j(new String[]{"/musicrenew", "/WebObjects/MZFinance.woa/wa/DirectAction/manageSubscriptions"}, yVar, R.id.settings_manage_subscription, null, null, null, null, null, null, null, null, null, 4088);
        j jVarA4 = a(new String[]{"/WebObjects/MZFinance.woa/wa/editAddress", "/content/{type}/subscribe/carrier/double-billing"}, EnumC3832a.EditAddress);
        j jVar25 = new j(new String[]{"/WebObjects/MZFinance.woa/wa/returnFromEmailVerify"}, null, R.id.action_pop_to_root, enumC3570z, null, null, null, null, null, null, null, null, 4082);
        j jVarA5 = a(new String[]{"/email/prefs/family", "/family/messages"}, EnumC3832a.FamilyInvite);
        j jVarA6 = a(new String[]{"/sonosAuth"}, EnumC3832a.SonosAuth);
        N9.i iVar = N9.i.f13348a;
        j jVar26 = new j(new String[]{"/join"}, null, R.id.action_pop_to_root, enumC3570z, null, null, new N9.a(new a(1, iVar, N9.i.class, "isShareplayJoinUri", "isShareplayJoinUri(Landroid/net/Uri;)Z", 0), new b(2, iVar, N9.i.class, "handleShareplayJoinUri", "handleShareplayJoinUri(Landroid/net/Uri;Landroidx/fragment/app/FragmentActivity;)V", 0)), null, null, null, null, null, 4002);
        j jVar27 = new j(new String[]{"/transfer-music"}, null, R.id.mli_fragment, null, null, null, null, null, null, null, null, null, 4074);
        j jVarA7 = a(new String[]{"/carrier"}, enumC3832a);
        N9.h.f13346a.getClass();
        j jVar28 = N9.h.f13347b;
        EnumC3834c enumC3834c = EnumC3834c.SUBSCRIPTION;
        j jVar29 = new j(new String[]{"/personal-mix/favourites/{id}", "/personal-mix/favorite/{id}", "/personal-mix/{type}/{id}"}, null, R.id.action_playlist, enumC3570z, null, G.b.m(enumC3834c), null, null, null, null, null, null, 4050);
        j jVar30 = new j(new String[]{"/library-mix/{type}/{id}"}, null, R.id.action_playlist, enumC3570z, null, G.b.m(enumC3834c), null, null, null, null, new m(), null, 3026);
        j jVar31 = new j(new String[]{"/station/me", "/personal-station/{id}", "/personal-station/{name}/{id}"}, null, 0, null, "intent_key_play_content_url", null, null, null, null, null, kVar, null, 3054);
        j jVar32 = new j(new String[]{"/genre-stations/{id}"}, null, 0, null, "intent_key_play_content_url", null, null, null, null, null, kVar, null, 3054);
        j jVarB = b("concerts/artist", R.id.artist_concert_path_room, new String[0], enumC3570z, rVar, 16);
        j jVar33 = new j(new String[]{"/concerts/{id}"}, null, R.id.concert_details, enumC3570z, null, null, null, null, null, null, rVar, null, 3058);
        j jVar34 = new j(new String[]{"/concerts"}, null, R.id.concert_hub, enumC3570z, null, null, null, null, null, null, rVar, null, 3042);
        j jVar35 = new j(new String[]{"/multi-room/{id}", "/WebObjects/MZStore.woa/wa/viewMultiRoom"}, null, R.id.action_multi_room, enumC3570z2, null, null, null, null, null, null, null, null, 4082);
        j jVar36 = new j(new String[]{"/room/{id}"}, null, R.id.action_compose_path_room, null, null, null, null, null, null, null, new p(), null, 3050);
        j jVarB2 = b(Relationship.ALBUM_RELATIONSHIP_KEY, R.id.action_album_compose, new String[]{"/WebObjects/MZStore.woa/wa/viewAlbum", "/viewAlbum"}, enumC3570z2, sVar, 16);
        final int i10 = 6;
        j jVarB3 = b("artist", R.id.artist_fragment, new String[]{"/WebObjects/MZStore.woa/wa/viewArtist"}, null, new p308oi.r() { // from class: com.apple.android.music.navigation.deeplink.n
            @Override // p308oi.r
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Bundle bundle = (Bundle) obj4;
                kotlin.jvm.internal.l.g((Uri) obj, "<unused var>");
                kotlin.jvm.internal.l.g((Map) obj2, "<unused var>");
                kotlin.jvm.internal.l.g(bundle, "bundle");
                bundle.putInt("intent_key_content_type", i10);
                bundle.putString("adamId", (String) obj3);
                return Unit.f62964a;
            }
        }, 24);
        N9.l.f13354a.getClass();
        j jVar37 = N9.l.f13356c;
        j jVarB4 = b(Relationship.PLAYLIST_RELATIONSHIP_KEY, R.id.action_playlist, new String[0], enumC3570z2, null, 48);
        final int i11 = 11;
        j jVarB5 = b("curator", R.id.curator_label_fragment, new String[]{"/WebObjects/MZStore.woa/wa/viewBrand"}, null, new p308oi.r() { // from class: com.apple.android.music.navigation.deeplink.n
            @Override // p308oi.r
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Bundle bundle = (Bundle) obj4;
                kotlin.jvm.internal.l.g((Uri) obj, "<unused var>");
                kotlin.jvm.internal.l.g((Map) obj2, "<unused var>");
                kotlin.jvm.internal.l.g(bundle, "bundle");
                bundle.putInt("intent_key_content_type", i11);
                bundle.putString("adamId", (String) obj3);
                return Unit.f62964a;
            }
        }, 24);
        final int i12 = 12;
        j jVarB6 = b("apple-curator", R.id.curator_label_fragment, new String[0], null, new p308oi.r() { // from class: com.apple.android.music.navigation.deeplink.n
            @Override // p308oi.r
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Bundle bundle = (Bundle) obj4;
                kotlin.jvm.internal.l.g((Uri) obj, "<unused var>");
                kotlin.jvm.internal.l.g((Map) obj2, "<unused var>");
                kotlin.jvm.internal.l.g(bundle, "bundle");
                bundle.putInt("intent_key_content_type", i12);
                bundle.putString("adamId", (String) obj3);
                return Unit.f62964a;
            }
        }, 24);
        final int i13 = 45;
        j jVarB7 = b(Constants.ScionAnalytics.PARAM_LABEL, R.id.curator_label_fragment, new String[0], null, new p308oi.r() { // from class: com.apple.android.music.navigation.deeplink.n
            @Override // p308oi.r
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Bundle bundle = (Bundle) obj4;
                kotlin.jvm.internal.l.g((Uri) obj, "<unused var>");
                kotlin.jvm.internal.l.g((Map) obj2, "<unused var>");
                kotlin.jvm.internal.l.g(bundle, "bundle");
                bundle.putInt("intent_key_content_type", i13);
                bundle.putString("adamId", (String) obj3);
                return Unit.f62964a;
            }
        }, 24);
        final int i14 = 10;
        f45640c = p042bi.o.t(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVarA, jVarA2, jVarA3, jVar24, jVarA4, jVar25, jVarA5, jVarA6, jVar26, jVar27, jVarA7, jVar28, jVar29, jVar30, jVar31, jVar32, jVarB, jVar33, jVar34, jVar35, jVar36, jVarB2, jVarB3, jVar37, jVarB4, jVarB5, jVarB6, jVarB7, b("activity", R.id.curator_label_fragment, new String[0], null, new p308oi.r() { // from class: com.apple.android.music.navigation.deeplink.n
            @Override // p308oi.r
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Bundle bundle = (Bundle) obj4;
                kotlin.jvm.internal.l.g((Uri) obj, "<unused var>");
                kotlin.jvm.internal.l.g((Map) obj2, "<unused var>");
                kotlin.jvm.internal.l.g(bundle, "bundle");
                bundle.putInt("intent_key_content_type", i14);
                bundle.putString("adamId", (String) obj3);
                return Unit.f62964a;
            }
        }, 24), b("collection", R.id.action_room, new String[]{"/WebObjects/MZStore.woa/wa/viewRoom"}, null, null, 56), b("music-video", R.id.video_detail_fragment, new String[0], null, null, 56), b("music-movie", R.id.shows_fragment, new String[0], null, null, 56), b("show", R.id.shows_fragment, new String[0], null, null, 56), b("episode", R.id.shows_fragment, new String[0], null, null, 56), new j(new String[]{"/station/{id}", "/station/{name}/{id}"}, null, 0, null, "intent_key_play_content_url", null, null, null, null, null, kVar, null, 3054), b(Relationship.GROUPING_RELATIONSHIP_KEY, R.id.action_grouping_fragment, new String[]{"/WebObjects/MZStore.woa/wa/viewGrouping", "/WebObjects/MZStore.woa/wa/viewGenre"}, null, null, 56), new j(new String[]{"/WebObjects/MZStore.woa/wa/viewFeature"}, null, R.id.action_multi_room, null, null, null, null, null, null, null, null, null, 4090), new j(new String[]{"/post/{id}", "/post/{name}/{id}"}, null, 0, null, null, null, null, null, null, ConnectPostDetailPageActivity.class, null, null, 3566), new j(new String[]{"/socialProfile/{id}"}, null, R.id.action_social_profile, null, null, null, null, null, null, null, tVar, null, 3066), new j(new String[]{"/sharing"}, yVar, R.id.social_onboarding_profile_setup, null, null, G.b.m(EnumC3834c.SOCIAL_ENABLED), null, null, null, null, null, null, 4040), new j(new String[]{"/account/settings"}, null, R.id.action_account_settings, null, null, null, null, null, null, null, null, null, 4074), a(new String[]{"/subscription/link"}, EnumC3832a.CIP), new j(new String[]{"/create-playlist"}, yVar, R.id.action_new_playlist, null, null, null, null, null, null, null, new q(), null, 3048));
    }

    public static j a(String[] strArr, EnumC3832a action) {
        kotlin.jvm.internal.l.g(action, "action");
        return new j((String[]) Arrays.copyOf(strArr, strArr.length), y.COMMERCE, R.id.destination_none, null, null, null, null, null, action, null, null, null, 3304);
    }

    public static j b(String str, int i10, String[] strArr, EnumC3570z enumC3570z, p308oi.r rVar, int i11) {
        EnumC3570z enumC3570z2 = (i11 & 8) != 0 ? null : enumC3570z;
        p308oi.r oVar = (i11 & 32) != 0 ? new o() : rVar;
        p178i6.q qVar = new p178i6.q(3);
        qVar.a("/" + str + "/{id}");
        qVar.a("/" + str + "/{name}/{id}");
        qVar.b(strArr);
        ArrayList arrayList = (ArrayList) qVar.f59666a;
        return new j((String[]) arrayList.toArray(new String[arrayList.size()]), null, i10, enumC3570z2, "url", null, null, null, null, null, oVar, null, 3042);
    }
}
