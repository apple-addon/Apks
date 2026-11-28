package p441V3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.apple.android.music.mediaapi.models.TypesKt;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.bindings.IMescalProvider;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import p047C3.C0492F;
import p047C3.C0492F.b;
import p047C3.C0503Q;
import p047C3.C0514b;
import p047C3.C0519d0;
import p047C3.InterfaceC0530j;
import p047C3.RunnableC0493G;
import p112F3.C1255m;
import p112F3.C1256n;
import p112F3.InterfaceC1241C;
import p127Fi.C1443i;
import p413Tf.C6467i;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6767G;
import p434Uf.C6809l0;

/* JADX INFO: renamed from: V3.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7033g implements InterfaceC7030d, InterfaceC1241C {

    /* JADX INFO: renamed from: p */
    public static final C6809l0 f23690p = AbstractC6765E.m9118D(4300000L, 3200000L, 2400000L, 1700000L, 860000L);

    /* JADX INFO: renamed from: q */
    public static final C6809l0 f23691q = AbstractC6765E.m9118D(1500000L, 980000L, 750000L, 520000L, 290000L);

    /* JADX INFO: renamed from: r */
    public static final C6809l0 f23692r = AbstractC6765E.m9118D(2000000L, 1300000L, 1000000L, 860000L, 610000L);

    /* JADX INFO: renamed from: s */
    public static final C6809l0 f23693s = AbstractC6765E.m9118D(2500000L, 1700000L, 1200000L, 970000L, 680000L);

    /* JADX INFO: renamed from: t */
    public static final C6809l0 f23694t = AbstractC6765E.m9118D(4700000L, 2800000L, 2100000L, 1700000L, 980000L);

    /* JADX INFO: renamed from: u */
    public static final C6809l0 f23695u = AbstractC6765E.m9118D(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);

    /* JADX INFO: renamed from: v */
    @SuppressLint({"NonFinalStaticField", "StaticFieldLeak"})
    public static C7033g f23696v;

    /* JADX INFO: renamed from: a */
    public final Context f23697a;

    /* JADX INFO: renamed from: b */
    public final AbstractC6767G<Integer, Long> f23698b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7030d.a.C26045a f23699c;

    /* JADX INFO: renamed from: d */
    public final C0503Q f23700d;

    /* JADX INFO: renamed from: e */
    public final boolean f23701e;

    /* JADX INFO: renamed from: f */
    public final C7040n f23702f;

    /* JADX INFO: renamed from: g */
    public int f23703g;

    /* JADX INFO: renamed from: h */
    public long f23704h;

    /* JADX INFO: renamed from: i */
    public long f23705i;

    /* JADX INFO: renamed from: j */
    public long f23706j;

    /* JADX INFO: renamed from: k */
    public long f23707k;

    /* JADX INFO: renamed from: l */
    public long f23708l;

    /* JADX INFO: renamed from: m */
    public long f23709m;

    /* JADX INFO: renamed from: n */
    public int f23710n;

    /* JADX INFO: renamed from: o */
    public String f23711o;

    /* JADX WARN: Type inference failed for: r6v6, types: [V3.f] */
    public C7033g(Context context, HashMap map) {
        boolean z10;
        C0503Q c0503q = InterfaceC0530j.f1762a;
        this.f23697a = context == null ? null : context.getApplicationContext();
        this.f23698b = AbstractC6767G.m9132b(map);
        this.f23699c = new InterfaceC7030d.a.C26045a();
        this.f23702f = new C7040n();
        this.f23700d = c0503q;
        this.f23701e = true;
        if (context == null) {
            this.f23710n = 0;
            this.f23708l = 1000000L;
            return;
        }
        C0492F c0492fM845a = C0492F.m845a(context);
        int iM846b = c0492fM845a.m846b();
        this.f23710n = iM846b;
        this.f23708l = m9532f(iM846b);
        ?? r10 = new C0492F.a() { // from class: V3.f
            /* JADX WARN: Code duplicated, block: B:32:0x0048 A[Catch: all -> 0x000d, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:13:0x0013, B:17:0x0019, B:23:0x0025, B:25:0x0029, B:27:0x002f, B:29:0x0039, B:31:0x0043, B:33:0x0054, B:32:0x0048, B:34:0x0056, B:36:0x006a, B:38:0x0072), top: B:45:0x0003 }] */
            @Override // p047C3.C0492F.a
            /* JADX INFO: renamed from: a */
            public final void mo848a(int i10) {
                String strM2495o;
                TelephonyManager telephonyManager;
                C7033g c7033g = this.f23689a;
                synchronized (c7033g) {
                    int i11 = c7033g.f23710n;
                    if (i11 == 0 || c7033g.f23701e) {
                        if (i11 != i10 || c7033g.f23711o == null) {
                            c7033g.f23710n = i10;
                            if (i10 != 1 && i10 != 0 && i10 != 8) {
                                if (c7033g.f23711o == null) {
                                    Context context2 = c7033g.f23697a;
                                    int i12 = C0519d0.f1713a;
                                    if (context2 == null || (telephonyManager = (TelephonyManager) context2.getSystemService("phone")) == null) {
                                        strM2495o = C1443i.m2495o(Locale.getDefault().getCountry());
                                    } else {
                                        String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                        if (TextUtils.isEmpty(networkCountryIso)) {
                                            strM2495o = C1443i.m2495o(Locale.getDefault().getCountry());
                                        } else {
                                            strM2495o = C1443i.m2495o(networkCountryIso);
                                        }
                                    }
                                    c7033g.f23711o = strM2495o;
                                }
                                c7033g.f23708l = c7033g.m9532f(i10);
                                c7033g.f23700d.getClass();
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                c7033g.m9533g(c7033g.f23703g > 0 ? (int) (jElapsedRealtime - c7033g.f23704h) : 0, c7033g.f23705i, c7033g.f23708l);
                                c7033g.f23704h = jElapsedRealtime;
                                c7033g.f23705i = 0L;
                                c7033g.f23707k = 0L;
                                c7033g.f23706j = 0L;
                                C7040n c7040n = c7033g.f23702f;
                                c7040n.f23749a.clear();
                                c7040n.f23751c = -1;
                                c7040n.f23752d = 0;
                                c7040n.f23753e = 0;
                            }
                        }
                    }
                }
            }
        };
        Executor executorM947e = C0514b.m947e();
        CopyOnWriteArrayList<C0492F.b> copyOnWriteArrayList = c0492fM845a.f1611b;
        for (C0492F.b bVar : copyOnWriteArrayList) {
            if (bVar.f1615a.get() == null) {
                copyOnWriteArrayList.remove(bVar);
            }
        }
        C0492F.b bVar2 = c0492fM845a.new b(r10, executorM947e);
        synchronized (c0492fM845a.f1612c) {
            c0492fM845a.f1611b.add(bVar2);
            z10 = c0492fM845a.f1614e;
        }
        if (z10) {
            bVar2.f1616b.execute(new RunnableC0493G(bVar2));
        }
    }

    @Override // p441V3.InterfaceC7030d
    /* JADX INFO: renamed from: a */
    public final void mo9529a(Handler handler, InterfaceC7030d.a aVar) {
        aVar.getClass();
        InterfaceC7030d.a.C26045a c26045a = this.f23699c;
        c26045a.getClass();
        CopyOnWriteArrayList<InterfaceC7030d.a.C26045a.C26046a> copyOnWriteArrayList = c26045a.f23679a;
        for (InterfaceC7030d.a.C26045a.C26046a c26046a : copyOnWriteArrayList) {
            if (c26046a.f23681b == aVar) {
                c26046a.f23682c = true;
                copyOnWriteArrayList.remove(c26046a);
            }
        }
        copyOnWriteArrayList.add(new InterfaceC7030d.a.C26045a.C26046a(handler, aVar));
    }

    @Override // p441V3.InterfaceC7030d
    /* JADX INFO: renamed from: b */
    public final void mo9530b(InterfaceC7030d.a aVar) {
        CopyOnWriteArrayList<InterfaceC7030d.a.C26045a.C26046a> copyOnWriteArrayList = this.f23699c.f23679a;
        for (InterfaceC7030d.a.C26045a.C26046a c26046a : copyOnWriteArrayList) {
            if (c26046a.f23681b == aVar) {
                c26046a.f23682c = true;
                copyOnWriteArrayList.remove(c26046a);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0012  */
    /* JADX WARN: Code duplicated, block: B:13:0x0015 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:17:0x001b  */
    /* JADX WARN: Code duplicated, block: B:22:0x003c A[Catch: all -> 0x007d, TRY_LEAVE, TryCatch #2 {all -> 0x007d, blocks: (B:15:0x0017, B:18:0x001c, B:20:0x0028, B:22:0x003c, B:32:0x006b, B:31:0x0062), top: B:51:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0062 A[Catch: all -> 0x007d, TRY_ENTER, TryCatch #2 {all -> 0x007d, blocks: (B:15:0x0017, B:18:0x001c, B:20:0x0028, B:22:0x003c, B:32:0x006b, B:31:0x0062), top: B:51:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0017 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:13:0x0015, please report this as an issue */
    @Override // p112F3.InterfaceC1241C
    /* JADX INFO: renamed from: c */
    public final synchronized void mo2167c(C1256n c1256n, boolean z10) throws Throwable {
        Throwable th2;
        boolean z11;
        long jElapsedRealtime;
        int i10;
        long j10;
        C7033g c7033g;
        try {
            if (!z10) {
                z11 = false;
                if (z11) {
                    C1255m.m2211y(this.f23703g > 0);
                    this.f23700d.getClass();
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    i10 = (int) (jElapsedRealtime - this.f23704h);
                    this.f23706j += (long) i10;
                    long j11 = this.f23707k;
                    j10 = this.f23705i;
                    this.f23707k = j11 + j10;
                    if (i10 > 0) {
                        this.f23702f.m9542a((int) Math.sqrt(j10), (j10 * 8000.0f) / i10);
                        if (this.f23706j < AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS) {
                            this.f23708l = (long) this.f23702f.m9543b();
                        } else {
                            this.f23708l = (long) this.f23702f.m9543b();
                        }
                        c7033g = this;
                        c7033g.m9533g(i10, this.f23705i, this.f23708l);
                        c7033g.f23704h = jElapsedRealtime;
                        c7033g.f23705i = 0L;
                    } else {
                        c7033g = this;
                    }
                    c7033g.f23703g--;
                    return;
                }
                return;
            }
            try {
                if ((c1256n.f3778i & 8) == 8) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11) {
                    return;
                }
                try {
                    C1255m.m2211y(this.f23703g > 0);
                    try {
                        this.f23700d.getClass();
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                        i10 = (int) (jElapsedRealtime - this.f23704h);
                        this.f23706j += (long) i10;
                        long j12 = this.f23707k;
                        j10 = this.f23705i;
                        this.f23707k = j12 + j10;
                        if (i10 > 0) {
                            this.f23702f.m9542a((int) Math.sqrt(j10), (j10 * 8000.0f) / i10);
                            if (this.f23706j < AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS || this.f23707k >= 524288) {
                                this.f23708l = (long) this.f23702f.m9543b();
                            }
                            c7033g = this;
                            c7033g.m9533g(i10, this.f23705i, this.f23708l);
                            c7033g.f23704h = jElapsedRealtime;
                            c7033g.f23705i = 0L;
                        } else {
                            c7033g = this;
                        }
                        c7033g.f23703g--;
                        return;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                }
            } catch (Throwable th5) {
                th2 = th5;
            }
        } catch (Throwable th6) {
            th = th6;
        }
        throw th2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x000e  */
    @Override // p112F3.InterfaceC1241C
    /* JADX INFO: renamed from: d */
    public final synchronized void mo2168d(C1256n c1256n, boolean z10) {
        boolean z11;
        if (z10) {
            try {
                if ((c1256n.f3778i & 8) == 8) {
                    z11 = false;
                } else {
                    z11 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            z11 = false;
        }
        if (z11) {
            if (this.f23703g == 0) {
                this.f23700d.getClass();
                this.f23704h = SystemClock.elapsedRealtime();
            }
            this.f23703g++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:13:0x0012 A[Catch: all -> 0x001a, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:13:0x0012), top: B:19:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x000d  */
    /* JADX WARN: Instruction removed from duplicated block: B:11:0x0010, please report this as an issue */
    @Override // p112F3.InterfaceC1241C
    /* JADX INFO: renamed from: e */
    public final synchronized void mo2169e(C1256n c1256n, boolean z10, int i10) {
        boolean z11;
        if (!z10) {
            z11 = false;
            if (z11) {
                this.f23705i += (long) i10;
                return;
            }
            return;
        }
        if ((c1256n.f3778i & 8) == 8) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            return;
        }
        this.f23705i += (long) i10;
        return;
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:1149:0x121c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: f */
    public final long m9532f(int i10) {
        int[] iArr;
        long jLongValue;
        Integer numValueOf = Integer.valueOf(i10);
        AbstractC6767G<Integer, Long> abstractC6767G = this.f23698b;
        Long lValueOf = abstractC6767G.get(numValueOf);
        if (lValueOf == null) {
            lValueOf = abstractC6767G.get(0);
        } else if (lValueOf.longValue() == C16311C.TIME_UNSET) {
            String str = this.f23711o;
            int i11 = C6467i.f21760a;
            if (str == null) {
                str = "";
            }
            byte b10 = -1;
            switch (str.hashCode()) {
                case 2083:
                    if (str.equals("AD")) {
                        b10 = 0;
                    }
                    break;
                case 2084:
                    if (str.equals("AE")) {
                        b10 = 1;
                    }
                    break;
                case 2085:
                    if (str.equals("AF")) {
                        b10 = 2;
                    }
                    break;
                case 2086:
                    if (str.equals("AG")) {
                        b10 = 3;
                    }
                    break;
                case 2088:
                    if (str.equals("AI")) {
                        b10 = 4;
                    }
                    break;
                case 2091:
                    if (str.equals("AL")) {
                        b10 = 5;
                    }
                    break;
                case 2092:
                    if (str.equals("AM")) {
                        b10 = 6;
                    }
                    break;
                case 2094:
                    if (str.equals("AO")) {
                        b10 = 7;
                    }
                    break;
                case 2096:
                    if (str.equals("AQ")) {
                        b10 = 8;
                    }
                    break;
                case 2097:
                    if (str.equals("AR")) {
                        b10 = 9;
                    }
                    break;
                case 2098:
                    if (str.equals("AS")) {
                        b10 = 10;
                    }
                    break;
                case 2099:
                    if (str.equals("AT")) {
                        b10 = 11;
                    }
                    break;
                case 2100:
                    if (str.equals("AU")) {
                        b10 = 12;
                    }
                    break;
                case 2102:
                    if (str.equals("AW")) {
                        b10 = 13;
                    }
                    break;
                case 2103:
                    if (str.equals("AX")) {
                        b10 = 14;
                    }
                    break;
                case 2105:
                    if (str.equals("AZ")) {
                        b10 = 15;
                    }
                    break;
                case 2111:
                    if (str.equals("BA")) {
                        b10 = 16;
                    }
                    break;
                case 2112:
                    if (str.equals("BB")) {
                        b10 = 17;
                    }
                    break;
                case 2114:
                    if (str.equals("BD")) {
                        b10 = 18;
                    }
                    break;
                case 2115:
                    if (str.equals("BE")) {
                        b10 = 19;
                    }
                    break;
                case 2116:
                    if (str.equals("BF")) {
                        b10 = 20;
                    }
                    break;
                case 2117:
                    if (str.equals("BG")) {
                        b10 = 21;
                    }
                    break;
                case 2118:
                    if (str.equals("BH")) {
                        b10 = 22;
                    }
                    break;
                case 2119:
                    if (str.equals("BI")) {
                        b10 = 23;
                    }
                    break;
                case 2120:
                    if (str.equals("BJ")) {
                        b10 = 24;
                    }
                    break;
                case 2122:
                    if (str.equals("BL")) {
                        b10 = 25;
                    }
                    break;
                case 2123:
                    if (str.equals("BM")) {
                        b10 = 26;
                    }
                    break;
                case 2124:
                    if (str.equals("BN")) {
                        b10 = 27;
                    }
                    break;
                case 2125:
                    if (str.equals("BO")) {
                        b10 = 28;
                    }
                    break;
                case 2127:
                    if (str.equals("BQ")) {
                        b10 = 29;
                    }
                    break;
                case 2128:
                    if (str.equals("BR")) {
                        b10 = 30;
                    }
                    break;
                case 2129:
                    if (str.equals("BS")) {
                        b10 = 31;
                    }
                    break;
                case 2130:
                    if (str.equals("BT")) {
                        b10 = 32;
                    }
                    break;
                case 2133:
                    if (str.equals("BW")) {
                        b10 = 33;
                    }
                    break;
                case 2135:
                    if (str.equals("BY")) {
                        b10 = 34;
                    }
                    break;
                case 2136:
                    if (str.equals("BZ")) {
                        b10 = 35;
                    }
                    break;
                case 2142:
                    if (str.equals("CA")) {
                        b10 = 36;
                    }
                    break;
                case 2145:
                    if (str.equals("CD")) {
                        b10 = 37;
                    }
                    break;
                case 2147:
                    if (str.equals("CF")) {
                        b10 = 38;
                    }
                    break;
                case 2148:
                    if (str.equals("CG")) {
                        b10 = 39;
                    }
                    break;
                case 2149:
                    if (str.equals("CH")) {
                        b10 = 40;
                    }
                    break;
                case 2150:
                    if (str.equals("CI")) {
                        b10 = 41;
                    }
                    break;
                case 2152:
                    if (str.equals("CK")) {
                        b10 = 42;
                    }
                    break;
                case 2153:
                    if (str.equals("CL")) {
                        b10 = 43;
                    }
                    break;
                case 2154:
                    if (str.equals("CM")) {
                        b10 = 44;
                    }
                    break;
                case 2155:
                    if (str.equals("CN")) {
                        b10 = 45;
                    }
                    break;
                case 2156:
                    if (str.equals("CO")) {
                        b10 = 46;
                    }
                    break;
                case 2159:
                    if (str.equals("CR")) {
                        b10 = 47;
                    }
                    break;
                case 2162:
                    if (str.equals("CU")) {
                        b10 = 48;
                    }
                    break;
                case 2163:
                    if (str.equals("CV")) {
                        b10 = 49;
                    }
                    break;
                case 2164:
                    if (str.equals("CW")) {
                        b10 = 50;
                    }
                    break;
                case 2165:
                    if (str.equals("CX")) {
                        b10 = 51;
                    }
                    break;
                case 2166:
                    if (str.equals("CY")) {
                        b10 = 52;
                    }
                    break;
                case 2167:
                    if (str.equals("CZ")) {
                        b10 = 53;
                    }
                    break;
                case 2177:
                    if (str.equals("DE")) {
                        b10 = 54;
                    }
                    break;
                case 2182:
                    if (str.equals("DJ")) {
                        b10 = 55;
                    }
                    break;
                case 2183:
                    if (str.equals("DK")) {
                        b10 = 56;
                    }
                    break;
                case 2185:
                    if (str.equals("DM")) {
                        b10 = 57;
                    }
                    break;
                case 2187:
                    if (str.equals("DO")) {
                        b10 = 58;
                    }
                    break;
                case 2198:
                    if (str.equals("DZ")) {
                        b10 = 59;
                    }
                    break;
                case 2206:
                    if (str.equals("EC")) {
                        b10 = 60;
                    }
                    break;
                case 2208:
                    if (str.equals("EE")) {
                        b10 = 61;
                    }
                    break;
                case 2210:
                    if (str.equals("EG")) {
                        b10 = 62;
                    }
                    break;
                case 2221:
                    if (str.equals("ER")) {
                        b10 = 63;
                    }
                    break;
                case 2222:
                    if (str.equals("ES")) {
                        b10 = 64;
                    }
                    break;
                case 2223:
                    if (str.equals("ET")) {
                        b10 = 65;
                    }
                    break;
                case 2243:
                    if (str.equals("FI")) {
                        b10 = 66;
                    }
                    break;
                case 2244:
                    if (str.equals("FJ")) {
                        b10 = 67;
                    }
                    break;
                case 2245:
                    if (str.equals("FK")) {
                        b10 = 68;
                    }
                    break;
                case 2247:
                    if (str.equals("FM")) {
                        b10 = 69;
                    }
                    break;
                case 2249:
                    if (str.equals("FO")) {
                        b10 = 70;
                    }
                    break;
                case 2252:
                    if (str.equals("FR")) {
                        b10 = 71;
                    }
                    break;
                case 2266:
                    if (str.equals("GA")) {
                        b10 = 72;
                    }
                    break;
                case 2267:
                    if (str.equals("GB")) {
                        b10 = 73;
                    }
                    break;
                case 2269:
                    if (str.equals("GD")) {
                        b10 = 74;
                    }
                    break;
                case 2270:
                    if (str.equals("GE")) {
                        b10 = 75;
                    }
                    break;
                case 2271:
                    if (str.equals("GF")) {
                        b10 = 76;
                    }
                    break;
                case 2272:
                    if (str.equals("GG")) {
                        b10 = 77;
                    }
                    break;
                case 2273:
                    if (str.equals("GH")) {
                        b10 = 78;
                    }
                    break;
                case 2274:
                    if (str.equals("GI")) {
                        b10 = 79;
                    }
                    break;
                case 2277:
                    if (str.equals("GL")) {
                        b10 = 80;
                    }
                    break;
                case 2278:
                    if (str.equals("GM")) {
                        b10 = 81;
                    }
                    break;
                case 2279:
                    if (str.equals("GN")) {
                        b10 = 82;
                    }
                    break;
                case 2281:
                    if (str.equals("GP")) {
                        b10 = 83;
                    }
                    break;
                case 2282:
                    if (str.equals("GQ")) {
                        b10 = 84;
                    }
                    break;
                case 2283:
                    if (str.equals("GR")) {
                        b10 = 85;
                    }
                    break;
                case 2285:
                    if (str.equals("GT")) {
                        b10 = 86;
                    }
                    break;
                case 2286:
                    if (str.equals("GU")) {
                        b10 = 87;
                    }
                    break;
                case 2288:
                    if (str.equals("GW")) {
                        b10 = 88;
                    }
                    break;
                case 2290:
                    if (str.equals("GY")) {
                        b10 = 89;
                    }
                    break;
                case 2307:
                    if (str.equals("HK")) {
                        b10 = 90;
                    }
                    break;
                case 2314:
                    if (str.equals("HR")) {
                        b10 = 91;
                    }
                    break;
                case 2316:
                    if (str.equals("HT")) {
                        b10 = 92;
                    }
                    break;
                case 2317:
                    if (str.equals("HU")) {
                        b10 = 93;
                    }
                    break;
                case 2331:
                    if (str.equals("ID")) {
                        b10 = 94;
                    }
                    break;
                case 2332:
                    if (str.equals("IE")) {
                        b10 = 95;
                    }
                    break;
                case 2339:
                    if (str.equals("IL")) {
                        b10 = 96;
                    }
                    break;
                case 2340:
                    if (str.equals("IM")) {
                        b10 = 97;
                    }
                    break;
                case 2341:
                    if (str.equals("IN")) {
                        b10 = 98;
                    }
                    break;
                case 2342:
                    if (str.equals("IO")) {
                        b10 = 99;
                    }
                    break;
                case 2344:
                    if (str.equals("IQ")) {
                        b10 = IMescalProvider.accountCreate;
                    }
                    break;
                case 2345:
                    if (str.equals("IR")) {
                        b10 = 101;
                    }
                    break;
                case 2346:
                    if (str.equals("IS")) {
                        b10 = 102;
                    }
                    break;
                case 2347:
                    if (str.equals("IT")) {
                        b10 = 103;
                    }
                    break;
                case 2363:
                    if (str.equals("JE")) {
                        b10 = 104;
                    }
                    break;
                case 2371:
                    if (str.equals("JM")) {
                        b10 = 105;
                    }
                    break;
                case 2373:
                    if (str.equals("JO")) {
                        b10 = 106;
                    }
                    break;
                case 2374:
                    if (str.equals("JP")) {
                        b10 = 107;
                    }
                    break;
                case 2394:
                    if (str.equals("KE")) {
                        b10 = 108;
                    }
                    break;
                case 2396:
                    if (str.equals("KG")) {
                        b10 = 109;
                    }
                    break;
                case 2397:
                    if (str.equals("KH")) {
                        b10 = 110;
                    }
                    break;
                case 2398:
                    if (str.equals("KI")) {
                        b10 = 111;
                    }
                    break;
                case 2402:
                    if (str.equals("KM")) {
                        b10 = 112;
                    }
                    break;
                case 2403:
                    if (str.equals("KN")) {
                        b10 = 113;
                    }
                    break;
                case 2407:
                    if (str.equals("KR")) {
                        b10 = 114;
                    }
                    break;
                case 2412:
                    if (str.equals("KW")) {
                        b10 = 115;
                    }
                    break;
                case 2414:
                    if (str.equals("KY")) {
                        b10 = 116;
                    }
                    break;
                case 2415:
                    if (str.equals("KZ")) {
                        b10 = 117;
                    }
                    break;
                case 2421:
                    if (str.equals("LA")) {
                        b10 = 118;
                    }
                    break;
                case 2422:
                    if (str.equals("LB")) {
                        b10 = 119;
                    }
                    break;
                case 2423:
                    if (str.equals("LC")) {
                        b10 = 120;
                    }
                    break;
                case 2429:
                    if (str.equals("LI")) {
                        b10 = 121;
                    }
                    break;
                case 2431:
                    if (str.equals("LK")) {
                        b10 = 122;
                    }
                    break;
                case 2438:
                    if (str.equals("LR")) {
                        b10 = 123;
                    }
                    break;
                case 2439:
                    if (str.equals("LS")) {
                        b10 = 124;
                    }
                    break;
                case 2440:
                    if (str.equals("LT")) {
                        b10 = 125;
                    }
                    break;
                case 2441:
                    if (str.equals("LU")) {
                        b10 = 126;
                    }
                    break;
                case 2442:
                    if (str.equals("LV")) {
                        b10 = 127;
                    }
                    break;
                case 2445:
                    if (str.equals("LY")) {
                        b10 = 128;
                    }
                    break;
                case 2452:
                    if (str.equals("MA")) {
                        b10 = 129;
                    }
                    break;
                case 2454:
                    if (str.equals("MC")) {
                        b10 = 130;
                    }
                    break;
                case 2455:
                    if (str.equals("MD")) {
                        b10 = 131;
                    }
                    break;
                case 2456:
                    if (str.equals("ME")) {
                        b10 = 132;
                    }
                    break;
                case 2457:
                    if (str.equals("MF")) {
                        b10 = 133;
                    }
                    break;
                case 2458:
                    if (str.equals("MG")) {
                        b10 = 134;
                    }
                    break;
                case 2459:
                    if (str.equals("MH")) {
                        b10 = 135;
                    }
                    break;
                case 2462:
                    if (str.equals("MK")) {
                        b10 = 136;
                    }
                    break;
                case 2463:
                    if (str.equals("ML")) {
                        b10 = 137;
                    }
                    break;
                case 2464:
                    if (str.equals("MM")) {
                        b10 = 138;
                    }
                    break;
                case 2465:
                    if (str.equals("MN")) {
                        b10 = 139;
                    }
                    break;
                case 2466:
                    if (str.equals("MO")) {
                        b10 = 140;
                    }
                    break;
                case 2467:
                    if (str.equals("MP")) {
                        b10 = 141;
                    }
                    break;
                case 2468:
                    if (str.equals("MQ")) {
                        b10 = 142;
                    }
                    break;
                case 2469:
                    if (str.equals("MR")) {
                        b10 = 143;
                    }
                    break;
                case 2470:
                    if (str.equals("MS")) {
                        b10 = 144;
                    }
                    break;
                case 2471:
                    if (str.equals("MT")) {
                        b10 = 145;
                    }
                    break;
                case 2472:
                    if (str.equals("MU")) {
                        b10 = 146;
                    }
                    break;
                case 2473:
                    if (str.equals("MV")) {
                        b10 = 147;
                    }
                    break;
                case 2474:
                    if (str.equals("MW")) {
                        b10 = 148;
                    }
                    break;
                case 2475:
                    if (str.equals("MX")) {
                        b10 = 149;
                    }
                    break;
                case 2476:
                    if (str.equals("MY")) {
                        b10 = 150;
                    }
                    break;
                case 2477:
                    if (str.equals("MZ")) {
                        b10 = 151;
                    }
                    break;
                case 2483:
                    if (str.equals(TypesKt.NO_RELATIONSHIP_TYPE)) {
                        b10 = 152;
                    }
                    break;
                case 2485:
                    if (str.equals("NC")) {
                        b10 = 153;
                    }
                    break;
                case 2487:
                    if (str.equals("NE")) {
                        b10 = 154;
                    }
                    break;
                case 2488:
                    if (str.equals("NF")) {
                        b10 = 155;
                    }
                    break;
                case 2489:
                    if (str.equals("NG")) {
                        b10 = 156;
                    }
                    break;
                case 2491:
                    if (str.equals("NI")) {
                        b10 = 157;
                    }
                    break;
                case 2494:
                    if (str.equals("NL")) {
                        b10 = 158;
                    }
                    break;
                case 2497:
                    if (str.equals("NO")) {
                        b10 = 159;
                    }
                    break;
                case 2498:
                    if (str.equals("NP")) {
                        b10 = 160;
                    }
                    break;
                case 2500:
                    if (str.equals("NR")) {
                        b10 = 161;
                    }
                    break;
                case 2503:
                    if (str.equals("NU")) {
                        b10 = 162;
                    }
                    break;
                case 2508:
                    if (str.equals("NZ")) {
                        b10 = 163;
                    }
                    break;
                case 2526:
                    if (str.equals("OM")) {
                        b10 = 164;
                    }
                    break;
                case 2545:
                    if (str.equals("PA")) {
                        b10 = 165;
                    }
                    break;
                case 2549:
                    if (str.equals("PE")) {
                        b10 = 166;
                    }
                    break;
                case 2550:
                    if (str.equals("PF")) {
                        b10 = 167;
                    }
                    break;
                case 2551:
                    if (str.equals("PG")) {
                        b10 = 168;
                    }
                    break;
                case 2552:
                    if (str.equals("PH")) {
                        b10 = 169;
                    }
                    break;
                case 2555:
                    if (str.equals("PK")) {
                        b10 = 170;
                    }
                    break;
                case 2556:
                    if (str.equals("PL")) {
                        b10 = 171;
                    }
                    break;
                case 2557:
                    if (str.equals("PM")) {
                        b10 = 172;
                    }
                    break;
                case 2562:
                    if (str.equals("PR")) {
                        b10 = 173;
                    }
                    break;
                case 2563:
                    if (str.equals("PS")) {
                        b10 = 174;
                    }
                    break;
                case 2564:
                    if (str.equals("PT")) {
                        b10 = 175;
                    }
                    break;
                case 2567:
                    if (str.equals("PW")) {
                        b10 = 176;
                    }
                    break;
                case 2569:
                    if (str.equals("PY")) {
                        b10 = 177;
                    }
                    break;
                case 2576:
                    if (str.equals("QA")) {
                        b10 = 178;
                    }
                    break;
                case 2611:
                    if (str.equals("RE")) {
                        b10 = 179;
                    }
                    break;
                case 2621:
                    if (str.equals("RO")) {
                        b10 = 180;
                    }
                    break;
                case 2625:
                    if (str.equals("RS")) {
                        b10 = 181;
                    }
                    break;
                case 2627:
                    if (str.equals("RU")) {
                        b10 = 182;
                    }
                    break;
                case 2629:
                    if (str.equals("RW")) {
                        b10 = 183;
                    }
                    break;
                case 2638:
                    if (str.equals("SA")) {
                        b10 = 184;
                    }
                    break;
                case 2639:
                    if (str.equals("SB")) {
                        b10 = 185;
                    }
                    break;
                case 2640:
                    if (str.equals("SC")) {
                        b10 = 186;
                    }
                    break;
                case 2641:
                    if (str.equals("SD")) {
                        b10 = 187;
                    }
                    break;
                case 2642:
                    if (str.equals("SE")) {
                        b10 = 188;
                    }
                    break;
                case 2644:
                    if (str.equals("SG")) {
                        b10 = 189;
                    }
                    break;
                case 2645:
                    if (str.equals("SH")) {
                        b10 = 190;
                    }
                    break;
                case 2646:
                    if (str.equals("SI")) {
                        b10 = 191;
                    }
                    break;
                case 2647:
                    if (str.equals("SJ")) {
                        b10 = 192;
                    }
                    break;
                case 2648:
                    if (str.equals("SK")) {
                        b10 = 193;
                    }
                    break;
                case 2649:
                    if (str.equals("SL")) {
                        b10 = 194;
                    }
                    break;
                case 2650:
                    if (str.equals("SM")) {
                        b10 = 195;
                    }
                    break;
                case 2651:
                    if (str.equals("SN")) {
                        b10 = 196;
                    }
                    break;
                case 2652:
                    if (str.equals("SO")) {
                        b10 = 197;
                    }
                    break;
                case 2655:
                    if (str.equals("SR")) {
                        b10 = 198;
                    }
                    break;
                case 2656:
                    if (str.equals("SS")) {
                        b10 = 199;
                    }
                    break;
                case 2657:
                    if (str.equals("ST")) {
                        b10 = 200;
                    }
                    break;
                case 2659:
                    if (str.equals("SV")) {
                        b10 = 201;
                    }
                    break;
                case 2661:
                    if (str.equals("SX")) {
                        b10 = 202;
                    }
                    break;
                case 2662:
                    if (str.equals("SY")) {
                        b10 = 203;
                    }
                    break;
                case 2663:
                    if (str.equals("SZ")) {
                        b10 = 204;
                    }
                    break;
                case 2671:
                    if (str.equals("TC")) {
                        b10 = 205;
                    }
                    break;
                case 2672:
                    if (str.equals("TD")) {
                        b10 = 206;
                    }
                    break;
                case 2675:
                    if (str.equals("TG")) {
                        b10 = 207;
                    }
                    break;
                case 2676:
                    if (str.equals("TH")) {
                        b10 = 208;
                    }
                    break;
                case 2678:
                    if (str.equals("TJ")) {
                        b10 = 209;
                    }
                    break;
                case 2680:
                    if (str.equals("TL")) {
                        b10 = 210;
                    }
                    break;
                case 2681:
                    if (str.equals("TM")) {
                        b10 = 211;
                    }
                    break;
                case 2682:
                    if (str.equals("TN")) {
                        b10 = 212;
                    }
                    break;
                case 2683:
                    if (str.equals("TO")) {
                        b10 = 213;
                    }
                    break;
                case 2686:
                    if (str.equals("TR")) {
                        b10 = 214;
                    }
                    break;
                case 2688:
                    if (str.equals("TT")) {
                        b10 = 215;
                    }
                    break;
                case 2690:
                    if (str.equals("TV")) {
                        b10 = 216;
                    }
                    break;
                case 2691:
                    if (str.equals("TW")) {
                        b10 = 217;
                    }
                    break;
                case 2694:
                    if (str.equals("TZ")) {
                        b10 = 218;
                    }
                    break;
                case 2700:
                    if (str.equals("UA")) {
                        b10 = 219;
                    }
                    break;
                case 2706:
                    if (str.equals("UG")) {
                        b10 = 220;
                    }
                    break;
                case 2718:
                    if (str.equals("US")) {
                        b10 = 221;
                    }
                    break;
                case 2724:
                    if (str.equals("UY")) {
                        b10 = 222;
                    }
                    break;
                case 2725:
                    if (str.equals("UZ")) {
                        b10 = 223;
                    }
                    break;
                case 2731:
                    if (str.equals("VA")) {
                        b10 = 224;
                    }
                    break;
                case 2733:
                    if (str.equals("VC")) {
                        b10 = 225;
                    }
                    break;
                case 2735:
                    if (str.equals("VE")) {
                        b10 = 226;
                    }
                    break;
                case 2737:
                    if (str.equals("VG")) {
                        b10 = 227;
                    }
                    break;
                case 2739:
                    if (str.equals("VI")) {
                        b10 = 228;
                    }
                    break;
                case 2744:
                    if (str.equals("VN")) {
                        b10 = 229;
                    }
                    break;
                case 2751:
                    if (str.equals("VU")) {
                        b10 = 230;
                    }
                    break;
                case 2767:
                    if (str.equals("WF")) {
                        b10 = 231;
                    }
                    break;
                case 2780:
                    if (str.equals("WS")) {
                        b10 = 232;
                    }
                    break;
                case 2803:
                    if (str.equals("XK")) {
                        b10 = 233;
                    }
                    break;
                case 2828:
                    if (str.equals("YE")) {
                        b10 = 234;
                    }
                    break;
                case 2843:
                    if (str.equals("YT")) {
                        b10 = 235;
                    }
                    break;
                case 2855:
                    if (str.equals("ZA")) {
                        b10 = 236;
                    }
                    break;
                case 2867:
                    if (str.equals("ZM")) {
                        b10 = 237;
                    }
                    break;
                case 2877:
                    if (str.equals("ZW")) {
                        b10 = 238;
                    }
                    break;
            }
            switch (b10) {
                case 0:
                case 4:
                case 17:
                case 29:
                case 50:
                case 57:
                case 113:
                case C13449BR.displayTextTitle /* 116 */:
                case C13449BR.isActionDisabled /* 202 */:
                case C13449BR.isFirst /* 225 */:
                    iArr = new int[]{1, 2, 0, 0, 2, 2};
                    break;
                case 1:
                    iArr = new int[]{1, 4, 2, 3, 4, 1};
                    break;
                case 2:
                case C13449BR.isActivated /* 204 */:
                    iArr = new int[]{4, 4, 3, 4, 2, 2};
                    break;
                case 3:
                case 41:
                    iArr = new int[]{2, 4, 3, 4, 2, 2};
                    break;
                case 5:
                    iArr = new int[]{1, 1, 1, 2, 2, 2};
                    break;
                case 6:
                case C13449BR.heroOverlayDesc /* 165 */:
                    iArr = new int[]{2, 3, 2, 3, 2, 2};
                    break;
                case 7:
                    iArr = new int[]{3, 4, 4, 3, 2, 2};
                    break;
                case 8:
                case 63:
                case C13449BR.heroArtwork /* 162 */:
                case C13449BR.imageAspectRatio /* 186 */:
                case C13449BR.imageUrl /* 190 */:
                    iArr = new int[]{4, 2, 2, 2, 2, 2};
                    break;
                case 9:
                    iArr = new int[]{2, 2, 2, 2, 1, 2};
                    break;
                case 10:
                    iArr = new int[]{2, 2, 3, 3, 2, 2};
                    break;
                case 11:
                case 61:
                case 93:
                case 102:
                case 127:
                case C13449BR.footerAction /* 145 */:
                case 188:
                    iArr = new int[]{0, 0, 0, 0, 0, 2};
                    break;
                case 12:
                    iArr = new int[]{0, 3, 1, 1, 3, 0};
                    break;
                case 13:
                    iArr = new int[]{2, 2, 3, 4, 2, 2};
                    break;
                case 14:
                case 51:
                case 121:
                case 144:
                case 172:
                case C13449BR.inLibrary /* 195 */:
                case 224:
                    iArr = new int[]{0, 2, 2, 2, 2, 2};
                    break;
                case 15:
                case 55:
                case 128:
                case C13449BR.impressionIds /* 194 */:
                    iArr = new int[]{4, 2, 3, 3, 2, 2};
                    break;
                case 16:
                case 106:
                case C13449BR.isDescriptionEnabled /* 214 */:
                    iArr = new int[]{1, 1, 1, 1, 2, 2};
                    break;
                case 18:
                    iArr = new int[]{2, 1, 3, 2, 4, 2};
                    break;
                case 19:
                    iArr = new int[]{0, 0, 1, 0, 1, 2};
                    break;
                case 20:
                case C13449BR.imageHeight /* 187 */:
                case C13449BR.isActionModeActive /* 203 */:
                case C13449BR.isAvailable /* 206 */:
                    iArr = new int[]{4, 3, 4, 4, 2, 2};
                    break;
                case 21:
                case C13449BR.hideSeparatorItemAtPosition /* 175 */:
                case C13449BR.imageUrls /* 191 */:
                    iArr = new int[]{0, 0, 0, 0, 1, 2};
                    break;
                case 22:
                    iArr = new int[]{1, 3, 1, 3, 4, 2};
                    break;
                case 23:
                case 84:
                case 92:
                case C13449BR.hasArtistLink /* 154 */:
                case C13449BR.isFloatingSearchBarHidden /* 226 */:
                case C13449BR.isLast /* 234 */:
                    iArr = new int[]{4, 4, 4, 4, 2, 2};
                    break;
                case 24:
                    iArr = new int[]{4, 4, 2, 3, 2, 2};
                    break;
                case 25:
                case 141:
                case C13449BR.highlightScale /* 177 */:
                    iArr = new int[]{1, 2, 2, 2, 2, 2};
                    break;
                case 26:
                    iArr = new int[]{0, 2, 0, 0, 2, 2};
                    break;
                case 27:
                    iArr = new int[]{3, 2, 0, 0, 2, 2};
                    break;
                case 28:
                    iArr = new int[]{1, 2, 4, 4, 2, 2};
                    break;
                case 30:
                    iArr = new int[]{1, 1, 1, 1, 2, 4};
                    break;
                case 31:
                    iArr = new int[]{3, 2, 1, 1, 2, 2};
                    break;
                case 32:
                    iArr = new int[]{3, 1, 2, 2, 3, 2};
                    break;
                case 33:
                    iArr = new int[]{3, 2, 1, 0, 2, 2};
                    break;
                case 34:
                    iArr = new int[]{1, 2, 3, 3, 2, 2};
                    break;
                case 35:
                case 42:
                    iArr = new int[]{2, 2, 2, 1, 2, 2};
                    break;
                case 36:
                case 219:
                    iArr = new int[]{0, 2, 1, 2, 3, 3};
                    break;
                case 37:
                case C13449BR.explicit /* 137 */:
                    iArr = new int[]{3, 3, 2, 2, 2, 2};
                    break;
                case 38:
                    iArr = new int[]{4, 2, 4, 2, 2, 2};
                    break;
                case 39:
                case 62:
                case 134:
                    iArr = new int[]{3, 4, 3, 3, 2, 2};
                    break;
                case 40:
                    iArr = new int[]{0, 1, 0, 0, 0, 2};
                    break;
                case 43:
                case C13449BR.isButtonEnabled /* 208 */:
                    iArr = new int[]{0, 1, 2, 2, 2, 2};
                    break;
                case 44:
                case 143:
                    iArr = new int[]{4, 3, 3, 4, 2, 2};
                    break;
                case 45:
                    iArr = new int[]{2, 0, 1, 1, 3, 1};
                    break;
                case 46:
                    iArr = new int[]{2, 3, 3, 2, 2, 2};
                    break;
                case 47:
                case C13449BR.hasOwnerRequestedToFollow /* 157 */:
                    iArr = new int[]{2, 4, 4, 4, 2, 2};
                    break;
                case 48:
                case 111:
                case C13449BR.height /* 161 */:
                case C13449BR.isCollaborative /* 210 */:
                    iArr = new int[]{4, 2, 4, 4, 2, 2};
                    break;
                case 49:
                    iArr = new int[]{2, 3, 0, 1, 2, 2};
                    break;
                case 52:
                    iArr = new int[]{1, 0, 1, 0, 0, 2};
                    break;
                case 53:
                    iArr = new int[]{0, 0, 2, 0, 1, 2};
                    break;
                case 54:
                    iArr = new int[]{0, 1, 4, 2, 2, 1};
                    break;
                case 56:
                    iArr = new int[]{0, 0, 2, 0, 0, 2};
                    break;
                case 58:
                case C13449BR.elapsedTimeFormatted /* 123 */:
                    iArr = new int[]{3, 4, 4, 4, 2, 2};
                    break;
                case 59:
                case C13449BR.isCloudIdUniversal /* 209 */:
                    iArr = new int[]{3, 3, 4, 4, 2, 2};
                    break;
                case 60:
                    iArr = new int[]{1, 3, 2, 1, 2, 2};
                    break;
                case 64:
                    iArr = new int[]{0, 0, 0, 0, 1, 0};
                    break;
                case 65:
                    iArr = new int[]{4, 3, 4, 4, 4, 2};
                    break;
                case 66:
                    iArr = new int[]{0, 0, 0, 1, 0, 2};
                    break;
                case 67:
                    iArr = new int[]{3, 2, 2, 3, 2, 2};
                    break;
                case 68:
                case C13449BR.hasCollab /* 155 */:
                case 192:
                    iArr = new int[]{3, 2, 2, 2, 2, 2};
                    break;
                case 69:
                    iArr = new int[]{4, 2, 4, 0, 2, 2};
                    break;
                case 70:
                    iArr = new int[]{0, 2, 2, 0, 2, 2};
                    break;
                case 71:
                    iArr = new int[]{1, 1, 1, 1, 0, 2};
                    break;
                case 72:
                    iArr = new int[]{3, 4, 0, 0, 2, 2};
                    break;
                case 73:
                    iArr = new int[]{1, 1, 3, 2, 2, 2};
                    break;
                case 74:
                    iArr = new int[]{2, 2, 0, 0, 2, 2};
                    break;
                case 75:
                    iArr = new int[]{1, 1, 0, 2, 2, 2};
                    break;
                case 76:
                    iArr = new int[]{3, 2, 3, 3, 2, 2};
                    break;
                case 77:
                    iArr = new int[]{0, 2, 1, 1, 2, 2};
                    break;
                case 78:
                    iArr = new int[]{3, 3, 3, 2, 2, 2};
                    break;
                case 79:
                case 97:
                case 104:
                    iArr = new int[]{0, 2, 0, 1, 2, 2};
                    break;
                case 80:
                case 130:
                    iArr = new int[]{1, 2, 2, 0, 2, 2};
                    break;
                case 81:
                case C13449BR.invitee_first_name /* 199 */:
                    iArr = new int[]{4, 3, 2, 4, 2, 2};
                    break;
                case 82:
                    iArr = new int[]{3, 4, 4, 2, 2, 2};
                    break;
                case 83:
                    iArr = new int[]{2, 1, 1, 3, 2, 2};
                    break;
                case 85:
                    iArr = new int[]{1, 0, 0, 0, 1, 2};
                    break;
                case 86:
                    iArr = new int[]{2, 1, 2, 1, 2, 2};
                    break;
                case 87:
                    iArr = new int[]{2, 2, 4, 3, 3, 2};
                    break;
                case 88:
                    iArr = new int[]{4, 4, 1, 2, 2, 2};
                    break;
                case 89:
                    iArr = new int[]{3, 1, 1, 3, 2, 2};
                    break;
                case 90:
                    iArr = new int[]{0, 1, 0, 1, 1, 0};
                    break;
                case 91:
                case 115:
                    iArr = new int[]{1, 0, 0, 0, 0, 2};
                    break;
                case 94:
                    iArr = new int[]{3, 1, 3, 3, 2, 4};
                    break;
                case 95:
                    iArr = new int[]{1, 1, 1, 1, 1, 2};
                    break;
                case 96:
                    iArr = new int[]{1, 2, 2, 3, 4, 2};
                    break;
                case 98:
                    iArr = new int[]{1, 1, 3, 2, 2, 3};
                    break;
                case 99:
                    iArr = new int[]{3, 2, 2, 0, 2, 2};
                    break;
                case 100:
                    iArr = new int[]{3, 2, 3, 2, 2, 2};
                    break;
                case 101:
                    iArr = new int[]{4, 2, 3, 3, 4, 3};
                    break;
                case 103:
                    iArr = new int[]{0, 1, 1, 2, 1, 2};
                    break;
                case 105:
                    iArr = new int[]{2, 4, 3, 1, 2, 2};
                    break;
                case 107:
                    iArr = new int[]{0, 3, 2, 3, 4, 2};
                    break;
                case 108:
                    iArr = new int[]{3, 2, 1, 1, 1, 2};
                    break;
                case 109:
                    iArr = new int[]{2, 1, 1, 2, 2, 2};
                    break;
                case 110:
                    iArr = new int[]{1, 0, 4, 2, 2, 2};
                    break;
                case 112:
                case C13449BR.isHidden /* 230 */:
                    iArr = new int[]{4, 3, 3, 2, 2, 2};
                    break;
                case 114:
                    iArr = new int[]{0, 2, 2, 4, 4, 4};
                    break;
                case C13449BR.downloaded /* 117 */:
                    iArr = new int[]{2, 1, 2, 2, 3, 2};
                    break;
                case C13449BR.drawableResId /* 118 */:
                    iArr = new int[]{1, 2, 1, 3, 2, 2};
                    break;
                case C13449BR.duration /* 119 */:
                    iArr = new int[]{3, 1, 1, 2, 2, 2};
                    break;
                case 120:
                    iArr = new int[]{2, 2, 1, 1, 2, 2};
                    break;
                case 122:
                case 138:
                    iArr = new int[]{3, 2, 3, 3, 4, 2};
                    break;
                case 124:
                case C13449BR.hideDescription /* 168 */:
                    iArr = new int[]{4, 3, 3, 3, 2, 2};
                    break;
                case 125:
                    iArr = new int[]{0, 1, 0, 1, 0, 2};
                    break;
                case 126:
                    iArr = new int[]{4, 0, 3, 2, 1, 3};
                    break;
                case 129:
                    iArr = new int[]{3, 3, 1, 1, 2, 2};
                    break;
                case 131:
                    iArr = new int[]{1, 0, 0, 0, 2, 2};
                    break;
                case 132:
                    iArr = new int[]{2, 0, 0, 1, 3, 2};
                    break;
                case C13449BR.errorMode /* 133 */:
                    iArr = new int[]{1, 2, 2, 3, 2, 2};
                    break;
                case 135:
                case C13449BR.isDarkArtwork /* 211 */:
                case C13449BR.isDigitalMaster /* 216 */:
                case C13449BR.isInUberHeader /* 231 */:
                    iArr = new int[]{4, 2, 2, 4, 2, 2};
                    break;
                case C13449BR.explanation /* 136 */:
                    iArr = new int[]{1, 0, 0, 1, 3, 2};
                    break;
                case C13449BR.extendGradientColor /* 139 */:
                    iArr = new int[]{2, 0, 2, 2, 2, 2};
                    break;
                case 140:
                    iArr = new int[]{0, 2, 4, 4, 3, 1};
                    break;
                case 142:
                    iArr = new int[]{2, 1, 2, 3, 2, 2};
                    break;
                case C13449BR.footnote /* 146 */:
                    iArr = new int[]{3, 1, 0, 2, 2, 2};
                    break;
                case C13449BR.forceLyricsButtonEnabled /* 147 */:
                    iArr = new int[]{3, 2, 1, 3, 4, 2};
                    break;
                case C13449BR.foregroundDrawable /* 148 */:
                    iArr = new int[]{3, 2, 2, 1, 2, 2};
                    break;
                case C13449BR.frequencyTxt /* 149 */:
                    iArr = new int[]{2, 4, 4, 4, 3, 2};
                    break;
                case C13449BR.friendsSetting /* 150 */:
                    iArr = new int[]{1, 0, 4, 1, 1, 0};
                    break;
                case C13449BR.fullName /* 151 */:
                case C13449BR.isInitialized /* 232 */:
                    iArr = new int[]{3, 1, 2, 2, 2, 2};
                    break;
                case C13449BR.genre /* 152 */:
                    iArr = new int[]{3, 4, 3, 2, 2, 2};
                    break;
                case C13449BR.gradientColorOverride /* 153 */:
                case C13449BR.isLaunchAsLibraryItem /* 235 */:
                    iArr = new int[]{2, 3, 3, 4, 2, 2};
                    break;
                case C13449BR.hasNext /* 156 */:
                    iArr = new int[]{3, 4, 2, 1, 2, 2};
                    break;
                case C13449BR.hasPrevious /* 158 */:
                    iArr = new int[]{2, 1, 4, 3, 0, 4};
                    break;
                case C13449BR.hasProfile /* 159 */:
                    iArr = new int[]{0, 0, 3, 0, 0, 2};
                    break;
                case C13449BR.hasVariation /* 160 */:
                    iArr = new int[]{2, 2, 4, 3, 2, 2};
                    break;
                case C13449BR.heroBGColor /* 163 */:
                    iArr = new int[]{0, 0, 1, 2, 4, 2};
                    break;
                case C13449BR.heroImageUrl /* 164 */:
                    iArr = new int[]{2, 3, 1, 2, 4, 2};
                    break;
                case C13449BR.heroOverlayTitle /* 166 */:
                    iArr = new int[]{1, 2, 4, 4, 3, 2};
                    break;
                case C13449BR.hiddenOnSocialProfile /* 167 */:
                    iArr = new int[]{2, 2, 3, 1, 2, 2};
                    break;
                case C13449BR.hideDivider /* 169 */:
                    iArr = new int[]{2, 1, 2, 3, 2, 1};
                    break;
                case C13449BR.hideEllipse /* 170 */:
                    iArr = new int[]{3, 3, 3, 3, 2, 2};
                    break;
                case C13449BR.hideEndMargin /* 171 */:
                    iArr = new int[]{1, 0, 2, 2, 4, 4};
                    break;
                case C13449BR.hideSchedule /* 173 */:
                    iArr = new int[]{2, 0, 2, 1, 2, 0};
                    break;
                case C13449BR.hideSeparator /* 174 */:
                    iArr = new int[]{3, 4, 1, 3, 2, 2};
                    break;
                case C13449BR.hideTitle /* 176 */:
                    iArr = new int[]{2, 2, 4, 1, 2, 2};
                    break;
                case C13449BR.highlighted /* 178 */:
                    iArr = new int[]{1, 4, 4, 4, 4, 2};
                    break;
                case C13449BR.hometown /* 179 */:
                    iArr = new int[]{0, 3, 2, 3, 1, 2};
                    break;
                case C13449BR.horizontalMargin /* 180 */:
                    iArr = new int[]{0, 0, 1, 1, 3, 2};
                    break;
                case C13449BR.horizontalMarginOverride /* 181 */:
                    iArr = new int[]{1, 0, 0, 1, 2, 2};
                    break;
                case C13449BR.horizontalPadding /* 182 */:
                    iArr = new int[]{1, 0, 0, 1, 3, 3};
                    break;
                case C13449BR.horizontalPaddingOverride /* 183 */:
                    iArr = new int[]{3, 3, 2, 0, 2, 2};
                    break;
                case C13449BR.icon /* 184 */:
                    iArr = new int[]{3, 1, 1, 2, 2, 0};
                    break;
                case C13449BR.iconDrawable /* 185 */:
                case C13449BR.isLyricRtl /* 238 */:
                    iArr = new int[]{4, 2, 4, 3, 2, 2};
                    break;
                case 189:
                    iArr = new int[]{2, 3, 3, 3, 1, 1};
                    break;
                case C13449BR.imageWidth /* 193 */:
                    iArr = new int[]{0, 1, 1, 1, 2, 2};
                    break;
                case C13449BR.includedLayoutMargins /* 196 */:
                    iArr = new int[]{4, 4, 3, 2, 2, 2};
                    break;
                case C13449BR.indicatorColor /* 197 */:
                    iArr = new int[]{2, 2, 3, 4, 4, 2};
                    break;
                case C13449BR.initials /* 198 */:
                    iArr = new int[]{2, 4, 4, 1, 2, 2};
                    break;
                case 200:
                    iArr = new int[]{2, 2, 1, 2, 2, 2};
                    break;
                case C13449BR.inviter_email_id /* 201 */:
                    iArr = new int[]{2, 3, 2, 1, 2, 2};
                    break;
                case C13449BR.isAddMusicMode /* 205 */:
                    iArr = new int[]{3, 2, 1, 2, 2, 2};
                    break;
                case 207:
                    iArr = new int[]{3, 4, 1, 0, 2, 2};
                    break;
                case C13449BR.isDarkBG /* 212 */:
                    iArr = new int[]{3, 1, 1, 1, 2, 2};
                    break;
                case C13449BR.isDarkBackground /* 213 */:
                    iArr = new int[]{3, 2, 4, 3, 2, 2};
                    break;
                case C13449BR.isDescriptionVisible /* 215 */:
                    iArr = new int[]{2, 4, 1, 0, 2, 2};
                    break;
                case C13449BR.isDividerVisible /* 217 */:
                    iArr = new int[]{0, 0, 0, 0, 0, 0};
                    break;
                case C13449BR.isDownloading /* 218 */:
                    iArr = new int[]{3, 4, 2, 1, 3, 2};
                    break;
                case C13449BR.isEnabled /* 220 */:
                    iArr = new int[]{3, 3, 2, 3, 4, 2};
                    break;
                case C13449BR.isExpanded /* 221 */:
                    iArr = new int[]{2, 2, 4, 1, 3, 1};
                    break;
                case C13449BR.isExplanationVisible /* 222 */:
                    iArr = new int[]{2, 1, 1, 2, 1, 2};
                    break;
                case C13449BR.isExplicit /* 223 */:
                    iArr = new int[]{1, 2, 3, 4, 3, 2};
                    break;
                case C13449BR.isFollowButtonInactive /* 227 */:
                    iArr = new int[]{2, 2, 1, 1, 2, 4};
                    break;
                case C13449BR.isGreyedOut /* 228 */:
                    iArr = new int[]{0, 2, 1, 2, 2, 2};
                    break;
                case C13449BR.isGroup /* 229 */:
                    iArr = new int[]{0, 0, 1, 2, 2, 2};
                    break;
                case C13449BR.isItemSelected /* 233 */:
                    iArr = new int[]{1, 2, 1, 1, 2, 2};
                    break;
                case C13449BR.isLive /* 236 */:
                    iArr = new int[]{2, 4, 2, 1, 1, 2};
                    break;
                case C13449BR.isLoading /* 237 */:
                    iArr = new int[]{4, 4, 4, 3, 2, 2};
                    break;
                default:
                    iArr = new int[]{2, 2, 2, 2, 2, 2};
                    break;
            }
            if (i10 == 2) {
                jLongValue = ((Long) f23690p.get(iArr[0])).longValue();
            } else if (i10 == 3) {
                jLongValue = ((Long) f23691q.get(iArr[1])).longValue();
            } else if (i10 == 4) {
                jLongValue = ((Long) f23692r.get(iArr[2])).longValue();
            } else if (i10 == 5) {
                jLongValue = ((Long) f23693s.get(iArr[3])).longValue();
            } else if (i10 == 7) {
                jLongValue = ((Long) f23690p.get(iArr[0])).longValue();
            } else if (i10 != 9) {
                jLongValue = i10 != 10 ? 1000000L : ((Long) f23694t.get(iArr[4])).longValue();
            } else {
                jLongValue = ((Long) f23695u.get(iArr[5])).longValue();
            }
            lValueOf = Long.valueOf(jLongValue);
        }
        if (lValueOf == null) {
            lValueOf = 1000000L;
        }
        return lValueOf.longValue();
    }

    /* JADX INFO: renamed from: g */
    public final void m9533g(int i10, long j10, long j11) {
        final int i11;
        final long j12;
        final long j13;
        if (i10 == 0 && j10 == 0 && j11 == this.f23709m) {
            return;
        }
        this.f23709m = j11;
        for (final InterfaceC7030d.a.C26045a.C26046a c26046a : this.f23699c.f23679a) {
            if (c26046a.f23682c) {
                i11 = i10;
                j12 = j10;
                j13 = j11;
            } else {
                i11 = i10;
                j12 = j10;
                j13 = j11;
                c26046a.f23680a.post(new Runnable() { // from class: V3.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC7030d.a.C26045a.C26046a c26046a2 = c26046a;
                        c26046a2.f23681b.onBandwidthSample(i11, j12, j13);
                    }
                });
            }
            i10 = i11;
            j10 = j12;
            j11 = j13;
        }
    }

    @Override // p441V3.InterfaceC7030d
    public final synchronized long getBitrateEstimate() {
        return this.f23708l;
    }

    @Override // p441V3.InterfaceC7030d
    public final C7033g getTransferListener() {
        return this;
    }
}
