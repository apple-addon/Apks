package Re;

import android.app.job.JobScheduler;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apple.android.music.playback.model.PlaybackSource;
import com.google.android.gms.internal.measurement.C4697t5;
import com.google.android.gms.internal.measurement.C4720x0;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1997w1 f17637c;

    public /* synthetic */ T0(InterfaceC1997w1 interfaceC1997w1, Object obj, int i10) {
        this.f17635a = i10;
        this.f17636b = obj;
        this.f17637c = interfaceC1997w1;
    }

    /* JADX WARN: Code duplicated, block: B:139:0x034f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0350 A[Catch: NotFoundException -> 0x0355, TRY_LEAVE, TryCatch #0 {NotFoundException -> 0x0355, blocks: (B:137:0x033d, B:140:0x0350), top: B:377:0x033d }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0363  */
    /* JADX WARN: Code duplicated, block: B:147:0x0369  */
    /* JADX WARN: Code duplicated, block: B:148:0x0375  */
    /* JADX WARN: Code duplicated, block: B:151:0x037f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0392  */
    /* JADX WARN: Code duplicated, block: B:156:0x0396  */
    /* JADX WARN: Code duplicated, block: B:157:0x039d  */
    /* JADX WARN: Code duplicated, block: B:160:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:162:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:164:0x0401  */
    /* JADX WARN: Code duplicated, block: B:165:0x040a  */
    /* JADX WARN: Code duplicated, block: B:168:0x0432  */
    /* JADX WARN: Code duplicated, block: B:174:0x046f  */
    /* JADX WARN: Code duplicated, block: B:177:0x047e  */
    /* JADX WARN: Code duplicated, block: B:180:0x048d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x048f  */
    /* JADX WARN: Code duplicated, block: B:183:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:186:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:223:0x059e  */
    /* JADX WARN: Code duplicated, block: B:226:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:232:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:233:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:235:0x060d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:239:0x0621  */
    /* JADX WARN: Code duplicated, block: B:241:0x062f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:249:0x0651  */
    /* JADX WARN: Code duplicated, block: B:254:0x0670 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:264:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:265:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:267:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:269:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:273:0x0701  */
    /* JADX WARN: Code duplicated, block: B:276:0x071d  */
    /* JADX WARN: Code duplicated, block: B:281:0x0736  */
    /* JADX WARN: Code duplicated, block: B:283:0x073c  */
    /* JADX WARN: Code duplicated, block: B:285:0x0747  */
    /* JADX WARN: Code duplicated, block: B:288:0x0759  */
    /* JADX WARN: Code duplicated, block: B:291:0x076f  */
    /* JADX WARN: Code duplicated, block: B:295:0x077b  */
    /* JADX WARN: Code duplicated, block: B:298:0x078b  */
    /* JADX WARN: Code duplicated, block: B:301:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:303:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:306:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:307:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:309:0x0803  */
    /* JADX WARN: Code duplicated, block: B:311:0x081f  */
    /* JADX WARN: Code duplicated, block: B:312:0x082d  */
    /* JADX WARN: Code duplicated, block: B:315:0x083e  */
    /* JADX WARN: Code duplicated, block: B:320:0x08aa  */
    /* JADX WARN: Code duplicated, block: B:329:0x08f1  */
    /* JADX WARN: Code duplicated, block: B:332:0x0901  */
    /* JADX WARN: Code duplicated, block: B:333:0x0904  */
    /* JADX WARN: Code duplicated, block: B:335:0x090c  */
    /* JADX WARN: Code duplicated, block: B:336:0x090f  */
    /* JADX WARN: Code duplicated, block: B:338:0x0917  */
    /* JADX WARN: Code duplicated, block: B:340:0x0921  */
    /* JADX WARN: Code duplicated, block: B:343:0x0929  */
    /* JADX WARN: Code duplicated, block: B:345:0x092c  */
    /* JADX WARN: Code duplicated, block: B:346:0x0932  */
    /* JADX WARN: Code duplicated, block: B:348:0x0936  */
    /* JADX WARN: Code duplicated, block: B:352:0x096b  */
    /* JADX WARN: Code duplicated, block: B:354:0x0979  */
    /* JADX WARN: Code duplicated, block: B:355:0x097b  */
    /* JADX WARN: Code duplicated, block: B:357:0x097e  */
    /* JADX WARN: Code duplicated, block: B:359:0x09b0  */
    /* JADX WARN: Code duplicated, block: B:362:0x09c8  */
    /* JADX WARN: Code duplicated, block: B:366:0x09dd  */
    /* JADX WARN: Code duplicated, block: B:377:0x033d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:398:0x065b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:399:? A[LOOP:0: B:247:0x064b->B:399:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:403:0x0392 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0187 A[Catch: NameNotFoundException -> 0x01af, TryCatch #7 {NameNotFoundException -> 0x01af, blocks: (B:45:0x017c, B:47:0x0187, B:49:0x0193), top: B:389:0x017c }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0193 A[Catch: NameNotFoundException -> 0x01af, TRY_LEAVE, TryCatch #7 {NameNotFoundException -> 0x01af, blocks: (B:45:0x017c, B:47:0x0187, B:49:0x0193), top: B:389:0x017c }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0198  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a6  */
    /* JADX WARN: Instruction removed from duplicated block: B:165:0x040a, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String string;
        String str2;
        String str3;
        PackageInfo packageInfo;
        CharSequence applicationLabel;
        String str4;
        Integer numValueOf;
        String[] stringArray;
        C2013z2 c2013z2;
        C1947m0 c1947m0;
        C1957o0 c1957o0;
        String strP;
        boolean zIsEmpty;
        C1931j c1931j;
        int i10;
        AtomicInteger atomicInteger;
        S<Boolean> s10;
        boolean z10;
        C2007y1 c2007y1S;
        A1 a1O;
        A1 a1O2;
        A1 a10;
        I1 i11;
        C2007y1 c2007y1;
        boolean z11;
        A1 a1O3;
        A1 a1O4;
        R0 r10;
        Bundle bundle;
        Boolean boolC;
        boolean z12;
        I1 i12;
        Bundle bundle2;
        C2005y c2005yA;
        Iterator<A1> it;
        Boolean boolQ;
        boolean zBooleanValue;
        C2006y0 c2006y0;
        long jA;
        long j10;
        t4 t4Var;
        boolean zIsEmpty2;
        A0 a11;
        String strQ;
        String string2;
        String str5;
        Boolean boolValueOf;
        boolean zI;
        SharedPreferences sharedPreferences;
        boolean zContains;
        C1931j c1931j2;
        Boolean boolQ2;
        boolean z13;
        C1892b0 c1892b0O;
        C1892b0 c1892b0O2;
        boolean z14;
        long jMax;
        Context context;
        Bundle bundle3;
        int i13;
        IntentFilter intentFilter;
        R0 r11;
        Iterator<String> it2;
        String string3;
        String string4;
        switch (this.f17635a) {
            case 0:
                R0 r12 = (R0) this.f17637c;
                O0 o10 = r12.f17601k;
                R0.h(o10);
                o10.g();
                A a12 = new A(r12);
                a12.i();
                r12.f17580X = a12;
                G1 g10 = (G1) this.f17636b;
                long j11 = g10.f17278f;
                C1892b0 c1892b0 = new C1892b0(r12);
                c1892b0.f17713M = 0L;
                c1892b0.f17714Q = null;
                c1892b0.f17721j = j11;
                c1892b0.o();
                r12.f17581Y = c1892b0;
                C1907e0 c1907e0 = new C1907e0(r12);
                c1907e0.o();
                r12.f17578V = c1907e0;
                K2 k10 = new K2(r12);
                k10.o();
                r12.f17579W = k10;
                o4 o4Var = r12.f17602x;
                if (o4Var.f18207b) {
                    throw new IllegalStateException("Can't initialize twice");
                }
                o4Var.g();
                SecureRandom secureRandom = new SecureRandom();
                long jNextLong = secureRandom.nextLong();
                if (jNextLong == 0) {
                    jNextLong = secureRandom.nextLong();
                    if (jNextLong == 0) {
                        o4Var.j().f17994j.b("Utils falling back to Random for random id");
                    }
                }
                o4Var.f18045d.set(jNextLong);
                o4Var.f18141a.f17598h0.incrementAndGet();
                o4Var.f18207b = true;
                C2001x0 c2001x0 = r12.f17597h;
                if (c2001x0.f18207b) {
                    throw new IllegalStateException("Can't initialize twice");
                }
                SharedPreferences sharedPreferences2 = c2001x0.f18141a.f17583a.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
                c2001x0.f18197c = sharedPreferences2;
                boolean z15 = sharedPreferences2.getBoolean("has_been_opened", false);
                c2001x0.f18189U = z15;
                if (!z15) {
                    SharedPreferences.Editor editorEdit = c2001x0.f18197c.edit();
                    editorEdit.putBoolean("has_been_opened", true);
                    editorEdit.apply();
                }
                c2001x0.f18200f = new B0(c2001x0, Math.max(0L, I.f17357d.a(null).longValue()));
                c2001x0.f18141a.f17598h0.incrementAndGet();
                c2001x0.f18207b = true;
                C1892b0 c1892b1 = r12.f17581Y;
                if (c1892b1.f17900b) {
                    throw new IllegalStateException("Can't initialize twice");
                }
                R0 r13 = c1892b1.f18141a;
                Context context2 = r13.f17583a;
                String strA = r13.f17577U;
                String packageName = context2.getPackageName();
                Context context3 = r13.f17583a;
                PackageManager packageManager = context3.getPackageManager();
                String str6 = "";
                String installerPackageName = PlaybackSource.UNKNOWN;
                String str7 = "Unknown";
                int i14 = Integer.MIN_VALUE;
                if (packageManager != null) {
                    try {
                        installerPackageName = packageManager.getInstallerPackageName(packageName);
                    } catch (IllegalArgumentException unused) {
                        c1892b1.j().f17991f.a(C1947m0.m(packageName), "Error retrieving app installer package name. appId");
                    }
                    String str8 = installerPackageName;
                    try {
                        if (str8 == null) {
                            str8 = "manual_install";
                        } else {
                            if ("com.android.vending".equals(str8)) {
                                str = "";
                            }
                            packageInfo = packageManager.getPackageInfo(context3.getPackageName(), 0);
                            if (packageInfo != null) {
                                applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                                if (!TextUtils.isEmpty(applicationLabel)) {
                                    string = applicationLabel.toString();
                                } else {
                                    string = "Unknown";
                                }
                                try {
                                    str4 = packageInfo.versionName;
                                    try {
                                        i14 = packageInfo.versionCode;
                                        str7 = str4;
                                    } catch (PackageManager.NameNotFoundException unused2) {
                                        str7 = str4;
                                        c1892b1.j().f17991f.c("Error retrieving package info. appId, appName", C1947m0.m(packageName), string);
                                    }
                                } catch (PackageManager.NameNotFoundException unused3) {
                                }
                            } else {
                                string = "Unknown";
                            }
                            str2 = str;
                            str3 = str7;
                        }
                        packageInfo = packageManager.getPackageInfo(context3.getPackageName(), 0);
                        if (packageInfo != null) {
                            applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                            if (!TextUtils.isEmpty(applicationLabel)) {
                                string = applicationLabel.toString();
                            } else {
                                string = "Unknown";
                            }
                            str4 = packageInfo.versionName;
                            i14 = packageInfo.versionCode;
                            str7 = str4;
                        } else {
                            string = "Unknown";
                        }
                    } catch (PackageManager.NameNotFoundException unused4) {
                        string = "Unknown";
                    }
                    str = str8;
                    str2 = str;
                    str3 = str7;
                    break;
                } else {
                    c1892b1.j().f17991f.a(C1947m0.m(packageName), "PackageManager is null, app identity information might be inaccurate. appId");
                    packageManager = packageManager;
                    str2 = PlaybackSource.UNKNOWN;
                    str3 = "Unknown";
                    string = str3;
                }
                int i15 = i14;
                c1892b1.f17715c = packageName;
                c1892b1.f17718f = str2;
                c1892b1.f17716d = str3;
                c1892b1.f17717e = i15;
                c1892b1.f17719g = string;
                c1892b1.f17720h = 0L;
                String str9 = r13.f17585b;
                boolean z16 = !TextUtils.isEmpty(str9) && "am".equals(r13.f17587c);
                int iM = r13.m();
                if (iM == 0) {
                    c1892b1.j().f17987H.b("App measurement collection enabled");
                } else if (iM == 1) {
                    c1892b1.j().f17996x.b("App measurement deactivated via the manifest");
                } else if (iM == 3) {
                    c1892b1.j().f17996x.b("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                } else if (iM == 4) {
                    c1892b1.j().f17996x.b("App measurement disabled via the manifest");
                } else if (iM == 6) {
                    c1892b1.j().l.b("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                } else if (iM == 7) {
                    c1892b1.j().f17996x.b("App measurement disabled via the global data collection setting");
                } else if (iM != 8) {
                    c1892b1.j().f17996x.b("App measurement disabled");
                    c1892b1.j().f17992g.b("Invalid scion state in identity");
                } else {
                    c1892b1.j().f17996x.b("App measurement disabled due to denied storage consent");
                }
                boolean z17 = iM == 0;
                c1892b1.f17724y = "";
                c1892b1.f17711H = "";
                if (z16) {
                    c1892b1.f17711H = str9;
                }
                try {
                    C5538m.h(context3);
                    Resources resources = context3.getResources();
                    int identifier = resources.getIdentifier("google_app_id", "string", !TextUtils.isEmpty(strA) ? strA : M0.a(context3));
                    if (identifier == 0) {
                        string3 = null;
                    } else {
                        try {
                            string3 = resources.getString(identifier);
                        } catch (Resources.NotFoundException unused5) {
                            string3 = null;
                        }
                    }
                    if (!TextUtils.isEmpty(string3)) {
                        str6 = string3;
                    }
                    c1892b1.f17724y = str6;
                    if (!TextUtils.isEmpty(string3)) {
                        C5538m.h(context3);
                        Resources resources2 = context3.getResources();
                        if (TextUtils.isEmpty(strA)) {
                            strA = M0.a(context3);
                        }
                        int identifier2 = resources2.getIdentifier("admob_app_id", "string", strA);
                        if (identifier2 == 0) {
                            string4 = null;
                        } else {
                            try {
                                string4 = resources2.getString(identifier2);
                            } catch (Resources.NotFoundException unused6) {
                                string4 = null;
                            }
                        }
                        c1892b1.f17711H = string4;
                    }
                    if (z17) {
                        c1892b1.j().f17987H.c("App measurement enabled for app package, google app id", c1892b1.f17715c, TextUtils.isEmpty(c1892b1.f17724y) ? c1892b1.f17711H : c1892b1.f17724y);
                    }
                    break;
                } catch (IllegalStateException e10) {
                    c1892b1.j().f17991f.c("Fetching Google App Id failed with exception. appId", C1947m0.m(packageName), e10);
                }
                List<String> listAsList = null;
                c1892b1.f17722k = null;
                C1931j c1931j3 = r13.f17595g;
                c1931j3.getClass();
                C5538m.e("analytics.safelisted_events");
                Bundle bundleL = c1931j3.l();
                if (bundleL != null) {
                    if (bundleL.containsKey("analytics.safelisted_events")) {
                        numValueOf = Integer.valueOf(bundleL.getInt("analytics.safelisted_events"));
                    }
                    if (numValueOf != null) {
                        try {
                            stringArray = c1931j3.f18141a.f17583a.getResources().getStringArray(numValueOf.intValue());
                            if (stringArray == null) {
                                listAsList = Arrays.asList(stringArray);
                                break;
                            }
                        } catch (Resources.NotFoundException e11) {
                            c1931j3.j().f17991f.a(e11, "Failed to load string array from metadata: resource not found");
                        }
                    }
                    if (listAsList == null) {
                        c1892b1.f17722k = listAsList;
                    } else if (listAsList.isEmpty()) {
                        c1892b1.j().l.b("Safelisted event list is empty. Ignoring");
                    } else {
                        it2 = listAsList.iterator();
                        do {
                            if (it2.hasNext()) {
                                c1892b1.f17722k = listAsList;
                            }
                        } while (c1892b1.e().f0("safelisted event", it2.next()));
                    }
                    if (packageManager != null) {
                        c1892b1.f17723x = p423ue.a.i(context3) ? 1 : 0;
                    } else {
                        c1892b1.f17723x = 0;
                    }
                    c1892b1.f18141a.f17598h0.incrementAndGet();
                    c1892b1.f17900b = true;
                    c2013z2 = new C2013z2(r12);
                    c2013z2.o();
                    r12.f17582Z = c2013z2;
                    if (!c2013z2.f17900b) {
                        throw new IllegalStateException("Can't initialize twice");
                    }
                    c2013z2.f18244c = (JobScheduler) c2013z2.f18141a.f17583a.getSystemService("jobscheduler");
                    c2013z2.f18141a.f17598h0.incrementAndGet();
                    c2013z2.f17900b = true;
                    c1947m0 = r12.f17600j;
                    R0.h(c1947m0);
                    c1957o0 = c1947m0.f17996x;
                    c1957o0.a(118003L, "App measurement initialized, version");
                    R0.h(c1947m0);
                    c1957o0.b("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                    strP = c1892b0.p();
                    zIsEmpty = TextUtils.isEmpty(r12.f17585b);
                    c1931j = r12.f17595g;
                    if (zIsEmpty) {
                        if (o4Var.k0(strP, c1931j.f17897c)) {
                            R0.h(c1947m0);
                            c1957o0.b("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                        } else {
                            R0.h(c1947m0);
                            c1957o0.b("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app " + strP);
                        }
                    }
                    R0.h(c1947m0);
                    c1947m0.f17997y.b("Debug-level message logging enabled");
                    i10 = r12.f17594f0;
                    atomicInteger = r12.f17598h0;
                    if (i10 != atomicInteger.get()) {
                        R0.h(c1947m0);
                        c1947m0.f17991f.c("Not all components initialized", Integer.valueOf(r12.f17594f0), Integer.valueOf(atomicInteger.get()));
                    }
                    r12.f17584a0 = true;
                    C4720x0 c4720x0 = g10.f17279g;
                    O0 o11 = r12.f17601k;
                    R0.h(o11);
                    o11.g();
                    s10 = I.f17329Q0;
                    if (c1931j.r(null, s10) || r12.r().q() != com.google.android.gms.internal.measurement.S1.b.CLIENT_UPLOAD_ELIGIBLE) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    C4697t5.a();
                    if (c1931j.r(null, I.f17339V0)) {
                        R0.g(o4Var);
                        o4Var.g();
                        if (o4Var.q0() == 1) {
                            R0.g(o4Var);
                            o4Var.g();
                            intentFilter = new IntentFilter();
                            intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                            r11 = o4Var.f18141a;
                            if (r11.f17595g.r(null, s10)) {
                                intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                            }
                            p235l2.a.c(r11.f17583a, new q4(r11), intentFilter, null, 2);
                            o4Var.j().f17997y.b("Registered app receiver");
                        } else if (z10) {
                            R0.g(o4Var);
                            o4Var.g();
                            intentFilter = new IntentFilter();
                            intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                            r11 = o4Var.f18141a;
                            if (r11.f17595g.r(null, s10)) {
                                intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                            }
                            p235l2.a.c(r11.f17583a, new q4(r11), intentFilter, null, 2);
                            o4Var.j().f17997y.b("Registered app receiver");
                        }
                    } else if (z10) {
                        R0.g(o4Var);
                        o4Var.g();
                        intentFilter = new IntentFilter();
                        intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                        r11 = o4Var.f18141a;
                        if (r11.f17595g.r(null, s10)) {
                            intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                        }
                        p235l2.a.c(r11.f17583a, new q4(r11), intentFilter, null, 2);
                        o4Var.j().f17997y.b("Registered app receiver");
                    }
                    if (z10) {
                        r12.r().p(I.f17300C.a(null).longValue());
                    }
                    R0.g(c2001x0);
                    c2007y1S = c2001x0.s();
                    a1O = c1931j.o("google_analytics_default_allow_ad_storage", false);
                    a1O2 = c1931j.o("google_analytics_default_allow_analytics_storage", false);
                    a10 = A1.UNINITIALIZED;
                    i11 = r12.f17574M;
                    if ((a1O == a10 || a1O2 != a10) && C2007y1.h(-10, c2001x0.q().getInt("consent_source", 100))) {
                        EnumMap enumMap = new EnumMap(C2007y1.a.class);
                        enumMap.put(C2007y1.a.AD_STORAGE, a1O);
                        enumMap.put(C2007y1.a.ANALYTICS_STORAGE, a1O2);
                        c2007y1 = new C2007y1(enumMap, -10);
                        z11 = false;
                    } else {
                        if (TextUtils.isEmpty(r12.o().q()) || !((i13 = c2007y1S.f18230b) == 0 || i13 == 30 || i13 == 10 || i13 == 30 || i13 == 30 || i13 == 40)) {
                            z11 = false;
                            if (TextUtils.isEmpty(r12.o().q()) && c4720x0 != null && (bundle3 = c4720x0.f53923g) != null && C2007y1.h(30, c2001x0.q().getInt("consent_source", 100))) {
                                c2007y1 = C2007y1.b(30, bundle3);
                                Iterator<A1> it3 = c2007y1.f18229a.values().iterator();
                                do {
                                    if (it3.hasNext()) {
                                    }
                                } while (it3.next() == A1.UNINITIALIZED);
                            }
                        } else {
                            R0.e(i11);
                            z11 = false;
                            i11.t(new C2007y1(-10), false);
                        }
                        c2007y1 = null;
                    }
                    if (c2007y1 != null) {
                        R0.e(i11);
                        i11.t(c2007y1, true);
                        c2007y1S = c2007y1;
                    }
                    R0.e(i11);
                    i11.s(c2007y1S);
                    c2001x0.g();
                    int i16 = C2005y.b(c2001x0.q().getString("dma_consent_settings", null)).f18218a;
                    a1O3 = c1931j.o("google_analytics_default_allow_ad_personalization_signals", true);
                    if (a1O3 != a10) {
                        R0.h(c1947m0);
                        c1947m0.f17987H.a(a1O3, "Default ad personalization consent from Manifest");
                    }
                    a1O4 = c1931j.o("google_analytics_default_allow_ad_user_data", true);
                    r10 = i11.f18141a;
                    if (a1O4 == a10 && C2007y1.h(-10, i16)) {
                        R0.e(i11);
                        EnumMap enumMap2 = new EnumMap(C2007y1.a.class);
                        enumMap2.put(C2007y1.a.AD_USER_DATA, a1O4);
                        i11.r(new C2005y((EnumMap<C2007y1.a, A1>) enumMap2, -10, (Boolean) null, (String) null), true);
                    } else {
                        if (!TextUtils.isEmpty(r12.o().q()) || (i16 != 0 && i16 != 30)) {
                            if (TextUtils.isEmpty(r12.o().q()) && c4720x0 != null && (bundle2 = c4720x0.f53923g) != null && C2007y1.h(30, i16)) {
                                c2005yA = C2005y.a(30, bundle2);
                                it = c2005yA.f18222e.values().iterator();
                                while (it.hasNext()) {
                                    if (it.next() != A1.UNINITIALIZED) {
                                        R0.e(i11);
                                        i11.r(c2005yA, true);
                                    }
                                }
                            }
                            if (TextUtils.isEmpty(r12.o().q()) && c4720x0 != null && (bundle = c4720x0.f53923g) != null && c2001x0.f18184H.a() == null && (boolC = C2005y.c(bundle)) != null) {
                                R0.e(i11);
                                String string5 = boolC.toString();
                                r10.f17572H.getClass();
                                z12 = z11;
                                i11.B(c4720x0.f53921e, "allow_personalized_ads", string5, z12, System.currentTimeMillis());
                                i12 = i11;
                            }
                            boolQ = c1931j.q("google_analytics_tcf_data_enabled");
                            if (boolQ == null) {
                                zBooleanValue = true;
                            } else {
                                zBooleanValue = boolQ.booleanValue();
                            }
                            if (zBooleanValue) {
                                R0.h(c1947m0);
                                c1947m0.f17997y.b("TCF client enabled.");
                                R0.e(i12);
                                i12.g();
                                i12.j().f17997y.b("Register tcfPrefChangeListener.");
                                if (i12.f17422W == null) {
                                    i12.f17423X = new C1904d2(i12, r10);
                                    U1 u9 = new U1();
                                    u9.f17649a = i12;
                                    i12.f17422W = u9;
                                }
                                i12.d().p().registerOnSharedPreferenceChangeListener(i12.f17422W);
                                R0.e(i12);
                                i12.G();
                            }
                            c2006y0 = c2001x0.f18201g;
                            jA = c2006y0.a();
                            j10 = r12.f17599i0;
                            if (jA == 0) {
                                R0.h(c1947m0);
                                c1947m0.f17987H.a(Long.valueOf(j10), "Persisting first open");
                                c2006y0.b(j10);
                            }
                            R0.e(i12);
                            t4Var = i12.f17419T;
                            if (t4Var.b() && t4Var.c()) {
                                C2001x0 c2001x1 = t4Var.f18137a.f17597h;
                                R0.g(c2001x1);
                                c2001x1.f18194Z.b(null);
                            }
                            if (r12.l()) {
                                zIsEmpty2 = TextUtils.isEmpty(r12.o().q());
                                a11 = c2001x0.f18202h;
                                if (zIsEmpty2) {
                                    c1892b0O2 = r12.o();
                                    c1892b0O2.n();
                                    if (!TextUtils.isEmpty(c1892b0O2.f17711H)) {
                                        r12.t();
                                        strQ = r12.o().q();
                                        c2001x0.g();
                                        string2 = c2001x0.q().getString("gmp_app_id", null);
                                        C1892b0 c1892b0O3 = r12.o();
                                        c1892b0O3.n();
                                        str5 = c1892b0O3.f17711H;
                                        c2001x0.g();
                                        if (o4.V(strQ, string2, str5, c2001x0.q().getString("admob_app_id", null))) {
                                            R0.h(c1947m0);
                                            c1947m0.f17996x.b("Rechecking which service to use due to a GMP App Id change");
                                            c2001x0.g();
                                            c2001x0.g();
                                            if (c2001x0.q().contains("measurement_enabled")) {
                                                boolValueOf = Boolean.valueOf(c2001x0.q().getBoolean("measurement_enabled", true));
                                            } else {
                                                boolValueOf = null;
                                            }
                                            SharedPreferences.Editor editorEdit2 = c2001x0.q().edit();
                                            editorEdit2.clear();
                                            editorEdit2.apply();
                                            if (boolValueOf != null) {
                                                c2001x0.g();
                                                SharedPreferences.Editor editorEdit3 = c2001x0.q().edit();
                                                editorEdit3.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                editorEdit3.apply();
                                            }
                                            r12.p().r();
                                            r12.f17579W.v();
                                            r12.f17579W.u();
                                            c2006y0.b(j10);
                                            a11.b(null);
                                        }
                                        String strQ2 = r12.o().q();
                                        c2001x0.g();
                                        SharedPreferences.Editor editorEdit4 = c2001x0.q().edit();
                                        editorEdit4.putString("gmp_app_id", strQ2);
                                        editorEdit4.apply();
                                        C1892b0 c1892b0O4 = r12.o();
                                        c1892b0O4.n();
                                        String str10 = c1892b0O4.f17711H;
                                        c2001x0.g();
                                        SharedPreferences.Editor editorEdit5 = c2001x0.q().edit();
                                        editorEdit5.putString("admob_app_id", str10);
                                        editorEdit5.apply();
                                    }
                                } else {
                                    r12.t();
                                    strQ = r12.o().q();
                                    c2001x0.g();
                                    string2 = c2001x0.q().getString("gmp_app_id", null);
                                    C1892b0 c1892b0O5 = r12.o();
                                    c1892b0O5.n();
                                    str5 = c1892b0O5.f17711H;
                                    c2001x0.g();
                                    if (o4.V(strQ, string2, str5, c2001x0.q().getString("admob_app_id", null))) {
                                        R0.h(c1947m0);
                                        c1947m0.f17996x.b("Rechecking which service to use due to a GMP App Id change");
                                        c2001x0.g();
                                        c2001x0.g();
                                        if (c2001x0.q().contains("measurement_enabled")) {
                                            boolValueOf = Boolean.valueOf(c2001x0.q().getBoolean("measurement_enabled", true));
                                        } else {
                                            boolValueOf = null;
                                        }
                                        SharedPreferences.Editor editorEdit6 = c2001x0.q().edit();
                                        editorEdit6.clear();
                                        editorEdit6.apply();
                                        if (boolValueOf != null) {
                                            c2001x0.g();
                                            SharedPreferences.Editor editorEdit7 = c2001x0.q().edit();
                                            editorEdit7.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                            editorEdit7.apply();
                                        }
                                        r12.p().r();
                                        r12.f17579W.v();
                                        r12.f17579W.u();
                                        c2006y0.b(j10);
                                        a11.b(null);
                                    }
                                    String strQ3 = r12.o().q();
                                    c2001x0.g();
                                    SharedPreferences.Editor editorEdit8 = c2001x0.q().edit();
                                    editorEdit8.putString("gmp_app_id", strQ3);
                                    editorEdit8.apply();
                                    C1892b0 c1892b0O6 = r12.o();
                                    c1892b0O6.n();
                                    String str11 = c1892b0O6.f17711H;
                                    c2001x0.g();
                                    SharedPreferences.Editor editorEdit9 = c2001x0.q().edit();
                                    editorEdit9.putString("admob_app_id", str11);
                                    editorEdit9.apply();
                                }
                                if (!c2001x0.s().i(C2007y1.a.ANALYTICS_STORAGE)) {
                                    a11.b(null);
                                }
                                R0.e(i12);
                                i12.J(a11.a());
                                R0.g(o4Var);
                                try {
                                    o4Var.f18141a.f17583a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                } catch (ClassNotFoundException unused7) {
                                    A0 a13 = c2001x0.f18193Y;
                                    if (!TextUtils.isEmpty(a13.a())) {
                                        R0.h(c1947m0);
                                        c1947m0.f17994j.b("Remote config removed with active feature rollouts");
                                        a13.b(null);
                                    }
                                }
                                if (TextUtils.isEmpty(r12.o().q())) {
                                    c1892b0O = r12.o();
                                    c1892b0O.n();
                                    if (TextUtils.isEmpty(c1892b0O.f17711H)) {
                                        c1931j2 = c1931j;
                                    } else {
                                        zI = r12.i();
                                        sharedPreferences = c2001x0.f18197c;
                                        if (sharedPreferences == null) {
                                            zContains = z12;
                                        } else {
                                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                                        }
                                        if (zContains) {
                                            c1931j2 = c1931j;
                                        } else {
                                            c1931j2 = c1931j;
                                            boolQ2 = c1931j2.q("firebase_analytics_collection_deactivated");
                                            if (boolQ2 == null && boolQ2.booleanValue()) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            if (!z13) {
                                                c2001x0.o(!zI);
                                            }
                                        }
                                        if (zI) {
                                            R0.e(i12);
                                            i12.D();
                                        }
                                        B3 b10 = r12.l;
                                        R0.e(b10);
                                        b10.f17192e.a();
                                        r12.s().s(new AtomicReference<>());
                                        r12.s().r(c2001x0.f18196b0.a());
                                    }
                                } else {
                                    zI = r12.i();
                                    sharedPreferences = c2001x0.f18197c;
                                    if (sharedPreferences == null) {
                                        zContains = z12;
                                    } else {
                                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                                    }
                                    if (zContains) {
                                        c1931j2 = c1931j;
                                        boolQ2 = c1931j2.q("firebase_analytics_collection_deactivated");
                                        if (boolQ2 == null) {
                                            z13 = false;
                                        } else {
                                            z13 = false;
                                        }
                                        if (!z13) {
                                            c2001x0.o(!zI);
                                        }
                                    } else {
                                        c1931j2 = c1931j;
                                    }
                                    if (zI) {
                                        R0.e(i12);
                                        i12.D();
                                    }
                                    B3 b11 = r12.l;
                                    R0.e(b11);
                                    b11.f17192e.a();
                                    r12.s().s(new AtomicReference<>());
                                    r12.s().r(c2001x0.f18196b0.a());
                                }
                                break;
                            } else {
                                if (r12.i()) {
                                    R0.g(o4Var);
                                    if (!o4Var.l0("android.permission.INTERNET")) {
                                        R0.h(c1947m0);
                                        c1947m0.f17991f.b("App is missing INTERNET permission");
                                    }
                                    if (!o4Var.l0("android.permission.ACCESS_NETWORK_STATE")) {
                                        R0.h(c1947m0);
                                        c1947m0.f17991f.b("App is missing ACCESS_NETWORK_STATE permission");
                                    }
                                    context = r12.f17583a;
                                    if (!p423ue.c.a(context).c() && !c1931j.u()) {
                                        if (!o4.R(context)) {
                                            R0.h(c1947m0);
                                            c1947m0.f17991f.b("AppMeasurementReceiver not registered/enabled");
                                        }
                                        if (!o4.e0(context)) {
                                            R0.h(c1947m0);
                                            c1947m0.f17991f.b("AppMeasurementService not registered/enabled");
                                        }
                                    }
                                    R0.h(c1947m0);
                                    c1947m0.f17991f.b("Uploading is not possible. App measurement disabled");
                                }
                                c1931j2 = c1931j;
                                r10 = r10;
                            }
                            C4697t5.a();
                            if (c1931j2.r(null, I.f17339V0)) {
                                R0.g(o4Var);
                                o4Var.g();
                                if (o4Var.q0() == 1) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    long jIntValue = (((long) I.f17405v0.a(null).intValue()) * 1000) + ((long) new Random().nextInt(5000));
                                    r12.f17572H.getClass();
                                    jMax = Math.max(500L, jIntValue - SystemClock.elapsedRealtime());
                                    if (jMax > 500) {
                                        R0.h(c1947m0);
                                        c1947m0.f17987H.a(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                    }
                                    R0.e(i12);
                                    i12.g();
                                    if (i12.f17433x == null) {
                                        i12.f17433x = new W1(i12, r10);
                                    }
                                    i12.f17433x.b(jMax);
                                }
                            }
                            c2001x0.f18186M.a(true);
                            return;
                        }
                        R0.e(i11);
                        i11.r(new C2005y((Boolean) null, -10, (Boolean) null, (String) null), true);
                    }
                    i12 = i11;
                    z12 = z11;
                    boolQ = c1931j.q("google_analytics_tcf_data_enabled");
                    if (boolQ == null) {
                        zBooleanValue = true;
                    } else {
                        zBooleanValue = boolQ.booleanValue();
                    }
                    if (zBooleanValue) {
                        R0.h(c1947m0);
                        c1947m0.f17997y.b("TCF client enabled.");
                        R0.e(i12);
                        i12.g();
                        i12.j().f17997y.b("Register tcfPrefChangeListener.");
                        if (i12.f17422W == null) {
                            i12.f17423X = new C1904d2(i12, r10);
                            U1 u10 = new U1();
                            u10.f17649a = i12;
                            i12.f17422W = u10;
                        }
                        i12.d().p().registerOnSharedPreferenceChangeListener(i12.f17422W);
                        R0.e(i12);
                        i12.G();
                    }
                    c2006y0 = c2001x0.f18201g;
                    jA = c2006y0.a();
                    j10 = r12.f17599i0;
                    if (jA == 0) {
                        R0.h(c1947m0);
                        c1947m0.f17987H.a(Long.valueOf(j10), "Persisting first open");
                        c2006y0.b(j10);
                    }
                    R0.e(i12);
                    t4Var = i12.f17419T;
                    if (t4Var.b()) {
                        C2001x0 c2001x2 = t4Var.f18137a.f17597h;
                        R0.g(c2001x2);
                        c2001x2.f18194Z.b(null);
                    }
                    if (r12.l()) {
                        if (r12.i()) {
                            R0.g(o4Var);
                            if (!o4Var.l0("android.permission.INTERNET")) {
                                R0.h(c1947m0);
                                c1947m0.f17991f.b("App is missing INTERNET permission");
                            }
                            if (!o4Var.l0("android.permission.ACCESS_NETWORK_STATE")) {
                                R0.h(c1947m0);
                                c1947m0.f17991f.b("App is missing ACCESS_NETWORK_STATE permission");
                            }
                            context = r12.f17583a;
                            if (!p423ue.c.a(context).c()) {
                                if (!o4.R(context)) {
                                    R0.h(c1947m0);
                                    c1947m0.f17991f.b("AppMeasurementReceiver not registered/enabled");
                                }
                                if (!o4.e0(context)) {
                                    R0.h(c1947m0);
                                    c1947m0.f17991f.b("AppMeasurementService not registered/enabled");
                                }
                            }
                            R0.h(c1947m0);
                            c1947m0.f17991f.b("Uploading is not possible. App measurement disabled");
                        }
                        c1931j2 = c1931j;
                        r10 = r10;
                    } else {
                        zIsEmpty2 = TextUtils.isEmpty(r12.o().q());
                        a11 = c2001x0.f18202h;
                        if (zIsEmpty2) {
                            c1892b0O2 = r12.o();
                            c1892b0O2.n();
                            if (!TextUtils.isEmpty(c1892b0O2.f17711H)) {
                                r12.t();
                                strQ = r12.o().q();
                                c2001x0.g();
                                string2 = c2001x0.q().getString("gmp_app_id", null);
                                C1892b0 c1892b0O7 = r12.o();
                                c1892b0O7.n();
                                str5 = c1892b0O7.f17711H;
                                c2001x0.g();
                                if (o4.V(strQ, string2, str5, c2001x0.q().getString("admob_app_id", null))) {
                                    R0.h(c1947m0);
                                    c1947m0.f17996x.b("Rechecking which service to use due to a GMP App Id change");
                                    c2001x0.g();
                                    c2001x0.g();
                                    if (c2001x0.q().contains("measurement_enabled")) {
                                        boolValueOf = Boolean.valueOf(c2001x0.q().getBoolean("measurement_enabled", true));
                                    } else {
                                        boolValueOf = null;
                                    }
                                    SharedPreferences.Editor editorEdit10 = c2001x0.q().edit();
                                    editorEdit10.clear();
                                    editorEdit10.apply();
                                    if (boolValueOf != null) {
                                        c2001x0.g();
                                        SharedPreferences.Editor editorEdit11 = c2001x0.q().edit();
                                        editorEdit11.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                        editorEdit11.apply();
                                    }
                                    r12.p().r();
                                    r12.f17579W.v();
                                    r12.f17579W.u();
                                    c2006y0.b(j10);
                                    a11.b(null);
                                }
                                String strQ4 = r12.o().q();
                                c2001x0.g();
                                SharedPreferences.Editor editorEdit12 = c2001x0.q().edit();
                                editorEdit12.putString("gmp_app_id", strQ4);
                                editorEdit12.apply();
                                C1892b0 c1892b0O8 = r12.o();
                                c1892b0O8.n();
                                String str12 = c1892b0O8.f17711H;
                                c2001x0.g();
                                SharedPreferences.Editor editorEdit13 = c2001x0.q().edit();
                                editorEdit13.putString("admob_app_id", str12);
                                editorEdit13.apply();
                            }
                        } else {
                            r12.t();
                            strQ = r12.o().q();
                            c2001x0.g();
                            string2 = c2001x0.q().getString("gmp_app_id", null);
                            C1892b0 c1892b0O9 = r12.o();
                            c1892b0O9.n();
                            str5 = c1892b0O9.f17711H;
                            c2001x0.g();
                            if (o4.V(strQ, string2, str5, c2001x0.q().getString("admob_app_id", null))) {
                                R0.h(c1947m0);
                                c1947m0.f17996x.b("Rechecking which service to use due to a GMP App Id change");
                                c2001x0.g();
                                c2001x0.g();
                                if (c2001x0.q().contains("measurement_enabled")) {
                                    boolValueOf = Boolean.valueOf(c2001x0.q().getBoolean("measurement_enabled", true));
                                } else {
                                    boolValueOf = null;
                                }
                                SharedPreferences.Editor editorEdit14 = c2001x0.q().edit();
                                editorEdit14.clear();
                                editorEdit14.apply();
                                if (boolValueOf != null) {
                                    c2001x0.g();
                                    SharedPreferences.Editor editorEdit15 = c2001x0.q().edit();
                                    editorEdit15.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                    editorEdit15.apply();
                                }
                                r12.p().r();
                                r12.f17579W.v();
                                r12.f17579W.u();
                                c2006y0.b(j10);
                                a11.b(null);
                            }
                            String strQ5 = r12.o().q();
                            c2001x0.g();
                            SharedPreferences.Editor editorEdit16 = c2001x0.q().edit();
                            editorEdit16.putString("gmp_app_id", strQ5);
                            editorEdit16.apply();
                            C1892b0 c1892b0O10 = r12.o();
                            c1892b0O10.n();
                            String str13 = c1892b0O10.f17711H;
                            c2001x0.g();
                            SharedPreferences.Editor editorEdit17 = c2001x0.q().edit();
                            editorEdit17.putString("admob_app_id", str13);
                            editorEdit17.apply();
                        }
                        if (!c2001x0.s().i(C2007y1.a.ANALYTICS_STORAGE)) {
                            a11.b(null);
                        }
                        R0.e(i12);
                        i12.J(a11.a());
                        R0.g(o4Var);
                        o4Var.f18141a.f17583a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                        if (TextUtils.isEmpty(r12.o().q())) {
                            c1892b0O = r12.o();
                            c1892b0O.n();
                            if (TextUtils.isEmpty(c1892b0O.f17711H)) {
                                zI = r12.i();
                                sharedPreferences = c2001x0.f18197c;
                                if (sharedPreferences == null) {
                                    zContains = z12;
                                } else {
                                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                                }
                                if (zContains) {
                                    c1931j2 = c1931j;
                                    boolQ2 = c1931j2.q("firebase_analytics_collection_deactivated");
                                    if (boolQ2 == null) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                    if (!z13) {
                                        c2001x0.o(!zI);
                                    }
                                } else {
                                    c1931j2 = c1931j;
                                }
                                if (zI) {
                                    R0.e(i12);
                                    i12.D();
                                }
                                B3 b12 = r12.l;
                                R0.e(b12);
                                b12.f17192e.a();
                                r12.s().s(new AtomicReference<>());
                                r12.s().r(c2001x0.f18196b0.a());
                            } else {
                                c1931j2 = c1931j;
                            }
                        } else {
                            zI = r12.i();
                            sharedPreferences = c2001x0.f18197c;
                            if (sharedPreferences == null) {
                                zContains = z12;
                            } else {
                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                            }
                            if (zContains) {
                                c1931j2 = c1931j;
                                boolQ2 = c1931j2.q("firebase_analytics_collection_deactivated");
                                if (boolQ2 == null) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (!z13) {
                                    c2001x0.o(!zI);
                                }
                            } else {
                                c1931j2 = c1931j;
                            }
                            if (zI) {
                                R0.e(i12);
                                i12.D();
                            }
                            B3 b13 = r12.l;
                            R0.e(b13);
                            b13.f17192e.a();
                            r12.s().s(new AtomicReference<>());
                            r12.s().r(c2001x0.f18196b0.a());
                        }
                    }
                    C4697t5.a();
                    if (c1931j2.r(null, I.f17339V0)) {
                        R0.g(o4Var);
                        o4Var.g();
                        if (o4Var.q0() == 1) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            long jIntValue2 = (((long) I.f17405v0.a(null).intValue()) * 1000) + ((long) new Random().nextInt(5000));
                            r12.f17572H.getClass();
                            jMax = Math.max(500L, jIntValue2 - SystemClock.elapsedRealtime());
                            if (jMax > 500) {
                                R0.h(c1947m0);
                                c1947m0.f17987H.a(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                            }
                            R0.e(i12);
                            i12.g();
                            if (i12.f17433x == null) {
                                i12.f17433x = new W1(i12, r10);
                            }
                            i12.f17433x.b(jMax);
                        }
                    }
                    c2001x0.f18186M.a(true);
                    return;
                }
                c1931j3.j().f17991f.b("Failed to load metadata: Metadata bundle is null");
                numValueOf = null;
                if (numValueOf != null) {
                    stringArray = c1931j3.f18141a.f17583a.getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        listAsList = Arrays.asList(stringArray);
                        break;
                    }
                }
                if (listAsList == null) {
                    c1892b1.f17722k = listAsList;
                } else if (listAsList.isEmpty()) {
                    c1892b1.j().l.b("Safelisted event list is empty. Ignoring");
                } else {
                    it2 = listAsList.iterator();
                    do {
                        if (it2.hasNext()) {
                            c1892b1.f17722k = listAsList;
                        }
                    } while (c1892b1.e().f0("safelisted event", it2.next()));
                }
                if (packageManager != null) {
                    c1892b1.f17723x = p423ue.a.i(context3) ? 1 : 0;
                } else {
                    c1892b1.f17723x = 0;
                }
                c1892b1.f18141a.f17598h0.incrementAndGet();
                c1892b1.f17900b = true;
                c2013z2 = new C2013z2(r12);
                c2013z2.o();
                r12.f17582Z = c2013z2;
                if (!c2013z2.f17900b) {
                    throw new IllegalStateException("Can't initialize twice");
                }
                c2013z2.f18244c = (JobScheduler) c2013z2.f18141a.f17583a.getSystemService("jobscheduler");
                c2013z2.f18141a.f17598h0.incrementAndGet();
                c2013z2.f17900b = true;
                c1947m0 = r12.f17600j;
                R0.h(c1947m0);
                c1957o0 = c1947m0.f17996x;
                c1957o0.a(118003L, "App measurement initialized, version");
                R0.h(c1947m0);
                c1957o0.b("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                strP = c1892b0.p();
                zIsEmpty = TextUtils.isEmpty(r12.f17585b);
                c1931j = r12.f17595g;
                if (zIsEmpty) {
                    if (o4Var.k0(strP, c1931j.f17897c)) {
                        R0.h(c1947m0);
                        c1957o0.b("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                    } else {
                        R0.h(c1947m0);
                        c1957o0.b("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app " + strP);
                    }
                }
                R0.h(c1947m0);
                c1947m0.f17997y.b("Debug-level message logging enabled");
                i10 = r12.f17594f0;
                atomicInteger = r12.f17598h0;
                if (i10 != atomicInteger.get()) {
                    R0.h(c1947m0);
                    c1947m0.f17991f.c("Not all components initialized", Integer.valueOf(r12.f17594f0), Integer.valueOf(atomicInteger.get()));
                }
                r12.f17584a0 = true;
                C4720x0 c4720x1 = g10.f17279g;
                O0 o12 = r12.f17601k;
                R0.h(o12);
                o12.g();
                s10 = I.f17329Q0;
                if (c1931j.r(null, s10)) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                C4697t5.a();
                if (c1931j.r(null, I.f17339V0)) {
                    R0.g(o4Var);
                    o4Var.g();
                    if (o4Var.q0() == 1) {
                        R0.g(o4Var);
                        o4Var.g();
                        intentFilter = new IntentFilter();
                        intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                        r11 = o4Var.f18141a;
                        if (r11.f17595g.r(null, s10)) {
                            intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                        }
                        p235l2.a.c(r11.f17583a, new q4(r11), intentFilter, null, 2);
                        o4Var.j().f17997y.b("Registered app receiver");
                    } else if (z10) {
                        R0.g(o4Var);
                        o4Var.g();
                        intentFilter = new IntentFilter();
                        intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                        r11 = o4Var.f18141a;
                        if (r11.f17595g.r(null, s10)) {
                            intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                        }
                        p235l2.a.c(r11.f17583a, new q4(r11), intentFilter, null, 2);
                        o4Var.j().f17997y.b("Registered app receiver");
                    }
                } else if (z10) {
                    R0.g(o4Var);
                    o4Var.g();
                    intentFilter = new IntentFilter();
                    intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    r11 = o4Var.f18141a;
                    if (r11.f17595g.r(null, s10)) {
                        intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                    }
                    p235l2.a.c(r11.f17583a, new q4(r11), intentFilter, null, 2);
                    o4Var.j().f17997y.b("Registered app receiver");
                }
                if (z10) {
                    r12.r().p(I.f17300C.a(null).longValue());
                }
                R0.g(c2001x0);
                c2007y1S = c2001x0.s();
                a1O = c1931j.o("google_analytics_default_allow_ad_storage", false);
                a1O2 = c1931j.o("google_analytics_default_allow_analytics_storage", false);
                a10 = A1.UNINITIALIZED;
                i11 = r12.f17574M;
                if (a1O == a10) {
                    EnumMap enumMap3 = new EnumMap(C2007y1.a.class);
                    enumMap3.put(C2007y1.a.AD_STORAGE, a1O);
                    enumMap3.put(C2007y1.a.ANALYTICS_STORAGE, a1O2);
                    c2007y1 = new C2007y1(enumMap3, -10);
                    z11 = false;
                } else {
                    EnumMap enumMap4 = new EnumMap(C2007y1.a.class);
                    enumMap4.put(C2007y1.a.AD_STORAGE, a1O);
                    enumMap4.put(C2007y1.a.ANALYTICS_STORAGE, a1O2);
                    c2007y1 = new C2007y1(enumMap4, -10);
                    z11 = false;
                }
                if (c2007y1 != null) {
                    R0.e(i11);
                    i11.t(c2007y1, true);
                    c2007y1S = c2007y1;
                }
                R0.e(i11);
                i11.s(c2007y1S);
                c2001x0.g();
                int i17 = C2005y.b(c2001x0.q().getString("dma_consent_settings", null)).f18218a;
                a1O3 = c1931j.o("google_analytics_default_allow_ad_personalization_signals", true);
                if (a1O3 != a10) {
                    R0.h(c1947m0);
                    c1947m0.f17987H.a(a1O3, "Default ad personalization consent from Manifest");
                }
                a1O4 = c1931j.o("google_analytics_default_allow_ad_user_data", true);
                r10 = i11.f18141a;
                if (a1O4 == a10) {
                    if (!TextUtils.isEmpty(r12.o().q())) {
                        if (TextUtils.isEmpty(r12.o().q())) {
                            c2005yA = C2005y.a(30, bundle2);
                            it = c2005yA.f18222e.values().iterator();
                            while (it.hasNext()) {
                                if (it.next() != A1.UNINITIALIZED) {
                                    R0.e(i11);
                                    i11.r(c2005yA, true);
                                }
                            }
                        }
                        if (TextUtils.isEmpty(r12.o().q())) {
                            i12 = i11;
                            z12 = z11;
                        } else {
                            i12 = i11;
                            z12 = z11;
                        }
                    } else {
                        if (TextUtils.isEmpty(r12.o().q())) {
                            c2005yA = C2005y.a(30, bundle2);
                            it = c2005yA.f18222e.values().iterator();
                            while (it.hasNext()) {
                                if (it.next() != A1.UNINITIALIZED) {
                                    R0.e(i11);
                                    i11.r(c2005yA, true);
                                }
                            }
                        }
                        if (TextUtils.isEmpty(r12.o().q())) {
                            i12 = i11;
                            z12 = z11;
                        } else {
                            i12 = i11;
                            z12 = z11;
                        }
                    }
                } else if (!TextUtils.isEmpty(r12.o().q())) {
                    if (TextUtils.isEmpty(r12.o().q())) {
                        c2005yA = C2005y.a(30, bundle2);
                        it = c2005yA.f18222e.values().iterator();
                        while (it.hasNext()) {
                            if (it.next() != A1.UNINITIALIZED) {
                                R0.e(i11);
                                i11.r(c2005yA, true);
                            }
                        }
                    }
                    if (TextUtils.isEmpty(r12.o().q())) {
                        i12 = i11;
                        z12 = z11;
                    } else {
                        i12 = i11;
                        z12 = z11;
                    }
                } else {
                    if (TextUtils.isEmpty(r12.o().q())) {
                        c2005yA = C2005y.a(30, bundle2);
                        it = c2005yA.f18222e.values().iterator();
                        while (it.hasNext()) {
                            if (it.next() != A1.UNINITIALIZED) {
                                R0.e(i11);
                                i11.r(c2005yA, true);
                            }
                        }
                    }
                    if (TextUtils.isEmpty(r12.o().q())) {
                        i12 = i11;
                        z12 = z11;
                    } else {
                        i12 = i11;
                        z12 = z11;
                    }
                }
                boolQ = c1931j.q("google_analytics_tcf_data_enabled");
                if (boolQ == null) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = boolQ.booleanValue();
                }
                if (zBooleanValue) {
                    R0.h(c1947m0);
                    c1947m0.f17997y.b("TCF client enabled.");
                    R0.e(i12);
                    i12.g();
                    i12.j().f17997y.b("Register tcfPrefChangeListener.");
                    if (i12.f17422W == null) {
                        i12.f17423X = new C1904d2(i12, r10);
                        U1 u11 = new U1();
                        u11.f17649a = i12;
                        i12.f17422W = u11;
                    }
                    i12.d().p().registerOnSharedPreferenceChangeListener(i12.f17422W);
                    R0.e(i12);
                    i12.G();
                }
                c2006y0 = c2001x0.f18201g;
                jA = c2006y0.a();
                j10 = r12.f17599i0;
                if (jA == 0) {
                    R0.h(c1947m0);
                    c1947m0.f17987H.a(Long.valueOf(j10), "Persisting first open");
                    c2006y0.b(j10);
                }
                R0.e(i12);
                t4Var = i12.f17419T;
                if (t4Var.b()) {
                    C2001x0 c2001x3 = t4Var.f18137a.f17597h;
                    R0.g(c2001x3);
                    c2001x3.f18194Z.b(null);
                }
                if (r12.l()) {
                    if (r12.i()) {
                        R0.g(o4Var);
                        if (!o4Var.l0("android.permission.INTERNET")) {
                            R0.h(c1947m0);
                            c1947m0.f17991f.b("App is missing INTERNET permission");
                        }
                        if (!o4Var.l0("android.permission.ACCESS_NETWORK_STATE")) {
                            R0.h(c1947m0);
                            c1947m0.f17991f.b("App is missing ACCESS_NETWORK_STATE permission");
                        }
                        context = r12.f17583a;
                        if (!p423ue.c.a(context).c()) {
                            if (!o4.R(context)) {
                                R0.h(c1947m0);
                                c1947m0.f17991f.b("AppMeasurementReceiver not registered/enabled");
                            }
                            if (!o4.e0(context)) {
                                R0.h(c1947m0);
                                c1947m0.f17991f.b("AppMeasurementService not registered/enabled");
                            }
                        }
                        R0.h(c1947m0);
                        c1947m0.f17991f.b("Uploading is not possible. App measurement disabled");
                    }
                    c1931j2 = c1931j;
                    r10 = r10;
                } else {
                    zIsEmpty2 = TextUtils.isEmpty(r12.o().q());
                    a11 = c2001x0.f18202h;
                    if (zIsEmpty2) {
                        c1892b0O2 = r12.o();
                        c1892b0O2.n();
                        if (!TextUtils.isEmpty(c1892b0O2.f17711H)) {
                            r12.t();
                            strQ = r12.o().q();
                            c2001x0.g();
                            string2 = c2001x0.q().getString("gmp_app_id", null);
                            C1892b0 c1892b0O11 = r12.o();
                            c1892b0O11.n();
                            str5 = c1892b0O11.f17711H;
                            c2001x0.g();
                            if (o4.V(strQ, string2, str5, c2001x0.q().getString("admob_app_id", null))) {
                                R0.h(c1947m0);
                                c1947m0.f17996x.b("Rechecking which service to use due to a GMP App Id change");
                                c2001x0.g();
                                c2001x0.g();
                                if (c2001x0.q().contains("measurement_enabled")) {
                                    boolValueOf = Boolean.valueOf(c2001x0.q().getBoolean("measurement_enabled", true));
                                } else {
                                    boolValueOf = null;
                                }
                                SharedPreferences.Editor editorEdit18 = c2001x0.q().edit();
                                editorEdit18.clear();
                                editorEdit18.apply();
                                if (boolValueOf != null) {
                                    c2001x0.g();
                                    SharedPreferences.Editor editorEdit19 = c2001x0.q().edit();
                                    editorEdit19.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                    editorEdit19.apply();
                                }
                                r12.p().r();
                                r12.f17579W.v();
                                r12.f17579W.u();
                                c2006y0.b(j10);
                                a11.b(null);
                            }
                            String strQ6 = r12.o().q();
                            c2001x0.g();
                            SharedPreferences.Editor editorEdit110 = c2001x0.q().edit();
                            editorEdit110.putString("gmp_app_id", strQ6);
                            editorEdit110.apply();
                            C1892b0 c1892b0O12 = r12.o();
                            c1892b0O12.n();
                            String str14 = c1892b0O12.f17711H;
                            c2001x0.g();
                            SharedPreferences.Editor editorEdit111 = c2001x0.q().edit();
                            editorEdit111.putString("admob_app_id", str14);
                            editorEdit111.apply();
                        }
                    } else {
                        r12.t();
                        strQ = r12.o().q();
                        c2001x0.g();
                        string2 = c2001x0.q().getString("gmp_app_id", null);
                        C1892b0 c1892b0O13 = r12.o();
                        c1892b0O13.n();
                        str5 = c1892b0O13.f17711H;
                        c2001x0.g();
                        if (o4.V(strQ, string2, str5, c2001x0.q().getString("admob_app_id", null))) {
                            R0.h(c1947m0);
                            c1947m0.f17996x.b("Rechecking which service to use due to a GMP App Id change");
                            c2001x0.g();
                            c2001x0.g();
                            if (c2001x0.q().contains("measurement_enabled")) {
                                boolValueOf = Boolean.valueOf(c2001x0.q().getBoolean("measurement_enabled", true));
                            } else {
                                boolValueOf = null;
                            }
                            SharedPreferences.Editor editorEdit112 = c2001x0.q().edit();
                            editorEdit112.clear();
                            editorEdit112.apply();
                            if (boolValueOf != null) {
                                c2001x0.g();
                                SharedPreferences.Editor editorEdit113 = c2001x0.q().edit();
                                editorEdit113.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                editorEdit113.apply();
                            }
                            r12.p().r();
                            r12.f17579W.v();
                            r12.f17579W.u();
                            c2006y0.b(j10);
                            a11.b(null);
                        }
                        String strQ7 = r12.o().q();
                        c2001x0.g();
                        SharedPreferences.Editor editorEdit114 = c2001x0.q().edit();
                        editorEdit114.putString("gmp_app_id", strQ7);
                        editorEdit114.apply();
                        C1892b0 c1892b0O14 = r12.o();
                        c1892b0O14.n();
                        String str15 = c1892b0O14.f17711H;
                        c2001x0.g();
                        SharedPreferences.Editor editorEdit115 = c2001x0.q().edit();
                        editorEdit115.putString("admob_app_id", str15);
                        editorEdit115.apply();
                    }
                    if (!c2001x0.s().i(C2007y1.a.ANALYTICS_STORAGE)) {
                        a11.b(null);
                    }
                    R0.e(i12);
                    i12.J(a11.a());
                    R0.g(o4Var);
                    o4Var.f18141a.f17583a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                    if (TextUtils.isEmpty(r12.o().q())) {
                        c1892b0O = r12.o();
                        c1892b0O.n();
                        if (TextUtils.isEmpty(c1892b0O.f17711H)) {
                            zI = r12.i();
                            sharedPreferences = c2001x0.f18197c;
                            if (sharedPreferences == null) {
                                zContains = z12;
                            } else {
                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                            }
                            if (zContains) {
                                c1931j2 = c1931j;
                                boolQ2 = c1931j2.q("firebase_analytics_collection_deactivated");
                                if (boolQ2 == null) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (!z13) {
                                    c2001x0.o(!zI);
                                }
                            } else {
                                c1931j2 = c1931j;
                            }
                            if (zI) {
                                R0.e(i12);
                                i12.D();
                            }
                            B3 b14 = r12.l;
                            R0.e(b14);
                            b14.f17192e.a();
                            r12.s().s(new AtomicReference<>());
                            r12.s().r(c2001x0.f18196b0.a());
                        } else {
                            c1931j2 = c1931j;
                        }
                    } else {
                        zI = r12.i();
                        sharedPreferences = c2001x0.f18197c;
                        if (sharedPreferences == null) {
                            zContains = z12;
                        } else {
                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                        }
                        if (zContains) {
                            c1931j2 = c1931j;
                            boolQ2 = c1931j2.q("firebase_analytics_collection_deactivated");
                            if (boolQ2 == null) {
                                z13 = false;
                            } else {
                                z13 = false;
                            }
                            if (!z13) {
                                c2001x0.o(!zI);
                            }
                        } else {
                            c1931j2 = c1931j;
                        }
                        if (zI) {
                            R0.e(i12);
                            i12.D();
                        }
                        B3 b15 = r12.l;
                        R0.e(b15);
                        b15.f17192e.a();
                        r12.s().s(new AtomicReference<>());
                        r12.s().r(c2001x0.f18196b0.a());
                    }
                }
                C4697t5.a();
                if (c1931j2.r(null, I.f17339V0)) {
                    R0.g(o4Var);
                    o4Var.g();
                    if (o4Var.q0() == 1) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (z14) {
                        long jIntValue3 = (((long) I.f17405v0.a(null).intValue()) * 1000) + ((long) new Random().nextInt(5000));
                        r12.f17572H.getClass();
                        jMax = Math.max(500L, jIntValue3 - SystemClock.elapsedRealtime());
                        if (jMax > 500) {
                            R0.h(c1947m0);
                            c1947m0.f17987H.a(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                        }
                        R0.e(i12);
                        i12.g();
                        if (i12.f17433x == null) {
                            i12.f17433x = new W1(i12, r10);
                        }
                        i12.f17433x.b(jMax);
                    }
                }
                c2001x0.f18186M.a(true);
                return;
            default:
                synchronized (((AtomicReference) this.f17636b)) {
                    try {
                        try {
                            AtomicReference atomicReference = (AtomicReference) this.f17636b;
                            R0 r14 = ((I1) this.f17637c).f18141a;
                            atomicReference.set(Long.valueOf(r14.f17595g.n(r14.o().p(), I.f17349a0)));
                            ((AtomicReference) this.f17636b).notify();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        ((AtomicReference) this.f17636b).notify();
                        throw th3;
                    }
                }
                return;
        }
    }
}
