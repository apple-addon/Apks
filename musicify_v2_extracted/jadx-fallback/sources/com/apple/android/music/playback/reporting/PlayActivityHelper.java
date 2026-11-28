package com.apple.android.music.playback.reporting;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayActivityHelper {
    private static final int INDENT_SPACES = 2;
    private static final java.lang.String PAF_FILE = "paflogs.json";
    private static final java.lang.String PAF_FOLDER = "PAF";
    private static final java.lang.String TAG = "PlayActivityHelper";
    private static com.apple.android.music.playback.player.MediaPlayerContext playerContext;
    private final com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder eventRecorder;
    private com.apple.android.music.playback.reporting.PlayActivityEventsDataBase eventsDatabase;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum PafAudioQuality extends java.lang.Enum<com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality> {
        private static final /* synthetic */ com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality[] $VALUES = null;
        public static final com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality HIGH_EFFICENCY = null;
        public static final com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality HIGH_QUALITY = null;
        public static final com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality HIGH_RESOLUTION_LOSSLESS = null;
        public static final com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality LOSSLESS = null;
        public static final com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality UNKNOWN_QUALITY = null;
        private int index;

        private static /* synthetic */ com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality[] $values() {
                com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r0 = com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.UNKNOWN_QUALITY
                com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r1 = com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.HIGH_EFFICENCY
                com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r2 = com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.HIGH_QUALITY
                com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r3 = com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.LOSSLESS
                com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r4 = com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.HIGH_RESOLUTION_LOSSLESS
                com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality[] r0 = new com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality[]{r0, r1, r2, r3, r4}
                return r0
        }

        static {
                com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r0 = new com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality
                java.lang.String r1 = "UNKNOWN_QUALITY"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.UNKNOWN_QUALITY = r0
                com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r0 = new com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality
                java.lang.String r1 = "HIGH_EFFICENCY"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.HIGH_EFFICENCY = r0
                com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r0 = new com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality
                java.lang.String r1 = "HIGH_QUALITY"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.HIGH_QUALITY = r0
                com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r0 = new com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality
                java.lang.String r1 = "LOSSLESS"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.LOSSLESS = r0
                com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r0 = new com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality
                java.lang.String r1 = "HIGH_RESOLUTION_LOSSLESS"
                r2 = 4
                r0.<init>(r1, r2, r2)
                com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.HIGH_RESOLUTION_LOSSLESS = r0
                com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality[] r0 = $values()
                com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.$VALUES = r0
                return
        }

        private PafAudioQuality(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.index = r3
                return
        }

        public static /* bridge */ /* synthetic */ int a(com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality r0) {
                int r0 = r0.index
                return r0
        }

        public static com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality> r0 = com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r1 = (com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality) r1
                return r1
        }

        public static com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality[] values() {
                com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality[] r0 = com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality[] r0 = (com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality[]) r0
                return r0
        }
    }

    public PlayActivityHelper(com.apple.android.music.playback.player.MediaPlayerContext r2) {
            r1 = this;
            r1.<init>()
            com.apple.android.music.playback.reporting.PlayActivityHelper.playerContext = r2
            com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r0 = new com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder
            r0.<init>()
            r1.eventRecorder = r0
            com.apple.android.music.playback.reporting.PlayActivityEventsDataBase r0 = new com.apple.android.music.playback.reporting.PlayActivityEventsDataBase
            r0.<init>(r2)
            r1.eventsDatabase = r0
            return
    }

    private static void add(java.util.Map<java.lang.String, java.lang.Object> r0, java.lang.String r1, java.lang.Boolean r2, org.json.JSONObject r3) {
            if (r2 == 0) goto L8
            r0.put(r1, r2)
            writeKeyValueInJsonObject(r3, r1, r2)
        L8:
            return
    }

    private static void add(java.util.Map<java.lang.String, java.lang.Object> r0, java.lang.String r1, java.lang.Integer r2, org.json.JSONObject r3) {
            if (r2 == 0) goto L8
            r0.put(r1, r2)
            writeKeyValueInJsonObject(r3, r1, r2)
        L8:
            return
    }

    private static void add(java.util.Map<java.lang.String, java.lang.Object> r0, java.lang.String r1, java.lang.Long r2, org.json.JSONObject r3) {
            if (r2 == 0) goto L8
            r0.put(r1, r2)
            writeKeyValueInJsonObject(r3, r1, r2)
        L8:
            return
    }

    private static void add(java.util.Map<java.lang.String, java.lang.Object> r0, java.lang.String r1, java.lang.String r2, org.json.JSONObject r3) {
            if (r2 == 0) goto L8
            r0.put(r1, r2)
            writeKeyValueInJsonObject(r3, r1, r2)
        L8:
            return
    }

    private static void addContainerIds(com.apple.android.music.playback.reporting.PlayActivityEvent r7, java.util.Map<java.lang.String, java.lang.Object> r8, org.json.JSONObject r9) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            if (r9 == 0) goto Ld
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            goto Le
        Ld:
            r1 = 0
        Le:
            int r2 = r7.containerType
            if (r2 == 0) goto Ld9
            r3 = 1
            r4 = 2
            if (r2 == r3) goto L88
            r5 = 0
            if (r2 == r4) goto L58
            r3 = 3
            if (r2 == r3) goto L3f
            r3 = 4
            if (r2 == r3) goto L32
            r3 = 5
            if (r2 == r3) goto L25
            goto Lc6
        L25:
            long r2 = r7.containerAdamId
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r3 = "season-id"
            add(r0, r3, r2, r1)
            goto Lc6
        L32:
            long r2 = r7.containerAdamId
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r3 = "artist-adam-id"
            add(r0, r3, r2, r1)
            goto Lc6
        L3f:
            long r2 = r7.containerAdamId
            int r4 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r4 == 0) goto L4e
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r3 = "album-adam-id"
            add(r0, r3, r2, r1)
        L4e:
            java.lang.String r2 = r7.containerCloudAlbumId
            if (r2 == 0) goto Lc6
            java.lang.String r3 = "cloud-album-id"
            add(r0, r3, r2, r1)
            goto Lc6
        L58:
            long r2 = r7.playlistCloudId
            int r4 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r4 == 0) goto L67
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r3 = "cloud-playlist-id"
            add(r0, r3, r2, r1)
        L67:
            java.lang.String r2 = r7.playlistGlobalId
            if (r2 == 0) goto L78
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L78
            java.lang.String r2 = "global-playlist-id"
            java.lang.String r3 = r7.playlistGlobalId
            add(r0, r2, r3, r1)
        L78:
            java.lang.String r2 = r7.playlistVersionHash
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto Lc6
            java.lang.String r2 = "playlist-version-hash"
            java.lang.String r3 = r7.playlistVersionHash
            add(r0, r2, r3, r1)
            goto Lc6
        L88:
            java.lang.String r2 = "station-id"
            java.lang.String r3 = r7.stationId
            add(r0, r2, r3, r1)
            java.lang.String r2 = r7.stationHash
            if (r2 == 0) goto Lc6
            int r3 = r7.eventType
            if (r3 == r4) goto L9c
            java.lang.String r3 = "station-hash"
            add(r0, r3, r2, r1)
        L9c:
            java.lang.String r2 = r7.stationId
            if (r2 == 0) goto Lc6
            java.lang.String r2 = r2.toLowerCase()
            java.lang.String r3 = "st."
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto Lc6
            java.util.Scanner r2 = new java.util.Scanner     // Catch: java.util.NoSuchElementException -> Lc6
            java.lang.String r3 = r7.stationId     // Catch: java.util.NoSuchElementException -> Lc6
            r2.<init>(r3)     // Catch: java.util.NoSuchElementException -> Lc6
            java.lang.String r3 = "\\D+"
            java.util.Scanner r2 = r2.useDelimiter(r3)     // Catch: java.util.NoSuchElementException -> Lc6
            long r2 = r2.nextLong()     // Catch: java.util.NoSuchElementException -> Lc6
            java.lang.String r4 = "station-personalized-id"
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.util.NoSuchElementException -> Lc6
            add(r0, r4, r2, r1)     // Catch: java.util.NoSuchElementException -> Lc6
        Lc6:
            int r7 = r7.containerType
            if (r7 == 0) goto Ld9
            java.lang.String r7 = "container-ids"
            r8.put(r7, r0)
            if (r9 == 0) goto Ld9
            r9.put(r7, r1)     // Catch: org.json.JSONException -> Ld5
            goto Ld9
        Ld5:
            r7 = move-exception
            r7.printStackTrace()
        Ld9:
            return
    }

    private static void addIds(com.apple.android.music.playback.reporting.PlayActivityEvent r16, java.util.Map<java.lang.String, java.lang.Object> r17, org.json.JSONObject r18) {
            r0 = r16
            r1 = r18
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            long r3 = r0.itemSubscriptionId
            java.lang.Long r5 = java.lang.Long.valueOf(r3)
            long r6 = r0.itemCloudId
            java.lang.Long r8 = java.lang.Long.valueOf(r6)
            if (r1 == 0) goto L1d
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>()
            goto L1e
        L1d:
            r9 = 0
        L1e:
            int r10 = r0.containerType
            r11 = 1
            r12 = 0
            if (r10 != r11) goto L2b
            java.lang.String r3 = "radio-adam-id"
            add(r2, r3, r5, r9)
            goto L61
        L2b:
            int r10 = r0.itemType
            r14 = 8
            if (r10 != r14) goto L37
            java.lang.String r3 = "auc-adam-id"
            add(r2, r3, r5, r9)
            goto L61
        L37:
            r14 = 11
            if (r10 != r14) goto L40
            java.lang.String r10 = "show-adam-id"
            add(r2, r10, r5, r9)
        L40:
            long r14 = r0.itemPurchaseId
            int r10 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r10 == 0) goto L4f
            java.lang.Long r10 = java.lang.Long.valueOf(r14)
            java.lang.String r14 = "purchased-adam-id"
            add(r2, r14, r10, r9)
        L4f:
            int r3 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r3 == 0) goto L58
            java.lang.String r3 = "subscription-adam-id"
            add(r2, r3, r5, r9)
        L58:
            int r3 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r3 == 0) goto L61
            java.lang.String r3 = "cloud-id"
            add(r2, r3, r8, r9)
        L61:
            int r3 = r0.eventType
            r4 = 2
            if (r3 != r4) goto L6f
            java.lang.String r3 = r0.itemLyricsId
            if (r3 == 0) goto L6f
            java.lang.String r4 = "lyric-id"
            add(r2, r4, r3, r9)
        L6f:
            long r3 = r0.reportingAdamId
            int r5 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r5 == 0) goto L82
            int r0 = r0.containerType
            if (r0 == r11) goto L82
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            java.lang.String r3 = "reporting-adam-id"
            add(r2, r3, r0, r9)
        L82:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L99
            java.lang.String r0 = "ids"
            r3 = r17
            r3.put(r0, r2)
            if (r1 == 0) goto L99
            r1.put(r0, r9)     // Catch: org.json.JSONException -> L95
            return
        L95:
            r0 = move-exception
            r0.printStackTrace()
        L99:
            return
    }

    public static void completePAFLog() {
            lb.a r0 = Oc.c.h()
            boolean r0 = r0.m()
            if (r0 == 0) goto L8e
            com.apple.android.music.playback.player.MediaPlayerContext r0 = com.apple.android.music.playback.reporting.PlayActivityHelper.playerContext
            if (r0 == 0) goto L8e
            android.content.Context r0 = r0.getApplicationContext()
            java.io.File r0 = r0.getFilesDir()
            java.lang.String r0 = r0.getAbsolutePath()
            java.io.File r1 = new java.io.File
            java.lang.StringBuilder r0 = G3.f.c(r0)
            java.lang.String r2 = java.io.File.separator
            java.lang.String r3 = "PAF"
            java.lang.String r0 = J3.B.a(r0, r2, r3)
            r1.<init>(r0)
            r1.mkdirs()
            java.io.File r0 = new java.io.File
            java.lang.String r2 = "paflogs.json"
            r0.<init>(r1, r2)
            java.io.File r2 = new java.io.File
            java.lang.String r3 = "completedpaflogs.json"
            r2.<init>(r1, r3)
            java.util.Scanner r1 = new java.util.Scanner     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L87
            r1.<init>(r0)     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L87
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L87
            r3 = 1
            r0.<init>(r2, r3)     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L87
            java.io.PrintWriter r2 = new java.io.PrintWriter     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L87
            r2.<init>(r0)     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L87
        L4c:
            boolean r4 = r1.hasNextLine()     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L87
            if (r4 == 0) goto L73
            java.lang.String r4 = r1.nextLine()     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L87
            boolean r5 = r1.hasNextLine()     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L87
            if (r5 != 0) goto L66
            int r5 = r4.length()     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L87
            int r5 = r5 - r3
            r6 = 0
            java.lang.String r4 = r4.substring(r6, r5)     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L87
        L66:
            java.io.PrintWriter r4 = r2.append(r4)     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L87
            java.lang.String r5 = "\r\n"
            r4.append(r5)     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L87
            r2.flush()     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L87
            goto L4c
        L73:
            java.lang.String r1 = "]\r}"
            r2.append(r1)     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L87
            r2.flush()     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L87
            r2.close()     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L87
            r0.close()     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L87
            return
        L82:
            r0 = move-exception
            r0.printStackTrace()
            goto L8e
        L87:
            r0 = move-exception
            r0.printStackTrace()
            r0.getMessage()
        L8e:
            return
    }

    private java.util.Map<java.lang.String, java.lang.Object> createEventPayload(java.util.List<com.apple.android.music.playback.reporting.PlayActivityEvent> r32, java.lang.String r33) {
            r31 = this;
            java.lang.String r0 = "audio-quality-targeted"
            java.lang.String r1 = "audio-quality-provided"
            java.lang.String r2 = "play-mode"
            java.lang.String r3 = "Android/"
            java.lang.String r4 = " "
            java.lang.String r5 = "timed-metadata"
            java.lang.String r6 = "track-info"
            java.lang.String r7 = "reco-data"
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            java.util.ArrayList r9 = new java.util.ArrayList
            int r10 = r32.size()
            r9.<init>(r10)
            long r10 = java.lang.System.currentTimeMillis()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r13 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r13 = r13.isPAFWriteToFileEnabled()
            Oc.c.h()     // Catch: org.json.JSONException -> L4b4
            java.lang.String r14 = p243lb.a.j()     // Catch: org.json.JSONException -> L4b4
            lb.a r15 = Oc.c.h()     // Catch: org.json.JSONException -> L4b4
            r15.a()     // Catch: org.json.JSONException -> L4b4
            java.util.Iterator r15 = r32.iterator()     // Catch: org.json.JSONException -> L4b4
            r16 = r13
            r17 = 0
        L45:
            boolean r18 = r15.hasNext()     // Catch: org.json.JSONException -> L4b4
            java.lang.String r13 = "User-Agent"
            r19 = r15
            java.lang.String r15 = "X-Dsid"
            r20 = r8
            java.lang.String r8 = "X-Guid"
            if (r18 == 0) goto L466
            java.lang.Object r18 = r19.next()     // Catch: org.json.JSONException -> L79
            r21 = r12
            r12 = r18
            com.apple.android.music.playback.reporting.PlayActivityEvent r12 = (com.apple.android.music.playback.reporting.PlayActivityEvent) r12     // Catch: org.json.JSONException -> L79
            if (r16 == 0) goto L7e
            r18 = r13
            org.json.JSONObject r13 = new org.json.JSONObject     // Catch: org.json.JSONException -> L79
            r13.<init>()     // Catch: org.json.JSONException -> L79
            r22 = r15
            java.lang.String r15 = "reportUrl"
            r23 = r8
            r8 = r33
            r13.put(r15, r8)     // Catch: org.json.JSONException -> L79
            java.lang.String r15 = "httpRequestTime"
            r13.put(r15, r10)     // Catch: org.json.JSONException -> L79
            goto L88
        L79:
            r0 = move-exception
            r2 = r20
            goto L4b6
        L7e:
            r23 = r8
            r18 = r13
            r22 = r15
            r8 = r33
            r13 = r17
        L88:
            java.util.HashMap r15 = new java.util.HashMap     // Catch: org.json.JSONException -> L79
            r15.<init>()     // Catch: org.json.JSONException -> L79
            java.lang.String r8 = "event-type"
            r24 = r10
            int r10 = r12.eventType     // Catch: org.json.JSONException -> L79
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: org.json.JSONException -> L79
            add(r15, r8, r10, r13)     // Catch: org.json.JSONException -> L79
            addIds(r12, r15, r13)     // Catch: org.json.JSONException -> L79
            addContainerIds(r12, r15, r13)     // Catch: org.json.JSONException -> L79
            int r8 = r12.eventType     // Catch: org.json.JSONException -> L79
            r10 = 1
            if (r8 != r10) goto Lb0
            java.lang.String r8 = "event-reason-hint-type"
            int r11 = r12.eventReasonHintType     // Catch: org.json.JSONException -> L79
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch: org.json.JSONException -> L79
            add(r15, r8, r11, r13)     // Catch: org.json.JSONException -> L79
        Lb0:
            java.lang.String r8 = "container-type"
            int r11 = r12.containerType     // Catch: org.json.JSONException -> L79
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch: org.json.JSONException -> L79
            add(r15, r8, r11, r13)     // Catch: org.json.JSONException -> L79
            java.lang.String r8 = "device-name"
            java.lang.String r11 = r31.getDeviceName()     // Catch: org.json.JSONException -> L79
            add(r15, r8, r11, r13)     // Catch: org.json.JSONException -> L79
            long r10 = r12.itemDuration     // Catch: org.json.JSONException -> L79
            r26 = 0
            int r17 = (r10 > r26 ? 1 : (r10 == r26 ? 0 : -1))
            r8 = 2
            if (r17 > 0) goto Ld4
            r27 = r10
            int r10 = r12.eventType     // Catch: org.json.JSONException -> L79
            if (r10 != r8) goto Ldf
            goto Ld6
        Ld4:
            r27 = r10
        Ld6:
            java.lang.String r10 = "media-duration-in-milliseconds"
            java.lang.Long r11 = java.lang.Long.valueOf(r27)     // Catch: org.json.JSONException -> L79
            add(r15, r10, r11, r13)     // Catch: org.json.JSONException -> L79
        Ldf:
            int r10 = r12.eventType     // Catch: org.json.JSONException -> L79
            r11 = 1
            if (r10 == r11) goto Lf1
            java.lang.String r10 = "end-position-in-milliseconds"
            r11 = r9
            long r8 = r12.itemEndPosition     // Catch: org.json.JSONException -> L79
            java.lang.Long r8 = java.lang.Long.valueOf(r8)     // Catch: org.json.JSONException -> L79
            add(r15, r10, r8, r13)     // Catch: org.json.JSONException -> L79
            goto Lf2
        Lf1:
            r11 = r9
        Lf2:
            int r8 = r12.eventType     // Catch: org.json.JSONException -> L79
            r9 = 1
            if (r8 == r9) goto L105
            r9 = 2
            if (r8 == r9) goto L105
            java.lang.String r8 = "end-reason-type"
            int r9 = r12.eventEndReasonType     // Catch: org.json.JSONException -> L79
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: org.json.JSONException -> L79
            add(r15, r8, r9, r13)     // Catch: org.json.JSONException -> L79
        L105:
            java.lang.String r8 = "feature-name"
            java.lang.String r9 = r12.featureName     // Catch: org.json.JSONException -> L79
            add(r15, r8, r9, r13)     // Catch: org.json.JSONException -> L79
            java.lang.String r8 = "media-type"
            int r9 = r12.itemMediaType     // Catch: org.json.JSONException -> L79
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: org.json.JSONException -> L79
            add(r15, r8, r9, r13)     // Catch: org.json.JSONException -> L79
            java.lang.String r8 = "milliseconds-since-play"
            long r9 = r12.timestamp     // Catch: org.json.JSONException -> L79
            long r9 = r24 - r9
            java.lang.Long r9 = java.lang.Long.valueOf(r9)     // Catch: org.json.JSONException -> L79
            add(r15, r8, r9, r13)     // Catch: org.json.JSONException -> L79
            java.lang.String r8 = "offline"
            boolean r9 = r12.offline     // Catch: org.json.JSONException -> L79
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)     // Catch: org.json.JSONException -> L79
            add(r15, r8, r9, r13)     // Catch: org.json.JSONException -> L79
            java.lang.String r8 = "source-type"
            r9 = 0
            java.lang.Integer r10 = java.lang.Integer.valueOf(r9)     // Catch: org.json.JSONException -> L79
            add(r15, r8, r10, r13)     // Catch: org.json.JSONException -> L79
            java.lang.String r8 = "start-position-in-milliseconds"
            r27 = r9
            long r9 = r12.itemStartPosition     // Catch: org.json.JSONException -> L79
            java.lang.Long r9 = java.lang.Long.valueOf(r9)     // Catch: org.json.JSONException -> L79
            add(r15, r8, r9, r13)     // Catch: org.json.JSONException -> L79
            java.lang.String r8 = "type"
            int r9 = r12.itemType     // Catch: org.json.JSONException -> L79
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: org.json.JSONException -> L79
            add(r15, r8, r9, r13)     // Catch: org.json.JSONException -> L79
            int r8 = r12.itemType     // Catch: org.json.JSONException -> L79
            r9 = 9
            if (r8 == r9) goto L15a
            int r8 = r12.timeZoneOffset     // Catch: org.json.JSONException -> L79
            goto L15c
        L15a:
            r8 = r27
        L15c:
            java.lang.String r10 = "utc-offset-in-seconds"
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: org.json.JSONException -> L79
            add(r15, r10, r8, r13)     // Catch: org.json.JSONException -> L79
            java.lang.String r8 = "sb-enabled"
            boolean r10 = r12.subscriptionEnabled     // Catch: org.json.JSONException -> L79
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)     // Catch: org.json.JSONException -> L79
            add(r15, r8, r10, r13)     // Catch: org.json.JSONException -> L79
            java.lang.String r8 = "persistent-id"
            long r9 = r12.persistentId     // Catch: org.json.JSONException -> L79
            java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch: org.json.JSONException -> L79
            add(r15, r8, r9, r13)     // Catch: org.json.JSONException -> L79
            java.lang.String r8 = r12.recommendationId     // Catch: org.json.JSONException -> L79
            if (r8 == 0) goto L18f
            byte[] r8 = r8.getBytes()     // Catch: org.json.JSONException -> L79
            r15.put(r7, r8)     // Catch: org.json.JSONException -> L79
            java.lang.String r8 = r12.recommendationId     // Catch: org.json.JSONException -> L79
            byte[] r8 = r8.getBytes()     // Catch: org.json.JSONException -> L79
            writeKeyValueInJsonObject(r13, r7, r8)     // Catch: org.json.JSONException -> L79
        L18f:
            java.util.Map<?, ?> r8 = r12.trackInfo     // Catch: org.json.JSONException -> L79
            if (r8 == 0) goto L19b
            int r9 = r12.eventType     // Catch: org.json.JSONException -> L79
            r10 = 1
            if (r9 == r10) goto L19e
            if (r9 != 0) goto L19b
            goto L19e
        L19b:
            r29 = r7
            goto L1d6
        L19e:
            r15.put(r6, r8)     // Catch: org.json.JSONException -> L79
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch: org.json.JSONException -> L79
            r8.<init>()     // Catch: org.json.JSONException -> L79
            java.util.Map<?, ?> r9 = r12.trackInfo     // Catch: org.json.JSONException -> L79
            java.util.Set r9 = r9.entrySet()     // Catch: org.json.JSONException -> L79
            java.util.Iterator r9 = r9.iterator()     // Catch: org.json.JSONException -> L79
        L1b0:
            boolean r26 = r9.hasNext()     // Catch: org.json.JSONException -> L79
            if (r26 == 0) goto L1d1
            java.lang.Object r26 = r9.next()     // Catch: org.json.JSONException -> L79
            java.util.Map$Entry r26 = (java.util.Map.Entry) r26     // Catch: org.json.JSONException -> L79
            java.lang.Object r29 = r26.getKey()     // Catch: org.json.JSONException -> L79
            java.lang.String r10 = r29.toString()     // Catch: org.json.JSONException -> L79
            r29 = r7
            java.lang.Object r7 = r26.getValue()     // Catch: org.json.JSONException -> L79
            writeKeyValueInJsonObject(r8, r10, r7)     // Catch: org.json.JSONException -> L79
            r7 = r29
            r10 = 1
            goto L1b0
        L1d1:
            r29 = r7
            writeKeyValueInJsonObject(r13, r6, r8)     // Catch: org.json.JSONException -> L79
        L1d6:
            byte[] r7 = r12.timedMetadata     // Catch: org.json.JSONException -> L79
            if (r7 == 0) goto L1e6
            r15.put(r5, r7)     // Catch: org.json.JSONException -> L79
            byte[] r7 = r12.timedMetadata     // Catch: org.json.JSONException -> L79
            java.lang.String r7 = p384se.c.a(r7)     // Catch: org.json.JSONException -> L79
            writeKeyValueInJsonObject(r13, r5, r7)     // Catch: org.json.JSONException -> L79
        L1e6:
            if (r14 == 0) goto L247
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> L79
            r7.<init>()     // Catch: org.json.JSONException -> L79
            lb.a r8 = Oc.c.h()     // Catch: org.json.JSONException -> L79
            boolean r8 = r8.m()     // Catch: org.json.JSONException -> L79
            if (r8 == 0) goto L236
            java.lang.String[] r8 = r14.split(r4)     // Catch: org.json.JSONException -> L79
            int r9 = r8.length     // Catch: org.json.JSONException -> L79
            if (r9 <= 0) goto L231
            int r9 = r8.length     // Catch: org.json.JSONException -> L79
            r10 = r27
        L201:
            if (r10 >= r9) goto L231
            r26 = r5
            r5 = r8[r10]     // Catch: org.json.JSONException -> L79
            r30 = r6
            java.lang.String r6 = "model/"
            boolean r6 = r5.startsWith(r6)     // Catch: org.json.JSONException -> L79
            if (r6 == 0) goto L212
            goto L22a
        L212:
            boolean r6 = r5.startsWith(r3)     // Catch: org.json.JSONException -> L79
            if (r6 == 0) goto L21e
            java.lang.String r6 = "AAOS/"
            java.lang.String r5 = r5.replace(r3, r6)     // Catch: org.json.JSONException -> L79
        L21e:
            int r6 = r7.length()     // Catch: org.json.JSONException -> L79
            if (r6 <= 0) goto L227
            r7.append(r4)     // Catch: org.json.JSONException -> L79
        L227:
            r7.append(r5)     // Catch: org.json.JSONException -> L79
        L22a:
            int r10 = r10 + 1
            r5 = r26
            r6 = r30
            goto L201
        L231:
            r26 = r5
            r30 = r6
            goto L23d
        L236:
            r26 = r5
            r30 = r6
            r7.append(r14)     // Catch: org.json.JSONException -> L79
        L23d:
            java.lang.String r5 = "build-version"
            java.lang.String r6 = r7.toString()     // Catch: org.json.JSONException -> L79
            add(r15, r5, r6, r13)     // Catch: org.json.JSONException -> L79
            goto L24b
        L247:
            r26 = r5
            r30 = r6
        L24b:
            java.lang.String r5 = "private-enabled"
            boolean r6 = r12.privateEnabled     // Catch: org.json.JSONException -> L79
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: org.json.JSONException -> L79
            add(r15, r5, r6, r13)     // Catch: org.json.JSONException -> L79
            java.lang.String r5 = "store-front"
            java.lang.String r6 = r12.storeFrontId     // Catch: org.json.JSONException -> L79
            add(r15, r5, r6, r13)     // Catch: org.json.JSONException -> L79
            java.lang.String r5 = r12.clientAppPackageName     // Catch: org.json.JSONException -> L79
            if (r5 == 0) goto L277
            java.lang.String r6 = "com.apple.android.music"
            boolean r5 = r6.equals(r5)     // Catch: org.json.JSONException -> L79
            if (r5 != 0) goto L277
            java.lang.String r5 = "bundle-id"
            java.lang.String r6 = r12.clientAppPackageName     // Catch: org.json.JSONException -> L79
            add(r15, r5, r6, r13)     // Catch: org.json.JSONException -> L79
            java.lang.String r5 = "bundle-version"
            java.lang.String r6 = r12.clientAppVersion     // Catch: org.json.JSONException -> L79
            add(r15, r5, r6, r13)     // Catch: org.json.JSONException -> L79
        L277:
            java.lang.String r5 = "internal-build"
            java.lang.Boolean r6 = java.lang.Boolean.FALSE     // Catch: org.json.JSONException -> L79
            add(r15, r5, r6, r13)     // Catch: org.json.JSONException -> L79
            java.lang.String r5 = r12.debugInformation     // Catch: org.json.JSONException -> L79
            if (r5 == 0) goto L28d
            boolean r6 = r5.isEmpty()     // Catch: org.json.JSONException -> L79
            if (r6 != 0) goto L28d
            java.lang.String r6 = "debug"
            add(r15, r6, r5, r13)     // Catch: org.json.JSONException -> L79
        L28d:
            int r5 = r12.eventType     // Catch: org.json.JSONException -> L79
            r9 = 2
            if (r5 != r9) goto L2c5
            java.lang.String r5 = "display-type"
            long r6 = r12.displayType     // Catch: org.json.JSONException -> L79
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch: org.json.JSONException -> L79
            add(r15, r5, r6, r13)     // Catch: org.json.JSONException -> L79
            java.lang.String r5 = "lyric-language"
            java.lang.String r6 = r12.lyricsLanguage     // Catch: org.json.JSONException -> L79
            add(r15, r5, r6, r13)     // Catch: org.json.JSONException -> L79
            java.lang.String r5 = "user-preference-lyrics-syllable"
            int r6 = r12.userPreferenceLyricsSyllable     // Catch: org.json.JSONException -> L79
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: org.json.JSONException -> L79
            add(r15, r5, r6, r13)     // Catch: org.json.JSONException -> L79
            java.lang.String r5 = "display-translation"
            boolean r6 = r12.displayTranslation     // Catch: org.json.JSONException -> L79
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: org.json.JSONException -> L79
            add(r15, r5, r6, r13)     // Catch: org.json.JSONException -> L79
            java.lang.String r5 = "display-transliteration"
            boolean r6 = r12.displayTransliteration     // Catch: org.json.JSONException -> L79
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: org.json.JSONException -> L79
            add(r15, r5, r6, r13)     // Catch: org.json.JSONException -> L79
        L2c5:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> L79
            r5.<init>()     // Catch: org.json.JSONException -> L79
            java.util.Map<java.lang.String, java.lang.Integer> r6 = r12.playMode     // Catch: org.json.JSONException -> L79
            java.lang.String r7 = "auto-play-mode"
            java.lang.String r8 = "repeat-play-mode"
            java.lang.String r9 = "shuffle-play-mode"
            if (r6 == 0) goto L302
            boolean r6 = r6.isEmpty()     // Catch: org.json.JSONException -> L79
            if (r6 != 0) goto L302
            int r6 = r12.eventType     // Catch: org.json.JSONException -> L79
            r10 = 2
            if (r6 == r10) goto L302
            int r6 = r12.itemType     // Catch: org.json.JSONException -> L79
            r10 = 9
            if (r6 != r10) goto L2e6
            goto L302
        L2e6:
            java.util.Map<java.lang.String, java.lang.Integer> r6 = r12.playMode     // Catch: org.json.JSONException -> L79
            java.lang.Object r6 = r6.get(r9)     // Catch: org.json.JSONException -> L79
            writeKeyValueInJsonObject(r5, r9, r6)     // Catch: org.json.JSONException -> L79
            java.util.Map<java.lang.String, java.lang.Integer> r6 = r12.playMode     // Catch: org.json.JSONException -> L79
            java.lang.Object r6 = r6.get(r8)     // Catch: org.json.JSONException -> L79
            writeKeyValueInJsonObject(r5, r8, r6)     // Catch: org.json.JSONException -> L79
            java.util.Map<java.lang.String, java.lang.Integer> r6 = r12.playMode     // Catch: org.json.JSONException -> L79
            java.lang.Object r6 = r6.get(r7)     // Catch: org.json.JSONException -> L79
            writeKeyValueInJsonObject(r5, r7, r6)     // Catch: org.json.JSONException -> L79
            goto L332
        L302:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r27)     // Catch: org.json.JSONException -> L79
            writeKeyValueInJsonObject(r5, r9, r6)     // Catch: org.json.JSONException -> L79
            java.lang.Integer r6 = java.lang.Integer.valueOf(r27)     // Catch: org.json.JSONException -> L79
            writeKeyValueInJsonObject(r5, r8, r6)     // Catch: org.json.JSONException -> L79
            java.lang.Integer r6 = java.lang.Integer.valueOf(r27)     // Catch: org.json.JSONException -> L79
            writeKeyValueInJsonObject(r5, r7, r6)     // Catch: org.json.JSONException -> L79
            java.util.Map<java.lang.String, java.lang.Integer> r6 = r12.playMode     // Catch: org.json.JSONException -> L79
            java.lang.Integer r10 = java.lang.Integer.valueOf(r27)     // Catch: org.json.JSONException -> L79
            r6.put(r9, r10)     // Catch: org.json.JSONException -> L79
            java.util.Map<java.lang.String, java.lang.Integer> r6 = r12.playMode     // Catch: org.json.JSONException -> L79
            java.lang.Integer r9 = java.lang.Integer.valueOf(r27)     // Catch: org.json.JSONException -> L79
            r6.put(r8, r9)     // Catch: org.json.JSONException -> L79
            java.util.Map<java.lang.String, java.lang.Integer> r6 = r12.playMode     // Catch: org.json.JSONException -> L79
            java.lang.Integer r8 = java.lang.Integer.valueOf(r27)     // Catch: org.json.JSONException -> L79
            r6.put(r7, r8)     // Catch: org.json.JSONException -> L79
        L332:
            java.util.Map<java.lang.String, java.lang.Integer> r6 = r12.playMode     // Catch: org.json.JSONException -> L79
            r15.put(r2, r6)     // Catch: org.json.JSONException -> L79
            writeKeyValueInJsonObject(r13, r2, r5)     // Catch: org.json.JSONException -> L79
            com.apple.android.music.playback.player.MediaPlayerContext r5 = com.apple.android.music.playback.reporting.PlayActivityHelper.playerContext     // Catch: org.json.JSONException -> L79
            boolean r5 = r5.isHlsStreamingEnabled()     // Catch: org.json.JSONException -> L79
            if (r5 == 0) goto L3f0
            int r5 = r12.itemType     // Catch: org.json.JSONException -> L79
            r10 = 9
            if (r5 == r10) goto L3f0
            r6 = 8
            if (r5 == r6) goto L3f0
            r6 = 10
            if (r5 == r6) goto L3f0
            r6 = 11
            if (r5 == r6) goto L3f0
            r5 = r31
            boolean r6 = r5.isOasisTrack(r12)     // Catch: org.json.JSONException -> L79
            if (r6 == 0) goto L3f2
            int r6 = r12.eventType     // Catch: org.json.JSONException -> L79
            if (r6 != 0) goto L3f2
            java.util.Map<java.lang.String, java.lang.Object> r6 = r12.audioQualityProvided     // Catch: org.json.JSONException -> L79
            r15.put(r1, r6)     // Catch: org.json.JSONException -> L79
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: org.json.JSONException -> L79
            r6.<init>()     // Catch: org.json.JSONException -> L79
            java.util.Map<java.lang.String, java.lang.Object> r7 = r12.audioQualityProvided     // Catch: org.json.JSONException -> L79
            java.util.Set r7 = r7.entrySet()     // Catch: org.json.JSONException -> L79
            java.util.Iterator r7 = r7.iterator()     // Catch: org.json.JSONException -> L79
        L374:
            boolean r8 = r7.hasNext()     // Catch: org.json.JSONException -> L79
            if (r8 == 0) goto L390
            java.lang.Object r8 = r7.next()     // Catch: org.json.JSONException -> L79
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8     // Catch: org.json.JSONException -> L79
            java.lang.Object r9 = r8.getKey()     // Catch: org.json.JSONException -> L79
            java.lang.String r9 = r9.toString()     // Catch: org.json.JSONException -> L79
            java.lang.Object r8 = r8.getValue()     // Catch: org.json.JSONException -> L79
            writeKeyValueInJsonObject(r6, r9, r8)     // Catch: org.json.JSONException -> L79
            goto L374
        L390:
            writeKeyValueInJsonObject(r13, r1, r6)     // Catch: org.json.JSONException -> L79
            int r6 = r12.audioVariantIndex     // Catch: org.json.JSONException -> L79
            com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r6 = pafAudioQualityFromSettingsAudioQuality(r6)     // Catch: org.json.JSONException -> L79
            java.lang.String r7 = "user-preference-audio-quality"
            int r6 = com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.a(r6)     // Catch: org.json.JSONException -> L79
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: org.json.JSONException -> L79
            add(r15, r7, r6, r13)     // Catch: org.json.JSONException -> L79
            com.apple.android.music.playback.model.DolbyAtmosState r6 = com.apple.android.music.playback.model.DolbyAtmosState.ALWAYS_ON     // Catch: org.json.JSONException -> L79
            com.apple.android.music.playback.player.MediaPlayerContext r7 = com.apple.android.music.playback.reporting.PlayActivityHelper.playerContext     // Catch: org.json.JSONException -> L79
            com.apple.android.music.playback.model.DolbyAtmosState r7 = r7.getDolbyAtmosState()     // Catch: org.json.JSONException -> L79
            if (r6 != r7) goto L3b2
            r10 = 2
            goto L3b3
        L3b2:
            r10 = 1
        L3b3:
            java.lang.String r6 = "user-preference-playback-format"
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)     // Catch: org.json.JSONException -> L79
            add(r15, r6, r7, r13)     // Catch: org.json.JSONException -> L79
            java.util.Map<java.lang.String, java.lang.Object> r6 = r12.audioQualityTargeted     // Catch: org.json.JSONException -> L79
            r15.put(r0, r6)     // Catch: org.json.JSONException -> L79
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: org.json.JSONException -> L79
            r6.<init>()     // Catch: org.json.JSONException -> L79
            java.util.Map<java.lang.String, java.lang.Object> r7 = r12.audioQualityTargeted     // Catch: org.json.JSONException -> L79
            java.util.Set r7 = r7.entrySet()     // Catch: org.json.JSONException -> L79
            java.util.Iterator r7 = r7.iterator()     // Catch: org.json.JSONException -> L79
        L3d0:
            boolean r8 = r7.hasNext()     // Catch: org.json.JSONException -> L79
            if (r8 == 0) goto L3ec
            java.lang.Object r8 = r7.next()     // Catch: org.json.JSONException -> L79
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8     // Catch: org.json.JSONException -> L79
            java.lang.Object r9 = r8.getKey()     // Catch: org.json.JSONException -> L79
            java.lang.String r9 = r9.toString()     // Catch: org.json.JSONException -> L79
            java.lang.Object r8 = r8.getValue()     // Catch: org.json.JSONException -> L79
            writeKeyValueInJsonObject(r6, r9, r8)     // Catch: org.json.JSONException -> L79
            goto L3d0
        L3ec:
            writeKeyValueInJsonObject(r13, r0, r6)     // Catch: org.json.JSONException -> L79
            goto L3f2
        L3f0:
            r5 = r31
        L3f2:
            int r6 = r12.eventType     // Catch: org.json.JSONException -> L79
            if (r6 != 0) goto L40c
            java.lang.String r6 = "attenuation-available"
            int r7 = r12.attenuationAvailable     // Catch: org.json.JSONException -> L79
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: org.json.JSONException -> L79
            add(r15, r6, r7, r13)     // Catch: org.json.JSONException -> L79
            java.lang.String r6 = "vocal-attenuation-duration-in-milliseconds"
            int r7 = r12.vocalAttenuationDurationMs     // Catch: org.json.JSONException -> L79
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: org.json.JSONException -> L79
            add(r15, r6, r7, r13)     // Catch: org.json.JSONException -> L79
        L40c:
            int r6 = r12.eventType     // Catch: org.json.JSONException -> L79
            if (r6 != 0) goto L41d
            boolean r6 = r12.isCollaborative     // Catch: org.json.JSONException -> L79
            if (r6 == 0) goto L41d
            java.lang.String r7 = "is-collaborative"
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: org.json.JSONException -> L79
            add(r15, r7, r6, r13)     // Catch: org.json.JSONException -> L79
        L41d:
            r11.add(r15)     // Catch: org.json.JSONException -> L79
            if (r16 == 0) goto L452
            P8.a r6 = p242la.C5335f0.z()     // Catch: org.json.JSONException -> L79
            com.apple.android.music.foothill.impl.d r6 = r6.a()     // Catch: org.json.JSONException -> L79
            java.lang.String r6 = r6.a()     // Catch: org.json.JSONException -> L79
            r7 = r23
            writeKeyValueInJsonObject(r13, r7, r6)     // Catch: org.json.JSONException -> L79
            java.lang.String r6 = getDsid()     // Catch: org.json.JSONException -> L79
            r8 = r22
            writeKeyValueInJsonObject(r13, r8, r6)     // Catch: org.json.JSONException -> L79
            r6 = r18
            writeKeyValueInJsonObject(r13, r6, r14)     // Catch: org.json.JSONException -> L79
            r9 = 2
            java.lang.String r6 = r13.toString(r9)     // Catch: org.json.JSONException -> L79
            java.lang.String r7 = ",\r\n"
            java.lang.String r6 = r6.concat(r7)     // Catch: org.json.JSONException -> L79
            r9 = r21
            r9.append(r6)     // Catch: org.json.JSONException -> L79
            goto L454
        L452:
            r9 = r21
        L454:
            r12 = r9
            r9 = r11
            r17 = r13
            r15 = r19
            r8 = r20
            r10 = r24
            r5 = r26
            r7 = r29
            r6 = r30
            goto L45
        L466:
            r7 = r8
            r11 = r9
            r9 = r12
            r6 = r13
            r8 = r15
            java.util.HashMap r0 = new java.util.HashMap     // Catch: org.json.JSONException -> L79
            r0.<init>()     // Catch: org.json.JSONException -> L79
            P8.a r1 = p242la.C5335f0.z()     // Catch: org.json.JSONException -> L79
            com.apple.android.music.foothill.impl.d r1 = r1.a()     // Catch: org.json.JSONException -> L79
            java.lang.String r1 = r1.a()     // Catch: org.json.JSONException -> L79
            r2 = 0
            add(r0, r7, r1, r2)     // Catch: org.json.JSONException -> L79
            java.lang.String r1 = getDsid()     // Catch: org.json.JSONException -> L79
            add(r0, r8, r1, r2)     // Catch: org.json.JSONException -> L79
            if (r14 == 0) goto L48c
            add(r0, r6, r14, r2)     // Catch: org.json.JSONException -> L79
        L48c:
            java.lang.String r1 = "override-headers"
            r2 = r20
            r2.put(r1, r0)     // Catch: org.json.JSONException -> L4b2
            java.lang.String r0 = "events"
            r2.put(r0, r11)     // Catch: org.json.JSONException -> L4b2
            if (r16 == 0) goto L4b9
            java.lang.String r0 = r9.toString()     // Catch: org.json.JSONException -> L4b2
            java.lang.String r1 = "\\\\"
            java.lang.String r3 = ""
            java.lang.String r0 = r0.replaceAll(r1, r3)     // Catch: org.json.JSONException -> L4b2
            java.lang.String r1 = "^(?=\\S)"
            java.lang.String r3 = "  "
            java.lang.String r0 = r0.replaceAll(r1, r3)     // Catch: org.json.JSONException -> L4b2
            writePAFLog(r0)     // Catch: org.json.JSONException -> L4b2
            return r2
        L4b2:
            r0 = move-exception
            goto L4b6
        L4b4:
            r0 = move-exception
            r2 = r8
        L4b6:
            r0.printStackTrace()
        L4b9:
            return r2
    }

    public static void deletePAFLog() {
            com.apple.android.music.playback.player.MediaPlayerContext r0 = com.apple.android.music.playback.reporting.PlayActivityHelper.playerContext
            if (r0 == 0) goto L54
            lb.a r0 = Oc.c.h()
            boolean r0 = r0.m()
            if (r0 == 0) goto L1d
            com.apple.android.music.playback.player.MediaPlayerContext r0 = com.apple.android.music.playback.reporting.PlayActivityHelper.playerContext
            android.content.Context r0 = r0.getApplicationContext()
            java.io.File r0 = r0.getFilesDir()
            java.lang.String r0 = r0.getAbsolutePath()
            goto L2c
        L1d:
            com.apple.android.music.playback.player.MediaPlayerContext r0 = com.apple.android.music.playback.reporting.PlayActivityHelper.playerContext
            android.content.Context r0 = r0.getApplicationContext()
            r1 = 0
            java.io.File r0 = r0.getExternalFilesDir(r1)
            java.lang.String r0 = r0.getAbsolutePath()
        L2c:
            java.io.File r1 = new java.io.File
            java.lang.StringBuilder r0 = G3.f.c(r0)
            java.lang.String r2 = java.io.File.separator
            java.lang.String r3 = "PAF"
            java.lang.String r0 = J3.B.a(r0, r2, r3)
            r1.<init>(r0)
            r1.mkdirs()
            java.io.File r0 = new java.io.File
            java.lang.String r2 = "paflogs.json"
            r0.<init>(r1, r2)
            java.io.File r2 = new java.io.File
            java.lang.String r3 = "completedpaflogs.json"
            r2.<init>(r1, r3)
            r0.delete()
            r2.delete()
        L54:
            return
    }

    private java.lang.String getDeviceName() {
            r0 = this;
            lb.a r0 = Oc.c.h()
            boolean r0 = r0.m()
            if (r0 == 0) goto Ld
            java.lang.String r0 = "AAOS"
            return r0
        Ld:
            lb.a r0 = Oc.c.h()
            java.lang.String r0 = r0.d()
            return r0
    }

    private static java.lang.String getDsid() {
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            long r0 = r0.dsid()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
    }

    private boolean isOasisTrack(com.apple.android.music.playback.reporting.PlayActivityEvent r2) {
            r1 = this;
            java.util.Map<java.lang.String, java.lang.Object> r1 = r2.audioQualityProvided
            java.lang.String r0 = "codec"
            boolean r1 = r1.containsKey(r0)
            if (r1 == 0) goto L17
            java.util.Map<java.lang.String, java.lang.Object> r1 = r2.audioQualityProvided
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L17
            java.lang.String r1 = r1.toString()
            goto L19
        L17:
            java.lang.String r1 = ""
        L19:
            java.lang.String r1 = r1.toLowerCase()
            java.lang.String r2 = "alac"
            boolean r2 = r1.contains(r2)
            if (r2 != 0) goto L40
            java.lang.String r2 = "ac-3"
            boolean r2 = r1.contains(r2)
            if (r2 != 0) goto L40
            java.lang.String r2 = "ec-3"
            boolean r2 = r1.contains(r2)
            if (r2 != 0) goto L40
            java.lang.String r2 = "ec+3"
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L3e
            goto L40
        L3e:
            r1 = 0
            return r1
        L40:
            r1 = 1
            return r1
    }

    private static com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality pafAudioQualityFromSettingsAudioQuality(int r1) {
            if (r1 == 0) goto L3b
            r0 = 1
            if (r1 == r0) goto L38
            r0 = 2
            if (r1 == r0) goto L35
            r0 = 3
            if (r1 == r0) goto L32
            r0 = 4
            if (r1 == r0) goto L14
            r0 = 5
            if (r1 == r0) goto L14
            com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r1 = com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.UNKNOWN_QUALITY
            return r1
        L14:
            com.apple.android.music.playback.player.MediaPlayerContext r1 = com.apple.android.music.playback.reporting.PlayActivityHelper.playerContext
            com.apple.android.music.playback.model.AudioQuality r1 = r1.getAudioQualitySetting()
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.HIGH_RES_LOSSLESS
            if (r1 != r0) goto L21
            com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r1 = com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.HIGH_RESOLUTION_LOSSLESS
            return r1
        L21:
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.HIGH_QUALITY
            if (r1 != r0) goto L28
            com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r1 = com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.HIGH_QUALITY
            return r1
        L28:
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.HIGH_EFFICIENCY
            if (r1 != r0) goto L2f
            com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r1 = com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.HIGH_EFFICENCY
            return r1
        L2f:
            com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r1 = com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.LOSSLESS
            return r1
        L32:
            com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r1 = com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.HIGH_RESOLUTION_LOSSLESS
            return r1
        L35:
            com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r1 = com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.LOSSLESS
            return r1
        L38:
            com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r1 = com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.HIGH_QUALITY
            return r1
        L3b:
            com.apple.android.music.playback.reporting.PlayActivityHelper$PafAudioQuality r1 = com.apple.android.music.playback.reporting.PlayActivityHelper.PafAudioQuality.HIGH_EFFICENCY
            return r1
    }

    private void recreateEventsDatabase() {
            r2 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = com.apple.android.music.playback.reporting.PlayActivityHelper.playerContext     // Catch: java.lang.Exception -> L19
            android.content.Context r0 = r0.getApplicationContext()     // Catch: java.lang.Exception -> L19
            com.apple.android.music.playback.reporting.PlayActivityEventsDataBase r1 = r2.eventsDatabase     // Catch: java.lang.Exception -> L19
            java.lang.String r1 = r1.getDatabaseName()     // Catch: java.lang.Exception -> L19
            r0.deleteDatabase(r1)     // Catch: java.lang.Exception -> L19
            com.apple.android.music.playback.reporting.PlayActivityEventsDataBase r0 = new com.apple.android.music.playback.reporting.PlayActivityEventsDataBase     // Catch: java.lang.Exception -> L19
            com.apple.android.music.playback.player.MediaPlayerContext r1 = com.apple.android.music.playback.reporting.PlayActivityHelper.playerContext     // Catch: java.lang.Exception -> L19
            r0.<init>(r1)     // Catch: java.lang.Exception -> L19
            r2.eventsDatabase = r0     // Catch: java.lang.Exception -> L19
            return
        L19:
            r2 = move-exception
            com.apple.android.music.playback.reporting.PlayActivityException r0 = new com.apple.android.music.playback.reporting.PlayActivityException
            r0.<init>(r2)
            p080dc.c.c(r0)
            return
    }

    private static void writeKeyValueInJsonObject(org.json.JSONObject r0, java.lang.String r1, java.lang.Object r2) {
            if (r0 == 0) goto La
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L6
            return
        L6:
            r0 = move-exception
            r0.printStackTrace()
        La:
            return
    }

    private static void writePAFLog(java.lang.String r8) {
            lb.a r0 = Oc.c.h()
            r0.m()
            lb.a r0 = Oc.c.h()
            boolean r0 = r0.m()
            if (r0 == 0) goto L20
            com.apple.android.music.playback.player.MediaPlayerContext r0 = com.apple.android.music.playback.reporting.PlayActivityHelper.playerContext
            android.content.Context r0 = r0.getApplicationContext()
            java.io.File r0 = r0.getFilesDir()
        L1b:
            java.lang.String r0 = r0.getAbsolutePath()
            goto L2c
        L20:
            com.apple.android.music.playback.player.MediaPlayerContext r0 = com.apple.android.music.playback.reporting.PlayActivityHelper.playerContext
            android.content.Context r0 = r0.getApplicationContext()
            r1 = 0
            java.io.File r0 = r0.getExternalFilesDir(r1)
            goto L1b
        L2c:
            java.io.File r1 = new java.io.File
            java.lang.StringBuilder r0 = G3.f.c(r0)
            java.lang.String r2 = java.io.File.separator
            java.lang.String r3 = "PAF"
            java.lang.String r0 = J3.B.a(r0, r2, r3)
            r1.<init>(r0)
            r1.mkdirs()
            java.io.File r0 = new java.io.File
            java.lang.String r2 = "paflogs.json"
            r0.<init>(r1, r2)
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L71 java.io.FileNotFoundException -> L76
            r2 = 1
            r1.<init>(r0, r2)     // Catch: java.io.IOException -> L71 java.io.FileNotFoundException -> L76
            java.io.PrintWriter r3 = new java.io.PrintWriter     // Catch: java.io.IOException -> L71 java.io.FileNotFoundException -> L76
            r3.<init>(r1, r2)     // Catch: java.io.IOException -> L71 java.io.FileNotFoundException -> L76
            long r4 = r0.length()     // Catch: java.io.IOException -> L71 java.io.FileNotFoundException -> L76
            r6 = 0
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L64
            java.lang.String r0 = "{\r  \"data\": [\r"
            r3.append(r0)     // Catch: java.io.IOException -> L71 java.io.FileNotFoundException -> L76
            r3.flush()     // Catch: java.io.IOException -> L71 java.io.FileNotFoundException -> L76
        L64:
            r3.append(r8)     // Catch: java.io.IOException -> L71 java.io.FileNotFoundException -> L76
            r3.flush()     // Catch: java.io.IOException -> L71 java.io.FileNotFoundException -> L76
            r3.close()     // Catch: java.io.IOException -> L71 java.io.FileNotFoundException -> L76
            r1.close()     // Catch: java.io.IOException -> L71 java.io.FileNotFoundException -> L76
            return
        L71:
            r8 = move-exception
            r8.printStackTrace()
            goto L7d
        L76:
            r8 = move-exception
            r8.printStackTrace()
            r8.getMessage()
        L7d:
            return
    }

    public long getPostFrequency() {
            r2 = this;
            com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r2 = r2.eventRecorder
            long r0 = r2.getPostFrequency()
            return r0
    }

    public void recordEvent(com.apple.android.music.playback.reporting.PlayActivityEvent r3) {
            r2 = this;
            java.lang.String r0 = "Recording play activity event: "
            if (r3 != 0) goto L5
            goto L30
        L5:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L13 java.lang.Exception -> L15
            r1.<init>(r0)     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L13 java.lang.Exception -> L15
            r1.append(r3)     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L13 java.lang.Exception -> L15
            com.apple.android.music.playback.reporting.PlayActivityEventsDataBase r0 = r2.eventsDatabase     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L13 java.lang.Exception -> L15
            r0.recordEvent(r3)     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L13 java.lang.Exception -> L15
            return
        L13:
            r3 = move-exception
            goto L22
        L15:
            r2 = move-exception
            r2.toString()
            com.apple.android.music.playback.reporting.PlayActivityException r3 = new com.apple.android.music.playback.reporting.PlayActivityException
            r3.<init>(r2)
            p080dc.c.c(r3)
            goto L30
        L22:
            r3.toString()
            com.apple.android.music.playback.reporting.PlayActivityException r0 = new com.apple.android.music.playback.reporting.PlayActivityException
            r0.<init>(r3)
            p080dc.c.c(r0)
            r2.recreateEventsDatabase()
        L30:
            return
    }

    public void release() {
            r0 = this;
            com.apple.android.music.playback.reporting.PlayActivityEventsDataBase r0 = r0.eventsDatabase
            r0.close()
            return
    }

    public void sendEvents() {
            r3 = this;
            com.apple.android.music.playback.reporting.PlayActivityEventsDataBase r0 = r3.eventsDatabase
            java.util.List r0 = r0.getUnreportedEvents()
            if (r0 == 0) goto L37
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lf
            goto L37
        Lf:
            int r1 = r0.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "Sending %d play activity events"
            java.lang.String.format(r2, r1)
            com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r1 = r3.eventRecorder
            java.lang.String r1 = r1.getFeedRequestPostUrl()
            java.util.Map r0 = r3.createEventPayload(r0, r1)
            com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r1 = r3.eventRecorder
            boolean r0 = r1.sendEventData(r0)
            if (r0 == 0) goto L37
            com.apple.android.music.playback.reporting.PlayActivityEventsDataBase r3 = r3.eventsDatabase     // Catch: java.lang.Exception -> L37
            r3.deleteAllEvents()     // Catch: java.lang.Exception -> L37
        L37:
            return
    }

    public boolean shouldSendEventsNow(com.apple.android.music.playback.reporting.PlayActivityEvent r4) {
            r3 = this;
            int r0 = r4.eventType
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L15
            int r4 = r4.eventReasonHintType
            if (r4 == r2) goto L14
            com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder r3 = r3.eventRecorder
            boolean r3 = r3.shouldPostAllPlayStartEvents()
            if (r3 == 0) goto L13
            goto L14
        L13:
            return r1
        L14:
            return r2
        L15:
            if (r0 != 0) goto L22
            int r3 = r4.eventEndReasonType
            r4 = 3
            if (r3 == r4) goto L21
            r4 = 7
            if (r3 != r4) goto L20
            goto L21
        L20:
            return r1
        L21:
            return r2
        L22:
            r3 = 2
            if (r0 != r3) goto L26
            return r2
        L26:
            return r1
    }
}
