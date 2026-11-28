package p458W0;

import p000A.C0001b;
import p000A.C0002c;
import p000A.C0004e;
import p047C3.C0532k;
import p195J3.C2495e;
import p195J3.C2497f;

/* JADX INFO: renamed from: W0.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7370e {

    /* JADX INFO: renamed from: a */
    public static final float[] f24984a;

    /* JADX INFO: renamed from: b */
    public static final float[] f24985b;

    /* JADX INFO: renamed from: c */
    public static final C7381p f24986c;

    /* JADX INFO: renamed from: d */
    public static final C7381p f24987d;

    /* JADX INFO: renamed from: e */
    public static final C7380o f24988e;

    /* JADX INFO: renamed from: f */
    public static final C7380o f24989f;

    /* JADX INFO: renamed from: g */
    public static final C7380o f24990g;

    /* JADX INFO: renamed from: h */
    public static final C7380o f24991h;

    /* JADX INFO: renamed from: i */
    public static final C7380o f24992i;

    /* JADX INFO: renamed from: j */
    public static final C7380o f24993j;

    /* JADX INFO: renamed from: k */
    public static final C7380o f24994k;

    /* JADX INFO: renamed from: l */
    public static final C7380o f24995l;

    /* JADX INFO: renamed from: m */
    public static final C7380o f24996m;

    /* JADX INFO: renamed from: n */
    public static final C7380o f24997n;

    /* JADX INFO: renamed from: o */
    public static final C7380o f24998o;

    /* JADX INFO: renamed from: p */
    public static final C7380o f24999p;

    /* JADX INFO: renamed from: q */
    public static final C7380o f25000q;

    /* JADX INFO: renamed from: r */
    public static final C7380o f25001r;

    /* JADX INFO: renamed from: s */
    public static final C7383r f25002s;

    /* JADX INFO: renamed from: t */
    public static final C7376k f25003t;

    /* JADX INFO: renamed from: u */
    public static final C7380o f25004u;

    /* JADX INFO: renamed from: v */
    public static final C7380o f25005v;

    /* JADX INFO: renamed from: w */
    public static final C7380o f25006w;

    /* JADX INFO: renamed from: x */
    public static final C7377l f25007x;

    /* JADX INFO: renamed from: y */
    public static final AbstractC7368c[] f25008y;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f24984a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        f24985b = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        C7381p c7381p = new C7381p(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C7381p c7381p2 = new C7381p(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C7381p c7381p3 = new C7381p(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        f24986c = c7381p3;
        C7381p c7381p4 = new C7381p(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        f24987d = c7381p4;
        C7382q c7382q = C7375j.f25020d;
        C7380o c7380o = new C7380o("sRGB IEC61966-2.1", fArr, c7382q, c7381p, 0);
        f24988e = c7380o;
        C7380o c7380o2 = new C7380o("sRGB IEC61966-2.1 (Linear)", fArr, c7382q, 1.0d, 0.0f, 1.0f, 1);
        f24989f = c7380o2;
        C7380o c7380o3 = new C7380o("scRGB-nl IEC 61966-2-2:2003", fArr, c7382q, null, new C0532k(), new C0001b(), -0.799f, 2.399f, c7381p, 2);
        f24990g = c7380o3;
        C7380o c7380o4 = new C7380o("scRGB IEC 61966-2-2:2003", fArr, c7382q, 1.0d, -0.5f, 7.499f, 3);
        f24991h = c7380o4;
        C7380o c7380o5 = new C7380o("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, c7382q, new C7381p(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        f24992i = c7380o5;
        C7380o c7380o6 = new C7380o("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, c7382q, new C7381p(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        f24993j = c7380o6;
        C7380o c7380o7 = new C7380o("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new C7382q(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        f24994k = c7380o7;
        C7380o c7380o8 = new C7380o("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, c7382q, c7381p, 7);
        f24995l = c7380o8;
        C7380o c7380o9 = new C7380o("NTSC (1953)", fArr2, C7375j.f25017a, new C7381p(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        f24996m = c7380o9;
        C7380o c7380o10 = new C7380o("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, c7382q, new C7381p(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        f24997n = c7380o10;
        C7380o c7380o11 = new C7380o("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, c7382q, 2.2d, 0.0f, 1.0f, 10);
        f24998o = c7380o11;
        C7380o c7380o12 = new C7380o("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, C7375j.f25018b, new C7381p(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        f24999p = c7380o12;
        C7382q c7382q2 = C7375j.f25019c;
        C7380o c7380o13 = new C7380o("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, c7382q2, 1.0d, -65504.0f, 65504.0f, 12);
        f25000q = c7380o13;
        C7380o c7380o14 = new C7380o("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, c7382q2, 1.0d, -65504.0f, 65504.0f, 13);
        f25001r = c7380o14;
        C7383r c7383r = new C7383r(14, C7367b.f24977b, "Generic XYZ");
        f25002s = c7383r;
        long j10 = C7367b.f24978c;
        C7376k c7376k = new C7376k(15, j10, "Generic L*a*b*");
        f25003t = c7376k;
        C7380o c7380o15 = new C7380o("None", fArr, c7382q, c7381p2, 16);
        f25004u = c7380o15;
        C7380o c7380o16 = new C7380o("Hybrid Log Gamma encoding", fArr3, c7382q, null, new C0002c(), new C0004e(4), 0.0f, 1.0f, c7381p3, 17);
        f25005v = c7380o16;
        C7380o c7380o17 = new C7380o("Perceptual Quantizer encoding", fArr3, c7382q, null, new C2495e(), new C2497f(), 0.0f, 1.0f, c7381p4, 18);
        f25006w = c7380o17;
        C7377l c7377l = new C7377l(19, j10, "Oklab");
        f25007x = c7377l;
        f25008y = new AbstractC7368c[]{c7380o, c7380o2, c7380o3, c7380o4, c7380o5, c7380o6, c7380o7, c7380o8, c7380o9, c7380o10, c7380o11, c7380o12, c7380o13, c7380o14, c7383r, c7376k, c7380o15, c7380o16, c7380o17, c7377l};
    }

    /* JADX INFO: renamed from: a */
    public static double m9825a(C7381p c7381p, double d10) {
        double d11 = d10 < 0.0d ? -1.0d : 1.0d;
        double d12 = d10 * d11;
        double d13 = c7381p.f25046b;
        double d14 = d13 * d12;
        return (c7381p.f25051g + 1.0d) * d11 * (d14 <= 1.0d ? Math.pow(d14, c7381p.f25047c) : Math.exp((d12 - c7381p.f25050f) * c7381p.f25048d) + c7381p.f25049e);
    }

    /* JADX INFO: renamed from: b */
    public static double m9826b(C7381p c7381p, double d10) {
        double d11 = d10 < 0.0d ? -1.0d : 1.0d;
        double d12 = 1.0d / c7381p.f25046b;
        double d13 = 1.0d / c7381p.f25047c;
        double d14 = 1.0d / c7381p.f25048d;
        double d15 = (d10 * d11) / (c7381p.f25051g + 1.0d);
        return d11 * (d15 <= 1.0d ? Math.pow(d15, d13) * d12 : (Math.log(d15 - c7381p.f25049e) * d14) + c7381p.f25050f);
    }

    /* JADX INFO: renamed from: c */
    public static double m9827c(C7381p c7381p, double d10) {
        double d11 = d10 < 0.0d ? -1.0d : 1.0d;
        double d12 = d10 * d11;
        double d13 = c7381p.f25046b;
        double d14 = c7381p.f25048d;
        double dPow = (Math.pow(d12, d14) * c7381p.f25047c) + d13;
        return Math.pow((dPow >= 0.0d ? dPow : 0.0d) / ((Math.pow(d12, d14) * c7381p.f25050f) + c7381p.f25049e), c7381p.f25051g) * d11;
    }

    /* JADX INFO: renamed from: d */
    public static double m9828d(C7381p c7381p, double d10) {
        double d11 = d10 < 0.0d ? -1.0d : 1.0d;
        double d12 = d10 * d11;
        double d13 = -c7381p.f25046b;
        double d14 = 1.0d / c7381p.f25051g;
        return Math.pow(Math.max((Math.pow(d12, d14) * c7381p.f25049e) + d13, 0.0d) / ((Math.pow(d12, d14) * (-c7381p.f25050f)) + c7381p.f25047c), 1.0d / c7381p.f25048d) * d11;
    }
}
