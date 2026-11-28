package p371Re;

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
import com.google.android.gms.internal.measurement.C17057S1;
import com.google.android.gms.internal.measurement.C17256t5;
import com.google.android.gms.internal.measurement.C17279x0;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ne.C20856m;
import p742l2.C20117a;
import p899ue.C23512a;
import p899ue.C23514c;

/* JADX INFO: renamed from: Re.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5208T0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17864a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17865b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC5376w1 f17866c;

    public /* synthetic */ RunnableC5208T0(InterfaceC5376w1 interfaceC5376w1, Object obj, int i10) {
        this.f17864a = i10;
        this.f17865b = obj;
        this.f17866c = interfaceC5376w1;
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
        C5393z2 c5393z2;
        C5315m0 c5315m0;
        C5327o0 c5327o0;
        String strM7642p;
        boolean zIsEmpty;
        C5296j c5296j;
        int i10;
        AtomicInteger atomicInteger;
        C5202S<Boolean> c5202s;
        boolean z10;
        C5387y1 c5387y1M7991s;
        EnumC5115A1 enumC5115A1M7742o;
        EnumC5115A1 enumC5115A1M7742o2;
        EnumC5115A1 enumC5115A1;
        C5155I1 c5155i1;
        C5387y1 c5387y1;
        boolean z11;
        EnumC5115A1 enumC5115A1M7742o3;
        EnumC5115A1 enumC5115A1M7742o4;
        C5198R0 c5198r0;
        Bundle bundle;
        Boolean boolM7996c;
        boolean z12;
        C5155I1 c5155i2;
        Bundle bundle2;
        C5385y c5385yM7994a;
        Iterator<EnumC5115A1> it;
        Boolean boolM7744q;
        boolean zBooleanValue;
        C5386y0 c5386y0;
        long jM7999a;
        long j10;
        C5361t4 c5361t4;
        boolean zIsEmpty2;
        C5114A0 c5114a0;
        String strM7643q;
        String string2;
        String str5;
        Boolean boolValueOf;
        boolean zM7588i;
        SharedPreferences sharedPreferences;
        boolean zContains;
        C5296j c5296j2;
        Boolean boolM7744q2;
        boolean z13;
        C5249b0 c5249b0M7594o;
        C5249b0 c5249b0M7594o2;
        boolean z14;
        long jMax;
        Context context;
        Bundle bundle3;
        int i11;
        IntentFilter intentFilter;
        C5198R0 c5198r1;
        Iterator<String> it2;
        String string3;
        String string4;
        switch (this.f17864a) {
            case 0:
                C5198R0 c5198r2 = (C5198R0) this.f17866c;
                C5184O0 c5184o0 = c5198r2.f17829k;
                C5198R0.m7584h(c5184o0);
                c5184o0.mo7517g();
                C5113A c5113a = new C5113A(c5198r2);
                c5113a.m7993i();
                c5198r2.f17808X = c5113a;
                C5145G1 c5145g1 = (C5145G1) this.f17865b;
                long j11 = c5145g1.f17499f;
                C5249b0 c5249b0 = new C5249b0(c5198r2);
                c5249b0.f17942M = 0L;
                c5249b0.f17943Q = null;
                c5249b0.f17950j = j11;
                c5249b0.m7750o();
                c5198r2.f17809Y = c5249b0;
                C5267e0 c5267e0 = new C5267e0(c5198r2);
                c5267e0.m7750o();
                c5198r2.f17806V = c5267e0;
                C5166K2 c5166k2 = new C5166K2(c5198r2);
                c5166k2.m7750o();
                c5198r2.f17807W = c5166k2;
                C5331o4 c5331o4 = c5198r2.f17831x;
                if (c5331o4.f18443b) {
                    throw new IllegalStateException("Can't initialize twice");
                }
                c5331o4.mo7517g();
                SecureRandom secureRandom = new SecureRandom();
                long jNextLong = secureRandom.nextLong();
                if (jNextLong == 0) {
                    jNextLong = secureRandom.nextLong();
                    if (jNextLong == 0) {
                        c5331o4.mo7589j().f18227j.m7868b("Utils falling back to Random for random id");
                    }
                }
                c5331o4.f18280d.set(jNextLong);
                c5331o4.f18376a.f17826h0.incrementAndGet();
                c5331o4.f18443b = true;
                C5381x0 c5381x0 = c5198r2.f17825h;
                if (c5381x0.f18443b) {
                    throw new IllegalStateException("Can't initialize twice");
                }
                SharedPreferences sharedPreferences2 = c5381x0.f18376a.f17811a.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
                c5381x0.f18432c = sharedPreferences2;
                boolean z15 = sharedPreferences2.getBoolean("has_been_opened", false);
                c5381x0.f18424U = z15;
                if (!z15) {
                    SharedPreferences.Editor editorEdit = c5381x0.f18432c.edit();
                    editorEdit.putBoolean("has_been_opened", true);
                    editorEdit.apply();
                }
                c5381x0.f18435f = new C5119B0(c5381x0, Math.max(0L, C5153I.f17578d.m7600a(null).longValue()));
                c5381x0.f18376a.f17826h0.incrementAndGet();
                c5381x0.f18443b = true;
                C5249b0 c5249b1 = c5198r2.f17809Y;
                if (c5249b1.f18132b) {
                    throw new IllegalStateException("Can't initialize twice");
                }
                C5198R0 c5198r3 = c5249b1.f18376a;
                Context context2 = c5198r3.f17811a;
                String strM7516a = c5198r3.f17805U;
                String packageName = context2.getPackageName();
                Context context3 = c5198r3.f17811a;
                PackageManager packageManager = context3.getPackageManager();
                String str6 = "";
                String installerPackageName = PlaybackSource.UNKNOWN;
                String str7 = "Unknown";
                int i12 = Integer.MIN_VALUE;
                if (packageManager != null) {
                    try {
                        installerPackageName = packageManager.getInstallerPackageName(packageName);
                    } catch (IllegalArgumentException unused) {
                        c5249b1.mo7589j().f18224f.m7867a(C5315m0.m7789m(packageName), "Error retrieving app installer package name. appId");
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
                                        i12 = packageInfo.versionCode;
                                        str7 = str4;
                                    } catch (PackageManager.NameNotFoundException unused2) {
                                        str7 = str4;
                                        c5249b1.mo7589j().f18224f.m7869c("Error retrieving package info. appId, appName", C5315m0.m7789m(packageName), string);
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
                            i12 = packageInfo.versionCode;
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
                    c5249b1.mo7589j().f18224f.m7867a(C5315m0.m7789m(packageName), "PackageManager is null, app identity information might be inaccurate. appId");
                    packageManager = packageManager;
                    str2 = PlaybackSource.UNKNOWN;
                    str3 = "Unknown";
                    string = str3;
                }
                int i13 = i12;
                c5249b1.f17944c = packageName;
                c5249b1.f17947f = str2;
                c5249b1.f17945d = str3;
                c5249b1.f17946e = i13;
                c5249b1.f17948g = string;
                c5249b1.f17949h = 0L;
                String str9 = c5198r3.f17813b;
                boolean z16 = !TextUtils.isEmpty(str9) && "am".equals(c5198r3.f17815c);
                int iM7592m = c5198r3.m7592m();
                if (iM7592m == 0) {
                    c5249b1.mo7589j().f18220H.m7868b("App measurement collection enabled");
                } else if (iM7592m == 1) {
                    c5249b1.mo7589j().f18230x.m7868b("App measurement deactivated via the manifest");
                } else if (iM7592m == 3) {
                    c5249b1.mo7589j().f18230x.m7868b("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                } else if (iM7592m == 4) {
                    c5249b1.mo7589j().f18230x.m7868b("App measurement disabled via the manifest");
                } else if (iM7592m == 6) {
                    c5249b1.mo7589j().f18229l.m7868b("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                } else if (iM7592m == 7) {
                    c5249b1.mo7589j().f18230x.m7868b("App measurement disabled via the global data collection setting");
                } else if (iM7592m != 8) {
                    c5249b1.mo7589j().f18230x.m7868b("App measurement disabled");
                    c5249b1.mo7589j().f18225g.m7868b("Invalid scion state in identity");
                } else {
                    c5249b1.mo7589j().f18230x.m7868b("App measurement disabled due to denied storage consent");
                }
                boolean z17 = iM7592m == 0;
                c5249b1.f17954y = "";
                c5249b1.f17940H = "";
                if (z16) {
                    c5249b1.f17940H = str9;
                }
                try {
                    C20856m.m27427h(context3);
                    Resources resources = context3.getResources();
                    int identifier = resources.getIdentifier("google_app_id", "string", !TextUtils.isEmpty(strM7516a) ? strM7516a : C5174M0.m7516a(context3));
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
                    c5249b1.f17954y = str6;
                    if (!TextUtils.isEmpty(string3)) {
                        C20856m.m27427h(context3);
                        Resources resources2 = context3.getResources();
                        if (TextUtils.isEmpty(strM7516a)) {
                            strM7516a = C5174M0.m7516a(context3);
                        }
                        int identifier2 = resources2.getIdentifier("admob_app_id", "string", strM7516a);
                        if (identifier2 == 0) {
                            string4 = null;
                        } else {
                            try {
                                string4 = resources2.getString(identifier2);
                            } catch (Resources.NotFoundException unused6) {
                                string4 = null;
                            }
                        }
                        c5249b1.f17940H = string4;
                    }
                    if (z17) {
                        c5249b1.mo7589j().f18220H.m7869c("App measurement enabled for app package, google app id", c5249b1.f17944c, TextUtils.isEmpty(c5249b1.f17954y) ? c5249b1.f17940H : c5249b1.f17954y);
                    }
                    break;
                } catch (IllegalStateException e10) {
                    c5249b1.mo7589j().f18224f.m7869c("Fetching Google App Id failed with exception. appId", C5315m0.m7789m(packageName), e10);
                }
                List<String> listAsList = null;
                c5249b1.f17951k = null;
                C5296j c5296j3 = c5198r3.f17823g;
                c5296j3.getClass();
                C20856m.m27424e("analytics.safelisted_events");
                Bundle bundleM7739l = c5296j3.m7739l();
                if (bundleM7739l != null) {
                    if (bundleM7739l.containsKey("analytics.safelisted_events")) {
                        numValueOf = Integer.valueOf(bundleM7739l.getInt("analytics.safelisted_events"));
                    }
                    if (numValueOf != null) {
                        try {
                            stringArray = c5296j3.f18376a.f17811a.getResources().getStringArray(numValueOf.intValue());
                            if (stringArray == null) {
                                listAsList = Arrays.asList(stringArray);
                                break;
                            }
                        } catch (Resources.NotFoundException e11) {
                            c5296j3.mo7589j().f18224f.m7867a(e11, "Failed to load string array from metadata: resource not found");
                        }
                    }
                    if (listAsList == null) {
                        c5249b1.f17951k = listAsList;
                    } else if (listAsList.isEmpty()) {
                        c5249b1.mo7589j().f18229l.m7868b("Safelisted event list is empty. Ignoring");
                    } else {
                        it2 = listAsList.iterator();
                        do {
                            if (it2.hasNext()) {
                                c5249b1.f17951k = listAsList;
                            }
                        } while (c5249b1.m7965e().m7912f0("safelisted event", it2.next()));
                    }
                    if (packageManager != null) {
                        c5249b1.f17953x = C23512a.m29829i(context3) ? 1 : 0;
                    } else {
                        c5249b1.f17953x = 0;
                    }
                    c5249b1.f18376a.f17826h0.incrementAndGet();
                    c5249b1.f18132b = true;
                    c5393z2 = new C5393z2(c5198r2);
                    c5393z2.m7750o();
                    c5198r2.f17810Z = c5393z2;
                    if (!c5393z2.f18132b) {
                        throw new IllegalStateException("Can't initialize twice");
                    }
                    c5393z2.f18480c = (JobScheduler) c5393z2.f18376a.f17811a.getSystemService("jobscheduler");
                    c5393z2.f18376a.f17826h0.incrementAndGet();
                    c5393z2.f18132b = true;
                    c5315m0 = c5198r2.f17828j;
                    C5198R0.m7584h(c5315m0);
                    c5327o0 = c5315m0.f18230x;
                    c5327o0.m7867a(118003L, "App measurement initialized, version");
                    C5198R0.m7584h(c5315m0);
                    c5327o0.m7868b("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                    strM7642p = c5249b0.m7642p();
                    zIsEmpty = TextUtils.isEmpty(c5198r2.f17813b);
                    c5296j = c5198r2.f17823g;
                    if (zIsEmpty) {
                        if (c5331o4.m7916k0(strM7642p, c5296j.f18129c)) {
                            C5198R0.m7584h(c5315m0);
                            c5327o0.m7868b("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                        } else {
                            C5198R0.m7584h(c5315m0);
                            c5327o0.m7868b("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app " + strM7642p);
                        }
                    }
                    C5198R0.m7584h(c5315m0);
                    c5315m0.f18231y.m7868b("Debug-level message logging enabled");
                    i10 = c5198r2.f17822f0;
                    atomicInteger = c5198r2.f17826h0;
                    if (i10 != atomicInteger.get()) {
                        C5198R0.m7584h(c5315m0);
                        c5315m0.f18224f.m7869c("Not all components initialized", Integer.valueOf(c5198r2.f17822f0), Integer.valueOf(atomicInteger.get()));
                    }
                    c5198r2.f17812a0 = true;
                    C17279x0 c17279x0 = c5145g1.f17500g;
                    C5184O0 c5184o1 = c5198r2.f17829k;
                    C5198R0.m7584h(c5184o1);
                    c5184o1.mo7517g();
                    c5202s = C5153I.f17550Q0;
                    if (c5296j.m7745r(null, c5202s) || c5198r2.m7597r().m8023q() != C17057S1.b.CLIENT_UPLOAD_ELIGIBLE) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    C17256t5.m21730a();
                    if (c5296j.m7745r(null, C5153I.f17560V0)) {
                        C5198R0.m7583g(c5331o4);
                        c5331o4.mo7517g();
                        if (c5331o4.m7922q0() == 1) {
                            C5198R0.m7583g(c5331o4);
                            c5331o4.mo7517g();
                            intentFilter = new IntentFilter();
                            intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                            c5198r1 = c5331o4.f18376a;
                            if (c5198r1.f17823g.m7745r(null, c5202s)) {
                                intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                            }
                            C20117a.m26663c(c5198r1.f17811a, new C5343q4(c5198r1), intentFilter, null, 2);
                            c5331o4.mo7589j().f18231y.m7868b("Registered app receiver");
                        } else if (z10) {
                            C5198R0.m7583g(c5331o4);
                            c5331o4.mo7517g();
                            intentFilter = new IntentFilter();
                            intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                            c5198r1 = c5331o4.f18376a;
                            if (c5198r1.f17823g.m7745r(null, c5202s)) {
                                intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                            }
                            C20117a.m26663c(c5198r1.f17811a, new C5343q4(c5198r1), intentFilter, null, 2);
                            c5331o4.mo7589j().f18231y.m7868b("Registered app receiver");
                        }
                    } else if (z10) {
                        C5198R0.m7583g(c5331o4);
                        c5331o4.mo7517g();
                        intentFilter = new IntentFilter();
                        intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                        c5198r1 = c5331o4.f18376a;
                        if (c5198r1.f17823g.m7745r(null, c5202s)) {
                            intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                        }
                        C20117a.m26663c(c5198r1.f17811a, new C5343q4(c5198r1), intentFilter, null, 2);
                        c5331o4.mo7589j().f18231y.m7868b("Registered app receiver");
                    }
                    if (z10) {
                        c5198r2.m7597r().m8022p(C5153I.f17521C.m7600a(null).longValue());
                    }
                    C5198R0.m7583g(c5381x0);
                    c5387y1M7991s = c5381x0.m7991s();
                    enumC5115A1M7742o = c5296j.m7742o("google_analytics_default_allow_ad_storage", false);
                    enumC5115A1M7742o2 = c5296j.m7742o("google_analytics_default_allow_analytics_storage", false);
                    enumC5115A1 = EnumC5115A1.UNINITIALIZED;
                    c5155i1 = c5198r2.f17802M;
                    if ((enumC5115A1M7742o == enumC5115A1 || enumC5115A1M7742o2 != enumC5115A1) && C5387y1.m8007h(-10, c5381x0.m7989q().getInt("consent_source", 100))) {
                        EnumMap enumMap = new EnumMap(C5387y1.a.class);
                        enumMap.put(C5387y1.a.AD_STORAGE, enumC5115A1M7742o);
                        enumMap.put(C5387y1.a.ANALYTICS_STORAGE, enumC5115A1M7742o2);
                        c5387y1 = new C5387y1(enumMap, -10);
                        z11 = false;
                    } else {
                        if (TextUtils.isEmpty(c5198r2.m7594o().m7643q()) || !((i11 = c5387y1M7991s.f18466b) == 0 || i11 == 30 || i11 == 10 || i11 == 30 || i11 == 30 || i11 == 40)) {
                            z11 = false;
                            if (TextUtils.isEmpty(c5198r2.m7594o().m7643q()) && c17279x0 != null && (bundle3 = c17279x0.f55368g) != null && C5387y1.m8007h(30, c5381x0.m7989q().getInt("consent_source", 100))) {
                                c5387y1 = C5387y1.m8002b(30, bundle3);
                                Iterator<EnumC5115A1> it3 = c5387y1.f18465a.values().iterator();
                                do {
                                    if (it3.hasNext()) {
                                    }
                                } while (it3.next() == EnumC5115A1.UNINITIALIZED);
                            }
                        } else {
                            C5198R0.m7582e(c5155i1);
                            z11 = false;
                            c5155i1.m7474t(new C5387y1(-10), false);
                        }
                        c5387y1 = null;
                    }
                    if (c5387y1 != null) {
                        C5198R0.m7582e(c5155i1);
                        c5155i1.m7474t(c5387y1, true);
                        c5387y1M7991s = c5387y1;
                    }
                    C5198R0.m7582e(c5155i1);
                    c5155i1.m7473s(c5387y1M7991s);
                    c5381x0.mo7517g();
                    int i14 = C5385y.m7995b(c5381x0.m7989q().getString("dma_consent_settings", null)).f18454a;
                    enumC5115A1M7742o3 = c5296j.m7742o("google_analytics_default_allow_ad_personalization_signals", true);
                    if (enumC5115A1M7742o3 != enumC5115A1) {
                        C5198R0.m7584h(c5315m0);
                        c5315m0.f18220H.m7867a(enumC5115A1M7742o3, "Default ad personalization consent from Manifest");
                    }
                    enumC5115A1M7742o4 = c5296j.m7742o("google_analytics_default_allow_ad_user_data", true);
                    c5198r0 = c5155i1.f18376a;
                    if (enumC5115A1M7742o4 == enumC5115A1 && C5387y1.m8007h(-10, i14)) {
                        C5198R0.m7582e(c5155i1);
                        EnumMap enumMap2 = new EnumMap(C5387y1.a.class);
                        enumMap2.put(C5387y1.a.AD_USER_DATA, enumC5115A1M7742o4);
                        c5155i1.m7472r(new C5385y((EnumMap<C5387y1.a, EnumC5115A1>) enumMap2, -10, (Boolean) null, (String) null), true);
                    } else {
                        if (!TextUtils.isEmpty(c5198r2.m7594o().m7643q()) || (i14 != 0 && i14 != 30)) {
                            if (TextUtils.isEmpty(c5198r2.m7594o().m7643q()) && c17279x0 != null && (bundle2 = c17279x0.f55368g) != null && C5387y1.m8007h(30, i14)) {
                                c5385yM7994a = C5385y.m7994a(30, bundle2);
                                it = c5385yM7994a.f18458e.values().iterator();
                                while (it.hasNext()) {
                                    if (it.next() != EnumC5115A1.UNINITIALIZED) {
                                        C5198R0.m7582e(c5155i1);
                                        c5155i1.m7472r(c5385yM7994a, true);
                                    }
                                }
                            }
                            if (TextUtils.isEmpty(c5198r2.m7594o().m7643q()) && c17279x0 != null && (bundle = c17279x0.f55368g) != null && c5381x0.f18419H.m7413a() == null && (boolM7996c = C5385y.m7996c(bundle)) != null) {
                                C5198R0.m7582e(c5155i1);
                                String string5 = boolM7996c.toString();
                                c5198r0.f17800H.getClass();
                                z12 = z11;
                                c5155i1.m7460B(c17279x0.f55366e, "allow_personalized_ads", string5, z12, System.currentTimeMillis());
                                c5155i2 = c5155i1;
                            }
                            boolM7744q = c5296j.m7744q("google_analytics_tcf_data_enabled");
                            if (boolM7744q == null) {
                                zBooleanValue = true;
                            } else {
                                zBooleanValue = boolM7744q.booleanValue();
                            }
                            if (zBooleanValue) {
                                C5198R0.m7584h(c5315m0);
                                c5315m0.f18231y.m7868b("TCF client enabled.");
                                C5198R0.m7582e(c5155i2);
                                c5155i2.mo7517g();
                                c5155i2.mo7589j().f18231y.m7868b("Register tcfPrefChangeListener.");
                                if (c5155i2.f17645W == null) {
                                    c5155i2.f17646X = new C5263d2(c5155i2, c5198r0);
                                    SharedPreferencesOnSharedPreferenceChangeListenerC5214U1 sharedPreferencesOnSharedPreferenceChangeListenerC5214U1 = new SharedPreferencesOnSharedPreferenceChangeListenerC5214U1();
                                    sharedPreferencesOnSharedPreferenceChangeListenerC5214U1.f17878a = c5155i2;
                                    c5155i2.f17645W = sharedPreferencesOnSharedPreferenceChangeListenerC5214U1;
                                }
                                c5155i2.m7964d().m7988p().registerOnSharedPreferenceChangeListener(c5155i2.f17645W);
                                C5198R0.m7582e(c5155i2);
                                c5155i2.m7465G();
                            }
                            c5386y0 = c5381x0.f18436g;
                            jM7999a = c5386y0.m7999a();
                            j10 = c5198r2.f17827i0;
                            if (jM7999a == 0) {
                                C5198R0.m7584h(c5315m0);
                                c5315m0.f18220H.m7867a(Long.valueOf(j10), "Persisting first open");
                                c5386y0.m8000b(j10);
                            }
                            C5198R0.m7582e(c5155i2);
                            c5361t4 = c5155i2.f17642T;
                            if (c5361t4.m7962b() && c5361t4.m7963c()) {
                                C5381x0 c5381x1 = c5361t4.f18372a.f17825h;
                                C5198R0.m7583g(c5381x1);
                                c5381x1.f18429Z.m7414b(null);
                            }
                            if (c5198r2.m7591l()) {
                                zIsEmpty2 = TextUtils.isEmpty(c5198r2.m7594o().m7643q());
                                c5114a0 = c5381x0.f18437h;
                                if (zIsEmpty2) {
                                    c5249b0M7594o2 = c5198r2.m7594o();
                                    c5249b0M7594o2.m7749n();
                                    if (!TextUtils.isEmpty(c5249b0M7594o2.f17940H)) {
                                        c5198r2.m7599t();
                                        strM7643q = c5198r2.m7594o().m7643q();
                                        c5381x0.mo7517g();
                                        string2 = c5381x0.m7989q().getString("gmp_app_id", null);
                                        C5249b0 c5249b0M7594o3 = c5198r2.m7594o();
                                        c5249b0M7594o3.m7749n();
                                        str5 = c5249b0M7594o3.f17940H;
                                        c5381x0.mo7517g();
                                        if (C5331o4.m7876V(strM7643q, string2, str5, c5381x0.m7989q().getString("admob_app_id", null))) {
                                            C5198R0.m7584h(c5315m0);
                                            c5315m0.f18230x.m7868b("Rechecking which service to use due to a GMP App Id change");
                                            c5381x0.mo7517g();
                                            c5381x0.mo7517g();
                                            if (c5381x0.m7989q().contains("measurement_enabled")) {
                                                boolValueOf = Boolean.valueOf(c5381x0.m7989q().getBoolean("measurement_enabled", true));
                                            } else {
                                                boolValueOf = null;
                                            }
                                            SharedPreferences.Editor editorEdit2 = c5381x0.m7989q().edit();
                                            editorEdit2.clear();
                                            editorEdit2.apply();
                                            if (boolValueOf != null) {
                                                c5381x0.mo7517g();
                                                SharedPreferences.Editor editorEdit3 = c5381x0.m7989q().edit();
                                                editorEdit3.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                editorEdit3.apply();
                                            }
                                            c5198r2.m7595p().m7726r();
                                            c5198r2.f17807W.m7496v();
                                            c5198r2.f17807W.m7495u();
                                            c5386y0.m8000b(j10);
                                            c5114a0.m7414b(null);
                                        }
                                        String strM7643q2 = c5198r2.m7594o().m7643q();
                                        c5381x0.mo7517g();
                                        SharedPreferences.Editor editorEdit4 = c5381x0.m7989q().edit();
                                        editorEdit4.putString("gmp_app_id", strM7643q2);
                                        editorEdit4.apply();
                                        C5249b0 c5249b0M7594o4 = c5198r2.m7594o();
                                        c5249b0M7594o4.m7749n();
                                        String str10 = c5249b0M7594o4.f17940H;
                                        c5381x0.mo7517g();
                                        SharedPreferences.Editor editorEdit5 = c5381x0.m7989q().edit();
                                        editorEdit5.putString("admob_app_id", str10);
                                        editorEdit5.apply();
                                    }
                                } else {
                                    c5198r2.m7599t();
                                    strM7643q = c5198r2.m7594o().m7643q();
                                    c5381x0.mo7517g();
                                    string2 = c5381x0.m7989q().getString("gmp_app_id", null);
                                    C5249b0 c5249b0M7594o5 = c5198r2.m7594o();
                                    c5249b0M7594o5.m7749n();
                                    str5 = c5249b0M7594o5.f17940H;
                                    c5381x0.mo7517g();
                                    if (C5331o4.m7876V(strM7643q, string2, str5, c5381x0.m7989q().getString("admob_app_id", null))) {
                                        C5198R0.m7584h(c5315m0);
                                        c5315m0.f18230x.m7868b("Rechecking which service to use due to a GMP App Id change");
                                        c5381x0.mo7517g();
                                        c5381x0.mo7517g();
                                        if (c5381x0.m7989q().contains("measurement_enabled")) {
                                            boolValueOf = Boolean.valueOf(c5381x0.m7989q().getBoolean("measurement_enabled", true));
                                        } else {
                                            boolValueOf = null;
                                        }
                                        SharedPreferences.Editor editorEdit6 = c5381x0.m7989q().edit();
                                        editorEdit6.clear();
                                        editorEdit6.apply();
                                        if (boolValueOf != null) {
                                            c5381x0.mo7517g();
                                            SharedPreferences.Editor editorEdit7 = c5381x0.m7989q().edit();
                                            editorEdit7.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                            editorEdit7.apply();
                                        }
                                        c5198r2.m7595p().m7726r();
                                        c5198r2.f17807W.m7496v();
                                        c5198r2.f17807W.m7495u();
                                        c5386y0.m8000b(j10);
                                        c5114a0.m7414b(null);
                                    }
                                    String strM7643q3 = c5198r2.m7594o().m7643q();
                                    c5381x0.mo7517g();
                                    SharedPreferences.Editor editorEdit8 = c5381x0.m7989q().edit();
                                    editorEdit8.putString("gmp_app_id", strM7643q3);
                                    editorEdit8.apply();
                                    C5249b0 c5249b0M7594o6 = c5198r2.m7594o();
                                    c5249b0M7594o6.m7749n();
                                    String str11 = c5249b0M7594o6.f17940H;
                                    c5381x0.mo7517g();
                                    SharedPreferences.Editor editorEdit9 = c5381x0.m7989q().edit();
                                    editorEdit9.putString("admob_app_id", str11);
                                    editorEdit9.apply();
                                }
                                if (!c5381x0.m7991s().m8009i(C5387y1.a.ANALYTICS_STORAGE)) {
                                    c5114a0.m7414b(null);
                                }
                                C5198R0.m7582e(c5155i2);
                                c5155i2.m7468J(c5114a0.m7413a());
                                C5198R0.m7583g(c5331o4);
                                try {
                                    c5331o4.f18376a.f17811a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                } catch (ClassNotFoundException unused7) {
                                    C5114A0 c5114a1 = c5381x0.f18428Y;
                                    if (!TextUtils.isEmpty(c5114a1.m7413a())) {
                                        C5198R0.m7584h(c5315m0);
                                        c5315m0.f18227j.m7868b("Remote config removed with active feature rollouts");
                                        c5114a1.m7414b(null);
                                    }
                                }
                                if (TextUtils.isEmpty(c5198r2.m7594o().m7643q())) {
                                    c5249b0M7594o = c5198r2.m7594o();
                                    c5249b0M7594o.m7749n();
                                    if (TextUtils.isEmpty(c5249b0M7594o.f17940H)) {
                                        c5296j2 = c5296j;
                                    } else {
                                        zM7588i = c5198r2.m7588i();
                                        sharedPreferences = c5381x0.f18432c;
                                        if (sharedPreferences == null) {
                                            zContains = z12;
                                        } else {
                                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                                        }
                                        if (zContains) {
                                            c5296j2 = c5296j;
                                        } else {
                                            c5296j2 = c5296j;
                                            boolM7744q2 = c5296j2.m7744q("firebase_analytics_collection_deactivated");
                                            if (boolM7744q2 == null && boolM7744q2.booleanValue()) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            if (!z13) {
                                                c5381x0.m7987o(!zM7588i);
                                            }
                                        }
                                        if (zM7588i) {
                                            C5198R0.m7582e(c5155i2);
                                            c5155i2.m7462D();
                                        }
                                        C5122B3 c5122b3 = c5198r2.f17830l;
                                        C5198R0.m7582e(c5122b3);
                                        c5122b3.f17411e.m7485a();
                                        c5198r2.m7598s().m7493s(new AtomicReference<>());
                                        c5198r2.m7598s().m7492r(c5381x0.f18431b0.m8018a());
                                    }
                                } else {
                                    zM7588i = c5198r2.m7588i();
                                    sharedPreferences = c5381x0.f18432c;
                                    if (sharedPreferences == null) {
                                        zContains = z12;
                                    } else {
                                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                                    }
                                    if (zContains) {
                                        c5296j2 = c5296j;
                                        boolM7744q2 = c5296j2.m7744q("firebase_analytics_collection_deactivated");
                                        if (boolM7744q2 == null) {
                                            z13 = false;
                                        } else {
                                            z13 = false;
                                        }
                                        if (!z13) {
                                            c5381x0.m7987o(!zM7588i);
                                        }
                                    } else {
                                        c5296j2 = c5296j;
                                    }
                                    if (zM7588i) {
                                        C5198R0.m7582e(c5155i2);
                                        c5155i2.m7462D();
                                    }
                                    C5122B3 c5122b4 = c5198r2.f17830l;
                                    C5198R0.m7582e(c5122b4);
                                    c5122b4.f17411e.m7485a();
                                    c5198r2.m7598s().m7493s(new AtomicReference<>());
                                    c5198r2.m7598s().m7492r(c5381x0.f18431b0.m8018a());
                                }
                                break;
                            } else {
                                if (c5198r2.m7588i()) {
                                    C5198R0.m7583g(c5331o4);
                                    if (!c5331o4.m7917l0("android.permission.INTERNET")) {
                                        C5198R0.m7584h(c5315m0);
                                        c5315m0.f18224f.m7868b("App is missing INTERNET permission");
                                    }
                                    if (!c5331o4.m7917l0("android.permission.ACCESS_NETWORK_STATE")) {
                                        C5198R0.m7584h(c5315m0);
                                        c5315m0.f18224f.m7868b("App is missing ACCESS_NETWORK_STATE permission");
                                    }
                                    context = c5198r2.f17811a;
                                    if (!C23514c.m29838a(context).m29837c() && !c5296j.m7748u()) {
                                        if (!C5331o4.m7873R(context)) {
                                            C5198R0.m7584h(c5315m0);
                                            c5315m0.f18224f.m7868b("AppMeasurementReceiver not registered/enabled");
                                        }
                                        if (!C5331o4.m7881e0(context)) {
                                            C5198R0.m7584h(c5315m0);
                                            c5315m0.f18224f.m7868b("AppMeasurementService not registered/enabled");
                                        }
                                    }
                                    C5198R0.m7584h(c5315m0);
                                    c5315m0.f18224f.m7868b("Uploading is not possible. App measurement disabled");
                                }
                                c5296j2 = c5296j;
                                c5198r0 = c5198r0;
                            }
                            C17256t5.m21730a();
                            if (c5296j2.m7745r(null, C5153I.f17560V0)) {
                                C5198R0.m7583g(c5331o4);
                                c5331o4.mo7517g();
                                if (c5331o4.m7922q0() == 1) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    long jIntValue = (((long) C5153I.f17627v0.m7600a(null).intValue()) * 1000) + ((long) new Random().nextInt(5000));
                                    c5198r2.f17800H.getClass();
                                    jMax = Math.max(500L, jIntValue - SystemClock.elapsedRealtime());
                                    if (jMax > 500) {
                                        C5198R0.m7584h(c5315m0);
                                        c5315m0.f18220H.m7867a(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                    }
                                    C5198R0.m7582e(c5155i2);
                                    c5155i2.mo7517g();
                                    if (c5155i2.f17657x == null) {
                                        c5155i2.f17657x = new C5224W1(c5155i2, c5198r0);
                                    }
                                    c5155i2.f17657x.m7968b(jMax);
                                }
                            }
                            c5381x0.f18421M.m7978a(true);
                            return;
                        }
                        C5198R0.m7582e(c5155i1);
                        c5155i1.m7472r(new C5385y((Boolean) null, -10, (Boolean) null, (String) null), true);
                    }
                    c5155i2 = c5155i1;
                    z12 = z11;
                    boolM7744q = c5296j.m7744q("google_analytics_tcf_data_enabled");
                    if (boolM7744q == null) {
                        zBooleanValue = true;
                    } else {
                        zBooleanValue = boolM7744q.booleanValue();
                    }
                    if (zBooleanValue) {
                        C5198R0.m7584h(c5315m0);
                        c5315m0.f18231y.m7868b("TCF client enabled.");
                        C5198R0.m7582e(c5155i2);
                        c5155i2.mo7517g();
                        c5155i2.mo7589j().f18231y.m7868b("Register tcfPrefChangeListener.");
                        if (c5155i2.f17645W == null) {
                            c5155i2.f17646X = new C5263d2(c5155i2, c5198r0);
                            SharedPreferencesOnSharedPreferenceChangeListenerC5214U1 sharedPreferencesOnSharedPreferenceChangeListenerC5214U2 = new SharedPreferencesOnSharedPreferenceChangeListenerC5214U1();
                            sharedPreferencesOnSharedPreferenceChangeListenerC5214U2.f17878a = c5155i2;
                            c5155i2.f17645W = sharedPreferencesOnSharedPreferenceChangeListenerC5214U2;
                        }
                        c5155i2.m7964d().m7988p().registerOnSharedPreferenceChangeListener(c5155i2.f17645W);
                        C5198R0.m7582e(c5155i2);
                        c5155i2.m7465G();
                    }
                    c5386y0 = c5381x0.f18436g;
                    jM7999a = c5386y0.m7999a();
                    j10 = c5198r2.f17827i0;
                    if (jM7999a == 0) {
                        C5198R0.m7584h(c5315m0);
                        c5315m0.f18220H.m7867a(Long.valueOf(j10), "Persisting first open");
                        c5386y0.m8000b(j10);
                    }
                    C5198R0.m7582e(c5155i2);
                    c5361t4 = c5155i2.f17642T;
                    if (c5361t4.m7962b()) {
                        C5381x0 c5381x2 = c5361t4.f18372a.f17825h;
                        C5198R0.m7583g(c5381x2);
                        c5381x2.f18429Z.m7414b(null);
                    }
                    if (c5198r2.m7591l()) {
                        if (c5198r2.m7588i()) {
                            C5198R0.m7583g(c5331o4);
                            if (!c5331o4.m7917l0("android.permission.INTERNET")) {
                                C5198R0.m7584h(c5315m0);
                                c5315m0.f18224f.m7868b("App is missing INTERNET permission");
                            }
                            if (!c5331o4.m7917l0("android.permission.ACCESS_NETWORK_STATE")) {
                                C5198R0.m7584h(c5315m0);
                                c5315m0.f18224f.m7868b("App is missing ACCESS_NETWORK_STATE permission");
                            }
                            context = c5198r2.f17811a;
                            if (!C23514c.m29838a(context).m29837c()) {
                                if (!C5331o4.m7873R(context)) {
                                    C5198R0.m7584h(c5315m0);
                                    c5315m0.f18224f.m7868b("AppMeasurementReceiver not registered/enabled");
                                }
                                if (!C5331o4.m7881e0(context)) {
                                    C5198R0.m7584h(c5315m0);
                                    c5315m0.f18224f.m7868b("AppMeasurementService not registered/enabled");
                                }
                            }
                            C5198R0.m7584h(c5315m0);
                            c5315m0.f18224f.m7868b("Uploading is not possible. App measurement disabled");
                        }
                        c5296j2 = c5296j;
                        c5198r0 = c5198r0;
                    } else {
                        zIsEmpty2 = TextUtils.isEmpty(c5198r2.m7594o().m7643q());
                        c5114a0 = c5381x0.f18437h;
                        if (zIsEmpty2) {
                            c5249b0M7594o2 = c5198r2.m7594o();
                            c5249b0M7594o2.m7749n();
                            if (!TextUtils.isEmpty(c5249b0M7594o2.f17940H)) {
                                c5198r2.m7599t();
                                strM7643q = c5198r2.m7594o().m7643q();
                                c5381x0.mo7517g();
                                string2 = c5381x0.m7989q().getString("gmp_app_id", null);
                                C5249b0 c5249b0M7594o7 = c5198r2.m7594o();
                                c5249b0M7594o7.m7749n();
                                str5 = c5249b0M7594o7.f17940H;
                                c5381x0.mo7517g();
                                if (C5331o4.m7876V(strM7643q, string2, str5, c5381x0.m7989q().getString("admob_app_id", null))) {
                                    C5198R0.m7584h(c5315m0);
                                    c5315m0.f18230x.m7868b("Rechecking which service to use due to a GMP App Id change");
                                    c5381x0.mo7517g();
                                    c5381x0.mo7517g();
                                    if (c5381x0.m7989q().contains("measurement_enabled")) {
                                        boolValueOf = Boolean.valueOf(c5381x0.m7989q().getBoolean("measurement_enabled", true));
                                    } else {
                                        boolValueOf = null;
                                    }
                                    SharedPreferences.Editor editorEdit10 = c5381x0.m7989q().edit();
                                    editorEdit10.clear();
                                    editorEdit10.apply();
                                    if (boolValueOf != null) {
                                        c5381x0.mo7517g();
                                        SharedPreferences.Editor editorEdit11 = c5381x0.m7989q().edit();
                                        editorEdit11.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                        editorEdit11.apply();
                                    }
                                    c5198r2.m7595p().m7726r();
                                    c5198r2.f17807W.m7496v();
                                    c5198r2.f17807W.m7495u();
                                    c5386y0.m8000b(j10);
                                    c5114a0.m7414b(null);
                                }
                                String strM7643q4 = c5198r2.m7594o().m7643q();
                                c5381x0.mo7517g();
                                SharedPreferences.Editor editorEdit12 = c5381x0.m7989q().edit();
                                editorEdit12.putString("gmp_app_id", strM7643q4);
                                editorEdit12.apply();
                                C5249b0 c5249b0M7594o8 = c5198r2.m7594o();
                                c5249b0M7594o8.m7749n();
                                String str12 = c5249b0M7594o8.f17940H;
                                c5381x0.mo7517g();
                                SharedPreferences.Editor editorEdit13 = c5381x0.m7989q().edit();
                                editorEdit13.putString("admob_app_id", str12);
                                editorEdit13.apply();
                            }
                        } else {
                            c5198r2.m7599t();
                            strM7643q = c5198r2.m7594o().m7643q();
                            c5381x0.mo7517g();
                            string2 = c5381x0.m7989q().getString("gmp_app_id", null);
                            C5249b0 c5249b0M7594o9 = c5198r2.m7594o();
                            c5249b0M7594o9.m7749n();
                            str5 = c5249b0M7594o9.f17940H;
                            c5381x0.mo7517g();
                            if (C5331o4.m7876V(strM7643q, string2, str5, c5381x0.m7989q().getString("admob_app_id", null))) {
                                C5198R0.m7584h(c5315m0);
                                c5315m0.f18230x.m7868b("Rechecking which service to use due to a GMP App Id change");
                                c5381x0.mo7517g();
                                c5381x0.mo7517g();
                                if (c5381x0.m7989q().contains("measurement_enabled")) {
                                    boolValueOf = Boolean.valueOf(c5381x0.m7989q().getBoolean("measurement_enabled", true));
                                } else {
                                    boolValueOf = null;
                                }
                                SharedPreferences.Editor editorEdit14 = c5381x0.m7989q().edit();
                                editorEdit14.clear();
                                editorEdit14.apply();
                                if (boolValueOf != null) {
                                    c5381x0.mo7517g();
                                    SharedPreferences.Editor editorEdit15 = c5381x0.m7989q().edit();
                                    editorEdit15.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                    editorEdit15.apply();
                                }
                                c5198r2.m7595p().m7726r();
                                c5198r2.f17807W.m7496v();
                                c5198r2.f17807W.m7495u();
                                c5386y0.m8000b(j10);
                                c5114a0.m7414b(null);
                            }
                            String strM7643q5 = c5198r2.m7594o().m7643q();
                            c5381x0.mo7517g();
                            SharedPreferences.Editor editorEdit16 = c5381x0.m7989q().edit();
                            editorEdit16.putString("gmp_app_id", strM7643q5);
                            editorEdit16.apply();
                            C5249b0 c5249b0M7594o10 = c5198r2.m7594o();
                            c5249b0M7594o10.m7749n();
                            String str13 = c5249b0M7594o10.f17940H;
                            c5381x0.mo7517g();
                            SharedPreferences.Editor editorEdit17 = c5381x0.m7989q().edit();
                            editorEdit17.putString("admob_app_id", str13);
                            editorEdit17.apply();
                        }
                        if (!c5381x0.m7991s().m8009i(C5387y1.a.ANALYTICS_STORAGE)) {
                            c5114a0.m7414b(null);
                        }
                        C5198R0.m7582e(c5155i2);
                        c5155i2.m7468J(c5114a0.m7413a());
                        C5198R0.m7583g(c5331o4);
                        c5331o4.f18376a.f17811a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                        if (TextUtils.isEmpty(c5198r2.m7594o().m7643q())) {
                            c5249b0M7594o = c5198r2.m7594o();
                            c5249b0M7594o.m7749n();
                            if (TextUtils.isEmpty(c5249b0M7594o.f17940H)) {
                                zM7588i = c5198r2.m7588i();
                                sharedPreferences = c5381x0.f18432c;
                                if (sharedPreferences == null) {
                                    zContains = z12;
                                } else {
                                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                                }
                                if (zContains) {
                                    c5296j2 = c5296j;
                                    boolM7744q2 = c5296j2.m7744q("firebase_analytics_collection_deactivated");
                                    if (boolM7744q2 == null) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                    if (!z13) {
                                        c5381x0.m7987o(!zM7588i);
                                    }
                                } else {
                                    c5296j2 = c5296j;
                                }
                                if (zM7588i) {
                                    C5198R0.m7582e(c5155i2);
                                    c5155i2.m7462D();
                                }
                                C5122B3 c5122b5 = c5198r2.f17830l;
                                C5198R0.m7582e(c5122b5);
                                c5122b5.f17411e.m7485a();
                                c5198r2.m7598s().m7493s(new AtomicReference<>());
                                c5198r2.m7598s().m7492r(c5381x0.f18431b0.m8018a());
                            } else {
                                c5296j2 = c5296j;
                            }
                        } else {
                            zM7588i = c5198r2.m7588i();
                            sharedPreferences = c5381x0.f18432c;
                            if (sharedPreferences == null) {
                                zContains = z12;
                            } else {
                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                            }
                            if (zContains) {
                                c5296j2 = c5296j;
                                boolM7744q2 = c5296j2.m7744q("firebase_analytics_collection_deactivated");
                                if (boolM7744q2 == null) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (!z13) {
                                    c5381x0.m7987o(!zM7588i);
                                }
                            } else {
                                c5296j2 = c5296j;
                            }
                            if (zM7588i) {
                                C5198R0.m7582e(c5155i2);
                                c5155i2.m7462D();
                            }
                            C5122B3 c5122b6 = c5198r2.f17830l;
                            C5198R0.m7582e(c5122b6);
                            c5122b6.f17411e.m7485a();
                            c5198r2.m7598s().m7493s(new AtomicReference<>());
                            c5198r2.m7598s().m7492r(c5381x0.f18431b0.m8018a());
                        }
                    }
                    C17256t5.m21730a();
                    if (c5296j2.m7745r(null, C5153I.f17560V0)) {
                        C5198R0.m7583g(c5331o4);
                        c5331o4.mo7517g();
                        if (c5331o4.m7922q0() == 1) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            long jIntValue2 = (((long) C5153I.f17627v0.m7600a(null).intValue()) * 1000) + ((long) new Random().nextInt(5000));
                            c5198r2.f17800H.getClass();
                            jMax = Math.max(500L, jIntValue2 - SystemClock.elapsedRealtime());
                            if (jMax > 500) {
                                C5198R0.m7584h(c5315m0);
                                c5315m0.f18220H.m7867a(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                            }
                            C5198R0.m7582e(c5155i2);
                            c5155i2.mo7517g();
                            if (c5155i2.f17657x == null) {
                                c5155i2.f17657x = new C5224W1(c5155i2, c5198r0);
                            }
                            c5155i2.f17657x.m7968b(jMax);
                        }
                    }
                    c5381x0.f18421M.m7978a(true);
                    return;
                }
                c5296j3.mo7589j().f18224f.m7868b("Failed to load metadata: Metadata bundle is null");
                numValueOf = null;
                if (numValueOf != null) {
                    stringArray = c5296j3.f18376a.f17811a.getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        listAsList = Arrays.asList(stringArray);
                        break;
                    }
                }
                if (listAsList == null) {
                    c5249b1.f17951k = listAsList;
                } else if (listAsList.isEmpty()) {
                    c5249b1.mo7589j().f18229l.m7868b("Safelisted event list is empty. Ignoring");
                } else {
                    it2 = listAsList.iterator();
                    do {
                        if (it2.hasNext()) {
                            c5249b1.f17951k = listAsList;
                        }
                    } while (c5249b1.m7965e().m7912f0("safelisted event", it2.next()));
                }
                if (packageManager != null) {
                    c5249b1.f17953x = C23512a.m29829i(context3) ? 1 : 0;
                } else {
                    c5249b1.f17953x = 0;
                }
                c5249b1.f18376a.f17826h0.incrementAndGet();
                c5249b1.f18132b = true;
                c5393z2 = new C5393z2(c5198r2);
                c5393z2.m7750o();
                c5198r2.f17810Z = c5393z2;
                if (!c5393z2.f18132b) {
                    throw new IllegalStateException("Can't initialize twice");
                }
                c5393z2.f18480c = (JobScheduler) c5393z2.f18376a.f17811a.getSystemService("jobscheduler");
                c5393z2.f18376a.f17826h0.incrementAndGet();
                c5393z2.f18132b = true;
                c5315m0 = c5198r2.f17828j;
                C5198R0.m7584h(c5315m0);
                c5327o0 = c5315m0.f18230x;
                c5327o0.m7867a(118003L, "App measurement initialized, version");
                C5198R0.m7584h(c5315m0);
                c5327o0.m7868b("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                strM7642p = c5249b0.m7642p();
                zIsEmpty = TextUtils.isEmpty(c5198r2.f17813b);
                c5296j = c5198r2.f17823g;
                if (zIsEmpty) {
                    if (c5331o4.m7916k0(strM7642p, c5296j.f18129c)) {
                        C5198R0.m7584h(c5315m0);
                        c5327o0.m7868b("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                    } else {
                        C5198R0.m7584h(c5315m0);
                        c5327o0.m7868b("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app " + strM7642p);
                    }
                }
                C5198R0.m7584h(c5315m0);
                c5315m0.f18231y.m7868b("Debug-level message logging enabled");
                i10 = c5198r2.f17822f0;
                atomicInteger = c5198r2.f17826h0;
                if (i10 != atomicInteger.get()) {
                    C5198R0.m7584h(c5315m0);
                    c5315m0.f18224f.m7869c("Not all components initialized", Integer.valueOf(c5198r2.f17822f0), Integer.valueOf(atomicInteger.get()));
                }
                c5198r2.f17812a0 = true;
                C17279x0 c17279x1 = c5145g1.f17500g;
                C5184O0 c5184o2 = c5198r2.f17829k;
                C5198R0.m7584h(c5184o2);
                c5184o2.mo7517g();
                c5202s = C5153I.f17550Q0;
                if (c5296j.m7745r(null, c5202s)) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                C17256t5.m21730a();
                if (c5296j.m7745r(null, C5153I.f17560V0)) {
                    C5198R0.m7583g(c5331o4);
                    c5331o4.mo7517g();
                    if (c5331o4.m7922q0() == 1) {
                        C5198R0.m7583g(c5331o4);
                        c5331o4.mo7517g();
                        intentFilter = new IntentFilter();
                        intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                        c5198r1 = c5331o4.f18376a;
                        if (c5198r1.f17823g.m7745r(null, c5202s)) {
                            intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                        }
                        C20117a.m26663c(c5198r1.f17811a, new C5343q4(c5198r1), intentFilter, null, 2);
                        c5331o4.mo7589j().f18231y.m7868b("Registered app receiver");
                    } else if (z10) {
                        C5198R0.m7583g(c5331o4);
                        c5331o4.mo7517g();
                        intentFilter = new IntentFilter();
                        intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                        c5198r1 = c5331o4.f18376a;
                        if (c5198r1.f17823g.m7745r(null, c5202s)) {
                            intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                        }
                        C20117a.m26663c(c5198r1.f17811a, new C5343q4(c5198r1), intentFilter, null, 2);
                        c5331o4.mo7589j().f18231y.m7868b("Registered app receiver");
                    }
                } else if (z10) {
                    C5198R0.m7583g(c5331o4);
                    c5331o4.mo7517g();
                    intentFilter = new IntentFilter();
                    intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    c5198r1 = c5331o4.f18376a;
                    if (c5198r1.f17823g.m7745r(null, c5202s)) {
                        intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                    }
                    C20117a.m26663c(c5198r1.f17811a, new C5343q4(c5198r1), intentFilter, null, 2);
                    c5331o4.mo7589j().f18231y.m7868b("Registered app receiver");
                }
                if (z10) {
                    c5198r2.m7597r().m8022p(C5153I.f17521C.m7600a(null).longValue());
                }
                C5198R0.m7583g(c5381x0);
                c5387y1M7991s = c5381x0.m7991s();
                enumC5115A1M7742o = c5296j.m7742o("google_analytics_default_allow_ad_storage", false);
                enumC5115A1M7742o2 = c5296j.m7742o("google_analytics_default_allow_analytics_storage", false);
                enumC5115A1 = EnumC5115A1.UNINITIALIZED;
                c5155i1 = c5198r2.f17802M;
                if (enumC5115A1M7742o == enumC5115A1) {
                    EnumMap enumMap3 = new EnumMap(C5387y1.a.class);
                    enumMap3.put(C5387y1.a.AD_STORAGE, enumC5115A1M7742o);
                    enumMap3.put(C5387y1.a.ANALYTICS_STORAGE, enumC5115A1M7742o2);
                    c5387y1 = new C5387y1(enumMap3, -10);
                    z11 = false;
                } else {
                    EnumMap enumMap4 = new EnumMap(C5387y1.a.class);
                    enumMap4.put(C5387y1.a.AD_STORAGE, enumC5115A1M7742o);
                    enumMap4.put(C5387y1.a.ANALYTICS_STORAGE, enumC5115A1M7742o2);
                    c5387y1 = new C5387y1(enumMap4, -10);
                    z11 = false;
                }
                if (c5387y1 != null) {
                    C5198R0.m7582e(c5155i1);
                    c5155i1.m7474t(c5387y1, true);
                    c5387y1M7991s = c5387y1;
                }
                C5198R0.m7582e(c5155i1);
                c5155i1.m7473s(c5387y1M7991s);
                c5381x0.mo7517g();
                int i15 = C5385y.m7995b(c5381x0.m7989q().getString("dma_consent_settings", null)).f18454a;
                enumC5115A1M7742o3 = c5296j.m7742o("google_analytics_default_allow_ad_personalization_signals", true);
                if (enumC5115A1M7742o3 != enumC5115A1) {
                    C5198R0.m7584h(c5315m0);
                    c5315m0.f18220H.m7867a(enumC5115A1M7742o3, "Default ad personalization consent from Manifest");
                }
                enumC5115A1M7742o4 = c5296j.m7742o("google_analytics_default_allow_ad_user_data", true);
                c5198r0 = c5155i1.f18376a;
                if (enumC5115A1M7742o4 == enumC5115A1) {
                    if (!TextUtils.isEmpty(c5198r2.m7594o().m7643q())) {
                        if (TextUtils.isEmpty(c5198r2.m7594o().m7643q())) {
                            c5385yM7994a = C5385y.m7994a(30, bundle2);
                            it = c5385yM7994a.f18458e.values().iterator();
                            while (it.hasNext()) {
                                if (it.next() != EnumC5115A1.UNINITIALIZED) {
                                    C5198R0.m7582e(c5155i1);
                                    c5155i1.m7472r(c5385yM7994a, true);
                                }
                            }
                        }
                        if (TextUtils.isEmpty(c5198r2.m7594o().m7643q())) {
                            c5155i2 = c5155i1;
                            z12 = z11;
                        } else {
                            c5155i2 = c5155i1;
                            z12 = z11;
                        }
                    } else {
                        if (TextUtils.isEmpty(c5198r2.m7594o().m7643q())) {
                            c5385yM7994a = C5385y.m7994a(30, bundle2);
                            it = c5385yM7994a.f18458e.values().iterator();
                            while (it.hasNext()) {
                                if (it.next() != EnumC5115A1.UNINITIALIZED) {
                                    C5198R0.m7582e(c5155i1);
                                    c5155i1.m7472r(c5385yM7994a, true);
                                }
                            }
                        }
                        if (TextUtils.isEmpty(c5198r2.m7594o().m7643q())) {
                            c5155i2 = c5155i1;
                            z12 = z11;
                        } else {
                            c5155i2 = c5155i1;
                            z12 = z11;
                        }
                    }
                } else if (!TextUtils.isEmpty(c5198r2.m7594o().m7643q())) {
                    if (TextUtils.isEmpty(c5198r2.m7594o().m7643q())) {
                        c5385yM7994a = C5385y.m7994a(30, bundle2);
                        it = c5385yM7994a.f18458e.values().iterator();
                        while (it.hasNext()) {
                            if (it.next() != EnumC5115A1.UNINITIALIZED) {
                                C5198R0.m7582e(c5155i1);
                                c5155i1.m7472r(c5385yM7994a, true);
                            }
                        }
                    }
                    if (TextUtils.isEmpty(c5198r2.m7594o().m7643q())) {
                        c5155i2 = c5155i1;
                        z12 = z11;
                    } else {
                        c5155i2 = c5155i1;
                        z12 = z11;
                    }
                } else {
                    if (TextUtils.isEmpty(c5198r2.m7594o().m7643q())) {
                        c5385yM7994a = C5385y.m7994a(30, bundle2);
                        it = c5385yM7994a.f18458e.values().iterator();
                        while (it.hasNext()) {
                            if (it.next() != EnumC5115A1.UNINITIALIZED) {
                                C5198R0.m7582e(c5155i1);
                                c5155i1.m7472r(c5385yM7994a, true);
                            }
                        }
                    }
                    if (TextUtils.isEmpty(c5198r2.m7594o().m7643q())) {
                        c5155i2 = c5155i1;
                        z12 = z11;
                    } else {
                        c5155i2 = c5155i1;
                        z12 = z11;
                    }
                }
                boolM7744q = c5296j.m7744q("google_analytics_tcf_data_enabled");
                if (boolM7744q == null) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = boolM7744q.booleanValue();
                }
                if (zBooleanValue) {
                    C5198R0.m7584h(c5315m0);
                    c5315m0.f18231y.m7868b("TCF client enabled.");
                    C5198R0.m7582e(c5155i2);
                    c5155i2.mo7517g();
                    c5155i2.mo7589j().f18231y.m7868b("Register tcfPrefChangeListener.");
                    if (c5155i2.f17645W == null) {
                        c5155i2.f17646X = new C5263d2(c5155i2, c5198r0);
                        SharedPreferencesOnSharedPreferenceChangeListenerC5214U1 sharedPreferencesOnSharedPreferenceChangeListenerC5214U3 = new SharedPreferencesOnSharedPreferenceChangeListenerC5214U1();
                        sharedPreferencesOnSharedPreferenceChangeListenerC5214U3.f17878a = c5155i2;
                        c5155i2.f17645W = sharedPreferencesOnSharedPreferenceChangeListenerC5214U3;
                    }
                    c5155i2.m7964d().m7988p().registerOnSharedPreferenceChangeListener(c5155i2.f17645W);
                    C5198R0.m7582e(c5155i2);
                    c5155i2.m7465G();
                }
                c5386y0 = c5381x0.f18436g;
                jM7999a = c5386y0.m7999a();
                j10 = c5198r2.f17827i0;
                if (jM7999a == 0) {
                    C5198R0.m7584h(c5315m0);
                    c5315m0.f18220H.m7867a(Long.valueOf(j10), "Persisting first open");
                    c5386y0.m8000b(j10);
                }
                C5198R0.m7582e(c5155i2);
                c5361t4 = c5155i2.f17642T;
                if (c5361t4.m7962b()) {
                    C5381x0 c5381x3 = c5361t4.f18372a.f17825h;
                    C5198R0.m7583g(c5381x3);
                    c5381x3.f18429Z.m7414b(null);
                }
                if (c5198r2.m7591l()) {
                    if (c5198r2.m7588i()) {
                        C5198R0.m7583g(c5331o4);
                        if (!c5331o4.m7917l0("android.permission.INTERNET")) {
                            C5198R0.m7584h(c5315m0);
                            c5315m0.f18224f.m7868b("App is missing INTERNET permission");
                        }
                        if (!c5331o4.m7917l0("android.permission.ACCESS_NETWORK_STATE")) {
                            C5198R0.m7584h(c5315m0);
                            c5315m0.f18224f.m7868b("App is missing ACCESS_NETWORK_STATE permission");
                        }
                        context = c5198r2.f17811a;
                        if (!C23514c.m29838a(context).m29837c()) {
                            if (!C5331o4.m7873R(context)) {
                                C5198R0.m7584h(c5315m0);
                                c5315m0.f18224f.m7868b("AppMeasurementReceiver not registered/enabled");
                            }
                            if (!C5331o4.m7881e0(context)) {
                                C5198R0.m7584h(c5315m0);
                                c5315m0.f18224f.m7868b("AppMeasurementService not registered/enabled");
                            }
                        }
                        C5198R0.m7584h(c5315m0);
                        c5315m0.f18224f.m7868b("Uploading is not possible. App measurement disabled");
                    }
                    c5296j2 = c5296j;
                    c5198r0 = c5198r0;
                } else {
                    zIsEmpty2 = TextUtils.isEmpty(c5198r2.m7594o().m7643q());
                    c5114a0 = c5381x0.f18437h;
                    if (zIsEmpty2) {
                        c5249b0M7594o2 = c5198r2.m7594o();
                        c5249b0M7594o2.m7749n();
                        if (!TextUtils.isEmpty(c5249b0M7594o2.f17940H)) {
                            c5198r2.m7599t();
                            strM7643q = c5198r2.m7594o().m7643q();
                            c5381x0.mo7517g();
                            string2 = c5381x0.m7989q().getString("gmp_app_id", null);
                            C5249b0 c5249b0M7594o11 = c5198r2.m7594o();
                            c5249b0M7594o11.m7749n();
                            str5 = c5249b0M7594o11.f17940H;
                            c5381x0.mo7517g();
                            if (C5331o4.m7876V(strM7643q, string2, str5, c5381x0.m7989q().getString("admob_app_id", null))) {
                                C5198R0.m7584h(c5315m0);
                                c5315m0.f18230x.m7868b("Rechecking which service to use due to a GMP App Id change");
                                c5381x0.mo7517g();
                                c5381x0.mo7517g();
                                if (c5381x0.m7989q().contains("measurement_enabled")) {
                                    boolValueOf = Boolean.valueOf(c5381x0.m7989q().getBoolean("measurement_enabled", true));
                                } else {
                                    boolValueOf = null;
                                }
                                SharedPreferences.Editor editorEdit18 = c5381x0.m7989q().edit();
                                editorEdit18.clear();
                                editorEdit18.apply();
                                if (boolValueOf != null) {
                                    c5381x0.mo7517g();
                                    SharedPreferences.Editor editorEdit19 = c5381x0.m7989q().edit();
                                    editorEdit19.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                    editorEdit19.apply();
                                }
                                c5198r2.m7595p().m7726r();
                                c5198r2.f17807W.m7496v();
                                c5198r2.f17807W.m7495u();
                                c5386y0.m8000b(j10);
                                c5114a0.m7414b(null);
                            }
                            String strM7643q6 = c5198r2.m7594o().m7643q();
                            c5381x0.mo7517g();
                            SharedPreferences.Editor editorEdit110 = c5381x0.m7989q().edit();
                            editorEdit110.putString("gmp_app_id", strM7643q6);
                            editorEdit110.apply();
                            C5249b0 c5249b0M7594o12 = c5198r2.m7594o();
                            c5249b0M7594o12.m7749n();
                            String str14 = c5249b0M7594o12.f17940H;
                            c5381x0.mo7517g();
                            SharedPreferences.Editor editorEdit111 = c5381x0.m7989q().edit();
                            editorEdit111.putString("admob_app_id", str14);
                            editorEdit111.apply();
                        }
                    } else {
                        c5198r2.m7599t();
                        strM7643q = c5198r2.m7594o().m7643q();
                        c5381x0.mo7517g();
                        string2 = c5381x0.m7989q().getString("gmp_app_id", null);
                        C5249b0 c5249b0M7594o13 = c5198r2.m7594o();
                        c5249b0M7594o13.m7749n();
                        str5 = c5249b0M7594o13.f17940H;
                        c5381x0.mo7517g();
                        if (C5331o4.m7876V(strM7643q, string2, str5, c5381x0.m7989q().getString("admob_app_id", null))) {
                            C5198R0.m7584h(c5315m0);
                            c5315m0.f18230x.m7868b("Rechecking which service to use due to a GMP App Id change");
                            c5381x0.mo7517g();
                            c5381x0.mo7517g();
                            if (c5381x0.m7989q().contains("measurement_enabled")) {
                                boolValueOf = Boolean.valueOf(c5381x0.m7989q().getBoolean("measurement_enabled", true));
                            } else {
                                boolValueOf = null;
                            }
                            SharedPreferences.Editor editorEdit112 = c5381x0.m7989q().edit();
                            editorEdit112.clear();
                            editorEdit112.apply();
                            if (boolValueOf != null) {
                                c5381x0.mo7517g();
                                SharedPreferences.Editor editorEdit113 = c5381x0.m7989q().edit();
                                editorEdit113.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                editorEdit113.apply();
                            }
                            c5198r2.m7595p().m7726r();
                            c5198r2.f17807W.m7496v();
                            c5198r2.f17807W.m7495u();
                            c5386y0.m8000b(j10);
                            c5114a0.m7414b(null);
                        }
                        String strM7643q7 = c5198r2.m7594o().m7643q();
                        c5381x0.mo7517g();
                        SharedPreferences.Editor editorEdit114 = c5381x0.m7989q().edit();
                        editorEdit114.putString("gmp_app_id", strM7643q7);
                        editorEdit114.apply();
                        C5249b0 c5249b0M7594o14 = c5198r2.m7594o();
                        c5249b0M7594o14.m7749n();
                        String str15 = c5249b0M7594o14.f17940H;
                        c5381x0.mo7517g();
                        SharedPreferences.Editor editorEdit115 = c5381x0.m7989q().edit();
                        editorEdit115.putString("admob_app_id", str15);
                        editorEdit115.apply();
                    }
                    if (!c5381x0.m7991s().m8009i(C5387y1.a.ANALYTICS_STORAGE)) {
                        c5114a0.m7414b(null);
                    }
                    C5198R0.m7582e(c5155i2);
                    c5155i2.m7468J(c5114a0.m7413a());
                    C5198R0.m7583g(c5331o4);
                    c5331o4.f18376a.f17811a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                    if (TextUtils.isEmpty(c5198r2.m7594o().m7643q())) {
                        c5249b0M7594o = c5198r2.m7594o();
                        c5249b0M7594o.m7749n();
                        if (TextUtils.isEmpty(c5249b0M7594o.f17940H)) {
                            zM7588i = c5198r2.m7588i();
                            sharedPreferences = c5381x0.f18432c;
                            if (sharedPreferences == null) {
                                zContains = z12;
                            } else {
                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                            }
                            if (zContains) {
                                c5296j2 = c5296j;
                                boolM7744q2 = c5296j2.m7744q("firebase_analytics_collection_deactivated");
                                if (boolM7744q2 == null) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (!z13) {
                                    c5381x0.m7987o(!zM7588i);
                                }
                            } else {
                                c5296j2 = c5296j;
                            }
                            if (zM7588i) {
                                C5198R0.m7582e(c5155i2);
                                c5155i2.m7462D();
                            }
                            C5122B3 c5122b7 = c5198r2.f17830l;
                            C5198R0.m7582e(c5122b7);
                            c5122b7.f17411e.m7485a();
                            c5198r2.m7598s().m7493s(new AtomicReference<>());
                            c5198r2.m7598s().m7492r(c5381x0.f18431b0.m8018a());
                        } else {
                            c5296j2 = c5296j;
                        }
                    } else {
                        zM7588i = c5198r2.m7588i();
                        sharedPreferences = c5381x0.f18432c;
                        if (sharedPreferences == null) {
                            zContains = z12;
                        } else {
                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                        }
                        if (zContains) {
                            c5296j2 = c5296j;
                            boolM7744q2 = c5296j2.m7744q("firebase_analytics_collection_deactivated");
                            if (boolM7744q2 == null) {
                                z13 = false;
                            } else {
                                z13 = false;
                            }
                            if (!z13) {
                                c5381x0.m7987o(!zM7588i);
                            }
                        } else {
                            c5296j2 = c5296j;
                        }
                        if (zM7588i) {
                            C5198R0.m7582e(c5155i2);
                            c5155i2.m7462D();
                        }
                        C5122B3 c5122b8 = c5198r2.f17830l;
                        C5198R0.m7582e(c5122b8);
                        c5122b8.f17411e.m7485a();
                        c5198r2.m7598s().m7493s(new AtomicReference<>());
                        c5198r2.m7598s().m7492r(c5381x0.f18431b0.m8018a());
                    }
                }
                C17256t5.m21730a();
                if (c5296j2.m7745r(null, C5153I.f17560V0)) {
                    C5198R0.m7583g(c5331o4);
                    c5331o4.mo7517g();
                    if (c5331o4.m7922q0() == 1) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (z14) {
                        long jIntValue3 = (((long) C5153I.f17627v0.m7600a(null).intValue()) * 1000) + ((long) new Random().nextInt(5000));
                        c5198r2.f17800H.getClass();
                        jMax = Math.max(500L, jIntValue3 - SystemClock.elapsedRealtime());
                        if (jMax > 500) {
                            C5198R0.m7584h(c5315m0);
                            c5315m0.f18220H.m7867a(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                        }
                        C5198R0.m7582e(c5155i2);
                        c5155i2.mo7517g();
                        if (c5155i2.f17657x == null) {
                            c5155i2.f17657x = new C5224W1(c5155i2, c5198r0);
                        }
                        c5155i2.f17657x.m7968b(jMax);
                    }
                }
                c5381x0.f18421M.m7978a(true);
                return;
            default:
                synchronized (((AtomicReference) this.f17865b)) {
                    try {
                        try {
                            AtomicReference atomicReference = (AtomicReference) this.f17865b;
                            C5198R0 c5198r4 = ((C5155I1) this.f17866c).f18376a;
                            atomicReference.set(Long.valueOf(c5198r4.f17823g.m7741n(c5198r4.m7594o().m7642p(), C5153I.f17570a0)));
                            ((AtomicReference) this.f17865b).notify();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        ((AtomicReference) this.f17865b).notify();
                        throw th3;
                    }
                }
                return;
        }
    }
}
