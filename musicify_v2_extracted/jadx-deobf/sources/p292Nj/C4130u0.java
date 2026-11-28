package p292Nj;

import android.content.Context;
import com.apple.android.music.library3.C12960X0;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17207m5;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17235q5;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p110F1.C1235a;
import p234L0.C3408a;
import p295O1.C4291e;
import p295O1.C4301o;
import p316P1.C4574b;
import p316P1.InterfaceC4573a;
import p371Re.InterfaceC5193Q;
import p377S.AbstractC5527F;
import p377S.C5567X0;
import p377S.InterfaceC5565W0;
import p397T.C6218a;
import p625ei.InterfaceC18310e;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p877t4.C23280o;
import p985z1.C25664W;
import p987z3.C25700A;

/* JADX INFO: renamed from: Nj.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4130u0 implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13837a;

    public /* synthetic */ C4130u0(int i10) {
        this.f13837a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final C4291e m6258b(Context context) {
        float f10 = context.getResources().getConfiguration().fontScale;
        float f11 = context.getResources().getDisplayMetrics().density;
        InterfaceC4573a interfaceC4573aM6882a = C4574b.m6882a(f10);
        if (interfaceC4573aM6882a == null) {
            interfaceC4573aM6882a = new C4301o(f10);
        }
        return new C4291e(f11, f10, interfaceC4573aM6882a);
    }

    /* JADX INFO: renamed from: c */
    public static C4128t0 m6259c() {
        return new C4128t0(null);
    }

    /* JADX INFO: renamed from: d */
    public static final long m6260d(int i10, int i11) {
        if (i10 < 0 || i11 < 0) {
            C1235a.m2146a("start and end cannot be negative. [start: " + i10 + ", end: " + i11 + ']');
        }
        long j10 = (((long) i11) & 4294967295L) | (((long) i10) << 32);
        int i12 = C25664W.f88246c;
        return j10;
    }

    /* JADX INFO: renamed from: e */
    public static final void m6261e(InterfaceC18310e interfaceC18310e, CancellationException cancellationException) {
        InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) interfaceC18310e.get(InterfaceC4124r0.a.f13827a);
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(cancellationException);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m6262f(InterfaceC4124r0 interfaceC4124r0, String str) {
        interfaceC4124r0.mo6132a(C3408a.m5298c(str, null));
    }

    /* JADX INFO: renamed from: g */
    public static final Object m6263g(InterfaceC4124r0 interfaceC4124r0, AbstractC18775c abstractC18775c) {
        interfaceC4124r0.mo6132a(null);
        Object objMo6130L = interfaceC4124r0.mo6130L(abstractC18775c);
        return objMo6130L == EnumC18475a.COROUTINE_SUSPENDED ? objMo6130L : Unit.f64582a;
    }

    /* JADX INFO: renamed from: h */
    public static final long m6264h(int i10, long j10) {
        int i11 = C25664W.f88246c;
        int i12 = (int) (j10 >> 32);
        int i13 = i12 < 0 ? 0 : i12;
        if (i13 > i10) {
            i13 = i10;
        }
        int i14 = (int) (4294967295L & j10);
        int i15 = i14 >= 0 ? i14 : 0;
        if (i15 <= i10) {
            i10 = i15;
        }
        return (i13 == i12 && i10 == i14) ? j10 : m6260d(i13, i10);
    }

    /* JADX INFO: renamed from: i */
    public static final void m6265i(InterfaceC18310e interfaceC18310e) {
        InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) interfaceC18310e.get(InterfaceC4124r0.a.f13827a);
        if (interfaceC4124r0 != null && !interfaceC4124r0.isActive()) {
            throw interfaceC4124r0.mo6134i();
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m6266j(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        boolean z10 = false;
        String str = null;
        while (it.hasNext()) {
            String str2 = ((C23280o) it.next()).f77796a.f77768g.f88847o;
            if (C25700A.m32068m(str2)) {
                return MimeTypes.VIDEO_MP4;
            }
            if (C25700A.m32064i(str2)) {
                z10 = true;
            } else if (C25700A.m32066k(str2)) {
                if (Objects.equals(str2, "image/heic")) {
                    str = "image/heif";
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        if (z10) {
            return MimeTypes.AUDIO_MP4;
        }
        return str != null ? str : MimeTypes.APPLICATION_MP4;
    }

    /* JADX INFO: renamed from: k */
    public static final InterfaceC4124r0 m6267k(InterfaceC18310e interfaceC18310e) {
        InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) interfaceC18310e.get(InterfaceC4124r0.a.f13827a);
        if (interfaceC4124r0 != null) {
            return interfaceC4124r0;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + interfaceC18310e).toString());
    }

    /* JADX INFO: renamed from: l */
    public static InterfaceC4090a0 m6268l(InterfaceC4124r0 interfaceC4124r0, AbstractC4134w0 abstractC4134w0) {
        return interfaceC4124r0 instanceof C4136x0 ? ((C4136x0) interfaceC4124r0).m6290k0(true, abstractC4134w0) : interfaceC4124r0.mo6131S(abstractC4134w0.mo6140i(), true, new C4132v0(1, abstractC4134w0, AbstractC4134w0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m6269m(InterfaceC18310e interfaceC18310e) {
        InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) interfaceC18310e.get(InterfaceC4124r0.a.f13827a);
        if (interfaceC4124r0 != null) {
            return interfaceC4124r0.isActive();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX INFO: renamed from: n */
    public static final InterfaceC20510b0 m6270n(InterfaceC5565W0 interfaceC5565W0, int i10, int i11, int i12, int i13, int i14, InterfaceC20514d0 interfaceC20514d0, List list, AbstractC20556y0[] abstractC20556y0Arr, int i15, int i16, int[] iArr, int i17) {
        boolean z10;
        int i18;
        int i19;
        float f10;
        boolean z11;
        int iMax;
        int i20;
        int i21;
        int i22;
        int i23;
        List list2 = list;
        long j10 = i14;
        int i24 = i16 - i15;
        int[] iArr2 = new int[i24];
        int i25 = i15;
        int iMax2 = 0;
        int i26 = 0;
        boolean z12 = false;
        int i27 = 0;
        int iMin = 0;
        float f11 = 0.0f;
        while (true) {
            z10 = true;
            if (i25 >= i16) {
                break;
            }
            InterfaceC20506Z interfaceC20506Z = (InterfaceC20506Z) list2.get(i25);
            long j11 = j10;
            C5567X0 c5567x0M16703d = C12960X0.m16703d(interfaceC20506Z);
            float fM16704e = C12960X0.m16704e(c5567x0M16703d);
            if (z12) {
                z12 = true;
            } else {
                AbstractC5527F abstractC5527F = c5567x0M16703d != null ? c5567x0M16703d.f18944c : null;
                if (abstractC5527F != null ? abstractC5527F instanceof AbstractC5527F.a : false) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            if (fM16704e > 0.0f) {
                f11 += fM16704e;
                i26++;
                i21 = i25;
            } else {
                int i28 = i12 - i27;
                AbstractC20556y0 abstractC20556y0Mo27057z = abstractC20556y0Arr[i25];
                if (abstractC20556y0Mo27057z == null) {
                    if (i12 == Integer.MAX_VALUE) {
                        i21 = i25;
                        i22 = i26;
                        i23 = Log.LOG_LEVEL_OFF;
                    } else {
                        i21 = i25;
                        i22 = i26;
                        i23 = i28 < 0 ? 0 : i28;
                    }
                    abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(interfaceC5565W0.mo8165c(0, i23, i13, false));
                } else {
                    i21 = i25;
                    i22 = i26;
                }
                int iMo8166d = interfaceC5565W0.mo8166d(abstractC20556y0Mo27057z);
                int iMo8163a = interfaceC5565W0.mo8163a(abstractC20556y0Mo27057z);
                iArr2[i21 - i15] = iMo8166d;
                int i29 = i28 - iMo8166d;
                if (i29 < 0) {
                    i29 = 0;
                }
                iMin = Math.min(i14, i29);
                i27 += iMo8166d + iMin;
                iMax2 = Math.max(iMax2, iMo8163a);
                abstractC20556y0Arr[i21] = abstractC20556y0Mo27057z;
                i26 = i22;
            }
            i25 = i21 + 1;
            j10 = j11;
        }
        long j12 = j10;
        int i30 = i26;
        if (i30 == 0) {
            i27 -= iMin;
            i18 = 0;
        } else {
            long j13 = ((long) (i30 - 1)) * j12;
            long jRound = ((long) ((i12 != Integer.MAX_VALUE ? i12 : i10) - i27)) - j13;
            if (jRound < 0) {
                jRound = 0;
            }
            float f12 = jRound / f11;
            int i31 = i15;
            while (i31 < i16) {
                jRound -= (long) Math.round(C12960X0.m16704e(C12960X0.m16703d((InterfaceC20506Z) list2.get(i31))) * f12);
                i31++;
                j13 = j13;
            }
            long j14 = j13;
            int i32 = i15;
            int i33 = 0;
            while (i32 < i16) {
                if (abstractC20556y0Arr[i32] == null) {
                    InterfaceC20506Z interfaceC20506Z2 = (InterfaceC20506Z) list2.get(i32);
                    C5567X0 c5567x0M16703d2 = C12960X0.m16703d(interfaceC20506Z2);
                    float fM16704e2 = C12960X0.m16704e(c5567x0M16703d2);
                    if (!(fM16704e2 > 0.0f ? z10 : false)) {
                        C6218a.m8501b("All weights <= 0 should have placeables");
                    }
                    i19 = i32;
                    int iSignum = Long.signum(jRound);
                    f10 = f12;
                    jRound -= (long) iSignum;
                    int iMax3 = Math.max(0, Math.round(f10 * fM16704e2) + iSignum);
                    z11 = z10;
                    AbstractC20556y0 abstractC20556y0Mo27057z2 = interfaceC20506Z2.mo27057z(interfaceC5565W0.mo8165c((!(c5567x0M16703d2 != null ? c5567x0M16703d2.f18943b : z10) || iMax3 == Integer.MAX_VALUE) ? 0 : iMax3, iMax3, i13, z11));
                    int iMo8166d2 = interfaceC5565W0.mo8166d(abstractC20556y0Mo27057z2);
                    int iMo8163a2 = interfaceC5565W0.mo8163a(abstractC20556y0Mo27057z2);
                    iArr2[i19 - i15] = iMo8166d2;
                    i33 += iMo8166d2;
                    int iMax4 = Math.max(iMax2, iMo8163a2);
                    abstractC20556y0Arr[i19] = abstractC20556y0Mo27057z2;
                    iMax2 = iMax4;
                } else {
                    i19 = i32;
                    f10 = f12;
                    z11 = z10;
                }
                list2 = list;
                z10 = z11;
                i32 = i19 + 1;
                f12 = f10;
            }
            i18 = (int) (((long) i33) + j14);
            int i34 = i12 - i27;
            if (i18 < 0) {
                i18 = 0;
            }
            if (i18 > i34) {
                i18 = i34;
            }
        }
        if (z12) {
            int iMax5 = 0;
            iMax = 0;
            for (int i35 = i15; i35 < i16; i35++) {
                AbstractC20556y0 abstractC20556y0 = abstractC20556y0Arr[i35];
                C19981l.m26522d(abstractC20556y0);
                Object objMo27064d = abstractC20556y0.mo27064d();
                C5567X0 c5567x0 = objMo27064d instanceof C5567X0 ? (C5567X0) objMo27064d : null;
                AbstractC5527F abstractC5527F2 = c5567x0 != null ? c5567x0.f18944c : null;
                Integer numMo8131b = abstractC5527F2 != null ? abstractC5527F2.mo8131b(abstractC20556y0) : null;
                if (numMo8131b != null) {
                    int iIntValue = numMo8131b.intValue();
                    int iMo8163a3 = interfaceC5565W0.mo8163a(abstractC20556y0);
                    iMax5 = Math.max(iMax5, iIntValue != Integer.MIN_VALUE ? numMo8131b.intValue() : 0);
                    if (iIntValue == Integer.MIN_VALUE) {
                        iIntValue = iMo8163a3;
                    }
                    iMax = Math.max(iMax, iMo8163a3 - iIntValue);
                }
            }
            i20 = iMax5;
        } else {
            iMax = 0;
            i20 = 0;
        }
        int i36 = i27 + i18;
        int iMax6 = Math.max(i36 < 0 ? 0 : i36, i10);
        int iMax7 = Math.max(iMax2, Math.max(i11, iMax + i20));
        int[] iArr3 = new int[i24];
        interfaceC5565W0.mo8164b(iMax6, iArr2, iArr3, interfaceC20514d0);
        return interfaceC5565W0.mo8167e(abstractC20556y0Arr, interfaceC20514d0, i20, iArr3, iMax6, iMax7, iArr, i17, i15, i16);
    }

    /* JADX INFO: renamed from: o */
    public static final String m6271o(long j10, CharSequence charSequence) {
        return charSequence.subSequence(C25664W.m31991g(j10), C25664W.m31990f(j10)).toString();
    }

    /* JADX INFO: renamed from: p */
    public static final Pair m6272p(Object obj, Object obj2) {
        return new Pair(obj, obj2);
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f13837a) {
            case 3:
                return Boolean.valueOf(((InterfaceC17235q5) C17207m5.f55268b.get()).mo21629a());
            default:
                return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20911Y());
        }
    }
}
