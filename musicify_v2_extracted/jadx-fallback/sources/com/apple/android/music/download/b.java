package com.apple.android.music.download;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public b() {
            r0 = this;
            r0.<init>()
            return
    }

    public static org.json.JSONObject a(long r2, java.lang.String r4, java.lang.String r5) {
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "filename"
            r0.put(r1, r4)     // Catch: org.json.JSONException -> L19
            java.lang.String r4 = "file_size"
            java.lang.String r2 = java.lang.Long.toString(r2)     // Catch: org.json.JSONException -> L19
            r0.put(r4, r2)     // Catch: org.json.JSONException -> L19
            java.lang.String r2 = "item_playback_id"
            r0.put(r2, r5)     // Catch: org.json.JSONException -> L19
            return r0
        L19:
            r2 = move-exception
            r2.toString()
            r2 = 0
            return r2
    }

    public static void b(java.io.File[] r13, org.json.JSONArray r14) {
            if (r13 != 0) goto L4
            goto Le0
        L4:
            kotlin.jvm.internal.b r13 = D1.c.s(r13)
        L8:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto Le0
            java.lang.Object r0 = r13.next()
            java.io.File r0 = (java.io.File) r0
            boolean r1 = r0.isDirectory()
            r2 = 0
            r3 = 1000(0x3e8, float:1.401E-42)
            java.lang.String r4 = "getAbsolutePath(...)"
            if (r1 == 0) goto La2
            java.lang.String r1 = r0.getName()
            java.lang.String r5 = "hls"
            r6 = 1
            boolean r5 = Gj.w.y(r1, r5, r6)
            r6 = 0
            if (r5 == 0) goto L36
            java.io.File[] r0 = r0.listFiles()
            b(r0, r14)
            goto Ld9
        L36:
            kotlin.jvm.internal.l.d(r1)
            long r7 = java.lang.Long.parseLong(r1)     // Catch: java.lang.Exception -> L42
            java.lang.Long r1 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Exception -> L42
            goto L43
        L42:
            r1 = r6
        L43:
            if (r1 == 0) goto Ld9
            r0.getAbsolutePath()
            boolean r1 = r0.isDirectory()
            if (r1 != 0) goto L50
            goto Ld9
        L50:
            com.apple.android.music.playback.util.HlsDownloadInfo$Companion r1 = com.apple.android.music.playback.util.HlsDownloadInfo.Companion
            com.apple.android.music.playback.util.HlsDownloadInfo r1 = r1.deserializing(r0)
            boolean r1 = r1.isValid()
            if (r1 != 0) goto L61
            r0.getAbsolutePath()
            goto Ld9
        L61:
            boolean r1 = r0.isDirectory()
            r7 = 0
            if (r1 != 0) goto L6b
        L69:
            r9 = r7
            goto L80
        L6b:
            java.io.File[] r1 = r0.listFiles()
            if (r1 != 0) goto L72
            goto L69
        L72:
            int r5 = r1.length
            r9 = r7
        L74:
            if (r2 >= r5) goto L80
            r11 = r1[r2]
            long r11 = r11.length()
            long r9 = r9 + r11
            int r2 = r2 + 1
            goto L74
        L80:
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 != 0) goto L85
            goto Ld9
        L85:
            r0.getName()
            r0.getName()
            java.lang.String r1 = r0.getAbsolutePath()
            kotlin.jvm.internal.l.f(r1, r4)
            long r2 = (long) r3
            long r9 = r9 / r2
            java.lang.String r0 = r0.getName()
            java.lang.String r2 = "getName(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            org.json.JSONObject r6 = a(r9, r1, r0)
            goto Ld9
        La2:
            java.lang.String r1 = r0.getName()
            kotlin.jvm.internal.l.d(r1)
            r5 = 95
            r6 = 6
            int r5 = Gj.A.N(r1, r5, r2, r6)
            r7 = -1
            if (r5 != r7) goto Lb9
            r5 = 46
            int r5 = Gj.A.N(r1, r5, r2, r6)
        Lb9:
            java.lang.String r1 = r1.substring(r2, r5)
            java.lang.String r2 = "substring(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.getName()
            r0.length()
            java.lang.String r2 = r0.getAbsolutePath()
            kotlin.jvm.internal.l.f(r2, r4)
            long r4 = r0.length()
            long r6 = (long) r3
            long r4 = r4 / r6
            org.json.JSONObject r6 = a(r4, r2, r1)
        Ld9:
            if (r6 == 0) goto L8
            r14.put(r6)
            goto L8
        Le0:
            return
    }

    public static void c(java.io.File r1) {
            boolean r0 = r1.exists()     // Catch: java.lang.SecurityException -> La
            if (r0 == 0) goto Le
            r1.delete()     // Catch: java.lang.SecurityException -> La
            return
        La:
            r1 = move-exception
            r1.printStackTrace()
        Le:
            return
    }

    public final java.io.File d() {
            r0 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            java.io.File r0 = com.apple.android.music.download.a.b(r0)
            return r0
    }

    public final android.util.Pair<java.lang.String, java.lang.Integer> e(boolean r7) {
            r6 = this;
            java.lang.String r0 = p202ja.J.e()
            if (r7 == 0) goto L19
            if (r0 == 0) goto L19
            java.io.File r7 = new java.io.File
            r7.<init>(r0)
            boolean r0 = r7.isDirectory()
            if (r0 == 0) goto L14
            goto L1d
        L14:
            java.io.File r7 = r6.d()
            goto L1d
        L19:
            java.io.File r7 = r6.d()
        L1d:
            if (r7 == 0) goto Lb5
            boolean r6 = r7.isDirectory()
            if (r6 == 0) goto Lb5
            org.json.JSONArray r6 = new org.json.JSONArray
            r6.<init>()
            java.io.File[] r0 = r7.listFiles()
            b(r0, r6)
            int r0 = r6.length()
            r6.length()
            java.lang.String r1 = java.io.File.separator
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r7)
            r2.append(r1)
            java.lang.String r1 = "downloaded_assets_metadata.json"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.io.File r2 = new java.io.File
            r2.<init>(r1)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            r4 = 0
            java.lang.String r5 = "download_location"
            java.lang.String r7 = r7.getAbsolutePath()     // Catch: java.io.IOException -> L8f org.json.JSONException -> L91
            r3.put(r5, r7)     // Catch: java.io.IOException -> L8f org.json.JSONException -> L91
            java.lang.String r7 = "assets"
            r3.put(r7, r6)     // Catch: java.io.IOException -> L8f org.json.JSONException -> L91
            c(r2)     // Catch: java.io.IOException -> L8f org.json.JSONException -> L91
            java.io.BufferedWriter r6 = new java.io.BufferedWriter     // Catch: java.io.IOException -> L8f org.json.JSONException -> L91
            java.io.FileWriter r7 = new java.io.FileWriter     // Catch: java.io.IOException -> L8f org.json.JSONException -> L91
            r7.<init>(r1)     // Catch: java.io.IOException -> L8f org.json.JSONException -> L91
            r6.<init>(r7)     // Catch: java.io.IOException -> L8f org.json.JSONException -> L91
            java.lang.String r7 = r3.toString()     // Catch: java.io.IOException -> L8b org.json.JSONException -> L8d
            r6.write(r7)     // Catch: java.io.IOException -> L8b org.json.JSONException -> L8d
            r6.flush()     // Catch: java.io.IOException -> L8b org.json.JSONException -> L8d
            r6.close()     // Catch: java.io.IOException -> L82 org.json.JSONException -> L8d
            goto Lbb
        L82:
            r7 = move-exception
            r7.printStackTrace()     // Catch: java.io.IOException -> L8b org.json.JSONException -> L8d
            goto Lbb
        L87:
            r4 = r6
            goto L93
        L89:
            r4 = r6
            goto La4
        L8b:
            r7 = move-exception
            goto L87
        L8d:
            r7 = move-exception
            goto L89
        L8f:
            r7 = move-exception
            goto L93
        L91:
            r7 = move-exception
            goto La4
        L93:
            r7.toString()
            if (r4 == 0) goto La0
            r4.close()     // Catch: java.io.IOException -> L9c
            goto La0
        L9c:
            r6 = move-exception
            r6.printStackTrace()
        La0:
            c(r2)
            goto Lbb
        La4:
            r7.toString()
            if (r4 == 0) goto Lb1
            r4.close()     // Catch: java.io.IOException -> Lad
            goto Lb1
        Lad:
            r6 = move-exception
            r6.printStackTrace()
        Lb1:
            c(r2)
            goto Lbb
        Lb5:
            java.util.Objects.toString(r7)
            java.lang.String r1 = ""
            r0 = 0
        Lbb:
            android.util.Pair r6 = new android.util.Pair
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            r6.<init>(r1, r7)
            return r6
    }
}
