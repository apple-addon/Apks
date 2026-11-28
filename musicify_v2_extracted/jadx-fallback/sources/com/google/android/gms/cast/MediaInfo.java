package com.google.android.gms.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MediaInfo extends p304oe.a implements com.google.android.gms.common.internal.ReflectedParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.cast.MediaInfo> CREATOR = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final java.lang.String f52767H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final java.lang.String f52768L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final java.lang.String f52769M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final java.lang.String f52770Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final org.json.JSONObject f52771T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f52772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f52773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f52774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p038be.C3122k f52775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f52776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ArrayList f52777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p038be.r f52778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.String f52779h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.util.ArrayList f52780j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.util.ArrayList f52781k;
    public final java.lang.String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p038be.C3129s f52782x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final long f52783y;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f52784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f52785b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f52786c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p038be.C3122k f52787d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f52788e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public java.lang.String f52789f;

        public a(java.lang.String r3) {
                r2 = this;
                r2.<init>()
                r0 = -1
                r2.f52785b = r0
                r0 = -1
                r2.f52788e = r0
                r2.f52784a = r3
                return
        }
    }

    static {
            java.util.regex.Pattern r0 = p146ge.C4992a.f58768a
            be.U r0 = new be.U
            r0.<init>()
            com.google.android.gms.cast.MediaInfo.CREATOR = r0
            return
    }

    public MediaInfo(java.lang.String r2, int r3, java.lang.String r4, p038be.C3122k r5, long r6, java.util.ArrayList r8, p038be.r r9, java.lang.String r10, java.util.ArrayList r11, java.util.ArrayList r12, java.lang.String r13, p038be.C3129s r14, long r15, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20) {
            r1 = this;
            r0 = r18
            r1.<init>()
            r1.f52772a = r2
            r1.f52773b = r3
            r1.f52774c = r4
            r1.f52775d = r5
            r1.f52776e = r6
            r1.f52777f = r8
            r1.f52778g = r9
            r1.f52779h = r10
            r2 = 0
            if (r10 == 0) goto L27
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: org.json.JSONException -> L22
            java.lang.String r4 = r1.f52779h     // Catch: org.json.JSONException -> L22
            r3.<init>(r4)     // Catch: org.json.JSONException -> L22
            r1.f52771T = r3     // Catch: org.json.JSONException -> L22
            goto L29
        L22:
            r1.f52771T = r2
            r1.f52779h = r2
            goto L29
        L27:
            r1.f52771T = r2
        L29:
            r1.f52780j = r11
            r1.f52781k = r12
            r1.l = r13
            r1.f52782x = r14
            r2 = r15
            r1.f52783y = r2
            r2 = r17
            r1.f52767H = r2
            r1.f52768L = r0
            r2 = r19
            r1.f52769M = r2
            r2 = r20
            r1.f52770Q = r2
            java.lang.String r1 = r1.f52772a
            if (r1 != 0) goto L53
            if (r0 != 0) goto L53
            if (r13 == 0) goto L4b
            goto L53
        L4b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Either contentID or contentUrl or entity should be set"
            r1.<init>(r2)
            throw r1
        L53:
            return
    }

    public MediaInfo(org.json.JSONObject r34) throws org.json.JSONException {
            r33 = this;
            r0 = r34
            java.lang.String r1 = "contentId"
            java.lang.String r1 = r0.optString(r1)
            r16 = 0
            r17 = 0
            r2 = -1
            r3 = 0
            r4 = 0
            r5 = -1
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = -1
            r18 = 0
            r19 = 0
            r0 = r33
            r0.<init>(r1, r2, r3, r4, r5, r7, r8, r9, r10, r11, r12, r13, r14, r16, r17, r18, r19)
            java.lang.String r1 = "streamType"
            java.lang.String r2 = "NONE"
            r3 = r34
            java.lang.String r1 = r3.optString(r1, r2)
            boolean r4 = r2.equals(r1)
            r5 = -1
            r6 = 2
            r7 = 1
            r8 = 0
            if (r4 == 0) goto L3a
            r0.f52773b = r8
            goto L52
        L3a:
            java.lang.String r4 = "BUFFERED"
            boolean r4 = r4.equals(r1)
            if (r4 == 0) goto L45
            r0.f52773b = r7
            goto L52
        L45:
            java.lang.String r4 = "LIVE"
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L50
            r0.f52773b = r6
            goto L52
        L50:
            r0.f52773b = r5
        L52:
            java.lang.String r1 = "contentType"
            java.lang.String r1 = p146ge.C4992a.b(r3, r1)
            r0.f52774c = r1
            java.lang.String r1 = "metadata"
            boolean r4 = r3.has(r1)
            if (r4 == 0) goto L76
            org.json.JSONObject r1 = r3.getJSONObject(r1)
            java.lang.String r4 = "metadataType"
            int r4 = r1.getInt(r4)
            be.k r9 = new be.k
            r9.<init>(r4)
            r0.f52775d = r9
            r9.f0(r1)
        L76:
            r9 = -1
            r0.f52776e = r9
            int r1 = r0.f52773b
            r9 = 4652007308841189376(0x408f400000000000, double:1000.0)
            r11 = 0
            if (r1 == r6) goto Lab
            java.lang.String r1 = "duration"
            boolean r4 = r3.has(r1)
            if (r4 == 0) goto Lab
            boolean r4 = r3.isNull(r1)
            if (r4 != 0) goto Lab
            double r13 = r3.optDouble(r1, r11)
            boolean r1 = java.lang.Double.isNaN(r13)
            if (r1 != 0) goto Lab
            boolean r1 = java.lang.Double.isInfinite(r13)
            if (r1 != 0) goto Lab
            int r1 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r1 < 0) goto Lab
            double r13 = r13 * r9
            long r13 = (long) r13
            r0.f52776e = r13
        Lab:
            java.lang.String r1 = "tracks"
            boolean r4 = r3.has(r1)
            java.lang.String r15 = "customData"
            r5 = 4
            r17 = r9
            if (r4 == 0) goto L1c4
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            org.json.JSONArray r1 = r3.getJSONArray(r1)
            r10 = r8
            r19 = r11
        Lc4:
            int r11 = r1.length()
            if (r10 >= r11) goto L1ba
            org.json.JSONObject r11 = r1.getJSONObject(r10)
            java.lang.String r12 = "trackId"
            long r22 = r11.getLong(r12)
            java.lang.String r12 = "type"
            java.lang.String r12 = r11.optString(r12)
            java.lang.String r14 = "TEXT"
            boolean r14 = r14.equals(r12)
            if (r14 == 0) goto Le5
            r24 = r7
            goto Lfd
        Le5:
            java.lang.String r14 = "AUDIO"
            boolean r14 = r14.equals(r12)
            if (r14 == 0) goto Lf0
            r24 = r6
            goto Lfd
        Lf0:
            java.lang.String r14 = "VIDEO"
            boolean r12 = r14.equals(r12)
            if (r12 == 0) goto Lfb
            r24 = 3
            goto Lfd
        Lfb:
            r24 = r8
        Lfd:
            java.lang.String r12 = "trackContentId"
            java.lang.String r25 = p146ge.C4992a.b(r11, r12)
            java.lang.String r12 = "trackContentType"
            java.lang.String r26 = p146ge.C4992a.b(r11, r12)
            java.lang.String r12 = "name"
            java.lang.String r27 = p146ge.C4992a.b(r11, r12)
            java.lang.String r12 = "language"
            java.lang.String r28 = p146ge.C4992a.b(r11, r12)
            java.lang.String r12 = "subtype"
            boolean r14 = r11.has(r12)
            if (r14 == 0) goto L15b
            java.lang.String r12 = r11.getString(r12)
            java.lang.String r14 = "SUBTITLES"
            boolean r14 = r14.equals(r12)
            if (r14 == 0) goto L12c
            r29 = r7
            goto L15d
        L12c:
            java.lang.String r14 = "CAPTIONS"
            boolean r14 = r14.equals(r12)
            if (r14 == 0) goto L137
            r29 = r6
            goto L15d
        L137:
            java.lang.String r14 = "DESCRIPTIONS"
            boolean r14 = r14.equals(r12)
            if (r14 == 0) goto L142
            r29 = 3
            goto L15d
        L142:
            java.lang.String r14 = "CHAPTERS"
            boolean r14 = r14.equals(r12)
            if (r14 == 0) goto L14d
            r29 = r5
            goto L15d
        L14d:
            java.lang.String r14 = "METADATA"
            boolean r12 = r14.equals(r12)
            if (r12 == 0) goto L158
            r29 = 5
            goto L15d
        L158:
            r29 = -1
            goto L15d
        L15b:
            r29 = r8
        L15d:
            java.lang.String r12 = "roles"
            boolean r14 = r11.has(r12)
            if (r14 == 0) goto L19f
            com.google.android.gms.internal.cast.d1 r14 = com.google.android.gms.internal.cast.AbstractC4394f1.f53123b
            java.lang.Object[] r14 = new java.lang.Object[r5]
            org.json.JSONArray r12 = r11.getJSONArray(r12)
            r5 = r8
            r9 = r5
        L16f:
            int r6 = r12.length()
            if (r5 >= r6) goto L196
            java.lang.String r6 = r12.optString(r5)
            r6.getClass()
            r32 = r7
            int r7 = r14.length
            int r8 = r9 + 1
            int r13 = com.google.android.gms.internal.cast.E2.a(r7, r8)
            if (r13 > r7) goto L188
            goto L18d
        L188:
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r14, r13)
            r14 = r7
        L18d:
            r14[r9] = r6
            int r5 = r5 + 1
            r9 = r8
            r7 = r32
            r8 = 0
            goto L16f
        L196:
            r32 = r7
            com.google.android.gms.internal.cast.m1 r5 = com.google.android.gms.internal.cast.AbstractC4394f1.q(r9, r14)
            r30 = r5
            goto L1a3
        L19f:
            r32 = r7
            r30 = 0
        L1a3:
            org.json.JSONObject r31 = r11.optJSONObject(r15)
            com.google.android.gms.cast.MediaTrack r21 = new com.google.android.gms.cast.MediaTrack
            r21.<init>(r22, r24, r25, r26, r27, r28, r29, r30, r31)
            r5 = r21
            r4.add(r5)
            int r10 = r10 + 1
            r7 = r32
            r5 = 4
            r6 = 2
            r8 = 0
            goto Lc4
        L1ba:
            r32 = r7
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r4)
            r0.f52777f = r1
            goto L1cb
        L1c4:
            r32 = r7
            r19 = r11
            r1 = 0
            r0.f52777f = r1
        L1cb:
            java.lang.String r1 = "textTrackStyle"
            boolean r4 = r3.has(r1)
            if (r4 == 0) goto L335
            org.json.JSONObject r1 = r3.getJSONObject(r1)
            be.r r4 = new be.r
            r4.<init>()
            java.lang.String r5 = "fontScale"
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r5 = r1.optDouble(r5, r6)
            float r5 = (float) r5
            r4.f36080a = r5
            java.lang.String r5 = "foregroundColor"
            java.lang.String r5 = r1.optString(r5)
            int r5 = p038be.r.b0(r5)
            r4.f36081b = r5
            java.lang.String r5 = "backgroundColor"
            java.lang.String r5 = r1.optString(r5)
            int r5 = p038be.r.b0(r5)
            r4.f36082c = r5
            java.lang.String r5 = "edgeType"
            boolean r6 = r1.has(r5)
            if (r6 == 0) goto L241
            java.lang.String r5 = r1.getString(r5)
            boolean r6 = r2.equals(r5)
            if (r6 == 0) goto L215
            r6 = 0
            r4.f36083d = r6
            goto L241
        L215:
            java.lang.String r6 = "OUTLINE"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L222
            r6 = r32
        L21f:
            r4.f36083d = r6
            goto L241
        L222:
            java.lang.String r6 = "DROP_SHADOW"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L22c
            r6 = 2
            goto L21f
        L22c:
            java.lang.String r6 = "RAISED"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L236
            r6 = 3
            goto L21f
        L236:
            java.lang.String r6 = "DEPRESSED"
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L241
            r5 = 4
            r4.f36083d = r5
        L241:
            java.lang.String r5 = "edgeColor"
            java.lang.String r5 = r1.optString(r5)
            int r5 = p038be.r.b0(r5)
            r4.f36084e = r5
            java.lang.String r5 = "windowType"
            boolean r6 = r1.has(r5)
            java.lang.String r7 = "NORMAL"
            if (r6 == 0) goto L264
            java.lang.String r5 = r1.getString(r5)
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L266
            r6 = 0
            r4.f36085f = r6
        L264:
            r6 = 2
            goto L27b
        L266:
            boolean r2 = r7.equals(r5)
            if (r2 == 0) goto L270
            r6 = 1
            r4.f36085f = r6
            goto L264
        L270:
            java.lang.String r2 = "ROUNDED_CORNERS"
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L264
            r6 = 2
            r4.f36085f = r6
        L27b:
            java.lang.String r2 = "windowColor"
            java.lang.String r2 = r1.optString(r2)
            int r2 = p038be.r.b0(r2)
            r4.f36086g = r2
            int r2 = r4.f36085f
            if (r2 != r6) goto L294
            java.lang.String r2 = "windowRoundedCornerRadius"
            r6 = 0
            int r2 = r1.optInt(r2, r6)
            r4.f36087h = r2
        L294:
            java.lang.String r2 = "fontFamily"
            java.lang.String r2 = p146ge.C4992a.b(r1, r2)
            r4.f36088j = r2
            java.lang.String r2 = "fontGenericFamily"
            boolean r5 = r1.has(r2)
            if (r5 == 0) goto L2f5
            java.lang.String r2 = r1.getString(r2)
            java.lang.String r5 = "SANS_SERIF"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L2b4
            r6 = 0
            r4.f36089k = r6
            goto L2f5
        L2b4:
            java.lang.String r5 = "MONOSPACED_SANS_SERIF"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L2c0
            r6 = 1
        L2bd:
            r4.f36089k = r6
            goto L2f5
        L2c0:
            java.lang.String r5 = "SERIF"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L2ca
            r6 = 2
            goto L2bd
        L2ca:
            java.lang.String r5 = "MONOSPACED_SERIF"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L2d4
            r6 = 3
            goto L2bd
        L2d4:
            java.lang.String r5 = "CASUAL"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L2e0
            r5 = 4
        L2dd:
            r4.f36089k = r5
            goto L2f5
        L2e0:
            java.lang.String r5 = "CURSIVE"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L2ea
            r5 = 5
            goto L2dd
        L2ea:
            java.lang.String r5 = "SMALL_CAPITALS"
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L2f5
            r2 = 6
            r4.f36089k = r2
        L2f5:
            java.lang.String r2 = "fontStyle"
            boolean r5 = r1.has(r2)
            if (r5 == 0) goto L32b
            java.lang.String r2 = r1.getString(r2)
            boolean r5 = r7.equals(r2)
            if (r5 == 0) goto L30b
            r6 = 0
            r4.l = r6
            goto L32b
        L30b:
            java.lang.String r5 = "BOLD"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L317
            r6 = 1
        L314:
            r4.l = r6
            goto L32b
        L317:
            java.lang.String r5 = "ITALIC"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L321
            r6 = 2
            goto L314
        L321:
            java.lang.String r5 = "BOLD_ITALIC"
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L32b
            r6 = 3
            goto L314
        L32b:
            org.json.JSONObject r1 = r1.optJSONObject(r15)
            r4.f36091y = r1
            r0.f52778g = r4
            r1 = 0
            goto L338
        L335:
            r1 = 0
            r0.f52778g = r1
        L338:
            r33.a0(r34)
            org.json.JSONObject r2 = r3.optJSONObject(r15)
            r0.f52771T = r2
            java.lang.String r2 = "entity"
            java.lang.String r2 = p146ge.C4992a.b(r3, r2)
            r0.l = r2
            java.lang.String r2 = "atvEntity"
            java.lang.String r2 = p146ge.C4992a.b(r3, r2)
            r0.f52767H = r2
            java.lang.String r2 = "vmapAdsRequest"
            org.json.JSONObject r2 = r3.optJSONObject(r2)
            if (r2 != 0) goto L35b
            r13 = r1
            goto L36c
        L35b:
            java.lang.String r1 = "adTagUrl"
            java.lang.String r1 = p146ge.C4992a.b(r2, r1)
            java.lang.String r4 = "adsResponse"
            java.lang.String r2 = p146ge.C4992a.b(r2, r4)
            be.s r13 = new be.s
            r13.<init>(r1, r2)
        L36c:
            r0.f52782x = r13
            java.lang.String r1 = "startAbsoluteTime"
            boolean r2 = r3.has(r1)
            if (r2 == 0) goto L395
            boolean r2 = r3.isNull(r1)
            if (r2 != 0) goto L395
            double r1 = r3.optDouble(r1)
            boolean r4 = java.lang.Double.isNaN(r1)
            if (r4 != 0) goto L395
            boolean r4 = java.lang.Double.isInfinite(r1)
            if (r4 != 0) goto L395
            int r4 = (r1 > r19 ? 1 : (r1 == r19 ? 0 : -1))
            if (r4 < 0) goto L395
            double r1 = r1 * r17
            long r1 = (long) r1
            r0.f52783y = r1
        L395:
            java.lang.String r1 = "contentUrl"
            boolean r2 = r3.has(r1)
            if (r2 == 0) goto L3a3
            java.lang.String r1 = r3.optString(r1)
            r0.f52768L = r1
        L3a3:
            java.lang.String r1 = "hlsSegmentFormat"
            java.lang.String r1 = p146ge.C4992a.b(r3, r1)
            r0.f52769M = r1
            java.lang.String r1 = "hlsVideoSegmentFormat"
            java.lang.String r1 = p146ge.C4992a.b(r3, r1)
            r0.f52770Q = r1
            return
    }

    public final void a0(org.json.JSONObject r43) throws org.json.JSONException {
            r42 = this;
            r1 = r42
            r2 = r43
            java.lang.String r3 = "whenSkippable"
            java.lang.String r0 = "breaks"
            boolean r4 = r2.has(r0)
            java.lang.String r5 = "duration"
            r6 = 1000(0x3e8, double:4.94E-321)
            java.lang.String r8 = "id"
            r9 = 0
            r10 = 0
            if (r4 == 0) goto Lbb
            org.json.JSONArray r4 = r2.getJSONArray(r0)
            java.util.ArrayList r11 = new java.util.ArrayList
            int r0 = r4.length()
            r11.<init>(r0)
            r12 = r9
        L24:
            int r0 = r4.length()
            if (r12 >= r0) goto Lb1
            org.json.JSONObject r0 = r4.getJSONObject(r12)
            if (r0 != 0) goto L35
        L30:
            r25 = r6
        L32:
            r15 = r10
            goto La2
        L35:
            boolean r13 = r0.has(r8)
            if (r13 == 0) goto L30
            java.lang.String r13 = "position"
            boolean r14 = r0.has(r13)
            if (r14 != 0) goto L44
            goto L30
        L44:
            java.lang.String r18 = r0.getString(r8)     // Catch: org.json.JSONException -> L83
            long r13 = r0.getLong(r13)     // Catch: org.json.JSONException -> L83
            java.util.regex.Pattern r15 = p146ge.C4992a.f58768a     // Catch: org.json.JSONException -> L83
            long r16 = r13 * r6
            java.lang.String r13 = "isWatched"
            boolean r21 = r0.optBoolean(r13)     // Catch: org.json.JSONException -> L83
            long r13 = r0.optLong(r5)     // Catch: org.json.JSONException -> L83
            long r19 = r13 * r6
            java.lang.String r13 = "breakClipIds"
            org.json.JSONArray r13 = r0.optJSONArray(r13)     // Catch: org.json.JSONException -> L83
            java.lang.String[] r14 = new java.lang.String[r9]     // Catch: org.json.JSONException -> L83
            if (r13 == 0) goto L87
            int r14 = r13.length()     // Catch: org.json.JSONException -> L83
            java.lang.String[] r14 = new java.lang.String[r14]     // Catch: org.json.JSONException -> L83
            r25 = r6
            r15 = r9
        L6f:
            int r6 = r13.length()     // Catch: org.json.JSONException -> L7e
            if (r15 >= r6) goto L80
            java.lang.String r6 = r13.getString(r15)     // Catch: org.json.JSONException -> L7e
            r14[r15] = r6     // Catch: org.json.JSONException -> L7e
            int r15 = r15 + 1
            goto L6f
        L7e:
            r0 = move-exception
            goto L9c
        L80:
            r22 = r14
            goto L8a
        L83:
            r0 = move-exception
            r25 = r6
            goto L9c
        L87:
            r25 = r6
            goto L80
        L8a:
            java.lang.String r6 = "isEmbedded"
            boolean r23 = r0.optBoolean(r6)     // Catch: org.json.JSONException -> L7e
            java.lang.String r6 = "expanded"
            boolean r24 = r0.optBoolean(r6)     // Catch: org.json.JSONException -> L7e
            be.b r15 = new be.b     // Catch: org.json.JSONException -> L7e
            r15.<init>(r16, r18, r19, r21, r22, r23, r24)     // Catch: org.json.JSONException -> L7e
            goto La2
        L9c:
            r0.getMessage()
            java.util.Locale r0 = java.util.Locale.ROOT
            goto L32
        La2:
            if (r15 == 0) goto Lad
            r11.add(r15)
            int r12 = r12 + 1
            r6 = r25
            goto L24
        Lad:
            r11.clear()
            goto Lb3
        Lb1:
            r25 = r6
        Lb3:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r11)
            r1.f52780j = r0
            goto Lbd
        Lbb:
            r25 = r6
        Lbd:
            java.lang.String r0 = "breakClips"
            boolean r4 = r2.has(r0)
            if (r4 == 0) goto L19a
            org.json.JSONArray r2 = r2.getJSONArray(r0)
            java.util.ArrayList r4 = new java.util.ArrayList
            int r0 = r2.length()
            r4.<init>(r0)
        Ld2:
            int r0 = r2.length()
            if (r9 >= r0) goto L193
            org.json.JSONObject r0 = r2.getJSONObject(r9)
            if (r0 != 0) goto Le1
        Lde:
            r0 = r10
            goto L187
        Le1:
            boolean r6 = r0.has(r8)
            if (r6 != 0) goto Le8
            goto Lde
        Le8:
            java.lang.String r28 = r0.getString(r8)     // Catch: org.json.JSONException -> L10f
            long r6 = r0.optLong(r5)     // Catch: org.json.JSONException -> L10f
            long r30 = r6 * r25
            java.lang.String r6 = "clickThroughUrl"
            java.lang.String r34 = p146ge.C4992a.b(r0, r6)     // Catch: org.json.JSONException -> L10f
            java.lang.String r6 = "contentUrl"
            java.lang.String r32 = p146ge.C4992a.b(r0, r6)     // Catch: org.json.JSONException -> L10f
            java.lang.String r6 = "mimeType"
            java.lang.String r6 = p146ge.C4992a.b(r0, r6)     // Catch: org.json.JSONException -> L10f
            if (r6 != 0) goto L10c
            java.lang.String r6 = "contentType"
            java.lang.String r6 = p146ge.C4992a.b(r0, r6)     // Catch: org.json.JSONException -> L10f
        L10c:
            r33 = r6
            goto L112
        L10f:
            r0 = move-exception
            goto L180
        L112:
            java.lang.String r6 = "title"
            java.lang.String r29 = p146ge.C4992a.b(r0, r6)     // Catch: org.json.JSONException -> L10f
            java.lang.String r6 = "customData"
            org.json.JSONObject r6 = r0.optJSONObject(r6)     // Catch: org.json.JSONException -> L10f
            java.lang.String r7 = "contentId"
            java.lang.String r36 = p146ge.C4992a.b(r0, r7)     // Catch: org.json.JSONException -> L10f
            java.lang.String r7 = "posterUrl"
            java.lang.String r37 = p146ge.C4992a.b(r0, r7)     // Catch: org.json.JSONException -> L10f
            boolean r7 = r0.has(r3)     // Catch: org.json.JSONException -> L10f
            if (r7 == 0) goto L140
            java.lang.Object r7 = r0.get(r3)     // Catch: org.json.JSONException -> L10f
            java.lang.Integer r7 = (java.lang.Integer) r7     // Catch: org.json.JSONException -> L10f
            int r7 = r7.intValue()     // Catch: org.json.JSONException -> L10f
            long r11 = (long) r7     // Catch: org.json.JSONException -> L10f
            long r11 = r11 * r25
        L13d:
            r38 = r11
            goto L143
        L140:
            r11 = -1
            goto L13d
        L143:
            java.lang.String r7 = "hlsSegmentFormat"
            java.lang.String r40 = p146ge.C4992a.b(r0, r7)     // Catch: org.json.JSONException -> L10f
            java.lang.String r7 = "vastAdsRequest"
            org.json.JSONObject r0 = r0.optJSONObject(r7)     // Catch: org.json.JSONException -> L10f
            if (r0 != 0) goto L154
            r41 = r10
            goto L167
        L154:
            java.lang.String r7 = "adTagUrl"
            java.lang.String r7 = p146ge.C4992a.b(r0, r7)     // Catch: org.json.JSONException -> L10f
            java.lang.String r11 = "adsResponse"
            java.lang.String r0 = p146ge.C4992a.b(r0, r11)     // Catch: org.json.JSONException -> L10f
            be.s r11 = new be.s     // Catch: org.json.JSONException -> L10f
            r11.<init>(r7, r0)     // Catch: org.json.JSONException -> L10f
            r41 = r11
        L167:
            be.a r27 = new be.a     // Catch: org.json.JSONException -> L10f
            if (r6 == 0) goto L171
            int r0 = r6.length()     // Catch: org.json.JSONException -> L10f
            if (r0 != 0) goto L174
        L171:
            r35 = r10
            goto L17a
        L174:
            java.lang.String r0 = r6.toString()     // Catch: org.json.JSONException -> L10f
            r35 = r0
        L17a:
            r27.<init>(r28, r29, r30, r32, r33, r34, r35, r36, r37, r38, r40, r41)     // Catch: org.json.JSONException -> L10f
            r0 = r27
            goto L187
        L180:
            r0.getMessage()
            java.util.Locale r0 = java.util.Locale.ROOT
            goto Lde
        L187:
            if (r0 == 0) goto L190
            r4.add(r0)
            int r9 = r9 + 1
            goto Ld2
        L190:
            r4.clear()
        L193:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r4)
            r1.f52781k = r0
        L19a:
            return
    }

    public final org.json.JSONObject b0() {
            r9 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "contentId"
            java.lang.String r2 = r9.f52772a     // Catch: org.json.JSONException -> L124
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L124
            java.lang.String r1 = "contentUrl"
            java.lang.String r2 = r9.f52768L     // Catch: org.json.JSONException -> L124
            r0.putOpt(r1, r2)     // Catch: org.json.JSONException -> L124
            int r1 = r9.f52773b     // Catch: org.json.JSONException -> L124
            r2 = 1
            if (r1 == r2) goto L21
            r2 = 2
            if (r1 == r2) goto L1e
            java.lang.String r1 = "NONE"
            goto L23
        L1e:
            java.lang.String r1 = "LIVE"
            goto L23
        L21:
            java.lang.String r1 = "BUFFERED"
        L23:
            java.lang.String r2 = "streamType"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L124
            java.lang.String r1 = r9.f52774c     // Catch: org.json.JSONException -> L124
            if (r1 == 0) goto L31
            java.lang.String r2 = "contentType"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L124
        L31:
            be.k r1 = r9.f52775d     // Catch: org.json.JSONException -> L124
            if (r1 == 0) goto L3e
            java.lang.String r2 = "metadata"
            org.json.JSONObject r1 = r1.d0()     // Catch: org.json.JSONException -> L124
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L124
        L3e:
            long r1 = r9.f52776e     // Catch: org.json.JSONException -> L124
            r3 = -1
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r6 = 4652007308841189376(0x408f400000000000, double:1000.0)
            java.lang.String r8 = "duration"
            if (r5 > 0) goto L53
            java.lang.Object r1 = org.json.JSONObject.NULL     // Catch: org.json.JSONException -> L124
            r0.put(r8, r1)     // Catch: org.json.JSONException -> L124
            goto L5a
        L53:
            java.util.regex.Pattern r5 = p146ge.C4992a.f58768a     // Catch: org.json.JSONException -> L124
            double r1 = (double) r1     // Catch: org.json.JSONException -> L124
            double r1 = r1 / r6
            r0.put(r8, r1)     // Catch: org.json.JSONException -> L124
        L5a:
            java.util.ArrayList r1 = r9.f52777f
            if (r1 == 0) goto L80
            org.json.JSONArray r2 = new org.json.JSONArray     // Catch: org.json.JSONException -> L124
            r2.<init>()     // Catch: org.json.JSONException -> L124
            java.util.Iterator r1 = r1.iterator()     // Catch: org.json.JSONException -> L124
        L67:
            boolean r5 = r1.hasNext()     // Catch: org.json.JSONException -> L124
            if (r5 == 0) goto L7b
            java.lang.Object r5 = r1.next()     // Catch: org.json.JSONException -> L124
            com.google.android.gms.cast.MediaTrack r5 = (com.google.android.gms.cast.MediaTrack) r5     // Catch: org.json.JSONException -> L124
            org.json.JSONObject r5 = r5.a0()     // Catch: org.json.JSONException -> L124
            r2.put(r5)     // Catch: org.json.JSONException -> L124
            goto L67
        L7b:
            java.lang.String r1 = "tracks"
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L124
        L80:
            be.r r1 = r9.f52778g     // Catch: org.json.JSONException -> L124
            if (r1 == 0) goto L8d
            java.lang.String r2 = "textTrackStyle"
            org.json.JSONObject r1 = r1.a0()     // Catch: org.json.JSONException -> L124
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L124
        L8d:
            org.json.JSONObject r1 = r9.f52771T     // Catch: org.json.JSONException -> L124
            if (r1 == 0) goto L96
            java.lang.String r2 = "customData"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L124
        L96:
            java.lang.String r1 = r9.l     // Catch: org.json.JSONException -> L124
            if (r1 == 0) goto L9f
            java.lang.String r2 = "entity"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L124
        L9f:
            java.util.ArrayList r1 = r9.f52780j     // Catch: org.json.JSONException -> L124
            if (r1 == 0) goto Lc7
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: org.json.JSONException -> L124
            r1.<init>()     // Catch: org.json.JSONException -> L124
            java.util.ArrayList r2 = r9.f52780j     // Catch: org.json.JSONException -> L124
            java.util.Iterator r2 = r2.iterator()     // Catch: org.json.JSONException -> L124
        Lae:
            boolean r5 = r2.hasNext()     // Catch: org.json.JSONException -> L124
            if (r5 == 0) goto Lc2
            java.lang.Object r5 = r2.next()     // Catch: org.json.JSONException -> L124
            be.b r5 = (p038be.C3113b) r5     // Catch: org.json.JSONException -> L124
            org.json.JSONObject r5 = r5.a0()     // Catch: org.json.JSONException -> L124
            r1.put(r5)     // Catch: org.json.JSONException -> L124
            goto Lae
        Lc2:
            java.lang.String r2 = "breaks"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L124
        Lc7:
            java.util.ArrayList r1 = r9.f52781k     // Catch: org.json.JSONException -> L124
            if (r1 == 0) goto Lef
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: org.json.JSONException -> L124
            r1.<init>()     // Catch: org.json.JSONException -> L124
            java.util.ArrayList r2 = r9.f52781k     // Catch: org.json.JSONException -> L124
            java.util.Iterator r2 = r2.iterator()     // Catch: org.json.JSONException -> L124
        Ld6:
            boolean r5 = r2.hasNext()     // Catch: org.json.JSONException -> L124
            if (r5 == 0) goto Lea
            java.lang.Object r5 = r2.next()     // Catch: org.json.JSONException -> L124
            be.a r5 = (p038be.C3112a) r5     // Catch: org.json.JSONException -> L124
            org.json.JSONObject r5 = r5.a0()     // Catch: org.json.JSONException -> L124
            r1.put(r5)     // Catch: org.json.JSONException -> L124
            goto Ld6
        Lea:
            java.lang.String r2 = "breakClips"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L124
        Lef:
            be.s r1 = r9.f52782x     // Catch: org.json.JSONException -> L124
            if (r1 == 0) goto Lfc
            java.lang.String r2 = "vmapAdsRequest"
            org.json.JSONObject r1 = r1.a0()     // Catch: org.json.JSONException -> L124
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L124
        Lfc:
            long r1 = r9.f52783y     // Catch: org.json.JSONException -> L124
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L10b
            java.lang.String r3 = "startAbsoluteTime"
            java.util.regex.Pattern r4 = p146ge.C4992a.f58768a     // Catch: org.json.JSONException -> L124
            double r1 = (double) r1     // Catch: org.json.JSONException -> L124
            double r1 = r1 / r6
            r0.put(r3, r1)     // Catch: org.json.JSONException -> L124
        L10b:
            java.lang.String r1 = "atvEntity"
            java.lang.String r2 = r9.f52767H     // Catch: org.json.JSONException -> L124
            r0.putOpt(r1, r2)     // Catch: org.json.JSONException -> L124
            java.lang.String r1 = r9.f52769M     // Catch: org.json.JSONException -> L124
            if (r1 == 0) goto L11b
            java.lang.String r2 = "hlsSegmentFormat"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L124
        L11b:
            java.lang.String r9 = r9.f52770Q     // Catch: org.json.JSONException -> L124
            if (r9 == 0) goto L124
            java.lang.String r1 = "hlsVideoSegmentFormat"
            r0.put(r1, r9)     // Catch: org.json.JSONException -> L124
        L124:
            return r0
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L5
            goto Lc2
        L5:
            boolean r1 = r8 instanceof com.google.android.gms.cast.MediaInfo
            r2 = 0
            if (r1 != 0) goto Lc
            goto Lc3
        Lc:
            com.google.android.gms.cast.MediaInfo r8 = (com.google.android.gms.cast.MediaInfo) r8
            org.json.JSONObject r1 = r7.f52771T
            if (r1 == 0) goto L14
            r3 = r2
            goto L15
        L14:
            r3 = r0
        L15:
            org.json.JSONObject r4 = r8.f52771T
            if (r4 == 0) goto L1b
            r5 = r2
            goto L1c
        L1b:
            r5 = r0
        L1c:
            if (r3 == r5) goto L20
            goto Lc3
        L20:
            if (r1 == 0) goto L2a
            if (r4 == 0) goto L2a
            boolean r1 = p384se.d.a(r1, r4)
            if (r1 == 0) goto Lc3
        L2a:
            java.lang.String r1 = r7.f52772a
            java.lang.String r3 = r8.f52772a
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Lc3
            int r1 = r7.f52773b
            int r3 = r8.f52773b
            if (r1 != r3) goto Lc3
            java.lang.String r1 = r7.f52774c
            java.lang.String r3 = r8.f52774c
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Lc3
            be.k r1 = r7.f52775d
            be.k r3 = r8.f52775d
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Lc3
            long r3 = r7.f52776e
            long r5 = r8.f52776e
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto Lc3
            java.util.ArrayList r1 = r7.f52777f
            java.util.ArrayList r3 = r8.f52777f
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Lc3
            be.r r1 = r7.f52778g
            be.r r3 = r8.f52778g
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Lc3
            java.util.ArrayList r1 = r7.f52780j
            java.util.ArrayList r3 = r8.f52780j
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Lc3
            java.util.ArrayList r1 = r7.f52781k
            java.util.ArrayList r3 = r8.f52781k
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Lc3
            java.lang.String r1 = r7.l
            java.lang.String r3 = r8.l
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Lc3
            be.s r1 = r7.f52782x
            be.s r3 = r8.f52782x
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Lc3
            long r3 = r7.f52783y
            long r5 = r8.f52783y
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto Lc3
            java.lang.String r1 = r7.f52767H
            java.lang.String r3 = r8.f52767H
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Lc3
            java.lang.String r1 = r7.f52768L
            java.lang.String r3 = r8.f52768L
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Lc3
            java.lang.String r1 = r7.f52769M
            java.lang.String r3 = r8.f52769M
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Lc3
            java.lang.String r7 = r7.f52770Q
            java.lang.String r8 = r8.f52770Q
            boolean r7 = p146ge.C4992a.d(r7, r8)
            if (r7 == 0) goto Lc3
        Lc2:
            return r0
        Lc3:
            return r2
    }

    public final int hashCode() {
            r18 = this;
            r0 = r18
            int r1 = r0.f52773b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            long r1 = r0.f52776e
            java.lang.Long r6 = java.lang.Long.valueOf(r1)
            org.json.JSONObject r1 = r0.f52771T
            java.lang.String r7 = java.lang.String.valueOf(r1)
            java.util.ArrayList r10 = r0.f52780j
            java.util.ArrayList r11 = r0.f52781k
            long r1 = r0.f52783y
            java.lang.Long r14 = java.lang.Long.valueOf(r1)
            java.lang.String r1 = r0.f52769M
            java.lang.String r2 = r0.f52770Q
            r17 = r2
            java.lang.String r2 = r0.f52772a
            java.lang.String r4 = r0.f52774c
            be.k r5 = r0.f52775d
            java.util.ArrayList r8 = r0.f52777f
            be.r r9 = r0.f52778g
            java.lang.String r12 = r0.l
            be.s r13 = r0.f52782x
            java.lang.String r15 = r0.f52767H
            r16 = r1
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17}
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r7, int r8) {
            r6 = this;
            org.json.JSONObject r0 = r6.f52771T
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            java.lang.String r0 = r0.toString()
        Lb:
            r6.f52779h = r0
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r7, r0)
            java.lang.String r2 = r6.f52772a
            if (r2 != 0) goto L19
            java.lang.String r2 = ""
        L19:
            r3 = 2
            com.google.android.gms.internal.measurement.C4609h0.s(r7, r3, r2)
            r2 = 3
            r3 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r7, r2, r3)
            int r2 = r6.f52773b
            r7.writeInt(r2)
            java.lang.String r2 = r6.f52774c
            com.google.android.gms.internal.measurement.C4609h0.s(r7, r3, r2)
            r2 = 5
            be.k r3 = r6.f52775d
            com.google.android.gms.internal.measurement.C4609h0.r(r7, r2, r3, r8)
            r2 = 6
            r3 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r7, r2, r3)
            long r4 = r6.f52776e
            r7.writeLong(r4)
            r2 = 7
            java.util.ArrayList r4 = r6.f52777f
            com.google.android.gms.internal.measurement.C4609h0.v(r7, r2, r4)
            be.r r2 = r6.f52778g
            com.google.android.gms.internal.measurement.C4609h0.r(r7, r3, r2, r8)
            r2 = 9
            java.lang.String r4 = r6.f52779h
            com.google.android.gms.internal.measurement.C4609h0.s(r7, r2, r4)
            java.util.ArrayList r2 = r6.f52780j
            if (r2 != 0) goto L55
            r2 = r1
            goto L59
        L55:
            java.util.List r2 = java.util.Collections.unmodifiableList(r2)
        L59:
            r4 = 10
            com.google.android.gms.internal.measurement.C4609h0.v(r7, r4, r2)
            java.util.ArrayList r2 = r6.f52781k
            if (r2 != 0) goto L63
            goto L67
        L63:
            java.util.List r1 = java.util.Collections.unmodifiableList(r2)
        L67:
            r2 = 11
            com.google.android.gms.internal.measurement.C4609h0.v(r7, r2, r1)
            r1 = 12
            java.lang.String r2 = r6.l
            com.google.android.gms.internal.measurement.C4609h0.s(r7, r1, r2)
            r1 = 13
            be.s r2 = r6.f52782x
            com.google.android.gms.internal.measurement.C4609h0.r(r7, r1, r2, r8)
            r8 = 14
            com.google.android.gms.internal.measurement.C4609h0.w(r7, r8, r3)
            long r1 = r6.f52783y
            r7.writeLong(r1)
            r8 = 15
            java.lang.String r1 = r6.f52767H
            com.google.android.gms.internal.measurement.C4609h0.s(r7, r8, r1)
            r8 = 16
            java.lang.String r1 = r6.f52768L
            com.google.android.gms.internal.measurement.C4609h0.s(r7, r8, r1)
            r8 = 17
            java.lang.String r1 = r6.f52769M
            com.google.android.gms.internal.measurement.C4609h0.s(r7, r8, r1)
            r8 = 18
            java.lang.String r6 = r6.f52770Q
            com.google.android.gms.internal.measurement.C4609h0.s(r7, r8, r6)
            com.google.android.gms.internal.measurement.C4609h0.y(r7, r0)
            return
    }
}
