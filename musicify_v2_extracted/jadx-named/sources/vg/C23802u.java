package vg;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Base64;
import android.util.JsonReader;
import android.util.Log;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.C19981l;
import p003A3.C0051f;
import p038Bg.C0397b;
import p038Bg.C0400e;
import p038Bg.C0402g;
import p082Dg.C0860d;
import p082Dg.C0864h;
import p196J4.C2615P0;
import p452Ve.AbstractC7201k;
import p452Ve.C7190F;
import p452Ve.C7202l;
import p452Ve.C7204n;
import p935wg.C24697a;
import p935wg.C24705i;
import p957xg.C25124e;
import p957xg.C25125f;
import p957xg.C25127h;
import p957xg.C25130k;
import p957xg.C25132m;
import p957xg.C25134o;
import p957xg.InterfaceC25123d;
import p978yg.AbstractC25403F;
import p978yg.C25399B;
import p978yg.C25400C;
import p978yg.C25401D;
import p978yg.C25402E;
import p978yg.C25406b;
import p978yg.C25407c;
import p978yg.C25408d;
import p978yg.C25410f;
import p978yg.C25411g;
import p978yg.C25412h;
import p978yg.C25413i;
import p978yg.C25415k;
import p978yg.C25416l;
import p978yg.C25417m;
import p978yg.C25418n;
import p978yg.C25421q;
import p978yg.C25424t;
import p978yg.C25430z;
import p999zg.C25914a;
import sg.C23199c;
import sg.C23200d;
import sg.C23203g;
import sg.InterfaceC23201e;
import vg.C23789h;

