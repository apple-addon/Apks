package Kf;

import N5.B;
import Re.Q;
import U.L;
import V0.f0;
import android.os.Bundle;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import com.google.android.gms.internal.measurement.C4697t5;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.InterfaceC4718w5;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.R3;
import com.google.android.gms.internal.measurement.S3;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.NoSuchElementException;
import kotlin.Unit;
import p312p1.C5675o0;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Q, R3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10981a;

    public /* synthetic */ f(int i10) {
        this.f10981a = i10;
    }

    public static final void d(final p397t7.i iVar, final U4.e pagingItems, final L l, final int i10, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        int i13;
        kotlin.jvm.internal.l.g(pagingItems, "pagingItems");
        C6994q c6994qI = interfaceC6988n.i(-1730700411);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= (i11 & 64) == 0 ? c6994qI.O(pagingItems) : c6994qI.C(pagingItems) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(l) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 = i10;
            i12 |= c6994qI.e(i13) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            i13 = i10;
        }
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            int i14 = -((O1.c) c6994qI.y(C5675o0.f67966h)).x0(iVar.f76156b);
            c6994qI.P(1157581125);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.f(new B(l, 15));
                c6994qI.t(objA);
            }
            D1 d10 = (D1) objA;
            c6994qI.Y(false);
            InterfaceC7000t0 interfaceC7000t0J = C4.f.j(iVar.f76158d, c6994qI);
            InterfaceC7000t0 interfaceC7000t0J2 = C4.f.j(iVar.f76159e, c6994qI);
            Object[] objArr = {iVar.f76155a, Boolean.valueOf(iVar.f76157c), Integer.valueOf(i13), Integer.valueOf(i14)};
            c6994qI.P(1157594397);
            boolean zE = ((i12 & 14) == 4) | ((i12 & 112) == 32 || ((i12 & 64) != 0 && c6994qI.C(pagingItems))) | ((i12 & 7168) == 2048) | c6994qI.e(i14) | ((i12 & 896) == 256) | c6994qI.O(interfaceC7000t0J) | c6994qI.O(interfaceC7000t0J2);
            Object objA2 = c6994qI.A();
            if (zE || objA2 == c0912a) {
                p397t7.h hVar = new p397t7.h(iVar, pagingItems, i10, d10, i14, l, interfaceC7000t0J, interfaceC7000t0J2, null);
                c6994qI.t(hVar);
                objA2 = hVar;
            }
            c6994qI.Y(false);
            V.h(objArr, (p308oi.p) objA2, c6994qI);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: t7.f
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    i iVar2 = iVar;
                    L l10 = l;
                    int i15 = i10;
                    Kf.f.d(iVar2, pagingItems, l10, i15, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final O0.i f(O0.i iVar, f0 f0Var) {
        return V0.L.c(iVar, 0.0f, 0.0f, 0.0f, 0.0f, f0Var, true, 518143);
    }

    public static final O0.i g(O0.i iVar) {
        return V0.L.c(iVar, 0.0f, 0.0f, 0.0f, 0.0f, null, true, 520191);
    }

    public static long h(double d10) {
        F3.m.m("not a normal value", i(d10));
        int exponent = Math.getExponent(d10);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d10) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    public static boolean i(double d10) {
        return Math.getExponent(d10) <= 1023;
    }

    public static final Object j(Object obj) throws NoSuchFieldException {
        if (obj != null) {
            for (Annotation annotation : obj.getClass().getAnnotations()) {
                if (annotation instanceof p287ni.b) {
                    for (Field field : obj.getClass().getDeclaredFields()) {
                        if (field.getType().isPrimitive()) {
                            Field declaredField = obj.getClass().getDeclaredField(field.getName());
                            declaredField.setAccessible(true);
                            return declaredField.get(obj);
                        }
                    }
                    throw new NoSuchElementException("Array contains no element matching the predicate.");
                }
            }
        }
        return obj;
    }

    public static final int k(float f10, float[] fArr, int i10) {
        float f11 = f10 >= 0.0f ? f10 : 0.0f;
        if (f11 > 1.0f) {
            f11 = 1.0f;
        }
        if (Math.abs(f11 - f10) > 1.05E-6f) {
            f11 = Float.NaN;
        }
        fArr[i10] = f11;
        return !Float.isNaN(f11) ? 1 : 0;
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f10981a) {
            case 3:
                return Boolean.valueOf(((InterfaceC4718w5) C4697t5.f53887b.get()).c());
            default:
                return Integer.valueOf((int) ((L4) I4.f53457b.get()).p());
        }
    }

    @Override // com.google.android.gms.internal.measurement.R3
    public boolean b(Class cls) {
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.R3
    public S3 c(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    public Mf.a e(Bundle bundle) {
        int i10 = bundle.getInt("error");
        if (i10 == 0) {
            return null;
        }
        bundle.getBoolean("is.error.remediable");
        return new Mf.a(i10, null);
    }
}
