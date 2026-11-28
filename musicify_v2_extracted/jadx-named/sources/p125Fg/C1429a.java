package p125Fg;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.android.exoplayer2.C16311C;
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
import p038Bg.C0402g;
import p978yg.AbstractC25404G;
import p978yg.C25407c;
import vg.C23789h;

/* JADX INFO: renamed from: Fg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1429a {

    /* JADX INFO: renamed from: d */
    public static final Charset f4426d = Charset.forName(C16311C.UTF8_NAME);

    /* JADX INFO: renamed from: a */
    public final Context f4427a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1431c f4428b;

    /* JADX INFO: renamed from: c */
    public final C0402g f4429c;

    public C1429a(Context context, InterfaceC1431c interfaceC1431c, C0402g c0402g) {
        this.f4427a = context;
        this.f4428b = interfaceC1431c;
        this.f4429c = c0402g;
    }

    /* JADX INFO: renamed from: a */
    public static String m2453a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[C16311C.ROLE_FLAG_EASY_TO_READ];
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

    /* JADX INFO: renamed from: c */
    public static File m2454c(File file, String str) {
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

    /* JADX INFO: renamed from: g */
    public static void m2455g(C0402g c0402g, String str, String str2, String str3) throws Throwable {
        BufferedWriter bufferedWriter;
        Throwable th2;
        File file = new File(c0402g.m716b(str), str3);
        BufferedWriter bufferedWriter2 = null;
        try {
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), f4426d));
            try {
                bufferedWriter.write(str2);
                file.toString();
                C23789h.m30148b(bufferedWriter);
            } catch (IOException unused) {
                bufferedWriter2 = bufferedWriter;
                file.toString();
                C23789h.m30148b(bufferedWriter2);
            } catch (Throwable th3) {
                th2 = th3;
                file.toString();
                C23789h.m30148b(bufferedWriter);
                throw th2;
            }
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            bufferedWriter = null;
            th2 = th4;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C1432d m2456b(String str) {
        C0402g c0402g = this.f4429c;
        File fileM716b = c0402g.m716b(str);
        File file = new File(fileM716b, "pending");
        file.getAbsolutePath();
        Log.isLoggable("FirebaseCrashlytics", 2);
        File fileM2454c = m2454c(file, ".dmp");
        if (fileM2454c != null) {
            fileM2454c.exists();
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        C1432d.a aVar = new C1432d.a();
        if (fileM716b.exists() && file.exists()) {
            File fileM2454c2 = m2454c(file, ".dmp");
            C25407c c25407cM31560a = null;
            String strM2453a = null;
            c25407cM31560a = null;
            if (Build.VERSION.SDK_INT >= 31) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f4427a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                long jLastModified = c0402g.m717c(str, "start-time").lastModified();
                ArrayList arrayList = new ArrayList();
                for (ApplicationExitInfo applicationExitInfo : historicalProcessExitReasons) {
                    if (applicationExitInfo.getReason() == 5 && applicationExitInfo.getTimestamp() >= jLastModified) {
                        arrayList.add(applicationExitInfo);
                    }
                }
                if (!arrayList.isEmpty()) {
                    ApplicationExitInfo applicationExitInfo2 = (ApplicationExitInfo) arrayList.get(0);
                    C25407c.a aVar2 = new C25407c.a();
                    aVar2.f87367d = applicationExitInfo2.getImportance();
                    aVar2.f87373j = (byte) (aVar2.f87373j | 4);
                    String processName = applicationExitInfo2.getProcessName();
                    if (processName == null) {
                        throw new NullPointerException("Null processName");
                    }
                    aVar2.f87365b = processName;
                    aVar2.f87366c = applicationExitInfo2.getReason();
                    aVar2.f87373j = (byte) (aVar2.f87373j | 2);
                    aVar2.f87370g = applicationExitInfo2.getTimestamp();
                    aVar2.f87373j = (byte) (aVar2.f87373j | 32);
                    aVar2.f87364a = applicationExitInfo2.getPid();
                    aVar2.f87373j = (byte) (aVar2.f87373j | 1);
                    aVar2.f87368e = applicationExitInfo2.getPss();
                    aVar2.f87373j = (byte) (aVar2.f87373j | 8);
                    aVar2.f87369f = applicationExitInfo2.getRss();
                    aVar2.f87373j = (byte) (aVar2.f87373j | 16);
                    try {
                        strM2453a = m2453a(applicationExitInfo2.getTraceInputStream());
                    } catch (IOException unused) {
                    }
                    aVar2.f87371h = strM2453a;
                    c25407cM31560a = aVar2.m31560a();
                }
            }
            aVar.f4439a = new C1432d.b(fileM2454c2, c25407cM31560a);
            aVar.f4440b = m2454c(fileM716b, ".device_info");
            aVar.f4441c = new File(fileM716b, "session.json");
            aVar.f4442d = new File(fileM716b, "app.json");
            aVar.f4443e = new File(fileM716b, "device.json");
            aVar.f4444f = new File(fileM716b, "os.json");
        }
        return new C1432d(aVar);
    }

    /* JADX INFO: renamed from: d */
    public final void m2457d(long j10, String str) throws Throwable {
        HashMap map = new HashMap();
        map.put("session_id", str);
        map.put("generator", "Crashlytics Android SDK/19.4.1");
        map.put("started_at_seconds", Long.valueOf(j10));
        m2455g(this.f4429c, str, new JSONObject(map).toString(), "session.json");
    }

    /* JADX INFO: renamed from: e */
    public final void m2458e(String str, AbstractC25404G.a aVar) throws Throwable {
        String strMo31418a = aVar.mo31418a();
        String strMo31422e = aVar.mo31422e();
        String strMo31423f = aVar.mo31423f();
        String strMo31421d = aVar.mo31421d();
        int iMo31419b = aVar.mo31419b();
        String str2 = aVar.mo31420c().m29494a().f77430a;
        String str3 = aVar.mo31420c().m29494a().f77431b;
        HashMap map = new HashMap();
        map.put("app_identifier", strMo31418a);
        map.put("version_code", strMo31422e);
        map.put("version_name", strMo31423f);
        map.put("install_uuid", strMo31421d);
        map.put("delivery_mechanism", Integer.valueOf(iMo31419b));
        if (str2 == null) {
            str2 = "";
        }
        map.put("development_platform", str2);
        if (str3 == null) {
            str3 = "";
        }
        map.put("development_platform_version", str3);
        m2455g(this.f4429c, str, new JSONObject(map).toString(), "app.json");
    }

    /* JADX INFO: renamed from: f */
    public final void m2459f(String str, AbstractC25404G.b bVar) throws Throwable {
        int iMo31424a = bVar.mo31424a();
        String strMo31429f = bVar.mo31429f();
        int iMo31425b = bVar.mo31425b();
        long jMo31432i = bVar.mo31432i();
        long jMo31426c = bVar.mo31426c();
        boolean zMo31427d = bVar.mo31427d();
        int iMo31431h = bVar.mo31431h();
        String strMo31428e = bVar.mo31428e();
        String strMo31430g = bVar.mo31430g();
        HashMap map = new HashMap();
        map.put("arch", Integer.valueOf(iMo31424a));
        map.put("build_model", strMo31429f);
        map.put("available_processors", Integer.valueOf(iMo31425b));
        map.put("total_ram", Long.valueOf(jMo31432i));
        map.put("disk_space", Long.valueOf(jMo31426c));
        map.put("is_emulator", Boolean.valueOf(zMo31427d));
        map.put("state", Integer.valueOf(iMo31431h));
        map.put("build_manufacturer", strMo31428e);
        map.put("build_product", strMo31430g);
        m2455g(this.f4429c, str, new JSONObject(map).toString(), "device.json");
    }

    /* JADX INFO: renamed from: h */
    public final void m2460h(String str, AbstractC25404G.c cVar) throws Throwable {
        String strMo31435c = cVar.mo31435c();
        String strMo31434b = cVar.mo31434b();
        boolean zMo31433a = cVar.mo31433a();
        HashMap map = new HashMap();
        map.put("version", strMo31435c);
        map.put("build_version", strMo31434b);
        map.put("is_rooted", Boolean.valueOf(zMo31433a));
        m2455g(this.f4429c, str, new JSONObject(map).toString(), "os.json");
    }
}
