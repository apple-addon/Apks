package p149Gj;

import ai.C8541r;
import android.net.Uri;
import com.apple.android.music.p586ui.modal.C15457p;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.source.hls.DefaultHlsExtractorFactory;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17074U4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17095X4;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p106Ei.C1151k0;
import p151H0.C1853i;
import p169Hj.C2035a;
import p169Hj.C2036b;
import p169Hj.EnumC2037c;
import p195J3.C2495e;
import p215K2.C3121g;
import p215K2.C3123h;
import p215K2.InterfaceC3106X;
import p234L0.C3408a;
import p356R.C4907d;
import p371Re.InterfaceC5193Q;
import p388Sa.C5804i;
import p419U0.C6544d;
import p484X6.C7681f;
import p484X6.C7682g;
import p484X6.C7683h;
import p484X6.C7684i;
import p757m1.C20464D;
import p757m1.InterfaceC20458A;
import p757m1.InterfaceC20506Z;
import p786o1.AbstractC20995d0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;
import p902ui.C23535f;
import p902ui.C23539j;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p987z3.C25700A;

/* JADX INFO: renamed from: Gj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1710a implements InterfaceC5193Q {

    /* JADX INFO: renamed from: b */
    public static boolean f5557b = false;

    /* JADX INFO: renamed from: c */
    public static long f5558c = 30000;

    /* JADX INFO: renamed from: d */
    public static int f5559d = 3;

    /* JADX INFO: renamed from: e */
    public static volatile boolean f5560e = true;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5561a;

    public /* synthetic */ C1710a(int i10) {
        this.f5561a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final long m2888b(int i10) {
        if (!(i10 > 0)) {
            C4907d.m7139a("The span value should be higher than 0");
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static final void m2889c(String str, String str2, ArrayList arrayList, InterfaceC21233l continueWithStandardDialog, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(continueWithStandardDialog, "continueWithStandardDialog");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1908698201);
        if ((((c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(str2) ? 32 : 16) | (c25613qMo31819i.mo31797C(arrayList) ? 256 : 128) | (c25613qMo31819i.mo31797C(continueWithStandardDialog) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024)) & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(-1334126396);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C5804i(1);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C15457p.m19260b((InterfaceC21222a) objMo31795A, null, null, C1853i.m3073c(-45209293, true, new C7682g(str), c25613qMo31819i), C1853i.m3073c(903280436, true, new C7683h(str2), c25613qMo31819i), C1853i.m3073c(-1297480507, true, new C7684i(arrayList, continueWithStandardDialog), c25613qMo31819i), c25613qMo31819i, 224262, 6);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C7681f(str, str2, arrayList, continueWithStandardDialog, i10, 0);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final long m2890d(String str) {
        EnumC2037c enumC2037c;
        char cCharAt;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        int i10 = C2035a.f6615d;
        char cCharAt2 = str.charAt(0);
        int i11 = (cCharAt2 == '+' || cCharAt2 == '-') ? 1 : 0;
        boolean z10 = (i11 > 0) && C1708A.m2872c0(str, '-');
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
        EnumC2037c enumC2037c2 = null;
        long jM3378s = 0;
        boolean z11 = false;
        while (i12 < length) {
            if (str.charAt(i12) != 'T') {
                int i13 = i12;
                while (i13 < str.length() && (('0' <= (cCharAt = str.charAt(i13)) && cCharAt < ':') || C1708A.m2850G("+-.", cCharAt))) {
                    i13++;
                }
                String strSubstring = str.substring(i12, i13);
                C19981l.m26524f(strSubstring, "substring(...)");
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
                        enumC2037c = EnumC2037c.HOURS;
                    } else if (cCharAt3 == 'M') {
                        enumC2037c = EnumC2037c.MINUTES;
                    } else {
                        if (cCharAt3 != 'S') {
                            throw new IllegalArgumentException("Invalid duration ISO time unit: " + cCharAt3);
                        }
                        enumC2037c = EnumC2037c.SECONDS;
                    }
                } else {
                    if (cCharAt3 != 'D') {
                        throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + cCharAt3);
                    }
                    enumC2037c = EnumC2037c.DAYS;
                }
                if (enumC2037c2 != null && enumC2037c2.compareTo(enumC2037c) <= 0) {
                    throw new IllegalArgumentException("Unexpected order of duration components");
                }
                int iM2857N = C1708A.m2857N(strSubstring, '.', 0, 6);
                if (enumC2037c != EnumC2037c.SECONDS || iM2857N <= 0) {
                    jM3378s = C2035a.m3378s(jM3378s, m2908v(m2905s(strSubstring), enumC2037c));
                } else {
                    String strSubstring2 = strSubstring.substring(0, iM2857N);
                    C19981l.m26524f(strSubstring2, "substring(...)");
                    long jM3378s2 = C2035a.m3378s(jM3378s, m2908v(m2905s(strSubstring2), enumC2037c));
                    String strSubstring3 = strSubstring.substring(iM2857N);
                    C19981l.m26524f(strSubstring3, "substring(...)");
                    double d10 = Double.parseDouble(strSubstring3);
                    double dM2920f = C1715f.m2920f(d10, enumC2037c, EnumC2037c.NANOSECONDS);
                    if (Double.isNaN(dM2920f)) {
                        throw new IllegalArgumentException("Duration value cannot be NaN.");
                    }
                    long jM29135c = C22829a.m29135c(dM2920f);
                    jM3378s = C2035a.m3378s(jM3378s2, (-4611686018426999999L > jM29135c || jM29135c >= 4611686018427000000L) ? m2896j(C22829a.m29135c(C1715f.m2920f(d10, enumC2037c, EnumC2037c.MILLISECONDS))) : m2897k(jM29135c));
                }
                enumC2037c2 = enumC2037c;
                i12 = i14;
            } else {
                if (z11 || (i12 = i12 + 1) == length) {
                    throw new IllegalArgumentException();
                }
                z11 = true;
            }
        }
        return z10 ? C2035a.m3381v(jM3378s) : jM3378s;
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
    /* JADX INFO: renamed from: e */
    public static final Object m2891e(List list, InterfaceC3106X interfaceC3106X, AbstractC18775c abstractC18775c) throws Throwable {
        C3121g c3121g;
        List list2;
        C19964F c19964f;
        Iterator it;
        Throwable th2;
        InterfaceC21233l interfaceC21233l;
        if (abstractC18775c instanceof C3121g) {
            c3121g = (C3121g) abstractC18775c;
            int i10 = c3121g.f10106d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3121g.f10106d = i10 - Integer.MIN_VALUE;
            } else {
                c3121g = new C3121g(abstractC18775c);
            }
        } else {
            c3121g = new C3121g(abstractC18775c);
        }
        Object obj = c3121g.f10105c;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3121g.f10106d;
        if (i11 != 0) {
            if (i11 == 1) {
                list2 = (List) c3121g.f10103a;
                C8541r.m11034b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = c3121g.f10104b;
                c19964f = (C19964F) c3121g.f10103a;
                try {
                    C8541r.m11034b(obj);
                } catch (Throwable th3) {
                    T t9 = c19964f.f64587a;
                    if (t9 == 0) {
                        c19964f.f64587a = th3;
                    } else {
                        C3408a.m5302g((Throwable) t9, th3);
                    }
                }
            }
            while (it.hasNext()) {
                interfaceC21233l = (InterfaceC21233l) it.next();
                c3121g.f10103a = c19964f;
                c3121g.f10104b = it;
                c3121g.f10106d = 2;
                if (interfaceC21233l.invoke(c3121g) == obj2) {
                    return obj2;
                }
            }
            th2 = (Throwable) c19964f.f64587a;
            if (th2 == null) {
                return Unit.f64582a;
            }
            throw th2;
        }
        C8541r.m11034b(obj);
        ArrayList arrayList = new ArrayList();
        C3123h c3123h = new C3123h(list, arrayList, null);
        c3121g.f10103a = arrayList;
        c3121g.f10106d = 1;
        if (interfaceC3106X.mo4908a(c3123h, c3121g) == obj2) {
            return obj2;
        }
        list2 = arrayList;
        c19964f = new C19964F();
        it = list2.iterator();
        while (it.hasNext()) {
            interfaceC21233l = (InterfaceC21233l) it.next();
            c3121g.f10103a = c19964f;
            c3121g.f10104b = it;
            c3121g.f10106d = 2;
            if (interfaceC21233l.invoke(c3121g) == obj2) {
                return obj2;
            }
        }
        th2 = (Throwable) c19964f.f64587a;
        if (th2 == null) {
            return Unit.f64582a;
        }
        throw th2;
    }

    /* JADX INFO: renamed from: f */
    public static final C6544d m2892f(InterfaceC20458A interfaceC20458A) {
        InterfaceC20458A interfaceC20458AMo26992E = interfaceC20458A.mo26992E();
        return interfaceC20458AMo26992E != null ? interfaceC20458AMo26992E.mo26996N(interfaceC20458A, true) : new C6544d(0.0f, 0.0f, (int) (interfaceC20458A.mo26997a() >> 32), (int) (interfaceC20458A.mo26997a() & 4294967295L));
    }

    /* JADX INFO: renamed from: g */
    public static final C6544d m2893g(InterfaceC20458A interfaceC20458A, boolean z10) {
        InterfaceC20458A interfaceC20458AM2899m = m2899m(interfaceC20458A);
        float fMo26997a = (int) (interfaceC20458AM2899m.mo26997a() >> 32);
        float fMo26997a2 = (int) (interfaceC20458AM2899m.mo26997a() & 4294967295L);
        C6544d c6544dMo26996N = interfaceC20458AM2899m.mo26996N(interfaceC20458A, z10);
        float f10 = c6544dMo26996N.f22021a;
        if (z10) {
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            if (f10 > fMo26997a) {
                f10 = fMo26997a;
            }
        }
        float f11 = c6544dMo26996N.f22022b;
        if (z10) {
            if (f11 < 0.0f) {
                f11 = 0.0f;
            }
            if (f11 > fMo26997a2) {
                f11 = fMo26997a2;
            }
        }
        float f12 = c6544dMo26996N.f22023c;
        if (z10) {
            if (f12 < 0.0f) {
                f12 = 0.0f;
            }
            if (f12 <= fMo26997a) {
                fMo26997a = f12;
            }
            f12 = fMo26997a;
        }
        float f13 = c6544dMo26996N.f22024d;
        if (z10) {
            float f14 = f13 >= 0.0f ? f13 : 0.0f;
            if (f14 <= fMo26997a2) {
                fMo26997a2 = f14;
            }
            f13 = fMo26997a2;
        }
        if (f10 == f12 || f11 == f13) {
            return C6544d.f22020e;
        }
        long jMo27001p = interfaceC20458AM2899m.mo27001p((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L));
        long jMo27001p2 = interfaceC20458AM2899m.mo27001p((((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L));
        long jMo27001p3 = interfaceC20458AM2899m.mo27001p((((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L));
        long jMo27001p4 = interfaceC20458AM2899m.mo27001p((((long) Float.floatToRawIntBits(f13)) & 4294967295L) | (((long) Float.floatToRawIntBits(f10)) << 32));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jMo27001p >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jMo27001p2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jMo27001p4 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jMo27001p3 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jMo27001p & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jMo27001p2 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (jMo27001p4 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (jMo27001p3 & 4294967295L));
        return new C6544d(fMin, Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), fMax, Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    /* JADX INFO: renamed from: h */
    public static void m2894h(int i10) {
        if (2 > i10 || i10 >= 37) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "radix ", " was not in valid range ");
            sbM3981c.append(new C23535f(2, 36, 1));
            throw new IllegalArgumentException(sbM3981c.toString());
        }
    }

    /* JADX INFO: renamed from: i */
    public static final long m2895i(long j10) {
        long j11 = (j10 << 1) + 1;
        int i10 = C2035a.f6615d;
        int i11 = C2036b.f6617a;
        return j11;
    }

    /* JADX INFO: renamed from: j */
    public static final long m2896j(long j10) {
        return (-4611686018426L > j10 || j10 >= 4611686018427L) ? m2895i(C23539j.m29862j(j10, -4611686018427387903L, 4611686018427387903L)) : m2897k(j10 * ((long) 1000000));
    }

    /* JADX INFO: renamed from: k */
    public static final long m2897k(long j10) {
        long j11 = j10 << 1;
        int i10 = C2035a.f6615d;
        int i11 = C2036b.f6617a;
        return j11;
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m2898l(char c10, char c11, boolean z10) {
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

    /* JADX INFO: renamed from: m */
    public static final InterfaceC20458A m2899m(InterfaceC20458A interfaceC20458A) {
        InterfaceC20458A interfaceC20458A2;
        InterfaceC20458A interfaceC20458AMo26992E = interfaceC20458A.mo26992E();
        while (true) {
            InterfaceC20458A interfaceC20458A3 = interfaceC20458AMo26992E;
            interfaceC20458A2 = interfaceC20458A;
            interfaceC20458A = interfaceC20458A3;
            if (interfaceC20458A == null) {
                break;
            }
            interfaceC20458AMo26992E = interfaceC20458A.mo26992E();
        }
        AbstractC20995d0 abstractC20995d0 = interfaceC20458A2 instanceof AbstractC20995d0 ? (AbstractC20995d0) interfaceC20458A2 : null;
        if (abstractC20995d0 == null) {
            return interfaceC20458A2;
        }
        AbstractC20995d0 abstractC20995d1 = abstractC20995d0.f68386V;
        while (true) {
            AbstractC20995d0 abstractC20995d2 = abstractC20995d1;
            AbstractC20995d0 abstractC20995d3 = abstractC20995d0;
            abstractC20995d0 = abstractC20995d2;
            if (abstractC20995d0 == null) {
                return abstractC20995d3;
            }
            abstractC20995d1 = abstractC20995d0.f68386V;
        }
    }

    /* JADX INFO: renamed from: n */
    public static final String m2900n(InterfaceC20506Z interfaceC20506Z) {
        String string;
        Object objM27010a = C20464D.m27010a(interfaceC20506Z);
        if (objM27010a == null) {
            objM27010a = C1151k0.m1885h(interfaceC20506Z);
        }
        return (objM27010a == null || (string = objM27010a.toString()) == null) ? "null" : string;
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
    /* JADX INFO: renamed from: o */
    public static int m2901o(String str) {
        int i10;
        byte b10;
        if (str == null) {
            return -1;
        }
        String strM32069n = C25700A.m32069n(str);
        strM32069n.getClass();
        switch (strM32069n.hashCode()) {
            case -2123537834:
                i10 = 20;
                if (!strM32069n.equals(MimeTypes.AUDIO_E_AC3_JOC)) {
                    b10 = -1;
                } else {
                    b10 = 0;
                }
                break;
            case -1662384011:
                i10 = 20;
                if (!strM32069n.equals("video/mp2p")) {
                    b10 = -1;
                } else {
                    b10 = 1;
                }
                break;
            case -1662384007:
                i10 = 20;
                if (!strM32069n.equals("video/mp2t")) {
                    b10 = -1;
                } else {
                    b10 = 2;
                }
                break;
            case -1662095187:
                i10 = 20;
                if (!strM32069n.equals(MimeTypes.VIDEO_WEBM)) {
                    b10 = -1;
                } else {
                    b10 = 3;
                }
                break;
            case -1606874997:
                i10 = 20;
                if (!strM32069n.equals(MimeTypes.AUDIO_AMR_WB)) {
                    b10 = -1;
                } else {
                    b10 = 4;
                }
                break;
            case -1487656890:
                i10 = 20;
                if (!strM32069n.equals("image/avif")) {
                    b10 = -1;
                } else {
                    b10 = 5;
                }
                break;
            case -1487464693:
                i10 = 20;
                if (!strM32069n.equals("image/heic")) {
                    b10 = -1;
                } else {
                    b10 = 6;
                }
                break;
            case -1487464690:
                i10 = 20;
                if (!strM32069n.equals("image/heif")) {
                    b10 = -1;
                } else {
                    b10 = 7;
                }
                break;
            case -1487394660:
                i10 = 20;
                if (!strM32069n.equals("image/jpeg")) {
                    b10 = -1;
                } else {
                    b10 = 8;
                }
                break;
            case -1487018032:
                i10 = 20;
                if (!strM32069n.equals("image/webp")) {
                    b10 = -1;
                } else {
                    b10 = 9;
                }
                break;
            case -1248337486:
                i10 = 20;
                if (!strM32069n.equals(MimeTypes.APPLICATION_MP4)) {
                    b10 = -1;
                } else {
                    b10 = 10;
                }
                break;
            case -1079884372:
                i10 = 20;
                if (!strM32069n.equals("video/x-msvideo")) {
                    b10 = -1;
                } else {
                    b10 = 11;
                }
                break;
            case -1004728940:
                i10 = 20;
                if (!strM32069n.equals(MimeTypes.TEXT_VTT)) {
                    b10 = -1;
                } else {
                    b10 = 12;
                }
                break;
            case -879272239:
                i10 = 20;
                if (!strM32069n.equals("image/bmp")) {
                    b10 = -1;
                } else {
                    b10 = 13;
                }
                break;
            case -879258763:
                i10 = 20;
                if (!strM32069n.equals("image/png")) {
                    b10 = -1;
                } else {
                    b10 = 14;
                }
                break;
            case -387023398:
                i10 = 20;
                if (!strM32069n.equals("audio/x-matroska")) {
                    b10 = -1;
                } else {
                    b10 = 15;
                }
                break;
            case -43467528:
                i10 = 20;
                if (!strM32069n.equals(MimeTypes.APPLICATION_WEBM)) {
                    b10 = -1;
                } else {
                    b10 = 16;
                }
                break;
            case 13915911:
                i10 = 20;
                if (!strM32069n.equals("video/x-flv")) {
                    b10 = -1;
                } else {
                    b10 = 17;
                }
                break;
            case 187078296:
                i10 = 20;
                if (!strM32069n.equals(MimeTypes.AUDIO_AC3)) {
                    b10 = -1;
                } else {
                    b10 = 18;
                }
                break;
            case 187078297:
                i10 = 20;
                if (!strM32069n.equals(MimeTypes.AUDIO_AC4)) {
                    b10 = -1;
                } else {
                    b10 = 19;
                }
                break;
            case 187078669:
                i10 = 20;
                if (!strM32069n.equals("audio/amr")) {
                    b10 = -1;
                } else {
                    b10 = 20;
                }
                break;
            case 187090232:
                i10 = 20;
                if (!strM32069n.equals(MimeTypes.AUDIO_MP4)) {
                    b10 = -1;
                } else {
                    b10 = 21;
                }
                break;
            case 187091926:
                i10 = 20;
                if (!strM32069n.equals("audio/ogg")) {
                    b10 = -1;
                } else {
                    b10 = 22;
                }
                break;
            case 187099443:
                i10 = 20;
                if (!strM32069n.equals("audio/wav")) {
                    b10 = -1;
                } else {
                    b10 = 23;
                }
                break;
            case 1331848029:
                i10 = 20;
                if (!strM32069n.equals(MimeTypes.VIDEO_MP4)) {
                    b10 = -1;
                } else {
                    b10 = 24;
                }
                break;
            case 1503095341:
                i10 = 20;
                if (!strM32069n.equals(MimeTypes.AUDIO_AMR_NB)) {
                    b10 = -1;
                } else {
                    b10 = 25;
                }
                break;
            case 1504578661:
                i10 = 20;
                if (!strM32069n.equals(MimeTypes.AUDIO_E_AC3)) {
                    b10 = -1;
                } else {
                    b10 = 26;
                }
                break;
            case 1504619009:
                i10 = 20;
                if (!strM32069n.equals(MimeTypes.AUDIO_FLAC)) {
                    b10 = -1;
                } else {
                    b10 = 27;
                }
                break;
            case 1504824762:
                i10 = 20;
                if (!strM32069n.equals("audio/midi")) {
                    b10 = -1;
                } else {
                    b10 = 28;
                }
                break;
            case 1504831518:
                i10 = 20;
                if (!strM32069n.equals(MimeTypes.AUDIO_MPEG)) {
                    b10 = -1;
                } else {
                    b10 = 29;
                }
                break;
            case 1505118770:
                i10 = 20;
                if (!strM32069n.equals(MimeTypes.AUDIO_WEBM)) {
                    b10 = -1;
                } else {
                    b10 = 30;
                }
                break;
            case 2039520277:
                i10 = 20;
                if (!strM32069n.equals("video/x-matroska")) {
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

    /* JADX INFO: renamed from: p */
    public static int m2902p(Uri uri) {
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

    /* JADX INFO: renamed from: q */
    public static boolean m2903q(char c10) {
        return Character.isWhitespace(c10) || Character.isSpaceChar(c10);
    }

    /* JADX INFO: renamed from: r */
    public static final void m2904r(String str, String msg) {
        C19981l.m26525g(msg, "msg");
        String string = msg.toString();
        C19981l.m26525g(string, "<this>");
        C0911a.m1571c(3900, 3900);
        int length = string.length();
        int i10 = 0;
        ArrayList<String> arrayList = new ArrayList((length / 3900) + (length % 3900 == 0 ? 0 : 1));
        while (i10 >= 0 && i10 < length) {
            int i11 = i10 + 3900;
            CharSequence it = string.subSequence(i10, (i11 < 0 || i11 > length) ? length : i11);
            C19981l.m26525g(it, "it");
            arrayList.add(it.toString());
            i10 = i11;
        }
        for (String str2 : arrayList) {
        }
    }

    /* JADX INFO: renamed from: s */
    public static final long m2905s(String str) {
        char cCharAt;
        int length = str.length();
        int i10 = (length <= 0 || !C1708A.m2850G("+-", str.charAt(0))) ? 0 : 1;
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
        return (!C1732w.m2973E(str, "+", false) || length <= 1 || '0' > (cCharAt = str.charAt(1)) || cCharAt >= ':') ? Long.parseLong(str) : Long.parseLong(C1709B.m2882m0(1, str));
    }

    /* JADX INFO: renamed from: t */
    public static String m2906t(char c10) {
        String strValueOf = String.valueOf(c10);
        C19981l.m26523e(strValueOf, "null cannot be cast to non-null type java.lang.String");
        Locale locale = Locale.ROOT;
        String upperCase = strValueOf.toUpperCase(locale);
        C19981l.m26524f(upperCase, "toUpperCase(...)");
        if (upperCase.length() <= 1) {
            return String.valueOf(Character.toTitleCase(c10));
        }
        if (c10 == 329) {
            return upperCase;
        }
        char cCharAt = upperCase.charAt(0);
        String strSubstring = upperCase.substring(1);
        C19981l.m26524f(strSubstring, "substring(...)");
        String lowerCase = strSubstring.toLowerCase(locale);
        C19981l.m26524f(lowerCase, "toLowerCase(...)");
        return cCharAt + lowerCase;
    }

    /* JADX INFO: renamed from: u */
    public static final long m2907u(int i10, EnumC2037c unit) {
        C19981l.m26525g(unit, "unit");
        return unit.compareTo(EnumC2037c.SECONDS) <= 0 ? m2897k(C1715f.m2922h(i10, unit, EnumC2037c.NANOSECONDS)) : m2908v(i10, unit);
    }

    /* JADX INFO: renamed from: v */
    public static final long m2908v(long j10, EnumC2037c unit) {
        C19981l.m26525g(unit, "unit");
        EnumC2037c enumC2037c = EnumC2037c.NANOSECONDS;
        long jM2922h = C1715f.m2922h(4611686018426999999L, enumC2037c, unit);
        return ((-jM2922h) > j10 || j10 > jM2922h) ? m2895i(C23539j.m29862j(C1715f.m2921g(j10, unit, EnumC2037c.MILLISECONDS), -4611686018427387903L, 4611686018427387903L)) : m2897k(C1715f.m2922h(j10, unit, enumC2037c));
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f5561a) {
            case 3:
                return Boolean.valueOf(((InterfaceC17095X4) C17074U4.f55059b.get()).mo21374c());
            default:
                return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20910X());
        }
    }
}
