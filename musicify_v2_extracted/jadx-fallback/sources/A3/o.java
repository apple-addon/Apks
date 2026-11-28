package A3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o implements A3.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public A3.l.a f251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public A3.l.a f252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public A3.l.a f253g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public A3.l.a f254h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f255i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public A3.n f256j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.nio.ByteBuffer f257k;
    public java.nio.ByteBuffer l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f258m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f259n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f260o;

    @Override // A3.l
    public final A3.l.a a(A3.l.a r4) throws A3.l.c {
            r3 = this;
            r0 = 2
            int r1 = r4.f205c
            if (r1 == r0) goto Lf
            r0 = 4
            if (r1 != r0) goto L9
            goto Lf
        L9:
            A3.l$c r3 = new A3.l$c
            r3.<init>(r4)
            throw r3
        Lf:
            int r0 = r3.f248b
            r2 = -1
            if (r0 != r2) goto L16
            int r0 = r4.f203a
        L16:
            r3.f251e = r4
            A3.l$a r2 = new A3.l$a
            int r4 = r4.f204b
            r2.<init>(r0, r4, r1)
            r3.f252f = r2
            r4 = 1
            r3.f255i = r4
            return r2
    }

    @Override // A3.l
    public final long b(long r12) {
            r11 = this;
            long r0 = r11.f259n
            r2 = 1024(0x400, double:5.06E-321)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L43
            long r0 = r11.f258m
            A3.n r2 = r11.f256j
            r2.getClass()
            int r3 = r2.f225j
            int r4 = r2.f217b
            int r3 = r3 * r4
            A3.n$b<?> r2 = r2.f224i
            int r2 = r2.q()
            int r2 = r2 * r3
            long r2 = (long) r2
            long r8 = r0 - r2
            A3.l$a r0 = r11.f254h
            int r0 = r0.f203a
            A3.l$a r1 = r11.f253g
            int r1 = r1.f203a
            if (r0 != r1) goto L32
            long r6 = r11.f259n
            java.math.RoundingMode r10 = java.math.RoundingMode.DOWN
            r4 = r12
            long r11 = C3.d0.V(r4, r6, r8, r10)
            return r11
        L32:
            r4 = r12
            long r11 = r11.f259n
            long r1 = (long) r1
            long r2 = r11 * r1
            long r11 = (long) r0
            long r8 = r8 * r11
            java.math.RoundingMode r6 = java.math.RoundingMode.DOWN
            r0 = r4
            r4 = r8
            long r11 = C3.d0.V(r0, r2, r4, r6)
            return r11
        L43:
            r4 = r12
            double r12 = (double) r4
            float r11 = r11.f249c
            double r0 = (double) r11
            double r12 = r12 / r0
            long r11 = (long) r12
            return r11
    }

    @Override // A3.l
    public final void c(A3.l.b r11) {
            r10 = this;
            boolean r11 = r10.isActive()
            r0 = 0
            if (r11 == 0) goto L49
            A3.l$a r11 = r10.f251e
            r10.f253g = r11
            A3.l$a r1 = r10.f252f
            r10.f254h = r1
            boolean r2 = r10.f255i
            if (r2 == 0) goto L2e
            A3.n r3 = new A3.n
            int r4 = r11.f203a
            float r6 = r10.f249c
            float r7 = r10.f250d
            int r8 = r1.f203a
            int r1 = r11.f205c
            r2 = 4
            if (r1 != r2) goto L25
            r1 = 1
            r9 = r1
            goto L26
        L25:
            r9 = r0
        L26:
            int r5 = r11.f204b
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10.f256j = r3
            goto L49
        L2e:
            A3.n r11 = r10.f256j
            if (r11 == 0) goto L49
            r11.f225j = r0
            r11.f226k = r0
            r11.l = r0
            r11.f227m = r0
            r11.f228n = r0
            r11.f229o = r0
            r11.f230p = r0
            r1 = 0
            r11.f231q = r1
            A3.n$b<?> r11 = r11.f224i
            r11.flush()
        L49:
            java.nio.ByteBuffer r11 = A3.l.f201a
            r10.l = r11
            r1 = 0
            r10.f258m = r1
            r10.f259n = r1
            r10.f260o = r0
            return
    }

    @Override // A3.l
    public final java.nio.ByteBuffer getOutput() {
            r8 = this;
            A3.n r0 = r8.f256j
            if (r0 == 0) goto L7b
            int r1 = r0.f226k
            r2 = 0
            r3 = 1
            if (r1 < 0) goto Lc
            r1 = r3
            goto Ld
        Lc:
            r1 = r2
        Ld:
            F3.m.y(r1)
            int r1 = r0.f226k
            int r4 = r0.f217b
            int r1 = r1 * r4
            A3.n$b<?> r5 = r0.f224i
            int r6 = r5.q()
            int r6 = r6 * r1
            if (r6 <= 0) goto L7b
            java.nio.ByteBuffer r1 = r8.f257k
            int r1 = r1.capacity()
            if (r1 >= r6) goto L35
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocateDirect(r6)
            java.nio.ByteOrder r7 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r1 = r1.order(r7)
            r8.f257k = r1
            goto L3a
        L35:
            java.nio.ByteBuffer r1 = r8.f257k
            r1.clear()
        L3a:
            java.nio.ByteBuffer r1 = r8.f257k
            int r7 = r0.f226k
            if (r7 < 0) goto L41
            goto L42
        L41:
            r3 = r2
        L42:
            F3.m.y(r3)
            int r3 = r1.remaining()
            int r7 = r5.q()
            int r7 = r7 * r4
            int r3 = r3 / r7
            int r7 = r0.f226k
            int r3 = java.lang.Math.min(r3, r7)
            r5.b(r3, r1)
            int r1 = r0.f226k
            int r1 = r1 - r3
            r0.f226k = r1
            java.lang.Object r1 = r5.n()
            int r3 = r3 * r4
            java.lang.Object r5 = r5.n()
            int r0 = r0.f226k
            int r0 = r0 * r4
            java.lang.System.arraycopy(r1, r3, r5, r2, r0)
            java.nio.ByteBuffer r0 = r8.f257k
            r0.flip()
            long r0 = r8.f259n
            long r2 = (long) r6
            long r0 = r0 + r2
            r8.f259n = r0
            java.nio.ByteBuffer r0 = r8.f257k
            r8.l = r0
        L7b:
            java.nio.ByteBuffer r0 = r8.l
            java.nio.ByteBuffer r1 = A3.l.f201a
            r8.l = r1
            return r0
    }

    @Override // A3.l
    public final boolean isActive() {
            r3 = this;
            A3.l$a r0 = r3.f252f
            int r0 = r0.f203a
            r1 = -1
            if (r0 == r1) goto L2f
            float r0 = r3.f249c
            r1 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            r2 = 953267991(0x38d1b717, float:1.0E-4)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L2d
            float r0 = r3.f250d
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L2d
            A3.l$a r0 = r3.f252f
            int r0 = r0.f203a
            A3.l$a r3 = r3.f251e
            int r3 = r3.f203a
            if (r0 != r3) goto L2d
            goto L2f
        L2d:
            r3 = 1
            return r3
        L2f:
            r3 = 0
            return r3
    }

    @Override // A3.l
    public final boolean isEnded() {
            r4 = this;
            boolean r0 = r4.f260o
            r1 = 0
            if (r0 == 0) goto L23
            A3.n r4 = r4.f256j
            r0 = 1
            if (r4 == 0) goto L22
            int r2 = r4.f226k
            if (r2 < 0) goto L10
            r2 = r0
            goto L11
        L10:
            r2 = r1
        L11:
            F3.m.y(r2)
            int r2 = r4.f226k
            int r3 = r4.f217b
            int r2 = r2 * r3
            A3.n$b<?> r4 = r4.f224i
            int r4 = r4.q()
            int r4 = r4 * r2
            if (r4 != 0) goto L23
        L22:
            return r0
        L23:
            return r1
    }

    @Override // A3.l
    public final void queueEndOfStream() {
            r11 = this;
            A3.n r0 = r11.f256j
            if (r0 == 0) goto L55
            int r1 = r0.f225j
            float r2 = r0.f218c
            float r3 = r0.f219d
            float r2 = r2 / r3
            double r4 = (double) r2
            float r2 = r0.f220e
            float r2 = r2 * r3
            double r2 = (double) r2
            int r6 = r0.f229o
            int r7 = r1 - r6
            int r8 = r0.f226k
            double r9 = (double) r7
            double r9 = r9 / r4
            double r4 = (double) r6
            double r9 = r9 + r4
            double r4 = r0.f231q
            double r9 = r9 + r4
            int r4 = r0.l
            double r4 = (double) r4
            double r9 = r9 + r4
            double r9 = r9 / r2
            r2 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r9 = r9 + r2
            int r2 = (int) r9
            int r8 = r8 + r2
            r2 = 0
            r0.f231q = r2
            int r2 = r0.f223h
            int r2 = r2 * 2
            int r3 = r2 + r1
            A3.n$b<?> r4 = r0.f224i
            r4.i(r3)
            int r3 = r0.f217b
            int r1 = r1 * r3
            r4.c(r1, r2)
            int r1 = r0.f225j
            int r2 = r2 + r1
            r0.f225j = r2
            r0.b()
            int r1 = r0.f226k
            r2 = 0
            if (r1 <= r8) goto L4f
            int r1 = java.lang.Math.max(r8, r2)
            r0.f226k = r1
        L4f:
            r0.f225j = r2
            r0.f229o = r2
            r0.l = r2
        L55:
            r0 = 1
            r11.f260o = r0
            return
    }

    @Override // A3.l
    public final void queueInput(java.nio.ByteBuffer r7) {
            r6 = this;
            boolean r0 = r7.hasRemaining()
            if (r0 != 0) goto L7
            return
        L7:
            A3.n r0 = r6.f256j
            r0.getClass()
            int r1 = r7.remaining()
            long r2 = r6.f258m
            long r4 = (long) r1
            long r2 = r2 + r4
            r6.f258m = r2
            int r6 = r7.remaining()
            A3.n$b<?> r1 = r0.f224i
            int r2 = r1.q()
            int r3 = r0.f217b
            int r2 = r2 * r3
            int r2 = r6 / r2
            r1.i(r2)
            r1.a(r6, r7)
            int r6 = r0.f225j
            int r6 = r6 + r2
            r0.f225j = r6
            r0.b()
            return
    }

    @Override // A3.l
    public final void reset() {
            r3 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r3.f249c = r0
            r3.f250d = r0
            A3.l$a r0 = A3.l.a.f202e
            r3.f251e = r0
            r3.f252f = r0
            r3.f253g = r0
            r3.f254h = r0
            java.nio.ByteBuffer r0 = A3.l.f201a
            r3.f257k = r0
            r3.l = r0
            r0 = -1
            r3.f248b = r0
            r0 = 0
            r3.f255i = r0
            r1 = 0
            r3.f256j = r1
            r1 = 0
            r3.f258m = r1
            r3.f259n = r1
            r3.f260o = r0
            return
    }
}
