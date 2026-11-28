package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@java.lang.Deprecated
public final class d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.regex.Pattern[] f51244b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.UriMatcher f51245a;

    static {
            java.lang.String r0 = "^/([a-zA-Z][a-zA-Z]/)?(account\\/settings|activity|grouping|album|artist|beats1|category|celebrity-playlists|charts|collaboration|collection|collections|composer|connect|apple-curator|curator|episode|essential|essentials|faq|foryou|genre|genre\\-stations|imix|imixes|learn-more|library\\-mix|mix|music\\-movie|music\\-video|music|mymusic|multi\\-room|new|playlist|post|preorder|promotion|radio|review|reviews|room|show|song|store|station|video|label|personal-mix|subscription\\/link|subscribe\\/family\\/WELCOME|personal-station|concerts\\/artist|concerts|create-playlist)(/|\\\\?|$)(?!.*[?&]app=itunes(&.*|$))"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            java.lang.String r1 = "^/webobjects/mzstore.woa/wa/(storefront|viewtoptenslist|viewtopfifty|viewtop|viewgrouping|viewgenre|viewplaylistspage|viewplaylist|viewactivity|viewbrand|viewroom|viewpost|viewmultiroom|viewalbum|viewmix|storefronts|viewcontentsuserreviews|viewvideo|footersections|librarylink|libraryAdamIdlink|viewfeature|viewartist|viewcollaboration)(.*)"
            r2 = 2
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1, r2)
            java.util.regex.Pattern[] r0 = new java.util.regex.Pattern[]{r0, r1}
            com.apple.android.music.utils.d1.f51244b = r0
            return
    }

    public d1() {
            r8 = this;
            r8.<init>()
            android.content.UriMatcher r0 = new android.content.UriMatcher
            r1 = -1
            r0.<init>(r1)
            r8.f51245a = r0
            java.lang.String r8 = "beats-music-migration"
            r1 = 10
            java.lang.String r2 = "*"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "carrier"
            r1 = 11
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/content/*/subscribe/carrier/double-billing"
            r1 = 60
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/foryou"
            r1 = 15
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/for-you"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/forYou"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/listen-now"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/home"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/search"
            r1 = 61
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/video"
            r1 = 41
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/replay"
            r3 = 73
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "/playlists"
            r3 = 40
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "/charts"
            r4 = 37
            r0.addURI(r2, r8, r4)
            java.lang.String r8 = "/applemusicradio"
            r5 = 19
            r0.addURI(r2, r8, r5)
            java.lang.String r8 = "/newmusic"
            r6 = 16
            r0.addURI(r2, r8, r6)
            java.lang.String r8 = "/browse"
            r7 = 38
            r0.addURI(r2, r8, r7)
            java.lang.String r8 = "/browse-newMusic"
            r0.addURI(r2, r8, r6)
            java.lang.String r8 = "/browse-videos"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/browse-genres"
            r1 = 39
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/browse-curatedPlaylists"
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "/browse-topCharts"
            r0.addURI(r2, r8, r4)
            java.lang.String r8 = "/new"
            r0.addURI(r2, r8, r7)
            java.lang.String r8 = "/connect"
            r1 = 17
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/viewAlbum"
            r1 = 12
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/mymusic"
            r1 = 18
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/library"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/library/album/*"
            r1 = 66
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/library/albums/*"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/v1/me/library/album/*"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/v1/me/library/albums/*"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/library/artist/*"
            r1 = 13
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/library/playlist/*"
            r1 = 59
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/v1/me/library/playlist/*"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/v1/me/library/playlists/*"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/radio"
            r0.addURI(r2, r8, r5)
            java.lang.String r8 = "/radio-beats1"
            r1 = 20
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/radio-allStations"
            r3 = 42
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "/beats1"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/subscribe"
            r1 = 21
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/commerce/subscription/*"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/individual"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/family"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/upsell"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/subscribe/family"
            r1 = 72
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/redeem"
            r1 = 31
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/includes/commerce/authenticate"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/email/prefs/family"
            r3 = 24
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "/family/messages"
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "/WebObjects/MZFinance.woa/wa/returnFromEmailVerify"
            r3 = 25
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "/musicrenew"
            r3 = 30
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "/WebObjects/MZFinance.woa/wa/DirectAction/manageSubscriptions"
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "/WebObjects/MZFinance.woa/wa/editAddress"
            r3 = 50
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "/WebObjects/MZFinance.woa/wa/com.apple.jingle.app.finance.DirectAction/freeProductCodeWizard/"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/WebObjects/MZFinance.woa/wa/freeProductCodeWizard/"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/WebObjects/MZFinance.woa/wa/redeemLandingPage/"
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/accountSummary"
            r1 = 51
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/manageNotifications"
            r1 = 52
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/WebObjects/MZContentLink.woa/wa/link"
            r1 = 36
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/WebObjects/MZStoreElements2.woa/wa/socialProfile"
            r1 = 46
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/WebObjects/MZStoreElements2.woa/wa/followRequests"
            r1 = 48
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/join"
            r1 = 70
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/transfer-music"
            r1 = 71
            r0.addURI(r2, r8, r1)
            java.lang.String r8 = "/profile/*"
            r3 = 49
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "sharing"
            r3 = 47
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "/sonosAuth"
            r3 = 77
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "*/lyrics/*"
            r3 = 54
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "/*/personal-mix/favourites/*"
            r3 = 55
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "/*/personal-mix/favorite"
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "/*/library-mix/*/*"
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "/*/station/me"
            r3 = 57
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "/*/personal-station/*"
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "/*/genre-stations/*"
            r3 = 58
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "/*/multi-room/*"
            r3 = 26
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "/*/room/*"
            r3 = 67
            r0.addURI(r2, r8, r3)
            java.lang.String r8 = "/*/transfer-music"
            r0.addURI(r2, r8, r1)
            return
    }

    public static void a(int r9, java.util.regex.Matcher r10, android.os.Bundle r11) {
            r0 = 12
            r1 = 13
            r2 = 23
            java.lang.String r3 = "collection"
            r4 = 26
            r5 = 28
            r6 = 27
            java.lang.String r7 = "page_code"
            if (r9 == 0) goto L99
            r8 = 1
            if (r9 == r8) goto L17
            goto L265
        L17:
            java.lang.String r9 = r10.group(r8)
            java.lang.String r9 = r9.toLowerCase()
            java.lang.String r10 = "viewmultiroom"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L2b
            r11.putInt(r7, r4)
            return
        L2b:
            java.lang.String r10 = "viewgrouping"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L37
            r11.putInt(r7, r6)
            return
        L37:
            java.lang.String r10 = "viewfeature"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L45
            r9 = 65
            r11.putInt(r7, r9)
            return
        L45:
            java.lang.String r10 = "viewgenre"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L51
            r11.putInt(r7, r6)
            return
        L51:
            boolean r10 = r3.equals(r9)
            if (r10 == 0) goto L5b
            r11.putInt(r7, r5)
            return
        L5b:
            java.lang.String r10 = "viewbrand"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L67
            r11.putInt(r7, r2)
            return
        L67:
            java.lang.String r10 = "viewartist"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L73
            r11.putInt(r7, r1)
            return
        L73:
            java.lang.String r10 = "viewtop"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L81
            r9 = 37
            r11.putInt(r7, r9)
            return
        L81:
            java.lang.String r10 = "viewalbum"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L8d
            r11.putInt(r7, r0)
            return
        L8d:
            java.lang.String r10 = "viewroom"
            boolean r9 = r10.equals(r9)
            if (r9 == 0) goto L265
            r11.putInt(r7, r5)
            return
        L99:
            r9 = 2
            java.lang.String r9 = r10.group(r9)
            java.lang.String r10 = "artist"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto Laa
            r11.putInt(r7, r1)
            return
        Laa:
            java.lang.String r10 = "album"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto Lb6
            r11.putInt(r7, r0)
            return
        Lb6:
            java.lang.String r10 = "song"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto Lc4
            r9 = 63
            r11.putInt(r7, r9)
            return
        Lc4:
            java.lang.String r10 = "playlist"
            boolean r10 = r10.equals(r9)
            r0 = 14
            if (r10 == 0) goto Ld2
            r11.putInt(r7, r0)
            return
        Ld2:
            java.lang.String r10 = "personal-mix"
            boolean r10 = r10.equals(r9)
            r1 = 53
            java.lang.String r8 = "error_code"
            if (r10 == 0) goto Lf4
            Qb.a r9 = Qb.a.f15781a
            r9.getClass()
            boolean r9 = Qb.a.h()
            if (r9 == 0) goto Led
            r11.putInt(r7, r0)
            goto Lf0
        Led:
            r11.putInt(r8, r1)
        Lf0:
            r11.putInt(r7, r0)
            return
        Lf4:
            java.lang.String r10 = "library-mix"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L112
            Qb.a r9 = Qb.a.f15781a
            r9.getClass()
            boolean r9 = Qb.a.h()
            if (r9 == 0) goto L10b
            r11.putInt(r7, r0)
            return
        L10b:
            r11.putInt(r8, r1)
            r11.putInt(r7, r0)
            return
        L112:
            java.lang.String r10 = "post"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L120
            r9 = 22
            r11.putInt(r7, r9)
            return
        L120:
            java.lang.String r10 = "curator"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L12c
            r11.putInt(r7, r2)
            return
        L12c:
            java.lang.String r10 = "apple-curator"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L13a
            r9 = 64
            r11.putInt(r7, r9)
            return
        L13a:
            java.lang.String r10 = "radio"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L148
            r9 = 19
            r11.putInt(r7, r9)
            return
        L148:
            boolean r10 = r3.equals(r9)
            if (r10 == 0) goto L152
            r11.putInt(r7, r5)
            return
        L152:
            java.lang.String r10 = "music-video"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L160
            r9 = 32
            r11.putInt(r7, r9)
            return
        L160:
            java.lang.String r10 = "multi-room"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L16c
            r11.putInt(r7, r4)
            return
        L16c:
            java.lang.String r10 = "room"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L17a
            r9 = 67
            r11.putInt(r7, r9)
            return
        L17a:
            java.lang.String r10 = "genre-stations"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L188
            r9 = 58
            r11.putInt(r7, r9)
            return
        L188:
            java.lang.String r10 = "station"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L196
            r9 = 33
            r11.putInt(r7, r9)
            return
        L196:
            java.lang.String r10 = "personal-station"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L1a4
            r9 = 57
            r11.putInt(r7, r9)
            return
        L1a4:
            java.lang.String r10 = "activity"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L1b2
            r9 = 35
            r11.putInt(r7, r9)
            return
        L1b2:
            java.lang.String r10 = "episode"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L1c0
            r9 = 44
            r11.putInt(r7, r9)
            return
        L1c0:
            java.lang.String r10 = "show"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L1ce
            r9 = 43
            r11.putInt(r7, r9)
            return
        L1ce:
            java.lang.String r10 = "music-movie"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L1dc
            r9 = 45
            r11.putInt(r7, r9)
            return
        L1dc:
            java.lang.String r10 = "socialProfile"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L1ea
            r9 = 46
            r11.putInt(r7, r9)
            return
        L1ea:
            java.lang.String r10 = "label"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L1f8
            r9 = 56
            r11.putInt(r7, r9)
            return
        L1f8:
            java.lang.String r10 = "account/settings"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L206
            r9 = 62
            r11.putInt(r7, r9)
            return
        L206:
            java.lang.String r10 = "subscription/link"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L214
            r9 = 69
            r11.putInt(r7, r9)
            return
        L214:
            java.lang.String r10 = "subscribe/family/WELCOME"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L222
            r9 = 68
            r11.putInt(r7, r9)
            return
        L222:
            java.lang.String r10 = "new"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L230
            r9 = 38
            r11.putInt(r7, r9)
            return
        L230:
            java.lang.String r10 = "grouping"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L23c
            r11.putInt(r7, r6)
            return
        L23c:
            java.lang.String r10 = "concerts"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L24a
            r9 = 74
            r11.putInt(r7, r9)
            return
        L24a:
            java.lang.String r10 = "concerts/artist"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L258
            r9 = 76
            r11.putInt(r7, r9)
            return
        L258:
            java.lang.String r10 = "create-playlist"
            boolean r9 = r10.equals(r9)
            if (r9 == 0) goto L265
            r9 = 75
            r11.putInt(r7, r9)
        L265:
            return
    }

    public final void b(android.net.Uri r10, android.os.Bundle r11) {
            r9 = this;
            java.util.Objects.toString(r10)
            r10.getPath()
            java.util.Set r0 = r10.getQueryParameterNames()
            java.util.Objects.toString(r0)
            android.content.UriMatcher r9 = r9.f51245a
            int r9 = r9.match(r10)
            r0 = -1
            java.lang.String r1 = "id"
            java.lang.String r2 = "i"
            java.lang.String r3 = "url"
            java.lang.String r4 = "content_uri"
            java.lang.String r5 = "page_code"
            java.lang.String r6 = "item_id"
            if (r9 == r0) goto Lba
            r0 = 10
            java.lang.String r7 = "page_type"
            if (r9 == r0) goto L6e
            r0 = 11
            if (r9 == r0) goto L68
            r0 = 54
            if (r9 == r0) goto L31
            goto L73
        L31:
            java.lang.String r9 = "*/lyrics/*"
            r11.putString(r7, r9)
            r9 = 12
            r11.putInt(r5, r9)
            java.lang.String r9 = r10.getLastPathSegment()
            if (r9 == 0) goto L49
            r11.putString(r6, r9)
            java.lang.String r0 = "highlightItemId"
            r11.putString(r0, r9)
        L49:
            java.util.Set r9 = r10.getQueryParameterNames()
            java.lang.String r0 = "ts"
            boolean r9 = r9.contains(r0)
            if (r9 == 0) goto L5e
            java.lang.String r9 = com.apple.android.music.utils.G.w
            java.lang.String r0 = r10.getQueryParameter(r0)
            r11.putString(r9, r0)
        L5e:
            java.lang.String r9 = "metrics_content_uri"
            java.lang.String r10 = r10.toString()
            r11.putString(r9, r10)
            return
        L68:
            java.lang.String r0 = "carrier"
            r11.putString(r7, r0)
            goto L73
        L6e:
            java.lang.String r0 = "beats-music-migration"
            r11.putString(r7, r0)
        L73:
            r11.putInt(r5, r9)
            java.lang.String r0 = r10.toString()
            r11.putString(r4, r0)
            java.lang.String r0 = r10.toString()
            r11.putString(r3, r0)
            java.lang.String r0 = r10.getQueryParameter(r2)
            if (r0 == 0) goto L8e
            r11.putString(r6, r0)
            return
        L8e:
            java.lang.String r0 = r10.getQueryParameter(r1)
            r1 = 49
            if (r9 != r1) goto La2
            r10.getLastPathSegment()
            java.lang.String r9 = "username"
            java.lang.String r1 = r10.getLastPathSegment()
            r11.putString(r9, r1)
        La2:
            if (r0 == 0) goto La7
            r11.putString(r6, r0)
        La7:
            java.lang.String r9 = "actionType"
            java.lang.String r0 = r10.getQueryParameter(r9)
            r11.putString(r9, r0)
            java.lang.String r9 = "moduleType"
            java.lang.String r10 = r10.getQueryParameter(r9)
            r11.putString(r9, r10)
            return
        Lba:
            java.lang.String r9 = r10.getPath()
            r0 = 0
        Lbf:
            java.util.regex.Pattern[] r7 = com.apple.android.music.utils.d1.f51244b
            int r8 = r7.length
            if (r0 >= r8) goto L160
            r7 = r7[r0]
            java.util.regex.Matcher r7 = r7.matcher(r9)
            boolean r8 = r7.find()
            if (r8 == 0) goto L15c
            a(r0, r7, r11)
            r11.getInt(r5)
            java.lang.String r9 = r10.toString()
            r11.putString(r4, r9)
            java.lang.String r9 = r10.getQueryParameter(r2)
            if (r9 != 0) goto Le7
            java.lang.String r9 = r10.getQueryParameter(r1)
        Le7:
            if (r9 != 0) goto Lef
            java.lang.String r9 = "fcId"
            java.lang.String r9 = r10.getQueryParameter(r9)
        Lef:
            if (r9 != 0) goto Lfd
            int r0 = r11.getInt(r5)
            r1 = 63
            if (r0 != r1) goto Lfd
            java.lang.String r9 = r10.getLastPathSegment()
        Lfd:
            if (r9 != 0) goto L10b
            int r0 = r11.getInt(r5)
            r1 = 64
            if (r0 != r1) goto L10b
            java.lang.String r9 = r10.getLastPathSegment()
        L10b:
            int r0 = r11.getInt(r5)
            r1 = 75
            if (r0 != r1) goto L132
            java.lang.String r0 = "intent_start_navigation_tab"
            r1 = 2131364611(0x7f0a0b03, float:1.8349064E38)
            r11.putInt(r0, r1)
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L12b
            com.apple.android.music.utils.w0 r0 = com.apple.android.music.utils.EnumC4181w0.NEW_PLAYLIST
            com.apple.android.music.utils.ExtensionsKt.k(r11, r0)
        L12b:
            java.lang.String r0 = r11.getString(r4)
            r11.putString(r3, r0)
        L132:
            int r0 = r11.getInt(r5)
            r1 = 74
            if (r0 != r1) goto L14a
            java.lang.String r0 = "concerts"
            java.lang.String r1 = r10.getLastPathSegment()
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L14a
            java.lang.String r9 = r10.getLastPathSegment()
        L14a:
            int r0 = r11.getInt(r5)
            r1 = 76
            if (r0 != r1) goto L156
            java.lang.String r9 = r10.getLastPathSegment()
        L156:
            if (r9 == 0) goto L160
            r11.putString(r6, r9)
            return
        L15c:
            int r0 = r0 + 1
            goto Lbf
        L160:
            return
    }
}
