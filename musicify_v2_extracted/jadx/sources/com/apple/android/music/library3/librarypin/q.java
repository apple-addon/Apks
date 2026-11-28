package com.apple.android.music.library3.librarypin;

import C3.J;
import E1.K;
import Fj.t;
import I.d1;
import J3.C1358q;
import O4.C1812w;
import Re.Q;
import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.library3.W;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.O4;
import com.google.android.gms.internal.measurement.R4;
import java.math.BigInteger;
import java.util.concurrent.atomic.AtomicLong;
import p252m1.F;
import p252m1.InterfaceC5472u;
import p312p1.C5675o0;
import p312p1.M0;
import p312p1.p1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class q implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44726a;

    public /* synthetic */ q(int i10) {
        this.f44726a = i10;
    }

    public static final int b(long j10) {
        int i10 = Math.abs(Float.intBitsToFloat((int) (j10 >> 32))) >= 0.5f ? 1 : 0;
        return Math.abs(Float.intBitsToFloat((int) (j10 & 4294967295L))) >= 0.5f ? i10 | 2 : i10;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004c A[PHI: r14
      0x004c: PHI (r14v5 float) = (r14v4 float), (r14v6 float) binds: [B:16:0x0059, B:13:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0073 A[PHI: r10
      0x0073: PHI (r10v9 float) = (r10v3 float), (r10v10 float) binds: [B:24:0x0080, B:21:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    public static final long c(long j10, int[] iArr, int i10, int i11) {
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

    public static long d(AtomicLong atomicLong, long j10) {
        long j11;
        do {
            j11 = atomicLong.get();
            if (j11 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j11, e(j11, j10)));
        return j11;
    }

    public static long e(long j10, long j11) {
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int f(int r2, int r3, int r4, boolean r5) {
        /*
            r0 = 0
            if (r3 < r4) goto L8
            if (r5 == 0) goto L6
            return r0
        L6:
            int r4 = r4 - r3
            return r4
        L8:
            if (r5 != 0) goto Ld
            if (r3 > r2) goto L16
            goto L11
        Ld:
            int r1 = r4 - r3
            if (r1 <= r2) goto L16
        L11:
            if (r5 == 0) goto L14
            goto L21
        L14:
            int r2 = r2 - r3
            return r2
        L16:
            if (r5 == 0) goto L1b
            if (r3 > r2) goto L24
            goto L1f
        L1b:
            int r1 = r4 - r3
            if (r1 <= r2) goto L24
        L1f:
            if (r5 != 0) goto L22
        L21:
            return r2
        L22:
            int r2 = r2 - r3
            return r2
        L24:
            if (r5 != 0) goto L27
            return r0
        L27:
            int r4 = r4 - r3
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.library3.librarypin.q.f(int, int, int, boolean):int");
    }

    public static void g(int i10, Object[] objArr) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (objArr[i11] == null) {
                throw new NullPointerException(C1358q.b(20, i11, "at index "));
            }
        }
    }

    public static final int h(float f10) {
        return p347qi.a.b(f10) * (-1);
    }

    public static final C1812w i(Activity activity) {
        int i10 = 2;
        kotlin.jvm.internal.l.g(activity, "<this>");
        O4.Q q2 = O4.Q.f14693a;
        View viewRequireViewById = activity.requireViewById(R.id.nav_host_fragment_activity_main);
        kotlin.jvm.internal.l.f(viewRequireViewById, "requireViewById(...)");
        O4.Q.f14693a.getClass();
        C1812w c1812w = (C1812w) t.E(t.I(Fj.p.x(new K(i10), viewRequireViewById), new d1(i10)));
        if (c1812w != null) {
            return c1812w;
        }
        throw new IllegalStateException("Activity " + activity + " does not have a NavController set on 2131363878");
    }

    public static byte[] j(String str) {
        if (Fi.i.l(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    public static final Object k(InterfaceC5472u interfaceC5472u) {
        Object objD = interfaceC5472u.d();
        F f10 = objD instanceof F ? (F) objD : null;
        if (f10 != null) {
            return f10.Y0();
        }
        return null;
    }

    public static Fj.j l(p308oi.p pVar) {
        Fj.j jVar = new Fj.j();
        jVar.f4494d = W.b(jVar, jVar, pVar);
        return jVar;
    }

    public static void m(AtomicLong atomicLong, long j10) {
        long j11;
        long j12;
        do {
            j11 = atomicLong.get();
            if (j11 == Long.MAX_VALUE) {
                return;
            }
            j12 = j11 - j10;
            if (j12 < 0) {
                Vh.a.a(new IllegalStateException(J.b(j12, "More produced than requested: ")));
                j12 = 0;
            }
        } while (!atomicLong.compareAndSet(j11, j12));
    }

    public static final M0 n(InterfaceC6988n interfaceC6988n) {
        View view = (View) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29976f);
        p1 p1Var = (p1) interfaceC6988n.y(C5675o0.f67976s);
        boolean zO = interfaceC6988n.O(view) | interfaceC6988n.O(p1Var);
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            p1Var.c();
            objA = new M0(view);
            interfaceC6988n.t(objA);
        }
        return (M0) objA;
    }

    public static final int o(int i10, int i11) {
        if (i10 == Integer.MAX_VALUE) {
            return i10;
        }
        int i12 = i10 - i11;
        if (i12 < 0) {
            return 0;
        }
        return i12;
    }

    public static final Rect p(O1.k kVar) {
        return new Rect(kVar.f14402a, kVar.f14403b, kVar.f14404c, kVar.f14405d);
    }

    public static final RectF q(U0.d dVar) {
        return new RectF(dVar.f21745a, dVar.f21746b, dVar.f21747c, dVar.f21748d);
    }

    public static final U0.d r(Rect rect) {
        return new U0.d(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static final U0.d s(RectF rectF) {
        return new U0.d(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f44726a) {
            case 5:
                return Boolean.valueOf(((R4) O4.f53576b.get()).c());
            default:
                return ((L4) I4.f53457b.get()).w();
        }
    }
}
