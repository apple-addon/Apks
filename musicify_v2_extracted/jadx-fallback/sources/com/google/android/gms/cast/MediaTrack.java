package com.google.android.gms.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class MediaTrack extends p304oe.a implements com.google.android.gms.common.internal.ReflectedParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.cast.MediaTrack> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f52790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f52791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f52792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f52793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f52794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f52795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f52796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.AbstractCollection f52797h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.lang.String f52798j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final org.json.JSONObject f52799k;

    static {
            be.d0 r0 = new be.d0
            r0.<init>()
            com.google.android.gms.cast.MediaTrack.CREATOR = r0
            return
    }

    public MediaTrack(long r1, int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, int r8, java.util.List r9, org.json.JSONObject r10) {
            r0 = this;
            r0.<init>()
            r0.f52790a = r1
            r0.f52791b = r3
            r0.f52792c = r4
            r0.f52793d = r5
            r0.f52794e = r6
            r0.f52795f = r7
            r0.f52796g = r8
            java.util.AbstractCollection r9 = (java.util.AbstractCollection) r9
            r0.f52797h = r9
            r0.f52799k = r10
            return
    }

    public final org.json.JSONObject a0() {
            r6 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "trackId"
            long r2 = r6.f52790a     // Catch: org.json.JSONException -> L98
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L98
            int r1 = r6.f52791b     // Catch: org.json.JSONException -> L98
            r2 = 3
            r3 = 2
            r4 = 1
            java.lang.String r5 = "type"
            if (r1 == r4) goto L26
            if (r1 == r3) goto L20
            if (r1 == r2) goto L1a
            goto L2b
        L1a:
            java.lang.String r1 = "VIDEO"
            r0.put(r5, r1)     // Catch: org.json.JSONException -> L98
            goto L2b
        L20:
            java.lang.String r1 = "AUDIO"
            r0.put(r5, r1)     // Catch: org.json.JSONException -> L98
            goto L2b
        L26:
            java.lang.String r1 = "TEXT"
            r0.put(r5, r1)     // Catch: org.json.JSONException -> L98
        L2b:
            java.lang.String r1 = r6.f52792c     // Catch: org.json.JSONException -> L98
            if (r1 == 0) goto L34
            java.lang.String r5 = "trackContentId"
            r0.put(r5, r1)     // Catch: org.json.JSONException -> L98
        L34:
            java.lang.String r1 = r6.f52793d     // Catch: org.json.JSONException -> L98
            if (r1 == 0) goto L3d
            java.lang.String r5 = "trackContentType"
            r0.put(r5, r1)     // Catch: org.json.JSONException -> L98
        L3d:
            java.lang.String r1 = r6.f52794e     // Catch: org.json.JSONException -> L98
            if (r1 == 0) goto L46
            java.lang.String r5 = "name"
            r0.put(r5, r1)     // Catch: org.json.JSONException -> L98
        L46:
            java.lang.String r1 = r6.f52795f     // Catch: org.json.JSONException -> L98
            boolean r5 = android.text.TextUtils.isEmpty(r1)     // Catch: org.json.JSONException -> L98
            if (r5 != 0) goto L53
            java.lang.String r5 = "language"
            r0.put(r5, r1)     // Catch: org.json.JSONException -> L98
        L53:
            int r1 = r6.f52796g     // Catch: org.json.JSONException -> L98
            java.lang.String r5 = "subtype"
            if (r1 == r4) goto L7c
            if (r1 == r3) goto L76
            if (r1 == r2) goto L70
            r2 = 4
            if (r1 == r2) goto L6a
            r2 = 5
            if (r1 == r2) goto L64
            goto L81
        L64:
            java.lang.String r1 = "METADATA"
            r0.put(r5, r1)     // Catch: org.json.JSONException -> L98
            goto L81
        L6a:
            java.lang.String r1 = "CHAPTERS"
            r0.put(r5, r1)     // Catch: org.json.JSONException -> L98
            goto L81
        L70:
            java.lang.String r1 = "DESCRIPTIONS"
            r0.put(r5, r1)     // Catch: org.json.JSONException -> L98
            goto L81
        L76:
            java.lang.String r1 = "CAPTIONS"
            r0.put(r5, r1)     // Catch: org.json.JSONException -> L98
            goto L81
        L7c:
            java.lang.String r1 = "SUBTITLES"
            r0.put(r5, r1)     // Catch: org.json.JSONException -> L98
        L81:
            java.util.AbstractCollection r1 = r6.f52797h     // Catch: org.json.JSONException -> L98
            if (r1 == 0) goto L8f
            java.lang.String r2 = "roles"
            org.json.JSONArray r3 = new org.json.JSONArray     // Catch: org.json.JSONException -> L98
            r3.<init>(r1)     // Catch: org.json.JSONException -> L98
            r0.put(r2, r3)     // Catch: org.json.JSONException -> L98
        L8f:
            org.json.JSONObject r6 = r6.f52799k     // Catch: org.json.JSONException -> L98
            if (r6 == 0) goto L98
            java.lang.String r1 = "customData"
            r0.put(r1, r6)     // Catch: org.json.JSONException -> L98
        L98:
            return r0
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L5
            goto L6f
        L5:
            boolean r1 = r8 instanceof com.google.android.gms.cast.MediaTrack
            r2 = 0
            if (r1 != 0) goto Lc
            goto L70
        Lc:
            com.google.android.gms.cast.MediaTrack r8 = (com.google.android.gms.cast.MediaTrack) r8
            org.json.JSONObject r1 = r7.f52799k
            if (r1 == 0) goto L14
            r3 = r2
            goto L15
        L14:
            r3 = r0
        L15:
            org.json.JSONObject r4 = r8.f52799k
            if (r4 == 0) goto L1b
            r5 = r2
            goto L1c
        L1b:
            r5 = r0
        L1c:
            if (r3 == r5) goto L1f
            goto L70
        L1f:
            if (r1 == 0) goto L29
            if (r4 == 0) goto L29
            boolean r1 = p384se.d.a(r1, r4)
            if (r1 == 0) goto L70
        L29:
            long r3 = r7.f52790a
            long r5 = r8.f52790a
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L70
            int r1 = r7.f52791b
            int r3 = r8.f52791b
            if (r1 != r3) goto L70
            java.lang.String r1 = r7.f52792c
            java.lang.String r3 = r8.f52792c
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto L70
            java.lang.String r1 = r7.f52793d
            java.lang.String r3 = r8.f52793d
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto L70
            java.lang.String r1 = r7.f52794e
            java.lang.String r3 = r8.f52794e
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto L70
            java.lang.String r1 = r7.f52795f
            java.lang.String r3 = r8.f52795f
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto L70
            int r1 = r7.f52796g
            int r3 = r8.f52796g
            if (r1 != r3) goto L70
            java.util.AbstractCollection r7 = r7.f52797h
            java.util.AbstractCollection r8 = r8.f52797h
            boolean r7 = p146ge.C4992a.d(r7, r8)
            if (r7 == 0) goto L70
        L6f:
            return r0
        L70:
            return r2
    }

    public final int hashCode() {
            r11 = this;
            long r0 = r11.f52790a
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            int r0 = r11.f52791b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            int r0 = r11.f52796g
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            org.json.JSONObject r0 = r11.f52799k
            java.lang.String r10 = java.lang.String.valueOf(r0)
            java.lang.String r4 = r11.f52792c
            java.lang.String r5 = r11.f52793d
            java.util.AbstractCollection r9 = r11.f52797h
            java.lang.String r6 = r11.f52794e
            java.lang.String r7 = r11.f52795f
            java.lang.Object[] r11 = new java.lang.Object[]{r2, r3, r4, r5, r6, r7, r8, r9, r10}
            int r11 = java.util.Arrays.hashCode(r11)
            return r11
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            org.json.JSONObject r6 = r4.f52799k
            if (r6 != 0) goto L6
            r6 = 0
            goto La
        L6:
            java.lang.String r6 = r6.toString()
        La:
            r4.f52798j = r6
            r6 = 20293(0x4f45, float:2.8437E-41)
            int r6 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r6)
            r0 = 2
            r1 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r1)
            long r2 = r4.f52790a
            r5.writeLong(r2)
            r0 = 3
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r2)
            int r0 = r4.f52791b
            r5.writeInt(r0)
            java.lang.String r0 = r4.f52792c
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r2, r0)
            r0 = 5
            java.lang.String r3 = r4.f52793d
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r0, r3)
            r0 = 6
            java.lang.String r3 = r4.f52794e
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r0, r3)
            r0 = 7
            java.lang.String r3 = r4.f52795f
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r0, r3)
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r2)
            int r0 = r4.f52796g
            r5.writeInt(r0)
            java.util.AbstractCollection r0 = r4.f52797h
            r1 = 9
            com.google.android.gms.internal.measurement.C4609h0.t(r5, r1, r0)
            r0 = 10
            java.lang.String r4 = r4.f52798j
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r0, r4)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r6)
            return
    }
}
