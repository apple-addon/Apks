package com.apple.android.music.metrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum b extends java.lang.Enum<com.apple.android.music.metrics.b> {
    private static final /* synthetic */ com.apple.android.music.metrics.b[] $VALUES = null;
    public static final java.lang.String ACTION_CONTEXT_BUTTON = "button";
    public static final java.lang.String ACTION_CONTEXT_CONTEXTUAL_ACTION = "contextualAction";
    public static final com.apple.android.music.metrics.b INSTANCE = null;
    private static final java.lang.String TAG = null;
    private java.lang.String currentPageContext;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends N8.d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f45419d;

        public a(java.lang.String r1) {
                r0 = this;
                r0.f45419d = r1
                r0.<init>()
                return
        }

        @Override // N8.d
        public final java.util.ArrayList f() {
                r6 = this;
                java.util.ArrayList r0 = super.f()
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.ArrayList r2 = new java.util.ArrayList
                r3 = 1
                r2.<init>(r3)
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelfItem
                java.lang.String r3 = r3.getTargetName()
                N8.c r4 = new N8.c
                r4.<init>()
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                java.lang.String r6 = r6.f45419d
                r4.f13212a = r6
                r6 = 0
                r4.f13213b = r6
                r4.f13214c = r3
                r3 = 0
                r4.f13215d = r3
                r4.f13216e = r6
                r4.f13217f = r1
                r4.f13218g = r3
                r4.f13220i = r3
                r4.f13221j = r3
                r4.f13224n = r3
                r4.f13225o = r3
                r4.f13222k = r2
                r4.f13226p = r3
                r4.f13227q = r3
                r4.f13228r = r6
                r4.f13229s = r6
                r4.l = r3
                r4.f13223m = r3
                r4.f13219h = r3
                r4.f13230t = r3
                r0.add(r6, r4)
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.metrics.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C0545b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45420a = null;

        static {
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType[] r0 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.metrics.b.C0545b.f45420a = r0
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r1 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.hint     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.apple.android.music.metrics.b.C0545b.f45420a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r1 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.trending     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.apple.android.music.metrics.b.C0545b.f45420a     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r1 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.recent     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = com.apple.android.music.metrics.b.C0545b.f45420a     // Catch: java.lang.NoSuchFieldError -> L33
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r1 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.submit     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = com.apple.android.music.metrics.b.C0545b.f45420a     // Catch: java.lang.NoSuchFieldError -> L3e
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r1 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.input     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                return
        }
    }

    static {
            com.apple.android.music.metrics.b r0 = new com.apple.android.music.metrics.b
            java.lang.String r1 = "INSTANCE"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.metrics.b.INSTANCE = r0
            com.apple.android.music.metrics.b[] r0 = new com.apple.android.music.metrics.b[]{r0}
            com.apple.android.music.metrics.b.$VALUES = r0
            java.lang.Class<com.apple.android.music.metrics.b> r0 = com.apple.android.music.metrics.b.class
            java.lang.String r0 = r0.getSimpleName()
            com.apple.android.music.metrics.b.TAG = r0
            return
    }

    public b() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static void A(android.content.Context r9, com.apple.android.music.mediaapi.models.MediaEntity r10, java.lang.String r11) {
            if (r10 != 0) goto L3
            return
        L3:
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            int r0 = r10.getContentType()
            N8.c$c r1 = N8.c.Companion
            r1.getClass()
            java.lang.String r0 = N8.c.C0128c.a(r0)
            java.lang.String r1 = "kind"
            r6.put(r1, r0)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.FAVORITE
            java.lang.String r3 = r10.getId()
            r7 = 0
            r4 = 0
            r5 = 0
            r0 = r9
            r8 = r11
            u(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static void B(android.content.Context r1, N8.d r2) {
            if (r2 == 0) goto L1c
            java.util.ArrayList r2 = r2.f()
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L1c
            com.apple.android.music.figarometrics.events.ImpressionEvent r0 = new com.apple.android.music.figarometrics.events.ImpressionEvent
            N8.q r1 = p(r1)
            r0.<init>(r1, r2)
            N8.j r1 = N8.j.c()
            r1.d(r0)
        L1c:
            return
    }

    public static void C(android.content.Context r7, com.apple.android.music.model.CollectionItemView r8) {
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.listItem
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r3 = r8.getId()
            r5 = 0
            r6 = 0
            r4 = 0
            r0 = r7
            t(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public static void D(com.apple.android.music.common.activity.BaseActivity r8, com.apple.android.music.model.CollectionItemView r9, java.util.List r10, java.lang.String r11, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType r12, java.util.Map r13) {
            java.lang.String r0 = r9.getRoomUrl()
            if (r0 != 0) goto La
            java.lang.String r0 = r9.getUrl()
        La:
            r5 = r0
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.lang.String r0 = "navigateTo"
            java.lang.String r1 = r9.getTitle()
            r7.put(r0, r1)
            if (r13 == 0) goto L43
            boolean r0 = r13.isEmpty()
            if (r0 != 0) goto L43
            java.util.Set r13 = r13.entrySet()
            java.util.Iterator r13 = r13.iterator()
        L29:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto L43
            java.lang.Object r0 = r13.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            r7.put(r1, r0)
            goto L29
        L43:
            if (r8 == 0) goto L58
            int r9 = r9.getContentType()
            java.lang.String r9 = com.apple.android.music.utils.L0.b(r8, r9)
            boolean r13 = android.text.TextUtils.isEmpty(r9)
            if (r13 != 0) goto L58
            java.lang.String r13 = "kind"
            r7.put(r13, r9)
        L58:
            if (r12 == 0) goto L5c
        L5a:
            r2 = r12
            goto L5f
        L5c:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r12 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelfItem
            goto L5a
        L5f:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            r1 = r8
            r6 = r10
            r4 = r11
            t(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static void E(android.content.Context r10, com.apple.android.music.model.CollectionItemView r11, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType r12, java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r13, android.util.Pair<java.lang.String, java.lang.Object>... r14) {
            java.util.Collection r0 = r11.getSocialProfiles()
            if (r0 == 0) goto L1f
            int r1 = r0.size()
            if (r1 <= 0) goto L1f
            int r0 = r0.size()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r2 = "badgeCount"
            r1.put(r2, r0)
            goto L20
        L1f:
            r1 = 0
        L20:
            if (r14 == 0) goto L40
            int r0 = r14.length
            if (r0 <= 0) goto L40
            if (r1 != 0) goto L2c
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
        L2c:
            int r0 = r14.length
            r2 = 0
        L2e:
            if (r2 >= r0) goto L40
            r3 = r14[r2]
            if (r3 == 0) goto L3d
            java.lang.Object r4 = r3.first
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r3 = r3.second
            r1.put(r4, r3)
        L3d:
            int r2 = r2 + 1
            goto L2e
        L40:
            r9 = r1
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY
            java.lang.String r6 = r11.getId()
            java.lang.String r7 = r11.getUrl()
            r3 = r10
            r4 = r12
            r8 = r13
            t(r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public static void F(android.content.Context r9, com.apple.android.music.model.CollectionItemView r10, com.apple.android.music.model.CollectionItemView r11) {
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            int r0 = r10.getContentType()
            N8.c$c r1 = N8.c.Companion
            r1.getClass()
            java.lang.String r0 = N8.c.C0128c.a(r0)
            java.lang.String r1 = "kind"
            r6.put(r1, r0)
            if (r11 != 0) goto L1d
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
        L1b:
            r1 = r11
            goto L30
        L1d:
            int r11 = r11.getContentType()
            r0 = 3
            if (r11 == r0) goto L2d
            r0 = 4
            if (r11 == r0) goto L2a
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            goto L1b
        L2a:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.playlistDetail
            goto L1b
        L2d:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.albumDetail
            goto L1b
        L30:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY
            java.lang.String r3 = r10.getId()
            r4 = 0
            r5 = 0
            r7 = 0
            java.lang.String r8 = "track"
            r0 = r9
            u(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static void G(android.content.Context r11, com.apple.android.music.model.CollectionItemView r12, java.lang.String r13, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType r14, java.lang.String r15) {
            java.lang.String r0 = "sectionName"
            java.util.HashMap r7 = J3.B.b(r0, r15)
            java.lang.String r15 = "contentId"
            java.lang.String r12 = r12.getId()
            r7.put(r15, r12)
            java.lang.String r12 = "kind"
            java.lang.String r15 = "playlist"
            r7.put(r12, r15)
            N8.q r1 = p(r11)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            java.util.HashMap<java.lang.String, java.lang.String> r10 = com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.f38999x
            r8 = 0
            r9 = 0
            r5 = 0
            r6 = 0
            r4 = r13
            r2 = r14
            com.apple.android.music.metrics.c.g(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public static void H(android.content.Context r9, com.apple.android.music.model.CollectionItemView r10) {
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            int r0 = r10.getContentType()
            N8.c$c r1 = N8.c.Companion
            r1.getClass()
            java.lang.String r0 = N8.c.C0128c.a(r0)
            java.lang.String r1 = "kind"
            r6.put(r1, r0)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.REMOVE_DOWNLOAD_OR_FROM_LIBRARY
            java.lang.String r3 = r10.getId()
            r4 = 0
            r5 = 0
            r7 = 0
            java.lang.String r8 = "button"
            r0 = r9
            u(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static void I(com.apple.android.music.common.BaseActivityFragment r12, com.apple.android.music.figarometrics.events.SearchEvent.ActionType r13, com.apple.android.music.figarometrics.events.SearchEvent.TargetType r14, java.lang.String r15, java.lang.String r16, java.util.ArrayList r17, java.util.HashMap r18, java.lang.String r19) {
            r0 = r16
            if (r18 != 0) goto Lb
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r10 = r1
            goto Ld
        Lb:
            r10 = r18
        Ld:
            java.lang.String r1 = "searchSection"
            java.lang.String r2 = "results"
            r10.put(r1, r2)
            com.apple.android.music.figarometrics.events.SearchEvent r2 = new com.apple.android.music.figarometrics.events.SearchEvent
            N8.q r3 = p(r12)
            com.apple.android.music.figarometrics.events.Event$EventType r11 = com.apple.android.music.figarometrics.events.Event.EventType.click
            r7 = 0
            r8 = 0
            r4 = r13
            r5 = r14
            r6 = r15
            r9 = r17
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.util.HashMap r12 = r2.getEventData()
            if (r0 == 0) goto L31
            java.lang.String r13 = "actionContext"
            r12.put(r13, r0)
        L31:
            java.lang.String r13 = "eventVersion"
            java.lang.String r14 = "5"
            r12.put(r13, r14)
            java.lang.String r13 = "impressions"
            java.lang.Object r12 = r12.get(r13)
            if (r12 == 0) goto L6e
            java.util.List r12 = (java.util.List) r12
            java.util.Iterator r12 = r12.iterator()
        L46:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L6e
            java.lang.Object r13 = r12.next()
            N8.c r13 = (N8.c) r13
            if (r13 == 0) goto L6b
            java.lang.String r14 = r13.f13212a
            if (r14 == 0) goto L6b
            r15 = r19
            boolean r14 = r14.equals(r15)
            if (r14 == 0) goto L46
            java.util.Map<java.lang.String, java.lang.String> r14 = r13.f13220i
            if (r14 != 0) goto L67
            r13.f13220i = r10
            goto L46
        L67:
            r14.putAll(r10)
            goto L46
        L6b:
            r15 = r19
            goto L46
        L6e:
            N8.j r12 = N8.j.c()
            r12.d(r2)
            return
    }

    public static void J(java.lang.Object r12, java.lang.String r13, java.lang.String r14, com.apple.android.music.figarometrics.events.SearchEvent.ActionType r15, int r16, java.util.HashMap r17, java.lang.String r18) {
            r9 = r17
            r10 = r18
            int[] r1 = com.apple.android.music.metrics.b.C0545b.f45420a
            int r2 = r15.ordinal()
            r1 = r1[r2]
            r2 = 1
            r11 = 0
            if (r1 == r2) goto L33
            r2 = 2
            if (r1 == r2) goto L2e
            r2 = 3
            if (r1 == r2) goto L27
            r2 = 4
            if (r1 == r2) goto L24
            r2 = 5
            if (r1 == r2) goto L1f
            r4 = r11
            r5 = r4
            goto L38
        L1f:
            com.apple.android.music.figarometrics.events.SearchEvent$TargetType r1 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.key
        L21:
            r4 = r1
            r5 = r11
            goto L38
        L24:
            com.apple.android.music.figarometrics.events.SearchEvent$TargetType r1 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.button
            goto L21
        L27:
            com.apple.android.music.figarometrics.events.SearchEvent$TargetType r1 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.SearchRecentsItem
            com.apple.android.music.figarometrics.events.SearchEvent$LocationType r2 = com.apple.android.music.figarometrics.events.SearchEvent.LocationType.SearchRecentsSection
        L2b:
            r4 = r1
            r5 = r2
            goto L38
        L2e:
            com.apple.android.music.figarometrics.events.SearchEvent$TargetType r1 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.SearchTrendingItem
            com.apple.android.music.figarometrics.events.SearchEvent$LocationType r2 = com.apple.android.music.figarometrics.events.SearchEvent.LocationType.SearchTrendingSection
            goto L2b
        L33:
            com.apple.android.music.figarometrics.events.SearchEvent$TargetType r1 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.HintListItem
            com.apple.android.music.figarometrics.events.SearchEvent$LocationType r2 = com.apple.android.music.figarometrics.events.SearchEvent.LocationType.HintList
            goto L2b
        L38:
            N8.q r2 = p(r12)
            if (r2 != 0) goto L3f
            return
        L3f:
            com.apple.android.music.figarometrics.events.SearchEvent r1 = new com.apple.android.music.figarometrics.events.SearchEvent
            com.apple.android.music.figarometrics.events.Event$EventType r8 = com.apple.android.music.figarometrics.events.Event.EventType.search
            r7 = r14
            r3 = r15
            r6 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            java.util.HashMap r2 = r1.getEventData()
            if (r13 == 0) goto L55
            java.lang.String r3 = "targetId"
            r2.put(r3, r13)
        L55:
            if (r14 == 0) goto L5c
            java.lang.String r0 = "term"
            r2.put(r0, r14)
        L5c:
            if (r10 == 0) goto L63
            java.lang.String r0 = "actionContext"
            r2.put(r0, r10)
        L63:
            if (r9 == 0) goto L6a
            java.lang.String r0 = "actionDetails"
            r2.put(r0, r9)
        L6a:
            java.util.HashMap r0 = r1.getEventData()
            if (r0 == 0) goto L84
            java.util.HashMap r0 = r1.getEventData()
            java.lang.String r2 = "actionUrl"
            java.lang.String r3 = ""
            r0.put(r2, r3)
            java.util.HashMap r0 = r1.getEventData()
            java.lang.String r2 = "pageUrl"
            r0.put(r2, r11)
        L84:
            N8.j r0 = N8.j.c()
            r0.d(r1)
            return
    }

    public static void K(android.content.Context r8, com.apple.android.music.model.CollectionItemView r9, java.lang.String r10, java.util.ArrayList r11) {
            if (r9 == 0) goto Le
            java.lang.String r0 = r9.getRoomUrl()
            if (r0 != 0) goto Lc
            java.lang.String r0 = r9.getUrl()
        Lc:
            r5 = r0
            goto L10
        Le:
            r0 = 0
            goto Lc
        L10:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            r7 = 0
            r1 = r8
            r4 = r10
            r6 = r11
            t(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static void L(android.content.Context r7, java.lang.String r8) {
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SHARE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.SHARE
            java.util.HashMap r6 = r0.getActionDetail()
            r4 = 0
            r5 = 0
            r0 = r7
            r3 = r8
            t(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public static void M(com.apple.android.music.common.activity.BaseActivity r7) {
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SHARE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.SHARE
            java.util.HashMap r6 = r0.getActionDetail()
            r4 = 0
            r5 = 0
            java.lang.String r3 = "share"
            r0 = r7
            t(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public static void N(android.content.Context r11, com.apple.android.music.model.CollectionItemView r12) {
            java.lang.String r0 = "deleteFrom"
            java.lang.String r1 = "LibraryItem"
            java.util.HashMap r8 = J3.B.b(r0, r1)
            if (r12 == 0) goto L17
            int r12 = r12.getKind()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.String r0 = "kind"
            r8.put(r0, r12)
        L17:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DELETE
            r9 = 0
            java.lang.String r10 = "swipeMenu"
            java.lang.String r5 = "LibraryItem"
            r6 = 0
            r7 = 0
            r2 = r11
            u(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public static void O(com.apple.android.music.common.activity.BaseActivity r10, com.apple.android.music.model.CollectionItemView r11) {
            java.lang.String r0 = r11.getId()
            boolean r11 = r11.isInLibrary()
            if (r11 == 0) goto Lc
            java.lang.String r0 = "LibraryItem"
        Lc:
            r4 = r0
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DOWNLOAD
            r6 = 0
            r7 = 0
            r5 = 0
            r8 = 0
            java.lang.String r9 = "swipeMenu"
            r1 = r10
            u(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public static void P(com.apple.android.music.common.activity.BaseActivity r11, com.apple.android.music.model.CollectionItemView r12) {
            java.lang.String r0 = "addTo"
            java.lang.String r1 = "EndOfQueue"
            java.util.HashMap r8 = J3.B.b(r0, r1)
            if (r12 == 0) goto L17
            int r0 = r12.getKind()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "kind"
            r8.put(r1, r0)
        L17:
            java.lang.String r0 = r12.getId()
            boolean r12 = r12.isInLibrary()
            if (r12 == 0) goto L23
            java.lang.String r0 = "LibraryItem"
        L23:
            r5 = r0
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADD
            r6 = 0
            r7 = 0
            r9 = 0
            java.lang.String r10 = "swipeMenu"
            r2 = r11
            u(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public static void Q(com.apple.android.music.common.activity.BaseActivity r11, com.apple.android.music.model.CollectionItemView r12) {
            java.lang.String r0 = "addTo"
            java.lang.String r1 = "StartOfQueue"
            java.util.HashMap r8 = J3.B.b(r0, r1)
            if (r12 == 0) goto L17
            int r0 = r12.getKind()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "kind"
            r8.put(r1, r0)
        L17:
            java.lang.String r0 = r12.getId()
            boolean r12 = r12.isInLibrary()
            if (r12 == 0) goto L23
            java.lang.String r0 = "LibraryItem"
        L23:
            r5 = r0
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADD
            r6 = 0
            r7 = 0
            r9 = 0
            java.lang.String r10 = "swipeMenu"
            r2 = r11
            u(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public static void R(android.content.Context r9, com.apple.android.music.model.CollectionItemView r10, java.lang.String r11, com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType r12, java.lang.String r13) {
            long r0 = r10.getReportingAdamId()
            java.lang.String r5 = java.lang.String.valueOf(r0)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelfItem
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r10 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADD
            boolean r10 = r12.equals(r10)
            r0 = 0
            if (r10 == 0) goto L32
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            java.lang.String r1 = "kind"
            java.lang.String r2 = "song"
            r10.put(r1, r2)
            java.lang.String r1 = "addTo"
            java.lang.String r2 = "playlist"
            r10.put(r1, r2)
            java.lang.String r1 = "sectionName"
            r10.put(r1, r11)
            java.lang.String r1 = "contentId"
            r10.put(r1, r13)
            r8 = r10
            goto L33
        L32:
            r8 = r0
        L33:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.lang.String r10 = r3.getTargetName()
            r13 = 0
            java.util.HashMap r10 = e(r5, r13, r10, r0)
            r7.add(r10)
            r10 = 1
            java.lang.String r13 = "Shelf"
            java.util.HashMap r10 = e(r5, r10, r13, r11)
            r7.add(r10)
            r6 = 0
            r2 = r9
            r4 = r12
            t(r2, r3, r4, r5, r6, r7, r8)
            com.apple.android.music.metrics.b$a r9 = new com.apple.android.music.metrics.b$a
            r9.<init>(r5)
            B(r2, r9)
            return
    }

    public static void S(android.content.Context r9, com.apple.android.music.mediaapi.models.MediaEntity r10, java.lang.String r11) {
            if (r10 != 0) goto L3
            return
        L3:
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            int r0 = r10.getContentType()
            N8.c$c r1 = N8.c.Companion
            r1.getClass()
            java.lang.String r0 = N8.c.C0128c.a(r0)
            java.lang.String r1 = "kind"
            r6.put(r1, r0)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.UNFAVORITE
            java.lang.String r3 = r10.getId()
            r7 = 0
            r4 = 0
            r5 = 0
            r0 = r9
            r8 = r11
            u(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static java.util.HashMap a(com.apple.android.music.model.CollectionItemView r2, int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7) {
            if (r2 == 0) goto L52
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            if (r4 == 0) goto Le
            java.lang.String r1 = "locationType"
            r0.put(r1, r4)
        Le:
            if (r7 == 0) goto L15
            java.lang.String r4 = "data.reco.dataSetId"
            r0.put(r4, r7)
        L15:
            if (r5 == 0) goto L1c
            java.lang.String r4 = "heading"
            r0.put(r4, r5)
        L1c:
            if (r6 == 0) goto L23
            java.lang.String r4 = "description"
            r0.put(r4, r6)
        L23:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "locationPosition"
            r0.put(r4, r3)
            java.lang.String r3 = "id"
            java.lang.String r4 = r2.getId()
            r0.put(r3, r4)
            int r3 = r2.getKind()
            if (r3 == 0) goto L48
            int r3 = r2.getKind()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "fcKind"
            r0.put(r4, r3)
        L48:
            java.lang.String r3 = "name"
            java.lang.String r2 = r2.getTitle()
            r0.put(r3, r2)
            return r0
        L52:
            r2 = 0
            return r2
    }

    public static java.util.HashMap e(java.lang.String r1, int r2, java.lang.String r3, java.lang.String r4) {
            java.lang.String r0 = "locationType"
            java.util.HashMap r3 = J3.B.b(r0, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r0 = "locationPosition"
            r3.put(r0, r2)
            java.lang.String r2 = "id"
            r3.put(r2, r1)
            if (r4 == 0) goto L1b
            java.lang.String r1 = "name"
            r3.put(r1, r4)
        L1b:
            return r3
    }

    public static java.util.HashMap g(java.lang.String r2, int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            if (r2 == 0) goto Lc
            java.lang.String r1 = "id"
            r0.put(r1, r2)
        Lc:
            java.lang.String r2 = "locationType"
            r0.put(r2, r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            java.lang.String r3 = "locationPosition"
            r0.put(r3, r2)
            if (r5 == 0) goto L21
            java.lang.String r2 = "name"
            r0.put(r2, r5)
        L21:
            if (r6 == 0) goto L28
            java.lang.String r2 = "kind"
            r0.put(r2, r6)
        L28:
            return r0
    }

    public static java.util.HashMap o(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            java.lang.String r0 = "id"
            java.lang.String r1 = "notes"
            java.util.HashMap r0 = J3.B.b(r0, r1)
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "locationPosition"
            r0.put(r2, r1)
            java.lang.String r1 = "locationType"
            java.lang.String r2 = "ContainerDetail"
            r0.put(r1, r2)
            int r1 = r3.getContentType()
            N8.c$c r2 = N8.c.Companion
            r2.getClass()
            java.lang.String r1 = N8.c.C0128c.a(r1)
            java.lang.String r2 = "kind"
            r0.put(r2, r1)
            java.lang.String r1 = "name"
            java.lang.String r3 = r3.getTitle()
            r0.put(r1, r3)
            return r0
    }

    public static N8.q p(java.lang.Object r4) {
            boolean r0 = r4 instanceof android.app.Activity
            if (r0 != 0) goto L12
            boolean r0 = r4 instanceof androidx.fragment.app.ComponentCallbacksC2867o
            if (r0 == 0) goto L12
            boolean r0 = r4 instanceof android.view.ContextThemeWrapper
            if (r0 == 0) goto L12
            android.view.ContextThemeWrapper r4 = (android.view.ContextThemeWrapper) r4
            android.content.Context r4 = r4.getBaseContext()
        L12:
            boolean r0 = r4 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            r1 = 0
            if (r0 == 0) goto L6d
            com.apple.android.music.common.activity.TopNavigationActivity r4 = (com.apple.android.music.common.activity.TopNavigationActivity) r4
            com.apple.android.music.common.BaseActivityFragment r4 = r4.Y0()
            boolean r0 = r4 instanceof com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment
            if (r0 == 0) goto L5c
            r0 = r4
            com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment r0 = (com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment) r0
            androidx.viewpager2.widget.ViewPager2 r2 = r0.v1()
            if (r2 == 0) goto L37
            int r3 = r2.getCurrentItem()
            if (r3 != 0) goto L37
            com.apple.android.music.search.fragments.viewpager.b r3 = r0.t1()
            if (r3 == 0) goto L37
            return r3
        L37:
            if (r2 == 0) goto L47
            int r2 = r2.getCurrentItem()
            r3 = 1
            if (r2 != r3) goto L47
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r2 = r0.s1()
            if (r2 == 0) goto L47
            return r2
        L47:
            boolean r2 = r0.isAdded()
            if (r2 == 0) goto L57
            androidx.fragment.app.G r0 = r0.getChildFragmentManager()
            java.lang.String r1 = "SEARCH_RECENTLY_SEARCHED_FRAGMENT_TAG"
            androidx.fragment.app.o r1 = r0.E(r1)
        L57:
            Da.a r1 = (Da.a) r1
            if (r1 == 0) goto L5c
            return r1
        L5c:
            boolean r0 = r4 instanceof com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment
            if (r0 == 0) goto L6a
            r0 = r4
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r0 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment) r0
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment r0 = r0.J1()
            if (r0 == 0) goto L6a
            return r0
        L6a:
            if (r4 == 0) goto Ld9
            return r4
        L6d:
            boolean r0 = r4 instanceof com.apple.android.music.library.fragments.LibraryDetailsFragment
            if (r0 == 0) goto L89
            com.apple.android.music.library.fragments.LibraryDetailsFragment r4 = (com.apple.android.music.library.fragments.LibraryDetailsFragment) r4
            androidx.fragment.app.G r4 = r4.getChildFragmentManager()
            if (r4 == 0) goto L86
            java.lang.String r0 = "StaticLibraryDetailsFragment"
            androidx.fragment.app.o r4 = r4.E(r0)
            boolean r0 = r4 instanceof com.apple.android.music.library.fragments.LibraryDetailsPageFragment
            if (r0 == 0) goto L86
            r1 = r4
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r1
        L86:
            if (r1 == 0) goto Ld9
            return r1
        L89:
            boolean r0 = r4 instanceof com.apple.android.music.library.fragments.LibraryActivityFragment
            if (r0 == 0) goto Lcb
            r0 = r4
            com.apple.android.music.library.fragments.LibraryActivityFragment r0 = (com.apple.android.music.library.fragments.LibraryActivityFragment) r0
            androidx.fragment.app.t r2 = r0.getActivity()
            if (r2 == 0) goto Lb5
            androidx.fragment.app.t r2 = r0.getActivity()
            boolean r2 = r2.isFinishing()
            if (r2 != 0) goto Lb5
            androidx.fragment.app.G r0 = r0.getChildFragmentManager()
            if (r0 == 0) goto Lb5
            java.util.ArrayList r2 = com.apple.android.music.library.fragments.LibraryFragment.f43846m0
            java.lang.String r2 = "LibraryFragment"
            androidx.fragment.app.o r0 = r0.E(r2)
            boolean r2 = r0 instanceof com.apple.android.music.library.fragments.LibraryFragment
            if (r2 == 0) goto Lb5
            com.apple.android.music.library.fragments.LibraryFragment r0 = (com.apple.android.music.library.fragments.LibraryFragment) r0
            goto Lb6
        Lb5:
            r0 = r1
        Lb6:
            if (r0 == 0) goto Lc6
            d9.f r0 = r0.f43854a0
            if (r0 != 0) goto Lbd
            goto Lbf
        Lbd:
            com.apple.android.music.common.fragment.a r1 = r0.f56680j
        Lbf:
            boolean r0 = r1 instanceof N8.q
            if (r0 == 0) goto Lc6
            N8.q r1 = (N8.q) r1
            return r1
        Lc6:
            if (r4 == 0) goto Ld9
            N8.q r4 = (N8.q) r4
            return r4
        Lcb:
            boolean r0 = r4 instanceof N8.r
            if (r0 == 0) goto Ld2
            N8.r r4 = (N8.r) r4
            return r4
        Ld2:
            boolean r0 = r4 instanceof N8.q
            if (r0 == 0) goto Ld9
            N8.q r4 = (N8.q) r4
            return r4
        Ld9:
            N8.b r4 = new N8.b
            r4.<init>()
            return r4
    }

    public static java.lang.String q(com.apple.android.music.model.CollectionItemView r2) {
            int r0 = r2.getContentType()
            r1 = 1
            if (r0 == r1) goto L1d
            r1 = 36
            if (r0 == r1) goto L1d
            r1 = 3
            if (r0 == r1) goto L1a
            r1 = 4
            if (r0 == r1) goto L17
            r2.getContentType()
            java.lang.String r2 = ""
            return r2
        L17:
            java.lang.String r2 = "playlist"
            return r2
        L1a:
            java.lang.String r2 = "album"
            return r2
        L1d:
            java.lang.String r2 = "song"
            return r2
    }

    public static void r(android.content.Context r9, com.apple.android.music.model.CollectionItemView r10) {
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            int r0 = r10.getContentType()
            N8.c$c r1 = N8.c.Companion
            r1.getClass()
            java.lang.String r0 = N8.c.C0128c.a(r0)
            java.lang.String r1 = "kind"
            r6.put(r1, r0)
            java.lang.String r0 = "addTo"
            java.lang.String r1 = "Library"
            r6.put(r0, r1)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADD
            java.lang.String r3 = r10.getId()
            r4 = 0
            r5 = 0
            r7 = 0
            java.lang.String r8 = "button"
            r0 = r9
            u(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static void s(com.apple.android.music.figarometrics.events.BuyConfirmedEvent r1) {
            r1.collectData()
            N8.j r0 = N8.j.c()
            r0.d(r1)
            return
    }

    public static void t(android.content.Context r9, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType r10, com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType r11, java.lang.String r12, java.lang.String r13, java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r14, java.util.Map<java.lang.String, java.lang.Object> r15) {
            r7 = 0
            r8 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            u(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static void u(android.content.Context r0, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType r1, com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType r2, java.lang.String r3, java.lang.String r4, java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r5, java.util.Map<java.lang.String, java.lang.Object> r6, java.lang.String r7, java.lang.String r8) {
            N8.q r0 = p(r0)
            com.apple.android.music.metrics.c.f(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static void v(android.content.Context r7, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType r8, com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType r9, java.lang.String r10, java.util.ArrayList r11) {
            r4 = 0
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r5 = r11
            t(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public static com.apple.android.music.metrics.b valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.metrics.b> r0 = com.apple.android.music.metrics.b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.metrics.b r1 = (com.apple.android.music.metrics.b) r1
            return r1
    }

    public static com.apple.android.music.metrics.b[] values() {
            com.apple.android.music.metrics.b[] r0 = com.apple.android.music.metrics.b.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.metrics.b[] r0 = (com.apple.android.music.metrics.b[]) r0
            return r0
    }

    public static void w(N8.q r11, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType r12, com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType r13, java.lang.String r14, java.util.ArrayList r15, java.util.HashMap r16, java.util.HashMap r17) {
            r0 = r17
            boolean r1 = r11.isMetricEnabled()
            if (r1 != 0) goto L9
            return
        L9:
            com.apple.android.music.figarometrics.events.ClickEvent r2 = new com.apple.android.music.figarometrics.events.ClickEvent
            r7 = 0
            r10 = 0
            r3 = r11
            r5 = r12
            r4 = r13
            r6 = r14
            r8 = r15
            r9 = r16
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            if (r0 == 0) goto L3f
            java.util.Set r11 = r0.keySet()
            java.util.Iterator r11 = r11.iterator()
        L21:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L3f
            java.lang.Object r12 = r11.next()
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r13 = r0.get(r12)
            if (r13 == 0) goto L21
            java.util.HashMap r13 = r2.getEventData()
            java.lang.Object r14 = r0.get(r12)
            r13.put(r12, r14)
            goto L21
        L3f:
            N8.j r11 = N8.j.c()
            r11.d(r2)
            return
    }

    public static void x(android.content.Context r7, java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r8) {
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.bubbleTip
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DISMISS
            r6 = 0
            java.lang.String r3 = "close"
            r4 = 0
            r0 = r7
            r5 = r8
            t(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public static void y(android.content.Context r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String[] r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.util.HashMap r20) {
            L9.a r0 = new L9.a
            N8.q r1 = p(r11)
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            N8.j r11 = N8.j.c()
            r11.d(r0)
            return
    }

    public static void z(android.content.Context r9, com.apple.android.music.model.CollectionItemView r10, java.lang.String r11) {
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            int r0 = r10.getContentType()
            N8.c$c r1 = N8.c.Companion
            r1.getClass()
            java.lang.String r0 = N8.c.C0128c.a(r0)
            java.lang.String r1 = "kind"
            r6.put(r1, r0)
            N8.q r0 = p(r9)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DOWNLOAD
            java.lang.String r3 = r10.getId()
            r7 = 0
            r4 = 0
            r5 = 0
            r8 = r11
            com.apple.android.music.metrics.c.f(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public final void T(com.apple.android.music.common.activity.BaseActivity r1) {
            r0 = this;
            java.lang.String r1 = r1.getMetricPageContext()
            if (r1 == 0) goto L8
            r0.currentPageContext = r1
        L8:
            return
    }

    public final java.lang.String n() {
            r0 = this;
            java.lang.String r0 = r0.currentPageContext
            return r0
    }
}
