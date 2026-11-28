package p113f2;

import X1.c;
import androidx.constraintlayout.widget.a;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements Comparable<r> {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final String[] f57720T = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f57725a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f57727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f57728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f57729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f57730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f57731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f57732h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f57726b = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f57733j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f57734k = -1;
    public int l = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f57735x = Float.NaN;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public n f57736y = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public LinkedHashMap<String, a> f57721H = new LinkedHashMap<>();

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f57722L = 0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public double[] f57723M = new double[18];

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public double[] f57724Q = new double[18];

    public static boolean e(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            return Float.isNaN(f10) != Float.isNaN(f11);
        }
        return Math.abs(f10 - f11) > 1.0E-6f;
    }

    public static void o(float f10, float f11, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f16 = (float) dArr[i10];
            double d10 = dArr2[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                f12 = f16;
            } else if (i11 == 2) {
                f14 = f16;
            } else if (i11 == 3) {
                f13 = f16;
            } else if (i11 == 4) {
                f15 = f16;
            }
        }
        float f17 = f12 - ((0.0f * f13) / 2.0f);
        float f18 = f14 - ((0.0f * f15) / 2.0f);
        fArr[0] = (((f13 * 1.0f) + f17) * f10) + ((1.0f - f10) * f17) + 0.0f;
        fArr[1] = (((f15 * 1.0f) + f18) * f11) + ((1.0f - f11) * f18) + 0.0f;
    }

    public final void a(androidx.constraintlayout.widget.c.a aVar) {
        int i10;
        this.f57725a = c.c(aVar.f30302d.f30389d);
        androidx.constraintlayout.widget.c.C0352c c0352c = aVar.f30302d;
        this.f57734k = c0352c.f30390e;
        this.l = c0352c.f30387b;
        this.f57733j = c0352c.f30393h;
        this.f57726b = c0352c.f30391f;
        this.f57735x = aVar.f30303e.f30321C;
        for (String str : aVar.f30305g.keySet()) {
            a aVar2 = aVar.f30305g.get(str);
            if (aVar2 != null && (i10 = a.C0350a.f30281a[aVar2.f30275c.ordinal()]) != 1 && i10 != 2 && i10 != 3) {
                this.f57721H.put(str, aVar2);
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(r rVar) {
        return Float.compare(this.f57728d, rVar.f57728d);
    }

    public final void g(double d10, int[] iArr, double[] dArr, float[] fArr, int i10) {
        float f10 = this.f57729e;
        float fCos = this.f57730f;
        float f11 = this.f57731g;
        float f12 = this.f57732h;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f13 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                f10 = f13;
            } else if (i12 == 2) {
                fCos = f13;
            } else if (i12 == 3) {
                f11 = f13;
            } else if (i12 == 4) {
                f12 = f13;
            }
        }
        n nVar = this.f57736y;
        if (nVar != null) {
            float[] fArr2 = new float[2];
            nVar.b(d10, fArr2, new float[2]);
            float f14 = fArr2[0];
            float f15 = fArr2[1];
            double d11 = f10;
            double d12 = fCos;
            double dSin = Math.sin(d12) * d11;
            fCos = (float) ((((double) f15) - (Math.cos(d12) * d11)) - ((double) (f12 / 2.0f)));
            f10 = (float) ((dSin + ((double) f14)) - ((double) (f11 / 2.0f)));
        }
        fArr[i10] = (f11 / 2.0f) + f10 + 0.0f;
        fArr[i10 + 1] = (f12 / 2.0f) + fCos + 0.0f;
    }

    public final void n(float f10, float f11, float f12, float f13) {
        this.f57729e = f10;
        this.f57730f = f11;
        this.f57731g = f12;
        this.f57732h = f13;
    }

    public final void p(n nVar, r rVar) {
        double d10 = (((this.f57731g / 2.0f) + this.f57729e) - rVar.f57729e) - (rVar.f57731g / 2.0f);
        double d11 = (((this.f57732h / 2.0f) + this.f57730f) - rVar.f57730f) - (rVar.f57732h / 2.0f);
        this.f57736y = nVar;
        this.f57729e = (float) Math.hypot(d11, d10);
        if (Float.isNaN(this.f57735x)) {
            this.f57730f = (float) (Math.atan2(d11, d10) + 1.5707963267948966d);
        } else {
            this.f57730f = (float) Math.toRadians(this.f57735x);
        }
    }
}
