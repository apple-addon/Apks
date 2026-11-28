package p228Kf;

import android.os.Bundle;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17256t5;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17052R3;
import com.google.android.gms.internal.measurement.InterfaceC17059S3;
import com.google.android.gms.internal.measurement.InterfaceC17277w5;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;
import p048C4.C0558f;
import p112F3.C1255m;
import p228Kf.C3300f;
import p268Mf.C3721a;
import p279N5.C3847B;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p371Re.InterfaceC5193Q;
import p418U.C6509L;
import p423U4.C6611e;
import p438V0.C6966L;
import p438V0.InterfaceC6991f0;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p880t7.C23298h;
import p880t7.C23299i;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Kf.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3300f implements InterfaceC5193Q, InterfaceC17052R3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11106a;

    public /* synthetic */ C3300f(int i10) {
        this.f11106a = i10;
    }

    /* JADX INFO: renamed from: d */
    public static final void m5178d(final C23299i c23299i, final C6611e pagingItems, final C6509L c6509l, final int i10, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        int i13;
        C19981l.m26525g(pagingItems, "pagingItems");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1730700411);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(c23299i) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= (i11 & 64) == 0 ? c25613qMo31819i.mo31809O(pagingItems) : c25613qMo31819i.mo31797C(pagingItems) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c6509l) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 = i10;
            i12 |= c25613qMo31819i.mo31815e(i13) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            i13 = i10;
        }
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            int i14 = -((InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h)).mo6324x0(c23299i.f77901b);
            c25613qMo31819i.mo31810P(1157581125);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1091f(new C3847B(c6509l, 15));
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(c23299i.f77903d, c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1095j2 = C0558f.m1095j(c23299i.f77904e, c25613qMo31819i);
            Object[] objArr = {c23299i.f77900a, Boolean.valueOf(c23299i.f77902c), Integer.valueOf(i13), Integer.valueOf(i14)};
            c25613qMo31819i.mo31810P(1157594397);
            boolean zMo31815e = ((i12 & 14) == 4) | ((i12 & 112) == 32 || ((i12 & 64) != 0 && c25613qMo31819i.mo31797C(pagingItems))) | ((i12 & 7168) == 2048) | c25613qMo31819i.mo31815e(i14) | ((i12 & 896) == 256) | c25613qMo31819i.mo31809O(interfaceC25623t0M1095j) | c25613qMo31819i.mo31809O(interfaceC25623t0M1095j2);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31815e || objMo31795A2 == c26305a) {
                C23298h c23298h = new C23298h(c23299i, pagingItems, i10, interfaceC25516D1, i14, c6509l, interfaceC25623t0M1095j, interfaceC25623t0M1095j2, null);
                c25613qMo31819i.mo31830t(c23298h);
                objMo31795A2 = c23298h;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31755h(objArr, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: t7.f
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    C23299i c23299i2 = c23299i;
                    C6509L c6509l2 = c6509l;
                    int i15 = i10;
                    C3300f.m5178d(c23299i2, pagingItems, c6509l2, i15, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC4280i m5179f(InterfaceC4280i interfaceC4280i, InterfaceC6991f0 interfaceC6991f0) {
        return C6966L.m9338c(interfaceC4280i, 0.0f, 0.0f, 0.0f, 0.0f, interfaceC6991f0, true, 518143);
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC4280i m5180g(InterfaceC4280i interfaceC4280i) {
        return C6966L.m9338c(interfaceC4280i, 0.0f, 0.0f, 0.0f, 0.0f, null, true, 520191);
    }

    /* JADX INFO: renamed from: h */
    public static long m5181h(double d10) {
        C1255m.m2199m("not a normal value", m5182i(d10));
        int exponent = Math.getExponent(d10);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d10) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m5182i(double d10) {
        return Math.getExponent(d10) <= 1023;
    }

    /* JADX INFO: renamed from: j */
    public static final Object m5183j(Object obj) throws NoSuchFieldException {
        if (obj != null) {
            for (Annotation annotation : obj.getClass().getAnnotations()) {
                if (annotation instanceof InterfaceC20884b) {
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

    /* JADX INFO: renamed from: k */
    public static final int m5184k(float f10, float[] fArr, int i10) {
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

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f11106a) {
            case 3:
                return Boolean.valueOf(((InterfaceC17277w5) C17256t5.f55332b.get()).mo21734c());
            default:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20943p());
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17052R3
    /* JADX INFO: renamed from: b */
    public boolean mo5185b(Class cls) {
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17052R3
    /* JADX INFO: renamed from: c */
    public InterfaceC17059S3 mo5186c(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    /* JADX INFO: renamed from: e */
    public C3721a m5187e(Bundle bundle) {
        int i10 = bundle.getInt("error");
        if (i10 == 0) {
            return null;
        }
        bundle.getBoolean("is.error.remediable");
        return new C3721a(i10, null);
    }
}
