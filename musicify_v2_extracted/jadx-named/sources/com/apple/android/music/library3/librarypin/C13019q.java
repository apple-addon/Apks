package com.apple.android.music.library3.librarypin;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.library3.C12957W;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17033O4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17053R4;
import java.math.BigInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.C19981l;
import p047C3.C0496J;
import p089E1.C0951K;
import p127Fi.C1443i;
import p128Fj.C1461j;
import p128Fj.C1467p;
import p128Fj.C1471t;
import p170I.C2103d1;
import p195J3.C2519q;
import p295O1.C4297k;
import p298O4.C4360Q;
import p298O4.C4390w;
import p371Re.InterfaceC5193Q;
import p419U0.C6544d;
import p455Vh.C7220a;
import p757m1.InterfaceC20468F;
import p757m1.InterfaceC20547u;
import p803oi.InterfaceC21237p;
import p808p1.C21402M0;
import p808p1.C21471o0;
import p808p1.InterfaceC21475p1;
import p837qi.C22829a;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.library3.librarypin.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C13019q implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45957a;

    public /* synthetic */ C13019q(int i10) {
        this.f45957a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final int m16754b(long j10) {
        int i10 = Math.abs(Float.intBitsToFloat((int) (j10 >> 32))) >= 0.5f ? 1 : 0;
        return Math.abs(Float.intBitsToFloat((int) (j10 & 4294967295L))) >= 0.5f ? i10 | 2 : i10;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004c A[PHI: r14
      0x004c: PHI (r14v5 float) = (r14v4 float), (r14v6 float) binds: [B:16:0x0059, B:13:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0073 A[PHI: r10
      0x0073: PHI (r10v9 float) = (r10v3 float), (r10v10 float) binds: [B:24:0x0080, B:21:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: c */
    public static final long m16755c(long j10, int[] iArr, int i10, int i11) {
        float f10;
        float fIntBitsToFloat;
        float f11;
        float fIntBitsToFloat2;
        float fIntBitsToFloat3 = Math.abs(iArr[0]) == 0 ? 0.0f : Float.intBitsToFloat((int) (j10 >> 32)) - (i10 * (-1.0f));
        float fIntBitsToFloat4 = Math.abs(iArr[1]) == 0 ? 0.0f : Float.intBitsToFloat((int) (j10 & 4294967295L)) - (i11 * (-1.0f));
        int i12 = (int) (j10 >> 32);
        if (Float.intBitsToFloat(i12) >= 0.0f) {
            f10 = (iArr[0] * (-1.0f)) + fIntBitsToFloat3;
            fIntBitsToFloat = Float.intBitsToFloat(i12);
            if (f10 > fIntBitsToFloat) {
                f10 = fIntBitsToFloat;
            }
        } else {
            f10 = (iArr[0] * (-1.0f)) + fIntBitsToFloat3;
            fIntBitsToFloat = Float.intBitsToFloat(i12);
            if (f10 < fIntBitsToFloat) {
                f10 = fIntBitsToFloat;
            }
        }
        int i13 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i13) >= 0.0f) {
            f11 = (iArr[1] * (-1.0f)) + fIntBitsToFloat4;
            fIntBitsToFloat2 = Float.intBitsToFloat(i13);
            if (f11 > fIntBitsToFloat2) {
                f11 = fIntBitsToFloat2;
            }
        } else {
            f11 = (iArr[1] * (-1.0f)) + fIntBitsToFloat4;
            fIntBitsToFloat2 = Float.intBitsToFloat(i13);
            if (f11 < fIntBitsToFloat2) {
                f11 = fIntBitsToFloat2;
            }
        }
        return (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (((long) Float.floatToRawIntBits(f10)) << 32);
    }

    /* JADX INFO: renamed from: d */
    public static long m16756d(AtomicLong atomicLong, long j10) {
        long j11;
        do {
            j11 = atomicLong.get();
            if (j11 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j11, m16757e(j11, j10)));
        return j11;
    }

    /* JADX INFO: renamed from: e */
    public static long m16757e(long j10, long j11) {
        long j12 = j10 + j11;
        if (j12 < 0) {
            return Long.MAX_VALUE;
        }
        return j12;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0026 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0027  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0011, code lost:
    
        if (r5 == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0015, code lost:
    
        return r2 - r3;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int m16758f(int i10, int i11, int i12, boolean z10) {
        if (i11 >= i12) {
            if (z10) {
                return 0;
            }
            return i12 - i11;
        }
        if (z10) {
            if (z10) {
                if (z10) {
                    return i12 - i11;
                }
                return 0;
            }
            if (z10) {
                return 0;
            }
            return i12 - i11;
        }
        if (z10 ? i12 - i11 <= i10 : i11 > i10) {
            if (z10) {
                return 0;
            }
            return i12 - i11;
        }
        if (z10) {
            return i10 - i11;
        }
        return i10;
    }

    /* JADX INFO: renamed from: g */
    public static void m16759g(int i10, Object[] objArr) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (objArr[i11] == null) {
                throw new NullPointerException(C2519q.m4020b(20, i11, "at index "));
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static final int m16760h(float f10) {
        return C22829a.m29134b(f10) * (-1);
    }

    /* JADX INFO: renamed from: i */
    public static final C4390w m16761i(Activity activity) {
        int i10 = 2;
        C19981l.m26525g(activity, "<this>");
        C4360Q c4360q = C4360Q.f14881a;
        View viewRequireViewById = activity.requireViewById(R.id.nav_host_fragment_activity_main);
        C19981l.m26524f(viewRequireViewById, "requireViewById(...)");
        C4360Q.f14881a.getClass();
        C4390w c4390w = (C4390w) C1471t.m2513E(C1471t.m2517I(C1467p.m2508x(new C0951K(i10), viewRequireViewById), new C2103d1(i10)));
        if (c4390w != null) {
            return c4390w;
        }
        throw new IllegalStateException("Activity " + activity + " does not have a NavController set on 2131363878");
    }

    /* JADX INFO: renamed from: j */
    public static byte[] m16762j(String str) {
        if (C1443i.m2492l(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    /* JADX INFO: renamed from: k */
    public static final Object m16763k(InterfaceC20547u interfaceC20547u) {
        Object objMo27064d = interfaceC20547u.mo27064d();
        InterfaceC20468F interfaceC20468F = objMo27064d instanceof InterfaceC20468F ? (InterfaceC20468F) objMo27064d : null;
        if (interfaceC20468F != null) {
            return interfaceC20468F.mo8868Y0();
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static C1461j m16764l(InterfaceC21237p interfaceC21237p) {
        C1461j c1461j = new C1461j();
        c1461j.f4514d = C12957W.m16697b(c1461j, c1461j, interfaceC21237p);
        return c1461j;
    }

    /* JADX INFO: renamed from: m */
    public static void m16765m(AtomicLong atomicLong, long j10) {
        long j11;
        long j12;
        do {
            j11 = atomicLong.get();
            if (j11 == Long.MAX_VALUE) {
                return;
            }
            j12 = j11 - j10;
            if (j12 < 0) {
                C7220a.m9702a(new IllegalStateException(C0496J.m865b(j12, "More produced than requested: ")));
                j12 = 0;
            }
        } while (!atomicLong.compareAndSet(j11, j12));
    }

    /* JADX INFO: renamed from: n */
    public static final C21402M0 m16766n(InterfaceC25604n interfaceC25604n) {
        View view = (View) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30413f);
        InterfaceC21475p1 interfaceC21475p1 = (InterfaceC21475p1) interfaceC25604n.mo31835y(C21471o0.f69662s);
        boolean zMo31809O = interfaceC25604n.mo31809O(view) | interfaceC25604n.mo31809O(interfaceC21475p1);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
            interfaceC21475p1.mo28159c();
            objMo31795A = new C21402M0(view);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        return (C21402M0) objMo31795A;
    }

    /* JADX INFO: renamed from: o */
    public static final int m16767o(int i10, int i11) {
        if (i10 == Integer.MAX_VALUE) {
            return i10;
        }
        int i12 = i10 - i11;
        if (i12 < 0) {
            return 0;
        }
        return i12;
    }

    /* JADX INFO: renamed from: p */
    public static final Rect m16768p(C4297k c4297k) {
        return new Rect(c4297k.f14585a, c4297k.f14586b, c4297k.f14587c, c4297k.f14588d);
    }

    /* JADX INFO: renamed from: q */
    public static final RectF m16769q(C6544d c6544d) {
        return new RectF(c6544d.f22021a, c6544d.f22022b, c6544d.f22023c, c6544d.f22024d);
    }

    /* JADX INFO: renamed from: r */
    public static final C6544d m16770r(Rect rect) {
        return new C6544d(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: s */
    public static final C6544d m16771s(RectF rectF) {
        return new C6544d(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f45957a) {
            case 5:
                return Boolean.valueOf(((InterfaceC17053R4) C17033O4.f55019b.get()).mo21253c());
            default:
                return ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20954w();
        }
    }
}
