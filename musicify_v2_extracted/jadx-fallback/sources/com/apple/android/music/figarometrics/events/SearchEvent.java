package com.apple.android.music.figarometrics.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SearchEvent extends com.apple.android.music.figarometrics.events.Event {
    public static final java.lang.String SEARCH_TERM = "searchTerm";
    public static final java.lang.String SEARCH_URL = "actionUrl";

    /* JADX INFO: compiled from: MusicApp */
    public static final enum ActionType extends java.lang.Enum<com.apple.android.music.figarometrics.events.SearchEvent.ActionType> {
        private static final /* synthetic */ com.apple.android.music.figarometrics.events.SearchEvent.ActionType[] $VALUES = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.ActionType hint = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.ActionType input = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.ActionType navigate = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.ActionType play = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.ActionType recent = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.ActionType select = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.ActionType submit = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.ActionType trending = null;

        private static /* synthetic */ com.apple.android.music.figarometrics.events.SearchEvent.ActionType[] $values() {
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r0 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.hint
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r1 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.trending
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r2 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.recent
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r3 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.submit
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r4 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.play
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r5 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.select
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r6 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.navigate
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r7 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.input
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType[] r0 = new com.apple.android.music.figarometrics.events.SearchEvent.ActionType[]{r0, r1, r2, r3, r4, r5, r6, r7}
                return r0
        }

        static {
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$ActionType
                java.lang.String r1 = "hint"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.ActionType.hint = r0
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$ActionType
                java.lang.String r1 = "trending"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.ActionType.trending = r0
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$ActionType
                java.lang.String r1 = "recent"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.ActionType.recent = r0
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$ActionType
                java.lang.String r1 = "submit"
                r2 = 3
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.ActionType.submit = r0
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$ActionType
                java.lang.String r1 = "play"
                r2 = 4
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.ActionType.play = r0
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$ActionType
                java.lang.String r1 = "select"
                r2 = 5
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.ActionType.select = r0
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$ActionType
                java.lang.String r1 = "navigate"
                r2 = 6
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.ActionType.navigate = r0
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$ActionType
                java.lang.String r1 = "input"
                r2 = 7
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.ActionType.input = r0
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType[] r0 = $values()
                com.apple.android.music.figarometrics.events.SearchEvent.ActionType.$VALUES = r0
                return
        }

        private ActionType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static com.apple.android.music.figarometrics.events.SearchEvent.ActionType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.figarometrics.events.SearchEvent$ActionType> r0 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType r1 = (com.apple.android.music.figarometrics.events.SearchEvent.ActionType) r1
                return r1
        }

        public static com.apple.android.music.figarometrics.events.SearchEvent.ActionType[] values() {
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType[] r0 = com.apple.android.music.figarometrics.events.SearchEvent.ActionType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.figarometrics.events.SearchEvent$ActionType[] r0 = (com.apple.android.music.figarometrics.events.SearchEvent.ActionType[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum LocationType extends java.lang.Enum<com.apple.android.music.figarometrics.events.SearchEvent.LocationType> {
        private static final /* synthetic */ com.apple.android.music.figarometrics.events.SearchEvent.LocationType[] $VALUES = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.LocationType HintList = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.LocationType SearchRecentsSection = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.LocationType SearchTrendingSection = null;
        java.lang.String name;

        private static /* synthetic */ com.apple.android.music.figarometrics.events.SearchEvent.LocationType[] $values() {
                com.apple.android.music.figarometrics.events.SearchEvent$LocationType r0 = com.apple.android.music.figarometrics.events.SearchEvent.LocationType.HintList
                com.apple.android.music.figarometrics.events.SearchEvent$LocationType r1 = com.apple.android.music.figarometrics.events.SearchEvent.LocationType.SearchTrendingSection
                com.apple.android.music.figarometrics.events.SearchEvent$LocationType r2 = com.apple.android.music.figarometrics.events.SearchEvent.LocationType.SearchRecentsSection
                com.apple.android.music.figarometrics.events.SearchEvent$LocationType[] r0 = new com.apple.android.music.figarometrics.events.SearchEvent.LocationType[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.android.music.figarometrics.events.SearchEvent$LocationType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$LocationType
                r1 = 0
                r2 = 0
                java.lang.String r3 = "HintList"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.LocationType.HintList = r0
                com.apple.android.music.figarometrics.events.SearchEvent$LocationType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$LocationType
                r1 = 1
                java.lang.String r2 = "Trending Searches"
                java.lang.String r3 = "SearchTrendingSection"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.LocationType.SearchTrendingSection = r0
                com.apple.android.music.figarometrics.events.SearchEvent$LocationType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$LocationType
                r1 = 2
                java.lang.String r2 = "Recent Searches"
                java.lang.String r3 = "SearchRecentsSection"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.LocationType.SearchRecentsSection = r0
                com.apple.android.music.figarometrics.events.SearchEvent$LocationType[] r0 = $values()
                com.apple.android.music.figarometrics.events.SearchEvent.LocationType.$VALUES = r0
                return
        }

        private LocationType(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.name = r3
                return
        }

        public static com.apple.android.music.figarometrics.events.SearchEvent.LocationType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.figarometrics.events.SearchEvent$LocationType> r0 = com.apple.android.music.figarometrics.events.SearchEvent.LocationType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.figarometrics.events.SearchEvent$LocationType r1 = (com.apple.android.music.figarometrics.events.SearchEvent.LocationType) r1
                return r1
        }

        public static com.apple.android.music.figarometrics.events.SearchEvent.LocationType[] values() {
                com.apple.android.music.figarometrics.events.SearchEvent$LocationType[] r0 = com.apple.android.music.figarometrics.events.SearchEvent.LocationType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.figarometrics.events.SearchEvent$LocationType[] r0 = (com.apple.android.music.figarometrics.events.SearchEvent.LocationType[]) r0
                return r0
        }

        public java.lang.String getLocationName() {
                r0 = this;
                java.lang.String r0 = r0.name
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum TargetType extends java.lang.Enum<com.apple.android.music.figarometrics.events.SearchEvent.TargetType> {
        private static final /* synthetic */ com.apple.android.music.figarometrics.events.SearchEvent.TargetType[] $VALUES = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.TargetType Category = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.TargetType ContentListItem = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.TargetType ForceTouch = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.TargetType HintListItem = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.TargetType ListItem = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.TargetType SearchRecentsItem = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.TargetType SearchResultsItem = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.TargetType SearchTrendingItem = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.TargetType button = null;
        public static final com.apple.android.music.figarometrics.events.SearchEvent.TargetType key = null;

        private static /* synthetic */ com.apple.android.music.figarometrics.events.SearchEvent.TargetType[] $values() {
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r0 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.HintListItem
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r1 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.SearchTrendingItem
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r2 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.SearchRecentsItem
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r3 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.button
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r4 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.SearchResultsItem
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r5 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.ListItem
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r6 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.ContentListItem
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r7 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.ForceTouch
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r8 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.Category
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r9 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.key
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType[] r0 = new com.apple.android.music.figarometrics.events.SearchEvent.TargetType[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
                return r0
        }

        static {
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$TargetType
                java.lang.String r1 = "HintListItem"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.TargetType.HintListItem = r0
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$TargetType
                java.lang.String r1 = "SearchTrendingItem"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.TargetType.SearchTrendingItem = r0
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$TargetType
                java.lang.String r1 = "SearchRecentsItem"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.TargetType.SearchRecentsItem = r0
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$TargetType
                java.lang.String r1 = "button"
                r2 = 3
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.TargetType.button = r0
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$TargetType
                java.lang.String r1 = "SearchResultsItem"
                r2 = 4
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.TargetType.SearchResultsItem = r0
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$TargetType
                java.lang.String r1 = "ListItem"
                r2 = 5
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.TargetType.ListItem = r0
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$TargetType
                java.lang.String r1 = "ContentListItem"
                r2 = 6
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.TargetType.ContentListItem = r0
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$TargetType
                java.lang.String r1 = "ForceTouch"
                r2 = 7
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.TargetType.ForceTouch = r0
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$TargetType
                java.lang.String r1 = "Category"
                r2 = 8
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.TargetType.Category = r0
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r0 = new com.apple.android.music.figarometrics.events.SearchEvent$TargetType
                java.lang.String r1 = "key"
                r2 = 9
                r0.<init>(r1, r2)
                com.apple.android.music.figarometrics.events.SearchEvent.TargetType.key = r0
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType[] r0 = $values()
                com.apple.android.music.figarometrics.events.SearchEvent.TargetType.$VALUES = r0
                return
        }

        private TargetType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static com.apple.android.music.figarometrics.events.SearchEvent.TargetType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.figarometrics.events.SearchEvent$TargetType> r0 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType r1 = (com.apple.android.music.figarometrics.events.SearchEvent.TargetType) r1
                return r1
        }

        public static com.apple.android.music.figarometrics.events.SearchEvent.TargetType[] values() {
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType[] r0 = com.apple.android.music.figarometrics.events.SearchEvent.TargetType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.figarometrics.events.SearchEvent$TargetType[] r0 = (com.apple.android.music.figarometrics.events.SearchEvent.TargetType[]) r0
                return r0
        }
    }

    public SearchEvent(N8.q r13, com.apple.android.music.figarometrics.events.SearchEvent.ActionType r14, com.apple.android.music.figarometrics.events.SearchEvent.TargetType r15, com.apple.android.music.figarometrics.events.SearchEvent.LocationType r16, int r17, java.lang.String r18, com.apple.android.music.figarometrics.events.Event.EventType r19) {
            r12 = this;
            r10 = 0
            r11 = 0
            r8 = 0
            r9 = 0
            r0 = r12
            r1 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
    }

    public SearchEvent(N8.q r2, com.apple.android.music.figarometrics.events.SearchEvent.ActionType r3, com.apple.android.music.figarometrics.events.SearchEvent.TargetType r4, com.apple.android.music.figarometrics.events.SearchEvent.LocationType r5, int r6, java.lang.String r7, com.apple.android.music.figarometrics.events.Event.EventType r8, java.lang.String r9, java.lang.String r10, java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r11, java.util.Map<java.lang.String, java.lang.String> r12) {
            r1 = this;
            r1.<init>(r8, r2)
            if (r3 == 0) goto Lc
            java.util.HashMap<java.lang.String, java.lang.Object> r8 = r1.eventData
            java.lang.String r0 = "actionType"
            r8.put(r0, r3)
        Lc:
            if (r4 == 0) goto L15
            java.util.HashMap<java.lang.String, java.lang.Object> r3 = r1.eventData
            java.lang.String r8 = "targetType"
            r3.put(r8, r4)
        L15:
            if (r7 == 0) goto L1e
            java.util.HashMap<java.lang.String, java.lang.Object> r3 = r1.eventData
            java.lang.String r4 = "searchTerm"
            r3.put(r4, r7)
        L1e:
            if (r9 == 0) goto L27
            java.util.HashMap<java.lang.String, java.lang.Object> r3 = r1.eventData
            java.lang.String r4 = "targetId"
            r3.put(r4, r9)
        L27:
            if (r10 == 0) goto L30
            java.util.HashMap<java.lang.String, java.lang.Object> r3 = r1.eventData
            java.lang.String r4 = "actionUrl"
            r3.put(r4, r10)
        L30:
            boolean r3 = r2.isMetricImpressionEnabled()
            if (r3 == 0) goto L4d
            N8.d r2 = r2.getMetricImpressionLogger()
            if (r2 == 0) goto L4d
            java.util.ArrayList r2 = r2.c()
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L4d
            java.util.HashMap<java.lang.String, java.lang.Object> r3 = r1.eventData
            java.lang.String r4 = "impressions"
            r3.put(r4, r2)
        L4d:
            java.lang.String r2 = "location"
            if (r5 == 0) goto L73
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
            java.lang.String r6 = "locationPosition"
            r3.put(r6, r4)
            java.lang.String r4 = "locationType"
            r3.put(r4, r5)
            java.lang.String r4 = "name"
            java.lang.String r5 = r5.getLocationName()
            r3.put(r4, r5)
            java.util.HashMap<java.lang.String, java.lang.Object> r4 = r1.eventData
            r4.put(r2, r3)
            goto L7e
        L73:
            if (r11 == 0) goto L7e
            java.util.HashMap<java.lang.String, java.lang.Object> r3 = r1.eventData
            java.lang.Object[] r4 = r11.toArray()
            r3.put(r2, r4)
        L7e:
            if (r12 == 0) goto L87
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r1.eventData
            java.lang.String r2 = "actionDetails"
            r1.put(r2, r12)
        L87:
            return
    }

    public SearchEvent(N8.q r13, com.apple.android.music.figarometrics.events.SearchEvent.ActionType r14, com.apple.android.music.figarometrics.events.SearchEvent.TargetType r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r19, java.util.Map<java.lang.String, java.lang.String> r20, com.apple.android.music.figarometrics.events.Event.EventType r21) {
            r12 = this;
            r4 = 0
            r5 = 0
            r0 = r12
            r1 = r13
            r2 = r14
            r3 = r15
            r8 = r16
            r6 = r17
            r9 = r18
            r10 = r19
            r11 = r20
            r7 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
    }
}
