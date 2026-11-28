package P0;

import Gj.A;
import Re.Q;
import android.graphics.Matrix;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.google.android.gms.internal.measurement.C4690s5;
import com.google.android.gms.internal.measurement.InterfaceC4683r5;
import com.google.android.gms.internal.measurement.L5;
import com.google.android.gms.internal.measurement.P5;
import p426uj.AbstractC6327t;
import p426uj.AbstractC6333z;
import p426uj.C6329v;
import p426uj.H;
import p426uj.K;
import p426uj.n0;
import p426uj.o0;
import p435v7.I;
import p468x2.S;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class o implements Q, S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15275a;

    public /* synthetic */ o(int i10) {
        this.f15275a = i10;
    }

    public static final f e(String str) {
        return new f(G.b.m(str));
    }

    public static void f(String str, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void g(Object obj) {
        h(obj, "Argument must not be null");
    }

    public static void h(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final String[] i(n nVar) {
        kotlin.jvm.internal.l.e(nVar, "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidContentType");
        return (String[]) ((f) nVar).f15264b.toArray(new String[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final AbstractC6333z j(AbstractC6333z abstractC6333z) {
        kotlin.jvm.internal.l.g(abstractC6333z, "<this>");
        if (abstractC6333z instanceof n0) {
            return ((n0) abstractC6333z).t();
        }
        return null;
    }

    public static final int k(int i10, int i11, int i12) {
        if (i12 > 0) {
            if (i10 < i11) {
                int i13 = i11 % i12;
                if (i13 < 0) {
                    i13 += i12;
                }
                int i14 = i10 % i12;
                if (i14 < 0) {
                    i14 += i12;
                }
                int i15 = (i13 - i14) % i12;
                if (i15 < 0) {
                    i15 += i12;
                }
                return i11 - i15;
            }
        } else {
            if (i12 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i10 > i11) {
                int i16 = -i12;
                int i17 = i10 % i16;
                if (i17 < 0) {
                    i17 += i16;
                }
                int i18 = i11 % i16;
                if (i18 < 0) {
                    i18 += i16;
                }
                int i19 = (i17 - i18) % i16;
                if (i19 < 0) {
                    i19 += i16;
                }
                return i19 + i11;
            }
        }
        return i11;
    }

    public static final boolean l(MediaEntity mediaEntity) {
        kotlin.jvm.internal.l.g(mediaEntity, "<this>");
        String id2 = mediaEntity.getId();
        if (id2 != null && id2.length() != 0) {
            String title = mediaEntity.getTitle();
            if (title != null && !A.Q(title)) {
                return true;
            }
            Attributes attributes = mediaEntity.getAttributes();
            String handle = attributes != null ? attributes.getHandle() : null;
            if (handle != null && !A.Q(handle)) {
                return true;
            }
        }
        return false;
    }

    public static final o0 m(o0 o0Var, AbstractC6333z origin) {
        kotlin.jvm.internal.l.g(o0Var, "<this>");
        kotlin.jvm.internal.l.g(origin, "origin");
        return p(o0Var, j(origin));
    }

    public static final void n(Matrix matrix, float[] fArr) {
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2];
        float f13 = fArr[3];
        float f14 = fArr[4];
        float f15 = fArr[5];
        float f16 = fArr[6];
        float f17 = fArr[7];
        float f18 = fArr[8];
        float f19 = fArr[12];
        float f20 = fArr[13];
        float f21 = fArr[15];
        fArr[0] = f10;
        fArr[1] = f14;
        fArr[2] = f19;
        fArr[3] = f11;
        fArr[4] = f15;
        fArr[5] = f20;
        fArr[6] = f13;
        fArr[7] = f17;
        fArr[8] = f21;
        matrix.setValues(fArr);
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
        fArr[3] = f13;
        fArr[4] = f14;
        fArr[5] = f15;
        fArr[6] = f16;
        fArr[7] = f17;
        fArr[8] = f18;
    }

    public static final X o(I i10, boolean z10, InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(-730867196);
        X xA = X.a((z10 ? i10.f77452a : i10.f77453b).d(interfaceC6988n), 0L, 0L, null, null, 0L, null, i10.f77454c, 0L, null, null, 0, 16678911);
        interfaceC6988n.J();
        return xA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final o0 p(o0 o0Var, AbstractC6333z abstractC6333z) {
        kotlin.jvm.internal.l.g(o0Var, "<this>");
        if (o0Var instanceof n0) {
            return p(((n0) o0Var).getOrigin(), abstractC6333z);
        }
        if (abstractC6333z == null || abstractC6333z.equals(o0Var)) {
            return o0Var;
        }
        if (o0Var instanceof H) {
            return new K((H) o0Var, abstractC6333z);
        }
        if (o0Var instanceof AbstractC6327t) {
            return new C6329v((AbstractC6327t) o0Var, abstractC6333z);
        }
        throw new p020ai.n();
    }

    public static String q(String str, String[] strArr, String[] strArr2) {
        int iMin = Math.min(strArr.length, strArr2.length);
        for (int i10 = 0; i10 < iMin; i10++) {
            String str2 = strArr[i10];
            if ((str == null && str2 == null) ? true : str == null ? false : str.equals(str2)) {
                return strArr2[i10];
            }
        }
        return null;
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f15275a) {
            case 1:
                return Boolean.valueOf(((P5) L5.f53551b.get()).b());
            default:
                return Integer.valueOf((int) ((InterfaceC4683r5) C4690s5.f53879b.get()).c());
        }
    }

    @Override // p468x2.S
    public void c() {
    }

    @Override // p468x2.S
    public void d() {
    }
}
