package p304Oa;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.utils.C15564i;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import p000A.C0002c;
import p133G3.C1491f;
import p195J3.C2446B;
import p195J3.C2495e;
import p363R6.C5033b;
import p444V6.C7047a;
import p464W6.C7418a;
import p494Xh.C7845a;

/* JADX INFO: renamed from: Oa.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class C4438o {

    /* JADX INFO: renamed from: a */
    public static int f15101a;

    /* JADX INFO: renamed from: b */
    public static final String f15102b = C2446B.m3847a(new StringBuilder(), File.separator, "AppleMusic");

    /* JADX INFO: renamed from: a */
    public static void m6750a(ActivityC9033t activityC9033t) throws IOException {
        File file = new File(activityC9033t.getFilesDir().getAbsolutePath());
        if (file.exists()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(file);
            String str = File.separator;
            File file2 = new File(C2446B.m3847a(sb2, str, "mpl_db"));
            if (file2.exists()) {
                String strM3980a = C2495e.m3980a(activityC9033t.getFilesDir().getAbsolutePath() + f15102b, str, "CookieInfo");
                File file3 = new File(strM3980a);
                if (!file3.exists()) {
                    file3.mkdirs();
                }
                m6755f(new File(file2 + str + "cookies.sqlitedb").getAbsolutePath(), strM3980a + str + "cookies.sqlitedb");
                m6755f(new File(file2 + str + "cookies.sqlitedb-shm").getAbsolutePath(), strM3980a + str + "cookies.sqlitedb-shm");
                m6755f(new File(file2 + str + "cookies.sqlitedb-wal").getAbsolutePath(), strM3980a + str + "cookies.sqlitedb-wal");
                C15564i.m19418G(file3.getAbsolutePath());
            } else {
                file2.getAbsolutePath();
            }
        } else {
            file.getAbsolutePath();
        }
        f15101a++;
        m6754e(activityC9033t);
    }

    /* JADX INFO: renamed from: b */
    public static void m6751b(ActivityC9033t activityC9033t) throws IOException {
        File file = new File(activityC9033t.getCacheDir().getAbsolutePath());
        File file2 = new File(activityC9033t.getDatabasePath("playback_queue.sqlitedb").getAbsolutePath());
        String strM3847a = C2446B.m3847a(C1491f.m2562c(activityC9033t.getFilesDir().getAbsolutePath() + f15102b), File.separator, "QueueInfo");
        File file3 = new File(strM3847a);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        if (file.exists()) {
            for (File file4 : file.listFiles()) {
                if (file4.getName().startsWith("playback_queue")) {
                    StringBuilder sbM2562c = C1491f.m2562c(strM3847a);
                    sbM2562c.append(File.separator);
                    sbM2562c.append(file4.getName());
                    File file5 = new File(sbM2562c.toString());
                    if (!file5.exists()) {
                        file5.mkdirs();
                    }
                    for (File file6 : file4.listFiles()) {
                        file6.getAbsolutePath();
                        file5.toString();
                        m6755f(file6.getAbsolutePath(), file5 + File.separator + file6.getName());
                    }
                    C15564i.m19418G(file5.getAbsolutePath());
                    C15564i.m19421d(file5);
                }
            }
        }
        if (file2.exists()) {
            String absolutePath = activityC9033t.getDatabasePath("playback_queue.sqlitedb").getAbsolutePath();
            StringBuilder sbM2562c2 = C1491f.m2562c(strM3847a);
            String str = File.separator;
            sbM2562c2.append(str);
            sbM2562c2.append("playback_queue.sqlitedb");
            m6755f(absolutePath, sbM2562c2.toString());
            m6755f(activityC9033t.getDatabasePath("playback_queue.sqlitedb-shm").getAbsolutePath(), strM3847a + str + "playback_queue.sqlitedb-shm");
            m6755f(activityC9033t.getDatabasePath("playback_queue.sqlitedb-wal").getAbsolutePath(), strM3847a + str + "playback_queue.sqlitedb-wal");
        }
        file3.getAbsolutePath();
        C15564i.m19418G(file3.getAbsolutePath());
        f15101a++;
        m6754e(activityC9033t);
    }

    /* JADX INFO: renamed from: c */
    public static C4432i m6752c(Cursor cursor) {
        C4432i c4432i = new C4432i();
        while (cursor.moveToNext()) {
            String string = cursor.getString(cursor.getColumnIndex(Constants.ScionAnalytics.PARAM_LABEL));
            int i10 = cursor.getInt(cursor.getColumnIndex("value"));
            if (i10 != 0 && i10 < 900) {
                c4432i.put(Integer.valueOf(i10), string);
            }
        }
        cursor.close();
        return c4432i;
    }

    /* JADX INFO: renamed from: d */
    public static void m6753d(ActivityC9033t activityC9033t) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(activityC9033t.getFilesDir().getAbsolutePath());
        String str = f15102b;
        sb2.append(str);
        String string = sb2.toString();
        File file = new File(string);
        if (!file.exists()) {
            file.mkdirs();
        }
        C5033b.f17163d = true;
        C7418a c7418a = C5033b.f17161b;
        if (c7418a != null) {
            ((C7845a) c7418a.f25121a).mo1744c(new C7047a(-1, 0, 0, "flush", "", false));
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        File filesDir = AppleMusicApplication.C10541a.m15193a().getFilesDir();
        if (!filesDir.exists()) {
            filesDir.mkdir();
        }
        File file2 = new File(filesDir, "apple_music_logcat.txt");
        file2.getAbsolutePath();
        if (file2.exists()) {
            C15564i.m19417F(file2.getAbsolutePath(), C0002c.m10d(string, str), new C4436m());
            C5033b.f17163d = false;
        }
        f15101a++;
        m6754e(activityC9033t);
    }

    /* JADX INFO: renamed from: e */
    public static void m6754e(ActivityC9033t activityC9033t) {
        if (f15101a < 4 || activityC9033t == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("application/zip");
        intent.putExtra("android.intent.extra.TITLE", "FullReport.zip");
        String str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath() + f15102b;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        intent.putExtra("android.provider.extra.INITIAL_URI", Uri.parse(str));
        activityC9033t.startActivityForResult(intent, 36);
    }

    /* JADX INFO: renamed from: f */
    public static void m6755f(String str, String str2) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            byte[] bArr = new byte[1024];
            while (true) {
                int i10 = fileInputStream.read(bArr);
                if (i10 <= 0) {
                    return;
                } else {
                    fileOutputStream.write(bArr, 0, i10);
                }
            }
        } catch (FileNotFoundException | IOException unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m6756g(Context context) throws IOException {
        File file = new File(context.getCacheDir().getAbsolutePath());
        File file2 = new File(context.getDatabasePath("MediaLibrary.sqlitedb").getAbsolutePath());
        String strM3847a = C2446B.m3847a(C1491f.m2562c(context.getFilesDir().getAbsolutePath() + f15102b), File.separator, "LibraryFiles");
        File file3 = new File(strM3847a);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        if (file.exists()) {
            for (File file4 : file.listFiles()) {
                if (file4.getName().startsWith("CloudDaap_")) {
                    StringBuilder sbM2562c = C1491f.m2562c(strM3847a);
                    sbM2562c.append(File.separator);
                    sbM2562c.append(file4.getName());
                    File file5 = new File(sbM2562c.toString());
                    if (!file5.exists()) {
                        file5.mkdirs();
                    }
                    for (File file6 : file4.listFiles()) {
                        file6.getAbsolutePath();
                        file5.toString();
                        m6755f(file6.getAbsolutePath(), file5 + File.separator + file6.getName());
                    }
                    C15564i.m19418G(file5.getAbsolutePath());
                    C15564i.m19421d(file5);
                }
            }
        }
        if (file2.exists()) {
            String absolutePath = context.getDatabasePath("MediaLibrary.sqlitedb").getAbsolutePath();
            StringBuilder sbM2562c2 = C1491f.m2562c(strM3847a);
            String str = File.separator;
            sbM2562c2.append(str);
            sbM2562c2.append("MediaLibrary.sqlitedb");
            m6755f(absolutePath, sbM2562c2.toString());
            m6755f(context.getDatabasePath("MediaLibrary.sqlitedb-shm").getAbsolutePath(), strM3847a + str + "MediaLibrary.sqlitedb-shm");
            m6755f(context.getDatabasePath("MediaLibrary.sqlitedb-wal").getAbsolutePath(), strM3847a + str + "MediaLibrary.sqlitedb-wal");
        }
        file3.getAbsolutePath();
        return C15564i.m19418G(file3.getAbsolutePath());
    }

    /* JADX INFO: renamed from: h */
    public static String m6757h(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        return (telephonyManager == null || telephonyManager.getSimCountryIso() == null || TextUtils.isEmpty(telephonyManager.getSimCountryIso())) ? Locale.getDefault().getCountry() : telephonyManager.getSimCountryIso();
    }
}
