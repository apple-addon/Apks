package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class IniParser {
    private static final java.lang.String TAG = "IniParser";
    private java.io.InputStream mInputStream;
    private java.util.HashMap<java.lang.String, java.util.HashMap<java.lang.String, java.lang.String>> mModel;

    public IniParser(java.io.InputStream r1) {
            r0 = this;
            r0.<init>()
            r0.mInputStream = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.mModel = r1
            r0.parse()
            return
    }

    private void parse() {
            r9 = this;
            java.lang.String r0 = "="
            java.lang.String r1 = ""
            java.lang.String r2 = "]"
            java.lang.String r3 = "["
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.io.IOException -> L75
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: java.io.IOException -> L75
            java.io.InputStream r6 = r9.mInputStream     // Catch: java.io.IOException -> L75
            r5.<init>(r6)     // Catch: java.io.IOException -> L75
            r4.<init>(r5)     // Catch: java.io.IOException -> L75
            r5 = 0
        L15:
            java.lang.String r6 = r4.readLine()     // Catch: java.io.IOException -> L75
            if (r6 != 0) goto L1c
            return
        L1c:
            java.lang.String r7 = ";"
            boolean r7 = r6.startsWith(r7)     // Catch: java.io.IOException -> L75
            if (r7 != 0) goto L15
            java.lang.String r7 = "#"
            boolean r7 = r6.startsWith(r7)     // Catch: java.io.IOException -> L75
            if (r7 == 0) goto L2d
            goto L15
        L2d:
            java.lang.String r7 = r6.trim()     // Catch: java.io.IOException -> L75
            int r7 = r7.length()     // Catch: java.io.IOException -> L75
            if (r7 != 0) goto L38
            goto L15
        L38:
            boolean r7 = r6.startsWith(r3)     // Catch: java.io.IOException -> L75
            if (r7 == 0) goto L5c
            boolean r7 = r6.endsWith(r2)     // Catch: java.io.IOException -> L75
            if (r7 == 0) goto L5c
            java.lang.String r5 = r6.replace(r3, r1)     // Catch: java.io.IOException -> L75
            java.lang.String r5 = r5.replace(r2, r1)     // Catch: java.io.IOException -> L75
            java.lang.String r5 = r5.toLowerCase()     // Catch: java.io.IOException -> L75
            java.util.HashMap r6 = new java.util.HashMap     // Catch: java.io.IOException -> L75
            r6.<init>()     // Catch: java.io.IOException -> L75
            java.util.HashMap<java.lang.String, java.util.HashMap<java.lang.String, java.lang.String>> r7 = r9.mModel     // Catch: java.io.IOException -> L75
            r7.put(r5, r6)     // Catch: java.io.IOException -> L75
            r5 = r6
            goto L15
        L5c:
            boolean r7 = r6.contains(r0)     // Catch: java.io.IOException -> L75
            if (r7 == 0) goto L15
            r7 = 2
            java.lang.String[] r6 = r6.split(r0, r7)     // Catch: java.io.IOException -> L75
            r7 = 0
            r7 = r6[r7]     // Catch: java.io.IOException -> L75
            r8 = 1
            r6 = r6[r8]     // Catch: java.io.IOException -> L75
            java.lang.String r7 = r7.toLowerCase()     // Catch: java.io.IOException -> L75
            r5.put(r7, r6)     // Catch: java.io.IOException -> L75
            goto L15
        L75:
            r9 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "INI file parsing failed. "
            r0.<init>(r1, r9)
            throw r0
    }

    public java.lang.String getSectionKeyValue(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            java.util.HashMap<java.lang.String, java.util.HashMap<java.lang.String, java.lang.String>> r0 = r0.mModel
            java.lang.Object r0 = r0.get(r1)
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public java.lang.String[] getSectionKeys(java.lang.String r1) {
            r0 = this;
            java.util.HashMap<java.lang.String, java.util.HashMap<java.lang.String, java.lang.String>> r0 = r0.mModel
            java.lang.Object r0 = r0.get(r1)
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.util.Set r0 = r0.keySet()
            int r1 = r0.size()
            java.lang.String[] r1 = new java.lang.String[r1]
            java.lang.Object[] r0 = r0.toArray(r1)
            java.lang.String[] r0 = (java.lang.String[]) r0
            return r0
    }
}
