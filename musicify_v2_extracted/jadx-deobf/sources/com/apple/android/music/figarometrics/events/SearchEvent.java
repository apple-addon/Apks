package com.apple.android.music.figarometrics.events;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SearchEvent extends Event {
    public static final String SEARCH_TERM = "searchTerm";
    public static final String SEARCH_URL = "actionUrl";

    /* JADX INFO: compiled from: MusicApp */
    public enum ActionType {
        hint,
        trending,
        recent,
        submit,
        play,
        select,
        navigate,
        input
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum LocationType {
        HintList(null),
        SearchTrendingSection("Trending Searches"),
        SearchRecentsSection("Recent Searches");

        String name;

        LocationType(String str) {
            this.name = str;
        }

        public String getLocationName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum TargetType {
        HintListItem,
        SearchTrendingItem,
        SearchRecentsItem,
        button,
        SearchResultsItem,
        ListItem,
        ContentListItem,
        ForceTouch,
        Category,
        key
    }

    public SearchEvent(InterfaceC3945q interfaceC3945q, ActionType actionType, TargetType targetType, LocationType locationType, int i10, String str, Event.EventType eventType) {
        this(interfaceC3945q, actionType, targetType, locationType, i10, str, eventType, null, null, null, null);
    }

    public SearchEvent(InterfaceC3945q interfaceC3945q, ActionType actionType, TargetType targetType, String str, String str2, String str3, List<Map<String, Object>> list, Map<String, String> map, Event.EventType eventType) {
        this(interfaceC3945q, actionType, targetType, null, 0, str2, eventType, str, str3, list, map);
    }

    public SearchEvent(InterfaceC3945q interfaceC3945q, ActionType actionType, TargetType targetType, LocationType locationType, int i10, String str, Event.EventType eventType, String str2, String str3, List<Map<String, Object>> list, Map<String, String> map) {
        C3932d metricImpressionLogger;
        super(eventType, interfaceC3945q);
        if (actionType != null) {
            this.eventData.put("actionType", actionType);
        }
        if (targetType != null) {
            this.eventData.put("targetType", targetType);
        }
        if (str != null) {
            this.eventData.put("searchTerm", str);
        }
        if (str2 != null) {
            this.eventData.put("targetId", str2);
        }
        if (str3 != null) {
            this.eventData.put(SEARCH_URL, str3);
        }
        if (interfaceC3945q.isMetricImpressionEnabled() && (metricImpressionLogger = interfaceC3945q.getMetricImpressionLogger()) != null) {
            ArrayList arrayListMo6030c = metricImpressionLogger.mo6030c();
            if (!arrayListMo6030c.isEmpty()) {
                this.eventData.put("impressions", arrayListMo6030c);
            }
        }
        if (locationType != null) {
            HashMap map2 = new HashMap();
            map2.put("locationPosition", Integer.valueOf(i10));
            map2.put("locationType", locationType);
            map2.put("name", locationType.getLocationName());
            this.eventData.put("location", map2);
        } else if (list != null) {
            this.eventData.put("location", list.toArray());
        }
        if (map != null) {
            this.eventData.put("actionDetails", map);
        }
    }
}
