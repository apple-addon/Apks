package Q2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends Q2.b<Q2.d> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Q2.e f15643s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f15644t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f15645u;

    public d(Q2.c r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.f15643s = r1
            r1 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r0.f15644t = r1
            r1 = 0
            r0.f15645u = r1
            return
    }

    public d(p082de.AbstractC4927f r1, java.lang.Object r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r1 = 0
            r0.f15643s = r1
            r1 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r0.f15644t = r1
            r1 = 0
            r0.f15645u = r1
            return
    }

    public final void e() {
            r4 = this;
            Q2.e r0 = r4.f15643s
            double r0 = r0.f15647b
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L24
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            if (r0 != r1) goto L1c
            boolean r0 = r4.f15633f
            if (r0 == 0) goto L1b
            r0 = 1
            r4.f15645u = r0
        L1b:
            return
        L1c:
            android.util.AndroidRuntimeException r4 = new android.util.AndroidRuntimeException
            java.lang.String r0 = "Animations may only be started on the main thread"
            r4.<init>(r0)
            throw r4
        L24:
            java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Spring animations can only come to an end when there is damping"
            r4.<init>(r0)
            throw r4
    }

    public final void f() {
            r5 = this;
            Q2.e r0 = r5.f15643s
            if (r0 == 0) goto Lb8
            double r1 = r0.f15654i
            float r1 = (float) r1
            double r1 = (double) r1
            float r3 = r5.f15634g
            double r3 = (double) r3
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 > 0) goto Lb0
            float r3 = r5.f15635h
            double r3 = (double) r3
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 < 0) goto La8
            float r1 = r5.f15637j
            r2 = 1061158912(0x3f400000, float:0.75)
            float r1 = r1 * r2
            double r1 = (double) r1
            double r1 = java.lang.Math.abs(r1)
            r0.f15649d = r1
            r3 = 4633992910331707392(0x404f400000000000, double:62.5)
            double r1 = r1 * r3
            r0.f15650e = r1
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            if (r0 != r1) goto La0
            boolean r0 = r5.f15633f
            if (r0 != 0) goto L9f
            if (r0 != 0) goto L9f
            r0 = 1
            r5.f15633f = r0
            boolean r0 = r5.f15630c
            if (r0 != 0) goto L4b
            de.f r0 = r5.f15632e
            java.lang.Object r1 = r5.f15631d
            float r0 = r0.W0(r1)
            r5.f15629b = r0
        L4b:
            float r0 = r5.f15629b
            float r1 = r5.f15634g
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 > 0) goto L97
            float r1 = r5.f15635h
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L97
            java.lang.ThreadLocal<Q2.a> r0 = Q2.a.f15611f
            java.lang.Object r1 = r0.get()
            if (r1 != 0) goto L69
            Q2.a r1 = new Q2.a
            r1.<init>()
            r0.set(r1)
        L69:
            java.lang.Object r0 = r0.get()
            Q2.a r0 = (Q2.a) r0
            java.util.ArrayList<Q2.a$b> r1 = r0.f15613b
            int r2 = r1.size()
            if (r2 != 0) goto L8d
            Q2.a$d r2 = r0.f15615d
            if (r2 != 0) goto L84
            Q2.a$d r2 = new Q2.a$d
            Q2.a$a r3 = r0.f15614c
            r2.<init>(r3)
            r0.f15615d = r2
        L84:
            Q2.a$d r0 = r0.f15615d
            Q2.a$d$a r2 = r0.f15620c
            android.view.Choreographer r0 = r0.f15619b
            r0.postFrameCallback(r2)
        L8d:
            boolean r0 = r1.contains(r5)
            if (r0 != 0) goto L9f
            r1.add(r5)
            return
        L97:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Starting value need to be in between min value and max value"
            r5.<init>(r0)
            throw r5
        L9f:
            return
        La0:
            android.util.AndroidRuntimeException r5 = new android.util.AndroidRuntimeException
            java.lang.String r0 = "Animations may only be started on the main thread"
            r5.<init>(r0)
            throw r5
        La8:
            java.lang.UnsupportedOperationException r5 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Final position of the spring cannot be less than the min value."
            r5.<init>(r0)
            throw r5
        Lb0:
            java.lang.UnsupportedOperationException r5 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Final position of the spring cannot be greater than the max value."
            r5.<init>(r0)
            throw r5
        Lb8:
            java.lang.UnsupportedOperationException r5 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Incomplete SpringAnimation: Either final position or a spring force needs to be set."
            r5.<init>(r0)
            throw r5
    }
}
