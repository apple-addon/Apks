package p442vf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends p442vf.i<android.animation.ObjectAnimator> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f77729k = null;
    public static final int[] l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final vf.p.a f77730m = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.animation.ObjectAnimator f77731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.animation.ObjectAnimator f77732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.view.animation.Interpolator[] f77733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p442vf.q f77734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f77735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f77736h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f77737i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public vf.b.c f77738j;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.util.Property<p442vf.p, java.lang.Float> {
        @Override // android.util.Property
        public final java.lang.Float get(p442vf.p r1) {
                r0 = this;
                vf.p r1 = (p442vf.p) r1
                float r0 = r1.f77737i
                java.lang.Float r0 = java.lang.Float.valueOf(r0)
                return r0
        }

        @Override // android.util.Property
        public final void set(p442vf.p r10, java.lang.Float r11) {
                r9 = this;
                vf.p r10 = (p442vf.p) r10
                java.lang.Float r11 = (java.lang.Float) r11
                float r9 = r11.floatValue()
                r10.f77737i = r9
                r11 = 1155596288(0x44e10000, float:1800.0)
                float r9 = r9 * r11
                int r9 = (int) r9
                r11 = 0
                r0 = r11
            L10:
                java.util.ArrayList r1 = r10.f77711b
                int r2 = r1.size()
                if (r0 >= r2) goto L58
                java.lang.Object r1 = r1.get(r0)
                vf.h$a r1 = (vf.h.a) r1
                int[] r2 = p442vf.p.l
                int r3 = r0 * 2
                r4 = r2[r3]
                int[] r5 = p442vf.p.f77729k
                r6 = r5[r3]
                int r4 = r9 - r4
                float r4 = (float) r4
                float r6 = (float) r6
                float r4 = r4 / r6
                android.view.animation.Interpolator[] r6 = r10.f77733e
                r7 = r6[r3]
                float r4 = r7.getInterpolation(r4)
                r7 = 0
                r8 = 1065353216(0x3f800000, float:1.0)
                float r4 = Bd.c.e(r4, r7, r8)
                r1.f77706a = r4
                int r3 = r3 + 1
                r2 = r2[r3]
                r4 = r5[r3]
                int r2 = r9 - r2
                float r2 = (float) r2
                float r4 = (float) r4
                float r2 = r2 / r4
                r3 = r6[r3]
                float r2 = r3.getInterpolation(r2)
                float r2 = Bd.c.e(r2, r7, r8)
                r1.f77707b = r2
                int r0 = r0 + 1
                goto L10
            L58:
                boolean r9 = r10.f77736h
                if (r9 == 0) goto L79
                java.util.Iterator r9 = r1.iterator()
            L60:
                boolean r0 = r9.hasNext()
                if (r0 == 0) goto L77
                java.lang.Object r0 = r9.next()
                vf.h$a r0 = (vf.h.a) r0
                vf.q r1 = r10.f77734f
                int[] r1 = r1.f77682c
                int r2 = r10.f77735g
                r1 = r1[r2]
                r0.f77708c = r1
                goto L60
            L77:
                r10.f77736h = r11
            L79:
                vf.j r9 = r10.f77710a
                r9.invalidateSelf()
                return
        }
    }

    static {
            r0 = 533(0x215, float:7.47E-43)
            r1 = 567(0x237, float:7.95E-43)
            r2 = 850(0x352, float:1.191E-42)
            r3 = 750(0x2ee, float:1.051E-42)
            int[] r0 = new int[]{r0, r1, r2, r3}
            p442vf.p.f77729k = r0
            r0 = 1267(0x4f3, float:1.775E-42)
            r1 = 1000(0x3e8, float:1.401E-42)
            r2 = 333(0x14d, float:4.67E-43)
            r3 = 0
            int[] r0 = new int[]{r0, r1, r2, r3}
            p442vf.p.l = r0
            vf.p$a r0 = new vf.p$a
            java.lang.Class<java.lang.Float> r1 = java.lang.Float.class
            java.lang.String r2 = "animationFraction"
            r0.<init>(r1, r2)
            p442vf.p.f77730m = r0
            return
    }

    public p(android.content.Context r6, p442vf.q r7) {
            r5 = this;
            r0 = 2
            r5.<init>(r0)
            r1 = 0
            r5.f77735g = r1
            r2 = 0
            r5.f77738j = r2
            r5.f77734f = r7
            r7 = 2130772020(0x7f010034, float:1.7147147E38)
            android.view.animation.Interpolator r7 = android.view.animation.AnimationUtils.loadInterpolator(r6, r7)
            r2 = 2130772021(0x7f010035, float:1.7147149E38)
            android.view.animation.Interpolator r2 = android.view.animation.AnimationUtils.loadInterpolator(r6, r2)
            r3 = 2130772022(0x7f010036, float:1.714715E38)
            android.view.animation.Interpolator r3 = android.view.animation.AnimationUtils.loadInterpolator(r6, r3)
            r4 = 2130772023(0x7f010037, float:1.7147153E38)
            android.view.animation.Interpolator r6 = android.view.animation.AnimationUtils.loadInterpolator(r6, r4)
            r4 = 4
            android.view.animation.Interpolator[] r4 = new android.view.animation.Interpolator[r4]
            r4[r1] = r7
            r7 = 1
            r4[r7] = r2
            r4[r0] = r3
            r7 = 3
            r4[r7] = r6
            r5.f77733e = r4
            return
    }

    @Override // p442vf.i
    public final void a() {
            r0 = this;
            android.animation.ObjectAnimator r0 = r0.f77731c
            if (r0 == 0) goto L7
            r0.cancel()
        L7:
            return
    }

    @Override // p442vf.i
    public final void b() {
            r0 = this;
            r0.g()
            return
    }

    @Override // p442vf.i
    public final void c(vf.b.c r1) {
            r0 = this;
            r0.f77738j = r1
            return
    }

    @Override // p442vf.i
    public final void d() {
            r5 = this;
            android.animation.ObjectAnimator r0 = r5.f77732d
            if (r0 == 0) goto L39
            boolean r0 = r0.isRunning()
            if (r0 == 0) goto Lb
            goto L39
        Lb:
            r5.a()
            vf.j r0 = r5.f77710a
            boolean r0 = r0.isVisible()
            if (r0 == 0) goto L39
            android.animation.ObjectAnimator r0 = r5.f77732d
            float r1 = r5.f77737i
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 2
            float[] r3 = new float[r3]
            r4 = 0
            r3[r4] = r1
            r1 = 1
            r3[r1] = r2
            r0.setFloatValues(r3)
            android.animation.ObjectAnimator r0 = r5.f77732d
            float r1 = r5.f77737i
            float r2 = r2 - r1
            r1 = 1155596288(0x44e10000, float:1800.0)
            float r2 = r2 * r1
            long r1 = (long) r2
            r0.setDuration(r1)
            android.animation.ObjectAnimator r5 = r5.f77732d
            r5.start()
        L39:
            return
    }

    @Override // p442vf.i
    public final void e() {
            r7 = this;
            android.animation.ObjectAnimator r0 = r7.f77731c
            vf.p$a r1 = p442vf.p.f77730m
            r2 = 0
            r3 = 1800(0x708, double:8.893E-321)
            if (r0 != 0) goto L2d
            r0 = 2
            float[] r0 = new float[r0]
            r0 = {x005a: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r7, r1, r0)
            r7.f77731c = r0
            r0.setDuration(r3)
            android.animation.ObjectAnimator r0 = r7.f77731c
            r0.setInterpolator(r2)
            android.animation.ObjectAnimator r0 = r7.f77731c
            r5 = -1
            r0.setRepeatCount(r5)
            android.animation.ObjectAnimator r0 = r7.f77731c
            vf.n r5 = new vf.n
            r5.<init>(r7)
            r0.addListener(r5)
        L2d:
            android.animation.ObjectAnimator r0 = r7.f77732d
            if (r0 != 0) goto L51
            r0 = 1
            float[] r0 = new float[r0]
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = 0
            r0[r6] = r5
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r7, r1, r0)
            r7.f77732d = r0
            r0.setDuration(r3)
            android.animation.ObjectAnimator r0 = r7.f77732d
            r0.setInterpolator(r2)
            android.animation.ObjectAnimator r0 = r7.f77732d
            vf.o r1 = new vf.o
            r1.<init>(r7)
            r0.addListener(r1)
        L51:
            r7.g()
            android.animation.ObjectAnimator r7 = r7.f77731c
            r7.start()
            return
    }

    @Override // p442vf.i
    public final void f() {
            r1 = this;
            r0 = 0
            r1.f77738j = r0
            return
    }

    public final void g() {
            r4 = this;
            r0 = 0
            r4.f77735g = r0
            java.util.ArrayList r1 = r4.f77711b
            java.util.Iterator r1 = r1.iterator()
        L9:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1e
            java.lang.Object r2 = r1.next()
            vf.h$a r2 = (vf.h.a) r2
            vf.q r3 = r4.f77734f
            int[] r3 = r3.f77682c
            r3 = r3[r0]
            r2.f77708c = r3
            goto L9
        L1e:
            return
    }
}
