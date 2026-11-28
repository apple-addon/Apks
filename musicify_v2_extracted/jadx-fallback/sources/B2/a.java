package B2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements android.view.View.OnTouchListener {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final int f784Q = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f785H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f786L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f787M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B2.a.C0010a f788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.view.animation.AccelerateInterpolator f789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.widget.ListView f790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public B2.a.b f791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f794g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f795h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f796j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float[] f797k;
    public final float[] l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f798x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f799y;

    /* JADX INFO: renamed from: B2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0010a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f802c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f803d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f804e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f805f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f806g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f807h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f808i;

        public final float a(long r9) {
                r8 = this;
                long r0 = r8.f804e
                int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                r3 = 0
                if (r2 >= 0) goto L8
                return r3
            L8:
                long r4 = r8.f806g
                r6 = 0
                int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                r6 = 1065353216(0x3f800000, float:1.0)
                if (r2 < 0) goto L28
                int r2 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
                if (r2 >= 0) goto L17
                goto L28
            L17:
                long r9 = r9 - r4
                float r0 = r8.f807h
                float r1 = r6 - r0
                float r9 = (float) r9
                int r8 = r8.f808i
                float r8 = (float) r8
                float r9 = r9 / r8
                float r8 = B2.a.b(r9, r3, r6)
                float r8 = r8 * r0
                float r8 = r8 + r1
                return r8
            L28:
                long r9 = r9 - r0
                float r9 = (float) r9
                int r8 = r8.f800a
                float r8 = (float) r8
                float r9 = r9 / r8
                float r8 = B2.a.b(r9, r3, r6)
                r9 = 1056964608(0x3f000000, float:0.5)
                float r8 = r8 * r9
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ B2.a f809a;

        public b(B2.a r1) {
                r0 = this;
                r0.<init>()
                r0.f809a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r17 = this;
                r0 = r17
                B2.a r1 = r0.f809a
                boolean r2 = r1.f786L
                if (r2 != 0) goto L9
                return
            L9:
                boolean r2 = r1.f799y
                B2.a$a r3 = r1.f788a
                r4 = 0
                if (r2 == 0) goto L22
                r1.f799y = r4
                long r5 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
                r3.f804e = r5
                r7 = -1
                r3.f806g = r7
                r3.f805f = r5
                r2 = 1056964608(0x3f000000, float:0.5)
                r3.f807h = r2
            L22:
                long r5 = r3.f806g
                r7 = 0
                int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r2 <= 0) goto L39
                long r5 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
                long r9 = r3.f806g
                int r2 = r3.f808i
                long r11 = (long) r2
                long r9 = r9 + r11
                int r2 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
                if (r2 <= 0) goto L39
                goto L3f
            L39:
                boolean r2 = r1.e()
                if (r2 != 0) goto L42
            L3f:
                r1.f786L = r4
                return
            L42:
                boolean r2 = r1.f785H
                android.widget.ListView r5 = r1.f790c
                if (r2 == 0) goto L5e
                r1.f785H = r4
                long r9 = android.os.SystemClock.uptimeMillis()
                r15 = 0
                r16 = 0
                r13 = 3
                r14 = 0
                r11 = r9
                android.view.MotionEvent r2 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
                r5.onTouchEvent(r2)
                r2.recycle()
            L5e:
                long r9 = r3.f805f
                int r2 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
                if (r2 == 0) goto L8d
                long r6 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
                float r2 = r3.a(r6)
                r4 = -1065353216(0xffffffffc0800000, float:-4.0)
                float r4 = r4 * r2
                float r4 = r4 * r2
                r8 = 1082130432(0x40800000, float:4.0)
                float r2 = r2 * r8
                float r2 = r2 + r4
                long r8 = r3.f805f
                long r8 = r6 - r8
                r3.f805f = r6
                float r4 = (float) r8
                float r4 = r4 * r2
                float r2 = r3.f803d
                float r4 = r4 * r2
                int r2 = (int) r4
                B2.c r1 = (B2.c) r1
                q.G r1 = r1.f810T
                r1.scrollListBy(r2)
                java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
                r5.postOnAnimation(r0)
                return
            L8d:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.String r1 = "Cannot compute scroll delta before calling start()"
                r0.<init>(r1)
                throw r0
        }
    }

    static {
            int r0 = android.view.ViewConfiguration.getTapTimeout()
            B2.a.f784Q = r0
            return
    }

    public a(android.widget.ListView r12) {
            r11 = this;
            r0 = 2
            r11.<init>()
            B2.a$a r1 = new B2.a$a
            r1.<init>()
            r2 = -9223372036854775808
            r1.f804e = r2
            r2 = -1
            r1.f806g = r2
            r2 = 0
            r1.f805f = r2
            r11.f788a = r1
            android.view.animation.AccelerateInterpolator r2 = new android.view.animation.AccelerateInterpolator
            r2.<init>()
            r11.f789b = r2
            float[] r2 = new float[r0]
            r2 = {x008e: FILL_ARRAY_DATA , data: [0, 0} // fill-array
            r11.f792e = r2
            r3 = 2139095039(0x7f7fffff, float:3.4028235E38)
            float[] r4 = new float[r0]
            r4 = {x0096: FILL_ARRAY_DATA , data: [2139095039, 2139095039} // fill-array
            r11.f793f = r4
            float[] r5 = new float[r0]
            r5 = {x009e: FILL_ARRAY_DATA , data: [0, 0} // fill-array
            r11.f796j = r5
            float[] r6 = new float[r0]
            r6 = {x00a6: FILL_ARRAY_DATA , data: [0, 0} // fill-array
            r11.f797k = r6
            float[] r0 = new float[r0]
            r0 = {x00ae: FILL_ARRAY_DATA , data: [2139095039, 2139095039} // fill-array
            r11.l = r0
            r11.f790c = r12
            android.content.res.Resources r12 = android.content.res.Resources.getSystem()
            android.util.DisplayMetrics r12 = r12.getDisplayMetrics()
            float r12 = r12.density
            r7 = 1153753088(0x44c4e000, float:1575.0)
            float r7 = r7 * r12
            r8 = 1056964608(0x3f000000, float:0.5)
            float r7 = r7 + r8
            int r7 = (int) r7
            r9 = 1134395392(0x439d8000, float:315.0)
            float r12 = r12 * r9
            float r12 = r12 + r8
            int r12 = (int) r12
            float r7 = (float) r7
            r8 = 1148846080(0x447a0000, float:1000.0)
            float r7 = r7 / r8
            r9 = 0
            r0[r9] = r7
            r10 = 1
            r0[r10] = r7
            float r12 = (float) r12
            float r12 = r12 / r8
            r6[r9] = r12
            r6[r10] = r12
            r11.f794g = r10
            r4[r9] = r3
            r4[r10] = r3
            r12 = 1045220557(0x3e4ccccd, float:0.2)
            r2[r9] = r12
            r2[r10] = r12
            r12 = 981668463(0x3a83126f, float:0.001)
            r5[r9] = r12
            r5[r10] = r12
            int r12 = B2.a.f784Q
            r11.f795h = r12
            r11 = 500(0x1f4, float:7.0E-43)
            r1.f800a = r11
            r1.f801b = r11
            return
    }

    public static float b(float r1, float r2, float r3) {
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L5
            return r3
        L5:
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 >= 0) goto La
            return r2
        La:
            return r1
    }

    public final float a(int r4, float r5, float r6, float r7) {
            r3 = this;
            float[] r0 = r3.f792e
            r0 = r0[r4]
            float[] r1 = r3.f793f
            r1 = r1[r4]
            float r0 = r0 * r6
            r2 = 0
            float r0 = b(r0, r2, r1)
            float r1 = r3.c(r5, r0)
            float r6 = r6 - r5
            float r5 = r3.c(r6, r0)
            float r5 = r5 - r1
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            android.view.animation.AccelerateInterpolator r0 = r3.f789b
            if (r6 >= 0) goto L25
            float r5 = -r5
            float r5 = r0.getInterpolation(r5)
            float r5 = -r5
            goto L2d
        L25:
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 <= 0) goto L36
            float r5 = r0.getInterpolation(r5)
        L2d:
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r5 = b(r5, r6, r0)
            goto L37
        L36:
            r5 = r2
        L37:
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 != 0) goto L3c
            return r2
        L3c:
            float[] r0 = r3.f796j
            r0 = r0[r4]
            float[] r1 = r3.f797k
            r1 = r1[r4]
            float[] r3 = r3.l
            r3 = r3[r4]
            float r0 = r0 * r7
            if (r6 <= 0) goto L51
            float r5 = r5 * r0
            float r3 = b(r5, r1, r3)
            return r3
        L51:
            float r4 = -r5
            float r4 = r4 * r0
            float r3 = b(r4, r1, r3)
            float r3 = -r3
            return r3
    }

    public final float c(float r6, float r7) {
            r5 = this;
            r0 = 0
            int r1 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r1 != 0) goto L6
            goto L2c
        L6:
            int r1 = r5.f794g
            r2 = 1
            if (r1 == 0) goto L18
            if (r1 == r2) goto L18
            r5 = 2
            if (r1 == r5) goto L11
            goto L2c
        L11:
            int r5 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r5 >= 0) goto L2c
            float r5 = -r7
            float r6 = r6 / r5
            return r6
        L18:
            int r3 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r3 >= 0) goto L2c
            int r3 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r3 < 0) goto L25
            float r6 = r6 / r7
            float r4 = r4 - r6
            return r4
        L25:
            boolean r5 = r5.f786L
            if (r5 == 0) goto L2c
            if (r1 != r2) goto L2c
            return r4
        L2c:
            return r0
    }

    public final void d() {
            r6 = this;
            boolean r0 = r6.f799y
            r1 = 0
            if (r0 == 0) goto L8
            r6.f786L = r1
            return
        L8:
            B2.a$a r6 = r6.f788a
            long r2 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
            long r4 = r6.f804e
            long r4 = r2 - r4
            int r0 = (int) r4
            int r4 = r6.f801b
            if (r0 <= r4) goto L19
            r1 = r4
            goto L1d
        L19:
            if (r0 >= 0) goto L1c
            goto L1d
        L1c:
            r1 = r0
        L1d:
            r6.f808i = r1
            float r0 = r6.a(r2)
            r6.f807h = r0
            r6.f806g = r2
            return
    }

    public final boolean e() {
            r7 = this;
            B2.a$a r0 = r7.f788a
            float r1 = r0.f803d
            float r2 = java.lang.Math.abs(r1)
            float r1 = r1 / r2
            int r1 = (int) r1
            float r0 = r0.f802c
            java.lang.Math.abs(r0)
            r0 = 0
            if (r1 == 0) goto L4c
            B2.c r7 = (B2.c) r7
            q.G r7 = r7.f810T
            int r2 = r7.getCount()
            if (r2 != 0) goto L1d
            goto L4c
        L1d:
            int r3 = r7.getChildCount()
            int r4 = r7.getFirstVisiblePosition()
            int r5 = r4 + r3
            r6 = 1
            if (r1 <= 0) goto L3c
            if (r5 < r2) goto L4b
            int r3 = r3 - r6
            android.view.View r1 = r7.getChildAt(r3)
            int r1 = r1.getBottom()
            int r7 = r7.getHeight()
            if (r1 > r7) goto L4b
            goto L4c
        L3c:
            if (r1 >= 0) goto L4c
            if (r4 > 0) goto L4b
            android.view.View r7 = r7.getChildAt(r0)
            int r7 = r7.getTop()
            if (r7 < 0) goto L4b
            goto L4c
        L4b:
            return r6
        L4c:
            return r0
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
            r7 = this;
            boolean r0 = r7.f787M
            r1 = 0
            if (r0 != 0) goto L7
            goto L7c
        L7:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            r3 = 2
            if (r0 == r3) goto L1f
            r8 = 3
            if (r0 == r8) goto L17
            goto L7c
        L17:
            r7.d()
            return r1
        L1b:
            r7.f785H = r2
            r7.f798x = r1
        L1f:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            android.widget.ListView r4 = r7.f790c
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.a(r1, r0, r3, r5)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.a(r2, r9, r8, r3)
            B2.a$a r9 = r7.f788a
            r9.f802c = r0
            r9.f803d = r8
            boolean r8 = r7.f786L
            if (r8 != 0) goto L7c
            boolean r8 = r7.e()
            if (r8 == 0) goto L7c
            B2.a$b r8 = r7.f791d
            if (r8 != 0) goto L60
            B2.a$b r8 = new B2.a$b
            r8.<init>(r7)
            r7.f791d = r8
        L60:
            r7.f786L = r2
            r7.f799y = r2
            boolean r8 = r7.f798x
            if (r8 != 0) goto L75
            int r8 = r7.f795h
            if (r8 <= 0) goto L75
            B2.a$b r9 = r7.f791d
            long r5 = (long) r8
            java.util.WeakHashMap<android.view.View, x2.Q> r8 = p468x2.E.f82782a
            r4.postOnAnimationDelayed(r9, r5)
            goto L7a
        L75:
            B2.a$b r8 = r7.f791d
            r8.run()
        L7a:
            r7.f798x = r2
        L7c:
            return r1
    }
}
