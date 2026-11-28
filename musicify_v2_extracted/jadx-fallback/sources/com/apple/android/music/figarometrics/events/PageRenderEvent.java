package com.apple.android.music.figarometrics.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PageRenderEvent extends com.apple.android.music.figarometrics.events.NetworkEvent {
    private static java.lang.String BLOCKING_DATA_REQUEST_START_TIME = "blockingDataRequestStartTime";
    private static java.lang.String DATA_PARSE_END = "primaryDataParseEndTime";
    private static java.lang.String DATA_PARSE_START = "primaryDataParseStartTime";
    private static java.lang.String DATA_REQUEST_END = "primaryDataResponseEndTime";
    private static java.lang.String DATA_REQUEST_START = "primaryDataRequestStartTime";
    private static java.lang.String IS_APP_LAUNCH = "isAppLaunch";
    private static java.lang.String IS_CACHED = "isPrimaryDataResponseCached";
    private static java.lang.String LOADER_PAGE_APPEAR_TIME = "interstitialPageAppearTime";
    private static java.lang.String PAGE_LOADED = "pageEndTime";
    private static java.lang.String PAGE_STARTED = "pageRequestTime";
    private static java.lang.String RESOURCE_REQUEST_END = "resourceRequestEndTime";
    private static java.lang.String RESOURCE_REQUEST_START = "resourceRequestStartTime";
    private java.util.ArrayList<com.apple.android.music.figarometrics.events.PageRenderEvent.BlockingData> blockingDataArray;
    private long blockingDataRequestStartTime;
    private long interstitialPageAppearTime;
    private boolean isAppLaunch;
    private boolean isPrimaryDataResponseCached;
    private long pageEndTime;
    private long pageRequestTime;
    private long primaryDataParseEndTime;
    private long primaryDataParseStartTime;
    private long primaryDataRequestStartTime;
    private long primaryDataResponseEndTime;
    private long resourceRequestEndTime;
    private long resourceRequestStartTime;

    /* JADX INFO: compiled from: MusicApp */
    public class BlockingData {
        boolean isResponseCached;
        long parseEndTime;
        long parseStartTime;
        long requestStartTime;
        long responseEndTime;
        long responseStartTime;
        final /* synthetic */ com.apple.android.music.figarometrics.events.PageRenderEvent this$0;

        public BlockingData(com.apple.android.music.figarometrics.events.PageRenderEvent r3) {
                r2 = this;
                r2.this$0 = r3
                r2.<init>()
                r0 = -1
                r2.requestStartTime = r0
                r2.responseStartTime = r0
                r2.responseEndTime = r0
                r2.parseStartTime = r0
                r2.parseEndTime = r0
                return
        }
    }

    public PageRenderEvent(N8.q r3) {
            r2 = this;
            com.apple.android.music.figarometrics.events.Event$EventType r0 = com.apple.android.music.figarometrics.events.Event.EventType.pageRender
            r2.<init>(r0, r3)
            r0 = 0
            r2.isAppLaunch = r0
            r0 = -1
            r2.pageRequestTime = r0
            r2.pageEndTime = r0
            r2.interstitialPageAppearTime = r0
            r2.primaryDataRequestStartTime = r0
            r2.primaryDataResponseEndTime = r0
            r2.primaryDataParseStartTime = r0
            r2.primaryDataParseEndTime = r0
            r2.resourceRequestStartTime = r0
            r2.resourceRequestEndTime = r0
            r2.blockingDataRequestStartTime = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PROVIDER: "
            r0.<init>(r1)
            java.lang.String r3 = r3.getMetricPageId()
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.logEventData(r3)
            return
    }

    private java.lang.String getDate(long r2) {
            r1 = this;
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat
            java.lang.String r0 = "MMM dd HH:mm:ss.SSS"
            r1.<init>(r0)
            java.util.Date r0 = new java.util.Date
            r0.<init>(r2)
            java.lang.String r1 = r1.format(r0)
            return r1
    }

    private void logEventData(java.lang.String r1) {
            r0 = this;
            java.lang.String r1 = r0.getPage()
            if (r1 == 0) goto L9
            r0.getPage()
        L9:
            return
    }

    public void addBlockingData(com.apple.android.music.figarometrics.events.PageRenderEvent.BlockingData r2) {
            r1 = this;
            java.util.ArrayList<com.apple.android.music.figarometrics.events.PageRenderEvent$BlockingData> r0 = r1.blockingDataArray
            if (r0 != 0) goto Lb
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.blockingDataArray = r0
        Lb:
            java.util.ArrayList<com.apple.android.music.figarometrics.events.PageRenderEvent$BlockingData> r1 = r1.blockingDataArray
            r1.add(r2)
            return
    }

    public void collectData() {
            r9 = this;
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            java.lang.String r1 = "topic"
            java.lang.String r2 = "xp_amp_music_perf"
            r0.put(r1, r2)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            java.lang.String r1 = com.apple.android.music.figarometrics.events.PageRenderEvent.IS_CACHED
            boolean r2 = r9.isPrimaryDataResponseCached
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.put(r1, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = com.apple.android.music.figarometrics.events.PageRenderEvent.IS_CACHED
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            boolean r2 = r9.isPrimaryDataResponseCached
            if (r2 == 0) goto L2c
            java.lang.String r2 = "true"
            goto L2e
        L2c:
            java.lang.String r2 = "false"
        L2e:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r9.logEventData(r0)
            long r2 = r9.interstitialPageAppearTime
            r4 = -1
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L68
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            java.lang.String r6 = com.apple.android.music.figarometrics.events.PageRenderEvent.LOADER_PAGE_APPEAR_TIME
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.put(r6, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = com.apple.android.music.figarometrics.events.PageRenderEvent.LOADER_PAGE_APPEAR_TIME
            r0.append(r2)
            r0.append(r1)
            long r2 = r9.interstitialPageAppearTime
            java.lang.String r2 = r9.getDate(r2)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r9.logEventData(r0)
        L68:
            long r2 = r9.pageRequestTime
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L96
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            java.lang.String r6 = com.apple.android.music.figarometrics.events.PageRenderEvent.PAGE_STARTED
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.put(r6, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = com.apple.android.music.figarometrics.events.PageRenderEvent.PAGE_STARTED
            r0.append(r2)
            r0.append(r1)
            long r2 = r9.pageRequestTime
            java.lang.String r2 = r9.getDate(r2)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r9.logEventData(r0)
        L96:
            long r2 = r9.pageEndTime
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto Lc4
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            java.lang.String r6 = com.apple.android.music.figarometrics.events.PageRenderEvent.PAGE_LOADED
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.put(r6, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = com.apple.android.music.figarometrics.events.PageRenderEvent.PAGE_LOADED
            r0.append(r2)
            r0.append(r1)
            long r2 = r9.pageEndTime
            java.lang.String r2 = r9.getDate(r2)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r9.logEventData(r0)
        Lc4:
            long r2 = r9.primaryDataRequestStartTime
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto Lf2
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            java.lang.String r6 = com.apple.android.music.figarometrics.events.PageRenderEvent.DATA_REQUEST_START
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.put(r6, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = com.apple.android.music.figarometrics.events.PageRenderEvent.DATA_REQUEST_START
            r0.append(r2)
            r0.append(r1)
            long r2 = r9.primaryDataRequestStartTime
            java.lang.String r2 = r9.getDate(r2)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r9.logEventData(r0)
        Lf2:
            long r2 = r9.primaryDataResponseEndTime
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L120
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            java.lang.String r6 = com.apple.android.music.figarometrics.events.PageRenderEvent.DATA_REQUEST_END
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.put(r6, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = com.apple.android.music.figarometrics.events.PageRenderEvent.DATA_REQUEST_END
            r0.append(r2)
            r0.append(r1)
            long r2 = r9.primaryDataResponseEndTime
            java.lang.String r2 = r9.getDate(r2)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r9.logEventData(r0)
        L120:
            long r2 = r9.primaryDataParseStartTime
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L14e
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            java.lang.String r6 = com.apple.android.music.figarometrics.events.PageRenderEvent.DATA_PARSE_START
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.put(r6, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = com.apple.android.music.figarometrics.events.PageRenderEvent.DATA_PARSE_START
            r0.append(r2)
            r0.append(r1)
            long r2 = r9.primaryDataParseStartTime
            java.lang.String r2 = r9.getDate(r2)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r9.logEventData(r0)
        L14e:
            long r2 = r9.primaryDataParseEndTime
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L17c
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            java.lang.String r6 = com.apple.android.music.figarometrics.events.PageRenderEvent.DATA_PARSE_END
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.put(r6, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = com.apple.android.music.figarometrics.events.PageRenderEvent.DATA_PARSE_END
            r0.append(r2)
            r0.append(r1)
            long r2 = r9.primaryDataParseEndTime
            java.lang.String r2 = r9.getDate(r2)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r9.logEventData(r0)
        L17c:
            long r2 = r9.resourceRequestStartTime
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L1aa
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            java.lang.String r6 = com.apple.android.music.figarometrics.events.PageRenderEvent.RESOURCE_REQUEST_START
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.put(r6, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = com.apple.android.music.figarometrics.events.PageRenderEvent.RESOURCE_REQUEST_START
            r0.append(r2)
            r0.append(r1)
            long r2 = r9.resourceRequestStartTime
            java.lang.String r2 = r9.getDate(r2)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r9.logEventData(r0)
        L1aa:
            long r2 = r9.resourceRequestEndTime
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L1d8
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            java.lang.String r6 = com.apple.android.music.figarometrics.events.PageRenderEvent.RESOURCE_REQUEST_END
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.put(r6, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = com.apple.android.music.figarometrics.events.PageRenderEvent.RESOURCE_REQUEST_END
            r0.append(r2)
            r0.append(r1)
            long r2 = r9.resourceRequestEndTime
            java.lang.String r2 = r9.getDate(r2)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r9.logEventData(r0)
        L1d8:
            long r2 = r9.blockingDataRequestStartTime
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L206
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            java.lang.String r6 = com.apple.android.music.figarometrics.events.PageRenderEvent.BLOCKING_DATA_REQUEST_START_TIME
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.put(r6, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = com.apple.android.music.figarometrics.events.PageRenderEvent.BLOCKING_DATA_REQUEST_START_TIME
            r0.append(r2)
            r0.append(r1)
            long r1 = r9.blockingDataRequestStartTime
            java.lang.String r1 = r9.getDate(r1)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r9.logEventData(r0)
        L206:
            java.util.ArrayList<com.apple.android.music.figarometrics.events.PageRenderEvent$BlockingData> r0 = r9.blockingDataArray
            if (r0 == 0) goto L2c7
            int r0 = r0.size()
            if (r0 <= 0) goto L2c7
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList<com.apple.android.music.figarometrics.events.PageRenderEvent$BlockingData> r1 = r9.blockingDataArray
            java.util.Iterator r1 = r1.iterator()
        L21b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L286
            java.lang.Object r2 = r1.next()
            com.apple.android.music.figarometrics.events.PageRenderEvent$BlockingData r2 = (com.apple.android.music.figarometrics.events.PageRenderEvent.BlockingData) r2
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            boolean r6 = r2.isResponseCached
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            java.lang.String r7 = "isResponseCached"
            r3.put(r7, r6)
            long r6 = r2.requestStartTime
            int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r8 == 0) goto L246
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.String r7 = "requestStartTime"
            r3.put(r7, r6)
        L246:
            long r6 = r2.responseStartTime
            int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r8 == 0) goto L255
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.String r7 = "responseStartTime"
            r3.put(r7, r6)
        L255:
            long r6 = r2.responseEndTime
            int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r8 == 0) goto L264
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.String r7 = "responseEndTime"
            r3.put(r7, r6)
        L264:
            long r6 = r2.parseStartTime
            int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r8 == 0) goto L273
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.String r7 = "parseStartTime"
            r3.put(r7, r6)
        L273:
            long r6 = r2.parseEndTime
            int r2 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r2 == 0) goto L282
            java.lang.Long r2 = java.lang.Long.valueOf(r6)
            java.lang.String r6 = "parseEndTime"
            r3.put(r6, r2)
        L282:
            r0.add(r3)
            goto L21b
        L286:
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r9.eventData
            java.lang.String r2 = "blockingData"
            r1.put(r2, r0)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            int r1 = r9.getNumberOfCores()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "cores"
            r0.put(r2, r1)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            java.lang.String[] r1 = android.os.Build.SUPPORTED_ABIS
            r2 = 0
            r1 = r1[r2]
            java.lang.String r2 = "abi"
            r0.put(r2, r1)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            java.lang.String r1 = "application-state"
            java.lang.String r2 = r9.getApplicationState()
            r0.put(r1, r2)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            java.lang.String r1 = "device-state"
            java.lang.String r2 = r9.getDeviceState()
            r0.put(r1, r2)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            java.util.Map r1 = r9.getNetworkCapabilities()
            r0.putAll(r1)
        L2c7:
            boolean r0 = r9.isAppLaunch
            if (r0 == 0) goto L2d4
            java.util.HashMap<java.lang.String, java.lang.Object> r9 = r9.eventData
            java.lang.String r0 = com.apple.android.music.figarometrics.events.PageRenderEvent.IS_APP_LAUNCH
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r9.put(r0, r1)
        L2d4:
            return
    }

    public void setAppLaunch(boolean r1) {
            r0 = this;
            r0.isAppLaunch = r1
            return
    }

    public void setBlockingDataRequestStartTime(long r1) {
            r0 = this;
            r0.blockingDataRequestStartTime = r1
            return
    }

    public void setInterstitialPageAppearTime(long r1) {
            r0 = this;
            r0.interstitialPageAppearTime = r1
            return
    }

    public void setPageEndTime(long r1) {
            r0 = this;
            r0.pageEndTime = r1
            return
    }

    public void setPageRequestTime(long r1) {
            r0 = this;
            r0.pageRequestTime = r1
            return
    }

    public void setPrimaryDataParseEndTime(long r1) {
            r0 = this;
            r0.primaryDataParseEndTime = r1
            return
    }

    public void setPrimaryDataParseStartTime(long r1) {
            r0 = this;
            r0.primaryDataParseStartTime = r1
            return
    }

    public void setPrimaryDataRequestStartTime(long r1) {
            r0 = this;
            r0.primaryDataRequestStartTime = r1
            return
    }

    public void setPrimaryDataResponseCached(boolean r1) {
            r0 = this;
            r0.isPrimaryDataResponseCached = r1
            return
    }

    public void setPrimaryDataResponseEndTime(long r1) {
            r0 = this;
            r0.primaryDataResponseEndTime = r1
            return
    }

    public void setResourceRequestEndTime(long r1) {
            r0 = this;
            r0.resourceRequestEndTime = r1
            return
    }

    public void setResourceRequestStartTime(long r1) {
            r0 = this;
            r0.resourceRequestStartTime = r1
            return
    }
}
