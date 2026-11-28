package L6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements android.content.SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile L6.a f11623b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.SharedPreferences f11624a;

    public a(android.content.Context r12) {
            r11 = this;
            r11.<init>()
            java.lang.String r0 = "com.apple.android.music.library_preferences"
            r1 = 0
            android.content.SharedPreferences r0 = r12.getSharedPreferences(r0, r1)
            r11.f11624a = r0
            r0.registerOnSharedPreferenceChangeListener(r11)
            java.util.concurrent.CopyOnWriteArraySet r11 = new java.util.concurrent.CopyOnWriteArraySet
            r11.<init>()
            java.lang.String r11 = "version"
            boolean r2 = r0.contains(r11)
            r3 = 1
            if (r2 != 0) goto L69
            java.lang.String r2 = "com.apple.android.music.playback_preferences"
            android.content.SharedPreferences r12 = r12.getSharedPreferences(r2, r1)
            java.lang.String r2 = "initial_library_revision_steps"
            boolean r4 = r12.contains(r2)
            if (r4 != 0) goto L2c
            goto L69
        L2c:
            r4 = 0
            java.lang.String r4 = r12.getString(r2, r4)
            java.lang.String r5 = "cloud_revision"
            r6 = 0
            long r6 = r12.getLong(r5, r6)
            java.lang.String r8 = "pins_download"
            boolean r9 = r12.getBoolean(r8, r1)
            android.content.SharedPreferences$Editor r10 = r0.edit()
            android.content.SharedPreferences$Editor r10 = r10.putInt(r11, r3)
            android.content.SharedPreferences$Editor r4 = r10.putString(r2, r4)
            android.content.SharedPreferences$Editor r4 = r4.putLong(r5, r6)
            android.content.SharedPreferences$Editor r4 = r4.putBoolean(r8, r9)
            r4.apply()
            android.content.SharedPreferences$Editor r12 = r12.edit()
            android.content.SharedPreferences$Editor r12 = r12.remove(r2)
            android.content.SharedPreferences$Editor r12 = r12.remove(r5)
            android.content.SharedPreferences$Editor r12 = r12.remove(r8)
            r12.apply()
        L69:
            int r12 = r0.getInt(r11, r1)
            if (r12 == r3) goto L7a
            android.content.SharedPreferences$Editor r12 = r0.edit()
            android.content.SharedPreferences$Editor r11 = r12.putInt(r11, r3)
            r11.apply()
        L7a:
            return
    }

    public static L6.a d(android.content.Context r2) {
            L6.a r0 = L6.a.f11623b
            if (r0 != 0) goto L17
            java.lang.Class<L6.a> r0 = L6.a.class
            monitor-enter(r0)
            L6.a r1 = new L6.a     // Catch: java.lang.Throwable -> L14
            android.content.Context r2 = r2.getApplicationContext()     // Catch: java.lang.Throwable -> L14
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L14
            L6.a.f11623b = r1     // Catch: java.lang.Throwable -> L14
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            goto L17
        L14:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r2
        L17:
            L6.a r2 = L6.a.f11623b
            return r2
    }

    public final B6.h a() {
            r5 = this;
            java.lang.String r0 = "initial_library_revision_steps"
            r1 = 0
            android.content.SharedPreferences r5 = r5.f11624a
            java.lang.String r5 = r5.getString(r0, r1)
            if (r5 == 0) goto L3b
            B6.h r0 = new B6.h
            r0.<init>()
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L36
            r1.<init>(r5)     // Catch: org.json.JSONException -> L36
            java.lang.String r5 = "itemsVersion"
            int r5 = r1.getInt(r5)     // Catch: org.json.JSONException -> L36
            java.lang.String r2 = "playlistVersion"
            int r2 = r1.getInt(r2)     // Catch: org.json.JSONException -> L36
            java.lang.String r3 = "lyricsVersion"
            int r3 = r1.getInt(r3)     // Catch: org.json.JSONException -> L36
            java.lang.String r4 = "tastesVersion"
            int r1 = r1.getInt(r4)     // Catch: org.json.JSONException -> L36
            r0.f900a = r5     // Catch: org.json.JSONException -> L36
            r0.f901b = r2     // Catch: org.json.JSONException -> L36
            r0.f902c = r3     // Catch: org.json.JSONException -> L36
            r0.f903d = r1     // Catch: org.json.JSONException -> L36
            goto L3a
        L36:
            r5 = move-exception
            r5.printStackTrace()
        L3a:
            return r0
        L3b:
            B6.h r5 = new B6.h
            r5.<init>()
            return r5
    }

    public final void b(B6.h r4) {
            r3 = this;
            android.content.SharedPreferences r3 = r3.f11624a
            android.content.SharedPreferences$Editor r3 = r3.edit()
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "itemsVersion"
            int r2 = r4.f900a     // Catch: org.json.JSONException -> L28
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L28
            java.lang.String r1 = "playlistVersion"
            int r2 = r4.f901b     // Catch: org.json.JSONException -> L28
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L28
            java.lang.String r1 = "lyricsVersion"
            int r2 = r4.f902c     // Catch: org.json.JSONException -> L28
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L28
            java.lang.String r1 = "tastesVersion"
            int r4 = r4.f903d     // Catch: org.json.JSONException -> L28
            r0.put(r1, r4)     // Catch: org.json.JSONException -> L28
            goto L2c
        L28:
            r4 = move-exception
            r4.printStackTrace()
        L2c:
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "initial_library_revision_steps"
            android.content.SharedPreferences$Editor r3 = r3.putString(r0, r4)
            r3.apply()
            return
    }

    public final void c(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.f11624a
            java.lang.String r0 = "pins_download"
            Hd.w.c(r1, r0, r2)
            if (r2 == 0) goto L24
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            if (r1 == 0) goto L24
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            r2 = 0
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            zh.m r1 = r1.l0(r2)
            J3.B r2 = new J3.B
            r2.<init>()
            Fh.a$j r0 = Fh.a.f4432e
            r1.j(r2, r0)
        L24:
            return
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(android.content.SharedPreferences r1, java.lang.String r2) {
            r0 = this;
            return
    }
}
