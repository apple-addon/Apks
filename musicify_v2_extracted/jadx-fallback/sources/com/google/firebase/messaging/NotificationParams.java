package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class NotificationParams {
    private static final int COLOR_TRANSPARENT_IN_HEX = -16777216;
    private static final int EMPTY_JSON_ARRAY_LENGTH = 1;
    private static final java.lang.String TAG = "NotificationParams";
    private static final int VISIBILITY_MAX = 1;
    private static final int VISIBILITY_MIN = -1;
    private final android.os.Bundle data;

    public NotificationParams(android.os.Bundle r2) {
            r1 = this;
            r1.<init>()
            if (r2 == 0) goto Ld
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>(r2)
            r1.data = r0
            return
        Ld:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "data"
            r1.<init>(r2)
            throw r1
    }

    private static int getLightColor(java.lang.String r1) {
            int r1 = android.graphics.Color.parseColor(r1)
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            if (r1 == r0) goto L9
            return r1
        L9:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Transparent color is invalid"
            r1.<init>(r0)
            throw r1
    }

    private static boolean isAnalyticsKey(java.lang.String r1) {
            java.lang.String r0 = "google.c.a."
            boolean r0 = r1.startsWith(r0)
            if (r0 != 0) goto L13
            java.lang.String r0 = "from"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L11
            goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    public static boolean isNotification(android.os.Bundle r3) {
            java.lang.String r0 = "gcm.n.e"
            java.lang.String r1 = r3.getString(r0)
            java.lang.String r2 = "1"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L1f
            java.lang.String r0 = keyWithOldPrefix(r0)
            java.lang.String r3 = r3.getString(r0)
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L1d
            goto L1f
        L1d:
            r3 = 0
            return r3
        L1f:
            r3 = 1
            return r3
    }

    private static boolean isReservedKey(java.lang.String r1) {
            java.lang.String r0 = "google.c."
            boolean r0 = r1.startsWith(r0)
            if (r0 != 0) goto L1b
            java.lang.String r0 = "gcm.n."
            boolean r0 = r1.startsWith(r0)
            if (r0 != 0) goto L1b
            java.lang.String r0 = "gcm.notification."
            boolean r1 = r1.startsWith(r0)
            if (r1 == 0) goto L19
            goto L1b
        L19:
            r1 = 0
            return r1
        L1b:
            r1 = 1
            return r1
    }

    private static java.lang.String keyWithOldPrefix(java.lang.String r2) {
            java.lang.String r0 = "gcm.n."
            boolean r1 = r2.startsWith(r0)
            if (r1 != 0) goto L9
            return r2
        L9:
            java.lang.String r1 = "gcm.notification."
            java.lang.String r2 = r2.replace(r0, r1)
            return r2
    }

    private java.lang.String normalizePrefix(java.lang.String r2) {
            r1 = this;
            android.os.Bundle r0 = r1.data
            boolean r0 = r0.containsKey(r2)
            if (r0 != 0) goto L1d
            java.lang.String r0 = "gcm.n."
            boolean r0 = r2.startsWith(r0)
            if (r0 == 0) goto L1d
            java.lang.String r0 = keyWithOldPrefix(r2)
            android.os.Bundle r1 = r1.data
            boolean r1 = r1.containsKey(r0)
            if (r1 == 0) goto L1d
            return r0
        L1d:
            return r2
    }

    private static java.lang.String userFriendlyKey(java.lang.String r1) {
            java.lang.String r0 = "gcm.n."
            boolean r0 = r1.startsWith(r0)
            if (r0 == 0) goto Ld
            r0 = 6
            java.lang.String r1 = r1.substring(r0)
        Ld:
            return r1
    }

    public boolean getBoolean(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = r0.getString(r1)
            java.lang.String r1 = "1"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L15
            boolean r0 = java.lang.Boolean.parseBoolean(r0)
            if (r0 == 0) goto L13
            goto L15
        L13:
            r0 = 0
            return r0
        L15:
            r0 = 1
            return r0
    }

    public java.lang.Integer getInteger(java.lang.String r2) {
            r1 = this;
            java.lang.String r1 = r1.getString(r2)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L16
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L13
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.NumberFormatException -> L13
            return r1
        L13:
            userFriendlyKey(r2)
        L16:
            r1 = 0
            return r1
    }

    public org.json.JSONArray getJSONArray(java.lang.String r2) {
            r1 = this;
            java.lang.String r1 = r1.getString(r2)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L13
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: org.json.JSONException -> L10
            r0.<init>(r1)     // Catch: org.json.JSONException -> L10
            return r0
        L10:
            userFriendlyKey(r2)
        L13:
            r1 = 0
            return r1
    }

    public int[] getLightSettings() {
            r4 = this;
            java.lang.String r0 = "gcm.n.light_settings"
            org.json.JSONArray r4 = r4.getJSONArray(r0)
            r0 = 0
            if (r4 != 0) goto La
            return r0
        La:
            r1 = 3
            int[] r2 = new int[r1]
            int r3 = r4.length()     // Catch: java.lang.IllegalArgumentException -> L2d org.json.JSONException -> L3e
            if (r3 != r1) goto L2f
            r1 = 0
            java.lang.String r3 = r4.optString(r1)     // Catch: java.lang.IllegalArgumentException -> L2d org.json.JSONException -> L3e
            int r3 = getLightColor(r3)     // Catch: java.lang.IllegalArgumentException -> L2d org.json.JSONException -> L3e
            r2[r1] = r3     // Catch: java.lang.IllegalArgumentException -> L2d org.json.JSONException -> L3e
            r1 = 1
            int r3 = r4.optInt(r1)     // Catch: java.lang.IllegalArgumentException -> L2d org.json.JSONException -> L3e
            r2[r1] = r3     // Catch: java.lang.IllegalArgumentException -> L2d org.json.JSONException -> L3e
            r1 = 2
            int r3 = r4.optInt(r1)     // Catch: java.lang.IllegalArgumentException -> L2d org.json.JSONException -> L3e
            r2[r1] = r3     // Catch: java.lang.IllegalArgumentException -> L2d org.json.JSONException -> L3e
            return r2
        L2d:
            r1 = move-exception
            goto L37
        L2f:
            org.json.JSONException r1 = new org.json.JSONException     // Catch: java.lang.IllegalArgumentException -> L2d org.json.JSONException -> L3e
            java.lang.String r2 = "lightSettings don't have all three fields"
            r1.<init>(r2)     // Catch: java.lang.IllegalArgumentException -> L2d org.json.JSONException -> L3e
            throw r1     // Catch: java.lang.IllegalArgumentException -> L2d org.json.JSONException -> L3e
        L37:
            r4.toString()
            r1.getMessage()
            goto L41
        L3e:
            r4.toString()
        L41:
            return r0
    }

    public android.net.Uri getLink() {
            r2 = this;
            java.lang.String r0 = "gcm.n.link_android"
            java.lang.String r0 = r2.getString(r0)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L12
            java.lang.String r0 = "gcm.n.link"
            java.lang.String r0 = r2.getString(r0)
        L12:
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L1d
            android.net.Uri r2 = android.net.Uri.parse(r0)
            return r2
        L1d:
            r2 = 0
            return r2
    }

    public java.lang.Object[] getLocalizationArgsForKey(java.lang.String r4) {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            java.lang.String r4 = "_loc_args"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            org.json.JSONArray r3 = r3.getJSONArray(r4)
            if (r3 != 0) goto L19
            r3 = 0
            return r3
        L19:
            int r4 = r3.length()
            java.lang.String[] r0 = new java.lang.String[r4]
            r1 = 0
        L20:
            if (r1 >= r4) goto L2b
            java.lang.String r2 = r3.optString(r1)
            r0[r1] = r2
            int r1 = r1 + 1
            goto L20
        L2b:
            return r0
    }

    public java.lang.String getLocalizationResourceForKey(java.lang.String r2) {
            r1 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            java.lang.String r2 = "_loc_key"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.String r1 = r1.getString(r2)
            return r1
    }

    public java.lang.String getLocalizedString(android.content.res.Resources r4, java.lang.String r5, java.lang.String r6) {
            r3 = this;
            java.lang.String r0 = r3.getLocalizationResourceForKey(r6)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            r2 = 0
            if (r1 == 0) goto Lc
            return r2
        Lc:
            java.lang.String r1 = "string"
            int r5 = r4.getIdentifier(r0, r1, r5)
            if (r5 != 0) goto L1e
            java.lang.String r3 = "_loc_key"
            java.lang.String r3 = A.c.d(r6, r3)
            userFriendlyKey(r3)
            return r2
        L1e:
            java.lang.Object[] r3 = r3.getLocalizationArgsForKey(r6)
            if (r3 != 0) goto L29
            java.lang.String r3 = r4.getString(r5)
            return r3
        L29:
            java.lang.String r3 = r4.getString(r5, r3)     // Catch: java.util.MissingFormatArgumentException -> L2e
            return r3
        L2e:
            userFriendlyKey(r6)
            java.util.Arrays.toString(r3)
            return r2
    }

    public java.lang.Long getLong(java.lang.String r3) {
            r2 = this;
            java.lang.String r2 = r2.getString(r3)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L16
            long r0 = java.lang.Long.parseLong(r2)     // Catch: java.lang.NumberFormatException -> L13
            java.lang.Long r2 = java.lang.Long.valueOf(r0)     // Catch: java.lang.NumberFormatException -> L13
            return r2
        L13:
            userFriendlyKey(r3)
        L16:
            r2 = 0
            return r2
    }

    public java.lang.String getNotificationChannelId() {
            r1 = this;
            java.lang.String r0 = "gcm.n.android_channel_id"
            java.lang.String r1 = r1.getString(r0)
            return r1
    }

    public java.lang.Integer getNotificationCount() {
            r2 = this;
            java.lang.String r0 = "gcm.n.notification_count"
            java.lang.Integer r2 = r2.getInteger(r0)
            r0 = 0
            if (r2 != 0) goto La
            return r0
        La:
            int r1 = r2.intValue()
            if (r1 >= 0) goto L11
            return r0
        L11:
            return r2
    }

    public java.lang.Integer getNotificationPriority() {
            r3 = this;
            java.lang.String r0 = "gcm.n.notification_priority"
            java.lang.Integer r3 = r3.getInteger(r0)
            r0 = 0
            if (r3 != 0) goto La
            return r0
        La:
            int r1 = r3.intValue()
            r2 = -2
            if (r1 < r2) goto L1a
            int r1 = r3.intValue()
            r2 = 2
            if (r1 <= r2) goto L19
            goto L1a
        L19:
            return r3
        L1a:
            return r0
    }

    public java.lang.String getPossiblyLocalizedString(android.content.res.Resources r3, java.lang.String r4, java.lang.String r5) {
            r2 = this;
            java.lang.String r0 = r2.getString(r5)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto Lb
            return r0
        Lb:
            java.lang.String r2 = r2.getLocalizedString(r3, r4, r5)
            return r2
    }

    public java.lang.String getSoundResourceName() {
            r2 = this;
            java.lang.String r0 = "gcm.n.sound2"
            java.lang.String r0 = r2.getString(r0)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L13
            java.lang.String r0 = "gcm.n.sound"
            java.lang.String r2 = r2.getString(r0)
            return r2
        L13:
            return r0
    }

    public java.lang.String getString(java.lang.String r2) {
            r1 = this;
            android.os.Bundle r0 = r1.data
            java.lang.String r1 = r1.normalizePrefix(r2)
            java.lang.String r1 = r0.getString(r1)
            return r1
    }

    public long[] getVibrateTimings() {
            r6 = this;
            java.lang.String r0 = "gcm.n.vibrate_timings"
            org.json.JSONArray r6 = r6.getJSONArray(r0)
            r0 = 0
            if (r6 != 0) goto La
            return r0
        La:
            int r1 = r6.length()     // Catch: java.lang.Throwable -> L2c
            r2 = 1
            if (r1 <= r2) goto L24
            int r1 = r6.length()     // Catch: java.lang.Throwable -> L2c
            long[] r2 = new long[r1]     // Catch: java.lang.Throwable -> L2c
            r3 = 0
        L18:
            if (r3 >= r1) goto L23
            long r4 = r6.optLong(r3)     // Catch: java.lang.Throwable -> L2c
            r2[r3] = r4     // Catch: java.lang.Throwable -> L2c
            int r3 = r3 + 1
            goto L18
        L23:
            return r2
        L24:
            org.json.JSONException r1 = new org.json.JSONException     // Catch: java.lang.Throwable -> L2c
            java.lang.String r2 = "vibrateTimings have invalid length"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L2c
            throw r1     // Catch: java.lang.Throwable -> L2c
        L2c:
            r6.toString()
            return r0
    }

    public java.lang.Integer getVisibility() {
            r3 = this;
            java.lang.String r0 = "gcm.n.visibility"
            java.lang.Integer r3 = r3.getInteger(r0)
            r0 = 0
            if (r3 != 0) goto La
            return r0
        La:
            int r1 = r3.intValue()
            r2 = -1
            if (r1 < r2) goto L1a
            int r1 = r3.intValue()
            r2 = 1
            if (r1 <= r2) goto L19
            goto L1a
        L19:
            return r3
        L1a:
            return r0
    }

    public boolean hasImage() {
            r1 = this;
            java.lang.String r0 = "gcm.n.image"
            java.lang.String r1 = r1.getString(r0)
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            r1 = r1 ^ 1
            return r1
    }

    public boolean isNotification() {
            r1 = this;
            java.lang.String r0 = "gcm.n.e"
            boolean r1 = r1.getBoolean(r0)
            return r1
    }

    public android.os.Bundle paramsForAnalyticsIntent() {
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            android.os.Bundle r1 = r3.data
            r0.<init>(r1)
            android.os.Bundle r3 = r3.data
            java.util.Set r3 = r3.keySet()
            java.util.Iterator r3 = r3.iterator()
        L11:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L27
            java.lang.Object r1 = r3.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = isAnalyticsKey(r1)
            if (r2 != 0) goto L11
            r0.remove(r1)
            goto L11
        L27:
            return r0
    }

    public android.os.Bundle paramsWithReservedKeysRemoved() {
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            android.os.Bundle r1 = r3.data
            r0.<init>(r1)
            android.os.Bundle r3 = r3.data
            java.util.Set r3 = r3.keySet()
            java.util.Iterator r3 = r3.iterator()
        L11:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L27
            java.lang.Object r1 = r3.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = isReservedKey(r1)
            if (r2 == 0) goto L11
            r0.remove(r1)
            goto L11
        L27:
            return r0
    }
}
