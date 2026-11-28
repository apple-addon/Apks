package p038be;

/* JADX INFO: renamed from: be.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3122k extends p304oe.a {
    public static final android.os.Parcelable.Creator<p038be.C3122k> CREATOR = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String[] f36019d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final K9.i f36020e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f36021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.os.Bundle f36022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36023c;

    static {
            java.lang.String r2 = "int"
            java.lang.String r3 = "double"
            java.lang.String r0 = "none"
            java.lang.String r1 = "String"
            java.lang.String r4 = "ISO-8601 date String"
            java.lang.String r5 = "Time in milliseconds as long"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2, r3, r4, r5}
            p038be.C3122k.f36019d = r0
            be.X r0 = new be.X
            r0.<init>()
            p038be.C3122k.CREATOR = r0
            K9.i r0 = new K9.i
            r0.<init>()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f10728a = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f10729b = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f10730c = r1
            java.lang.String r1 = "com.google.android.gms.cast.metadata.CREATION_DATE"
            java.lang.String r2 = "creationDateTime"
            r3 = 4
            r0.b(r3, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.RELEASE_DATE"
            java.lang.String r2 = "releaseDate"
            r0.b(r3, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.BROADCAST_DATE"
            java.lang.String r2 = "originalAirdate"
            r0.b(r3, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.TITLE"
            java.lang.String r2 = "title"
            r3 = 1
            r0.b(r3, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.SUBTITLE"
            java.lang.String r2 = "subtitle"
            r0.b(r3, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.ARTIST"
            java.lang.String r2 = "artist"
            r0.b(r3, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.ALBUM_ARTIST"
            java.lang.String r2 = "albumArtist"
            r0.b(r3, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.ALBUM_TITLE"
            java.lang.String r2 = "albumName"
            r0.b(r3, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.COMPOSER"
            java.lang.String r2 = "composer"
            r0.b(r3, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.DISC_NUMBER"
            java.lang.String r2 = "discNumber"
            r4 = 2
            r0.b(r4, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.TRACK_NUMBER"
            java.lang.String r2 = "trackNumber"
            r0.b(r4, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.SEASON_NUMBER"
            java.lang.String r2 = "season"
            r0.b(r4, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.EPISODE_NUMBER"
            java.lang.String r2 = "episode"
            r0.b(r4, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.SERIES_TITLE"
            java.lang.String r2 = "seriesTitle"
            r0.b(r3, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.STUDIO"
            java.lang.String r2 = "studio"
            r0.b(r3, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.WIDTH"
            java.lang.String r2 = "width"
            r0.b(r4, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.HEIGHT"
            java.lang.String r2 = "height"
            r0.b(r4, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.LOCATION_NAME"
            java.lang.String r2 = "location"
            r0.b(r3, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.LOCATION_LATITUDE"
            java.lang.String r2 = "latitude"
            r5 = 3
            r0.b(r5, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.LOCATION_LONGITUDE"
            java.lang.String r2 = "longitude"
            r0.b(r5, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.SECTION_DURATION"
            java.lang.String r2 = "sectionDuration"
            r5 = 5
            r0.b(r5, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_MEDIA"
            java.lang.String r2 = "sectionStartTimeInMedia"
            r0.b(r5, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.SECTION_START_ABSOLUTE_TIME"
            java.lang.String r2 = "sectionStartAbsoluteTime"
            r0.b(r5, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_CONTAINER"
            java.lang.String r2 = "sectionStartTimeInContainer"
            r0.b(r5, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.QUEUE_ITEM_ID"
            java.lang.String r2 = "queueItemId"
            r0.b(r4, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.BOOK_TITLE"
            java.lang.String r2 = "bookTitle"
            r0.b(r3, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.CHAPTER_NUMBER"
            java.lang.String r2 = "chapterNumber"
            r0.b(r4, r1, r2)
            java.lang.String r1 = "com.google.android.gms.cast.metadata.CHAPTER_TITLE"
            java.lang.String r2 = "chapterTitle"
            r0.b(r3, r1, r2)
            p038be.C3122k.f36020e = r0
            return
    }

    public C3122k() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public C3122k(int r3) {
            r2 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            r2.<init>(r0, r1, r3)
            return
    }

    public C3122k(java.util.ArrayList r1, android.os.Bundle r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f36021a = r1
            r0.f36022b = r2
            r0.f36023c = r3
            return
    }

    public static void b0(int r4, java.lang.String r5) throws java.lang.IllegalArgumentException {
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L46
            K9.i r0 = p038be.C3122k.f36020e
            java.util.Map r0 = r0.f10730c
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r0 = r0.get(r5)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L19
            int r0 = r0.intValue()
            goto L1a
        L19:
            r0 = 0
        L1a:
            if (r0 == r4) goto L45
            if (r0 != 0) goto L1f
            goto L45
        L1f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String[] r1 = p038be.C3122k.f36019d
            r4 = r1[r4]
            int r1 = r5.length()
            java.lang.String r2 = java.lang.String.valueOf(r4)
            int r1 = r1 + 21
            int r2 = r2.length()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r1 = r1 + r2
            r3.<init>(r1)
            java.lang.String r1 = "Value for "
            java.lang.String r2 = " must be a "
            java.lang.String r4 = I3.C1283d.e(r3, r1, r5, r2, r4)
            r0.<init>(r4)
            throw r0
        L45:
            return
        L46:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "null and empty keys are not allowed"
            r4.<init>(r5)
            throw r4
    }

    public static boolean g0(android.os.Bundle r6, android.os.Bundle r7) {
            int r0 = r6.size()
            int r1 = r7.size()
            if (r0 == r1) goto Lb
            goto L4c
        Lb:
            java.util.Set r0 = r6.keySet()
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4e
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r6.get(r1)
            java.lang.Object r3 = r7.get(r1)
            boolean r4 = r2 instanceof android.os.Bundle
            if (r4 == 0) goto L3b
            boolean r4 = r3 instanceof android.os.Bundle
            if (r4 == 0) goto L3b
            r4 = r2
            android.os.Bundle r4 = (android.os.Bundle) r4
            r5 = r3
            android.os.Bundle r5 = (android.os.Bundle) r5
            boolean r4 = g0(r4, r5)
            if (r4 == 0) goto L4c
        L3b:
            if (r2 != 0) goto L46
            if (r3 != 0) goto L4c
            boolean r1 = r7.containsKey(r1)
            if (r1 != 0) goto L13
            goto L4c
        L46:
            boolean r1 = r2.equals(r3)
            if (r1 != 0) goto L13
        L4c:
            r6 = 0
            return r6
        L4e:
            r6 = 1
            return r6
    }

    public final void a0(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            r0 = 1
            b0(r0, r2)
            android.os.Bundle r1 = r1.f36022b
            r1.putString(r2, r3)
            return
    }

    public final org.json.JSONObject d0() {
            r18 = this;
            r0 = r18
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r2 = "metadataType"
            int r3 = r0.f36023c     // Catch: org.json.JSONException -> Le
            r1.put(r2, r3)     // Catch: org.json.JSONException -> Le
        Le:
            java.util.ArrayList r2 = r0.f36021a
            org.json.JSONArray r2 = p165he.a.b(r2)
            int r3 = r2.length()
            if (r3 == 0) goto L1f
            java.lang.String r3 = "images"
            r1.put(r3, r2)     // Catch: org.json.JSONException -> L1f
        L1f:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r3 = r0.f36023c
            java.lang.String r4 = "com.google.android.gms.cast.metadata.RELEASE_DATE"
            r5 = 5
            r6 = 4
            r7 = 3
            r8 = 2
            r9 = 1
            java.lang.String r10 = "com.google.android.gms.cast.metadata.SUBTITLE"
            java.lang.String r11 = "com.google.android.gms.cast.metadata.TITLE"
            if (r3 == 0) goto L96
            if (r3 == r9) goto L8c
            if (r3 == r8) goto L7c
            if (r3 == r7) goto L64
            if (r3 == r6) goto L4c
            if (r3 == r5) goto L3e
            goto L9f
        L3e:
            java.lang.String r3 = "com.google.android.gms.cast.metadata.BOOK_TITLE"
            java.lang.String r4 = "com.google.android.gms.cast.metadata.CHAPTER_TITLE"
            java.lang.String r12 = "com.google.android.gms.cast.metadata.CHAPTER_NUMBER"
            java.lang.String[] r3 = new java.lang.String[]{r4, r12, r11, r3, r10}
            java.util.Collections.addAll(r2, r3)
            goto L9f
        L4c:
            java.lang.String r14 = "com.google.android.gms.cast.metadata.LOCATION_LONGITUDE"
            java.lang.String r15 = "com.google.android.gms.cast.metadata.WIDTH"
            java.lang.String r10 = "com.google.android.gms.cast.metadata.TITLE"
            java.lang.String r11 = "com.google.android.gms.cast.metadata.ARTIST"
            java.lang.String r12 = "com.google.android.gms.cast.metadata.LOCATION_NAME"
            java.lang.String r13 = "com.google.android.gms.cast.metadata.LOCATION_LATITUDE"
            java.lang.String r16 = "com.google.android.gms.cast.metadata.HEIGHT"
            java.lang.String r17 = "com.google.android.gms.cast.metadata.CREATION_DATE"
            java.lang.String[] r3 = new java.lang.String[]{r10, r11, r12, r13, r14, r15, r16, r17}
            java.util.Collections.addAll(r2, r3)
            goto L9f
        L64:
            java.lang.String r14 = "com.google.android.gms.cast.metadata.COMPOSER"
            java.lang.String r15 = "com.google.android.gms.cast.metadata.TRACK_NUMBER"
            java.lang.String r10 = "com.google.android.gms.cast.metadata.TITLE"
            java.lang.String r11 = "com.google.android.gms.cast.metadata.ARTIST"
            java.lang.String r12 = "com.google.android.gms.cast.metadata.ALBUM_TITLE"
            java.lang.String r13 = "com.google.android.gms.cast.metadata.ALBUM_ARTIST"
            java.lang.String r16 = "com.google.android.gms.cast.metadata.DISC_NUMBER"
            java.lang.String r17 = "com.google.android.gms.cast.metadata.RELEASE_DATE"
            java.lang.String[] r3 = new java.lang.String[]{r10, r11, r12, r13, r14, r15, r16, r17}
            java.util.Collections.addAll(r2, r3)
            goto L9f
        L7c:
            java.lang.String r3 = "com.google.android.gms.cast.metadata.SERIES_TITLE"
            java.lang.String r4 = "com.google.android.gms.cast.metadata.SEASON_NUMBER"
            java.lang.String r10 = "com.google.android.gms.cast.metadata.EPISODE_NUMBER"
            java.lang.String r12 = "com.google.android.gms.cast.metadata.BROADCAST_DATE"
            java.lang.String[] r3 = new java.lang.String[]{r11, r3, r4, r10, r12}
            java.util.Collections.addAll(r2, r3)
            goto L9f
        L8c:
            java.lang.String r3 = "com.google.android.gms.cast.metadata.STUDIO"
            java.lang.String[] r3 = new java.lang.String[]{r11, r3, r10, r4}
            java.util.Collections.addAll(r2, r3)
            goto L9f
        L96:
            java.lang.String r3 = "com.google.android.gms.cast.metadata.ARTIST"
            java.lang.String[] r3 = new java.lang.String[]{r11, r3, r10, r4}
            java.util.Collections.addAll(r2, r3)
        L9f:
            java.lang.String r3 = "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_MEDIA"
            java.lang.String r4 = "com.google.android.gms.cast.metadata.SECTION_START_ABSOLUTE_TIME"
            java.lang.String r10 = "com.google.android.gms.cast.metadata.SECTION_DURATION"
            java.lang.String r11 = "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_CONTAINER"
            java.lang.String r12 = "com.google.android.gms.cast.metadata.QUEUE_ITEM_ID"
            java.lang.String[] r3 = new java.lang.String[]{r10, r3, r4, r11, r12}
            java.util.Collections.addAll(r2, r3)
            java.util.Iterator r2 = r2.iterator()     // Catch: org.json.JSONException -> L156
        Lb4:
            boolean r3 = r2.hasNext()     // Catch: org.json.JSONException -> L156
            android.os.Bundle r4 = r0.f36022b
            if (r3 == 0) goto L11e
            java.lang.Object r3 = r2.next()     // Catch: org.json.JSONException -> L156
            java.lang.String r3 = (java.lang.String) r3     // Catch: org.json.JSONException -> L156
            if (r3 == 0) goto Lb4
            boolean r10 = r4.containsKey(r3)     // Catch: org.json.JSONException -> L156
            if (r10 == 0) goto Lb4
            K9.i r10 = p038be.C3122k.f36020e     // Catch: org.json.JSONException -> L156
            java.lang.Object r11 = r10.f10728a     // Catch: org.json.JSONException -> L156
            java.util.HashMap r11 = (java.util.HashMap) r11     // Catch: org.json.JSONException -> L156
            java.lang.Object r11 = r11.get(r3)     // Catch: org.json.JSONException -> L156
            java.lang.String r11 = (java.lang.String) r11     // Catch: org.json.JSONException -> L156
            if (r11 == 0) goto Lb4
            java.util.Map r10 = r10.f10730c     // Catch: org.json.JSONException -> L156
            java.util.HashMap r10 = (java.util.HashMap) r10     // Catch: org.json.JSONException -> L156
            java.lang.Object r10 = r10.get(r3)     // Catch: org.json.JSONException -> L156
            java.lang.Integer r10 = (java.lang.Integer) r10     // Catch: org.json.JSONException -> L156
            if (r10 == 0) goto Le9
            int r10 = r10.intValue()     // Catch: org.json.JSONException -> L156
            goto Lea
        Le9:
            r10 = 0
        Lea:
            if (r10 == r9) goto L116
            if (r10 == r8) goto L10e
            if (r10 == r7) goto L106
            if (r10 == r6) goto L116
            if (r10 == r5) goto Lf5
            goto Lb4
        Lf5:
            long r3 = r4.getLong(r3)     // Catch: org.json.JSONException -> L156
            java.util.regex.Pattern r10 = p146ge.C4992a.f58768a     // Catch: org.json.JSONException -> L156
            double r3 = (double) r3     // Catch: org.json.JSONException -> L156
            r12 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r3 = r3 / r12
            r1.put(r11, r3)     // Catch: org.json.JSONException -> L156
            goto Lb4
        L106:
            double r3 = r4.getDouble(r3)     // Catch: org.json.JSONException -> L156
            r1.put(r11, r3)     // Catch: org.json.JSONException -> L156
            goto Lb4
        L10e:
            int r3 = r4.getInt(r3)     // Catch: org.json.JSONException -> L156
            r1.put(r11, r3)     // Catch: org.json.JSONException -> L156
            goto Lb4
        L116:
            java.lang.String r3 = r4.getString(r3)     // Catch: org.json.JSONException -> L156
            r1.put(r11, r3)     // Catch: org.json.JSONException -> L156
            goto Lb4
        L11e:
            java.util.Set r0 = r4.keySet()     // Catch: org.json.JSONException -> L156
            java.util.Iterator r0 = r0.iterator()     // Catch: org.json.JSONException -> L156
        L126:
            boolean r2 = r0.hasNext()     // Catch: org.json.JSONException -> L156
            if (r2 == 0) goto L156
            java.lang.Object r2 = r0.next()     // Catch: org.json.JSONException -> L156
            java.lang.String r2 = (java.lang.String) r2     // Catch: org.json.JSONException -> L156
            java.lang.String r3 = "com.google."
            boolean r3 = r2.startsWith(r3)     // Catch: org.json.JSONException -> L156
            if (r3 != 0) goto L126
            java.lang.Object r3 = r4.get(r2)     // Catch: org.json.JSONException -> L156
            boolean r5 = r3 instanceof java.lang.String     // Catch: org.json.JSONException -> L156
            if (r5 == 0) goto L146
            r1.put(r2, r3)     // Catch: org.json.JSONException -> L156
            goto L126
        L146:
            boolean r5 = r3 instanceof java.lang.Integer     // Catch: org.json.JSONException -> L156
            if (r5 == 0) goto L14e
            r1.put(r2, r3)     // Catch: org.json.JSONException -> L156
            goto L126
        L14e:
            boolean r5 = r3 instanceof java.lang.Double     // Catch: org.json.JSONException -> L156
            if (r5 == 0) goto L126
            r1.put(r2, r3)     // Catch: org.json.JSONException -> L156
            goto L126
        L156:
            return r1
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L1e
        L3:
            boolean r0 = r3 instanceof p038be.C3122k
            if (r0 != 0) goto L8
            goto L20
        L8:
            be.k r3 = (p038be.C3122k) r3
            android.os.Bundle r0 = r3.f36022b
            android.os.Bundle r1 = r2.f36022b
            boolean r0 = g0(r1, r0)
            if (r0 == 0) goto L20
            java.util.ArrayList r2 = r2.f36021a
            java.util.ArrayList r3 = r3.f36021a
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L20
        L1e:
            r2 = 1
            return r2
        L20:
            r2 = 0
            return r2
    }

    public final void f0(org.json.JSONObject r21) {
            r20 = this;
            r0 = r20
            r1 = r21
            java.lang.String r2 = "metadataType"
            android.os.Bundle r3 = r0.f36022b
            r3.clear()
            java.util.ArrayList r4 = r0.f36021a
            r4.clear()
            r5 = 0
            r0.f36023c = r5
            int r6 = r1.getInt(r2)     // Catch: org.json.JSONException -> L19
            r0.f36023c = r6     // Catch: org.json.JSONException -> L19
        L19:
            java.lang.String r6 = "images"
            org.json.JSONArray r6 = r1.optJSONArray(r6)
            if (r6 == 0) goto L24
            p165he.a.a(r4, r6)
        L24:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r0 = r0.f36023c
            java.lang.String r6 = "com.google.android.gms.cast.metadata.RELEASE_DATE"
            r7 = 5
            r8 = 4
            r9 = 3
            r10 = 2
            r11 = 1
            java.lang.String r12 = "com.google.android.gms.cast.metadata.SUBTITLE"
            java.lang.String r13 = "com.google.android.gms.cast.metadata.TITLE"
            if (r0 == 0) goto L9b
            if (r0 == r11) goto L91
            if (r0 == r10) goto L81
            if (r0 == r9) goto L69
            if (r0 == r8) goto L51
            if (r0 == r7) goto L43
            goto La4
        L43:
            java.lang.String r0 = "com.google.android.gms.cast.metadata.BOOK_TITLE"
            java.lang.String r6 = "com.google.android.gms.cast.metadata.CHAPTER_TITLE"
            java.lang.String r14 = "com.google.android.gms.cast.metadata.CHAPTER_NUMBER"
            java.lang.String[] r0 = new java.lang.String[]{r6, r14, r13, r0, r12}
            java.util.Collections.addAll(r4, r0)
            goto La4
        L51:
            java.lang.String r16 = "com.google.android.gms.cast.metadata.LOCATION_LONGITUDE"
            java.lang.String r17 = "com.google.android.gms.cast.metadata.WIDTH"
            java.lang.String r12 = "com.google.android.gms.cast.metadata.TITLE"
            java.lang.String r13 = "com.google.android.gms.cast.metadata.ARTIST"
            java.lang.String r14 = "com.google.android.gms.cast.metadata.LOCATION_NAME"
            java.lang.String r15 = "com.google.android.gms.cast.metadata.LOCATION_LATITUDE"
            java.lang.String r18 = "com.google.android.gms.cast.metadata.HEIGHT"
            java.lang.String r19 = "com.google.android.gms.cast.metadata.CREATION_DATE"
            java.lang.String[] r0 = new java.lang.String[]{r12, r13, r14, r15, r16, r17, r18, r19}
            java.util.Collections.addAll(r4, r0)
            goto La4
        L69:
            java.lang.String r16 = "com.google.android.gms.cast.metadata.COMPOSER"
            java.lang.String r17 = "com.google.android.gms.cast.metadata.TRACK_NUMBER"
            java.lang.String r12 = "com.google.android.gms.cast.metadata.TITLE"
            java.lang.String r13 = "com.google.android.gms.cast.metadata.ALBUM_TITLE"
            java.lang.String r14 = "com.google.android.gms.cast.metadata.ARTIST"
            java.lang.String r15 = "com.google.android.gms.cast.metadata.ALBUM_ARTIST"
            java.lang.String r18 = "com.google.android.gms.cast.metadata.DISC_NUMBER"
            java.lang.String r19 = "com.google.android.gms.cast.metadata.RELEASE_DATE"
            java.lang.String[] r0 = new java.lang.String[]{r12, r13, r14, r15, r16, r17, r18, r19}
            java.util.Collections.addAll(r4, r0)
            goto La4
        L81:
            java.lang.String r0 = "com.google.android.gms.cast.metadata.SERIES_TITLE"
            java.lang.String r6 = "com.google.android.gms.cast.metadata.SEASON_NUMBER"
            java.lang.String r12 = "com.google.android.gms.cast.metadata.EPISODE_NUMBER"
            java.lang.String r14 = "com.google.android.gms.cast.metadata.BROADCAST_DATE"
            java.lang.String[] r0 = new java.lang.String[]{r13, r0, r6, r12, r14}
            java.util.Collections.addAll(r4, r0)
            goto La4
        L91:
            java.lang.String r0 = "com.google.android.gms.cast.metadata.STUDIO"
            java.lang.String[] r0 = new java.lang.String[]{r13, r0, r12, r6}
            java.util.Collections.addAll(r4, r0)
            goto La4
        L9b:
            java.lang.String r0 = "com.google.android.gms.cast.metadata.ARTIST"
            java.lang.String[] r0 = new java.lang.String[]{r13, r0, r12, r6}
            java.util.Collections.addAll(r4, r0)
        La4:
            java.lang.String r0 = "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_MEDIA"
            java.lang.String r6 = "com.google.android.gms.cast.metadata.SECTION_START_ABSOLUTE_TIME"
            java.lang.String r12 = "com.google.android.gms.cast.metadata.SECTION_DURATION"
            java.lang.String r13 = "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_CONTAINER"
            java.lang.String r14 = "com.google.android.gms.cast.metadata.QUEUE_ITEM_ID"
            java.lang.String[] r0 = new java.lang.String[]{r12, r0, r6, r13, r14}
            java.util.Collections.addAll(r4, r0)
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>(r4)
            java.util.Iterator r4 = r1.keys()     // Catch: org.json.JSONException -> L17c
        Lbe:
            boolean r6 = r4.hasNext()     // Catch: org.json.JSONException -> L17c
            if (r6 == 0) goto L17c
            java.lang.Object r6 = r4.next()     // Catch: org.json.JSONException -> L17c
            java.lang.String r6 = (java.lang.String) r6     // Catch: org.json.JSONException -> L17c
            if (r6 == 0) goto Lbe
            boolean r12 = r2.equals(r6)     // Catch: org.json.JSONException -> L17c
            if (r12 != 0) goto Lbe
            K9.i r12 = p038be.C3122k.f36020e     // Catch: org.json.JSONException -> L17c
            java.util.Map r13 = r12.f10729b     // Catch: org.json.JSONException -> L17c
            java.util.HashMap r13 = (java.util.HashMap) r13     // Catch: org.json.JSONException -> L17c
            java.lang.Object r13 = r13.get(r6)     // Catch: org.json.JSONException -> L17c
            java.lang.String r13 = (java.lang.String) r13     // Catch: org.json.JSONException -> L17c
            if (r13 == 0) goto L14f
            boolean r14 = r0.contains(r13)     // Catch: org.json.JSONException -> L17c
            if (r14 == 0) goto Lbe
            java.lang.Object r14 = r1.get(r6)     // Catch: org.json.JSONException -> Lbe
            if (r14 == 0) goto Lbe
            java.util.Map r12 = r12.f10730c     // Catch: org.json.JSONException -> Lbe
            java.util.HashMap r12 = (java.util.HashMap) r12     // Catch: org.json.JSONException -> Lbe
            java.lang.Object r12 = r12.get(r13)     // Catch: org.json.JSONException -> Lbe
            java.lang.Integer r12 = (java.lang.Integer) r12     // Catch: org.json.JSONException -> Lbe
            if (r12 == 0) goto Lfd
            int r12 = r12.intValue()     // Catch: org.json.JSONException -> Lbe
            goto Lfe
        Lfd:
            r12 = r5
        Lfe:
            if (r12 == r11) goto L144
            if (r12 == r10) goto L135
            if (r12 == r9) goto L127
            if (r12 == r8) goto L117
            if (r12 == r7) goto L109
            goto Lbe
        L109:
            long r14 = r1.optLong(r6)     // Catch: org.json.JSONException -> Lbe
            java.util.regex.Pattern r6 = p146ge.C4992a.f58768a     // Catch: org.json.JSONException -> Lbe
            r16 = 1000(0x3e8, double:4.94E-321)
            long r14 = r14 * r16
            r3.putLong(r13, r14)     // Catch: org.json.JSONException -> Lbe
            goto Lbe
        L117:
            boolean r6 = r14 instanceof java.lang.String     // Catch: org.json.JSONException -> Lbe
            if (r6 == 0) goto Lbe
            java.lang.String r14 = (java.lang.String) r14     // Catch: org.json.JSONException -> Lbe
            java.util.Calendar r6 = p165he.a.c(r14)     // Catch: org.json.JSONException -> Lbe
            if (r6 == 0) goto Lbe
            r3.putString(r13, r14)     // Catch: org.json.JSONException -> Lbe
            goto Lbe
        L127:
            double r14 = r1.optDouble(r6)     // Catch: org.json.JSONException -> Lbe
            boolean r6 = java.lang.Double.isNaN(r14)     // Catch: org.json.JSONException -> Lbe
            if (r6 != 0) goto Lbe
            r3.putDouble(r13, r14)     // Catch: org.json.JSONException -> Lbe
            goto Lbe
        L135:
            boolean r6 = r14 instanceof java.lang.Integer     // Catch: org.json.JSONException -> Lbe
            if (r6 == 0) goto Lbe
            java.lang.Integer r14 = (java.lang.Integer) r14     // Catch: org.json.JSONException -> Lbe
            int r6 = r14.intValue()     // Catch: org.json.JSONException -> Lbe
            r3.putInt(r13, r6)     // Catch: org.json.JSONException -> Lbe
            goto Lbe
        L144:
            boolean r6 = r14 instanceof java.lang.String     // Catch: org.json.JSONException -> Lbe
            if (r6 == 0) goto Lbe
            java.lang.String r14 = (java.lang.String) r14     // Catch: org.json.JSONException -> Lbe
            r3.putString(r13, r14)     // Catch: org.json.JSONException -> Lbe
            goto Lbe
        L14f:
            java.lang.Object r12 = r1.get(r6)     // Catch: org.json.JSONException -> L17c
            boolean r13 = r12 instanceof java.lang.String     // Catch: org.json.JSONException -> L17c
            if (r13 == 0) goto L15e
            java.lang.String r12 = (java.lang.String) r12     // Catch: org.json.JSONException -> L17c
            r3.putString(r6, r12)     // Catch: org.json.JSONException -> L17c
            goto Lbe
        L15e:
            boolean r13 = r12 instanceof java.lang.Integer     // Catch: org.json.JSONException -> L17c
            if (r13 == 0) goto L16d
            java.lang.Integer r12 = (java.lang.Integer) r12     // Catch: org.json.JSONException -> L17c
            int r12 = r12.intValue()     // Catch: org.json.JSONException -> L17c
            r3.putInt(r6, r12)     // Catch: org.json.JSONException -> L17c
            goto Lbe
        L16d:
            boolean r13 = r12 instanceof java.lang.Double     // Catch: org.json.JSONException -> L17c
            if (r13 == 0) goto Lbe
            java.lang.Double r12 = (java.lang.Double) r12     // Catch: org.json.JSONException -> L17c
            double r12 = r12.doubleValue()     // Catch: org.json.JSONException -> L17c
            r3.putDouble(r6, r12)     // Catch: org.json.JSONException -> L17c
            goto Lbe
        L17c:
            return
    }

    public final int hashCode() {
            r4 = this;
            r0 = 17
            android.os.Bundle r1 = r4.f36022b
            if (r1 == 0) goto L2a
            java.util.Set r2 = r1.keySet()
            java.util.Iterator r2 = r2.iterator()
        Le:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2a
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r3 = r1.get(r3)
            int r0 = r0 * 31
            if (r3 == 0) goto L27
            int r3 = r3.hashCode()
            goto L28
        L27:
            r3 = 0
        L28:
            int r0 = r0 + r3
            goto Le
        L2a:
            int r0 = r0 * 31
            java.util.ArrayList r4 = r4.f36021a
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 2
            java.util.ArrayList r1 = r2.f36021a
            com.google.android.gms.internal.measurement.C4609h0.v(r3, r0, r1)
            r0 = 3
            android.os.Bundle r1 = r2.f36022b
            com.google.android.gms.internal.measurement.C4609h0.k(r3, r0, r1)
            int r2 = r2.f36023c
            r0 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r0)
            r3.writeInt(r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
