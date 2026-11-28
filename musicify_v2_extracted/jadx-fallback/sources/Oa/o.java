package Oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@java.lang.Deprecated
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f14912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String f14913b = null;

    static {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = java.io.File.separator
            java.lang.String r2 = "AppleMusic"
            java.lang.String r0 = J3.B.a(r0, r1, r2)
            Oa.o.f14913b = r0
            return
    }

    public static void a(androidx.fragment.app.ActivityC2871t r7) {
            java.io.File r0 = new java.io.File
            java.io.File r1 = r7.getFilesDir()
            java.lang.String r1 = r1.getAbsolutePath()
            r0.<init>(r1)
            boolean r1 = r0.exists()
            if (r1 == 0) goto Lfd
            java.io.File r1 = new java.io.File
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = java.io.File.separator
            java.lang.String r3 = "mpl_db"
            java.lang.String r2 = J3.B.a(r2, r0, r3)
            r1.<init>(r2)
            boolean r2 = r1.exists()
            if (r2 == 0) goto Lf9
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.io.File r3 = r7.getFilesDir()
            java.lang.String r3 = r3.getAbsolutePath()
            r2.append(r3)
            java.lang.String r3 = Oa.o.f14913b
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "CookieInfo"
            java.lang.String r2 = J3.C1334e.a(r2, r0, r3)
            java.io.File r3 = new java.io.File
            r3.<init>(r2)
            boolean r4 = r3.exists()
            if (r4 != 0) goto L5b
            r3.mkdirs()
        L5b:
            java.io.File r4 = new java.io.File
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r1)
            r5.append(r0)
            java.lang.String r6 = "cookies.sqlitedb"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            java.lang.String r4 = r4.getAbsolutePath()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r2)
            r5.append(r0)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            f(r4, r5)
            java.io.File r4 = new java.io.File
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r1)
            r5.append(r0)
            java.lang.String r6 = "cookies.sqlitedb-shm"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            java.lang.String r4 = r4.getAbsolutePath()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r2)
            r5.append(r0)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            f(r4, r5)
            java.io.File r4 = new java.io.File
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r1)
            r5.append(r0)
            java.lang.String r1 = "cookies.sqlitedb-wal"
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            java.lang.String r4 = r4.getAbsolutePath()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r2)
            r5.append(r0)
            r5.append(r1)
            java.lang.String r0 = r5.toString()
            f(r4, r0)
            java.lang.String r0 = r3.getAbsolutePath()
            com.apple.android.music.utils.C4153i.G(r0)
            goto L100
        Lf9:
            r1.getAbsolutePath()
            goto L100
        Lfd:
            r0.getAbsolutePath()
        L100:
            int r0 = Oa.o.f14912a
            int r0 = r0 + 1
            Oa.o.f14912a = r0
            e(r7)
            return
    }

    public static void b(androidx.fragment.app.ActivityC2871t r15) {
            java.io.File r0 = new java.io.File
            java.io.File r1 = r15.getCacheDir()
            java.lang.String r1 = r1.getAbsolutePath()
            r0.<init>(r1)
            java.io.File r1 = new java.io.File
            java.lang.String r2 = "playback_queue.sqlitedb"
            java.io.File r3 = r15.getDatabasePath(r2)
            java.lang.String r3 = r3.getAbsolutePath()
            r1.<init>(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.io.File r4 = r15.getFilesDir()
            java.lang.String r4 = r4.getAbsolutePath()
            r3.append(r4)
            java.lang.String r4 = Oa.o.f14913b
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.StringBuilder r3 = G3.f.c(r3)
            java.lang.String r4 = java.io.File.separator
            java.lang.String r5 = "QueueInfo"
            java.lang.String r3 = J3.B.a(r3, r4, r5)
            java.io.File r4 = new java.io.File
            r4.<init>(r3)
            boolean r5 = r4.exists()
            if (r5 != 0) goto L4f
            r4.mkdirs()
        L4f:
            boolean r5 = r0.exists()
            if (r5 == 0) goto Lcd
            java.io.File[] r0 = r0.listFiles()
            int r5 = r0.length
            r6 = 0
            r7 = r6
        L5c:
            if (r7 >= r5) goto Lcd
            r8 = r0[r7]
            java.lang.String r9 = r8.getName()
            java.lang.String r10 = "playback_queue"
            boolean r9 = r9.startsWith(r10)
            if (r9 == 0) goto Lca
            java.io.File r9 = new java.io.File
            java.lang.StringBuilder r10 = G3.f.c(r3)
            java.lang.String r11 = java.io.File.separator
            r10.append(r11)
            java.lang.String r11 = r8.getName()
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            boolean r10 = r9.exists()
            if (r10 != 0) goto L8e
            r9.mkdirs()
        L8e:
            java.io.File[] r8 = r8.listFiles()
            int r10 = r8.length
            r11 = r6
        L94:
            if (r11 >= r10) goto Lc0
            r12 = r8[r11]
            r12.getAbsolutePath()
            r9.toString()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r9)
            java.lang.String r14 = java.io.File.separator
            r13.append(r14)
            java.lang.String r14 = r12.getName()
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            java.lang.String r12 = r12.getAbsolutePath()
            f(r12, r13)
            int r11 = r11 + 1
            goto L94
        Lc0:
            java.lang.String r8 = r9.getAbsolutePath()
            com.apple.android.music.utils.C4153i.G(r8)
            com.apple.android.music.utils.C4153i.d(r9)
        Lca:
            int r7 = r7 + 1
            goto L5c
        Lcd:
            boolean r0 = r1.exists()
            if (r0 == 0) goto L12c
            java.io.File r0 = r15.getDatabasePath(r2)
            java.lang.String r0 = r0.getAbsolutePath()
            java.lang.StringBuilder r1 = G3.f.c(r3)
            java.lang.String r5 = java.io.File.separator
            r1.append(r5)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            f(r0, r1)
            java.lang.String r0 = "playback_queue.sqlitedb-shm"
            java.io.File r1 = r15.getDatabasePath(r0)
            java.lang.String r1 = r1.getAbsolutePath()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r3)
            r2.append(r5)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            f(r1, r0)
            java.lang.String r0 = "playback_queue.sqlitedb-wal"
            java.io.File r1 = r15.getDatabasePath(r0)
            java.lang.String r1 = r1.getAbsolutePath()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r3)
            r2.append(r5)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            f(r1, r0)
        L12c:
            r4.getAbsolutePath()
            java.lang.String r0 = r4.getAbsolutePath()
            com.apple.android.music.utils.C4153i.G(r0)
            int r0 = Oa.o.f14912a
            int r0 = r0 + 1
            Oa.o.f14912a = r0
            e(r15)
            return
    }

    public static Oa.i c(android.database.Cursor r4) {
            Oa.i r0 = new Oa.i
            r0.<init>()
        L5:
            boolean r1 = r4.moveToNext()
            if (r1 == 0) goto L2d
            java.lang.String r1 = "label"
            int r1 = r4.getColumnIndex(r1)
            java.lang.String r1 = r4.getString(r1)
            java.lang.String r2 = "value"
            int r2 = r4.getColumnIndex(r2)
            int r2 = r4.getInt(r2)
            if (r2 == 0) goto L5
            r3 = 900(0x384, float:1.261E-42)
            if (r2 >= r3) goto L5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r2, r1)
            goto L5
        L2d:
            r4.close()
            return r0
    }

    public static void d(androidx.fragment.app.ActivityC2871t r11) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.io.File r1 = r11.getFilesDir()
            java.lang.String r1 = r1.getAbsolutePath()
            r0.append(r1)
            java.lang.String r1 = Oa.o.f14913b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.io.File r2 = new java.io.File
            r2.<init>(r0)
            boolean r3 = r2.exists()
            if (r3 != 0) goto L27
            r2.mkdirs()
        L27:
            r2 = 1
            R6.b.f16947d = r2
            W6.a r3 = R6.b.f16945b
            if (r3 == 0) goto L42
            V6.a r4 = new V6.a
            r7 = 0
            r10 = 0
            r5 = -1
            java.lang.String r8 = "flush"
            java.lang.String r9 = ""
            r6 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10)
            java.lang.Object r3 = r3.f24791a
            Xh.a r3 = (Xh.a) r3
            r3.c(r4)
        L42:
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            java.io.File r3 = r3.getFilesDir()
            boolean r4 = r3.exists()
            if (r4 != 0) goto L55
            r3.mkdir()
        L55:
            java.io.File r4 = new java.io.File
            java.lang.String r5 = "apple_music_logcat.txt"
            r4.<init>(r3, r5)
            r4.getAbsolutePath()
            boolean r3 = r4.exists()
            if (r3 == 0) goto L78
            java.lang.String r3 = r4.getAbsolutePath()
            java.lang.String r0 = A.c.d(r0, r1)
            Oa.m r1 = new Oa.m
            r1.<init>()
            com.apple.android.music.utils.C4153i.F(r3, r0, r1)
            r0 = 0
            R6.b.f16947d = r0
        L78:
            int r0 = Oa.o.f14912a
            int r0 = r0 + r2
            Oa.o.f14912a = r0
            e(r11)
            return
    }

    public static void e(androidx.fragment.app.ActivityC2871t r4) {
            int r0 = Oa.o.f14912a
            r1 = 4
            if (r0 < r1) goto L56
            if (r4 == 0) goto L56
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.CREATE_DOCUMENT"
            r0.<init>(r1)
            java.lang.String r1 = "android.intent.category.OPENABLE"
            r0.addCategory(r1)
            java.lang.String r1 = "application/zip"
            r0.setType(r1)
            java.lang.String r1 = "android.intent.extra.TITLE"
            java.lang.String r2 = "FullReport.zip"
            r0.putExtra(r1, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = android.os.Environment.DIRECTORY_DOWNLOADS
            java.io.File r2 = android.os.Environment.getExternalStoragePublicDirectory(r2)
            java.lang.String r2 = r2.getAbsolutePath()
            r1.append(r2)
            java.lang.String r2 = Oa.o.f14913b
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.io.File r2 = new java.io.File
            r2.<init>(r1)
            boolean r3 = r2.exists()
            if (r3 != 0) goto L48
            r2.mkdirs()
        L48:
            java.lang.String r2 = "android.provider.extra.INITIAL_URI"
            android.net.Uri r1 = android.net.Uri.parse(r1)
            r0.putExtra(r2, r1)
            r1 = 36
            r4.startActivityForResult(r0, r1)
        L56:
            return
    }

    public static void f(java.lang.String r3, java.lang.String r4) {
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L19
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L19
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L19
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L19
            r4 = 1024(0x400, float:1.435E-42)
            byte[] r4 = new byte[r4]
        Le:
            int r1 = r0.read(r4)
            if (r1 <= 0) goto L19
            r2 = 0
            r3.write(r4, r2, r1)
            goto Le
        L19:
            return
    }

    public static java.lang.String g(android.content.Context r15) {
            java.io.File r0 = new java.io.File
            java.io.File r1 = r15.getCacheDir()
            java.lang.String r1 = r1.getAbsolutePath()
            r0.<init>(r1)
            java.io.File r1 = new java.io.File
            java.lang.String r2 = "MediaLibrary.sqlitedb"
            java.io.File r3 = r15.getDatabasePath(r2)
            java.lang.String r3 = r3.getAbsolutePath()
            r1.<init>(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.io.File r4 = r15.getFilesDir()
            java.lang.String r4 = r4.getAbsolutePath()
            r3.append(r4)
            java.lang.String r4 = Oa.o.f14913b
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.StringBuilder r3 = G3.f.c(r3)
            java.lang.String r4 = java.io.File.separator
            java.lang.String r5 = "LibraryFiles"
            java.lang.String r3 = J3.B.a(r3, r4, r5)
            java.io.File r4 = new java.io.File
            r4.<init>(r3)
            boolean r5 = r4.exists()
            if (r5 != 0) goto L4f
            r4.mkdirs()
        L4f:
            boolean r5 = r0.exists()
            if (r5 == 0) goto Lcd
            java.io.File[] r0 = r0.listFiles()
            int r5 = r0.length
            r6 = 0
            r7 = r6
        L5c:
            if (r7 >= r5) goto Lcd
            r8 = r0[r7]
            java.lang.String r9 = r8.getName()
            java.lang.String r10 = "CloudDaap_"
            boolean r9 = r9.startsWith(r10)
            if (r9 == 0) goto Lca
            java.io.File r9 = new java.io.File
            java.lang.StringBuilder r10 = G3.f.c(r3)
            java.lang.String r11 = java.io.File.separator
            r10.append(r11)
            java.lang.String r11 = r8.getName()
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            boolean r10 = r9.exists()
            if (r10 != 0) goto L8e
            r9.mkdirs()
        L8e:
            java.io.File[] r8 = r8.listFiles()
            int r10 = r8.length
            r11 = r6
        L94:
            if (r11 >= r10) goto Lc0
            r12 = r8[r11]
            r12.getAbsolutePath()
            r9.toString()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r9)
            java.lang.String r14 = java.io.File.separator
            r13.append(r14)
            java.lang.String r14 = r12.getName()
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            java.lang.String r12 = r12.getAbsolutePath()
            f(r12, r13)
            int r11 = r11 + 1
            goto L94
        Lc0:
            java.lang.String r8 = r9.getAbsolutePath()
            com.apple.android.music.utils.C4153i.G(r8)
            com.apple.android.music.utils.C4153i.d(r9)
        Lca:
            int r7 = r7 + 1
            goto L5c
        Lcd:
            boolean r0 = r1.exists()
            if (r0 == 0) goto L12c
            java.io.File r0 = r15.getDatabasePath(r2)
            java.lang.String r0 = r0.getAbsolutePath()
            java.lang.StringBuilder r1 = G3.f.c(r3)
            java.lang.String r5 = java.io.File.separator
            r1.append(r5)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            f(r0, r1)
            java.lang.String r0 = "MediaLibrary.sqlitedb-shm"
            java.io.File r1 = r15.getDatabasePath(r0)
            java.lang.String r1 = r1.getAbsolutePath()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r3)
            r2.append(r5)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            f(r1, r0)
            java.lang.String r0 = "MediaLibrary.sqlitedb-wal"
            java.io.File r15 = r15.getDatabasePath(r0)
            java.lang.String r15 = r15.getAbsolutePath()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            r1.append(r5)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            f(r15, r0)
        L12c:
            r4.getAbsolutePath()
            java.lang.String r15 = r4.getAbsolutePath()
            java.lang.String r15 = com.apple.android.music.utils.C4153i.G(r15)
            return r15
    }

    public static java.lang.String h(android.content.Context r1) {
            java.lang.String r0 = "phone"
            java.lang.Object r1 = r1.getSystemService(r0)
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1
            if (r1 == 0) goto L1f
            java.lang.String r0 = r1.getSimCountryIso()
            if (r0 == 0) goto L1f
            java.lang.String r0 = r1.getSimCountryIso()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L1f
            java.lang.String r1 = r1.getSimCountryIso()
            return r1
        L1f:
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r1 = r1.getCountry()
            return r1
    }
}
