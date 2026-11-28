package Fg;

import Bg.g;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.android.exoplayer2.C;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;
import p443vg.C6353h;
import p501yg.C6923c;
import p501yg.G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f4406d = Charset.forName(C.UTF8_NAME);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f4408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f4409c;

    public a(Context context, c cVar, g gVar) {
        this.f4407a = context;
        this.f4408b = cVar;
        this.f4409c = gVar;
    }

    public static String a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[C.ROLE_FLAG_EASY_TO_READ];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream2);
                    try {
                        gZIPOutputStream.write(byteArray);
                        gZIPOutputStream.finish();
                        String strEncodeToString = Base64.getEncoder().encodeToString(byteArrayOutputStream2.toByteArray());
                        gZIPOutputStream.close();
                        byteArrayOutputStream2.close();
                        return strEncodeToString;
                    } catch (Throwable th2) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    public static File c(File file, String str) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.getName().endsWith(str)) {
                return file2;
            }
        }
        return null;
    }

    public static void g(g gVar, String str, String str2, String str3) throws Throwable {
        BufferedWriter bufferedWriter;
        Throwable th2;
        File file = new File(gVar.b(str), str3);
        BufferedWriter bufferedWriter2 = null;
        try {
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), f4406d));
            try {
                bufferedWriter.write(str2);
                file.toString();
                C6353h.b(bufferedWriter);
            } catch (IOException unused) {
                bufferedWriter2 = bufferedWriter;
                file.toString();
                C6353h.b(bufferedWriter2);
            } catch (Throwable th3) {
                th2 = th3;
                file.toString();
                C6353h.b(bufferedWriter);
                throw th2;
            }
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            bufferedWriter = null;
            th2 = th4;
        }
    }

    public final d b(String str) {
        g gVar = this.f4409c;
        File fileB = gVar.b(str);
        File file = new File(fileB, "pending");
        file.getAbsolutePath();
        Log.isLoggable("FirebaseCrashlytics", 2);
        File fileC = c(file, ".dmp");
        if (fileC != null) {
            fileC.exists();
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        d.a aVar = new d.a();
        if (fileB.exists() && file.exists()) {
            File fileC2 = c(file, ".dmp");
            C6923c c6923cA = null;
            String strA = null;
            c6923cA = null;
            if (Build.VERSION.SDK_INT >= 31) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f4407a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                long jLastModified = gVar.c(str, "start-time").lastModified();
                ArrayList arrayList = new ArrayList();
                for (ApplicationExitInfo applicationExitInfo : historicalProcessExitReasons) {
                    if (applicationExitInfo.getReason() == 5 && applicationExitInfo.getTimestamp() >= jLastModified) {
                        arrayList.add(applicationExitInfo);
                    }
                }
                if (!arrayList.isEmpty()) {
                    ApplicationExitInfo applicationExitInfo2 = (ApplicationExitInfo) arrayList.get(0);
                    C6923c.a aVar2 = new C6923c.a();
                    aVar2.f85468d = applicationExitInfo2.getImportance();
                    aVar2.f85474j = (byte) (aVar2.f85474j | 4);
                    String processName = applicationExitInfo2.getProcessName();
                    if (processName == null) {
                        throw new NullPointerException("Null processName");
                    }
                    aVar2.f85466b = processName;
                    aVar2.f85467c = applicationExitInfo2.getReason();
                    aVar2.f85474j = (byte) (aVar2.f85474j | 2);
                    aVar2.f85471g = applicationExitInfo2.getTimestamp();
                    aVar2.f85474j = (byte) (aVar2.f85474j | 32);
                    aVar2.f85465a = applicationExitInfo2.getPid();
                    aVar2.f85474j = (byte) (aVar2.f85474j | 1);
                    aVar2.f85469e = applicationExitInfo2.getPss();
                    aVar2.f85474j = (byte) (aVar2.f85474j | 8);
                    aVar2.f85470f = applicationExitInfo2.getRss();
                    aVar2.f85474j = (byte) (aVar2.f85474j | 16);
                    try {
                        strA = a(applicationExitInfo2.getTraceInputStream());
                    } catch (IOException unused) {
                    }
                    aVar2.f85472h = strA;
                    c6923cA = aVar2.a();
                }
            }
            aVar.f4419a = new d.b(fileC2, c6923cA);
            aVar.f4420b = c(fileB, ".device_info");
            aVar.f4421c = new File(fileB, "session.json");
            aVar.f4422d = new File(fileB, "app.json");
            aVar.f4423e = new File(fileB, "device.json");
            aVar.f4424f = new File(fileB, "os.json");
        }
        return new d(aVar);
    }

    public final void d(long j10, String str) throws Throwable {
        HashMap map = new HashMap();
        map.put("session_id", str);
        map.put("generator", "Crashlytics Android SDK/19.4.1");
        map.put("started_at_seconds", Long.valueOf(j10));
        g(this.f4409c, str, new JSONObject(map).toString(), "session.json");
    }

    public final void e(String str, G.a aVar) throws Throwable {
        String strA = aVar.a();
        String strE = aVar.e();
        String strF = aVar.f();
        String strD = aVar.d();
        int iB = aVar.b();
        String str2 = aVar.c().a().f75696a;
        String str3 = aVar.c().a().f75697b;
        HashMap map = new HashMap();
        map.put("app_identifier", strA);
        map.put("version_code", strE);
        map.put("version_name", strF);
        map.put("install_uuid", strD);
        map.put("delivery_mechanism", Integer.valueOf(iB));
        if (str2 == null) {
            str2 = "";
        }
        map.put("development_platform", str2);
        if (str3 == null) {
            str3 = "";
        }
        map.put("development_platform_version", str3);
        g(this.f4409c, str, new JSONObject(map).toString(), "app.json");
    }

    public final void f(String str, G.b bVar) throws Throwable {
        int iA = bVar.a();
        String strF = bVar.f();
        int iB = bVar.b();
        long jI = bVar.i();
        long jC = bVar.c();
        boolean zD = bVar.d();
        int iH = bVar.h();
        String strE = bVar.e();
        String strG = bVar.g();
        HashMap map = new HashMap();
        map.put("arch", Integer.valueOf(iA));
        map.put("build_model", strF);
        map.put("available_processors", Integer.valueOf(iB));
        map.put("total_ram", Long.valueOf(jI));
        map.put("disk_space", Long.valueOf(jC));
        map.put("is_emulator", Boolean.valueOf(zD));
        map.put("state", Integer.valueOf(iH));
        map.put("build_manufacturer", strE);
        map.put("build_product", strG);
        g(this.f4409c, str, new JSONObject(map).toString(), "device.json");
    }

    public final void h(String str, G.c cVar) throws Throwable {
        String strC = cVar.c();
        String strB = cVar.b();
        boolean zA = cVar.a();
        HashMap map = new HashMap();
        map.put("version", strC);
        map.put("build_version", strB);
        map.put("is_rooted", Boolean.valueOf(zA));
        g(this.f4409c, str, new JSONObject(map).toString(), "os.json");
    }
}
