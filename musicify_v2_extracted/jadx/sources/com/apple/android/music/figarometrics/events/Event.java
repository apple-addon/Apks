package com.apple.android.music.figarometrics.events;

import N8.q;
import N8.r;
import O8.b;
import java.util.Calendar;
import java.util.HashMap;
import java.util.TimeZone;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Event {
    public static final String ACTION_CONTEXT = "actionContext";
    public static final String EVENT_TIME = "eventTime";
    public static final String EVENT_TYPE = "eventType";
    public static final String EVENT_VERSION = "eventVersion";
    public static final String NAME = "name";
    public static final String PAGE = "page";
    public static final String PAGE_BANNER = "pageBanner";
    public static final String PAGE_CONTEXT = "pageContext";
    public static final String PAGE_DATA_SET_ID = "data.reco.dataSetId";
    public static final String PAGE_DETAILS = "pageDetails";
    public static final String PAGE_DISPLAY_TYPE = "pageDisplayType";
    public static final String PAGE_ID = "pageId";
    public static final String PAGE_SEARCH_TERM = "searchTerm";
    public static final String PAGE_TYPE = "pageType";
    public static final String PAGE_URL = "pageUrl";
    public static final String SEGMENT = "segment";
    public static final String TAG = "MetricsEvent";
    public static final String TOPIC = "topic";
    public static final String USER_AGENT = "userAgent";
    protected HashMap<String, Object> eventData;
    protected EventType eventType;
    private boolean hasBeenDuped;

    /* JADX INFO: compiled from: MusicApp */
    public enum EventType {
        enter,
        exit,
        page,
        click,
        impressions,
        search,
        notificationAction,
        notificationRequest,
        dialog,
        playsSummary,
        pageRender,
        loadUrl,
        playbackStart,
        downloadComplete,
        transaction,
        linking,
        playbackSession,
        componentRender,
        playbackError
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum PageContext {
        Entry,
        ForYou,
        New,
        Radio,
        Search,
        Connect,
        Settings,
        SocialOnBoarding,
        Profile,
        Library,
        Home,
        LibraryMenuSelection,
        NotificationOnBoarding
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum PageDetails {
        upsell
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum PageId {
        ForYou,
        MusicBrowseNavigation,
        TopCharts,
        SearchLanding,
        SearchHints,
        Settings,
        AccountSettings,
        HomeLanding,
        HomeLandingUpsell,
        WelcomeIndividual,
        Welcome,
        Student,
        PlaylistPicker
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum PageType {
        Recommendations,
        New,
        Genre,
        Grouping,
        Album,
        Playlist,
        Artist,
        ArtistBiography,
        Show,
        MusicVideo,
        Search,
        Trending,
        SeeAll,
        Picker,
        Profile,
        Library,
        Schedule,
        Home,
        RecordLabel,
        Upsell,
        Prompt,
        Brand,
        Credits,
        ContentEditor,
        MetadataEditor,
        Room
    }

    public Event(EventType eventType, q qVar) {
        String strF0;
        this.eventType = eventType;
        this.eventData = new HashMap<>();
        String metricPageContext = qVar.getMetricPageContext();
        String metricPageType = qVar.getMetricPageType();
        String metricPageId = qVar.getMetricPageId();
        String metricPage = qVar.getMetricPage();
        String metricPageUrl = qVar.getMetricPageUrl();
        String refApp = qVar.getRefApp();
        String refUrl = qVar.getRefUrl();
        HashMap<String, Object> metricPageDetails = qVar.getMetricPageDetails();
        String metricPageSearchTerm = qVar.getMetricPageSearchTerm();
        this.eventData.put(EVENT_TIME, Long.valueOf(getTimeStamp()));
        this.eventData.put(EVENT_TYPE, this.eventType.name());
        this.eventData.put(EVENT_VERSION, String.valueOf(getEventVersion()));
        if (refApp != null) {
            this.eventData.put("refApp", refApp);
        }
        if (refUrl != null) {
            this.eventData.put("extRefUrl", refUrl);
        }
        if (metricPageContext != null) {
            this.eventData.put(PAGE_CONTEXT, metricPageContext);
        }
        if (metricPageType != null) {
            this.eventData.put(PAGE_TYPE, metricPageType);
        }
        if (metricPageId != null) {
            this.eventData.put(PAGE_ID, metricPageId);
        }
        if (metricPage != null) {
            this.eventData.put(PAGE, metricPage);
        }
        if (metricPageUrl != null) {
            this.eventData.put(PAGE_URL, metricPageUrl);
        }
        if (metricPageDetails != null && !metricPageDetails.isEmpty()) {
            this.eventData.put(PAGE_DETAILS, metricPageDetails);
        }
        if (metricPageSearchTerm != null) {
            this.eventData.put("searchTerm", metricPageSearchTerm);
        }
        if (!(qVar instanceof r) || (strF0 = ((r) qVar).F0()) == null) {
            return;
        }
        this.eventData.put(PAGE_DATA_SET_ID, strF0);
    }

    public static Event duplicateEvent(Event event) {
        Event event2 = new Event(event.eventType);
        event2.getEventData().putAll(event.eventData);
        event.setHasBeenDuped(true);
        return event2;
    }

    public static long getTimeStamp() {
        return Calendar.getInstance(TimeZone.getTimeZone("UTC")).getTimeInMillis();
    }

    public HashMap<String, Object> getEventData() {
        return this.eventData;
    }

    public EventType getEventType() {
        return this.eventType;
    }

    public int getEventVersion() {
        return 1;
    }

    public String getPage() {
        return (String) this.eventData.get(PAGE);
    }

    public boolean hasBeenDuped() {
        return this.hasBeenDuped;
    }

    public void setHasBeenDuped(boolean z10) {
        this.hasBeenDuped = z10;
    }

    public String toString() {
        return "Event{eventType=" + this.eventType + ", eventData=" + this.eventData + '}';
    }

    public void updatePage(String str) {
        HashMap<String, Object> map = this.eventData;
        if (map != null) {
            map.put(PAGE, str);
        }
    }

    public void updatePageDetails(HashMap<String, Object> map) {
        if (map != null) {
            this.eventData.put(PAGE_DETAILS, map);
        }
    }

    public void updatePageId(String str) {
        HashMap<String, Object> map = this.eventData;
        if (map != null) {
            map.put(PAGE_ID, str);
        }
    }

    public Event(EventType eventType) {
        this.eventType = eventType;
        HashMap<String, Object> map = new HashMap<>();
        this.eventData = map;
        map.put(EVENT_TIME, Long.valueOf(getTimeStamp()));
        EventType eventType2 = this.eventType;
        if (eventType2 != null) {
            this.eventData.put(EVENT_TYPE, eventType2.name());
        }
        this.eventData.put(EVENT_VERSION, String.valueOf(getEventVersion()));
    }

    public Event(String str) {
        if (str != null) {
            try {
                HashMap<String, Object> mapC = b.c(str);
                this.eventData = mapC;
                this.eventType = EventType.valueOf((String) mapC.get(EVENT_TYPE));
            } catch (Exception unused) {
            }
        }
    }
}