/* JADX INFO: renamed from: vg.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23802u {

    /* JADX INFO: renamed from: s */
    public static final C23794m f79599s = new C23794m();

    /* JADX INFO: renamed from: a */
    public final Context f79600a;

    /* JADX INFO: renamed from: b */
    public final C23767E f79601b;

    /* JADX INFO: renamed from: c */
    public final C23763A f79602c;

    /* JADX INFO: renamed from: d */
    public final C25134o f79603d;

    /* JADX INFO: renamed from: e */
    public final C24705i f79604e;

    /* JADX INFO: renamed from: f */
    public final C23773K f79605f;

    /* JADX INFO: renamed from: g */
    public final C0402g f79606g;

    /* JADX INFO: renamed from: h */
    public final C23782a f79607h;

    /* JADX INFO: renamed from: i */
    public final C25125f f79608i;

    /* JADX INFO: renamed from: j */
    public final C23199c f79609j;

    /* JADX INFO: renamed from: k */
    public final C2615P0 f79610k;

    /* JADX INFO: renamed from: l */
    public final C23793l f79611l;

    /* JADX INFO: renamed from: m */
    public final C23780S f79612m;

    /* JADX INFO: renamed from: n */
    public C23766D f79613n;

    /* JADX INFO: renamed from: o */
    public final C7202l<Boolean> f79614o = new C7202l<>();

    /* JADX INFO: renamed from: p */
    public final C7202l<Boolean> f79615p = new C7202l<>();

    /* JADX INFO: renamed from: q */
    public final C7202l<Void> f79616q = new C7202l<>();

    /* JADX INFO: renamed from: r */
    public final AtomicBoolean f79617r = new AtomicBoolean(false);

    public C23802u(Context context, C23773K c23773k, C23767E c23767e, C0402g c0402g, C23763A c23763a, C23782a c23782a, C25134o c25134o, C25125f c25125f, C23780S c23780s, C23199c c23199c, C2615P0 c2615p0, C23793l c23793l, C24705i c24705i) {
        this.f79600a = context;
        this.f79605f = c23773k;
        this.f79601b = c23767e;
        this.f79606g = c0402g;
        this.f79602c = c23763a;
        this.f79607h = c23782a;
        this.f79603d = c25134o;
        this.f79608i = c25125f;
        this.f79609j = c23199c;
        this.f79610k = c2615p0;
        this.f79611l = c23793l;
        this.f79612m = c23780s;
        this.f79604e = c24705i;
    }

    /* JADX INFO: renamed from: a */
    public static C7190F m30161a(C23802u c23802u) {
        C7190F c7190fM9691c;
        c23802u.getClass();
        ArrayList arrayList = new ArrayList();
        for (File file : C0402g.m714f(c23802u.f79606g.f1424c.listFiles(f79599s))) {
            try {
                long j10 = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    c7190fM9691c = C7204n.m9693e(null);
                } catch (ClassNotFoundException unused) {
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    c7190fM9691c = C7204n.m9691c(new ScheduledThreadPoolExecutor(1), new CallableC23801t(c23802u, j10));
                }
                arrayList.add(c7190fM9691c);
            } catch (NumberFormatException unused2) {
                file.getName();
            }
            file.delete();
        }
        return C7204n.m9694f(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0297  */
    /* JADX WARN: Code duplicated, block: B:237:0x06a6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final void m30162b(boolean z10, C0864h c0864h, boolean z11) throws Throwable {
        byte b10;
        int i10;
        int i11;
        byte b11;
        String str;
        byte b12;
        String[] list;
        Object c23787f;
        InputStream inputStream;
        InputStream stream;
        int i12;
        List listM31259b;
        int i13;
        ApplicationExitInfo next;
        int i14;
        String string;
        int i15;
        List<AbstractC25403F.a.AbstractC26292a> listUnmodifiableList;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        byte b13 = 0;
        C24705i.m30704a();
        ArrayList arrayList = new ArrayList(this.f79612m.f79549b.m710c());
        int i16 = 2;
        if (arrayList.size() <= z10) {
            Log.isLoggable("FirebaseCrashlytics", 2);
            return;
        }
        String str2 = (String) arrayList.get(z10 ? 1 : 0);
        if (z11 && c0864h.m1525b().f2870b.f2876b) {
            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f79600a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
            if (historicalProcessExitReasons.size() != 0) {
                C0402g c0402g = this.f79606g;
                C25125f c25125f = new C25125f(c0402g);
                C25125f.a aVar = C25125f.f85721c;
                aVar.mo31250a();
                c25125f.f85723b = aVar;
                if (str2 != null) {
                    c25125f.f85723b = new C25130k(c0402g.m717c(str2, "userlog"));
                }
                C0402g c0402g2 = this.f79606g;
                C24705i c24705i = this.f79604e;
                C25127h c25127h = new C25127h(c0402g2);
                i11 = 4;
                C25134o c25134o = new C25134o(str2, c0402g2, c24705i);
                c25134o.f85758d.f85762a.getReference().m31257c(c25127h.m31262c(str2, false));
                c25134o.f85759e.f85762a.getReference().m31257c(c25127h.m31262c(str2, true));
                c25134o.f85761g.set(c25127h.m31263d(str2), false);
                C25132m c25132m = c25134o.f85760f;
                File fileM717c = c0402g2.m717c(str2, "rollouts-state");
                if (!fileM717c.exists() || fileM717c.length() == 0) {
                    i12 = 1;
                    if (fileM717c.exists() && fileM717c.delete()) {
                        fileM717c.getAbsolutePath();
                    }
                    listM31259b = Collections.EMPTY_LIST;
                } else {
                    try {
                        fileInputStream2 = new FileInputStream(fileM717c);
                        try {
                            try {
                                listM31259b = C25127h.m31259b(C23789h.m30156j(fileInputStream2));
                                listM31259b.toString();
                                i12 = 1;
                                try {
                                    Log.isLoggable("FirebaseCrashlytics", 3);
                                    C23789h.m30148b(fileInputStream2);
                                } catch (Exception unused) {
                                    C25127h.m31261f(fileM717c);
                                    C23789h.m30148b(fileInputStream2);
                                    listM31259b = Collections.EMPTY_LIST;
                                }
                            } catch (Exception unused2) {
                                i12 = 1;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = fileInputStream2;
                            C23789h.m30148b(fileInputStream);
                            throw th;
                        }
                    } catch (Exception unused3) {
                        i12 = 1;
                        fileInputStream2 = null;
                    } catch (Throwable th3) {
                        th = th3;
                        fileInputStream = null;
                        C23789h.m30148b(fileInputStream);
                        throw th;
                    }
                }
                synchronized (c25132m) {
                    c25132m.f85749a.clear();
                    int size = listM31259b.size();
                    int i17 = c25132m.f85750b;
                    if (size > i17) {
                        c25132m.f85749a.addAll(listM31259b.subList(0, i17));
                    } else {
                        c25132m.f85749a.addAll(listM31259b);
                    }
                }
                C23780S c23780s = this.f79612m;
                C0400e c0400e = c23780s.f79549b;
                long jLastModified = c0400e.f1418b.m717c(str2, "start-time").lastModified();
                Iterator<ApplicationExitInfo> it = historicalProcessExitReasons.iterator();
                do {
                    if (!it.hasNext()) {
                        i13 = 8;
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (next.getTimestamp() < jLastModified) {
                        next = null;
                        i13 = 8;
                        break;
                    }
                    i13 = 8;
                } while (next.getReason() != 6);
                if (next == null) {
                    Log.isLoggable("FirebaseCrashlytics", 2);
                    b10 = 0;
                    i14 = 2;
                } else {
                    try {
                        InputStream traceInputStream = next.getTraceInputStream();
                        if (traceInputStream != null) {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr = new byte[C16311C.ROLE_FLAG_EASY_TO_READ];
                            while (true) {
                                int i18 = traceInputStream.read(bArr);
                                i14 = i16;
                                if (i18 == -1) {
                                    break;
                                }
                                try {
                                    byteArrayOutputStream.write(bArr, 0, i18);
                                    i16 = i14;
                                } catch (IOException e10) {
                                    e = e10;
                                }
                                e = e10;
                                next.toString();
                                e.toString();
                                string = null;
                            }
                            string = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                        } else {
                            i14 = 2;
                            string = null;
                        }
                    } catch (IOException e11) {
                        e = e11;
                        i14 = i16;
                    }
                    C25407c.a aVar2 = new C25407c.a();
                    aVar2.f87367d = next.getImportance();
                    aVar2.f87373j = (byte) (aVar2.f87373j | 4);
                    String processName = next.getProcessName();
                    if (processName == null) {
                        throw new NullPointerException("Null processName");
                    }
                    aVar2.f87365b = processName;
                    aVar2.f87366c = next.getReason();
                    aVar2.f87373j = (byte) (aVar2.f87373j | 2);
                    aVar2.f87370g = next.getTimestamp();
                    aVar2.f87373j = (byte) (aVar2.f87373j | 32);
                    aVar2.f87364a = next.getPid();
                    aVar2.f87373j = (byte) (aVar2.f87373j | 1);
                    aVar2.f87368e = next.getPss();
                    aVar2.f87373j = (byte) (aVar2.f87373j | 8);
                    aVar2.f87369f = next.getRss();
                    aVar2.f87373j = (byte) (aVar2.f87373j | 16);
                    aVar2.f87371h = string;
                    C25407c c25407cM31560a = aVar2.m31560a();
                    C23764B c23764b = c23780s.f79548a;
                    int i19 = c23764b.f79509a.getResources().getConfiguration().orientation;
                    C25416l.a aVar3 = new C25416l.a();
                    aVar3.f87440b = "anr";
                    aVar3.f87439a = c25407cM31560a.f87361g;
                    aVar3.f87445g = (byte) (aVar3.f87445g | 1);
                    if (c23764b.f79513e.m1525b().f2870b.f2877c) {
                        C23782a c23782a = c23764b.f79511c;
                        if (c23782a.f79558c.size() > 0) {
                            ArrayList arrayList2 = new ArrayList();
                            for (C23786e c23786e : c23782a.f79558c) {
                                byte b14 = b13;
                                String str3 = c23786e.f79570a;
                                if (str3 == null) {
                                    throw new NullPointerException("Null libraryName");
                                }
                                String str4 = c23786e.f79571b;
                                if (str4 == null) {
                                    throw new NullPointerException("Null arch");
                                }
                                String str5 = c23786e.f79572c;
                                if (str5 == null) {
                                    throw new NullPointerException("Null buildId");
                                }
                                arrayList2.add(new C25408d(str4, str3, str5));
                                i19 = i19;
                                b13 = b14;
                            }
                            b10 = b13;
                            i15 = i19;
                            listUnmodifiableList = Collections.unmodifiableList(arrayList2);
                        } else {
                            b10 = 0;
                            i15 = i19;
                            listUnmodifiableList = null;
                        }
                    } else {
                        b10 = 0;
                        i15 = i19;
                        listUnmodifiableList = null;
                    }
                    C25407c.a aVar4 = new C25407c.a();
                    aVar4.f87367d = c25407cM31560a.f87358d;
                    byte b15 = (byte) (aVar4.f87373j | 4);
                    aVar4.f87373j = b15;
                    String str6 = c25407cM31560a.f87356b;
                    if (str6 == null) {
                        throw new NullPointerException("Null processName");
                    }
                    aVar4.f87365b = str6;
                    aVar4.f87366c = c25407cM31560a.f87357c;
                    aVar4.f87370g = c25407cM31560a.f87361g;
                    aVar4.f87364a = c25407cM31560a.f87355a;
                    aVar4.f87368e = c25407cM31560a.f87359e;
                    aVar4.f87369f = c25407cM31560a.f87360f;
                    aVar4.f87373j = (byte) (((byte) (((byte) (((byte) (((byte) (b15 | 2)) | 32)) | 1)) | 8)) | 16);
                    aVar4.f87371h = c25407cM31560a.f87362h;
                    aVar4.f87372i = listUnmodifiableList;
                    C25407c c25407cM31560a2 = aVar4.m31560a();
                    Boolean boolValueOf = Boolean.valueOf(c25407cM31560a2.f87358d != 100 ? i12 : b10);
                    C23203g c23203g = C23203g.f77432a;
                    String processName2 = c25407cM31560a2.f87356b;
                    int i20 = c25407cM31560a2.f87355a;
                    int i21 = c25407cM31560a2.f87358d;
                    C19981l.m26525g(processName2, "processName");
                    C25424t c25424tM29496a = C23203g.m29496a(c23203g, processName2, i20, i21, i13);
                    byte b16 = (byte) i12;
                    C25421q c25421qM30120e = C23764B.m30120e();
                    List<AbstractC25403F.e.d.a.b.AbstractC26295a> listM30121a = c23764b.m30121a();
                    if (listM30121a == null) {
                        throw new NullPointerException("Null binaries");
                    }
                    C25418n c25418n = new C25418n(null, null, c25407cM31560a2, c25421qM30120e, listM30121a);
                    if (b16 != 1) {
                        StringBuilder sb2 = new StringBuilder();
                        if (b16 == 0) {
                            sb2.append(" uiOrientation");
                        }
                        throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
                    }
                    aVar3.f87441c = new C25417m(c25418n, null, null, boolValueOf, c25424tM29496a, null, i15);
                    aVar3.f87442d = c23764b.m30122b(i15);
                    C25416l c25416lM31564a = aVar3.m31564a();
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    c0400e.m711d(C23780S.m30140b(C23780S.m30139a(c25416lM31564a, c25125f, c25134o, Collections.EMPTY_MAP), c25134o), str2, true);
                }
                i10 = i14;
            } else {
                b10 = 0;
                i11 = 4;
                i10 = 2;
                Log.isLoggable("FirebaseCrashlytics", 2);
            }
        } else {
            b10 = 0;
            i10 = 2;
            i11 = 4;
            Log.isLoggable("FirebaseCrashlytics", 2);
        }
        if (z11 && this.f79609j.mo2464d(str2)) {
            Log.isLoggable("FirebaseCrashlytics", i10);
            InterfaceC23201e interfaceC23201eMo2461a = this.f79609j.mo2461a(str2);
            File fileMo2467c = interfaceC23201eMo2461a.mo2467c();
            AbstractC25403F.a aVarMo2466b = interfaceC23201eMo2461a.mo2466b();
            if (fileMo2467c != null) {
                fileMo2467c.exists();
            }
            if ((fileMo2467c != null && fileMo2467c.exists()) || aVarMo2466b != null) {
                long jLastModified2 = fileMo2467c.lastModified();
                C0402g c0402g3 = this.f79606g;
                InterfaceC25123d c25130k = C25125f.f85721c;
                if (str2 != null) {
                    c25130k = new C25130k(c0402g3.m717c(str2, "userlog"));
                }
                File fileM716b = c0402g3.m716b(str2);
                if (fileM716b.isDirectory()) {
                    m30164d(jLastModified2);
                    byte[] bArrMo31252c = c25130k.mo31252c();
                    File fileM717c2 = c0402g3.m717c(str2, "user-data");
                    File fileM717c3 = c0402g3.m717c(str2, "keys");
                    File fileM717c4 = c0402g3.m717c(str2, "rollouts-state");
                    ArrayList<InterfaceC23776N> arrayList3 = new ArrayList();
                    arrayList3.add(new C23787f(bArrMo31252c, "logs_file", "logs"));
                    arrayList3.add(new C23771I(interfaceC23201eMo2461a.mo2468d(), "crash_meta_file", TtmlNode.TAG_METADATA));
                    arrayList3.add(new C23771I(interfaceC23201eMo2461a.mo2471g(), "session_meta_file", "session"));
                    arrayList3.add(new C23771I(interfaceC23201eMo2461a.mo2469e(), "app_meta_file", "app"));
                    arrayList3.add(new C23771I(interfaceC23201eMo2461a.mo2465a(), "device_meta_file", "device"));
                    arrayList3.add(new C23771I(interfaceC23201eMo2461a.mo2470f(), "os_meta_file", "os"));
                    File fileMo2467c2 = interfaceC23201eMo2461a.mo2467c();
                    if (fileMo2467c2 == null || !fileMo2467c2.exists()) {
                        byte[] bArr2 = new byte[1];
                        bArr2[b10] = b10;
                        c23787f = new C23787f(bArr2, "minidump_file", "minidump");
                    } else {
                        c23787f = new C23771I(fileMo2467c2, "minidump_file", "minidump");
                    }
                    arrayList3.add(c23787f);
                    arrayList3.add(new C23771I(fileM717c2, "user_meta_file", "user"));
                    arrayList3.add(new C23771I(fileM717c3, "keys_file", "keys"));
                    arrayList3.add(new C23771I(fileM717c4, "rollouts_file", "rollouts"));
                    for (InterfaceC23776N interfaceC23776N : arrayList3) {
                        try {
                            stream = interfaceC23776N.getStream();
                            if (stream != null) {
                                try {
                                    C23777O.m30138a(stream, new File(fileM716b, interfaceC23776N.mo30130b()));
                                } catch (IOException unused4) {
                                } catch (Throwable th4) {
                                    th = th4;
                                    inputStream = stream;
                                    C23789h.m30149c(inputStream);
                                    throw th;
                                }
                            }
                        } catch (IOException unused5) {
                            stream = null;
                        } catch (Throwable th5) {
                            th = th5;
                            inputStream = null;
                        }
                        C23789h.m30149c(stream);
                    }
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    C23780S c23780s2 = this.f79612m;
                    c23780s2.getClass();
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        C25411g c25411gMo30129a = ((InterfaceC23776N) it2.next()).mo30129a();
                        if (c25411gMo30129a != null) {
                            arrayList4.add(c25411gMo30129a);
                        }
                    }
                    List listUnmodifiableList2 = Collections.unmodifiableList(arrayList4);
                    if (listUnmodifiableList2 == null) {
                        throw new NullPointerException("Null files");
                    }
                    C25410f c25410f = new C25410f(listUnmodifiableList2, null);
                    C0400e c0400e2 = c23780s2.f79549b;
                    C0402g c0402g4 = c0400e2.f1418b;
                    File fileM717c5 = c0402g4.m717c(str2, "report");
                    fileM717c5.toString();
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    String strM30158d = c0400e2.f1420d.m30158d(str2);
                    try {
                        C25914a c25914a = C0400e.f1414g;
                        String strM707e = C0400e.m707e(fileM717c5);
                        c25914a.getClass();
                        C25406b.a aVarMo31448m = C25914a.m32263i(strM707e).mo31448m();
                        aVarMo31448m.f87351j = null;
                        aVarMo31448m.f87352k = c25410f;
                        C25406b c25406bM31559a = aVarMo31448m.m31559a();
                        if (aVarMo2466b != null) {
                            C25406b.a aVarMo31448m2 = c25406bM31559a.mo31448m();
                            aVarMo31448m2.f87353l = aVarMo2466b;
                            c25406bM31559a = aVarMo31448m2.m31559a();
                        }
                        C0400e.m708f(new File(c0402g4.f1428g, str2), C25914a.f89469a.m1293b(c25406bM31559a.m31449n(strM30158d)));
                    } catch (IOException unused6) {
                        Objects.toString(fileM717c5);
                    }
                    c25130k.mo31253d();
                }
            }
        }
        if (z10 != 0) {
            b11 = b10;
            str = (String) arrayList.get(b11);
        } else {
            b11 = b10;
            this.f79611l.m30159e(null);
            str = null;
        }
        C23780S c23780s3 = this.f79612m;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        C0400e c0400e3 = c23780s3.f79549b;
        C0402g c0402g5 = c0400e3.f1418b;
        c0402g5.m715a(".com.google.firebase.crashlytics");
        c0402g5.m715a(".com.google.firebase.crashlytics-ndk");
        if (!c0402g5.f1422a.isEmpty()) {
            c0402g5.m715a(".com.google.firebase.crashlytics.files.v1");
            final String str7 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file = c0402g5.f1423b;
            if (file.exists() && (list = file.list(new FilenameFilter() { // from class: Bg.f
                @Override // java.io.FilenameFilter
                public final boolean accept(File file2, String str8) {
                    return str8.startsWith(str7);
                }
            })) != null) {
                int length = list.length;
                for (int i22 = b11; i22 < length; i22++) {
                    c0402g5.m715a(list[i22]);
                }
            }
        }
        NavigableSet<String> navigableSetM710c = c0400e3.m710c();
        if (str != null) {
            navigableSetM710c.remove(str);
        }
        if (navigableSetM710c.size() > 8) {
            while (navigableSetM710c.size() > 8) {
                String str8 = (String) navigableSetM710c.last();
                Log.isLoggable("FirebaseCrashlytics", 3);
                C0402g.m713e(new File(c0402g5.f1425d, str8));
                navigableSetM710c.remove(str8);
            }
        }
        for (String str9 : navigableSetM710c) {
            Log.isLoggable("FirebaseCrashlytics", 2);
            C0397b c0397b = C0400e.f1416i;
            File file2 = new File(c0402g5.f1425d, str9);
            file2.mkdirs();
            List listM714f = C0402g.m714f(file2.listFiles(c0397b));
            if (listM714f.isEmpty()) {
                Log.isLoggable("FirebaseCrashlytics", 2);
            } else {
                Collections.sort(listM714f);
                ArrayList arrayList5 = new ArrayList();
                Iterator it3 = listM714f.iterator();
                boolean z12 = b11;
                while (true) {
                    boolean zHasNext = it3.hasNext();
                    C25914a c25914a2 = C0400e.f1414g;
                    if (!zHasNext) {
                        if (!arrayList5.isEmpty()) {
                            String strM31263d = new C25127h(c0402g5).m31263d(str9);
                            String strM30158d2 = c0400e3.f1420d.m30158d(str9);
                            File fileM717c6 = c0402g5.m717c(str9, "report");
                            try {
                                String strM707e2 = C0400e.m707e(fileM717c6);
                                c25914a2.getClass();
                                C25406b c25406bM31449n = C25914a.m32263i(strM707e2).m31450o(z12, strM31263d, jCurrentTimeMillis).m31449n(strM30158d2);
                                if (c25406bM31449n.f87339k == null) {
                                    throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                                }
                                C25406b.a aVarMo31448m3 = c25406bM31449n.mo31448m();
                                C25412h.a aVarMo31481m = c25406bM31449n.f87339k.mo31481m();
                                aVarMo31481m.f87405k = arrayList5;
                                aVarMo31448m3.f87351j = aVarMo31481m.m31561a();
                                C25406b c25406bM31559a2 = aVarMo31448m3.m31559a();
                                AbstractC25403F.e eVar = c25406bM31559a2.f87339k;
                                if (eVar != null) {
                                    try {
                                        Log.isLoggable("FirebaseCrashlytics", 3);
                                        C0400e.m708f(z12 != 0 ? new File(c0402g5.f1427f, eVar.mo31476h()) : new File(c0402g5.f1426e, eVar.mo31476h()), C25914a.f89469a.m1293b(c25406bM31559a2));
                                        break;
                                    } catch (IOException unused7) {
                                        Objects.toString(fileM717c6);
                                        break;
                                    }
                                }
                            } catch (IOException unused8) {
                            }
                            Objects.toString(fileM717c6);
                            break;
                            break;
                        }
                    } else {
                        File file3 = (File) it3.next();
                        try {
                            String strM707e3 = C0400e.m707e(file3);
                            c25914a2.getClass();
                            try {
                                JsonReader jsonReader = new JsonReader(new StringReader(strM707e3));
                                try {
                                    C25416l c25416lM32259e = C25914a.m32259e(jsonReader);
                                    jsonReader.close();
                                    arrayList5.add(c25416lM32259e);
                                    if (z12 == 0) {
                                        String name = file3.getName();
                                        if (name.startsWith("event") && name.endsWith("_")) {
                                            b12 = 1;
                                        } else {
                                            b12 = b11;
                                        }
                                    } else {
                                        b12 = 1;
                                    }
                                    z12 = b12;
                                } catch (Throwable th6) {
                                    try {
                                        jsonReader.close();
                                    } catch (Throwable th7) {
                                        th6.addSuppressed(th7);
                                    }
                                    throw th6;
                                }
                            } catch (IllegalStateException e12) {
                                throw new IOException(e12);
                            }
                        } catch (IOException unused9) {
                            Objects.toString(file3);
                        }
                    }
                }
                C0402g.m713e(new File(c0402g5.f1425d, str9));
            }
            C0402g.m713e(new File(c0402g5.f1425d, str9));
        }
        C0860d.b bVar = c0400e3.f1419c.m1525b().f2869a;
        ArrayList arrayListM709b = c0400e3.m709b();
        int size2 = arrayListM709b.size();
        int i23 = i11;
        if (size2 <= i23) {
            return;
        }
        Iterator it4 = arrayListM709b.subList(i23, size2).iterator();
        while (it4.hasNext()) {
            ((File) it4.next()).delete();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m30163c(final String str, Boolean bool) {
        Integer num;
        final Map mapUnmodifiableMap;
        final List listUnmodifiableList;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        Log.isLoggable("FirebaseCrashlytics", 3);
        Locale locale = Locale.US;
        C23773K c23773k = this.f79605f;
        C23782a c23782a = this.f79607h;
        C25400C c25400c = new C25400C(c23773k.f79539c, c23782a.f79561f, c23782a.f79562g, ((C23784c) c23773k.m30133c()).f79567a, (c23782a.f79559d != null ? EnumC23768F.APP_STORE : EnumC23768F.DEVELOPER).getId(), c23782a.f79563h);
        String str2 = Build.VERSION.RELEASE;
        String str3 = Build.VERSION.CODENAME;
        C25402E c25402e = new C25402E(C23789h.m30154h());
        Context context = this.f79600a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        int iOrdinal = C23789h.a.m30157a().ordinal();
        String str4 = Build.MODEL;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jM30147a = C23789h.m30147a(context);
        boolean zM30153g = C23789h.m30153g();
        int iM30150d = C23789h.m30150d();
        String str5 = Build.MANUFACTURER;
        String str6 = Build.PRODUCT;
        this.f79609j.mo2463c(str, jCurrentTimeMillis, new C25399B(c25400c, c25402e, new C25401D(iOrdinal, iAvailableProcessors, jM30147a, blockCount, zM30153g, iM30150d)));
        if (bool.booleanValue() && str != null) {
            final C25134o c25134o = this.f79603d;
            synchronized (c25134o.f85757c) {
                c25134o.f85757c = str;
                C25124e reference = c25134o.f85758d.f85762a.getReference();
                synchronized (reference) {
                    mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(reference.f85718a));
                }
                C25132m c25132m = c25134o.f85760f;
                synchronized (c25132m) {
                    listUnmodifiableList = Collections.unmodifiableList(new ArrayList(c25132m.f85749a));
                }
                c25134o.f85756b.f84183b.m30703a(new Runnable() { // from class: xg.n
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        C25134o c25134o2 = c25134o;
                        String reference2 = c25134o2.f85761g.getReference();
                        String str7 = str;
                        C25127h c25127h = c25134o2.f85755a;
                        if (reference2 != null) {
                            c25127h.m31265h(str7, c25134o2.f85761g.getReference());
                        }
                        Map<String, String> map = mapUnmodifiableMap;
                        if (!map.isEmpty()) {
                            c25127h.m31264g(str7, map, false);
                        }
                        List list = listUnmodifiableList;
                        if (list.isEmpty()) {
                            return;
                        }
                        File fileM717c = c25127h.f85725a.m717c(str7, "rollouts-state");
                        if (list.isEmpty()) {
                            if (fileM717c.exists() && fileM717c.delete()) {
                                fileM717c.getAbsolutePath();
                                return;
                            }
                            return;
                        }
                        BufferedWriter bufferedWriter = null;
                        try {
                            try {
                                String strM31260e = C25127h.m31260e(list);
                                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM717c), C25127h.f85724b));
                                try {
                                    bufferedWriter2.write(strM31260e);
                                    bufferedWriter2.flush();
                                    C23789h.m30148b(bufferedWriter2);
                                } catch (Exception unused) {
                                    bufferedWriter = bufferedWriter2;
                                    C25127h.m31261f(fileM717c);
                                    C23789h.m30148b(bufferedWriter);
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedWriter = bufferedWriter2;
                                    C23789h.m30148b(bufferedWriter);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Exception unused2) {
                        }
                    }
                });
            }
        }
        C25125f c25125f = this.f79608i;
        c25125f.f85723b.mo31250a();
        c25125f.f85723b = C25125f.f85721c;
        if (str != null) {
            c25125f.f85723b = new C25130k(c25125f.f85722a.m717c(str, "userlog"));
        }
        this.f79611l.m30159e(str);
        C23780S c23780s = this.f79612m;
        C23764B c23764b = c23780s.f79548a;
        Charset charset = AbstractC25403F.f87182a;
        C25406b.a aVar = new C25406b.a();
        aVar.f87342a = "19.4.1";
        C23782a c23782a2 = c23764b.f79511c;
        String str7 = c23782a2.f79556a;
        if (str7 == null) {
            throw new NullPointerException("Null gmpAppId");
        }
        aVar.f87343b = str7;
        C23773K c23773k2 = c23764b.f79510b;
        String str8 = ((C23784c) c23773k2.m30133c()).f79567a;
        if (str8 == null) {
            throw new NullPointerException("Null installationUuid");
        }
        aVar.f87345d = str8;
        aVar.f87346e = ((C23784c) c23773k2.m30133c()).f79568b;
        aVar.f87347f = ((C23784c) c23773k2.m30133c()).f79569c;
        String str9 = c23782a2.f79561f;
        if (str9 == null) {
            throw new NullPointerException("Null buildVersion");
        }
        aVar.f87349h = str9;
        String str10 = c23782a2.f79562g;
        if (str10 == null) {
            throw new NullPointerException("Null displayVersion");
        }
        aVar.f87350i = str10;
        aVar.f87344c = 4;
        aVar.f87354m = (byte) (aVar.f87354m | 1);
        C25412h.a aVar2 = new C25412h.a();
        aVar2.f87400f = false;
        byte b10 = (byte) (aVar2.f87407m | 2);
        aVar2.f87398d = jCurrentTimeMillis;
        aVar2.f87407m = (byte) (b10 | 1);
        if (str == null) {
            throw new NullPointerException("Null identifier");
        }
        aVar2.f87396b = str;
        String str11 = C23764B.f79508g;
        if (str11 == null) {
            throw new NullPointerException("Null generator");
        }
        aVar2.f87395a = str11;
        String str12 = c23773k2.f79539c;
        if (str12 == null) {
            throw new NullPointerException("Null identifier");
        }
        String str13 = ((C23784c) c23773k2.m30133c()).f79567a;
        C23200d c23200d = c23782a2.f79563h;
        aVar2.f87401g = new C25413i(str12, str9, str10, str13, c23200d.m29494a().f77430a, c23200d.m29494a().f77431b);
        C25430z.a aVar3 = new C25430z.a();
        aVar3.f87531a = 3;
        aVar3.f87535e = (byte) (aVar3.f87535e | 1);
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        aVar3.f87532b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null buildVersion");
        }
        aVar3.f87533c = str3;
        aVar3.f87534d = C23789h.m30154h();
        aVar3.f87535e = (byte) (aVar3.f87535e | 2);
        aVar2.f87403i = aVar3.m31569a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        String str14 = Build.CPU_ABI;
        int iIntValue = 7;
        if (!TextUtils.isEmpty(str14) && (num = (Integer) C23764B.f79507f.get(str14.toLowerCase(locale))) != null) {
            iIntValue = num.intValue();
        }
        int iAvailableProcessors2 = Runtime.getRuntime().availableProcessors();
        long jM30147a2 = C23789h.m30147a(c23764b.f79509a);
        long blockSize = ((long) statFs2.getBlockSize()) * ((long) statFs2.getBlockCount());
        boolean zM30153g2 = C23789h.m30153g();
        int iM30150d2 = C23789h.m30150d();
        C25415k.a aVar4 = new C25415k.a();
        aVar4.f87423a = iIntValue;
        byte b11 = (byte) (aVar4.f87432j | 1);
        aVar4.f87432j = b11;
        if (str4 == null) {
            throw new NullPointerException("Null model");
        }
        aVar4.f87424b = str4;
        aVar4.f87425c = iAvailableProcessors2;
        aVar4.f87426d = jM30147a2;
        aVar4.f87427e = blockSize;
        aVar4.f87428f = zM30153g2;
        aVar4.f87429g = iM30150d2;
        aVar4.f87432j = (byte) (((byte) (((byte) (((byte) (((byte) (b11 | 2)) | 4)) | 8)) | 16)) | 32);
        if (str5 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        aVar4.f87430h = str5;
        if (str6 == null) {
            throw new NullPointerException("Null modelClass");
        }
        aVar4.f87431i = str6;
        aVar2.f87404j = aVar4.m31562a();
        aVar2.f87406l = 3;
        aVar2.f87407m = (byte) (aVar2.f87407m | 4);
        aVar.f87351j = aVar2.m31561a();
        C25406b c25406bM31559a = aVar.m31559a();
        C0402g c0402g = c23780s.f79549b.f1418b;
        AbstractC25403F.e eVar = c25406bM31559a.f87339k;
        if (eVar == null) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            return;
        }
        String strMo31476h = eVar.mo31476h();
        try {
            C0400e.f1414g.getClass();
            C0400e.m708f(c0402g.m717c(strMo31476h, "report"), C25914a.f89469a.m1293b(c25406bM31559a));
            File fileM717c = c0402g.m717c(strMo31476h, "start-time");
            long jMo31478j = eVar.mo31478j();
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileM717c), C0400e.f1412e);
            try {
                outputStreamWriter.write("");
                fileM717c.setLastModified(jMo31478j * 1000);
                outputStreamWriter.close();
            } catch (Throwable th2) {
                try {
                    outputStreamWriter.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        } catch (IOException unused) {
            Log.isLoggable("FirebaseCrashlytics", 3);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m30164d(long j10) {
        try {
            C0402g c0402g = this.f79606g;
            String str = ".ae" + j10;
            c0402g.getClass();
            if (new File(c0402g.f1424c, str).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m30165e() {
        NavigableSet navigableSetM710c = this.f79612m.f79549b.m710c();
        if (navigableSetM710c.isEmpty()) {
            return null;
        }
        return (String) navigableSetM710c.first();
    }

    /* JADX INFO: renamed from: f */
    public final void m30166f() {
        InputStream resourceAsStream;
        try {
            ClassLoader classLoader = C23802u.class.getClassLoader();
            String strEncodeToString = null;
            if (classLoader == null || (resourceAsStream = classLoader.getResourceAsStream("META-INF/version-control-info.textproto")) == null) {
                resourceAsStream = null;
            }
            if (resourceAsStream != null) {
                Log.isLoggable("FirebaseCrashlytics", 3);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i10 = resourceAsStream.read(bArr);
                    if (i10 == -1) {
                        break;
                    } else {
                        byteArrayOutputStream.write(bArr, 0, i10);
                    }
                }
                strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
            }
            if (strEncodeToString != null) {
                try {
                    this.f79603d.f85759e.m31282b("com.crashlytics.version-control-info", strEncodeToString);
                } catch (IllegalArgumentException e10) {
                    Context context = this.f79600a;
                    if (context != null) {
                        if ((context.getApplicationInfo().flags & 2) != 0) {
                            throw e10;
                        }
                    }
                }
            }
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m30167g(C7190F c7190f) {
        C7190F c7190f2;
        C7190F c7190fM30702a;
        C0402g c0402g = this.f79612m.f79549b.f1418b;
        boolean zIsEmpty = C0402g.m714f(c0402g.f1426e.listFiles()).isEmpty();
        C7202l<Boolean> c7202l = this.f79614o;
        if (zIsEmpty && C0402g.m714f(c0402g.f1427f.listFiles()).isEmpty() && C0402g.m714f(c0402g.f1428g.listFiles()).isEmpty()) {
            Log.isLoggable("FirebaseCrashlytics", 2);
            c7202l.m9688d(Boolean.FALSE);
            return;
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        C23767E c23767e = this.f79601b;
        if (c23767e.m30127b()) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            c7202l.m9688d(Boolean.FALSE);
            c7190fM30702a = C7204n.m9693e(Boolean.TRUE);
        } else {
            Log.isLoggable("FirebaseCrashlytics", 3);
            Log.isLoggable("FirebaseCrashlytics", 2);
            c7202l.m9688d(Boolean.TRUE);
            synchronized (c23767e.f79521c) {
                c7190f2 = c23767e.f79522d.f24506a;
            }
            AbstractC7201k abstractC7201kMo9676p = c7190f2.mo9676p(new C23798q());
            Log.isLoggable("FirebaseCrashlytics", 3);
            c7190fM30702a = C24697a.m30702a(abstractC7201kMo9676p, this.f79615p.f24506a);
        }
        c7190fM30702a.mo9677q(this.f79604e.f84182a, new C23800s(this, c7190f));
    }
}
