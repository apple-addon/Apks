package Q6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static com.apple.android.mediaservices.javanative.content.ContentBundle.ContentBundlePtr a(android.content.Context r7) {
            int r0 = p416u6.a.f76477b
            java.lang.String r0 = "MediaLibrary.sqlitedb"
            java.io.File r0 = r7.getDatabasePath(r0)
            java.lang.String r0 = r0.getAbsolutePath()
            java.lang.String r1 = "MediaLibrary"
            java.lang.String[] r0 = r0.split(r1)
            r1 = 0
            r0 = r0[r1]
            java.io.File r2 = r7.getCacheDir()
            java.lang.String r2 = r2.getAbsolutePath()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.io.File r4 = r7.getFilesDir()
            java.lang.String r4 = r4.getAbsolutePath()
            r3.append(r4)
            java.lang.String r4 = "/MediaLibraryCore"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            android.content.res.Resources r4 = r7.getResources()
            r5 = 2131034120(0x7f050008, float:1.7678749E38)
            boolean r4 = r4.getBoolean(r5)
            if (r4 == 0) goto L73
            java.lang.String r4 = android.os.Environment.getExternalStorageState()
            java.lang.String r5 = "mounted"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L73
            r0 = 0
            java.io.File r0 = r7.getExternalFilesDir(r0)
            java.lang.String r0 = r0.getAbsolutePath()
            java.io.File r2 = new java.io.File
            java.lang.StringBuilder r4 = G3.f.c(r0)
            java.lang.String r5 = java.io.File.separator
            java.lang.String r6 = "Fuse"
            java.lang.String r4 = J3.B.a(r4, r5, r6)
            r2.<init>(r4)
            boolean r4 = r2.exists()
            if (r4 != 0) goto L72
            r2.mkdir()
        L72:
            r2 = r0
        L73:
            java.lang.String r4 = "/"
            boolean r5 = r0.endsWith(r4)
            if (r5 == 0) goto L83
            int r5 = r0.lastIndexOf(r4)
            java.lang.String r0 = r0.substring(r1, r5)
        L83:
            com.apple.android.mediaservices.javanative.FilePath r5 = new com.apple.android.mediaservices.javanative.FilePath
            r5.<init>(r0)
            boolean r0 = r2.endsWith(r4)
            if (r0 == 0) goto L96
            int r0 = r2.lastIndexOf(r4)
            java.lang.String r2 = r2.substring(r1, r0)
        L96:
            com.apple.android.mediaservices.javanative.FilePath r0 = new com.apple.android.mediaservices.javanative.FilePath
            r0.<init>(r2)
            boolean r2 = r3.endsWith(r4)
            if (r2 == 0) goto La9
            int r2 = r3.lastIndexOf(r4)
            java.lang.String r3 = r3.substring(r1, r2)
        La9:
            com.apple.android.mediaservices.javanative.FilePath r1 = new com.apple.android.mediaservices.javanative.FilePath
            r1.<init>(r3)
            java.lang.String[] r7 = b(r7)
            com.apple.android.mediaservices.javanative.content.ContentBundle$ContentBundlePtr r7 = com.apple.android.mediaservices.javanative.content.ContentBundle.ContentBundlePtr.create(r5, r0, r1, r7)
            return r7
    }

    public static java.lang.String[] b(android.content.Context r4) {
            android.content.res.Resources r0 = r4.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            java.util.Locale r0 = r0.locale
            java.lang.String r0 = r0.getLanguage()
            android.content.res.Resources r4 = r4.getResources()
            android.content.res.Configuration r4 = r4.getConfiguration()
            java.util.Locale r4 = r4.locale
            java.lang.String r4 = r4.getCountry()
            java.lang.String r1 = "zh"
            boolean r1 = r0.equalsIgnoreCase(r1)
            if (r1 == 0) goto L42
            java.lang.String r1 = "CN"
            boolean r1 = r4.equalsIgnoreCase(r1)
            if (r1 != 0) goto L3c
            java.lang.String r1 = "TW"
            boolean r1 = r4.equalsIgnoreCase(r1)
            if (r1 != 0) goto L3c
            java.lang.String r1 = "HK"
            boolean r1 = r4.equalsIgnoreCase(r1)
            if (r1 == 0) goto L42
        L3c:
            java.lang.String r1 = "_"
            java.lang.String r0 = J3.C1334e.a(r0, r1, r4)
        L42:
            boolean r4 = r0.isEmpty()
            java.lang.String r1 = "en"
            r2 = 0
            r3 = 1
            if (r4 == 0) goto L51
            java.lang.String[] r4 = new java.lang.String[r3]
            r4[r2] = r1
            return r4
        L51:
            r4 = 2
            java.lang.String[] r4 = new java.lang.String[r4]
            r4[r2] = r0
            r4[r3] = r1
            return r4
    }
}
