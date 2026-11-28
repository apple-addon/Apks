package com.apple.android.music.navigation.deeplink;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.navigation.deeplink.s f45638a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.apple.android.music.navigation.deeplink.t f45639b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.List<com.apple.android.music.navigation.deeplink.j> f45640c = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.l<android.net.Uri, java.lang.Boolean> {
        @Override // p308oi.l
        public final java.lang.Boolean invoke(android.net.Uri r2) {
                r1 = this;
                android.net.Uri r2 = (android.net.Uri) r2
                java.lang.String r0 = "p0"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.Object r1 = r1.receiver
                N9.i r1 = (N9.i) r1
                r1.getClass()
                com.apple.android.music.navigation.deeplink.I r1 = com.apple.android.music.navigation.deeplink.I.f45586a
                r1.getClass()
                java.lang.String r1 = com.apple.android.music.navigation.deeplink.I.d(r2)
                java.lang.String r0 = "/join"
                boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
                if (r1 == 0) goto L29
                java.lang.String r1 = "p"
                java.lang.String r1 = r2.getQueryParameter(r1)
                if (r1 == 0) goto L29
                r1 = 1
                goto L2a
            L29:
                r1 = 0
            L2a:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends kotlin.jvm.internal.C5267k implements p308oi.p<android.net.Uri, androidx.fragment.app.ActivityC2871t, kotlin.Unit> {
        @Override // p308oi.p
        public final kotlin.Unit invoke(android.net.Uri r3, androidx.fragment.app.ActivityC2871t r4) {
                r2 = this;
                android.net.Uri r3 = (android.net.Uri) r3
                androidx.fragment.app.t r4 = (androidx.fragment.app.ActivityC2871t) r4
                java.lang.String r0 = "p0"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "p1"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.Object r2 = r2.receiver
                N9.i r2 = (N9.i) r2
                r2.getClass()
                com.apple.android.music.player.X r2 = com.apple.android.music.player.X.a()
                Z9.a r2 = r2.b()
                boolean r2 = r2.k()
                if (r2 == 0) goto L27
                r3.toString()
                goto L82
            L27:
                androidx.fragment.app.H r2 = r4.M()
                boolean r2 = r2.Q()
                if (r2 == 0) goto L32
                goto L82
            L32:
                android.os.Bundle r2 = new android.os.Bundle
                r2.<init>()
                java.lang.String r0 = "p"
                java.lang.String r0 = r3.getQueryParameter(r0)
                java.lang.String r1 = "intent_key_open_share_play_dialog_path"
                r2.putString(r1, r0)
                java.lang.String r0 = "intent_key_open_share_entry_url"
                java.lang.String r3 = r3.toString()
                r2.putString(r0, r3)
                java.lang.Class<com.apple.android.music.social.lightidentity.a> r3 = com.apple.android.music.social.lightidentity.a.class
                java.lang.String r3 = r3.getSimpleName()
                androidx.fragment.app.H r0 = r4.M()
                androidx.fragment.app.o r0 = r0.E(r3)
                boolean r1 = r0 instanceof com.apple.android.music.social.lightidentity.a
                if (r1 == 0) goto L60
                com.apple.android.music.social.lightidentity.a r0 = (com.apple.android.music.social.lightidentity.a) r0
                goto L61
            L60:
                r0 = 0
            L61:
                if (r0 == 0) goto L66
                r0.dismissAllowingStateLoss()
            L66:
                androidx.fragment.app.H r4 = r4.M()
                r4.getClass()
                androidx.fragment.app.a r0 = new androidx.fragment.app.a
                r0.<init>(r4)
                com.apple.android.music.social.lightidentity.a r4 = new com.apple.android.music.social.lightidentity.a
                r4.<init>()
                r4.setArguments(r2)
                r2 = 0
                r1 = 1
                r0.d(r2, r4, r3, r1)
                r0.h(r1)
            L82:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    static {
            com.apple.android.music.navigation.deeplink.k r11 = new com.apple.android.music.navigation.deeplink.k
            r11.<init>()
            com.apple.android.music.navigation.deeplink.r r23 = new com.apple.android.music.navigation.deeplink.r
            r23.<init>()
            com.apple.android.music.navigation.deeplink.s r26 = new com.apple.android.music.navigation.deeplink.s
            r26.<init>()
            com.apple.android.music.navigation.deeplink.x.f45638a = r26
            com.apple.android.music.navigation.deeplink.t r38 = new com.apple.android.music.navigation.deeplink.t
            r38.<init>()
            com.apple.android.music.navigation.deeplink.x.f45639b = r38
            com.apple.android.music.navigation.deeplink.u r50 = new com.apple.android.music.navigation.deeplink.u
            r50.<init>()
            D7.l r0 = new D7.l
            r1 = 1
            r0.<init>(r1)
            com.apple.android.music.navigation.deeplink.j r51 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r3 = "/for-you"
            java.lang.String r4 = "/forYou"
            java.lang.String r1 = ""
            java.lang.String r2 = "/foryou"
            java.lang.String r5 = "/listen-now"
            java.lang.String r6 = "/home"
            java.lang.String[] r52 = new java.lang.String[]{r1, r2, r3, r4, r5, r6}
            com.apple.android.music.common.z r57 = com.apple.android.music.common.EnumC3570z.HOME
            r62 = 0
            r63 = 0
            r64 = 4066(0xfe2, float:5.698E-42)
            r53 = 0
            r54 = 2131361928(0x7f0a0088, float:1.8343622E38)
            r56 = 0
            r16 = r57
            r57 = 0
            r58 = 0
            r59 = 0
            r60 = 0
            r61 = 0
            r55 = r16
            r51.<init>(r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64)
            r67 = r51
            com.apple.android.music.navigation.deeplink.j r51 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r1 = "/search"
            java.lang.String[] r52 = new java.lang.String[]{r1}
            com.apple.android.music.common.z r55 = com.apple.android.music.common.EnumC3570z.SEARCH
            r51.<init>(r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64)
            r68 = r51
            com.apple.android.music.navigation.deeplink.j r51 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r1 = "/browse/new-music"
            java.lang.String r2 = "/browse-newMusic"
            java.lang.String r3 = "/browse"
            java.lang.String r4 = "/new"
            java.lang.String r5 = "/newmusic"
            java.lang.String[] r52 = new java.lang.String[]{r3, r1, r2, r4, r5}
            com.apple.android.music.common.z r57 = com.apple.android.music.common.EnumC3570z.NEW
            r3 = r57
            r57 = 0
            r55 = r3
            r51.<init>(r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64)
            r69 = r51
            r57 = r55
            com.apple.android.music.navigation.deeplink.j r53 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r1 = "/browse-genres"
            java.lang.String r2 = "/browse/genres"
            java.lang.String[] r54 = new java.lang.String[]{r1, r2}
            r64 = 0
            r65 = 0
            r66 = 4066(0xfe2, float:5.698E-42)
            r55 = 0
            r56 = 2131361928(0x7f0a0088, float:1.8343622E38)
            r53.<init>(r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66)
            r70 = r53
            com.apple.android.music.navigation.deeplink.j r53 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r1 = "/playlists"
            java.lang.String r2 = "/browse/curated-playlists"
            java.lang.String r3 = "/browse-curatedPlaylists"
            java.lang.String r4 = "/playlists/friends-mix"
            java.lang.String[] r54 = new java.lang.String[]{r1, r2, r3, r4}
            r53.<init>(r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66)
            r71 = r53
            com.apple.android.music.navigation.deeplink.j r72 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r4 = "/browse/top-charts/{type}"
            java.lang.String r5 = "/WebObjects/MZStore.woa/wa/viewTop"
            java.lang.String r1 = "/charts"
            java.lang.String r2 = "/browse/top-charts"
            java.lang.String r3 = "/browse-topCharts"
            java.lang.String r6 = "/WebObjects/MZStore.woa/wa/viewTopTensList"
            java.lang.String r7 = "/WebObjects/MZStore.woa/wa/viewTopFifty"
            java.lang.String[] r73 = new java.lang.String[]{r1, r2, r3, r4, r5, r6, r7}
            r83 = 0
            r84 = 0
            r85 = 4074(0xfea, float:5.709E-42)
            r74 = 0
            r75 = 2131361947(0x7f0a009b, float:1.834366E38)
            r76 = 0
            r77 = 0
            r78 = 0
            r79 = 0
            r80 = 0
            r81 = 0
            r82 = 0
            r72.<init>(r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85)
            com.apple.android.music.navigation.deeplink.j r53 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r1 = "/browse-videos"
            java.lang.String r2 = "/video"
            java.lang.String r3 = "/browse/videos"
            java.lang.String[] r54 = new java.lang.String[]{r2, r3, r1}
            r53.<init>(r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66)
            r74 = r53
            r73 = r57
            com.apple.android.music.navigation.deeplink.j r51 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r1 = "/library"
            java.lang.String r2 = "/mymusic"
            java.lang.String[] r52 = new java.lang.String[]{r1, r2}
            com.apple.android.music.common.z r55 = com.apple.android.music.common.EnumC3570z.LIBRARY
            r64 = 4066(0xfe2, float:5.698E-42)
            r53 = 0
            r54 = 2131361928(0x7f0a0088, float:1.8343622E38)
            r56 = 0
            r57 = 0
            r51.<init>(r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64)
            r75 = r51
            com.apple.android.music.navigation.deeplink.j r51 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r1 = "/radio"
            java.lang.String r2 = "/applemusicradio"
            java.lang.String[] r52 = new java.lang.String[]{r1, r2}
            com.apple.android.music.common.z r55 = com.apple.android.music.common.EnumC3570z.RADIO
            r51.<init>(r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64)
            r76 = r51
            r1 = r55
            com.apple.android.music.navigation.deeplink.j r51 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r2 = "/beats1"
            java.lang.String r3 = "/radio-beats1"
            java.lang.String r4 = "/radio/beats1"
            java.lang.String[] r52 = new java.lang.String[]{r3, r4, r2}
            r64 = 2026(0x7ea, float:2.839E-42)
            r54 = 2131362508(0x7f0a02cc, float:1.8344799E38)
            r55 = 0
            r63 = r0
            r51.<init>(r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64)
            r77 = r51
            com.apple.android.music.navigation.deeplink.j r53 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/radio-allStations"
            java.lang.String r2 = "/radio/all-stations"
            java.lang.String[] r54 = new java.lang.String[]{r0, r2}
            r64 = 0
            r56 = 2131361928(0x7f0a0088, float:1.8343622E38)
            r63 = 0
            r57 = r1
            r53.<init>(r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66)
            r78 = r53
            com.apple.android.music.navigation.deeplink.j r51 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/replay"
            java.lang.String[] r52 = new java.lang.String[]{r0}
            java.lang.String r0 = "replay.music.apple.com"
            java.lang.String r1 = "beta-replay.music.apple.com"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.util.Set r59 = p042bi.n.q0(r0)
            r62 = 0
            r63 = 0
            r53 = 0
            r54 = 2131364160(0x7f0a0940, float:1.834815E38)
            r55 = 0
            r56 = 0
            r57 = 0
            r58 = 0
            r60 = 0
            r61 = 0
            r64 = 3962(0xf7a, float:5.552E-42)
            r51.<init>(r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64)
            r79 = r51
            com.apple.android.music.navigation.deeplink.j r51 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/replay/{id}"
            java.lang.String[] r52 = new java.lang.String[]{r0}
            com.apple.android.music.navigation.deeplink.v r62 = new com.apple.android.music.navigation.deeplink.v
            r62.<init>()
            r61 = 0
            r63 = 0
            r53 = 0
            r54 = 2131364160(0x7f0a0940, float:1.834815E38)
            r55 = 0
            r56 = 0
            r57 = 0
            r58 = 0
            r59 = 0
            r60 = 0
            r64 = 3066(0xbfa, float:4.296E-42)
            r51.<init>(r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64)
            r80 = r51
            com.apple.android.music.navigation.deeplink.j r64 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/library/album/{id}"
            java.lang.String r1 = "/library/albums/{id}"
            java.lang.String r2 = "/v1/me/library/album/{id}"
            java.lang.String r3 = "/v1/me/library/albums/{id}"
            java.lang.String[] r40 = new java.lang.String[]{r0, r1, r2, r3}
            r49 = 0
            r51 = 0
            r41 = 0
            r42 = 2131361880(0x7f0a0058, float:1.8343525E38)
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r52 = 3066(0xbfa, float:4.296E-42)
            r39 = r64
            r39.<init>(r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52)
            r81 = r39
            com.apple.android.music.navigation.deeplink.j r65 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/v1/me/library/playlists/{id}"
            java.lang.String r1 = "/library/playlist/{id}"
            java.lang.String r2 = "/v1/me/library/playlist/{id}"
            java.lang.String[] r40 = new java.lang.String[]{r1, r2, r0}
            r42 = 2131361925(0x7f0a0085, float:1.8343616E38)
            r39 = r65
            r39.<init>(r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52)
            r41 = r39
            com.apple.android.music.navigation.deeplink.j r66 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/library/artist/{id}"
            java.lang.String[] r43 = new java.lang.String[]{r0}
            com.apple.android.music.navigation.deeplink.w r53 = new com.apple.android.music.navigation.deeplink.w
            r53.<init>()
            r52 = 0
            r54 = 0
            r44 = 0
            r45 = 2131363528(0x7f0a06c8, float:1.8346867E38)
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r55 = 3066(0xbfa, float:4.296E-42)
            r42 = r66
            r42.<init>(r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55)
            com.apple.android.music.navigation.deeplink.j r43 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/profile/{username}"
            java.lang.String[] r44 = new java.lang.String[]{r0}
            com.apple.android.music.navigation.deeplink.l r54 = new com.apple.android.music.navigation.deeplink.l
            r54.<init>()
            r53 = 0
            r55 = 0
            r56 = 3066(0xbfa, float:4.296E-42)
            r45 = 0
            r46 = 2131361942(0x7f0a0096, float:1.834365E38)
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r43.<init>(r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56)
            com.apple.android.music.navigation.deeplink.j r27 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/WebObjects/MZStoreElements2.woa/wa/socialProfile"
            java.lang.String[] r28 = new java.lang.String[]{r0}
            r37 = 0
            r39 = 0
            r40 = 3066(0xbfa, float:4.296E-42)
            r29 = 0
            r30 = 2131361942(0x7f0a0096, float:1.834365E38)
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r27.<init>(r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40)
            r51 = r68
            r68 = r27
            com.apple.android.music.navigation.deeplink.j r52 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/WebObjects/MZStoreElements2.woa/wa/followRequests"
            java.lang.String[] r53 = new java.lang.String[]{r0}
            r63 = 0
            r64 = 0
            r65 = 4074(0xfea, float:5.709E-42)
            r54 = 0
            r55 = 2131364369(0x7f0a0a11, float:1.8348573E38)
            r56 = 0
            r57 = 0
            r58 = 0
            r59 = 0
            r60 = 0
            r61 = 0
            r62 = 0
            r52.<init>(r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65)
            com.apple.android.music.navigation.deeplink.j r53 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/accountSummary"
            java.lang.String[] r54 = new java.lang.String[]{r0}
            r65 = 0
            r66 = 4074(0xfea, float:5.709E-42)
            r55 = 0
            r56 = 2131361878(0x7f0a0056, float:1.834352E38)
            r53.<init>(r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66)
            r44 = r53
            com.apple.android.music.navigation.deeplink.j r53 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/manageNotifications"
            java.lang.String[] r54 = new java.lang.String[]{r0}
            r56 = 2131364290(0x7f0a09c2, float:1.8348413E38)
            r53.<init>(r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66)
            r45 = r53
            com.apple.android.music.navigation.deeplink.j r53 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/connect"
            java.lang.String[] r54 = new java.lang.String[]{r0}
            r66 = 4094(0xffe, float:5.737E-42)
            r56 = 0
            r53.<init>(r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66)
            r46 = r53
            com.apple.android.music.navigation.deeplink.j r53 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/upsell/return"
            java.lang.String[] r54 = new java.lang.String[]{r0}
            r53.<init>(r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66)
            r47 = r53
            java.lang.String r61 = "/subscribe/student"
            java.lang.String r62 = "/subscribe-student"
            java.lang.String r53 = "/subscribe"
            java.lang.String r54 = "/individual"
            java.lang.String r55 = "/subscribe/individual"
            java.lang.String r56 = "/subscribe-individual"
            java.lang.String r57 = "/subscribe/family"
            java.lang.String r58 = "/subscribe-family"
            java.lang.String r59 = "/family"
            java.lang.String r60 = "/upsell"
            java.lang.String r63 = "/subscribe-student/{reason}"
            java.lang.String r64 = "/commerce/subscription/{id}"
            java.lang.String[] r0 = new java.lang.String[]{r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64}
            com.apple.android.music.navigation.deeplink.a r1 = com.apple.android.music.navigation.deeplink.EnumC3832a.Subscribe
            com.apple.android.music.navigation.deeplink.j r48 = a(r0, r1)
            java.lang.String r0 = "/studentSubscriptionOffers"
            java.lang.String r2 = "/student"
            java.lang.String[] r0 = new java.lang.String[]{r0, r2}
            com.apple.android.music.navigation.deeplink.a r2 = com.apple.android.music.navigation.deeplink.EnumC3832a.StudentSubscriptionOffers
            com.apple.android.music.navigation.deeplink.j r49 = a(r0, r2)
            java.lang.String r0 = "/includes/commerce/authenticate"
            java.lang.String r2 = "/WebObjects/MZFinance.woa/wa/com.apple.jingle.app.finance.DirectAction/freeProductCodeWizard"
            java.lang.String r3 = "/redeem"
            java.lang.String r4 = "/WebObjects/MZFinance.woa/wa/freeProductCodeWizard"
            java.lang.String r5 = "/WebObjects/MZFinance.woa/wa/redeemLandingPage"
            java.lang.String[] r0 = new java.lang.String[]{r3, r0, r2, r4, r5}
            com.apple.android.music.navigation.deeplink.a r2 = com.apple.android.music.navigation.deeplink.EnumC3832a.Redeem
            com.apple.android.music.navigation.deeplink.j r50 = a(r0, r2)
            java.lang.String r0 = "/musicrenew"
            java.lang.String r2 = "/WebObjects/MZFinance.woa/wa/DirectAction/manageSubscriptions"
            java.lang.String[] r54 = new java.lang.String[]{r0, r2}
            com.apple.android.music.navigation.deeplink.y r84 = com.apple.android.music.navigation.deeplink.y.APP_ACTIVITY_LEVEL
            com.apple.android.music.navigation.deeplink.j r53 = new com.apple.android.music.navigation.deeplink.j
            r64 = 0
            r66 = 4088(0xff8, float:5.729E-42)
            r56 = 2131364288(0x7f0a09c0, float:1.8348409E38)
            r57 = 0
            r58 = 0
            r59 = 0
            r60 = 0
            r61 = 0
            r62 = 0
            r63 = 0
            r55 = r84
            r53.<init>(r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66)
            r96 = r77
            r77 = r53
            java.lang.String r0 = "/WebObjects/MZFinance.woa/wa/editAddress"
            java.lang.String r2 = "/content/{type}/subscribe/carrier/double-billing"
            java.lang.String[] r0 = new java.lang.String[]{r0, r2}
            com.apple.android.music.navigation.deeplink.a r2 = com.apple.android.music.navigation.deeplink.EnumC3832a.EditAddress
            com.apple.android.music.navigation.deeplink.j r97 = a(r0, r2)
            com.apple.android.music.navigation.deeplink.j r53 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/WebObjects/MZFinance.woa/wa/returnFromEmailVerify"
            java.lang.String[] r54 = new java.lang.String[]{r0}
            r66 = 4082(0xff2, float:5.72E-42)
            r55 = 0
            r56 = 2131361928(0x7f0a0088, float:1.8343622E38)
            r57 = r16
            r53.<init>(r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66)
            r98 = r79
            r79 = r53
            java.lang.String r0 = "/email/prefs/family"
            java.lang.String r2 = "/family/messages"
            java.lang.String[] r0 = new java.lang.String[]{r0, r2}
            com.apple.android.music.navigation.deeplink.a r2 = com.apple.android.music.navigation.deeplink.EnumC3832a.FamilyInvite
            com.apple.android.music.navigation.deeplink.j r99 = a(r0, r2)
            java.lang.String r0 = "/sonosAuth"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            com.apple.android.music.navigation.deeplink.a r2 = com.apple.android.music.navigation.deeplink.EnumC3832a.SonosAuth
            com.apple.android.music.navigation.deeplink.j r100 = a(r0, r2)
            com.apple.android.music.navigation.deeplink.j r82 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/join"
            java.lang.String[] r54 = new java.lang.String[]{r0}
            com.apple.android.music.navigation.deeplink.x$a r2 = new com.apple.android.music.navigation.deeplink.x$a
            N9.i r4 = N9.i.f13348a
            java.lang.String r7 = "isShareplayJoinUri(Landroid/net/Uri;)Z"
            r8 = 0
            r3 = 1
            java.lang.Class<N9.i> r5 = N9.i.class
            java.lang.String r6 = "isShareplayJoinUri"
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.apple.android.music.navigation.deeplink.x$b r3 = new com.apple.android.music.navigation.deeplink.x$b
            java.lang.String r8 = "handleShareplayJoinUri(Landroid/net/Uri;Landroidx/fragment/app/FragmentActivity;)V"
            r9 = 0
            r5 = r4
            r4 = 2
            java.lang.Class<N9.i> r6 = N9.i.class
            java.lang.String r7 = "handleShareplayJoinUri"
            r3.<init>(r4, r5, r6, r7, r8, r9)
            N9.a r0 = new N9.a
            r0.<init>(r2, r3)
            r64 = 0
            r65 = 0
            r55 = 0
            r56 = 2131361928(0x7f0a0088, float:1.8343622E38)
            r58 = 0
            r59 = 0
            r61 = 0
            r62 = 0
            r63 = 0
            r66 = 4002(0xfa2, float:5.608E-42)
            r60 = r0
            r57 = r16
            r53 = r82
            r53.<init>(r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66)
            r101 = r53
            com.apple.android.music.navigation.deeplink.j r83 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/transfer-music"
            java.lang.String[] r54 = new java.lang.String[]{r0}
            r56 = 2131363740(0x7f0a079c, float:1.8347297E38)
            r57 = 0
            r60 = 0
            r66 = 4074(0xfea, float:5.709E-42)
            r53 = r83
            r53.<init>(r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66)
            r102 = r53
            java.lang.String r0 = "/carrier"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            com.apple.android.music.navigation.deeplink.j r103 = a(r0, r1)
            N9.h r0 = N9.h.f13346a
            r0.getClass()
            com.apple.android.music.navigation.deeplink.j r104 = N9.h.f13347b
            com.apple.android.music.navigation.deeplink.j r53 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/personal-mix/{type}/{id}"
            java.lang.String r1 = "/personal-mix/favourites/{id}"
            java.lang.String r2 = "/personal-mix/favorite/{id}"
            java.lang.String[] r54 = new java.lang.String[]{r1, r2, r0}
            com.apple.android.music.navigation.deeplink.c r0 = com.apple.android.music.navigation.deeplink.EnumC3834c.SUBSCRIPTION
            java.util.Set r59 = G.b.m(r0)
            r64 = 0
            r65 = 0
            r55 = 0
            r56 = 2131361925(0x7f0a0085, float:1.8343616E38)
            r58 = 0
            r60 = 0
            r61 = 0
            r62 = 0
            r63 = 0
            r66 = 4050(0xfd2, float:5.675E-42)
            r57 = r16
            r53.<init>(r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66)
            r105 = r53
            com.apple.android.music.navigation.deeplink.j r53 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r1 = "/library-mix/{type}/{id}"
            java.lang.String[] r54 = new java.lang.String[]{r1}
            java.util.Set r59 = G.b.m(r0)
            com.apple.android.music.navigation.deeplink.m r64 = new com.apple.android.music.navigation.deeplink.m
            r64.<init>()
            r63 = 0
            r65 = 0
            r66 = 3026(0xbd2, float:4.24E-42)
            r55 = 0
            r56 = 2131361925(0x7f0a0085, float:1.8343616E38)
            r58 = 0
            r60 = 0
            r61 = 0
            r62 = 0
            r57 = r16
            r53.<init>(r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66)
            r106 = r53
            com.apple.android.music.navigation.deeplink.j r0 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r1 = "/personal-station/{name}/{id}"
            java.lang.String r2 = "/station/me"
            java.lang.String r3 = "/personal-station/{id}"
            java.lang.String[] r1 = new java.lang.String[]{r2, r3, r1}
            r12 = 0
            java.lang.String r5 = "intent_key_play_content_url"
            r13 = 3054(0xbee, float:4.28E-42)
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r107 = r0
            com.apple.android.music.navigation.deeplink.j r0 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r1 = "/genre-stations/{id}"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            java.lang.String r5 = "intent_key_play_content_url"
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r108 = r0
            r0 = 0
            java.lang.String[] r2 = new java.lang.String[r0]
            r1 = 2131362055(0x7f0a0107, float:1.834388E38)
            java.lang.String r0 = "concerts/artist"
            r5 = 16
            r3 = r16
            r4 = r23
            com.apple.android.music.navigation.deeplink.j r109 = b(r0, r1, r2, r3, r4, r5)
            com.apple.android.music.navigation.deeplink.j r91 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/concerts/{id}"
            java.lang.String[] r13 = new java.lang.String[]{r0}
            r22 = 0
            r24 = 0
            r25 = 3058(0xbf2, float:4.285E-42)
            r14 = 0
            r15 = 2131362457(0x7f0a0299, float:1.8344695E38)
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r12 = r91
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r110 = r12
            com.apple.android.music.navigation.deeplink.j r12 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/concerts"
            java.lang.String[] r13 = new java.lang.String[]{r0}
            r25 = 3042(0xbe2, float:4.263E-42)
            r15 = 2131362458(0x7f0a029a, float:1.8344697E38)
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r14 = r12
            com.apple.android.music.navigation.deeplink.j r53 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/multi-room/{id}"
            java.lang.String r1 = "/WebObjects/MZStore.woa/wa/viewMultiRoom"
            java.lang.String[] r54 = new java.lang.String[]{r0, r1}
            r64 = 0
            r66 = 4082(0xff2, float:5.72E-42)
            r56 = 2131361918(0x7f0a007e, float:1.8343602E38)
            r59 = 0
            r57 = r73
            r53.<init>(r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66)
            com.apple.android.music.navigation.deeplink.j r94 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r0 = "/room/{id}"
            java.lang.String[] r112 = new java.lang.String[]{r0}
            com.apple.android.music.navigation.deeplink.p r122 = new com.apple.android.music.navigation.deeplink.p
            r122.<init>()
            r121 = 0
            r123 = 0
            r113 = 0
            r114 = 2131361892(0x7f0a0064, float:1.834355E38)
            r115 = 0
            r116 = 0
            r117 = 0
            r118 = 0
            r119 = 0
            r120 = 0
            r124 = 3050(0xbea, float:4.274E-42)
            r111 = r94
            r111.<init>(r112, r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124)
            java.lang.String r0 = "/WebObjects/MZStore.woa/wa/viewAlbum"
            java.lang.String r1 = "/viewAlbum"
            java.lang.String[] r2 = new java.lang.String[]{r0, r1}
            java.lang.String r0 = "album"
            r1 = 2131361880(0x7f0a0058, float:1.8343525E38)
            r5 = 16
            r4 = r26
            r3 = r57
            com.apple.android.music.navigation.deeplink.j r15 = b(r0, r1, r2, r3, r4, r5)
            java.lang.String r0 = "/WebObjects/MZStore.woa/wa/viewArtist"
            java.lang.String[] r3 = new java.lang.String[]{r0}
            com.apple.android.music.navigation.deeplink.n r5 = new com.apple.android.music.navigation.deeplink.n
            r0 = 6
            r5.<init>(r0)
            r2 = 2131362056(0x7f0a0108, float:1.8343882E38)
            r4 = 0
            java.lang.String r1 = "artist"
            r6 = 24
            com.apple.android.music.navigation.deeplink.j r16 = b(r1, r2, r3, r4, r5, r6)
            N9.l r0 = N9.l.f13354a
            r0.getClass()
            r61 = r78
            r78 = r97
            com.apple.android.music.navigation.deeplink.j r97 = N9.l.f13356c
            r0 = 0
            java.lang.String[] r3 = new java.lang.String[r0]
            r2 = 2131361925(0x7f0a0085, float:1.8343616E38)
            r5 = 0
            java.lang.String r1 = "playlist"
            r6 = 48
            r4 = r57
            com.apple.android.music.navigation.deeplink.j r17 = b(r1, r2, r3, r4, r5, r6)
            java.lang.String r0 = "/WebObjects/MZStore.woa/wa/viewBrand"
            java.lang.String[] r3 = new java.lang.String[]{r0}
            com.apple.android.music.navigation.deeplink.n r5 = new com.apple.android.music.navigation.deeplink.n
            r0 = 11
            r5.<init>(r0)
            r2 = 2131362508(0x7f0a02cc, float:1.8344799E38)
            r4 = 0
            java.lang.String r1 = "curator"
            r6 = 24
            com.apple.android.music.navigation.deeplink.j r18 = b(r1, r2, r3, r4, r5, r6)
            r0 = 0
            java.lang.String[] r3 = new java.lang.String[r0]
            com.apple.android.music.navigation.deeplink.n r5 = new com.apple.android.music.navigation.deeplink.n
            r0 = 12
            r5.<init>(r0)
            r2 = 2131362508(0x7f0a02cc, float:1.8344799E38)
            r4 = 0
            java.lang.String r1 = "apple-curator"
            r6 = 24
            com.apple.android.music.navigation.deeplink.j r19 = b(r1, r2, r3, r4, r5, r6)
            r0 = 0
            java.lang.String[] r3 = new java.lang.String[r0]
            com.apple.android.music.navigation.deeplink.n r5 = new com.apple.android.music.navigation.deeplink.n
            r0 = 45
            r5.<init>(r0)
            r2 = 2131362508(0x7f0a02cc, float:1.8344799E38)
            r4 = 0
            java.lang.String r1 = "label"
            r6 = 24
            com.apple.android.music.navigation.deeplink.j r20 = b(r1, r2, r3, r4, r5, r6)
            r0 = 0
            java.lang.String[] r3 = new java.lang.String[r0]
            com.apple.android.music.navigation.deeplink.n r5 = new com.apple.android.music.navigation.deeplink.n
            r0 = 10
            r5.<init>(r0)
            r4 = 0
            java.lang.String r1 = "activity"
            r6 = 24
            r2 = 2131362508(0x7f0a02cc, float:1.8344799E38)
            com.apple.android.music.navigation.deeplink.j r21 = b(r1, r2, r3, r4, r5, r6)
            java.lang.String r0 = "/WebObjects/MZStore.woa/wa/viewRoom"
            java.lang.String[] r3 = new java.lang.String[]{r0}
            r5 = 0
            java.lang.String r1 = "collection"
            r6 = 56
            r2 = 2131361929(0x7f0a0089, float:1.8343624E38)
            com.apple.android.music.navigation.deeplink.j r22 = b(r1, r2, r3, r4, r5, r6)
            r0 = 0
            java.lang.String[] r3 = new java.lang.String[r0]
            java.lang.String r1 = "music-video"
            r2 = 2131364679(0x7f0a0b47, float:1.8349202E38)
            com.apple.android.music.navigation.deeplink.j r23 = b(r1, r2, r3, r4, r5, r6)
            java.lang.String[] r3 = new java.lang.String[r0]
            java.lang.String r1 = "music-movie"
            r2 = 2131364324(0x7f0a09e4, float:1.8348482E38)
            com.apple.android.music.navigation.deeplink.j r24 = b(r1, r2, r3, r4, r5, r6)
            java.lang.String[] r3 = new java.lang.String[r0]
            java.lang.String r1 = "show"
            com.apple.android.music.navigation.deeplink.j r25 = b(r1, r2, r3, r4, r5, r6)
            java.lang.String[] r3 = new java.lang.String[r0]
            java.lang.String r1 = "episode"
            com.apple.android.music.navigation.deeplink.j r26 = b(r1, r2, r3, r4, r5, r6)
            com.apple.android.music.navigation.deeplink.j r0 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r1 = "/station/{id}"
            java.lang.String r2 = "/station/{name}/{id}"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r12 = 0
            java.lang.String r5 = "intent_key_play_content_url"
            r13 = 3054(0xbee, float:4.28E-42)
            r2 = 0
            r3 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r1 = "/WebObjects/MZStore.woa/wa/viewGrouping"
            java.lang.String r2 = "/WebObjects/MZStore.woa/wa/viewGenre"
            java.lang.String[] r5 = new java.lang.String[]{r1, r2}
            java.lang.String r3 = "grouping"
            r8 = 56
            r4 = 2131361900(0x7f0a006c, float:1.8343565E38)
            com.apple.android.music.navigation.deeplink.j r1 = b(r3, r4, r5, r6, r7, r8)
            com.apple.android.music.navigation.deeplink.j r112 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r2 = "/WebObjects/MZStore.woa/wa/viewFeature"
            java.lang.String[] r113 = new java.lang.String[]{r2}
            r123 = 0
            r124 = 0
            r125 = 4090(0xffa, float:5.731E-42)
            r114 = 0
            r115 = 2131361918(0x7f0a007e, float:1.8343602E38)
            r116 = 0
            r117 = 0
            r118 = 0
            r119 = 0
            r120 = 0
            r121 = 0
            r122 = 0
            r112.<init>(r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125)
            java.lang.String r2 = "/post/{id}"
            java.lang.String r3 = "/post/{name}/{id}"
            java.lang.String[] r114 = new java.lang.String[]{r2, r3}
            com.apple.android.music.navigation.deeplink.j r113 = new com.apple.android.music.navigation.deeplink.j
            r125 = 0
            java.lang.Class<com.apple.android.music.connect.activity.ConnectPostDetailPageActivity> r123 = com.apple.android.music.connect.activity.ConnectPostDetailPageActivity.class
            r126 = 3566(0xdee, float:4.997E-42)
            r115 = 0
            r116 = 0
            r113.<init>(r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125, r126)
            com.apple.android.music.navigation.deeplink.j r27 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r2 = "/socialProfile/{id}"
            java.lang.String[] r28 = new java.lang.String[]{r2}
            r37 = 0
            r39 = 0
            r40 = 3066(0xbfa, float:4.296E-42)
            r29 = 0
            r30 = 2131361942(0x7f0a0096, float:1.834365E38)
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r27.<init>(r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40)
            java.lang.String r2 = "/sharing"
            java.lang.String[] r83 = new java.lang.String[]{r2}
            com.apple.android.music.navigation.deeplink.c r2 = com.apple.android.music.navigation.deeplink.EnumC3834c.SOCIAL_ENABLED
            java.util.Set r88 = G.b.m(r2)
            com.apple.android.music.navigation.deeplink.j r82 = new com.apple.android.music.navigation.deeplink.j
            r93 = 0
            r94 = 0
            r95 = 4040(0xfc8, float:5.661E-42)
            r85 = 2131364366(0x7f0a0a0e, float:1.8348567E38)
            r86 = 0
            r87 = 0
            r89 = 0
            r90 = 0
            r91 = 0
            r92 = 0
            r82.<init>(r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95)
            r2 = r111
            r111 = r113
            r113 = r82
            com.apple.android.music.navigation.deeplink.j r114 = new com.apple.android.music.navigation.deeplink.j
            java.lang.String r3 = "/account/settings"
            java.lang.String[] r115 = new java.lang.String[]{r3}
            r126 = 0
            r127 = 4074(0xfea, float:5.709E-42)
            r116 = 0
            r117 = 2131361878(0x7f0a0056, float:1.834352E38)
            r123 = 0
            r114.<init>(r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125, r126, r127)
            java.lang.String r3 = "/subscription/link"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            com.apple.android.music.navigation.deeplink.a r4 = com.apple.android.music.navigation.deeplink.EnumC3832a.CIP
            com.apple.android.music.navigation.deeplink.j r115 = a(r3, r4)
            java.lang.String r3 = "/create-playlist"
            java.lang.String[] r83 = new java.lang.String[]{r3}
            com.apple.android.music.navigation.deeplink.j r82 = new com.apple.android.music.navigation.deeplink.j
            com.apple.android.music.navigation.deeplink.q r93 = new com.apple.android.music.navigation.deeplink.q
            r93.<init>()
            r92 = 0
            r94 = 0
            r85 = 2131361920(0x7f0a0080, float:1.8343606E38)
            r86 = 0
            r87 = 0
            r88 = 0
            r89 = 0
            r90 = 0
            r91 = 0
            r95 = 3048(0xbe8, float:4.271E-42)
            r82.<init>(r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95)
            r94 = r2
            r92 = r14
            r95 = r15
            r65 = r41
            r66 = r42
            r73 = r47
            r93 = r53
            r53 = r69
            r54 = r70
            r55 = r71
            r56 = r72
            r57 = r74
            r58 = r75
            r59 = r76
            r63 = r80
            r64 = r81
            r116 = r82
            r60 = r96
            r62 = r98
            r80 = r99
            r81 = r100
            r82 = r101
            r83 = r102
            r84 = r103
            r85 = r104
            r86 = r105
            r87 = r106
            r88 = r107
            r89 = r108
            r90 = r109
            r91 = r110
            r110 = r112
            r108 = r0
            r109 = r1
            r96 = r16
            r98 = r17
            r99 = r18
            r100 = r19
            r101 = r20
            r102 = r21
            r103 = r22
            r104 = r23
            r105 = r24
            r106 = r25
            r107 = r26
            r112 = r27
            r70 = r44
            r71 = r45
            r72 = r46
            r74 = r48
            r75 = r49
            r76 = r50
            r69 = r52
            r52 = r51
            r51 = r67
            r67 = r43
            com.apple.android.music.navigation.deeplink.j[] r0 = new com.apple.android.music.navigation.deeplink.j[]{r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113, r114, r115, r116}
            java.util.List r0 = p042bi.o.t(r0)
            com.apple.android.music.navigation.deeplink.x.f45640c = r0
            return
    }

    public static com.apple.android.music.navigation.deeplink.j a(java.lang.String[] r16, com.apple.android.music.navigation.deeplink.EnumC3832a r17) {
            r0 = r16
            java.lang.String r1 = "action"
            r11 = r17
            kotlin.jvm.internal.l.g(r11, r1)
            com.apple.android.music.navigation.deeplink.j r2 = new com.apple.android.music.navigation.deeplink.j
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            r3 = r0
            java.lang.String[] r3 = (java.lang.String[]) r3
            com.apple.android.music.navigation.deeplink.y r4 = com.apple.android.music.navigation.deeplink.y.COMMERCE
            r10 = 0
            r15 = 3304(0xce8, float:4.63E-42)
            r5 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r2
    }

    public static com.apple.android.music.navigation.deeplink.j b(java.lang.String r16, int r17, java.lang.String[] r18, com.apple.android.music.common.EnumC3570z r19, p308oi.r r20, int r21) {
            r0 = r16
            r1 = r21 & 8
            if (r1 == 0) goto L9
            r1 = 0
            r6 = r1
            goto Lb
        L9:
            r6 = r19
        Lb:
            r1 = r21 & 32
            if (r1 == 0) goto L16
            com.apple.android.music.navigation.deeplink.o r1 = new com.apple.android.music.navigation.deeplink.o
            r1.<init>()
            r13 = r1
            goto L18
        L16:
            r13 = r20
        L18:
            com.apple.android.music.navigation.deeplink.j r2 = new com.apple.android.music.navigation.deeplink.j
            i6.q r1 = new i6.q
            r3 = 3
            r1.<init>(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "/"
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r5 = "/{id}"
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            r1.a(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = "/{name}/{id}"
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r1.a(r0)
            r0 = r18
            r1.b(r0)
            java.lang.Object r0 = r1.f59666a
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            java.lang.String[] r1 = new java.lang.String[r1]
            java.lang.Object[] r0 = r0.toArray(r1)
            r3 = r0
            java.lang.String[] r3 = (java.lang.String[]) r3
            r11 = 0
            r15 = 3042(0xbe2, float:4.263E-42)
            r4 = 0
            java.lang.String r7 = "url"
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r14 = 0
            r5 = r17
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r2
    }
}
