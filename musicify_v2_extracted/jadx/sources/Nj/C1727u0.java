package Nj;

import android.content.Context;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C4649m5;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.InterfaceC4677q5;
import com.google.android.gms.internal.measurement.L4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;

/* JADX INFO: renamed from: Nj.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1727u0 implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13663a;

    public /* synthetic */ C1727u0(int i10) {
        this.f13663a = i10;
    }

    public static final O1.e b(Context context) {
        float f10 = context.getResources().getConfiguration().fontScale;
        float f11 = context.getResources().getDisplayMetrics().density;
        P1.a aVarA = P1.b.a(f10);
        if (aVarA == null) {
            aVarA = new O1.o(f10);
        }
        return new O1.e(f11, f10, aVarA);
    }

    public static C1725t0 c() {
        return new C1725t0(null);
    }

    public static final long d(int i10, int i11) {
        if (i10 < 0 || i11 < 0) {
            F1.a.a("start and end cannot be negative. [start: " + i10 + ", end: " + i11 + ']');
        }
        long j10 = (((long) i11) & 4294967295L) | (((long) i10) << 32);
        int i12 = p507z1.W.f86328c;
        return j10;
    }

    public static final void e(p108ei.e eVar, CancellationException cancellationException) {
        InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) eVar.get(InterfaceC1721r0.a.f13653a);
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(cancellationException);
        }
    }

    public static void f(InterfaceC1721r0 interfaceC1721r0, String str) {
        interfaceC1721r0.a(L0.a.c(str, null));
    }

    public static final Object g(InterfaceC1721r0 interfaceC1721r0, p150gi.c cVar) {
        interfaceC1721r0.a(null);
        Object objL = interfaceC1721r0.L(cVar);
        return objL == p129fi.a.COROUTINE_SUSPENDED ? objL : Unit.f62964a;
    }

    public static final long h(int i10, long j10) {
        int i11 = p507z1.W.f86328c;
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
        return (i13 == i12 && i10 == i14) ? j10 : d(i13, i10);
    }

    public static final void i(p108ei.e eVar) {
        InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) eVar.get(InterfaceC1721r0.a.f13653a);
        if (interfaceC1721r0 != null && !interfaceC1721r0.isActive()) {
            throw interfaceC1721r0.i();
        }
    }

    public static String j(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        boolean z10 = false;
        String str = null;
        while (it.hasNext()) {
            String str2 = ((p394t4.o) it.next()).f76052a.f76026g.f86915o;
            if (p509z3.A.m(str2)) {
                return MimeTypes.VIDEO_MP4;
            }
            if (p509z3.A.i(str2)) {
                z10 = true;
            } else if (p509z3.A.k(str2)) {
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

    public static final InterfaceC1721r0 k(p108ei.e eVar) {
        InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) eVar.get(InterfaceC1721r0.a.f13653a);
        if (interfaceC1721r0 != null) {
            return interfaceC1721r0;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + eVar).toString());
    }

    public static InterfaceC1688a0 l(InterfaceC1721r0 interfaceC1721r0, AbstractC1731w0 abstractC1731w0) {
        return interfaceC1721r0 instanceof C1733x0 ? ((C1733x0) interfaceC1721r0).k0(true, abstractC1731w0) : interfaceC1721r0.S(abstractC1731w0.i(), true, new C1729v0(1, abstractC1731w0, AbstractC1731w0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }

    public static final boolean m(p108ei.e eVar) {
        InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) eVar.get(InterfaceC1721r0.a.f13653a);
        if (interfaceC1721r0 != null) {
            return interfaceC1721r0.isActive();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    public static final InterfaceC5436b0 n(S.W0 w10, int i10, int i11, int i12, int i13, int i14, InterfaceC5440d0 interfaceC5440d0, List list, p252m1.y0[] y0VarArr, int i15, int i16, int[] iArr, int i17) {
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
            p252m1.Z z13 = (p252m1.Z) list2.get(i25);
            long j11 = j10;
            S.X0 x0D = com.apple.android.music.library3.X0.d(z13);
            float fE = com.apple.android.music.library3.X0.e(x0D);
            if (z12) {
                z12 = true;
            } else {
                S.F f12 = x0D != null ? x0D.f18703c : null;
                if (f12 != null ? f12 instanceof S.F.a : false) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            if (fE > 0.0f) {
                f11 += fE;
                i26++;
                i21 = i25;
            } else {
                int i28 = i12 - i27;
                p252m1.y0 y0VarZ = y0VarArr[i25];
                if (y0VarZ == null) {
                    if (i12 == Integer.MAX_VALUE) {
                        i21 = i25;
                        i22 = i26;
                        i23 = Log.LOG_LEVEL_OFF;
                    } else {
                        i21 = i25;
                        i22 = i26;
                        i23 = i28 < 0 ? 0 : i28;
                    }
                    y0VarZ = z13.z(w10.c(0, i23, i13, false));
                } else {
                    i21 = i25;
                    i22 = i26;
                }
                int iD = w10.d(y0VarZ);
                int iA = w10.a(y0VarZ);
                iArr2[i21 - i15] = iD;
                int i29 = i28 - iD;
                if (i29 < 0) {
                    i29 = 0;
                }
                iMin = Math.min(i14, i29);
                i27 += iD + iMin;
                iMax2 = Math.max(iMax2, iA);
                y0VarArr[i21] = y0VarZ;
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
            float f13 = jRound / f11;
            int i31 = i15;
            while (i31 < i16) {
                jRound -= (long) Math.round(com.apple.android.music.library3.X0.e(com.apple.android.music.library3.X0.d((p252m1.Z) list2.get(i31))) * f13);
                i31++;
                j13 = j13;
            }
            long j14 = j13;
            int i32 = i15;
            int i33 = 0;
            while (i32 < i16) {
                if (y0VarArr[i32] == null) {
                    p252m1.Z z14 = (p252m1.Z) list2.get(i32);
                    S.X0 x0D2 = com.apple.android.music.library3.X0.d(z14);
                    float fE2 = com.apple.android.music.library3.X0.e(x0D2);
                    if (!(fE2 > 0.0f ? z10 : false)) {
                        T.a.b("All weights <= 0 should have placeables");
                    }
                    i19 = i32;
                    int iSignum = Long.signum(jRound);
                    f10 = f13;
                    jRound -= (long) iSignum;
                    int iMax3 = Math.max(0, Math.round(f10 * fE2) + iSignum);
                    z11 = z10;
                    p252m1.y0 y0VarZ2 = z14.z(w10.c((!(x0D2 != null ? x0D2.f18702b : z10) || iMax3 == Integer.MAX_VALUE) ? 0 : iMax3, iMax3, i13, z11));
                    int iD2 = w10.d(y0VarZ2);
                    int iA2 = w10.a(y0VarZ2);
                    iArr2[i19 - i15] = iD2;
                    i33 += iD2;
                    int iMax4 = Math.max(iMax2, iA2);
                    y0VarArr[i19] = y0VarZ2;
                    iMax2 = iMax4;
                } else {
                    i19 = i32;
                    f10 = f13;
                    z11 = z10;
                }
                list2 = list;
                z10 = z11;
                i32 = i19 + 1;
                f13 = f10;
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
                p252m1.y0 y0Var = y0VarArr[i35];
                kotlin.jvm.internal.l.d(y0Var);
                Object objD = y0Var.d();
                S.X0 x10 = objD instanceof S.X0 ? (S.X0) objD : null;
                S.F f14 = x10 != null ? x10.f18703c : null;
                Integer numB = f14 != null ? f14.b(y0Var) : null;
                if (numB != null) {
                    int iIntValue = numB.intValue();
                    int iA3 = w10.a(y0Var);
                    iMax5 = Math.max(iMax5, iIntValue != Integer.MIN_VALUE ? numB.intValue() : 0);
                    if (iIntValue == Integer.MIN_VALUE) {
                        iIntValue = iA3;
                    }
                    iMax = Math.max(iMax, iA3 - iIntValue);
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
        w10.b(iMax6, iArr2, iArr3, interfaceC5440d0);
        return w10.e(y0VarArr, interfaceC5440d0, i20, iArr3, iMax6, iMax7, iArr, i17, i15, i16);
    }

    public static final String o(long j10, CharSequence charSequence) {
        return charSequence.subSequence(p507z1.W.g(j10), p507z1.W.f(j10)).toString();
    }

    public static final Pair p(Object obj, Object obj2) {
        return new Pair(obj, obj2);
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f13663a) {
            case 3:
                return Boolean.valueOf(((InterfaceC4677q5) C4649m5.f53824b.get()).a());
            default:
                return Long.valueOf(((L4) I4.f53457b.get()).Y());
        }
    }
}
