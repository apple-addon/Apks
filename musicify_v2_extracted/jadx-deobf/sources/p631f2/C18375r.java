package p631f2;

import androidx.constraintlayout.widget.C8837a;
import androidx.constraintlayout.widget.C8839c;
import java.util.LinkedHashMap;
import p479X1.C7576c;

/* JADX INFO: renamed from: f2.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18375r implements Comparable<C18375r> {

    /* JADX INFO: renamed from: T */
    public static final String[] f59253T = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: a */
    public C7576c f59258a;

    /* JADX INFO: renamed from: c */
    public float f59260c;

    /* JADX INFO: renamed from: d */
    public float f59261d;

    /* JADX INFO: renamed from: e */
    public float f59262e;

    /* JADX INFO: renamed from: f */
    public float f59263f;

    /* JADX INFO: renamed from: g */
    public float f59264g;

    /* JADX INFO: renamed from: h */
    public float f59265h;

    /* JADX INFO: renamed from: b */
    public int f59259b = 0;

    /* JADX INFO: renamed from: j */
    public float f59266j = Float.NaN;

    /* JADX INFO: renamed from: k */
    public int f59267k = -1;

    /* JADX INFO: renamed from: l */
    public int f59268l = -1;

    /* JADX INFO: renamed from: x */
    public float f59269x = Float.NaN;

    /* JADX INFO: renamed from: y */
    public C18371n f59270y = null;

    /* JADX INFO: renamed from: H */
    public LinkedHashMap<String, C8837a> f59254H = new LinkedHashMap<>();

    /* JADX INFO: renamed from: L */
    public int f59255L = 0;

    /* JADX INFO: renamed from: M */
    public double[] f59256M = new double[18];

    /* JADX INFO: renamed from: Q */
    public double[] f59257Q = new double[18];

    /* JADX INFO: renamed from: e */
    public static boolean m24520e(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            return Float.isNaN(f10) != Float.isNaN(f11);
        }
        return Math.abs(f10 - f11) > 1.0E-6f;
    }

    /* JADX INFO: renamed from: o */
    public static void m24521o(float f10, float f11, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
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

    /* JADX INFO: renamed from: a */
    public final void m24522a(C8839c.a aVar) {
        int i10;
        this.f59258a = C7576c.m10067c(aVar.f30747d.f30837d);
        C8839c.c cVar = aVar.f30747d;
        this.f59267k = cVar.f30838e;
        this.f59268l = cVar.f30835b;
        this.f59266j = cVar.f30841h;
        this.f59259b = cVar.f30839f;
        this.f59269x = aVar.f30748e.f30767C;
        for (String str : aVar.f30750g.keySet()) {
            C8837a c8837a = aVar.f30750g.get(str);
            if (c8837a != null && (i10 = C8837a.a.f30726a[c8837a.f30720c.ordinal()]) != 1 && i10 != 2 && i10 != 3) {
                this.f59254H.put(str, c8837a);
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(C18375r c18375r) {
        return Float.compare(this.f59261d, c18375r.f59261d);
    }

    /* JADX INFO: renamed from: g */
    public final void m24523g(double d10, int[] iArr, double[] dArr, float[] fArr, int i10) {
        float f10 = this.f59262e;
        float fCos = this.f59263f;
        float f11 = this.f59264g;
        float f12 = this.f59265h;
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
        C18371n c18371n = this.f59270y;
        if (c18371n != null) {
            float[] fArr2 = new float[2];
            c18371n.m24483b(d10, fArr2, new float[2]);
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

    /* JADX INFO: renamed from: n */
    public final void m24524n(float f10, float f11, float f12, float f13) {
        this.f59262e = f10;
        this.f59263f = f11;
        this.f59264g = f12;
        this.f59265h = f13;
    }

    /* JADX INFO: renamed from: p */
    public final void m24525p(C18371n c18371n, C18375r c18375r) {
        double d10 = (((this.f59264g / 2.0f) + this.f59262e) - c18375r.f59262e) - (c18375r.f59264g / 2.0f);
        double d11 = (((this.f59265h / 2.0f) + this.f59263f) - c18375r.f59263f) - (c18375r.f59265h / 2.0f);
        this.f59270y = c18371n;
        this.f59262e = (float) Math.hypot(d11, d10);
        if (Float.isNaN(this.f59269x)) {
            this.f59263f = (float) (Math.atan2(d11, d10) + 1.5707963267948966d);
        } else {
            this.f59263f = (float) Math.toRadians(this.f59269x);
        }
    }
}
