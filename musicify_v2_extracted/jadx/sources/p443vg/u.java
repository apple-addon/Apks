package p443vg;

import Bg.b;
import Bg.e;
import Bg.g;
import Dg.h;
import J4.P0;
import Ve.F;
import Ve.l;
import Ve.n;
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
import com.google.android.exoplayer2.C;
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
import p385sg.c;
import p443vg.C6353h;
import p462wg.i;
import p481xg.d;
import p481xg.f;
import p481xg.k;
import p481xg.m;
import p481xg.o;
import p501yg.B;
import p501yg.C6922b;
import p501yg.C6923c;
import p501yg.C6924d;
import p501yg.C6926f;
import p501yg.C6927g;
import p501yg.D;
import p501yg.E;
import p501yg.q;
import p501yg.t;
import p501yg.z;
import p521zg.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C6358m f77837s = new C6358m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f77838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f77839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A f77840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f77841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f77842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final K f77843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f77844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C6346a f77845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f77846i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f77847j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final P0 f77848k;
    public final C6357l l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final S f77849m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public D f77850n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final l<Boolean> f77851o = new l<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final l<Boolean> f77852p = new l<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final l<Void> f77853q = new l<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AtomicBoolean f77854r = new AtomicBoolean(false);

    public u(Context context, K k10, E e10, g gVar, A a10, C6346a c6346a, o oVar, f fVar, S s10, c cVar, P0 p8, C6357l c6357l, i iVar) {
        this.f77838a = context;
        this.f77843f = k10;
        this.f77839b = e10;
        this.f77844g = gVar;
        this.f77840c = a10;
        this.f77845h = c6346a;
        this.f77841d = oVar;
        this.f77846i = fVar;
        this.f77847j = cVar;
        this.f77848k = p8;
        this.l = c6357l;
        this.f77849m = s10;
        this.f77842e = iVar;
    }

    public static F a(u uVar) {
        F fC;
        uVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (File file : g.f(uVar.f77844g.f1436c.listFiles(f77837s))) {
            try {
                long j10 = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    fC = n.e(null);
                } catch (ClassNotFoundException unused) {
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    fC = n.c(new ScheduledThreadPoolExecutor(1), new CallableC6364t(uVar, j10));
                }
                arrayList.add(fC);
            } catch (NumberFormatException unused2) {
                file.getName();
            }
            file.delete();
        }
        return n.f(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0297  */
    /* JADX WARN: Code duplicated, block: B:237:0x06a6  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(boolean z10, h hVar, boolean z11) throws Throwable {
        byte b10;
        int i10;
        int i11;
        byte b11;
        String str;
        byte b12;
        String[] list;
        Object c6351f;
        InputStream inputStream;
        InputStream stream;
        int i12;
        List listB;
        int i13;
        ApplicationExitInfo next;
        int i14;
        String string;
        int i15;
        List<yg.F.a.AbstractC0896a> listUnmodifiableList;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        byte b13 = 0;
        i.a();
        ArrayList arrayList = new ArrayList(this.f77849m.f77787b.c());
        int i16 = 2;
        if (arrayList.size() <= z10) {
            Log.isLoggable("FirebaseCrashlytics", 2);
            return;
        }
        String str2 = (String) arrayList.get(z10 ? 1 : 0);
        if (z11 && hVar.b().f2868b.f2874b) {
            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f77838a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
            if (historicalProcessExitReasons.size() != 0) {
                g gVar = this.f77844g;
                f fVar = new f(gVar);
                f.a aVar = f.f83864c;
                aVar.a();
                fVar.f83866b = aVar;
                if (str2 != null) {
                    fVar.f83866b = new k(gVar.c(str2, "userlog"));
                }
                g gVar2 = this.f77844g;
                i iVar = this.f77842e;
                p481xg.h hVar2 = new p481xg.h(gVar2);
                i11 = 4;
                o oVar = new o(str2, gVar2, iVar);
                oVar.f83901d.f83905a.getReference().c(hVar2.c(str2, false));
                oVar.f83902e.f83905a.getReference().c(hVar2.c(str2, true));
                oVar.f83904g.set(hVar2.d(str2), false);
                m mVar = oVar.f83903f;
                File fileC = gVar2.c(str2, "rollouts-state");
                if (!fileC.exists() || fileC.length() == 0) {
                    i12 = 1;
                    if (fileC.exists() && fileC.delete()) {
                        fileC.getAbsolutePath();
                    }
                    listB = Collections.EMPTY_LIST;
                } else {
                    try {
                        fileInputStream2 = new FileInputStream(fileC);
                        try {
                            try {
                                listB = p481xg.h.b(C6353h.j(fileInputStream2));
                                listB.toString();
                                i12 = 1;
                                try {
                                    Log.isLoggable("FirebaseCrashlytics", 3);
                                    C6353h.b(fileInputStream2);
                                } catch (Exception unused) {
                                    p481xg.h.f(fileC);
                                    C6353h.b(fileInputStream2);
                                    listB = Collections.EMPTY_LIST;
                                }
                            } catch (Exception unused2) {
                                i12 = 1;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = fileInputStream2;
                            C6353h.b(fileInputStream);
                            throw th;
                        }
                    } catch (Exception unused3) {
                        i12 = 1;
                        fileInputStream2 = null;
                    } catch (Throwable th3) {
                        th = th3;
                        fileInputStream = null;
                        C6353h.b(fileInputStream);
                        throw th;
                    }
                }
                synchronized (mVar) {
                    mVar.f83892a.clear();
                    int size = listB.size();
                    int i17 = mVar.f83893b;
                    if (size > i17) {
                        mVar.f83892a.addAll(listB.subList(0, i17));
                    } else {
                        mVar.f83892a.addAll(listB);
                    }
                }
                S s10 = this.f77849m;
                e eVar = s10.f77787b;
                long jLastModified = eVar.f1430b.c(str2, "start-time").lastModified();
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
                            byte[] bArr = new byte[C.ROLE_FLAG_EASY_TO_READ];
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
                    C6923c.a aVar2 = new C6923c.a();
                    aVar2.f85468d = next.getImportance();
                    aVar2.f85474j = (byte) (aVar2.f85474j | 4);
                    String processName = next.getProcessName();
                    if (processName == null) {
                        throw new NullPointerException("Null processName");
                    }
                    aVar2.f85466b = processName;
                    aVar2.f85467c = next.getReason();
                    aVar2.f85474j = (byte) (aVar2.f85474j | 2);
                    aVar2.f85471g = next.getTimestamp();
                    aVar2.f85474j = (byte) (aVar2.f85474j | 32);
                    aVar2.f85465a = next.getPid();
                    aVar2.f85474j = (byte) (aVar2.f85474j | 1);
                    aVar2.f85469e = next.getPss();
                    aVar2.f85474j = (byte) (aVar2.f85474j | 8);
                    aVar2.f85470f = next.getRss();
                    aVar2.f85474j = (byte) (aVar2.f85474j | 16);
                    aVar2.f85472h = string;
                    C6923c c6923cA = aVar2.a();
                    B b14 = s10.f77786a;
                    int i19 = b14.f77747a.getResources().getConfiguration().orientation;
                    yg.l.a aVar3 = new yg.l.a();
                    aVar3.f85539b = "anr";
                    aVar3.f85538a = c6923cA.f85462g;
                    aVar3.f85544g = (byte) (aVar3.f85544g | 1);
                    if (b14.f77751e.b().f2868b.f2875c) {
                        C6346a c6346a = b14.f77749c;
                        if (c6346a.f77796c.size() > 0) {
                            ArrayList arrayList2 = new ArrayList();
                            for (C6350e c6350e : c6346a.f77796c) {
                                byte b15 = b13;
                                String str3 = c6350e.f77808a;
                                if (str3 == null) {
                                    throw new NullPointerException("Null libraryName");
                                }
                                String str4 = c6350e.f77809b;
                                if (str4 == null) {
                                    throw new NullPointerException("Null arch");
                                }
                                String str5 = c6350e.f77810c;
                                if (str5 == null) {
                                    throw new NullPointerException("Null buildId");
                                }
                                arrayList2.add(new C6924d(str4, str3, str5));
                                i19 = i19;
                                b13 = b15;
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
                    C6923c.a aVar4 = new C6923c.a();
                    aVar4.f85468d = c6923cA.f85459d;
                    byte b16 = (byte) (aVar4.f85474j | 4);
                    aVar4.f85474j = b16;
                    String str6 = c6923cA.f85457b;
                    if (str6 == null) {
                        throw new NullPointerException("Null processName");
                    }
                    aVar4.f85466b = str6;
                    aVar4.f85467c = c6923cA.f85458c;
                    aVar4.f85471g = c6923cA.f85462g;
                    aVar4.f85465a = c6923cA.f85456a;
                    aVar4.f85469e = c6923cA.f85460e;
                    aVar4.f85470f = c6923cA.f85461f;
                    aVar4.f85474j = (byte) (((byte) (((byte) (((byte) (((byte) (b16 | 2)) | 32)) | 1)) | 8)) | 16);
                    aVar4.f85472h = c6923cA.f85463h;
                    aVar4.f85473i = listUnmodifiableList;
                    C6923c c6923cA2 = aVar4.a();
                    Boolean boolValueOf = Boolean.valueOf(c6923cA2.f85459d != 100 ? i12 : b10);
                    p385sg.g gVar3 = p385sg.g.f75698a;
                    String processName2 = c6923cA2.f85457b;
                    int i20 = c6923cA2.f85456a;
                    int i21 = c6923cA2.f85459d;
                    kotlin.jvm.internal.l.g(processName2, "processName");
                    t tVarA = p385sg.g.a(gVar3, processName2, i20, i21, i13);
                    byte b17 = (byte) i12;
                    q qVarE = B.e();
                    List<yg.F.e.d.a.b.AbstractC0899a> listA = b14.a();
                    if (listA == null) {
                        throw new NullPointerException("Null binaries");
                    }
                    p501yg.n nVar = new p501yg.n(null, null, c6923cA2, qVarE, listA);
                    if (b17 != 1) {
                        StringBuilder sb2 = new StringBuilder();
                        if (b17 == 0) {
                            sb2.append(" uiOrientation");
                        }
                        throw new IllegalStateException(A3.f.d("Missing required properties:", sb2));
                    }
                    aVar3.f85540c = new p501yg.m(nVar, null, null, boolValueOf, tVarA, null, i15);
                    aVar3.f85541d = b14.b(i15);
                    p501yg.l lVarA = aVar3.a();
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    eVar.d(S.b(S.a(lVarA, fVar, oVar, Collections.EMPTY_MAP), oVar), str2, true);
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
        if (z11 && this.f77847j.d(str2)) {
            Log.isLoggable("FirebaseCrashlytics", i10);
            p385sg.e eVarA = this.f77847j.a(str2);
            File fileC2 = eVarA.c();
            yg.F.a aVarB = eVarA.b();
            if (fileC2 != null) {
                fileC2.exists();
            }
            if ((fileC2 != null && fileC2.exists()) || aVarB != null) {
                long jLastModified2 = fileC2.lastModified();
                g gVar4 = this.f77844g;
                d kVar = f.f83864c;
                if (str2 != null) {
                    kVar = new k(gVar4.c(str2, "userlog"));
                }
                File fileB = gVar4.b(str2);
                if (fileB.isDirectory()) {
                    d(jLastModified2);
                    byte[] bArrC = kVar.c();
                    File fileC3 = gVar4.c(str2, "user-data");
                    File fileC4 = gVar4.c(str2, "keys");
                    File fileC5 = gVar4.c(str2, "rollouts-state");
                    ArrayList<N> arrayList3 = new ArrayList();
                    arrayList3.add(new C6351f(bArrC, "logs_file", "logs"));
                    arrayList3.add(new I(eVarA.d(), "crash_meta_file", TtmlNode.TAG_METADATA));
                    arrayList3.add(new I(eVarA.g(), "session_meta_file", "session"));
                    arrayList3.add(new I(eVarA.e(), "app_meta_file", "app"));
                    arrayList3.add(new I(eVarA.a(), "device_meta_file", "device"));
                    arrayList3.add(new I(eVarA.f(), "os_meta_file", "os"));
                    File fileC6 = eVarA.c();
                    if (fileC6 == null || !fileC6.exists()) {
                        byte[] bArr2 = new byte[1];
                        bArr2[b10] = b10;
                        c6351f = new C6351f(bArr2, "minidump_file", "minidump");
                    } else {
                        c6351f = new I(fileC6, "minidump_file", "minidump");
                    }
                    arrayList3.add(c6351f);
                    arrayList3.add(new I(fileC3, "user_meta_file", "user"));
                    arrayList3.add(new I(fileC4, "keys_file", "keys"));
                    arrayList3.add(new I(fileC5, "rollouts_file", "rollouts"));
                    for (N n10 : arrayList3) {
                        try {
                            stream = n10.getStream();
                            if (stream != null) {
                                try {
                                    O.a(stream, new File(fileB, n10.b()));
                                } catch (IOException unused4) {
                                } catch (Throwable th4) {
                                    th = th4;
                                    inputStream = stream;
                                    C6353h.c(inputStream);
                                    throw th;
                                }
                            }
                        } catch (IOException unused5) {
                            stream = null;
                        } catch (Throwable th5) {
                            th = th5;
                            inputStream = null;
                        }
                        C6353h.c(stream);
                    }
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    S s11 = this.f77849m;
                    s11.getClass();
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        C6927g c6927gA = ((N) it2.next()).a();
                        if (c6927gA != null) {
                            arrayList4.add(c6927gA);
                        }
                    }
                    List listUnmodifiableList2 = Collections.unmodifiableList(arrayList4);
                    if (listUnmodifiableList2 == null) {
                        throw new NullPointerException("Null files");
                    }
                    C6926f c6926f = new C6926f(listUnmodifiableList2, null);
                    e eVar2 = s11.f77787b;
                    g gVar5 = eVar2.f1430b;
                    File fileC7 = gVar5.c(str2, "report");
                    fileC7.toString();
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    String strD = eVar2.f1432d.d(str2);
                    try {
                        a aVar5 = e.f1426g;
                        String strE = e.e(fileC7);
                        aVar5.getClass();
                        C6922b.a aVarM = a.i(strE).m();
                        aVarM.f85453j = null;
                        aVarM.f85454k = c6926f;
                        C6922b c6922bA = aVarM.a();
                        if (aVarB != null) {
                            C6922b.a aVarM2 = c6922bA.m();
                            aVarM2.l = aVarB;
                            c6922bA = aVarM2.a();
                        }
                        e.f(new File(gVar5.f1440g, str2), a.f87518a.b(c6922bA.n(strD)));
                    } catch (IOException unused6) {
                        Objects.toString(fileC7);
                    }
                    kVar.d();
                }
            }
        }
        if (z10 != 0) {
            b11 = b10;
            str = (String) arrayList.get(b11);
        } else {
            b11 = b10;
            this.l.e(null);
            str = null;
        }
        S s12 = this.f77849m;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        e eVar3 = s12.f77787b;
        g gVar6 = eVar3.f1430b;
        gVar6.a(".com.google.firebase.crashlytics");
        gVar6.a(".com.google.firebase.crashlytics-ndk");
        if (!gVar6.f1434a.isEmpty()) {
            gVar6.a(".com.google.firebase.crashlytics.files.v1");
            final String str7 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file = gVar6.f1435b;
            if (file.exists() && (list = file.list(new FilenameFilter() { // from class: Bg.f
                @Override // java.io.FilenameFilter
                public final boolean accept(File file2, String str8) {
                    return str8.startsWith(str7);
                }
            })) != null) {
                int length = list.length;
                for (int i22 = b11; i22 < length; i22++) {
                    gVar6.a(list[i22]);
                }
            }
        }
        NavigableSet<String> navigableSetC = eVar3.c();
        if (str != null) {
            navigableSetC.remove(str);
        }
        if (navigableSetC.size() > 8) {
            while (navigableSetC.size() > 8) {
                String str8 = (String) navigableSetC.last();
                Log.isLoggable("FirebaseCrashlytics", 3);
                g.e(new File(gVar6.f1437d, str8));
                navigableSetC.remove(str8);
            }
        }
        for (String str9 : navigableSetC) {
            Log.isLoggable("FirebaseCrashlytics", 2);
            b bVar = e.f1428i;
            File file2 = new File(gVar6.f1437d, str9);
            file2.mkdirs();
            List listF = g.f(file2.listFiles(bVar));
            if (listF.isEmpty()) {
                Log.isLoggable("FirebaseCrashlytics", 2);
            } else {
                Collections.sort(listF);
                ArrayList arrayList5 = new ArrayList();
                Iterator it3 = listF.iterator();
                boolean z12 = b11;
                while (true) {
                    boolean zHasNext = it3.hasNext();
                    a aVar6 = e.f1426g;
                    if (!zHasNext) {
                        if (!arrayList5.isEmpty()) {
                            String strD2 = new p481xg.h(gVar6).d(str9);
                            String strD3 = eVar3.f1432d.d(str9);
                            File fileC8 = gVar6.c(str9, "report");
                            try {
                                String strE2 = e.e(fileC8);
                                aVar6.getClass();
                                C6922b c6922bN = a.i(strE2).o(z12, strD2, jCurrentTimeMillis).n(strD3);
                                if (c6922bN.f85442k == null) {
                                    throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                                }
                                C6922b.a aVarM3 = c6922bN.m();
                                yg.h.a aVarM4 = c6922bN.f85442k.m();
                                aVarM4.f85505k = arrayList5;
                                aVarM3.f85453j = aVarM4.a();
                                C6922b c6922bA2 = aVarM3.a();
                                yg.F.e eVar4 = c6922bA2.f85442k;
                                if (eVar4 != null) {
                                    try {
                                        Log.isLoggable("FirebaseCrashlytics", 3);
                                        e.f(z12 != 0 ? new File(gVar6.f1439f, eVar4.h()) : new File(gVar6.f1438e, eVar4.h()), a.f87518a.b(c6922bA2));
                                        break;
                                    } catch (IOException unused7) {
                                        Objects.toString(fileC8);
                                        break;
                                    }
                                }
                            } catch (IOException unused8) {
                            }
                            Objects.toString(fileC8);
                            break;
                            break;
                        }
                    } else {
                        File file3 = (File) it3.next();
                        try {
                            String strE3 = e.e(file3);
                            aVar6.getClass();
                            try {
                                JsonReader jsonReader = new JsonReader(new StringReader(strE3));
                                try {
                                    p501yg.l lVarE = a.e(jsonReader);
                                    jsonReader.close();
                                    arrayList5.add(lVarE);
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
                g.e(new File(gVar6.f1437d, str9));
            }
            g.e(new File(gVar6.f1437d, str9));
        }
        Dg.d.b bVar2 = eVar3.f1431c.b().f2867a;
        ArrayList arrayListB = eVar3.b();
        int size2 = arrayListB.size();
        int i23 = i11;
        if (size2 <= i23) {
            return;
        }
        Iterator it4 = arrayListB.subList(i23, size2).iterator();
        while (it4.hasNext()) {
            ((File) it4.next()).delete();
        }
    }

    public final void c(final String str, Boolean bool) {
        Integer num;
        final Map mapUnmodifiableMap;
        final List listUnmodifiableList;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        Log.isLoggable("FirebaseCrashlytics", 3);
        Locale locale = Locale.US;
        K k10 = this.f77843f;
        C6346a c6346a = this.f77845h;
        p501yg.C c10 = new p501yg.C(k10.f77777c, c6346a.f77799f, c6346a.f77800g, ((C6348c) k10.c()).f77805a, (c6346a.f77797d != null ? F.APP_STORE : F.DEVELOPER).getId(), c6346a.f77801h);
        String str2 = Build.VERSION.RELEASE;
        String str3 = Build.VERSION.CODENAME;
        E e10 = new E(C6353h.h());
        Context context = this.f77838a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        int iOrdinal = C6353h.a.a().ordinal();
        String str4 = Build.MODEL;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jA = C6353h.a(context);
        boolean zG = C6353h.g();
        int iD = C6353h.d();
        String str5 = Build.MANUFACTURER;
        String str6 = Build.PRODUCT;
        this.f77847j.c(str, jCurrentTimeMillis, new B(c10, e10, new D(iOrdinal, iAvailableProcessors, jA, blockCount, zG, iD)));
        if (bool.booleanValue() && str != null) {
            final o oVar = this.f77841d;
            synchronized (oVar.f83900c) {
                oVar.f83900c = str;
                p481xg.e reference = oVar.f83901d.f83905a.getReference();
                synchronized (reference) {
                    mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(reference.f83861a));
                }
                m mVar = oVar.f83903f;
                synchronized (mVar) {
                    listUnmodifiableList = Collections.unmodifiableList(new ArrayList(mVar.f83892a));
                }
                oVar.f83899b.f82339b.a(new Runnable() { // from class: xg.n
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        o oVar2 = oVar;
                        String reference2 = oVar2.f83904g.getReference();
                        String str7 = str;
                        h hVar = oVar2.f83898a;
                        if (reference2 != null) {
                            hVar.h(str7, oVar2.f83904g.getReference());
                        }
                        Map<String, String> map = mapUnmodifiableMap;
                        if (!map.isEmpty()) {
                            hVar.g(str7, map, false);
                        }
                        List list = listUnmodifiableList;
                        if (list.isEmpty()) {
                            return;
                        }
                        File fileC = hVar.f83868a.c(str7, "rollouts-state");
                        if (list.isEmpty()) {
                            if (fileC.exists() && fileC.delete()) {
                                fileC.getAbsolutePath();
                                return;
                            }
                            return;
                        }
                        BufferedWriter bufferedWriter = null;
                        try {
                            try {
                                String strE = h.e(list);
                                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileC), h.f83867b));
                                try {
                                    bufferedWriter2.write(strE);
                                    bufferedWriter2.flush();
                                    C6353h.b(bufferedWriter2);
                                } catch (Exception unused) {
                                    bufferedWriter = bufferedWriter2;
                                    h.f(fileC);
                                    C6353h.b(bufferedWriter);
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedWriter = bufferedWriter2;
                                    C6353h.b(bufferedWriter);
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
        f fVar = this.f77846i;
        fVar.f83866b.a();
        fVar.f83866b = f.f83864c;
        if (str != null) {
            fVar.f83866b = new k(fVar.f83865a.c(str, "userlog"));
        }
        this.l.e(str);
        S s10 = this.f77849m;
        B b10 = s10.f77786a;
        Charset charset = p501yg.F.f85287a;
        C6922b.a aVar = new C6922b.a();
        aVar.f85444a = "19.4.1";
        C6346a c6346a2 = b10.f77749c;
        String str7 = c6346a2.f77794a;
        if (str7 == null) {
            throw new NullPointerException("Null gmpAppId");
        }
        aVar.f85445b = str7;
        K k11 = b10.f77748b;
        String str8 = ((C6348c) k11.c()).f77805a;
        if (str8 == null) {
            throw new NullPointerException("Null installationUuid");
        }
        aVar.f85447d = str8;
        aVar.f85448e = ((C6348c) k11.c()).f77806b;
        aVar.f85449f = ((C6348c) k11.c()).f77807c;
        String str9 = c6346a2.f77799f;
        if (str9 == null) {
            throw new NullPointerException("Null buildVersion");
        }
        aVar.f85451h = str9;
        String str10 = c6346a2.f77800g;
        if (str10 == null) {
            throw new NullPointerException("Null displayVersion");
        }
        aVar.f85452i = str10;
        aVar.f85446c = 4;
        aVar.f85455m = (byte) (aVar.f85455m | 1);
        yg.h.a aVar2 = new yg.h.a();
        aVar2.f85500f = false;
        byte b11 = (byte) (aVar2.f85506m | 2);
        aVar2.f85498d = jCurrentTimeMillis;
        aVar2.f85506m = (byte) (b11 | 1);
        if (str == null) {
            throw new NullPointerException("Null identifier");
        }
        aVar2.f85496b = str;
        String str11 = B.f77746g;
        if (str11 == null) {
            throw new NullPointerException("Null generator");
        }
        aVar2.f85495a = str11;
        String str12 = k11.f77777c;
        if (str12 == null) {
            throw new NullPointerException("Null identifier");
        }
        String str13 = ((C6348c) k11.c()).f77805a;
        p385sg.d dVar = c6346a2.f77801h;
        aVar2.f85501g = new p501yg.i(str12, str9, str10, str13, dVar.a().f75696a, dVar.a().f75697b);
        z.a aVar3 = new z.a();
        aVar3.f85630a = 3;
        aVar3.f85634e = (byte) (aVar3.f85634e | 1);
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        aVar3.f85631b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null buildVersion");
        }
        aVar3.f85632c = str3;
        aVar3.f85633d = C6353h.h();
        aVar3.f85634e = (byte) (aVar3.f85634e | 2);
        aVar2.f85503i = aVar3.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        String str14 = Build.CPU_ABI;
        int iIntValue = 7;
        if (!TextUtils.isEmpty(str14) && (num = (Integer) B.f77745f.get(str14.toLowerCase(locale))) != null) {
            iIntValue = num.intValue();
        }
        int iAvailableProcessors2 = Runtime.getRuntime().availableProcessors();
        long jA2 = C6353h.a(b10.f77747a);
        long blockSize = ((long) statFs2.getBlockSize()) * ((long) statFs2.getBlockCount());
        boolean zG2 = C6353h.g();
        int iD2 = C6353h.d();
        yg.k.a aVar4 = new yg.k.a();
        aVar4.f85522a = iIntValue;
        byte b12 = (byte) (aVar4.f85531j | 1);
        aVar4.f85531j = b12;
        if (str4 == null) {
            throw new NullPointerException("Null model");
        }
        aVar4.f85523b = str4;
        aVar4.f85524c = iAvailableProcessors2;
        aVar4.f85525d = jA2;
        aVar4.f85526e = blockSize;
        aVar4.f85527f = zG2;
        aVar4.f85528g = iD2;
        aVar4.f85531j = (byte) (((byte) (((byte) (((byte) (((byte) (b12 | 2)) | 4)) | 8)) | 16)) | 32);
        if (str5 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        aVar4.f85529h = str5;
        if (str6 == null) {
            throw new NullPointerException("Null modelClass");
        }
        aVar4.f85530i = str6;
        aVar2.f85504j = aVar4.a();
        aVar2.l = 3;
        aVar2.f85506m = (byte) (aVar2.f85506m | 4);
        aVar.f85453j = aVar2.a();
        C6922b c6922bA = aVar.a();
        g gVar = s10.f77787b.f1430b;
        yg.F.e eVar = c6922bA.f85442k;
        if (eVar == null) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            return;
        }
        String strH = eVar.h();
        try {
            e.f1426g.getClass();
            e.f(gVar.c(strH, "report"), a.f87518a.b(c6922bA));
            File fileC = gVar.c(strH, "start-time");
            long j10 = eVar.j();
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileC), e.f1424e);
            try {
                outputStreamWriter.write("");
                fileC.setLastModified(j10 * 1000);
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

    public final void d(long j10) {
        try {
            g gVar = this.f77844g;
            String str = ".ae" + j10;
            gVar.getClass();
            if (new File(gVar.f1436c, str).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException unused) {
        }
    }

    public final String e() {
        NavigableSet navigableSetC = this.f77849m.f77787b.c();
        if (navigableSetC.isEmpty()) {
            return null;
        }
        return (String) navigableSetC.first();
    }

    public final void f() {
        InputStream resourceAsStream;
        try {
            ClassLoader classLoader = u.class.getClassLoader();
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
                    this.f77841d.f83902e.b("com.crashlytics.version-control-info", strEncodeToString);
                } catch (IllegalArgumentException e10) {
                    Context context = this.f77838a;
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

    public final void g(F f10) {
        F f11;
        F fA;
        g gVar = this.f77849m.f77787b.f1430b;
        boolean zIsEmpty = g.f(gVar.f1438e.listFiles()).isEmpty();
        l<Boolean> lVar = this.f77851o;
        if (zIsEmpty && g.f(gVar.f1439f.listFiles()).isEmpty() && g.f(gVar.f1440g.listFiles()).isEmpty()) {
            Log.isLoggable("FirebaseCrashlytics", 2);
            lVar.d(Boolean.FALSE);
            return;
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        E e10 = this.f77839b;
        if (e10.b()) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            lVar.d(Boolean.FALSE);
            fA = n.e(Boolean.TRUE);
        } else {
            Log.isLoggable("FirebaseCrashlytics", 3);
            Log.isLoggable("FirebaseCrashlytics", 2);
            lVar.d(Boolean.TRUE);
            synchronized (e10.f77759c) {
                f11 = e10.f77760d.f24187a;
            }
            Ve.k kVarP = f11.p(new C6362q());
            Log.isLoggable("FirebaseCrashlytics", 3);
            fA = p462wg.a.a(kVarP, this.f77852p.f24187a);
        }
        fA.q(this.f77842e.f82338a, new C6363s(this, f10));
    }
}
