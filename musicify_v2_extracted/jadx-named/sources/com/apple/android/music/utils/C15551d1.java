package com.apple.android.music.utils;

import android.content.UriMatcher;
import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.google.firebase.messaging.Constants;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p347Qb.C4777a;

/* JADX INFO: renamed from: com.apple.android.music.utils.d1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class C15551d1 {

    /* JADX INFO: renamed from: b */
    public static final Pattern[] f52625b = {Pattern.compile("^/([a-zA-Z][a-zA-Z]/)?(account\\/settings|activity|grouping|album|artist|beats1|category|celebrity-playlists|charts|collaboration|collection|collections|composer|connect|apple-curator|curator|episode|essential|essentials|faq|foryou|genre|genre\\-stations|imix|imixes|learn-more|library\\-mix|mix|music\\-movie|music\\-video|music|mymusic|multi\\-room|new|playlist|post|preorder|promotion|radio|review|reviews|room|show|song|store|station|video|label|personal-mix|subscription\\/link|subscribe\\/family\\/WELCOME|personal-station|concerts\\/artist|concerts|create-playlist)(/|\\\\?|$)(?!.*[?&]app=itunes(&.*|$))"), Pattern.compile("^/webobjects/mzstore.woa/wa/(storefront|viewtoptenslist|viewtopfifty|viewtop|viewgrouping|viewgenre|viewplaylistspage|viewplaylist|viewactivity|viewbrand|viewroom|viewpost|viewmultiroom|viewalbum|viewmix|storefronts|viewcontentsuserreviews|viewvideo|footersections|librarylink|libraryAdamIdlink|viewfeature|viewartist|viewcollaboration)(.*)", 2)};

    /* JADX INFO: renamed from: a */
    public final UriMatcher f52626a;

    public C15551d1() {
        UriMatcher uriMatcher = new UriMatcher(-1);
        this.f52626a = uriMatcher;
        uriMatcher.addURI("*", "beats-music-migration", 10);
        uriMatcher.addURI("*", "carrier", 11);
        uriMatcher.addURI("*", "/content/*/subscribe/carrier/double-billing", 60);
        uriMatcher.addURI("*", "/foryou", 15);
        uriMatcher.addURI("*", "/for-you", 15);
        uriMatcher.addURI("*", "/forYou", 15);
        uriMatcher.addURI("*", "/listen-now", 15);
        uriMatcher.addURI("*", "/home", 15);
        uriMatcher.addURI("*", "/search", 61);
        uriMatcher.addURI("*", "/video", 41);
        uriMatcher.addURI("*", "/replay", 73);
        uriMatcher.addURI("*", "/playlists", 40);
        uriMatcher.addURI("*", "/charts", 37);
        uriMatcher.addURI("*", "/applemusicradio", 19);
        uriMatcher.addURI("*", "/newmusic", 16);
        uriMatcher.addURI("*", "/browse", 38);
        uriMatcher.addURI("*", "/browse-newMusic", 16);
        uriMatcher.addURI("*", "/browse-videos", 41);
        uriMatcher.addURI("*", "/browse-genres", 39);
        uriMatcher.addURI("*", "/browse-curatedPlaylists", 40);
        uriMatcher.addURI("*", "/browse-topCharts", 37);
        uriMatcher.addURI("*", "/new", 38);
        uriMatcher.addURI("*", "/connect", 17);
        uriMatcher.addURI("*", "/viewAlbum", 12);
        uriMatcher.addURI("*", "/mymusic", 18);
        uriMatcher.addURI("*", "/library", 18);
        uriMatcher.addURI("*", "/library/album/*", 66);
        uriMatcher.addURI("*", "/library/albums/*", 66);
        uriMatcher.addURI("*", "/v1/me/library/album/*", 66);
        uriMatcher.addURI("*", "/v1/me/library/albums/*", 66);
        uriMatcher.addURI("*", "/library/artist/*", 13);
        uriMatcher.addURI("*", "/library/playlist/*", 59);
        uriMatcher.addURI("*", "/v1/me/library/playlist/*", 59);
        uriMatcher.addURI("*", "/v1/me/library/playlists/*", 59);
        uriMatcher.addURI("*", "/radio", 19);
        uriMatcher.addURI("*", "/radio-beats1", 20);
        uriMatcher.addURI("*", "/radio-allStations", 42);
        uriMatcher.addURI("*", "/beats1", 20);
        uriMatcher.addURI("*", "/subscribe", 21);
        uriMatcher.addURI("*", "/commerce/subscription/*", 21);
        uriMatcher.addURI("*", "/individual", 21);
        uriMatcher.addURI("*", "/family", 21);
        uriMatcher.addURI("*", "/upsell", 21);
        uriMatcher.addURI("*", "/subscribe/family", 72);
        uriMatcher.addURI("*", "/redeem", 31);
        uriMatcher.addURI("*", "/includes/commerce/authenticate", 31);
        uriMatcher.addURI("*", "/email/prefs/family", 24);
        uriMatcher.addURI("*", "/family/messages", 24);
        uriMatcher.addURI("*", "/WebObjects/MZFinance.woa/wa/returnFromEmailVerify", 25);
        uriMatcher.addURI("*", "/musicrenew", 30);
        uriMatcher.addURI("*", "/WebObjects/MZFinance.woa/wa/DirectAction/manageSubscriptions", 30);
        uriMatcher.addURI("*", "/WebObjects/MZFinance.woa/wa/editAddress", 50);
        uriMatcher.addURI("*", "/WebObjects/MZFinance.woa/wa/com.apple.jingle.app.finance.DirectAction/freeProductCodeWizard/", 31);
        uriMatcher.addURI("*", "/WebObjects/MZFinance.woa/wa/freeProductCodeWizard/", 31);
        uriMatcher.addURI("*", "/WebObjects/MZFinance.woa/wa/redeemLandingPage/", 31);
        uriMatcher.addURI("*", "/accountSummary", 51);
        uriMatcher.addURI("*", "/manageNotifications", 52);
        uriMatcher.addURI("*", "/WebObjects/MZContentLink.woa/wa/link", 36);
        uriMatcher.addURI("*", "/WebObjects/MZStoreElements2.woa/wa/socialProfile", 46);
        uriMatcher.addURI("*", "/WebObjects/MZStoreElements2.woa/wa/followRequests", 48);
        uriMatcher.addURI("*", "/join", 70);
        uriMatcher.addURI("*", "/transfer-music", 71);
        uriMatcher.addURI("*", "/profile/*", 49);
        uriMatcher.addURI("*", "sharing", 47);
        uriMatcher.addURI("*", "/sonosAuth", 77);
        uriMatcher.addURI("*", "*/lyrics/*", 54);
        uriMatcher.addURI("*", "/*/personal-mix/favourites/*", 55);
        uriMatcher.addURI("*", "/*/personal-mix/favorite", 55);
        uriMatcher.addURI("*", "/*/library-mix/*/*", 55);
        uriMatcher.addURI("*", "/*/station/me", 57);
        uriMatcher.addURI("*", "/*/personal-station/*", 57);
        uriMatcher.addURI("*", "/*/genre-stations/*", 58);
        uriMatcher.addURI("*", "/*/multi-room/*", 26);
        uriMatcher.addURI("*", "/*/room/*", 67);
        uriMatcher.addURI("*", "/*/transfer-music", 71);
    }

    /* JADX INFO: renamed from: a */
    public static void m19392a(int i10, Matcher matcher, Bundle bundle) {
        if (i10 != 0) {
            if (i10 != 1) {
                return;
            }
            String lowerCase = matcher.group(1).toLowerCase();
            if ("viewmultiroom".equals(lowerCase)) {
                bundle.putInt("page_code", 26);
                return;
            }
            if ("viewgrouping".equals(lowerCase)) {
                bundle.putInt("page_code", 27);
                return;
            }
            if ("viewfeature".equals(lowerCase)) {
                bundle.putInt("page_code", 65);
                return;
            }
            if ("viewgenre".equals(lowerCase)) {
                bundle.putInt("page_code", 27);
                return;
            }
            if ("collection".equals(lowerCase)) {
                bundle.putInt("page_code", 28);
                return;
            }
            if ("viewbrand".equals(lowerCase)) {
                bundle.putInt("page_code", 23);
                return;
            }
            if ("viewartist".equals(lowerCase)) {
                bundle.putInt("page_code", 13);
                return;
            }
            if ("viewtop".equals(lowerCase)) {
                bundle.putInt("page_code", 37);
                return;
            } else if ("viewalbum".equals(lowerCase)) {
                bundle.putInt("page_code", 12);
                return;
            } else {
                if ("viewroom".equals(lowerCase)) {
                    bundle.putInt("page_code", 28);
                    return;
                }
                return;
            }
        }
        String strGroup = matcher.group(2);
        if ("artist".equals(strGroup)) {
            bundle.putInt("page_code", 13);
            return;
        }
        if (Relationship.ALBUM_RELATIONSHIP_KEY.equals(strGroup)) {
            bundle.putInt("page_code", 12);
            return;
        }
        if (Relationship.SONG_RELATIONSHIP_KEY.equals(strGroup)) {
            bundle.putInt("page_code", 63);
            return;
        }
        if (Relationship.PLAYLIST_RELATIONSHIP_KEY.equals(strGroup)) {
            bundle.putInt("page_code", 14);
            return;
        }
        if ("personal-mix".equals(strGroup)) {
            C4777a.f15977a.getClass();
            if (C4777a.m7054h()) {
                bundle.putInt("page_code", 14);
            } else {
                bundle.putInt("error_code", 53);
            }
            bundle.putInt("page_code", 14);
            return;
        }
        if ("library-mix".equals(strGroup)) {
            C4777a.f15977a.getClass();
            if (C4777a.m7054h()) {
                bundle.putInt("page_code", 14);
                return;
            } else {
                bundle.putInt("error_code", 53);
                bundle.putInt("page_code", 14);
                return;
            }
        }
        if ("post".equals(strGroup)) {
            bundle.putInt("page_code", 22);
            return;
        }
        if ("curator".equals(strGroup)) {
            bundle.putInt("page_code", 23);
            return;
        }
        if ("apple-curator".equals(strGroup)) {
            bundle.putInt("page_code", 64);
            return;
        }
        if ("radio".equals(strGroup)) {
            bundle.putInt("page_code", 19);
            return;
        }
        if ("collection".equals(strGroup)) {
            bundle.putInt("page_code", 28);
            return;
        }
        if ("music-video".equals(strGroup)) {
            bundle.putInt("page_code", 32);
            return;
        }
        if ("multi-room".equals(strGroup)) {
            bundle.putInt("page_code", 26);
            return;
        }
        if (EditorialElement.Relationship.ROOM.equals(strGroup)) {
            bundle.putInt("page_code", 67);
            return;
        }
        if ("genre-stations".equals(strGroup)) {
            bundle.putInt("page_code", 58);
            return;
        }
        if (Relationship.STATION_RELATIONSHIP_KEY.equals(strGroup)) {
            bundle.putInt("page_code", 33);
            return;
        }
        if ("personal-station".equals(strGroup)) {
            bundle.putInt("page_code", 57);
            return;
        }
        if ("activity".equals(strGroup)) {
            bundle.putInt("page_code", 35);
            return;
        }
        if ("episode".equals(strGroup)) {
            bundle.putInt("page_code", 44);
            return;
        }
        if ("show".equals(strGroup)) {
            bundle.putInt("page_code", 43);
            return;
        }
        if ("music-movie".equals(strGroup)) {
            bundle.putInt("page_code", 45);
            return;
        }
        if ("socialProfile".equals(strGroup)) {
            bundle.putInt("page_code", 46);
            return;
        }
        if (Constants.ScionAnalytics.PARAM_LABEL.equals(strGroup)) {
            bundle.putInt("page_code", 56);
            return;
        }
        if ("account/settings".equals(strGroup)) {
            bundle.putInt("page_code", 62);
            return;
        }
        if ("subscription/link".equals(strGroup)) {
            bundle.putInt("page_code", 69);
            return;
        }
        if ("subscribe/family/WELCOME".equals(strGroup)) {
            bundle.putInt("page_code", 68);
            return;
        }
        if ("new".equals(strGroup)) {
            bundle.putInt("page_code", 38);
            return;
        }
        if (Relationship.GROUPING_RELATIONSHIP_KEY.equals(strGroup)) {
            bundle.putInt("page_code", 27);
            return;
        }
        if ("concerts".equals(strGroup)) {
            bundle.putInt("page_code", 74);
        } else if ("concerts/artist".equals(strGroup)) {
            bundle.putInt("page_code", 76);
        } else if ("create-playlist".equals(strGroup)) {
            bundle.putInt("page_code", 75);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m19393b(Uri uri, Bundle bundle) {
        Objects.toString(uri);
        uri.getPath();
        Objects.toString(uri.getQueryParameterNames());
        int iMatch = this.f52626a.match(uri);
        if (iMatch != -1) {
            if (iMatch == 10) {
                bundle.putString("page_type", "beats-music-migration");
            } else if (iMatch == 11) {
                bundle.putString("page_type", "carrier");
            } else if (iMatch == 54) {
                bundle.putString("page_type", "*/lyrics/*");
                bundle.putInt("page_code", 12);
                String lastPathSegment = uri.getLastPathSegment();
                if (lastPathSegment != null) {
                    bundle.putString("item_id", lastPathSegment);
                    bundle.putString("highlightItemId", lastPathSegment);
                }
                if (uri.getQueryParameterNames().contains("ts")) {
                    bundle.putString(C15495G.f52504w, uri.getQueryParameter("ts"));
                }
                bundle.putString("metrics_content_uri", uri.toString());
                return;
            }
            bundle.putInt("page_code", iMatch);
            bundle.putString("content_uri", uri.toString());
            bundle.putString("url", uri.toString());
            String queryParameter = uri.getQueryParameter("i");
            if (queryParameter != null) {
                bundle.putString("item_id", queryParameter);
                return;
            }
            String queryParameter2 = uri.getQueryParameter("id");
            if (iMatch == 49) {
                uri.getLastPathSegment();
                bundle.putString("username", uri.getLastPathSegment());
            }
            if (queryParameter2 != null) {
                bundle.putString("item_id", queryParameter2);
            }
            bundle.putString("actionType", uri.getQueryParameter("actionType"));
            bundle.putString("moduleType", uri.getQueryParameter("moduleType"));
            return;
        }
        String path = uri.getPath();
        int i10 = 0;
        while (true) {
            Pattern[] patternArr = f52625b;
            if (i10 >= patternArr.length) {
                return;
            }
            Matcher matcher = patternArr[i10].matcher(path);
            if (matcher.find()) {
                m19392a(i10, matcher, bundle);
                bundle.getInt("page_code");
                bundle.putString("content_uri", uri.toString());
                String queryParameter3 = uri.getQueryParameter("i");
                if (queryParameter3 == null) {
                    queryParameter3 = uri.getQueryParameter("id");
                }
                if (queryParameter3 == null) {
                    queryParameter3 = uri.getQueryParameter("fcId");
                }
                if (queryParameter3 == null && bundle.getInt("page_code") == 63) {
                    queryParameter3 = uri.getLastPathSegment();
                }
                if (queryParameter3 == null && bundle.getInt("page_code") == 64) {
                    queryParameter3 = uri.getLastPathSegment();
                }
                if (bundle.getInt("page_code") == 75) {
                    bundle.putInt("intent_start_navigation_tab", R.id.top_level_library_page);
                    C4777a.f15977a.getClass();
                    if (C4777a.m7054h()) {
                        ExtensionsKt.m19305k(bundle, EnumC15594w0.NEW_PLAYLIST);
                    }
                    bundle.putString("url", bundle.getString("content_uri"));
                }
                if (bundle.getInt("page_code") == 74 && !"concerts".equals(uri.getLastPathSegment())) {
                    queryParameter3 = uri.getLastPathSegment();
                }
                if (bundle.getInt("page_code") == 76) {
                    queryParameter3 = uri.getLastPathSegment();
                }
                if (queryParameter3 != null) {
                    bundle.putString("item_id", queryParameter3);
                    return;
                }
                return;
            }
            i10++;
        }
    }
}
