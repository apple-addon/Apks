package com.apple.android.music.navigation.deeplink;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C8990H;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.ComponentCallbacksC9028o;
import bi.C10075n;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.common.EnumC12179z;
import com.apple.android.music.connect.activity.ConnectPostDetailPageActivity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.player.C13635X;
import com.apple.android.music.social.lightidentity.C15221a;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p073D7.C0806l;
import p129G.C1477b;
import p283N9.C3948a;
import p283N9.C3955h;
import p283N9.C3956i;
import p283N9.C3959l;
import p688i6.C19112q;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13416x {

    /* JADX INFO: renamed from: a */
    public static final C13411s f46887a;

    /* JADX INFO: renamed from: b */
    public static final C13412t f46888b;

    /* JADX INFO: renamed from: c */
    public static final List<C13402j> f46889c;

    /* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C19980k implements InterfaceC21233l<Uri, Boolean> {
        @Override // p803oi.InterfaceC21233l
        public final Boolean invoke(Uri uri) {
            Uri p8 = uri;
            C19981l.m26525g(p8, "p0");
            ((C3956i) this.receiver).getClass();
            C13391I.f46834a.getClass();
            return Boolean.valueOf(C19981l.m26521c(C13391I.m16988d(p8), "/join") && p8.getQueryParameter("p") != null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends C19980k implements InterfaceC21237p<Uri, ActivityC9033t, Unit> {
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(Uri uri, ActivityC9033t activityC9033t) {
            Uri p8 = uri;
            ActivityC9033t p10 = activityC9033t;
            C19981l.m26525g(p8, "p0");
            C19981l.m26525g(p10, "p1");
            ((C3956i) this.receiver).getClass();
            if (C13635X.m17273a().m17274b().mo10799k()) {
                p8.toString();
            } else if (!p10.m12337M().m12166Q()) {
                Bundle bundle = new Bundle();
                bundle.putString("intent_key_open_share_play_dialog_path", p8.getQueryParameter("p"));
                bundle.putString("intent_key_open_share_entry_url", p8.toString());
                String simpleName = C15221a.class.getSimpleName();
                ComponentCallbacksC9028o componentCallbacksC9028oM12158E = p10.m12337M().m12158E(simpleName);
                C15221a c15221a = componentCallbacksC9028oM12158E instanceof C15221a ? (C15221a) componentCallbacksC9028oM12158E : null;
                if (c15221a != null) {
                    c15221a.dismissAllowingStateLoss();
                }
                C8990H c8990hM12337M = p10.m12337M();
                c8990hM12337M.getClass();
                C9008a c9008a = new C9008a(c8990hM12337M);
                C15221a c15221a2 = new C15221a();
                c15221a2.setArguments(bundle);
                c9008a.mo12268d(0, c15221a2, simpleName, 1);
                c9008a.m12297h(true);
            }
            return Unit.f64582a;
        }
    }

    static {
        C13403k c13403k = new C13403k();
        C13410r c13410r = new C13410r();
        C13411s c13411s = new C13411s();
        f46887a = c13411s;
        C13412t c13412t = new C13412t();
        f46888b = c13412t;
        C13413u c13413u = new C13413u();
        C0806l c0806l = new C0806l(1);
        EnumC12179z enumC12179z = EnumC12179z.HOME;
        C13402j c13402j = new C13402j(new String[]{"", "/foryou", "/for-you", "/forYou", "/listen-now", "/home"}, null, R.id.action_pop_to_root, enumC12179z, null, null, null, null, null, null, null, null, 4066);
        C13402j c13402j2 = new C13402j(new String[]{"/search"}, null, R.id.action_pop_to_root, EnumC12179z.SEARCH, null, null, null, null, null, null, null, null, 4066);
        EnumC12179z enumC12179z2 = EnumC12179z.NEW;
        C13402j c13402j3 = new C13402j(new String[]{"/browse", "/browse/new-music", "/browse-newMusic", "/new", "/newmusic"}, null, R.id.action_pop_to_root, enumC12179z2, null, null, null, null, null, null, null, null, 4066);
        C13402j c13402j4 = new C13402j(new String[]{"/browse-genres", "/browse/genres"}, null, R.id.action_pop_to_root, enumC12179z2, null, null, null, null, null, null, null, null, 4066);
        C13402j c13402j5 = new C13402j(new String[]{"/playlists", "/browse/curated-playlists", "/browse-curatedPlaylists", "/playlists/friends-mix"}, null, R.id.action_pop_to_root, enumC12179z2, null, null, null, null, null, null, null, null, 4066);
        C13402j c13402j6 = new C13402j(new String[]{"/charts", "/browse/top-charts", "/browse-topCharts", "/browse/top-charts/{type}", "/WebObjects/MZStore.woa/wa/viewTop", "/WebObjects/MZStore.woa/wa/viewTopTensList", "/WebObjects/MZStore.woa/wa/viewTopFifty"}, null, R.id.action_top_chart, null, null, null, null, null, null, null, null, null, 4074);
        C13402j c13402j7 = new C13402j(new String[]{"/video", "/browse/videos", "/browse-videos"}, null, R.id.action_pop_to_root, enumC12179z2, null, null, null, null, null, null, null, null, 4066);
        C13402j c13402j8 = new C13402j(new String[]{"/library", "/mymusic"}, null, R.id.action_pop_to_root, EnumC12179z.LIBRARY, null, null, null, null, null, null, null, null, 4066);
        EnumC12179z enumC12179z3 = EnumC12179z.RADIO;
        C13402j c13402j9 = new C13402j(new String[]{"/radio", "/applemusicradio"}, null, R.id.action_pop_to_root, enumC12179z3, null, null, null, null, null, null, null, null, 4066);
        C13402j c13402j10 = new C13402j(new String[]{"/radio-beats1", "/radio/beats1", "/beats1"}, null, R.id.curator_label_fragment, null, null, null, null, null, null, null, null, c0806l, 2026);
        C13402j c13402j11 = new C13402j(new String[]{"/radio-allStations", "/radio/all-stations"}, null, R.id.action_pop_to_root, enumC12179z3, null, null, null, null, null, null, null, null, 4066);
        C13402j c13402j12 = new C13402j(new String[]{"/replay"}, null, R.id.replay_in_app_fragment, null, null, null, null, C10075n.m14383q0(new String[]{"replay.music.apple.com", "beta-replay.music.apple.com"}), null, null, null, null, 3962);
        C13402j c13402j13 = new C13402j(new String[]{"/replay/{id}"}, null, R.id.replay_in_app_fragment, null, null, null, null, null, null, null, new C13414v(), null, 3066);
        C13402j c13402j14 = new C13402j(new String[]{"/library/album/{id}", "/library/albums/{id}", "/v1/me/library/album/{id}", "/v1/me/library/albums/{id}"}, null, R.id.action_album_compose, null, null, null, null, null, null, null, c13413u, null, 3066);
        C13402j c13402j15 = new C13402j(new String[]{"/library/playlist/{id}", "/v1/me/library/playlist/{id}", "/v1/me/library/playlists/{id}"}, null, R.id.action_playlist, null, null, null, null, null, null, null, c13413u, null, 3066);
        C13402j c13402j16 = new C13402j(new String[]{"/library/artist/{id}"}, null, R.id.library_details_fragment, null, null, null, null, null, null, null, new C13415w(), null, 3066);
        C13402j c13402j17 = new C13402j(new String[]{"/profile/{username}"}, null, R.id.action_social_profile, null, null, null, null, null, null, null, new C13404l(), null, 3066);
        C13402j c13402j18 = new C13402j(new String[]{"/WebObjects/MZStoreElements2.woa/wa/socialProfile"}, null, R.id.action_social_profile, null, null, null, null, null, null, null, c13412t, null, 3066);
        C13402j c13402j19 = new C13402j(new String[]{"/WebObjects/MZStoreElements2.woa/wa/followRequests"}, null, R.id.social_profile_follow_fragment, null, null, null, null, null, null, null, null, null, 4074);
        C13402j c13402j20 = new C13402j(new String[]{"/accountSummary"}, null, R.id.action_account_settings, null, null, null, null, null, null, null, null, null, 4074);
        C13402j c13402j21 = new C13402j(new String[]{"/manageNotifications"}, null, R.id.settings_notifications, null, null, null, null, null, null, null, null, null, 4074);
        C13402j c13402j22 = new C13402j(new String[]{"/connect"}, null, 0, null, null, null, null, null, null, null, null, null, 4094);
        C13402j c13402j23 = new C13402j(new String[]{"/upsell/return"}, null, 0, null, null, null, null, null, null, null, null, null, 4094);
        EnumC13393a enumC13393a = EnumC13393a.Subscribe;
        C13402j c13402jM16994a = m16994a(new String[]{"/subscribe", "/individual", "/subscribe/individual", "/subscribe-individual", "/subscribe/family", "/subscribe-family", "/family", "/upsell", "/subscribe/student", "/subscribe-student", "/subscribe-student/{reason}", "/commerce/subscription/{id}"}, enumC13393a);
        C13402j c13402jM16994a2 = m16994a(new String[]{"/studentSubscriptionOffers", "/student"}, EnumC13393a.StudentSubscriptionOffers);
        C13402j c13402jM16994a3 = m16994a(new String[]{"/redeem", "/includes/commerce/authenticate", "/WebObjects/MZFinance.woa/wa/com.apple.jingle.app.finance.DirectAction/freeProductCodeWizard", "/WebObjects/MZFinance.woa/wa/freeProductCodeWizard", "/WebObjects/MZFinance.woa/wa/redeemLandingPage"}, EnumC13393a.Redeem);
        EnumC13417y enumC13417y = EnumC13417y.APP_ACTIVITY_LEVEL;
        C13402j c13402j24 = new C13402j(new String[]{"/musicrenew", "/WebObjects/MZFinance.woa/wa/DirectAction/manageSubscriptions"}, enumC13417y, R.id.settings_manage_subscription, null, null, null, null, null, null, null, null, null, 4088);
        C13402j c13402jM16994a4 = m16994a(new String[]{"/WebObjects/MZFinance.woa/wa/editAddress", "/content/{type}/subscribe/carrier/double-billing"}, EnumC13393a.EditAddress);
        C13402j c13402j25 = new C13402j(new String[]{"/WebObjects/MZFinance.woa/wa/returnFromEmailVerify"}, null, R.id.action_pop_to_root, enumC12179z, null, null, null, null, null, null, null, null, 4082);
        C13402j c13402jM16994a5 = m16994a(new String[]{"/email/prefs/family", "/family/messages"}, EnumC13393a.FamilyInvite);
        C13402j c13402jM16994a6 = m16994a(new String[]{"/sonosAuth"}, EnumC13393a.SonosAuth);
        C3956i c3956i = C3956i.f13518a;
        C13402j c13402j26 = new C13402j(new String[]{"/join"}, null, R.id.action_pop_to_root, enumC12179z, null, null, new C3948a(new a(1, c3956i, C3956i.class, "isShareplayJoinUri", "isShareplayJoinUri(Landroid/net/Uri;)Z", 0), new b(2, c3956i, C3956i.class, "handleShareplayJoinUri", "handleShareplayJoinUri(Landroid/net/Uri;Landroidx/fragment/app/FragmentActivity;)V", 0)), null, null, null, null, null, 4002);
        C13402j c13402j27 = new C13402j(new String[]{"/transfer-music"}, null, R.id.mli_fragment, null, null, null, null, null, null, null, null, null, 4074);
        C13402j c13402jM16994a7 = m16994a(new String[]{"/carrier"}, enumC13393a);
        C3955h.f13516a.getClass();
        C13402j c13402j28 = C3955h.f13517b;
        EnumC13395c enumC13395c = EnumC13395c.SUBSCRIPTION;
        C13402j c13402j29 = new C13402j(new String[]{"/personal-mix/favourites/{id}", "/personal-mix/favorite/{id}", "/personal-mix/{type}/{id}"}, null, R.id.action_playlist, enumC12179z, null, C1477b.m2539m(enumC13395c), null, null, null, null, null, null, 4050);
        C13402j c13402j30 = new C13402j(new String[]{"/library-mix/{type}/{id}"}, null, R.id.action_playlist, enumC12179z, null, C1477b.m2539m(enumC13395c), null, null, null, null, new C13405m(), null, 3026);
        C13402j c13402j31 = new C13402j(new String[]{"/station/me", "/personal-station/{id}", "/personal-station/{name}/{id}"}, null, 0, null, "intent_key_play_content_url", null, null, null, null, null, c13403k, null, 3054);
        C13402j c13402j32 = new C13402j(new String[]{"/genre-stations/{id}"}, null, 0, null, "intent_key_play_content_url", null, null, null, null, null, c13403k, null, 3054);
        C13402j c13402jM16995b = m16995b("concerts/artist", R.id.artist_concert_path_room, new String[0], enumC12179z, c13410r, 16);
        C13402j c13402j33 = new C13402j(new String[]{"/concerts/{id}"}, null, R.id.concert_details, enumC12179z, null, null, null, null, null, null, c13410r, null, 3058);
        C13402j c13402j34 = new C13402j(new String[]{"/concerts"}, null, R.id.concert_hub, enumC12179z, null, null, null, null, null, null, c13410r, null, 3042);
        C13402j c13402j35 = new C13402j(new String[]{"/multi-room/{id}", "/WebObjects/MZStore.woa/wa/viewMultiRoom"}, null, R.id.action_multi_room, enumC12179z2, null, null, null, null, null, null, null, null, 4082);
        C13402j c13402j36 = new C13402j(new String[]{"/room/{id}"}, null, R.id.action_compose_path_room, null, null, null, null, null, null, null, new C13408p(), null, 3050);
        C13402j c13402jM16995b2 = m16995b(Relationship.ALBUM_RELATIONSHIP_KEY, R.id.action_album_compose, new String[]{"/WebObjects/MZStore.woa/wa/viewAlbum", "/viewAlbum"}, enumC12179z2, c13411s, 16);
        final int i10 = 6;
        C13402j c13402jM16995b3 = m16995b("artist", R.id.artist_fragment, new String[]{"/WebObjects/MZStore.woa/wa/viewArtist"}, null, new InterfaceC21239r() { // from class: com.apple.android.music.navigation.deeplink.n
            @Override // p803oi.InterfaceC21239r
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Bundle bundle = (Bundle) obj4;
                C19981l.m26525g((Uri) obj, "<unused var>");
                C19981l.m26525g((Map) obj2, "<unused var>");
                C19981l.m26525g(bundle, "bundle");
                bundle.putInt("intent_key_content_type", i10);
                bundle.putString("adamId", (String) obj3);
                return Unit.f64582a;
            }
        }, 24);
        C3959l.f13524a.getClass();
        C13402j c13402j37 = C3959l.f13526c;
        C13402j c13402jM16995b4 = m16995b(Relationship.PLAYLIST_RELATIONSHIP_KEY, R.id.action_playlist, new String[0], enumC12179z2, null, 48);
        final int i11 = 11;
        C13402j c13402jM16995b5 = m16995b("curator", R.id.curator_label_fragment, new String[]{"/WebObjects/MZStore.woa/wa/viewBrand"}, null, new InterfaceC21239r() { // from class: com.apple.android.music.navigation.deeplink.n
            @Override // p803oi.InterfaceC21239r
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Bundle bundle = (Bundle) obj4;
                C19981l.m26525g((Uri) obj, "<unused var>");
                C19981l.m26525g((Map) obj2, "<unused var>");
                C19981l.m26525g(bundle, "bundle");
                bundle.putInt("intent_key_content_type", i11);
                bundle.putString("adamId", (String) obj3);
                return Unit.f64582a;
            }
        }, 24);
        final int i12 = 12;
        C13402j c13402jM16995b6 = m16995b("apple-curator", R.id.curator_label_fragment, new String[0], null, new InterfaceC21239r() { // from class: com.apple.android.music.navigation.deeplink.n
            @Override // p803oi.InterfaceC21239r
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Bundle bundle = (Bundle) obj4;
                C19981l.m26525g((Uri) obj, "<unused var>");
                C19981l.m26525g((Map) obj2, "<unused var>");
                C19981l.m26525g(bundle, "bundle");
                bundle.putInt("intent_key_content_type", i12);
                bundle.putString("adamId", (String) obj3);
                return Unit.f64582a;
            }
        }, 24);
        final int i13 = 45;
        C13402j c13402jM16995b7 = m16995b(Constants.ScionAnalytics.PARAM_LABEL, R.id.curator_label_fragment, new String[0], null, new InterfaceC21239r() { // from class: com.apple.android.music.navigation.deeplink.n
            @Override // p803oi.InterfaceC21239r
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Bundle bundle = (Bundle) obj4;
                C19981l.m26525g((Uri) obj, "<unused var>");
                C19981l.m26525g((Map) obj2, "<unused var>");
                C19981l.m26525g(bundle, "bundle");
                bundle.putInt("intent_key_content_type", i13);
                bundle.putString("adamId", (String) obj3);
                return Unit.f64582a;
            }
        }, 24);
        final int i14 = 10;
        f46889c = C10076o.m14390t(c13402j, c13402j2, c13402j3, c13402j4, c13402j5, c13402j6, c13402j7, c13402j8, c13402j9, c13402j10, c13402j11, c13402j12, c13402j13, c13402j14, c13402j15, c13402j16, c13402j17, c13402j18, c13402j19, c13402j20, c13402j21, c13402j22, c13402j23, c13402jM16994a, c13402jM16994a2, c13402jM16994a3, c13402j24, c13402jM16994a4, c13402j25, c13402jM16994a5, c13402jM16994a6, c13402j26, c13402j27, c13402jM16994a7, c13402j28, c13402j29, c13402j30, c13402j31, c13402j32, c13402jM16995b, c13402j33, c13402j34, c13402j35, c13402j36, c13402jM16995b2, c13402jM16995b3, c13402j37, c13402jM16995b4, c13402jM16995b5, c13402jM16995b6, c13402jM16995b7, m16995b("activity", R.id.curator_label_fragment, new String[0], null, new InterfaceC21239r() { // from class: com.apple.android.music.navigation.deeplink.n
            @Override // p803oi.InterfaceC21239r
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Bundle bundle = (Bundle) obj4;
                C19981l.m26525g((Uri) obj, "<unused var>");
                C19981l.m26525g((Map) obj2, "<unused var>");
                C19981l.m26525g(bundle, "bundle");
                bundle.putInt("intent_key_content_type", i14);
                bundle.putString("adamId", (String) obj3);
                return Unit.f64582a;
            }
        }, 24), m16995b("collection", R.id.action_room, new String[]{"/WebObjects/MZStore.woa/wa/viewRoom"}, null, null, 56), m16995b("music-video", R.id.video_detail_fragment, new String[0], null, null, 56), m16995b("music-movie", R.id.shows_fragment, new String[0], null, null, 56), m16995b("show", R.id.shows_fragment, new String[0], null, null, 56), m16995b("episode", R.id.shows_fragment, new String[0], null, null, 56), new C13402j(new String[]{"/station/{id}", "/station/{name}/{id}"}, null, 0, null, "intent_key_play_content_url", null, null, null, null, null, c13403k, null, 3054), m16995b(Relationship.GROUPING_RELATIONSHIP_KEY, R.id.action_grouping_fragment, new String[]{"/WebObjects/MZStore.woa/wa/viewGrouping", "/WebObjects/MZStore.woa/wa/viewGenre"}, null, null, 56), new C13402j(new String[]{"/WebObjects/MZStore.woa/wa/viewFeature"}, null, R.id.action_multi_room, null, null, null, null, null, null, null, null, null, 4090), new C13402j(new String[]{"/post/{id}", "/post/{name}/{id}"}, null, 0, null, null, null, null, null, null, ConnectPostDetailPageActivity.class, null, null, 3566), new C13402j(new String[]{"/socialProfile/{id}"}, null, R.id.action_social_profile, null, null, null, null, null, null, null, c13412t, null, 3066), new C13402j(new String[]{"/sharing"}, enumC13417y, R.id.social_onboarding_profile_setup, null, null, C1477b.m2539m(EnumC13395c.SOCIAL_ENABLED), null, null, null, null, null, null, 4040), new C13402j(new String[]{"/account/settings"}, null, R.id.action_account_settings, null, null, null, null, null, null, null, null, null, 4074), m16994a(new String[]{"/subscription/link"}, EnumC13393a.CIP), new C13402j(new String[]{"/create-playlist"}, enumC13417y, R.id.action_new_playlist, null, null, null, null, null, null, null, new C13409q(), null, 3048));
    }

    /* JADX INFO: renamed from: a */
    public static C13402j m16994a(String[] strArr, EnumC13393a action) {
        C19981l.m26525g(action, "action");
        return new C13402j((String[]) Arrays.copyOf(strArr, strArr.length), EnumC13417y.COMMERCE, R.id.destination_none, null, null, null, null, null, action, null, null, null, 3304);
    }

    /* JADX INFO: renamed from: b */
    public static C13402j m16995b(String str, int i10, String[] strArr, EnumC12179z enumC12179z, InterfaceC21239r interfaceC21239r, int i11) {
        EnumC12179z enumC12179z2 = (i11 & 8) != 0 ? null : enumC12179z;
        InterfaceC21239r c13407o = (i11 & 32) != 0 ? new C13407o() : interfaceC21239r;
        C19112q c19112q = new C19112q(3);
        c19112q.m25320a("/" + str + "/{id}");
        c19112q.m25320a("/" + str + "/{name}/{id}");
        c19112q.m25321b(strArr);
        ArrayList arrayList = (ArrayList) c19112q.f61234a;
        return new C13402j((String[]) arrayList.toArray(new String[arrayList.size()]), null, i10, enumC12179z2, "url", null, null, null, null, null, c13407o, null, 3042);
    }
}
