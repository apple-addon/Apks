package Oa;

import J3.B;
import J3.C1334e;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.utils.C4153i;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f14912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f14913b = B.a(new StringBuilder(), File.separator, "AppleMusic");

    public static void a(ActivityC2871t activityC2871t) throws IOException {
        File file = new File(activityC2871t.getFilesDir().getAbsolutePath());
        if (file.exists()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(file);
            String str = File.separator;
            File file2 = new File(B.a(sb2, str, "mpl_db"));
            if (file2.exists()) {
                String strA = C1334e.a(activityC2871t.getFilesDir().getAbsolutePath() + f14913b, str, "CookieInfo");
                File file3 = new File(strA);
                if (!file3.exists()) {
                    file3.mkdirs();
                }
                f(new File(file2 + str + "cookies.sqlitedb").getAbsolutePath(), strA + str + "cookies.sqlitedb");
                f(new File(file2 + str + "cookies.sqlitedb-shm").getAbsolutePath(), strA + str + "cookies.sqlitedb-shm");
                f(new File(file2 + str + "cookies.sqlitedb-wal").getAbsolutePath(), strA + str + "cookies.sqlitedb-wal");
                C4153i.G(file3.getAbsolutePath());
            } else {
                file2.getAbsolutePath();
            }
        } else {
            file.getAbsolutePath();
        }
        f14912a++;
        e(activityC2871t);
    }

    public static void b(ActivityC2871t activityC2871t) throws IOException {
        File file = new File(activityC2871t.getCacheDir().getAbsolutePath());
        File file2 = new File(activityC2871t.getDatabasePath("playback_queue.sqlitedb").getAbsolutePath());
        String strA = B.a(G3.f.c(activityC2871t.getFilesDir().getAbsolutePath() + f14913b), File.separator, "QueueInfo");
        File file3 = new File(strA);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        if (file.exists()) {
            for (File file4 : file.listFiles()) {
                if (file4.getName().startsWith("playback_queue")) {
                    StringBuilder sbC = G3.f.c(strA);
                    sbC.append(File.separator);
                    sbC.append(file4.getName());
                    File file5 = new File(sbC.toString());
                    if (!file5.exists()) {
                        file5.mkdirs();
                    }
                    for (File file6 : file4.listFiles()) {
                        file6.getAbsolutePath();
                        file5.toString();
                        f(file6.getAbsolutePath(), file5 + File.separator + file6.getName());
                    }
                    C4153i.G(file5.getAbsolutePath());
                    C4153i.d(file5);
                }
            }
        }
        if (file2.exists()) {
            String absolutePath = activityC2871t.getDatabasePath("playback_queue.sqlitedb").getAbsolutePath();
            StringBuilder sbC2 = G3.f.c(strA);
            String str = File.separator;
            sbC2.append(str);
            sbC2.append("playback_queue.sqlitedb");
            f(absolutePath, sbC2.toString());
            f(activityC2871t.getDatabasePath("playback_queue.sqlitedb-shm").getAbsolutePath(), strA + str + "playback_queue.sqlitedb-shm");
            f(activityC2871t.getDatabasePath("playback_queue.sqlitedb-wal").getAbsolutePath(), strA + str + "playback_queue.sqlitedb-wal");
        }
        file3.getAbsolutePath();
        C4153i.G(file3.getAbsolutePath());
        f14912a++;
        e(activityC2871t);
    }

    public static i c(Cursor cursor) {
        i iVar = new i();
        while (cursor.moveToNext()) {
            String string = cursor.getString(cursor.getColumnIndex(Constants.ScionAnalytics.PARAM_LABEL));
            int i10 = cursor.getInt(cursor.getColumnIndex("value"));
            if (i10 != 0 && i10 < 900) {
                iVar.put(Integer.valueOf(i10), string);
            }
        }
        cursor.close();
        return iVar;
    }

    public static void d(ActivityC2871t activityC2871t) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(activityC2871t.getFilesDir().getAbsolutePath());
        String str = f14913b;
        sb2.append(str);
        String string = sb2.toString();
        File file = new File(string);
        if (!file.exists()) {
            file.mkdirs();
        }
        R6.b.f16947d = true;
        W6.a aVar = R6.b.f16945b;
        if (aVar != null) {
            ((Xh.a) aVar.f24791a).c(new V6.a(-1, 0, 0, "flush", "", false));
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        File filesDir = AppleMusicApplication.a.a().getFilesDir();
        if (!filesDir.exists()) {
            filesDir.mkdir();
        }
        File file2 = new File(filesDir, "apple_music_logcat.txt");
        file2.getAbsolutePath();
        if (file2.exists()) {
            C4153i.F(file2.getAbsolutePath(), A.c.d(string, str), new m());
            R6.b.f16947d = false;
        }
        f14912a++;
        e(activityC2871t);
    }

    public static void e(ActivityC2871t activityC2871t) {
        if (f14912a < 4 || activityC2871t == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("application/zip");
        intent.putExtra("android.intent.extra.TITLE", "FullReport.zip");
        String str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath() + f14913b;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        intent.putExtra("android.provider.extra.INITIAL_URI", Uri.parse(str));
        activityC2871t.startActivityForResult(intent, 36);
    }

    public static void f(String str, String str2) throws IOException {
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

    public static String g(Context context) throws IOException {
        File file = new File(context.getCacheDir().getAbsolutePath());
        File file2 = new File(context.getDatabasePath("MediaLibrary.sqlitedb").getAbsolutePath());
        String strA = B.a(G3.f.c(context.getFilesDir().getAbsolutePath() + f14913b), File.separator, "LibraryFiles");
        File file3 = new File(strA);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        if (file.exists()) {
            for (File file4 : file.listFiles()) {
                if (file4.getName().startsWith("CloudDaap_")) {
                    StringBuilder sbC = G3.f.c(strA);
                    sbC.append(File.separator);
                    sbC.append(file4.getName());
                    File file5 = new File(sbC.toString());
                    if (!file5.exists()) {
                        file5.mkdirs();
                    }
                    for (File file6 : file4.listFiles()) {
                        file6.getAbsolutePath();
                        file5.toString();
                        f(file6.getAbsolutePath(), file5 + File.separator + file6.getName());
                    }
                    C4153i.G(file5.getAbsolutePath());
                    C4153i.d(file5);
                }
            }
        }
        if (file2.exists()) {
            String absolutePath = context.getDatabasePath("MediaLibrary.sqlitedb").getAbsolutePath();
            StringBuilder sbC2 = G3.f.c(strA);
            String str = File.separator;
            sbC2.append(str);
            sbC2.append("MediaLibrary.sqlitedb");
            f(absolutePath, sbC2.toString());
            f(context.getDatabasePath("MediaLibrary.sqlitedb-shm").getAbsolutePath(), strA + str + "MediaLibrary.sqlitedb-shm");
            f(context.getDatabasePath("MediaLibrary.sqlitedb-wal").getAbsolutePath(), strA + str + "MediaLibrary.sqlitedb-wal");
        }
        file3.getAbsolutePath();
        return C4153i.G(file3.getAbsolutePath());
    }

    public static String h(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        return (telephonyManager == null || telephonyManager.getSimCountryIso() == null || TextUtils.isEmpty(telephonyManager.getSimCountryIso())) ? Locale.getDefault().getCountry() : telephonyManager.getSimCountryIso();
    }
}
