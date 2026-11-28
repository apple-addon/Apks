package androidx.recyclerview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o implements java.lang.Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.ThreadLocal<androidx.recyclerview.widget.o> f33515e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.recyclerview.widget.o.a f33516f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList<androidx.recyclerview.widget.RecyclerView> f33517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f33518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f33519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList<androidx.recyclerview.widget.o.c> f33520d;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.util.Comparator<androidx.recyclerview.widget.o.c> {
        @Override // java.util.Comparator
        public final int compare(androidx.recyclerview.widget.o.c r5, androidx.recyclerview.widget.o.c r6) {
                r4 = this;
                androidx.recyclerview.widget.o$c r5 = (androidx.recyclerview.widget.o.c) r5
                androidx.recyclerview.widget.o$c r6 = (androidx.recyclerview.widget.o.c) r6
                androidx.recyclerview.widget.RecyclerView r4 = r5.f33528d
                r0 = 0
                r1 = 1
                if (r4 != 0) goto Lc
                r2 = r1
                goto Ld
            Lc:
                r2 = r0
            Ld:
                androidx.recyclerview.widget.RecyclerView r3 = r6.f33528d
                if (r3 != 0) goto L13
                r3 = r1
                goto L14
            L13:
                r3 = r0
            L14:
                if (r2 == r3) goto L19
                if (r4 != 0) goto L21
                goto L23
            L19:
                boolean r4 = r5.f33525a
                boolean r2 = r6.f33525a
                if (r4 == r2) goto L24
                if (r4 == 0) goto L23
            L21:
                r4 = -1
                return r4
            L23:
                return r1
            L24:
                int r4 = r6.f33526b
                int r1 = r5.f33526b
                int r4 = r4 - r1
                if (r4 == 0) goto L2c
                return r4
            L2c:
                int r4 = r5.f33527c
                int r5 = r6.f33527c
                int r4 = r4 - r5
                if (r4 == 0) goto L34
                return r4
            L34:
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.SuppressLint({"VisibleForTests"})
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int[] f33523c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33524d;

        public final void a(int r6, int r7) {
                r5 = this;
                if (r6 < 0) goto L3a
                if (r7 < 0) goto L32
                int r0 = r5.f33524d
                int r1 = r0 * 2
                int[] r2 = r5.f33523c
                r3 = 4
                if (r2 != 0) goto L16
                int[] r0 = new int[r3]
                r5.f33523c = r0
                r2 = -1
                java.util.Arrays.fill(r0, r2)
                goto L23
            L16:
                int r4 = r2.length
                if (r1 < r4) goto L23
                int r0 = r0 * r3
                int[] r0 = new int[r0]
                r5.f33523c = r0
                int r3 = r2.length
                r4 = 0
                java.lang.System.arraycopy(r2, r4, r0, r4, r3)
            L23:
                int[] r0 = r5.f33523c
                r0[r1] = r6
                int r1 = r1 + 1
                r0[r1] = r7
                int r6 = r5.f33524d
                int r6 = r6 + 1
                r5.f33524d = r6
                return
            L32:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r6 = "Pixel distance must be non-negative"
                r5.<init>(r6)
                throw r5
            L3a:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r6 = "Layout positions must be non-negative"
                r5.<init>(r6)
                throw r5
        }

        public final void b(androidx.recyclerview.widget.RecyclerView r5, boolean r6) {
                r4 = this;
                r0 = 0
                r4.f33524d = r0
                int[] r0 = r4.f33523c
                if (r0 == 0) goto Lb
                r1 = -1
                java.util.Arrays.fill(r0, r1)
            Lb:
                androidx.recyclerview.widget.RecyclerView$n r0 = r5.f33139H
                androidx.recyclerview.widget.RecyclerView$f r1 = r5.f33204y
                if (r1 == 0) goto L49
                if (r0 == 0) goto L49
                boolean r1 = r0.f33259j
                if (r1 == 0) goto L49
                if (r6 == 0) goto L2b
                androidx.recyclerview.widget.a r1 = r5.f33177e
                boolean r1 = r1.g()
                if (r1 != 0) goto L3a
                androidx.recyclerview.widget.RecyclerView$f r1 = r5.f33204y
                int r1 = r1.d()
                r0.w(r1, r4)
                goto L3a
            L2b:
                boolean r1 = r5.R()
                if (r1 != 0) goto L3a
                int r1 = r4.f33521a
                int r2 = r4.f33522b
                androidx.recyclerview.widget.RecyclerView$z r3 = r5.f33143K0
                r0.v(r1, r2, r3, r4)
            L3a:
                int r4 = r4.f33524d
                int r1 = r0.f33260k
                if (r4 <= r1) goto L49
                r0.f33260k = r4
                r0.l = r6
                androidx.recyclerview.widget.RecyclerView$u r4 = r5.f33172c
                r4.p()
            L49:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33526b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33527c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public androidx.recyclerview.widget.RecyclerView f33528d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f33529e;

        public c() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            androidx.recyclerview.widget.o.f33515e = r0
            androidx.recyclerview.widget.o$a r0 = new androidx.recyclerview.widget.o$a
            r0.<init>()
            androidx.recyclerview.widget.o.f33516f = r0
            return
    }

    public o() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f33517a = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f33520d = r0
            return
    }

    public static androidx.recyclerview.widget.RecyclerView.D c(androidx.recyclerview.widget.RecyclerView r5, int r6, long r7) {
            androidx.recyclerview.widget.f r0 = r5.f33179f
            int r0 = r0.h()
            r1 = 0
            r2 = r1
        L8:
            if (r2 >= r0) goto L23
            androidx.recyclerview.widget.f r3 = r5.f33179f
            android.view.View r3 = r3.g(r2)
            androidx.recyclerview.widget.RecyclerView$D r3 = androidx.recyclerview.widget.RecyclerView.O(r3)
            int r4 = r3.f33217c
            if (r4 != r6) goto L20
            boolean r3 = r3.h()
            if (r3 != 0) goto L20
            r5 = 0
            return r5
        L20:
            int r2 = r2 + 1
            goto L8
        L23:
            androidx.recyclerview.widget.RecyclerView$u r0 = r5.f33172c
            r5.Z()     // Catch: java.lang.Throwable -> L40
            androidx.recyclerview.widget.RecyclerView$D r6 = r0.n(r6, r7)     // Catch: java.lang.Throwable -> L40
            if (r6 == 0) goto L45
            boolean r7 = r6.g()     // Catch: java.lang.Throwable -> L40
            if (r7 == 0) goto L42
            boolean r7 = r6.h()     // Catch: java.lang.Throwable -> L40
            if (r7 != 0) goto L42
            android.view.View r7 = r6.f33215a     // Catch: java.lang.Throwable -> L40
            r0.j(r7)     // Catch: java.lang.Throwable -> L40
            goto L45
        L40:
            r6 = move-exception
            goto L49
        L42:
            r0.a(r6, r1)     // Catch: java.lang.Throwable -> L40
        L45:
            r5.a0(r1)
            return r6
        L49:
            r5.a0(r1)
            throw r6
    }

    public final void a(androidx.recyclerview.widget.RecyclerView r5, int r6, int r7) {
            r4 = this;
            boolean r0 = r5.f33159V
            if (r0 == 0) goto L15
            long r0 = r4.f33518b
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L15
            long r0 = r5.getNanoTime()
            r4.f33518b = r0
            r5.post(r4)
        L15:
            androidx.recyclerview.widget.o$b r4 = r5.f33142J0
            r4.f33521a = r6
            r4.f33522b = r7
            return
    }

    public final void b(long r15) {
            r14 = this;
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView> r0 = r14.f33517a
            int r1 = r0.size()
            r2 = 0
            r3 = r2
            r4 = r3
        L9:
            if (r3 >= r1) goto L22
            java.lang.Object r5 = r0.get(r3)
            androidx.recyclerview.widget.RecyclerView r5 = (androidx.recyclerview.widget.RecyclerView) r5
            int r6 = r5.getWindowVisibility()
            if (r6 != 0) goto L1f
            androidx.recyclerview.widget.o$b r6 = r5.f33142J0
            r6.b(r5, r2)
            int r5 = r6.f33524d
            int r4 = r4 + r5
        L1f:
            int r3 = r3 + 1
            goto L9
        L22:
            java.util.ArrayList<androidx.recyclerview.widget.o$c> r14 = r14.f33520d
            r14.ensureCapacity(r4)
            r3 = r2
            r4 = r3
        L29:
            r5 = 1
            if (r3 >= r1) goto L83
            java.lang.Object r6 = r0.get(r3)
            androidx.recyclerview.widget.RecyclerView r6 = (androidx.recyclerview.widget.RecyclerView) r6
            int r7 = r6.getWindowVisibility()
            if (r7 == 0) goto L39
            goto L80
        L39:
            androidx.recyclerview.widget.o$b r7 = r6.f33142J0
            int r8 = r7.f33521a
            int r8 = java.lang.Math.abs(r8)
            int r9 = r7.f33522b
            int r9 = java.lang.Math.abs(r9)
            int r9 = r9 + r8
            r8 = r2
        L49:
            int r10 = r7.f33524d
            int r10 = r10 * 2
            if (r8 >= r10) goto L80
            int r10 = r14.size()
            if (r4 < r10) goto L5e
            androidx.recyclerview.widget.o$c r10 = new androidx.recyclerview.widget.o$c
            r10.<init>()
            r14.add(r10)
            goto L64
        L5e:
            java.lang.Object r10 = r14.get(r4)
            androidx.recyclerview.widget.o$c r10 = (androidx.recyclerview.widget.o.c) r10
        L64:
            int[] r11 = r7.f33523c
            int r12 = r8 + 1
            r12 = r11[r12]
            if (r12 > r9) goto L6e
            r13 = r5
            goto L6f
        L6e:
            r13 = r2
        L6f:
            r10.f33525a = r13
            r10.f33526b = r9
            r10.f33527c = r12
            r10.f33528d = r6
            r11 = r11[r8]
            r10.f33529e = r11
            int r4 = r4 + 1
            int r8 = r8 + 2
            goto L49
        L80:
            int r3 = r3 + 1
            goto L29
        L83:
            androidx.recyclerview.widget.o$a r0 = androidx.recyclerview.widget.o.f33516f
            java.util.Collections.sort(r14, r0)
            r0 = r2
        L89:
            int r1 = r14.size()
            if (r0 >= r1) goto L13a
            java.lang.Object r1 = r14.get(r0)
            androidx.recyclerview.widget.o$c r1 = (androidx.recyclerview.widget.o.c) r1
            androidx.recyclerview.widget.RecyclerView r3 = r1.f33528d
            if (r3 != 0) goto L9b
            goto L13a
        L9b:
            boolean r4 = r1.f33525a
            if (r4 == 0) goto La5
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto La6
        La5:
            r6 = r15
        La6:
            int r4 = r1.f33529e
            androidx.recyclerview.widget.RecyclerView$D r3 = c(r3, r4, r6)
            if (r3 == 0) goto Lc8
            java.lang.ref.WeakReference<androidx.recyclerview.widget.RecyclerView> r4 = r3.f33216b
            if (r4 == 0) goto Lc8
            boolean r4 = r3.g()
            if (r4 == 0) goto Lc8
            boolean r4 = r3.h()
            if (r4 != 0) goto Lc8
            java.lang.ref.WeakReference<androidx.recyclerview.widget.RecyclerView> r3 = r3.f33216b
            java.lang.Object r3 = r3.get()
            androidx.recyclerview.widget.RecyclerView r3 = (androidx.recyclerview.widget.RecyclerView) r3
            if (r3 != 0) goto Lca
        Lc8:
            r8 = r15
            goto L12b
        Lca:
            boolean r4 = r3.f33187j0
            if (r4 == 0) goto Lee
            androidx.recyclerview.widget.f r4 = r3.f33179f
            int r4 = r4.h()
            if (r4 == 0) goto Lee
            androidx.recyclerview.widget.RecyclerView$k r4 = r3.f33197s0
            if (r4 == 0) goto Ldd
            r4.f()
        Ldd:
            androidx.recyclerview.widget.RecyclerView$n r4 = r3.f33139H
            androidx.recyclerview.widget.RecyclerView$u r6 = r3.f33172c
            if (r4 == 0) goto Leb
            r4.A0(r6)
            androidx.recyclerview.widget.RecyclerView$n r4 = r3.f33139H
            r4.B0(r6)
        Leb:
            r6.b()
        Lee:
            androidx.recyclerview.widget.o$b r4 = r3.f33142J0
            r4.b(r3, r5)
            int r6 = r4.f33524d
            if (r6 == 0) goto Lc8
            java.lang.String r6 = "RV Nested Prefetch"
            android.os.Trace.beginSection(r6)     // Catch: java.lang.Throwable -> L125
            androidx.recyclerview.widget.RecyclerView$z r6 = r3.f33143K0     // Catch: java.lang.Throwable -> L125
            androidx.recyclerview.widget.RecyclerView$f r7 = r3.f33204y     // Catch: java.lang.Throwable -> L125
            r6.f33306d = r5     // Catch: java.lang.Throwable -> L125
            int r7 = r7.d()     // Catch: java.lang.Throwable -> L125
            r6.f33307e = r7     // Catch: java.lang.Throwable -> L125
            r6.f33309g = r2     // Catch: java.lang.Throwable -> L125
            r6.f33310h = r2     // Catch: java.lang.Throwable -> L125
            r6.f33311i = r2     // Catch: java.lang.Throwable -> L125
            r6 = r2
        L10f:
            int r7 = r4.f33524d     // Catch: java.lang.Throwable -> L125
            int r7 = r7 * 2
            if (r6 >= r7) goto L120
            int[] r7 = r4.f33523c     // Catch: java.lang.Throwable -> L125
            r7 = r7[r6]     // Catch: java.lang.Throwable -> L125
            r8 = r15
            c(r3, r7, r8)     // Catch: java.lang.Throwable -> L125
            int r6 = r6 + 2
            goto L10f
        L120:
            r8 = r15
            android.os.Trace.endSection()
            goto L12b
        L125:
            r0 = move-exception
            r14 = r0
            android.os.Trace.endSection()
            throw r14
        L12b:
            r1.f33525a = r2
            r1.f33526b = r2
            r1.f33527c = r2
            r3 = 0
            r1.f33528d = r3
            r1.f33529e = r2
            int r0 = r0 + 1
            goto L89
        L13a:
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r9 = this;
            r0 = 0
            java.lang.String r2 = "RV Prefetch"
            android.os.Trace.beginSection(r2)     // Catch: java.lang.Throwable -> L32
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView> r2 = r9.f33517a
            boolean r3 = r2.isEmpty()     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L15
            r9.f33518b = r0
            android.os.Trace.endSection()
            return
        L15:
            int r3 = r2.size()     // Catch: java.lang.Throwable -> L32
            r4 = 0
            r5 = r0
        L1b:
            if (r4 >= r3) goto L37
            java.lang.Object r7 = r2.get(r4)     // Catch: java.lang.Throwable -> L32
            androidx.recyclerview.widget.RecyclerView r7 = (androidx.recyclerview.widget.RecyclerView) r7     // Catch: java.lang.Throwable -> L32
            int r8 = r7.getWindowVisibility()     // Catch: java.lang.Throwable -> L32
            if (r8 != 0) goto L34
            long r7 = r7.getDrawingTime()     // Catch: java.lang.Throwable -> L32
            long r5 = java.lang.Math.max(r7, r5)     // Catch: java.lang.Throwable -> L32
            goto L34
        L32:
            r2 = move-exception
            goto L53
        L34:
            int r4 = r4 + 1
            goto L1b
        L37:
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 != 0) goto L41
            r9.f33518b = r0
            android.os.Trace.endSection()
            return
        L41:
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L32
            long r2 = r2.toNanos(r5)     // Catch: java.lang.Throwable -> L32
            long r4 = r9.f33519c     // Catch: java.lang.Throwable -> L32
            long r2 = r2 + r4
            r9.b(r2)     // Catch: java.lang.Throwable -> L32
            r9.f33518b = r0
            android.os.Trace.endSection()
            return
        L53:
            r9.f33518b = r0
            android.os.Trace.endSection()
            throw r2
    }
}
