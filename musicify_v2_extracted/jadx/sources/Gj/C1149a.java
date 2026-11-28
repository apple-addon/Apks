package Gj;

import Ei.k0;
import J3.C1334e;
import K2.C1579g;
import K2.C1580h;
import K2.X;
import Re.Q;
import Sa.C2135i;
import android.net.Uri;
import com.apple.android.music.ui.modal.C4116p;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.source.hls.DefaultHlsExtractorFactory;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.U4;
import com.google.android.gms.internal.measurement.X4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import p252m1.D;
import p252m1.Z;
import p291o1.AbstractC5558d0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: Gj.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1149a implements Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f5511b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static long f5512c = 30000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f5513d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile boolean f5514e = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5515a;

    public /* synthetic */ C1149a(int i10) {
        this.f5515a = i10;
    }

    public static final long b(int i10) {
        if (!(i10 > 0)) {
            R.d.a("The span value should be higher than 0");
        }
        return i10;
    }

    public static final void c(String str, String str2, ArrayList arrayList, p308oi.l continueWithStandardDialog, InterfaceC6988n interfaceC6988n, int i10) {
        kotlin.jvm.internal.l.g(continueWithStandardDialog, "continueWithStandardDialog");
        C6994q c6994qI = interfaceC6988n.i(1908698201);
        if ((((c6994qI.O(str) ? 4 : 2) | i10 | (c6994qI.O(str2) ? 32 : 16) | (c6994qI.C(arrayList) ? 256 : 128) | (c6994qI.C(continueWithStandardDialog) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024)) & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(-1334126396);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new C2135i(1);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C4116p.b((p308oi.a) objA, null, null, H0.i.c(-45209293, true, new X6.g(str), c6994qI), H0.i.c(903280436, true, new X6.h(str2), c6994qI), H0.i.c(-1297480507, true, new X6.i(arrayList, continueWithStandardDialog), c6994qI), c6994qI, 224262, 6);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new X6.f(str, str2, arrayList, continueWithStandardDialog, i10, 0);
        }
    }

    public static final long d(String str) {
        Hj.c cVar;
        char cCharAt;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        int i10 = Hj.a.f6551d;
        char cCharAt2 = str.charAt(0);
        int i11 = (cCharAt2 == '+' || cCharAt2 == '-') ? 1 : 0;
        boolean z10 = (i11 > 0) && A.c0(str, '-');
        if (length <= i11) {
            throw new IllegalArgumentException("No components");
        }
        if (str.charAt(i11) != 'P') {
            throw new IllegalArgumentException();
        }
        int i12 = i11 + 1;
        if (i12 == length) {
            throw new IllegalArgumentException();
        }
        Hj.c cVar2 = null;
        long jS = 0;
        boolean z11 = false;
        while (i12 < length) {
            if (str.charAt(i12) != 'T') {
                int i13 = i12;
                while (i13 < str.length() && (('0' <= (cCharAt = str.charAt(i13)) && cCharAt < ':') || A.G("+-.", cCharAt))) {
                    i13++;
                }
                String strSubstring = str.substring(i12, i13);
                kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                if (strSubstring.length() == 0) {
                    throw new IllegalArgumentException();
                }
                int length2 = strSubstring.length() + i12;
                if (length2 < 0 || length2 >= str.length()) {
                    throw new IllegalArgumentException("Missing unit for value ".concat(strSubstring));
                }
                char cCharAt3 = str.charAt(length2);
                int i14 = length2 + 1;
                if (z11) {
                    if (cCharAt3 == 'H') {
                        cVar = Hj.c.HOURS;
                    } else if (cCharAt3 == 'M') {
                        cVar = Hj.c.MINUTES;
                    } else {
                        if (cCharAt3 != 'S') {
                            throw new IllegalArgumentException("Invalid duration ISO time unit: " + cCharAt3);
                        }
                        cVar = Hj.c.SECONDS;
                    }
                } else {
                    if (cCharAt3 != 'D') {
                        throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + cCharAt3);
                    }
                    cVar = Hj.c.DAYS;
                }
                if (cVar2 != null && cVar2.compareTo(cVar) <= 0) {
                    throw new IllegalArgumentException("Unexpected order of duration components");
                }
                int iN = A.N(strSubstring, '.', 0, 6);
                if (cVar != Hj.c.SECONDS || iN <= 0) {
                    jS = Hj.a.s(jS, v(s(strSubstring), cVar));
                } else {
                    String strSubstring2 = strSubstring.substring(0, iN);
                    kotlin.jvm.internal.l.f(strSubstring2, "substring(...)");
                    long jS2 = Hj.a.s(jS, v(s(strSubstring2), cVar));
                    String strSubstring3 = strSubstring.substring(iN);
                    kotlin.jvm.internal.l.f(strSubstring3, "substring(...)");
                    double d10 = Double.parseDouble(strSubstring3);
                    double dF = f.f(d10, cVar, Hj.c.NANOSECONDS);
                    if (Double.isNaN(dF)) {
                        throw new IllegalArgumentException("Duration value cannot be NaN.");
                    }
                    long jC = p347qi.a.c(dF);
                    jS = Hj.a.s(jS2, (-4611686018426999999L > jC || jC >= 4611686018427000000L) ? j(p347qi.a.c(f.f(d10, cVar, Hj.c.MILLISECONDS))) : k(jC));
                }
                cVar2 = cVar;
                i12 = i14;
            } else {
                if (z11 || (i12 = i12 + 1) == length) {
                    throw new IllegalArgumentException();
                }
                z11 = true;
            }
        }
        return z10 ? Hj.a.v(jS) : jS;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0093  */
    /* JADX WARN: Code duplicated, block: B:39:0x0096  */
    /* JADX WARN: Code duplicated, block: B:43:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0067->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [T, java.lang.Throwable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0084 -> B:25:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0087 -> B:25:0x0067). Please report as a decompilation issue!!! */
    public static final Object e(List list, X x10, p150gi.c cVar) throws Throwable {
        C1579g c1579g;
        List list2;
        F f10;
        Iterator it;
        Throwable th2;
        p308oi.l lVar;
        if (cVar instanceof C1579g) {
            c1579g = (C1579g) cVar;
            int i10 = c1579g.f9994d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1579g.f9994d = i10 - Integer.MIN_VALUE;
            } else {
                c1579g = new C1579g(cVar);
            }
        } else {
            c1579g = new C1579g(cVar);
        }
        Object obj = c1579g.f9993c;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c1579g.f9994d;
        if (i11 != 0) {
            if (i11 == 1) {
                list2 = (List) c1579g.f9991a;
                p020ai.r.b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = c1579g.f9992b;
                f10 = (F) c1579g.f9991a;
                try {
                    p020ai.r.b(obj);
                } catch (Throwable th3) {
                    T t9 = f10.f62969a;
                    if (t9 == 0) {
                        f10.f62969a = th3;
                    } else {
                        L0.a.g((Throwable) t9, th3);
                    }
                }
            }
            while (it.hasNext()) {
                lVar = (p308oi.l) it.next();
                c1579g.f9991a = f10;
                c1579g.f9992b = it;
                c1579g.f9994d = 2;
                if (lVar.invoke(c1579g) == obj2) {
                    return obj2;
                }
            }
            th2 = (Throwable) f10.f62969a;
            if (th2 == null) {
                return Unit.f62964a;
            }
            throw th2;
        }
        p020ai.r.b(obj);
        ArrayList arrayList = new ArrayList();
        C1580h c1580h = new C1580h(list, arrayList, null);
        c1579g.f9991a = arrayList;
        c1579g.f9994d = 1;
        if (x10.a(c1580h, c1579g) == obj2) {
            return obj2;
        }
        list2 = arrayList;
        f10 = new F();
        it = list2.iterator();
        while (it.hasNext()) {
            lVar = (p308oi.l) it.next();
            c1579g.f9991a = f10;
            c1579g.f9992b = it;
            c1579g.f9994d = 2;
            if (lVar.invoke(c1579g) == obj2) {
                return obj2;
            }
        }
        th2 = (Throwable) f10.f62969a;
        if (th2 == null) {
            return Unit.f62964a;
        }
        throw th2;
    }

    public static final U0.d f(p252m1.A a10) {
        p252m1.A aE = a10.E();
        return aE != null ? aE.N(a10, true) : new U0.d(0.0f, 0.0f, (int) (a10.a() >> 32), (int) (a10.a() & 4294967295L));
    }

    public static final U0.d g(p252m1.A a10, boolean z10) {
        p252m1.A aM = m(a10);
        float fA = (int) (aM.a() >> 32);
        float fA2 = (int) (aM.a() & 4294967295L);
        U0.d dVarN = aM.N(a10, z10);
        float f10 = dVarN.f21745a;
        if (z10) {
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            if (f10 > fA) {
                f10 = fA;
            }
        }
        float f11 = dVarN.f21746b;
        if (z10) {
            if (f11 < 0.0f) {
                f11 = 0.0f;
            }
            if (f11 > fA2) {
                f11 = fA2;
            }
        }
        float f12 = dVarN.f21747c;
        if (z10) {
            if (f12 < 0.0f) {
                f12 = 0.0f;
            }
            if (f12 <= fA) {
                fA = f12;
            }
            f12 = fA;
        }
        float f13 = dVarN.f21748d;
        if (z10) {
            float f14 = f13 >= 0.0f ? f13 : 0.0f;
            if (f14 <= fA2) {
                fA2 = f14;
            }
            f13 = fA2;
        }
        if (f10 == f12 || f11 == f13) {
            return U0.d.f21744e;
        }
        long jP = aM.p((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L));
        long jP2 = aM.p((((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L));
        long jP3 = aM.p((((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L));
        long jP4 = aM.p((((long) Float.floatToRawIntBits(f13)) & 4294967295L) | (((long) Float.floatToRawIntBits(f10)) << 32));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jP >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jP2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jP4 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jP3 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jP & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jP2 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (jP4 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (jP3 & 4294967295L));
        return new U0.d(fMin, Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), fMax, Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    public static void h(int i10) {
        if (2 > i10 || i10 >= 37) {
            StringBuilder sbC = C1334e.c(i10, "radix ", " was not in valid range ");
            sbC.append(new p425ui.f(2, 36, 1));
            throw new IllegalArgumentException(sbC.toString());
        }
    }

    public static final long i(long j10) {
        long j11 = (j10 << 1) + 1;
        int i10 = Hj.a.f6551d;
        int i11 = Hj.b.f6553a;
        return j11;
    }

    public static final long j(long j10) {
        return (-4611686018426L > j10 || j10 >= 4611686018427L) ? i(p425ui.j.j(j10, -4611686018427387903L, 4611686018427387903L)) : k(j10 * ((long) 1000000));
    }

    public static final long k(long j10) {
        long j11 = j10 << 1;
        int i10 = Hj.a.f6551d;
        int i11 = Hj.b.f6553a;
        return j11;
    }

    public static final boolean l(char c10, char c11, boolean z10) {
        if (c10 == c11) {
            return true;
        }
        if (!z10) {
            return false;
        }
        char upperCase = Character.toUpperCase(c10);
        char upperCase2 = Character.toUpperCase(c11);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static final p252m1.A m(p252m1.A a10) {
        p252m1.A a11;
        p252m1.A aE = a10.E();
        while (true) {
            p252m1.A a12 = aE;
            a11 = a10;
            a10 = a12;
            if (a10 == null) {
                break;
            }
            aE = a10.E();
        }
        AbstractC5558d0 abstractC5558d0 = a11 instanceof AbstractC5558d0 ? (AbstractC5558d0) a11 : null;
        if (abstractC5558d0 == null) {
            return a11;
        }
        AbstractC5558d0 abstractC5558d1 = abstractC5558d0.f66712V;
        while (true) {
            AbstractC5558d0 abstractC5558d2 = abstractC5558d1;
            AbstractC5558d0 abstractC5558d3 = abstractC5558d0;
            abstractC5558d0 = abstractC5558d2;
            if (abstractC5558d0 == null) {
                return abstractC5558d3;
            }
            abstractC5558d1 = abstractC5558d0.f66712V;
        }
    }

    public static final String n(Z z10) {
        String string;
        Object objA = D.a(z10);
        if (objA == null) {
            objA = k0.h(z10);
        }
        return (objA == null || (string = objA.toString()) == null) ? "null" : string;
    }

    /* JADX WARN: Code duplicated, block: B:134:0x021e A[PHI: r23
      0x021e: PHI (r23v32 int) = 
      (r23v1 int)
      (r23v2 int)
      (r23v3 int)
      (r23v4 int)
      (r23v5 int)
      (r23v6 int)
      (r23v7 int)
      (r23v8 int)
      (r23v9 int)
      (r23v10 int)
      (r23v11 int)
      (r23v12 int)
      (r23v13 int)
      (r23v14 int)
      (r23v15 int)
      (r23v16 int)
      (r23v17 int)
      (r23v18 int)
      (r23v19 int)
      (r23v20 int)
      (r23v21 int)
      (r23v22 int)
      (r23v23 int)
      (r23v24 int)
      (r23v25 int)
      (r23v26 int)
      (r23v27 int)
      (r23v28 int)
      (r23v29 int)
      (r23v30 int)
      (r23v31 int)
      (r23v33 int)
     binds: [B:133:0x021c, B:129:0x020e, B:125:0x0201, B:121:0x01f3, B:117:0x01e5, B:113:0x01d7, B:109:0x01ca, B:105:0x01bb, B:101:0x01ac, B:97:0x019d, B:93:0x018e, B:89:0x017f, B:85:0x0170, B:81:0x0161, B:77:0x0152, B:73:0x0143, B:69:0x0134, B:65:0x0125, B:61:0x0116, B:57:0x0107, B:53:0x00f7, B:49:0x00e7, B:45:0x00d7, B:41:0x00c7, B:37:0x00b7, B:33:0x00a7, B:29:0x0097, B:25:0x0087, B:21:0x0077, B:17:0x0067, B:13:0x0057, B:9:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    public static int o(String str) {
        int i10;
        byte b10;
        if (str == null) {
            return -1;
        }
        String strN = p509z3.A.n(str);
        strN.getClass();
        switch (strN.hashCode()) {
            case -2123537834:
                i10 = 20;
                if (!strN.equals(MimeTypes.AUDIO_E_AC3_JOC)) {
                    b10 = -1;
                } else {
                    b10 = 0;
                }
                break;
            case -1662384011:
                i10 = 20;
                if (!strN.equals("video/mp2p")) {
                    b10 = -1;
                } else {
                    b10 = 1;
                }
                break;
            case -1662384007:
                i10 = 20;
                if (!strN.equals("video/mp2t")) {
                    b10 = -1;
                } else {
                    b10 = 2;
                }
                break;
            case -1662095187:
                i10 = 20;
                if (!strN.equals(MimeTypes.VIDEO_WEBM)) {
                    b10 = -1;
                } else {
                    b10 = 3;
                }
                break;
            case -1606874997:
                i10 = 20;
                if (!strN.equals(MimeTypes.AUDIO_AMR_WB)) {
                    b10 = -1;
                } else {
                    b10 = 4;
                }
                break;
            case -1487656890:
                i10 = 20;
                if (!strN.equals("image/avif")) {
                    b10 = -1;
                } else {
                    b10 = 5;
                }
                break;
            case -1487464693:
                i10 = 20;
                if (!strN.equals("image/heic")) {
                    b10 = -1;
                } else {
                    b10 = 6;
                }
                break;
            case -1487464690:
                i10 = 20;
                if (!strN.equals("image/heif")) {
                    b10 = -1;
                } else {
                    b10 = 7;
                }
                break;
            case -1487394660:
                i10 = 20;
                if (!strN.equals("image/jpeg")) {
                    b10 = -1;
                } else {
                    b10 = 8;
                }
                break;
            case -1487018032:
                i10 = 20;
                if (!strN.equals("image/webp")) {
                    b10 = -1;
                } else {
                    b10 = 9;
                }
                break;
            case -1248337486:
                i10 = 20;
                if (!strN.equals(MimeTypes.APPLICATION_MP4)) {
                    b10 = -1;
                } else {
                    b10 = 10;
                }
                break;
            case -1079884372:
                i10 = 20;
                if (!strN.equals("video/x-msvideo")) {
                    b10 = -1;
                } else {
                    b10 = 11;
                }
                break;
            case -1004728940:
                i10 = 20;
                if (!strN.equals(MimeTypes.TEXT_VTT)) {
                    b10 = -1;
                } else {
                    b10 = 12;
                }
                break;
            case -879272239:
                i10 = 20;
                if (!strN.equals("image/bmp")) {
                    b10 = -1;
                } else {
                    b10 = 13;
                }
                break;
            case -879258763:
                i10 = 20;
                if (!strN.equals("image/png")) {
                    b10 = -1;
                } else {
                    b10 = 14;
                }
                break;
            case -387023398:
                i10 = 20;
                if (!strN.equals("audio/x-matroska")) {
                    b10 = -1;
                } else {
                    b10 = 15;
                }
                break;
            case -43467528:
                i10 = 20;
                if (!strN.equals(MimeTypes.APPLICATION_WEBM)) {
                    b10 = -1;
                } else {
                    b10 = 16;
                }
                break;
            case 13915911:
                i10 = 20;
                if (!strN.equals("video/x-flv")) {
                    b10 = -1;
                } else {
                    b10 = 17;
                }
                break;
            case 187078296:
                i10 = 20;
                if (!strN.equals(MimeTypes.AUDIO_AC3)) {
                    b10 = -1;
                } else {
                    b10 = 18;
                }
                break;
            case 187078297:
                i10 = 20;
                if (!strN.equals(MimeTypes.AUDIO_AC4)) {
                    b10 = -1;
                } else {
                    b10 = 19;
                }
                break;
            case 187078669:
                i10 = 20;
                if (!strN.equals("audio/amr")) {
                    b10 = -1;
                } else {
                    b10 = 20;
                }
                break;
            case 187090232:
                i10 = 20;
                if (!strN.equals(MimeTypes.AUDIO_MP4)) {
                    b10 = -1;
                } else {
                    b10 = 21;
                }
                break;
            case 187091926:
                i10 = 20;
                if (!strN.equals("audio/ogg")) {
                    b10 = -1;
                } else {
                    b10 = 22;
                }
                break;
            case 187099443:
                i10 = 20;
                if (!strN.equals("audio/wav")) {
                    b10 = -1;
                } else {
                    b10 = 23;
                }
                break;
            case 1331848029:
                i10 = 20;
                if (!strN.equals(MimeTypes.VIDEO_MP4)) {
                    b10 = -1;
                } else {
                    b10 = 24;
                }
                break;
            case 1503095341:
                i10 = 20;
                if (!strN.equals(MimeTypes.AUDIO_AMR_NB)) {
                    b10 = -1;
                } else {
                    b10 = 25;
                }
                break;
            case 1504578661:
                i10 = 20;
                if (!strN.equals(MimeTypes.AUDIO_E_AC3)) {
                    b10 = -1;
                } else {
                    b10 = 26;
                }
                break;
            case 1504619009:
                i10 = 20;
                if (!strN.equals(MimeTypes.AUDIO_FLAC)) {
                    b10 = -1;
                } else {
                    b10 = 27;
                }
                break;
            case 1504824762:
                i10 = 20;
                if (!strN.equals("audio/midi")) {
                    b10 = -1;
                } else {
                    b10 = 28;
                }
                break;
            case 1504831518:
                i10 = 20;
                if (!strN.equals(MimeTypes.AUDIO_MPEG)) {
                    b10 = -1;
                } else {
                    b10 = 29;
                }
                break;
            case 1505118770:
                i10 = 20;
                if (!strN.equals(MimeTypes.AUDIO_WEBM)) {
                    b10 = -1;
                } else {
                    b10 = 30;
                }
                break;
            case 2039520277:
                i10 = 20;
                if (!strN.equals("video/x-matroska")) {
                    b10 = -1;
                } else {
                    b10 = 31;
                }
                break;
            default:
                b10 = -1;
                i10 = 20;
                break;
        }
        switch (b10) {
            case 0:
            case 18:
            case 26:
                return 0;
            case 1:
                return 10;
            case 2:
                return 11;
            case 3:
            case 15:
            case 16:
            case 30:
            case 31:
                return 6;
            case 4:
            case 20:
            case 25:
                return 3;
            case 5:
                return 21;
            case 6:
            case 7:
                return i10;
            case 8:
                return 14;
            case 9:
                return 18;
            case 10:
            case 21:
            case 24:
                return 8;
            case 11:
                return 16;
            case 12:
                return 13;
            case 13:
                return 19;
            case 14:
                return 17;
            case 17:
                return 5;
            case 19:
                return 1;
            case 22:
                return 9;
            case 23:
                return 12;
            case 27:
                return 4;
            case 28:
                return 15;
            case 29:
                return 7;
            default:
                return -1;
        }
    }

    public static int p(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(DefaultHlsExtractorFactory.AC3_FILE_EXTENSION) || lastPathSegment.endsWith(DefaultHlsExtractorFactory.EC3_FILE_EXTENSION)) {
            return 0;
        }
        if (lastPathSegment.endsWith(DefaultHlsExtractorFactory.AC4_FILE_EXTENSION)) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(DefaultHlsExtractorFactory.AAC_FILE_EXTENSION)) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
            return 15;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(DefaultHlsExtractorFactory.MP3_FILE_EXTENSION)) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(DefaultHlsExtractorFactory.M4_FILE_EXTENSION_PREFIX, lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(DefaultHlsExtractorFactory.CMF_FILE_EXTENSION_PREFIX, lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(DefaultHlsExtractorFactory.VTT_FILE_EXTENSION) || lastPathSegment.endsWith(DefaultHlsExtractorFactory.WEBVTT_FILE_EXTENSION)) {
            return 13;
        }
        if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
            return 14;
        }
        if (lastPathSegment.endsWith(".avi")) {
            return 16;
        }
        if (lastPathSegment.endsWith(".png")) {
            return 17;
        }
        if (lastPathSegment.endsWith(".webp")) {
            return 18;
        }
        if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
            return 19;
        }
        if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
            return 20;
        }
        return lastPathSegment.endsWith(".avif") ? 21 : -1;
    }

    public static boolean q(char c10) {
        return Character.isWhitespace(c10) || Character.isSpaceChar(c10);
    }

    public static final void r(String str, String msg) {
        kotlin.jvm.internal.l.g(msg, "msg");
        String string = msg.toString();
        kotlin.jvm.internal.l.g(string, "<this>");
        E.a.c(3900, 3900);
        int length = string.length();
        int i10 = 0;
        ArrayList<String> arrayList = new ArrayList((length / 3900) + (length % 3900 == 0 ? 0 : 1));
        while (i10 >= 0 && i10 < length) {
            int i11 = i10 + 3900;
            CharSequence it = string.subSequence(i10, (i11 < 0 || i11 > length) ? length : i11);
            kotlin.jvm.internal.l.g(it, "it");
            arrayList.add(it.toString());
            i10 = i11;
        }
        for (String str2 : arrayList) {
        }
    }

    public static final long s(String str) {
        char cCharAt;
        int length = str.length();
        int i10 = (length <= 0 || !A.G("+-", str.charAt(0))) ? 0 : 1;
        if (length - i10 > 16) {
            int i11 = i10;
            while (true) {
                if (i10 >= length) {
                    if (length - i11 <= 16) {
                        break;
                    }
                    return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                char cCharAt2 = str.charAt(i10);
                if (cCharAt2 == '0') {
                    if (i11 == i10) {
                        i11++;
                    }
                } else if ('1' > cCharAt2 || cCharAt2 >= ':') {
                    break;
                }
                i10++;
            }
        }
        return (!w.E(str, "+", false) || length <= 1 || '0' > (cCharAt = str.charAt(1)) || cCharAt >= ':') ? Long.parseLong(str) : Long.parseLong(B.m0(1, str));
    }

    public static String t(char c10) {
        String strValueOf = String.valueOf(c10);
        kotlin.jvm.internal.l.e(strValueOf, "null cannot be cast to non-null type java.lang.String");
        Locale locale = Locale.ROOT;
        String upperCase = strValueOf.toUpperCase(locale);
        kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
        if (upperCase.length() <= 1) {
            return String.valueOf(Character.toTitleCase(c10));
        }
        if (c10 == 329) {
            return upperCase;
        }
        char cCharAt = upperCase.charAt(0);
        String strSubstring = upperCase.substring(1);
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        String lowerCase = strSubstring.toLowerCase(locale);
        kotlin.jvm.internal.l.f(lowerCase, "toLowerCase(...)");
        return cCharAt + lowerCase;
    }

    public static final long u(int i10, Hj.c unit) {
        kotlin.jvm.internal.l.g(unit, "unit");
        return unit.compareTo(Hj.c.SECONDS) <= 0 ? k(f.h(i10, unit, Hj.c.NANOSECONDS)) : v(i10, unit);
    }

    public static final long v(long j10, Hj.c unit) {
        kotlin.jvm.internal.l.g(unit, "unit");
        Hj.c cVar = Hj.c.NANOSECONDS;
        long jH = f.h(4611686018426999999L, cVar, unit);
        return ((-jH) > j10 || j10 > jH) ? i(p425ui.j.j(f.g(j10, unit, Hj.c.MILLISECONDS), -4611686018427387903L, 4611686018427387903L)) : k(f.h(j10, unit, cVar));
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f5515a) {
            case 3:
                return Boolean.valueOf(((X4) U4.f53616b.get()).c());
            default:
                return Long.valueOf(((L4) I4.f53457b.get()).X());
        }
    }
}
