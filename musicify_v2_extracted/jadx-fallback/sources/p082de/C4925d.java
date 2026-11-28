package p082de;

/* JADX INFO: renamed from: de.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4925d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p146ge.C4993b f56779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f56780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p082de.C4929h f56781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.List f56782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.util.SparseIntArray f56783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p082de.P f56784f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList f56785g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.ArrayDeque f56786h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f56787i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.HandlerC4496s0 f56788j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p082de.O f56789k;
    public com.google.android.gms.common.api.internal.BasePendingResult l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.gms.common.api.internal.BasePendingResult f56790m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final java.util.Set f56791n;

    /* JADX INFO: renamed from: de.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        public void itemsInsertedInRange(int r1, int r2) {
                r0 = this;
                return
        }

        public void itemsReloaded() {
                r0 = this;
                return
        }

        public void itemsRemovedAtIndexes(int[] r1) {
                r0 = this;
                return
        }

        public void itemsReorderedAtIndexes(java.util.List<java.lang.Integer> r1, int r2) {
                r0 = this;
                return
        }

        public void itemsUpdatedAtIndexes(int[] r1) {
                r0 = this;
                return
        }

        public void mediaQueueChanged() {
                r0 = this;
                return
        }

        public void mediaQueueWillChange() {
                r0 = this;
                return
        }
    }

    public C4925d(p082de.C4929h r4) {
            r3 = this;
            r3.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.Set r0 = java.util.Collections.synchronizedSet(r0)
            r3.f56791n = r0
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "MediaQueue"
            r0.<init>(r2, r1)
            r3.f56779a = r0
            r3.f56781c = r4
            r0 = 20
            r1 = 1
            int r1 = java.lang.Math.max(r0, r1)
            r3.f56787i = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r3.f56782d = r1
            android.util.SparseIntArray r1 = new android.util.SparseIntArray
            r1.<init>()
            r3.f56783e = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r3.f56785g = r1
            java.util.ArrayDeque r1 = new java.util.ArrayDeque
            r1.<init>(r0)
            r3.f56786h = r1
            com.google.android.gms.internal.cast.s0 r0 = new com.google.android.gms.internal.cast.s0
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r3.f56788j = r0
            de.O r0 = new de.O
            r0.<init>(r3)
            r3.f56789k = r0
            de.T r0 = new de.T
            r0.<init>(r3)
            r4.t(r0)
            de.P r4 = new de.P
            r4.<init>(r3)
            r3.f56784f = r4
            long r0 = r3.i()
            r3.f56780b = r0
            r3.f()
            return
    }

    public final p038be.C3125n a(int r5) {
            r4 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            if (r5 < 0) goto L49
            java.util.List r0 = r4.f56782d
            int r0 = r0.size()
            if (r5 < r0) goto L10
            goto L49
        L10:
            java.util.List r0 = r4.f56782d
            java.lang.Object r5 = r0.get(r5)
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            de.P r0 = r4.f56784f
            java.lang.Object r0 = r0.get(r5)
            be.n r0 = (p038be.C3125n) r0
            if (r0 != 0) goto L48
            java.util.ArrayDeque r1 = r4.f56786h
            boolean r2 = r1.contains(r5)
            if (r2 != 0) goto L48
        L2d:
            int r2 = r4.f56787i
            int r3 = r1.size()
            if (r3 < r2) goto L39
            r1.removeFirst()
            goto L2d
        L39:
            r1.add(r5)
            com.google.android.gms.internal.cast.s0 r5 = r4.f56788j
            de.O r4 = r4.f56789k
            r5.removeCallbacks(r4)
            r1 = 500(0x1f4, double:2.47E-321)
            r5.postDelayed(r4, r1)
        L48:
            return r0
        L49:
            r4 = 0
            return r4
    }

    public final int b() {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            java.util.List r1 = r1.f56782d
            int r1 = r1.size()
            return r1
    }

    public final int[] c() {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            java.util.List r1 = r1.f56782d
            int[] r1 = p146ge.C4992a.e(r1)
            return r1
    }

    public final int d(int r2) {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            if (r2 < 0) goto L1c
            java.util.List r0 = r1.f56782d
            int r0 = r0.size()
            if (r2 >= r0) goto L1c
            java.util.List r1 = r1.f56782d
            java.lang.Object r1 = r1.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            return r1
        L1c:
            r1 = 0
            return r1
    }

    public final void e() {
            r2 = this;
            r2.j()
            java.util.List r0 = r2.f56782d
            r0.clear()
            android.util.SparseIntArray r0 = r2.f56783e
            r0.clear()
            de.P r0 = r2.f56784f
            r0.evictAll()
            java.util.ArrayList r0 = r2.f56785g
            r0.clear()
            com.google.android.gms.internal.cast.s0 r0 = r2.f56788j
            de.O r1 = r2.f56789k
            r0.removeCallbacks(r1)
            java.util.ArrayDeque r0 = r2.f56786h
            r0.clear()
            com.google.android.gms.common.api.internal.BasePendingResult r0 = r2.f56790m
            r1 = 0
            if (r0 == 0) goto L2d
            r0.c()
            r2.f56790m = r1
        L2d:
            com.google.android.gms.common.api.internal.BasePendingResult r0 = r2.l
            if (r0 == 0) goto L36
            r0.c()
            r2.l = r1
        L36:
            r2.l()
            r2.k()
            return
    }

    public final void f() {
            r5 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            long r1 = r5.f56780b
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto Le
            goto L48
        Le:
            com.google.android.gms.common.api.internal.BasePendingResult r1 = r5.f56790m
            if (r1 != 0) goto L48
            r2 = 0
            if (r1 == 0) goto L1a
            r1.c()
            r5.f56790m = r2
        L1a:
            com.google.android.gms.common.api.internal.BasePendingResult r1 = r5.l
            if (r1 == 0) goto L23
            r1.c()
            r5.l = r2
        L23:
            de.h r1 = r5.f56781c
            r1.getClass()
            p283ne.C5538m.d(r0)
            boolean r0 = r1.B()
            if (r0 != 0) goto L36
            de.z r0 = p082de.C4929h.A()
            goto L3e
        L36:
            de.p r0 = new de.p
            r0.<init>(r1)
            p082de.C4929h.D(r0)
        L3e:
            r5.f56790m = r0
            de.S r1 = new de.S
            r1.<init>(r5)
            r0.h(r1)
        L48:
            return
    }

    public final /* synthetic */ void g() {
            r3 = this;
            android.util.SparseIntArray r0 = r3.f56783e
            r0.clear()
            r1 = 0
        L6:
            java.util.List r2 = r3.f56782d
            int r2 = r2.size()
            if (r1 >= r2) goto L20
            java.util.List r2 = r3.f56782d
            java.lang.Object r2 = r2.get(r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0.put(r2, r1)
            int r1 = r1 + 1
            goto L6
        L20:
            return
    }

    public final void h(int[] r3) {
            r2 = this;
            java.util.Set r2 = r2.f56791n
            monitor-enter(r2)
            java.util.Iterator r0 = r2.iterator()     // Catch: java.lang.Throwable -> L17
        L7:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L19
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L17
            de.d$a r1 = (p082de.C4925d.a) r1     // Catch: java.lang.Throwable -> L17
            r1.itemsUpdatedAtIndexes(r3)     // Catch: java.lang.Throwable -> L17
            goto L7
        L17:
            r3 = move-exception
            goto L1b
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            return
        L1b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            throw r3
    }

    public final long i() {
            r5 = this;
            de.h r5 = r5.f56781c
            be.p r5 = r5.g()
            if (r5 == 0) goto L2b
            com.google.android.gms.cast.MediaInfo r0 = r5.f36065a
            if (r0 != 0) goto Le
            r0 = -1
            goto L10
        Le:
            int r0 = r0.f52773b
        L10:
            int r1 = r5.f36069e
            int r2 = r5.f36070f
            int r3 = r5.f36075x
            r4 = 1
            if (r1 == r4) goto L1a
            goto L28
        L1a:
            if (r2 == r4) goto L26
            r1 = 2
            if (r2 == r1) goto L23
            r0 = 3
            if (r2 == r0) goto L26
            goto L2b
        L23:
            if (r0 != r1) goto L2b
            goto L28
        L26:
            if (r3 == 0) goto L2b
        L28:
            long r0 = r5.f36066b
            return r0
        L2b:
            r0 = 0
            return r0
    }

    public final void j() {
            r2 = this;
            java.util.Set r2 = r2.f56791n
            monitor-enter(r2)
            java.util.Iterator r0 = r2.iterator()     // Catch: java.lang.Throwable -> L17
        L7:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L19
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L17
            de.d$a r1 = (p082de.C4925d.a) r1     // Catch: java.lang.Throwable -> L17
            r1.mediaQueueWillChange()     // Catch: java.lang.Throwable -> L17
            goto L7
        L17:
            r0 = move-exception
            goto L1b
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            return
        L1b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            throw r0
    }

    public final void k() {
            r2 = this;
            java.util.Set r2 = r2.f56791n
            monitor-enter(r2)
            java.util.Iterator r0 = r2.iterator()     // Catch: java.lang.Throwable -> L17
        L7:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L19
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L17
            de.d$a r1 = (p082de.C4925d.a) r1     // Catch: java.lang.Throwable -> L17
            r1.mediaQueueChanged()     // Catch: java.lang.Throwable -> L17
            goto L7
        L17:
            r0 = move-exception
            goto L1b
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            return
        L1b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            throw r0
    }

    public final void l() {
            r2 = this;
            java.util.Set r2 = r2.f56791n
            monitor-enter(r2)
            java.util.Iterator r0 = r2.iterator()     // Catch: java.lang.Throwable -> L17
        L7:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L19
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L17
            de.d$a r1 = (p082de.C4925d.a) r1     // Catch: java.lang.Throwable -> L17
            r1.itemsReloaded()     // Catch: java.lang.Throwable -> L17
            goto L7
        L17:
            r0 = move-exception
            goto L1b
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            return
        L1b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            throw r0
    }
}
