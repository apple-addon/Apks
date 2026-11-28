package P1;

import F.c0;
import F.d0;
import O1.i;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f15278a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile c0<a> f15279b = new c0<>(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object[] f15280c;

    static {
        Object[] objArr = new Object[0];
        f15280c = objArr;
        synchronized (objArr) {
            f15279b.g((int) 115.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            f15279b.g((int) 130.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            f15279b.g((int) 150.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            f15279b.g((int) 180.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            f15279b.g((int) 200.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
            Unit unit = Unit.f62964a;
        }
        if ((f15279b.f(0) / 100.0f) - 0.01f > 1.03f) {
            return;
        }
        i.b("You should only apply non-linear scaling to font scales > 1");
    }

    public static a a(float f10) {
        float f11;
        a aVarI;
        if (f10 < 1.03f) {
            return null;
        }
        int i10 = (int) (f10 * 100.0f);
        a aVarE = f15279b.e(i10);
        if (aVarE != null) {
            return aVarE;
        }
        c0<a> c0Var = f15279b;
        if (c0Var.f3595a) {
            d0.a(c0Var);
        }
        int iA = G.a.a(c0Var.f3598d, i10, c0Var.f3596b);
        if (iA >= 0) {
            return f15279b.i(iA);
        }
        int i11 = -(iA + 1);
        int i12 = i11 - 1;
        if (i11 >= f15279b.h()) {
            c cVar = new c(new float[]{1.0f}, new float[]{f10});
            b(f10, cVar);
            return cVar;
        }
        float[] fArr = f15278a;
        if (i12 < 0) {
            aVarI = new c(fArr, fArr);
            f11 = 1.0f;
        } else {
            f11 = f15279b.f(i12) / 100.0f;
            aVarI = f15279b.i(i12);
        }
        float f12 = f15279b.f(i11) / 100.0f;
        float fMax = (Math.max(0.0f, Math.min(1.0f, f11 == f12 ? 0.0f : (f10 - f11) / (f12 - f11))) * 1.0f) + 0.0f;
        a aVarI2 = f15279b.i(i11);
        float[] fArr2 = new float[9];
        for (int i13 = 0; i13 < 9; i13++) {
            float f13 = fArr[i13];
            float fB = aVarI.b(f13);
            fArr2[i13] = ((aVarI2.b(f13) - fB) * fMax) + fB;
        }
        c cVar2 = new c(fArr, fArr2);
        b(f10, cVar2);
        return cVar2;
    }

    public static void b(float f10, c cVar) {
        synchronized (f15280c) {
            c0<a> c0VarClone = f15279b.clone();
            c0VarClone.g((int) (f10 * 100.0f), cVar);
            f15279b = c0VarClone;
            Unit unit = Unit.f62964a;
        }
    }
}
