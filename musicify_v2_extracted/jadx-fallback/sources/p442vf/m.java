package p442vf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends p442vf.i<android.animation.ObjectAnimator> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final vf.m.a f77720i = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.animation.ObjectAnimator f77721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p293o3.b f77722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p442vf.q f77723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f77724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f77725g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f77726h;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.util.Property<p442vf.m, java.lang.Float> {
        @Override // android.util.Property
        public final java.lang.Float get(p442vf.m r1) {
                r0 = this;
                vf.m r1 = (p442vf.m) r1
                float r0 = r1.f77726h
                java.lang.Float r0 = java.lang.Float.valueOf(r0)
                return r0
        }

        @Override // android.util.Property
        public final void set(p442vf.m r7, java.lang.Float r8) {
                r6 = this;
                vf.m r7 = (p442vf.m) r7
                java.lang.Float r8 = (java.lang.Float) r8
                float r6 = r8.floatValue()
                r7.f77726h = r6
                r8 = 1134985216(0x43a68000, float:333.0)
                float r6 = r6 * r8
                int r6 = (int) r6
                java.util.ArrayList r8 = r7.f77711b
                r0 = 0
                java.lang.Object r1 = r8.get(r0)
                vf.h$a r1 = (vf.h.a) r1
                r2 = 0
                r1.f77706a = r2
                float r6 = (float) r6
                r1 = 667(0x29b, float:9.35E-43)
                float r1 = (float) r1
                float r6 = r6 / r1
                java.lang.Object r1 = r8.get(r0)
                vf.h$a r1 = (vf.h.a) r1
                r2 = 1
                java.lang.Object r3 = r8.get(r2)
                vf.h$a r3 = (vf.h.a) r3
                o3.b r4 = r7.f77722d
                float r5 = r4.getInterpolation(r6)
                r3.f77706a = r5
                r1.f77707b = r5
                r1 = 1056939455(0x3eff9dbf, float:0.49925038)
                float r6 = r6 + r1
                java.lang.Object r1 = r8.get(r2)
                vf.h$a r1 = (vf.h.a) r1
                r3 = 2
                java.lang.Object r5 = r8.get(r3)
                vf.h$a r5 = (vf.h.a) r5
                float r6 = r4.getInterpolation(r6)
                r5.f77706a = r6
                r1.f77707b = r6
                java.lang.Object r6 = r8.get(r3)
                vf.h$a r6 = (vf.h.a) r6
                r1 = 1065353216(0x3f800000, float:1.0)
                r6.f77707b = r1
                boolean r6 = r7.f77725g
                if (r6 == 0) goto L9c
                java.lang.Object r6 = r8.get(r2)
                vf.h$a r6 = (vf.h.a) r6
                float r6 = r6.f77707b
                int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                if (r6 >= 0) goto L9c
                java.lang.Object r6 = r8.get(r3)
                vf.h$a r6 = (vf.h.a) r6
                java.lang.Object r1 = r8.get(r2)
                vf.h$a r1 = (vf.h.a) r1
                int r1 = r1.f77708c
                r6.f77708c = r1
                java.lang.Object r6 = r8.get(r2)
                vf.h$a r6 = (vf.h.a) r6
                java.lang.Object r1 = r8.get(r0)
                vf.h$a r1 = (vf.h.a) r1
                int r1 = r1.f77708c
                r6.f77708c = r1
                java.lang.Object r6 = r8.get(r0)
                vf.h$a r6 = (vf.h.a) r6
                vf.q r8 = r7.f77723e
                int[] r8 = r8.f77682c
                int r1 = r7.f77724f
                r8 = r8[r1]
                r6.f77708c = r8
                r7.f77725g = r0
            L9c:
                vf.j r6 = r7.f77710a
                r6.invalidateSelf()
                return
        }
    }

    static {
            vf.m$a r0 = new vf.m$a
            java.lang.Class<java.lang.Float> r1 = java.lang.Float.class
            java.lang.String r2 = "animationFraction"
            r0.<init>(r1, r2)
            p442vf.m.f77720i = r0
            return
    }

    public m(p442vf.q r2) {
            r1 = this;
            r0 = 3
            r1.<init>(r0)
            r0 = 1
            r1.f77724f = r0
            r1.f77723e = r2
            o3.b r2 = new o3.b
            r2.<init>()
            r1.f77722d = r2
            return
    }

    @Override // p442vf.i
    public final void a() {
            r0 = this;
            android.animation.ObjectAnimator r0 = r0.f77721c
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
            return
    }

    @Override // p442vf.i
    public final void d() {
            r0 = this;
            return
    }

    @Override // p442vf.i
    public final void e() {
            r3 = this;
            android.animation.ObjectAnimator r0 = r3.f77721c
            if (r0 != 0) goto L2d
            r0 = 2
            float[] r0 = new float[r0]
            r0 = {x0036: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            vf.m$a r1 = p442vf.m.f77720i
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r3, r1, r0)
            r3.f77721c = r0
            r1 = 333(0x14d, double:1.645E-321)
            r0.setDuration(r1)
            android.animation.ObjectAnimator r0 = r3.f77721c
            r1 = 0
            r0.setInterpolator(r1)
            android.animation.ObjectAnimator r0 = r3.f77721c
            r1 = -1
            r0.setRepeatCount(r1)
            android.animation.ObjectAnimator r0 = r3.f77721c
            vf.l r1 = new vf.l
            r1.<init>(r3)
            r0.addListener(r1)
        L2d:
            r3.g()
            android.animation.ObjectAnimator r3 = r3.f77721c
            r3.start()
            return
    }

    @Override // p442vf.i
    public final void f() {
            r0 = this;
            return
    }

    public final void g() {
            r5 = this;
            r0 = 1
            r5.f77725g = r0
            r5.f77724f = r0
            java.util.ArrayList r0 = r5.f77711b
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L27
            java.lang.Object r1 = r0.next()
            vf.h$a r1 = (vf.h.a) r1
            vf.q r2 = r5.f77723e
            int[] r3 = r2.f77682c
            r4 = 0
            r3 = r3[r4]
            r1.f77708c = r3
            int r2 = r2.f77686g
            int r2 = r2 / 2
            r1.f77709d = r2
            goto Lb
        L27:
            return
    }
}
