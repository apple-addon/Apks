package com.apple.android.music.download;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static java.io.File a(android.content.Context r3, com.apple.android.music.model.PlaybackItem r4) {
            java.io.File r3 = b(r3)
            if (r3 != 0) goto L8
            r3 = 0
            return r3
        L8:
            java.lang.String r0 = r4.getId()
            int r4 = r4.getPlaybackEndpointType()
            r1 = 1
            java.lang.String r2 = "m4a"
            if (r4 == r1) goto L1a
            r1 = 2
            if (r4 == r1) goto L1a
            java.lang.String r2 = "m4p"
        L1a:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            java.lang.String r0 = "_HQ."
            r4.append(r0)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            r3.toString()
            java.io.File r0 = new java.io.File
            r0.<init>(r3, r4)
            return r0
    }

    public static java.io.File b(android.content.Context r3) {
            com.apple.android.music.download.g r0 = p202ja.J.c()
            com.apple.android.music.download.g r1 = com.apple.android.music.download.g.SDCARD
            r2 = 0
            if (r0 != r1) goto L15
            java.lang.String r0 = p202ja.J.e()
            if (r0 == 0) goto L15
            java.io.File r1 = new java.io.File
            r1.<init>(r0)
            goto L16
        L15:
            r1 = r2
        L16:
            if (r1 != 0) goto L23
            java.io.File r1 = new java.io.File
            java.io.File r3 = r3.getNoBackupFilesDir()
            java.lang.String r0 = "assets"
            r1.<init>(r3, r0)
        L23:
            boolean r3 = r1.exists()
            if (r3 == 0) goto L2a
            goto L30
        L2a:
            boolean r3 = r1.mkdirs()
            if (r3 == 0) goto L31
        L30:
            return r1
        L31:
            return r2
    }

    public static boolean c(android.content.Context r8, com.apple.android.music.model.PlaybackItem r9, boolean r10, java.lang.String r11) {
            java.lang.String r0 = " singleItem: "
            java.lang.String r1 = " reason: "
            r2 = 1
            java.lang.String r3 = r9.offlineLyricsFilePath()     // Catch: java.lang.Exception -> L21
            if (r3 == 0) goto L24
            boolean r4 = r3.isEmpty()     // Catch: java.lang.Exception -> L21
            if (r4 != 0) goto L24
            java.io.File r4 = new java.io.File     // Catch: java.lang.Exception -> L21
            r4.<init>(r3)     // Catch: java.lang.Exception -> L21
            boolean r3 = r4.exists()     // Catch: java.lang.Exception -> L21
            if (r3 == 0) goto L24
            boolean r3 = r4.delete()     // Catch: java.lang.Exception -> L21
            goto L25
        L21:
            r8 = move-exception
            goto Lb8
        L24:
            r3 = r2
        L25:
            java.io.File r4 = a(r8, r9)     // Catch: java.lang.Exception -> L36
            if (r4 == 0) goto L3a
            boolean r5 = r4.exists()     // Catch: java.lang.Exception -> L36
            if (r5 == 0) goto L3a
            boolean r3 = r4.delete()     // Catch: java.lang.Exception -> L36
            goto L3a
        L36:
            r8 = move-exception
            r2 = r3
            goto Lb8
        L3a:
            java.io.File r8 = b(r8)     // Catch: java.lang.Exception -> L36
            if (r8 != 0) goto L42
            r8 = 0
            goto L66
        L42:
            java.io.File r5 = new java.io.File     // Catch: java.lang.Exception -> L36
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L36
            r6.<init>()     // Catch: java.lang.Exception -> L36
            java.lang.String r7 = "HLS"
            java.lang.String r7 = r7.toLowerCase()     // Catch: java.lang.Exception -> L36
            r6.append(r7)     // Catch: java.lang.Exception -> L36
            java.lang.String r7 = java.io.File.separator     // Catch: java.lang.Exception -> L36
            r6.append(r7)     // Catch: java.lang.Exception -> L36
            java.lang.String r9 = r9.getId()     // Catch: java.lang.Exception -> L36
            r6.append(r9)     // Catch: java.lang.Exception -> L36
            java.lang.String r9 = r6.toString()     // Catch: java.lang.Exception -> L36
            r5.<init>(r8, r9)     // Catch: java.lang.Exception -> L36
            r8 = r5
        L66:
            if (r8 == 0) goto L87
            boolean r9 = r8.exists()     // Catch: java.lang.Exception -> L36
            if (r9 == 0) goto L87
            java.io.File[] r9 = r8.listFiles()     // Catch: java.lang.Exception -> L36
            if (r9 == 0) goto L83
            int r5 = r9.length     // Catch: java.lang.Exception -> L36
            r6 = 0
        L76:
            if (r6 >= r5) goto L83
            r7 = r9[r6]     // Catch: java.lang.Exception -> L36
            if (r7 == 0) goto L80
            boolean r3 = r7.delete()     // Catch: java.lang.Exception -> L36
        L80:
            int r6 = r6 + 1
            goto L76
        L83:
            boolean r3 = r8.delete()     // Catch: java.lang.Exception -> L36
        L87:
            if (r3 != 0) goto Lb7
            java.lang.Throwable r9 = new java.lang.Throwable     // Catch: java.lang.Exception -> L36
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L36
            r5.<init>()     // Catch: java.lang.Exception -> L36
            java.lang.String r6 = "Error deleting offline files final hlsAssetDir "
            r5.append(r6)     // Catch: java.lang.Exception -> L36
            r5.append(r8)     // Catch: java.lang.Exception -> L36
            java.lang.String r8 = " assetFile "
            r5.append(r8)     // Catch: java.lang.Exception -> L36
            r5.append(r4)     // Catch: java.lang.Exception -> L36
            r5.append(r1)     // Catch: java.lang.Exception -> L36
            r5.append(r11)     // Catch: java.lang.Exception -> L36
            r5.append(r0)     // Catch: java.lang.Exception -> L36
            r5.append(r10)     // Catch: java.lang.Exception -> L36
            java.lang.String r8 = r5.toString()     // Catch: java.lang.Exception -> L36
            r9.<init>(r8)     // Catch: java.lang.Exception -> L36
            p080dc.c.c(r9)     // Catch: java.lang.Exception -> L36
            return r2
        Lb7:
            return r3
        Lb8:
            java.lang.Throwable r9 = new java.lang.Throwable
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Exception deleting offline files "
            r3.<init>(r4)
            java.lang.String r8 = r8.getMessage()
            r3.append(r8)
            r3.append(r1)
            r3.append(r11)
            r3.append(r0)
            r3.append(r10)
            java.lang.String r8 = r3.toString()
            r9.<init>(r8)
            p080dc.c.c(r9)
            return r2
    }
}
