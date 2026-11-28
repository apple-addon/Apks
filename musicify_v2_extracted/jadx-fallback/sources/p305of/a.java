package p305of;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f67417f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f67418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f67419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f67420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f67421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f67422e;

    static {
            r0 = 4617428107952285287(0x4014666666666667, double:5.1000000000000005)
            long r0 = java.lang.Math.round(r0)
            int r0 = (int) r0
            p305of.a.f67417f = r0
            return
    }

    public a(android.content.Context r6) {
            r5 = this;
            r0 = 2130969112(0x7f040218, float:1.7546897E38)
            r1 = 0
            boolean r0 = p480xf.b.b(r0, r6, r1)
            r2 = 2130969111(0x7f040217, float:1.7546895E38)
            int r2 = F2.a.f(r6, r2, r1)
            r3 = 2130969110(0x7f040216, float:1.7546893E38)
            int r3 = F2.a.f(r6, r3, r1)
            r4 = 2130968955(0x7f04017b, float:1.7546578E38)
            int r1 = F2.a.f(r6, r4, r1)
            android.content.res.Resources r6 = r6.getResources()
            android.util.DisplayMetrics r6 = r6.getDisplayMetrics()
            float r6 = r6.density
            r5.<init>()
            r5.f67418a = r0
            r5.f67419b = r2
            r5.f67420c = r3
            r5.f67421d = r1
            r5.f67422e = r6
            return
    }

    public final int a(float r6, int r7) {
            r5 = this;
            boolean r0 = r5.f67418a
            if (r0 == 0) goto L57
            r0 = 255(0xff, float:3.57E-43)
            int r1 = p272n2.a.i(r7, r0)
            int r2 = r5.f67421d
            if (r1 != r2) goto L57
            float r1 = r5.f67422e
            r2 = 0
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 <= 0) goto L31
            int r3 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r3 > 0) goto L1a
            goto L31
        L1a:
            float r6 = r6 / r1
            double r3 = (double) r6
            double r3 = java.lang.Math.log1p(r3)
            float r6 = (float) r3
            r1 = 1083179008(0x40900000, float:4.5)
            float r6 = r6 * r1
            r1 = 1073741824(0x40000000, float:2.0)
            float r6 = r6 + r1
            r1 = 1120403456(0x42c80000, float:100.0)
            float r6 = r6 / r1
            r1 = 1065353216(0x3f800000, float:1.0)
            float r6 = java.lang.Math.min(r6, r1)
            goto L32
        L31:
            r6 = r2
        L32:
            int r1 = android.graphics.Color.alpha(r7)
            int r7 = p272n2.a.i(r7, r0)
            int r0 = r5.f67419b
            int r7 = F2.a.j(r6, r7, r0)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 <= 0) goto L52
            int r5 = r5.f67420c
            if (r5 == 0) goto L52
            int r6 = p305of.a.f67417f
            int r5 = p272n2.a.i(r5, r6)
            int r7 = p272n2.a.g(r5, r7)
        L52:
            int r5 = p272n2.a.i(r7, r1)
            return r5
        L57:
            return r7
    }
}
