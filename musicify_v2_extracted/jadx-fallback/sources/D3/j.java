package D3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D3.j.b f2645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayDeque<C3.K> f2646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayDeque<D3.j.a> f2647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.PriorityQueue<D3.j.a> f2648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public D3.j.a f2650f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.lang.Comparable<D3.j.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f2651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f2652b;

        public a() {
                r2 = this;
                r2.<init>()
                r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r2.f2652b = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r2.f2651a = r0
                return
        }

        @Override // java.lang.Comparable
        public final int compareTo(D3.j.a r3) {
                r2 = this;
                D3.j$a r3 = (D3.j.a) r3
                long r0 = r2.f2652b
                long r2 = r3.f2652b
                int r2 = java.lang.Long.compare(r0, r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void b(long r1, C3.K r3);
    }

    public j(D3.j.b r1) {
            r0 = this;
            r0.<init>()
            r0.f2645a = r1
            java.util.ArrayDeque r1 = new java.util.ArrayDeque
            r1.<init>()
            r0.f2646b = r1
            java.util.ArrayDeque r1 = new java.util.ArrayDeque
            r1.<init>()
            r0.f2647c = r1
            java.util.PriorityQueue r1 = new java.util.PriorityQueue
            r1.<init>()
            r0.f2648d = r1
            r1 = -1
            r0.f2649e = r1
            return
    }

    public final void a(long r9, C3.K r11) {
            r8 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 == 0) goto L9a
            int r1 = r8.f2649e
            if (r1 == 0) goto L9a
            java.util.PriorityQueue<D3.j$a> r2 = r8.f2648d
            r3 = -1
            if (r1 == r3) goto L29
            int r1 = r2.size()
            int r4 = r8.f2649e
            if (r1 < r4) goto L29
            java.lang.Object r1 = r2.peek()
            D3.j$a r1 = (D3.j.a) r1
            int r4 = C3.d0.f1720a
            long r4 = r1.f2652b
            int r1 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r1 >= 0) goto L29
            goto L9a
        L29:
            java.util.ArrayDeque<C3.K> r1 = r8.f2646b
            boolean r4 = r1.isEmpty()
            if (r4 == 0) goto L37
            C3.K r1 = new C3.K
            r1.<init>()
            goto L3d
        L37:
            java.lang.Object r1 = r1.pop()
            C3.K r1 = (C3.K) r1
        L3d:
            int r4 = r11.a()
            r1.K(r4)
            byte[] r4 = r11.f1638a
            int r11 = r11.f1639b
            byte[] r5 = r1.f1638a
            int r6 = r1.a()
            r7 = 0
            java.lang.System.arraycopy(r4, r11, r5, r7, r6)
            D3.j$a r11 = r8.f2650f
            if (r11 == 0) goto L62
            long r4 = r11.f2652b
            int r4 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r4 != 0) goto L62
            java.util.ArrayList r8 = r11.f2651a
            r8.add(r1)
            return
        L62:
            java.util.ArrayDeque<D3.j$a> r11 = r8.f2647c
            boolean r4 = r11.isEmpty()
            if (r4 == 0) goto L70
            D3.j$a r11 = new D3.j$a
            r11.<init>()
            goto L76
        L70:
            java.lang.Object r11 = r11.pop()
            D3.j$a r11 = (D3.j.a) r11
        L76:
            r11.getClass()
            if (r0 == 0) goto L7c
            r7 = 1
        L7c:
            F3.m.n(r7)
            java.util.ArrayList r0 = r11.f2651a
            boolean r4 = r0.isEmpty()
            F3.m.y(r4)
            r11.f2652b = r9
            r0.add(r1)
            r2.add(r11)
            r8.f2650f = r11
            int r9 = r8.f2649e
            if (r9 == r3) goto L99
            r8.b(r9)
        L99:
            return
        L9a:
            D3.j$b r8 = r8.f2645a
            r8.b(r9, r11)
            return
    }

    public final void b(int r8) {
            r7 = this;
        L0:
            java.util.PriorityQueue<D3.j$a> r0 = r7.f2648d
            int r1 = r0.size()
            if (r1 <= r8) goto L4e
            java.lang.Object r0 = r0.poll()
            D3.j$a r0 = (D3.j.a) r0
            int r1 = C3.d0.f1720a
            r1 = 0
        L11:
            java.util.ArrayList r2 = r0.f2651a
            int r2 = r2.size()
            java.util.ArrayList r3 = r0.f2651a
            if (r1 >= r2) goto L36
            long r4 = r0.f2652b
            java.lang.Object r2 = r3.get(r1)
            C3.K r2 = (C3.K) r2
            D3.j$b r6 = r7.f2645a
            r6.b(r4, r2)
            java.util.ArrayDeque<C3.K> r2 = r7.f2646b
            java.lang.Object r3 = r3.get(r1)
            C3.K r3 = (C3.K) r3
            r2.push(r3)
            int r1 = r1 + 1
            goto L11
        L36:
            r3.clear()
            D3.j$a r1 = r7.f2650f
            if (r1 == 0) goto L48
            long r1 = r1.f2652b
            long r3 = r0.f2652b
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L48
            r1 = 0
            r7.f2650f = r1
        L48:
            java.util.ArrayDeque<D3.j$a> r1 = r7.f2647c
            r1.push(r0)
            goto L0
        L4e:
            return
    }

    public final void c(int r2) {
            r1 = this;
            if (r2 < 0) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            F3.m.y(r0)
            r1.f2649e = r2
            r1.b(r2)
            return
    }
}
