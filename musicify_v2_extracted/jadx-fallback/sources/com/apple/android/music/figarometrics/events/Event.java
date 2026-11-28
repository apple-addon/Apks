package com.apple.android.music.figarometrics.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Event {
    public static final java.lang.String ACTION_CONTEXT = "actionContext";
    public static final java.lang.String EVENT_TIME = "eventTime";
    public static final java.lang.String EVENT_TYPE = "eventType";
    public static final java.lang.String EVENT_VERSION = "eventVersion";
    public static final java.lang.String NAME = "name";
    public static final java.lang.String PAGE = "page";
    public static final java.lang.String PAGE_BANNER = "pageBanner";
    public static final java.lang.String PAGE_CONTEXT = "pageContext";
    public static final java.lang.String PAGE_DATA_SET_ID = "data.reco.dataSetId";
    public static final java.lang.String PAGE_DETAILS = "pageDetails";
    public static final java.lang.String PAGE_DISPLAY_TYPE = "pageDisplayType";
    public static final java.lang.String PAGE_ID = "pageId";
    public static final java.lang.String PAGE_SEARCH_TERM = "searchTerm";
    public static final java.lang.String PAGE_TYPE = "pageType";
    public static final java.lang.String PAGE_URL = "pageUrl";
    public static final java.lang.String SEGMENT = "segment";
    public static final java.lang.String TAG = "MetricsEvent";
    public static final java.lang.String TOPIC = "topic";
    public static final java.lang.String USER_AGENT = "userAgent";
    protected java.util.HashMap<java.lang.String, java.lang.Object> eventData;
    protected com.apple.android.music.figarometrics.events.Event.EventType eventType;
    private boolean hasBeenDuped;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum EventType extends java.lang.Enum<com.apple.android.music.figarometrics.events.Event.EventType> {
        private static final /* synthetic */ com.apple.android.music.figarometrics.events.Event.EventType[] $VALUES = null;
        public static final com.apple.android.music.figarometrics.events.Event.EventType click = null;
        public static final com.apple.android.music.figarometrics.events.Event.EventType componentRender = null;
        public static final com.apple.android.music.figarometrics.events.Event.EventType dialog = null;
        public static final com.apple.android.music.figarometrics.events.Event.EventType downloadComplete = null;
        public static final com.apple.android.music.figarometrics.events.Event.EventType enter = null;
        public static final com.apple.android.music.figarometrics.events.Event.EventType exit = null;
        public static final com.apple.android.music.figarometrics.events.Event.EventType impressions = null;
        public static final com.apple.android.music.figarometrics.events.Event.EventType linking = null;
        public static final com.apple.android.music.figarometrics.events.Event.EventType loadUrl = null;
        public static final com.apple.android.music.figarometrics.events.Event.EventType notificationAction = null;
        public static final com.apple.android.music.figarometrics.events.Event.EventType notificationRequest = null;
        public static final com.apple.android.music.figarometrics.events.Event.EventType page = null;
        public static final com.apple.android.music.figarometrics.events.Event.EventType pageRender = null;
        public static final com.apple.android.music.figarometrics.events.Event.EventType playbackError = null;
        public static final com.apple.android.music.figarometrics.events.Event.EventType playbackSession = null;
        public static final com.apple.android.music.figarometrics.events.Event.EventType playbackStart = null;
        public static final com.apple.android.music.figarometrics.events.Event.EventType playsSummary = null;
        public static final com.apple.android.music.figarometrics.events.Event.EventType search = null;
        public static final com.apple.android.music.figarometrics.events.Event.EventType transaction = null;

        private static /* synthetic */ com.apple.android.music.figarometrics.events.Event.EventType[] $values() {
                com.apple.android.music.figarometrics.events.Event$EventType r1 = com.apple.android.music.figarometrics.events.Event.EventType.enter
                com.apple.android.music.figarometrics.events.Event$EventType r2 = com.apple.android.music.figarometrics.events.Event.EventType.exit
                com.apple.android.music.figarometrics.events.Event$EventType r3 = com.apple.android.music.figarometrics.events.Event.EventType.page
                com.apple.android.music.figarometrics.events.Event$EventType r4 = com.apple.android.music.figarometrics.events.Event.EventType.click
                com.apple.android.music.figarometrics.events.Event$EventType r5 = com.apple.android.music.figarometrics.events.Event.EventType.impressions
                com.apple.android.music.figarometrics.events.Event$EventType r6 = com.apple.android.music.figarometrics.events.Event.EventType.search
                com.apple.android.music.figarometrics.events.Event$EventType r7 = com.apple.android.music.figarometrics.events.Event.EventType.notificationAction
                com.apple.android.music.figarometrics.events.Event$EventType r8 = com.apple.android.music.figarometrics.events.Event.EventType.notificationRequest
                com.apple.android.music.figarometrics.events.Event$EventType r9 = com.apple.android.music.figarometrics.events.Event.EventType.dialog
                com.apple.android.music.figarometrics.events.Event$EventType r10 = com.apple.android.music.figarometrics.events.Event.EventType.playsSummary
                com.apple.android.music.figarometrics.events.Event$EventType r11 = com.apple.android.music.figarometrics.events.Event.EventType.pageRender
                com.apple.android.music.figarometrics.events.Event$EventType r12 = com.apple.android.music.figarometrics.events.Event.EventType.loadUrl
                com.apple.android.music.figarometrics.events.Event$EventType r13 = com.apple.android.music.figarometrics.events.Event.EventType.playbackStart
                com.apple.android.music.figarometrics.events.Event$EventType r14 = com.apple.android.music.figarometrics.events.Event.EventType.downloadComplete
                com.apple.android.music.figarometrics.events.Event$EventType r15 = com.apple.android.music.figarometrics.events.Event.EventType.transaction
                com.apple.android.music.figarometrics.events.Event$EventType r16 = com.apple.android.music.figarometrics.events.Event.EventType.linking
                com.apple.android.music.figarometrics.events.Event$EventType r17 = com.apple.android.music.figarometrics.events.Event.EventType.playbackSession
                com.apple.android.music.figarometrics.events.Event$EventType r18 = com.apple.android.music.figarometrics.events.Event.EventType.componentRender
                com.apple.android.music.figarometrics.events.Event$EventType r19 = com.apple.android.music.figarometrics.events.Event.EventType.playbackError
                com.apple.android.music.figarometrics.events.Event$EventType[] r0 = new com.apple.android.music.figarometrics.events.Event.EventType[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19}
                return r0
        }

        static {
                com.apple.android.music.figarometrics.events.Event$EventType r0 = new com.apple.android.music.figarometrics.events.Event$EventType
                java.lang.String r1 = "enter"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.EventType.enter = r0
                com.apple.android.music.figarometrics.events.Event$EventType r0 = new com.apple.android.music.figarometrics.events.Event$EventType
                java.lang.String r1 = "exit"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.EventType.exit = r0
                com.apple.android.music.figarometrics.events.Event$EventType r0 = new com.apple.android.music.figarometrics.events.Event$EventType
                java.lang.String r1 = "page"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.EventType.page = r0
                com.apple.android.music.figarometrics.events.Event$EventType r0 = new com.apple.android.music.figarometrics.events.Event$EventType
                java.lang.String r1 = "click"
                r2 = 3
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.EventType.click = r0
                com.apple.android.music.figarometrics.events.Event$EventType r0 = new com.apple.android.music.figarometrics.events.Event$EventType
                java.lang.String r1 = "impressions"
                r2 = 4
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.EventType.impressions = r0
                com.apple.android.music.figarometrics.events.Event$EventType r0 = new com.apple.android.music.figarometrics.events.Event$EventType
                java.lang.String r1 = "search"
                r2 = 5
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.EventType.search = r0
                com.apple.android.music.figarometrics.events.Event$EventType r0 = new com.apple.android.music.figarometrics.events.Event$EventType
                java.lang.String r1 = "notificationAction"
                r2 = 6
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.EventType.notificationAction = r0
                com.apple.android.music.figarometrics.events.Event$EventType r0 = new com.apple.android.music.figarometrics.events.Event$EventType
                java.lang.String r1 = "notificationRequest"
                r2 = 7
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.EventType.notificationRequest = r0
                com.apple.android.music.figarometrics.events.Event$EventType r0 = new com.apple.android.music.figarometrics.events.Event$EventType
                java.lang.String r1 = "dialog"
                r2 = 8
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.EventType.dialog = r0
                com.apple.android.music.figarometrics.events.Event$EventType r0 = new com.apple.android.music.figarometrics.events.Event$EventType
                java.lang.String r1 = "playsSummary"
                r2 = 9
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.EventType.playsSummary = r0
                com.apple.android.music.figarometrics.events.Event$EventType r0 = new com.apple.android.music.figarometrics.events.Event$EventType
                java.lang.String r1 = "pageRender"
                r2 = 10
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.EventType.pageRender = r0
                com.apple.android.music.figarometrics.events.Event$EventType r0 = new com.apple.android.music.figarometrics.events.Event$EventType
                java.lang.String r1 = "loadUrl"
                r2 = 11
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.EventType.loadUrl = r0
                com.apple.android.music.figarometrics.events.Event$EventType r0 = new com.apple.android.music.figarometrics.events.Event$EventType
                java.lang.String r1 = "playbackStart"
                r2 = 12
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.EventType.playbackStart = r0
                com.apple.android.music.figarometrics.events.Event$EventType r0 = new com.apple.android.music.figarometrics.events.Event$EventType
                java.lang.String r1 = "downloadComplete"
                r2 = 13
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.EventType.downloadComplete = r0
                com.apple.android.music.figarometrics.events.Event$EventType r0 = new com.apple.android.music.figarometrics.events.Event$EventType
                java.lang.String r1 = "transaction"
                r2 = 14
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.EventType.transaction = r0
                com.apple.android.music.figarometrics.events.Event$EventType r0 = new com.apple.android.music.figarometrics.events.Event$EventType
                java.lang.String r1 = "linking"
                r2 = 15
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.EventType.linking = r0
                com.apple.android.music.figarometrics.events.Event$EventType r0 = new com.apple.android.music.figarometrics.events.Event$EventType
                java.lang.String r1 = "playbackSession"
                r2 = 16
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.EventType.playbackSession = r0
                com.apple.android.music.figarometrics.events.Event$EventType r0 = new com.apple.android.music.figarometrics.events.Event$EventType
                java.lang.String r1 = "componentRender"
                r2 = 17
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.EventType.componentRender = r0
                com.apple.android.music.figarometrics.events.Event$EventType r0 = new com.apple.android.music.figarometrics.events.Event$EventType
                java.lang.String r1 = "playbackError"
                r2 = 18
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.EventType.playbackError = r0
                com.apple.android.music.figarometrics.events.Event$EventType[] r0 = $values()
                com.apple.android.music.figarometrics.events.Event.EventType.$VALUES = r0
                return
        }

        private EventType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static com.apple.android.music.figarometrics.events.Event.EventType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.figarometrics.events.Event$EventType> r0 = com.apple.android.music.figarometrics.events.Event.EventType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.figarometrics.events.Event$EventType r1 = (com.apple.android.music.figarometrics.events.Event.EventType) r1
                return r1
        }

        public static com.apple.android.music.figarometrics.events.Event.EventType[] values() {
                com.apple.android.music.figarometrics.events.Event$EventType[] r0 = com.apple.android.music.figarometrics.events.Event.EventType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.figarometrics.events.Event$EventType[] r0 = (com.apple.android.music.figarometrics.events.Event.EventType[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum PageContext extends java.lang.Enum<com.apple.android.music.figarometrics.events.Event.PageContext> {
        private static final /* synthetic */ com.apple.android.music.figarometrics.events.Event.PageContext[] $VALUES = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageContext Connect = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageContext Entry = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageContext ForYou = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageContext Home = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageContext Library = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageContext LibraryMenuSelection = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageContext New = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageContext NotificationOnBoarding = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageContext Profile = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageContext Radio = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageContext Search = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageContext Settings = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageContext SocialOnBoarding = null;

        private static /* synthetic */ com.apple.android.music.figarometrics.events.Event.PageContext[] $values() {
                com.apple.android.music.figarometrics.events.Event$PageContext r0 = com.apple.android.music.figarometrics.events.Event.PageContext.Entry
                com.apple.android.music.figarometrics.events.Event$PageContext r1 = com.apple.android.music.figarometrics.events.Event.PageContext.ForYou
                com.apple.android.music.figarometrics.events.Event$PageContext r2 = com.apple.android.music.figarometrics.events.Event.PageContext.New
                com.apple.android.music.figarometrics.events.Event$PageContext r3 = com.apple.android.music.figarometrics.events.Event.PageContext.Radio
                com.apple.android.music.figarometrics.events.Event$PageContext r4 = com.apple.android.music.figarometrics.events.Event.PageContext.Search
                com.apple.android.music.figarometrics.events.Event$PageContext r5 = com.apple.android.music.figarometrics.events.Event.PageContext.Connect
                com.apple.android.music.figarometrics.events.Event$PageContext r6 = com.apple.android.music.figarometrics.events.Event.PageContext.Settings
                com.apple.android.music.figarometrics.events.Event$PageContext r7 = com.apple.android.music.figarometrics.events.Event.PageContext.SocialOnBoarding
                com.apple.android.music.figarometrics.events.Event$PageContext r8 = com.apple.android.music.figarometrics.events.Event.PageContext.Profile
                com.apple.android.music.figarometrics.events.Event$PageContext r9 = com.apple.android.music.figarometrics.events.Event.PageContext.Library
                com.apple.android.music.figarometrics.events.Event$PageContext r10 = com.apple.android.music.figarometrics.events.Event.PageContext.Home
                com.apple.android.music.figarometrics.events.Event$PageContext r11 = com.apple.android.music.figarometrics.events.Event.PageContext.LibraryMenuSelection
                com.apple.android.music.figarometrics.events.Event$PageContext r12 = com.apple.android.music.figarometrics.events.Event.PageContext.NotificationOnBoarding
                com.apple.android.music.figarometrics.events.Event$PageContext[] r0 = new com.apple.android.music.figarometrics.events.Event.PageContext[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12}
                return r0
        }

        static {
                com.apple.android.music.figarometrics.events.Event$PageContext r0 = new com.apple.android.music.figarometrics.events.Event$PageContext
                java.lang.String r1 = "Entry"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageContext.Entry = r0
                com.apple.android.music.figarometrics.events.Event$PageContext r0 = new com.apple.android.music.figarometrics.events.Event$PageContext
                java.lang.String r1 = "ForYou"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageContext.ForYou = r0
                com.apple.android.music.figarometrics.events.Event$PageContext r0 = new com.apple.android.music.figarometrics.events.Event$PageContext
                java.lang.String r1 = "New"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageContext.New = r0
                com.apple.android.music.figarometrics.events.Event$PageContext r0 = new com.apple.android.music.figarometrics.events.Event$PageContext
                java.lang.String r1 = "Radio"
                r2 = 3
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageContext.Radio = r0
                com.apple.android.music.figarometrics.events.Event$PageContext r0 = new com.apple.android.music.figarometrics.events.Event$PageContext
                java.lang.String r1 = "Search"
                r2 = 4
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageContext.Search = r0
                com.apple.android.music.figarometrics.events.Event$PageContext r0 = new com.apple.android.music.figarometrics.events.Event$PageContext
                java.lang.String r1 = "Connect"
                r2 = 5
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageContext.Connect = r0
                com.apple.android.music.figarometrics.events.Event$PageContext r0 = new com.apple.android.music.figarometrics.events.Event$PageContext
                java.lang.String r1 = "Settings"
                r2 = 6
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageContext.Settings = r0
                com.apple.android.music.figarometrics.events.Event$PageContext r0 = new com.apple.android.music.figarometrics.events.Event$PageContext
                java.lang.String r1 = "SocialOnBoarding"
                r2 = 7
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageContext.SocialOnBoarding = r0
                com.apple.android.music.figarometrics.events.Event$PageContext r0 = new com.apple.android.music.figarometrics.events.Event$PageContext
                java.lang.String r1 = "Profile"
                r2 = 8
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageContext.Profile = r0
                com.apple.android.music.figarometrics.events.Event$PageContext r0 = new com.apple.android.music.figarometrics.events.Event$PageContext
                java.lang.String r1 = "Library"
                r2 = 9
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageContext.Library = r0
                com.apple.android.music.figarometrics.events.Event$PageContext r0 = new com.apple.android.music.figarometrics.events.Event$PageContext
                java.lang.String r1 = "Home"
                r2 = 10
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageContext.Home = r0
                com.apple.android.music.figarometrics.events.Event$PageContext r0 = new com.apple.android.music.figarometrics.events.Event$PageContext
                java.lang.String r1 = "LibraryMenuSelection"
                r2 = 11
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageContext.LibraryMenuSelection = r0
                com.apple.android.music.figarometrics.events.Event$PageContext r0 = new com.apple.android.music.figarometrics.events.Event$PageContext
                java.lang.String r1 = "NotificationOnBoarding"
                r2 = 12
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageContext.NotificationOnBoarding = r0
                com.apple.android.music.figarometrics.events.Event$PageContext[] r0 = $values()
                com.apple.android.music.figarometrics.events.Event.PageContext.$VALUES = r0
                return
        }

        private PageContext(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static com.apple.android.music.figarometrics.events.Event.PageContext valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.figarometrics.events.Event$PageContext> r0 = com.apple.android.music.figarometrics.events.Event.PageContext.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.figarometrics.events.Event$PageContext r1 = (com.apple.android.music.figarometrics.events.Event.PageContext) r1
                return r1
        }

        public static com.apple.android.music.figarometrics.events.Event.PageContext[] values() {
                com.apple.android.music.figarometrics.events.Event$PageContext[] r0 = com.apple.android.music.figarometrics.events.Event.PageContext.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.figarometrics.events.Event$PageContext[] r0 = (com.apple.android.music.figarometrics.events.Event.PageContext[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum PageDetails extends java.lang.Enum<com.apple.android.music.figarometrics.events.Event.PageDetails> {
        private static final /* synthetic */ com.apple.android.music.figarometrics.events.Event.PageDetails[] $VALUES = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageDetails upsell = null;

        private static /* synthetic */ com.apple.android.music.figarometrics.events.Event.PageDetails[] $values() {
                com.apple.android.music.figarometrics.events.Event$PageDetails r0 = com.apple.android.music.figarometrics.events.Event.PageDetails.upsell
                com.apple.android.music.figarometrics.events.Event$PageDetails[] r0 = new com.apple.android.music.figarometrics.events.Event.PageDetails[]{r0}
                return r0
        }

        static {
                com.apple.android.music.figarometrics.events.Event$PageDetails r0 = new com.apple.android.music.figarometrics.events.Event$PageDetails
                java.lang.String r1 = "upsell"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageDetails.upsell = r0
                com.apple.android.music.figarometrics.events.Event$PageDetails[] r0 = $values()
                com.apple.android.music.figarometrics.events.Event.PageDetails.$VALUES = r0
                return
        }

        private PageDetails(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static com.apple.android.music.figarometrics.events.Event.PageDetails valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.figarometrics.events.Event$PageDetails> r0 = com.apple.android.music.figarometrics.events.Event.PageDetails.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.figarometrics.events.Event$PageDetails r1 = (com.apple.android.music.figarometrics.events.Event.PageDetails) r1
                return r1
        }

        public static com.apple.android.music.figarometrics.events.Event.PageDetails[] values() {
                com.apple.android.music.figarometrics.events.Event$PageDetails[] r0 = com.apple.android.music.figarometrics.events.Event.PageDetails.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.figarometrics.events.Event$PageDetails[] r0 = (com.apple.android.music.figarometrics.events.Event.PageDetails[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum PageId extends java.lang.Enum<com.apple.android.music.figarometrics.events.Event.PageId> {
        private static final /* synthetic */ com.apple.android.music.figarometrics.events.Event.PageId[] $VALUES = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageId AccountSettings = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageId ForYou = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageId HomeLanding = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageId HomeLandingUpsell = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageId MusicBrowseNavigation = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageId PlaylistPicker = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageId SearchHints = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageId SearchLanding = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageId Settings = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageId Student = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageId TopCharts = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageId Welcome = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageId WelcomeIndividual = null;

        private static /* synthetic */ com.apple.android.music.figarometrics.events.Event.PageId[] $values() {
                com.apple.android.music.figarometrics.events.Event$PageId r0 = com.apple.android.music.figarometrics.events.Event.PageId.ForYou
                com.apple.android.music.figarometrics.events.Event$PageId r1 = com.apple.android.music.figarometrics.events.Event.PageId.MusicBrowseNavigation
                com.apple.android.music.figarometrics.events.Event$PageId r2 = com.apple.android.music.figarometrics.events.Event.PageId.TopCharts
                com.apple.android.music.figarometrics.events.Event$PageId r3 = com.apple.android.music.figarometrics.events.Event.PageId.SearchLanding
                com.apple.android.music.figarometrics.events.Event$PageId r4 = com.apple.android.music.figarometrics.events.Event.PageId.SearchHints
                com.apple.android.music.figarometrics.events.Event$PageId r5 = com.apple.android.music.figarometrics.events.Event.PageId.Settings
                com.apple.android.music.figarometrics.events.Event$PageId r6 = com.apple.android.music.figarometrics.events.Event.PageId.AccountSettings
                com.apple.android.music.figarometrics.events.Event$PageId r7 = com.apple.android.music.figarometrics.events.Event.PageId.HomeLanding
                com.apple.android.music.figarometrics.events.Event$PageId r8 = com.apple.android.music.figarometrics.events.Event.PageId.HomeLandingUpsell
                com.apple.android.music.figarometrics.events.Event$PageId r9 = com.apple.android.music.figarometrics.events.Event.PageId.WelcomeIndividual
                com.apple.android.music.figarometrics.events.Event$PageId r10 = com.apple.android.music.figarometrics.events.Event.PageId.Welcome
                com.apple.android.music.figarometrics.events.Event$PageId r11 = com.apple.android.music.figarometrics.events.Event.PageId.Student
                com.apple.android.music.figarometrics.events.Event$PageId r12 = com.apple.android.music.figarometrics.events.Event.PageId.PlaylistPicker
                com.apple.android.music.figarometrics.events.Event$PageId[] r0 = new com.apple.android.music.figarometrics.events.Event.PageId[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12}
                return r0
        }

        static {
                com.apple.android.music.figarometrics.events.Event$PageId r0 = new com.apple.android.music.figarometrics.events.Event$PageId
                java.lang.String r1 = "ForYou"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageId.ForYou = r0
                com.apple.android.music.figarometrics.events.Event$PageId r0 = new com.apple.android.music.figarometrics.events.Event$PageId
                java.lang.String r1 = "MusicBrowseNavigation"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageId.MusicBrowseNavigation = r0
                com.apple.android.music.figarometrics.events.Event$PageId r0 = new com.apple.android.music.figarometrics.events.Event$PageId
                java.lang.String r1 = "TopCharts"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageId.TopCharts = r0
                com.apple.android.music.figarometrics.events.Event$PageId r0 = new com.apple.android.music.figarometrics.events.Event$PageId
                java.lang.String r1 = "SearchLanding"
                r2 = 3
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageId.SearchLanding = r0
                com.apple.android.music.figarometrics.events.Event$PageId r0 = new com.apple.android.music.figarometrics.events.Event$PageId
                java.lang.String r1 = "SearchHints"
                r2 = 4
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageId.SearchHints = r0
                com.apple.android.music.figarometrics.events.Event$PageId r0 = new com.apple.android.music.figarometrics.events.Event$PageId
                java.lang.String r1 = "Settings"
                r2 = 5
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageId.Settings = r0
                com.apple.android.music.figarometrics.events.Event$PageId r0 = new com.apple.android.music.figarometrics.events.Event$PageId
                java.lang.String r1 = "AccountSettings"
                r2 = 6
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageId.AccountSettings = r0
                com.apple.android.music.figarometrics.events.Event$PageId r0 = new com.apple.android.music.figarometrics.events.Event$PageId
                java.lang.String r1 = "HomeLanding"
                r2 = 7
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageId.HomeLanding = r0
                com.apple.android.music.figarometrics.events.Event$PageId r0 = new com.apple.android.music.figarometrics.events.Event$PageId
                java.lang.String r1 = "HomeLandingUpsell"
                r2 = 8
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageId.HomeLandingUpsell = r0
                com.apple.android.music.figarometrics.events.Event$PageId r0 = new com.apple.android.music.figarometrics.events.Event$PageId
                java.lang.String r1 = "WelcomeIndividual"
                r2 = 9
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageId.WelcomeIndividual = r0
                com.apple.android.music.figarometrics.events.Event$PageId r0 = new com.apple.android.music.figarometrics.events.Event$PageId
                java.lang.String r1 = "Welcome"
                r2 = 10
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageId.Welcome = r0
                com.apple.android.music.figarometrics.events.Event$PageId r0 = new com.apple.android.music.figarometrics.events.Event$PageId
                java.lang.String r1 = "Student"
                r2 = 11
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageId.Student = r0
                com.apple.android.music.figarometrics.events.Event$PageId r0 = new com.apple.android.music.figarometrics.events.Event$PageId
                java.lang.String r1 = "PlaylistPicker"
                r2 = 12
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageId.PlaylistPicker = r0
                com.apple.android.music.figarometrics.events.Event$PageId[] r0 = $values()
                com.apple.android.music.figarometrics.events.Event.PageId.$VALUES = r0
                return
        }

        private PageId(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static com.apple.android.music.figarometrics.events.Event.PageId valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.figarometrics.events.Event$PageId> r0 = com.apple.android.music.figarometrics.events.Event.PageId.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.figarometrics.events.Event$PageId r1 = (com.apple.android.music.figarometrics.events.Event.PageId) r1
                return r1
        }

        public static com.apple.android.music.figarometrics.events.Event.PageId[] values() {
                com.apple.android.music.figarometrics.events.Event$PageId[] r0 = com.apple.android.music.figarometrics.events.Event.PageId.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.figarometrics.events.Event$PageId[] r0 = (com.apple.android.music.figarometrics.events.Event.PageId[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum PageType extends java.lang.Enum<com.apple.android.music.figarometrics.events.Event.PageType> {
        private static final /* synthetic */ com.apple.android.music.figarometrics.events.Event.PageType[] $VALUES = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType Album = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType Artist = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType ArtistBiography = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType Brand = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType ContentEditor = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType Credits = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType Genre = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType Grouping = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType Home = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType Library = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType MetadataEditor = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType MusicVideo = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType New = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType Picker = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType Playlist = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType Profile = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType Prompt = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType Recommendations = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType RecordLabel = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType Room = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType Schedule = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType Search = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType SeeAll = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType Show = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType Trending = null;
        public static final com.apple.android.music.figarometrics.events.Event.PageType Upsell = null;

        private static /* synthetic */ com.apple.android.music.figarometrics.events.Event.PageType[] $values() {
                com.apple.android.music.figarometrics.events.Event$PageType r1 = com.apple.android.music.figarometrics.events.Event.PageType.Recommendations
                com.apple.android.music.figarometrics.events.Event$PageType r2 = com.apple.android.music.figarometrics.events.Event.PageType.New
                com.apple.android.music.figarometrics.events.Event$PageType r3 = com.apple.android.music.figarometrics.events.Event.PageType.Genre
                com.apple.android.music.figarometrics.events.Event$PageType r4 = com.apple.android.music.figarometrics.events.Event.PageType.Grouping
                com.apple.android.music.figarometrics.events.Event$PageType r5 = com.apple.android.music.figarometrics.events.Event.PageType.Album
                com.apple.android.music.figarometrics.events.Event$PageType r6 = com.apple.android.music.figarometrics.events.Event.PageType.Playlist
                com.apple.android.music.figarometrics.events.Event$PageType r7 = com.apple.android.music.figarometrics.events.Event.PageType.Artist
                com.apple.android.music.figarometrics.events.Event$PageType r8 = com.apple.android.music.figarometrics.events.Event.PageType.ArtistBiography
                com.apple.android.music.figarometrics.events.Event$PageType r9 = com.apple.android.music.figarometrics.events.Event.PageType.Show
                com.apple.android.music.figarometrics.events.Event$PageType r10 = com.apple.android.music.figarometrics.events.Event.PageType.MusicVideo
                com.apple.android.music.figarometrics.events.Event$PageType r11 = com.apple.android.music.figarometrics.events.Event.PageType.Search
                com.apple.android.music.figarometrics.events.Event$PageType r12 = com.apple.android.music.figarometrics.events.Event.PageType.Trending
                com.apple.android.music.figarometrics.events.Event$PageType r13 = com.apple.android.music.figarometrics.events.Event.PageType.SeeAll
                com.apple.android.music.figarometrics.events.Event$PageType r14 = com.apple.android.music.figarometrics.events.Event.PageType.Picker
                com.apple.android.music.figarometrics.events.Event$PageType r15 = com.apple.android.music.figarometrics.events.Event.PageType.Profile
                com.apple.android.music.figarometrics.events.Event$PageType r16 = com.apple.android.music.figarometrics.events.Event.PageType.Library
                com.apple.android.music.figarometrics.events.Event$PageType r17 = com.apple.android.music.figarometrics.events.Event.PageType.Schedule
                com.apple.android.music.figarometrics.events.Event$PageType r18 = com.apple.android.music.figarometrics.events.Event.PageType.Home
                com.apple.android.music.figarometrics.events.Event$PageType r19 = com.apple.android.music.figarometrics.events.Event.PageType.RecordLabel
                com.apple.android.music.figarometrics.events.Event$PageType r20 = com.apple.android.music.figarometrics.events.Event.PageType.Upsell
                com.apple.android.music.figarometrics.events.Event$PageType r21 = com.apple.android.music.figarometrics.events.Event.PageType.Prompt
                com.apple.android.music.figarometrics.events.Event$PageType r22 = com.apple.android.music.figarometrics.events.Event.PageType.Brand
                com.apple.android.music.figarometrics.events.Event$PageType r23 = com.apple.android.music.figarometrics.events.Event.PageType.Credits
                com.apple.android.music.figarometrics.events.Event$PageType r24 = com.apple.android.music.figarometrics.events.Event.PageType.ContentEditor
                com.apple.android.music.figarometrics.events.Event$PageType r25 = com.apple.android.music.figarometrics.events.Event.PageType.MetadataEditor
                com.apple.android.music.figarometrics.events.Event$PageType r26 = com.apple.android.music.figarometrics.events.Event.PageType.Room
                com.apple.android.music.figarometrics.events.Event$PageType[] r0 = new com.apple.android.music.figarometrics.events.Event.PageType[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26}
                return r0
        }

        static {
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "Recommendations"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.Recommendations = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "New"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.New = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "Genre"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.Genre = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "Grouping"
                r2 = 3
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.Grouping = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "Album"
                r2 = 4
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.Album = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "Playlist"
                r2 = 5
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.Playlist = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "Artist"
                r2 = 6
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.Artist = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "ArtistBiography"
                r2 = 7
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.ArtistBiography = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "Show"
                r2 = 8
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.Show = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "MusicVideo"
                r2 = 9
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.MusicVideo = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "Search"
                r2 = 10
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.Search = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "Trending"
                r2 = 11
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.Trending = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "SeeAll"
                r2 = 12
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.SeeAll = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "Picker"
                r2 = 13
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.Picker = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "Profile"
                r2 = 14
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.Profile = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "Library"
                r2 = 15
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.Library = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "Schedule"
                r2 = 16
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.Schedule = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "Home"
                r2 = 17
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.Home = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "RecordLabel"
                r2 = 18
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.RecordLabel = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "Upsell"
                r2 = 19
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.Upsell = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "Prompt"
                r2 = 20
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.Prompt = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "Brand"
                r2 = 21
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.Brand = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "Credits"
                r2 = 22
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.Credits = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "ContentEditor"
                r2 = 23
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.ContentEditor = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "MetadataEditor"
                r2 = 24
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.MetadataEditor = r0
                com.apple.android.music.figarometrics.events.Event$PageType r0 = new com.apple.android.music.figarometrics.events.Event$PageType
                java.lang.String r1 = "Room"
                r2 = 25
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.Event.PageType.Room = r0
                com.apple.android.music.figarometrics.events.Event$PageType[] r0 = $values()
                com.apple.android.music.figarometrics.events.Event.PageType.$VALUES = r0
                return
        }

        private PageType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static com.apple.android.music.figarometrics.events.Event.PageType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.figarometrics.events.Event$PageType> r0 = com.apple.android.music.figarometrics.events.Event.PageType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.figarometrics.events.Event$PageType r1 = (com.apple.android.music.figarometrics.events.Event.PageType) r1
                return r1
        }

        public static com.apple.android.music.figarometrics.events.Event.PageType[] values() {
                com.apple.android.music.figarometrics.events.Event$PageType[] r0 = com.apple.android.music.figarometrics.events.Event.PageType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.figarometrics.events.Event$PageType[] r0 = (com.apple.android.music.figarometrics.events.Event.PageType[]) r0
                return r0
        }
    }

    public Event(com.apple.android.music.figarometrics.events.Event.EventType r3) {
            r2 = this;
            r2.<init>()
            r2.eventType = r3
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r2.eventData = r3
            long r0 = getTimeStamp()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = "eventTime"
            r3.put(r1, r0)
            com.apple.android.music.figarometrics.events.Event$EventType r3 = r2.eventType
            if (r3 == 0) goto L28
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r2.eventData
            java.lang.String r1 = "eventType"
            java.lang.String r3 = r3.name()
            r0.put(r1, r3)
        L28:
            java.util.HashMap<java.lang.String, java.lang.Object> r3 = r2.eventData
            int r2 = r2.getEventVersion()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r0 = "eventVersion"
            r3.put(r0, r2)
            return
    }

    public Event(com.apple.android.music.figarometrics.events.Event.EventType r12, N8.q r13) {
            r11 = this;
            r11.<init>()
            r11.eventType = r12
            java.util.HashMap r12 = new java.util.HashMap
            r12.<init>()
            r11.eventData = r12
            java.lang.String r12 = r13.getMetricPageContext()
            java.lang.String r0 = r13.getMetricPageType()
            java.lang.String r1 = r13.getMetricPageId()
            java.lang.String r2 = r13.getMetricPage()
            java.lang.String r3 = r13.getMetricPageUrl()
            java.lang.String r4 = r13.getRefApp()
            java.lang.String r5 = r13.getRefUrl()
            java.util.HashMap r6 = r13.getMetricPageDetails()
            java.lang.String r7 = r13.getMetricPageSearchTerm()
            java.util.HashMap<java.lang.String, java.lang.Object> r8 = r11.eventData
            long r9 = getTimeStamp()
            java.lang.Long r9 = java.lang.Long.valueOf(r9)
            java.lang.String r10 = "eventTime"
            r8.put(r10, r9)
            java.util.HashMap<java.lang.String, java.lang.Object> r8 = r11.eventData
            com.apple.android.music.figarometrics.events.Event$EventType r9 = r11.eventType
            java.lang.String r9 = r9.name()
            java.lang.String r10 = "eventType"
            r8.put(r10, r9)
            java.util.HashMap<java.lang.String, java.lang.Object> r8 = r11.eventData
            int r9 = r11.getEventVersion()
            java.lang.String r9 = java.lang.String.valueOf(r9)
            java.lang.String r10 = "eventVersion"
            r8.put(r10, r9)
            if (r4 == 0) goto L64
            java.util.HashMap<java.lang.String, java.lang.Object> r8 = r11.eventData
            java.lang.String r9 = "refApp"
            r8.put(r9, r4)
        L64:
            if (r5 == 0) goto L6d
            java.util.HashMap<java.lang.String, java.lang.Object> r4 = r11.eventData
            java.lang.String r8 = "extRefUrl"
            r4.put(r8, r5)
        L6d:
            if (r12 == 0) goto L76
            java.util.HashMap<java.lang.String, java.lang.Object> r4 = r11.eventData
            java.lang.String r5 = "pageContext"
            r4.put(r5, r12)
        L76:
            if (r0 == 0) goto L7f
            java.util.HashMap<java.lang.String, java.lang.Object> r12 = r11.eventData
            java.lang.String r4 = "pageType"
            r12.put(r4, r0)
        L7f:
            if (r1 == 0) goto L88
            java.util.HashMap<java.lang.String, java.lang.Object> r12 = r11.eventData
            java.lang.String r0 = "pageId"
            r12.put(r0, r1)
        L88:
            if (r2 == 0) goto L91
            java.util.HashMap<java.lang.String, java.lang.Object> r12 = r11.eventData
            java.lang.String r0 = "page"
            r12.put(r0, r2)
        L91:
            if (r3 == 0) goto L9a
            java.util.HashMap<java.lang.String, java.lang.Object> r12 = r11.eventData
            java.lang.String r0 = "pageUrl"
            r12.put(r0, r3)
        L9a:
            if (r6 == 0) goto La9
            boolean r12 = r6.isEmpty()
            if (r12 != 0) goto La9
            java.util.HashMap<java.lang.String, java.lang.Object> r12 = r11.eventData
            java.lang.String r0 = "pageDetails"
            r12.put(r0, r6)
        La9:
            if (r7 == 0) goto Lb2
            java.util.HashMap<java.lang.String, java.lang.Object> r12 = r11.eventData
            java.lang.String r0 = "searchTerm"
            r12.put(r0, r7)
        Lb2:
            boolean r12 = r13 instanceof N8.r
            if (r12 == 0) goto Lc5
            N8.r r13 = (N8.r) r13
            java.lang.String r12 = r13.F0()
            if (r12 == 0) goto Lc5
            java.util.HashMap<java.lang.String, java.lang.Object> r11 = r11.eventData
            java.lang.String r13 = "data.reco.dataSetId"
            r11.put(r13, r12)
        Lc5:
            return
    }

    public Event(java.lang.String r2) {
            r1 = this;
            r1.<init>()
            if (r2 == 0) goto L19
            java.util.HashMap r2 = O8.b.c(r2)     // Catch: java.lang.Exception -> L19
            r1.eventData = r2     // Catch: java.lang.Exception -> L19
            java.lang.String r0 = "eventType"
            java.lang.Object r2 = r2.get(r0)     // Catch: java.lang.Exception -> L19
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L19
            com.apple.android.music.figarometrics.events.Event$EventType r2 = com.apple.android.music.figarometrics.events.Event.EventType.valueOf(r2)     // Catch: java.lang.Exception -> L19
            r1.eventType = r2     // Catch: java.lang.Exception -> L19
        L19:
            return
    }

    public static com.apple.android.music.figarometrics.events.Event duplicateEvent(com.apple.android.music.figarometrics.events.Event r3) {
            com.apple.android.music.figarometrics.events.Event r0 = new com.apple.android.music.figarometrics.events.Event
            com.apple.android.music.figarometrics.events.Event$EventType r1 = r3.eventType
            r0.<init>(r1)
            java.util.HashMap r1 = r0.getEventData()
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r3.eventData
            r1.putAll(r2)
            r1 = 1
            r3.setHasBeenDuped(r1)
            return r0
    }

    public static long getTimeStamp() {
            java.lang.String r0 = "UTC"
            java.util.TimeZone r0 = java.util.TimeZone.getTimeZone(r0)
            java.util.Calendar r0 = java.util.Calendar.getInstance(r0)
            long r0 = r0.getTimeInMillis()
            return r0
    }

    public java.util.HashMap<java.lang.String, java.lang.Object> getEventData() {
            r0 = this;
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r0.eventData
            return r0
    }

    public com.apple.android.music.figarometrics.events.Event.EventType getEventType() {
            r0 = this;
            com.apple.android.music.figarometrics.events.Event$EventType r0 = r0.eventType
            return r0
    }

    public int getEventVersion() {
            r0 = this;
            r0 = 1
            return r0
    }

    public java.lang.String getPage() {
            r1 = this;
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r1.eventData
            java.lang.String r0 = "page"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            return r1
    }

    public boolean hasBeenDuped() {
            r0 = this;
            boolean r0 = r0.hasBeenDuped
            return r0
    }

    public void setHasBeenDuped(boolean r1) {
            r0 = this;
            r0.hasBeenDuped = r1
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Event{eventType="
            r0.<init>(r1)
            com.apple.android.music.figarometrics.events.Event$EventType r1 = r2.eventType
            r0.append(r1)
            java.lang.String r1 = ", eventData="
            r0.append(r1)
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r2.eventData
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public void updatePage(java.lang.String r2) {
            r1 = this;
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r1.eventData
            if (r1 == 0) goto L9
            java.lang.String r0 = "page"
            r1.put(r0, r2)
        L9:
            return
    }

    public void updatePageDetails(java.util.HashMap<java.lang.String, java.lang.Object> r2) {
            r1 = this;
            if (r2 == 0) goto L9
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r1.eventData
            java.lang.String r0 = "pageDetails"
            r1.put(r0, r2)
        L9:
            return
    }

    public void updatePageId(java.lang.String r2) {
            r1 = this;
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r1.eventData
            if (r1 == 0) goto L9
            java.lang.String r0 = "pageId"
            r1.put(r0, r2)
        L9:
            return
    }
}
