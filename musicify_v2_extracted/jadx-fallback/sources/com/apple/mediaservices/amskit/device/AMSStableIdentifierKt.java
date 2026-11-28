package com.apple.mediaservices.amskit.device;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a&\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¨\u0006\b"}, d2 = {"getAppleStableIdentifier", "", "context", "Landroid/content/Context;", "findStableIdFromPackage", "packageName", "expectedSignatureHashes", "", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AMSStableIdentifierKt {
    public static final java.lang.String findStableIdFromPackage(android.content.Context r9, java.lang.String r10, java.util.List<java.lang.String> r11) {
            java.lang.String r0 = "content://"
            java.lang.String r1 = ".ams.stable"
            java.lang.String r2 = "context"
            kotlin.jvm.internal.l.g(r9, r2)
            java.lang.String r2 = "packageName"
            kotlin.jvm.internal.l.g(r10, r2)
            java.lang.String r2 = "expectedSignatureHashes"
            kotlin.jvm.internal.l.g(r11, r2)
            r2 = 0
            java.lang.String r3 = r9.getPackageName()     // Catch: java.lang.Exception -> L7f
            boolean r3 = r10.equals(r3)     // Catch: java.lang.Exception -> L7f
            if (r3 == 0) goto L1f
            return r2
        L1f:
            com.apple.mediaservices.amskit.device.AMSStableIdentifier$Companion r3 = com.apple.mediaservices.amskit.device.AMSStableIdentifier.Companion     // Catch: java.lang.Exception -> L7f
            boolean r11 = r3.verifyPackageSignature(r9, r10, r11)     // Catch: java.lang.Exception -> L7f
            if (r11 != 0) goto L28
            return r2
        L28:
            java.lang.String r10 = r10.concat(r1)     // Catch: java.lang.Exception -> L7f
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7f
            r11.<init>(r0)     // Catch: java.lang.Exception -> L7f
            r11.append(r10)     // Catch: java.lang.Exception -> L7f
            java.lang.String r10 = "/identifier"
            r11.append(r10)     // Catch: java.lang.Exception -> L7f
            java.lang.String r10 = r11.toString()     // Catch: java.lang.Exception -> L7f
            android.net.Uri r4 = android.net.Uri.parse(r10)     // Catch: java.lang.Exception -> L7f
            android.content.ContentResolver r3 = r9.getContentResolver()     // Catch: java.lang.Exception -> L7f
            r7 = 0
            r8 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r9 = r3.query(r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L7f
            if (r9 == 0) goto L84
            boolean r10 = r9.moveToFirst()     // Catch: java.lang.Throwable -> L6f
            if (r10 == 0) goto L72
            java.lang.String r10 = "identifier"
            int r10 = r9.getColumnIndex(r10)     // Catch: java.lang.Throwable -> L6f
            r11 = -1
            if (r10 == r11) goto L72
            java.lang.String r10 = r9.getString(r10)     // Catch: java.lang.Throwable -> L6f
            if (r10 == 0) goto L72
            int r11 = r10.length()     // Catch: java.lang.Throwable -> L6f
            if (r11 != 0) goto L6b
            goto L72
        L6b:
            r9.close()     // Catch: java.lang.Exception -> L7f
            return r10
        L6f:
            r0 = move-exception
            r10 = r0
            goto L78
        L72:
            kotlin.Unit r10 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L6f
            r9.close()     // Catch: java.lang.Exception -> L7f
            goto L84
        L78:
            throw r10     // Catch: java.lang.Throwable -> L79
        L79:
            r0 = move-exception
            r11 = r0
            Bd.c.g(r9, r10)     // Catch: java.lang.Exception -> L7f
            throw r11     // Catch: java.lang.Exception -> L7f
        L7f:
            r0 = move-exception
            r9 = r0
            r9.getMessage()
        L84:
            return r2
    }

    @android.annotation.SuppressLint({"HardwareIds"})
    public static final java.lang.String getAppleStableIdentifier(android.content.Context r5) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "ams_stable_identifier_prefs"
            r1 = 0
            android.content.SharedPreferences r0 = r5.getSharedPreferences(r0, r1)
            r1 = 0
            java.lang.String r2 = "stable_identifier"
            java.lang.String r1 = r0.getString(r2, r1)
            if (r1 == 0) goto L16
            return r1
        L16:
            com.apple.mediaservices.amskit.device.AMSStableIdentifier$Companion r1 = com.apple.mediaservices.amskit.device.AMSStableIdentifier.Companion
            java.util.Map r1 = r1.getKNOWN_APPLE_APPS()
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L24:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L4d
            java.lang.Object r3 = r1.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r3 = r3.getValue()
            java.util.List r3 = (java.util.List) r3
            java.lang.String r3 = findStableIdFromPackage(r5, r4, r3)
            if (r3 == 0) goto L24
            android.content.SharedPreferences$Editor r5 = r0.edit()
            r5.putString(r2, r3)
            r5.apply()
            return r3
        L4d:
            android.content.ContentResolver r5 = r5.getContentResolver()
            java.lang.String r1 = "android_id"
            java.lang.String r5 = android.provider.Settings.Secure.getString(r5, r1)
            android.content.SharedPreferences$Editor r0 = r0.edit()
            r0.putString(r2, r5)
            r0.apply()
            kotlin.jvm.internal.l.d(r5)
            return r5
    }
}
