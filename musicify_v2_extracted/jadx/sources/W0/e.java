package W0;

import C3.C0993k;
import J3.C1334e;
import J3.C1336f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f24662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f24663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f24664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f24665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f24666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o f24667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final o f24668g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final o f24669h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final o f24670i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final o f24671j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final o f24672k;
    public static final o l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final o f24673m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final o f24674n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final o f24675o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final o f24676p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final o f24677q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final o f24678r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final r f24679s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final k f24680t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final o f24681u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final o f24682v;
    public static final o w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final l f24683x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final c[] f24684y;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f24662a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        f24663b = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        p pVar = new p(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        p pVar2 = new p(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        p pVar3 = new p(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        f24664c = pVar3;
        p pVar4 = new p(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        f24665d = pVar4;
        q qVar = j.f24696d;
        o oVar = new o("sRGB IEC61966-2.1", fArr, qVar, pVar, 0);
        f24666e = oVar;
        o oVar2 = new o("sRGB IEC61966-2.1 (Linear)", fArr, qVar, 1.0d, 0.0f, 1.0f, 1);
        f24667f = oVar2;
        o oVar3 = new o("scRGB-nl IEC 61966-2-2:2003", fArr, qVar, null, new C0993k(), new A.b(), -0.799f, 2.399f, pVar, 2);
        f24668g = oVar3;
        o oVar4 = new o("scRGB IEC 61966-2-2:2003", fArr, qVar, 1.0d, -0.5f, 7.499f, 3);
        f24669h = oVar4;
        o oVar5 = new o("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, qVar, new p(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        f24670i = oVar5;
        o oVar6 = new o("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, qVar, new p(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        f24671j = oVar6;
        o oVar7 = new o("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new q(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        f24672k = oVar7;
        o oVar8 = new o("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, qVar, pVar, 7);
        l = oVar8;
        o oVar9 = new o("NTSC (1953)", fArr2, j.f24693a, new p(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        f24673m = oVar9;
        o oVar10 = new o("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, qVar, new p(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        f24674n = oVar10;
        o oVar11 = new o("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, qVar, 2.2d, 0.0f, 1.0f, 10);
        f24675o = oVar11;
        o oVar12 = new o("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, j.f24694b, new p(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        f24676p = oVar12;
        q qVar2 = j.f24695c;
        o oVar13 = new o("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, qVar2, 1.0d, -65504.0f, 65504.0f, 12);
        f24677q = oVar13;
        o oVar14 = new o("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, qVar2, 1.0d, -65504.0f, 65504.0f, 13);
        f24678r = oVar14;
        r rVar = new r(14, b.f24655b, "Generic XYZ");
        f24679s = rVar;
        long j10 = b.f24656c;
        k kVar = new k(15, j10, "Generic L*a*b*");
        f24680t = kVar;
        o oVar15 = new o("None", fArr, qVar, pVar2, 16);
        f24681u = oVar15;
        o oVar16 = new o("Hybrid Log Gamma encoding", fArr3, qVar, null, new A.c(), new A.e(4), 0.0f, 1.0f, pVar3, 17);
        f24682v = oVar16;
        o oVar17 = new o("Perceptual Quantizer encoding", fArr3, qVar, null, new C1334e(), new C1336f(), 0.0f, 1.0f, pVar4, 18);
        w = oVar17;
        l lVar = new l(19, j10, "Oklab");
        f24683x = lVar;
        f24684y = new c[]{oVar, oVar2, oVar3, oVar4, oVar5, oVar6, oVar7, oVar8, oVar9, oVar10, oVar11, oVar12, oVar13, oVar14, rVar, kVar, oVar15, oVar16, oVar17, lVar};
    }

    public static double a(p pVar, double d10) {
        double d11 = d10 < 0.0d ? -1.0d : 1.0d;
        double d12 = d10 * d11;
        double d13 = pVar.f24721b;
        double d14 = d13 * d12;
        return (pVar.f24726g + 1.0d) * d11 * (d14 <= 1.0d ? Math.pow(d14, pVar.f24722c) : Math.exp((d12 - pVar.f24725f) * pVar.f24723d) + pVar.f24724e);
    }

    public static double b(p pVar, double d10) {
        double d11 = d10 < 0.0d ? -1.0d : 1.0d;
        double d12 = 1.0d / pVar.f24721b;
        double d13 = 1.0d / pVar.f24722c;
        double d14 = 1.0d / pVar.f24723d;
        double d15 = (d10 * d11) / (pVar.f24726g + 1.0d);
        return d11 * (d15 <= 1.0d ? Math.pow(d15, d13) * d12 : (Math.log(d15 - pVar.f24724e) * d14) + pVar.f24725f);
    }

    public static double c(p pVar, double d10) {
        double d11 = d10 < 0.0d ? -1.0d : 1.0d;
        double d12 = d10 * d11;
        double d13 = pVar.f24721b;
        double d14 = pVar.f24723d;
        double dPow = (Math.pow(d12, d14) * pVar.f24722c) + d13;
        return Math.pow((dPow >= 0.0d ? dPow : 0.0d) / ((Math.pow(d12, d14) * pVar.f24725f) + pVar.f24724e), pVar.f24726g) * d11;
    }

    public static double d(p pVar, double d10) {
        double d11 = d10 < 0.0d ? -1.0d : 1.0d;
        double d12 = d10 * d11;
        double d13 = -pVar.f24721b;
        double d14 = 1.0d / pVar.f24726g;
        return Math.pow(Math.max((Math.pow(d12, d14) * pVar.f24724e) + d13, 0.0d) / ((Math.pow(d12, d14) * (-pVar.f24725f)) + pVar.f24722c), 1.0d / pVar.f24723d) * d11;
    }
}
