package p436v8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements p522zh.k<p454w8.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashSet f77571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f77572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.LinkedHashMap f77573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p514z8.h f77574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Xh.b f77575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Oh.d f77576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ah.b f77577g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f77578h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p379s8.a f77579j;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77580a = null;

        static {
                w8.c$a[] r0 = w8.c.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                w8.c$a r1 = w8.c.a.ENQUEUE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                w8.c$a r1 = w8.c.a.PAUSE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                w8.c$a r1 = w8.c.a.RESUME     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                w8.c$a r1 = w8.c.a.STOP     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                w8.c$a r1 = w8.c.a.START     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                w8.c$a r1 = w8.c.a.CANCEL     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                w8.c$a r1 = w8.c.a.CANCELALL     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                v8.b.a.f77580a = r0
                return
        }
    }

    public b() {
            r2 = this;
            r2.<init>()
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r2.f77571a = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f77572b = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r2.f77573c = r0
            Xh.b r0 = new Xh.b
            r0.<init>()
            r2.f77575e = r0
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor()
            Oh.o r1 = Wh.a.f25060a
            Oh.d r1 = new Oh.d
            r1.<init>(r0)
            r2.f77576f = r1
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            r2.f77578h = r0
            return
    }

    @Override // p522zh.k
    public final void a(Ah.b r2) {
            r1 = this;
            java.lang.String r0 = "disposable"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.f77577g = r2
            return
    }

    @Override // p522zh.k
    public final void b() {
            r0 = this;
            return
    }

    @Override // p522zh.k
    public final void c(p454w8.c r10) {
            r9 = this;
            w8.c r10 = (p454w8.c) r10
            java.lang.String r0 = "command"
            kotlin.jvm.internal.l.g(r10, r0)
            w8.c$a r0 = r10.f80572a
            java.util.Objects.toString(r0)
            int[] r1 = v8.b.a.f77580a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            java.util.concurrent.atomic.AtomicBoolean r1 = r9.f77578h
            java.util.LinkedHashMap r2 = r9.f77573c
            java.util.ArrayList r3 = r9.f77572b
            r4 = 0
            Xh.b r5 = r9.f77575e
            r6 = 0
            r7 = 1
            switch(r0) {
                case 1: goto L16d;
                case 2: goto L11d;
                case 3: goto Ld9;
                case 4: goto Lbf;
                case 5: goto La5;
                case 6: goto L2c;
                case 7: goto L28;
                default: goto L22;
            }
        L22:
            ai.n r9 = new ai.n
            r9.<init>()
            throw r9
        L28:
            r9.d()
            return
        L2c:
            w8.b r10 = (p454w8.b) r10
            H8.b r10 = r10.f80571b
            long r0 = r10.f6179a
            r2.size()
            java.util.Iterator r0 = r3.iterator()
        L39:
            boolean r1 = r0.hasNext()
            long r5 = r10.f6179a
            if (r1 == 0) goto L58
            java.lang.Object r1 = r0.next()
            z8.h r1 = (p514z8.h) r1
            H8.b r3 = r1.f87278a
            long r7 = r3.f6179a
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 != 0) goto L39
            r1.e()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            r0.remove()
            goto L90
        L58:
            java.util.Set r10 = r2.entrySet()
            java.util.Iterator r10 = r10.iterator()
        L60:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L90
            java.lang.Object r0 = r10.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getValue()
            z8.f r1 = (p514z8.f) r1
            H8.b r1 = r1.b()
            long r7 = r1.f6179a
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r1 != 0) goto L60
            java.lang.Object r0 = r0.getKey()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r0 = r2.get(r0)
            z8.f r0 = (p514z8.f) r0
            if (r0 == 0) goto L8d
            r0.cancel()
        L8d:
            r10.remove()
        L90:
            z8.h r10 = r9.f77574d
            if (r10 == 0) goto La1
            H8.b r0 = r10.f87278a
            long r0 = r0.f6179a
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 != 0) goto La1
            r10.e()
            r9.f77574d = r4
        La1:
            r2.size()
            return
        La5:
            java.util.Objects.toString(r1)
            boolean r9 = r1.weakCompareAndSet(r7, r6)
            if (r9 == 0) goto L118
            boolean r9 = r5.p()
            if (r9 == 0) goto L118
            C8.k r9 = new C8.k
            C8.c$a r10 = C8.c.a.DOWNLOADS_RESTARTED
            r9.<init>(r10, r4)
            r5.c(r9)
            return
        Lbf:
            boolean r10 = r1.weakCompareAndSet(r6, r7)
            if (r10 == 0) goto L118
            boolean r10 = r5.p()
            if (r10 == 0) goto Ld5
            C8.l r10 = new C8.l
            C8.c$a r0 = C8.c.a.DOWNLOADS_STOPPED
            r10.<init>(r0, r4)
            r5.c(r10)
        Ld5:
            r9.d()
            return
        Ld9:
            w8.f r10 = (p454w8.f) r10
            r2.size()
            java.lang.Object r9 = r2.get(r4)
            z8.f r9 = (p514z8.f) r9
            if (r9 != 0) goto L119
            java.util.Iterator r9 = r3.iterator()
        Lea:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L118
            java.lang.Object r10 = r9.next()
            z8.h r10 = (p514z8.h) r10
            H8.b r0 = r10.f87278a
            java.lang.String r0 = r0.getId()
            boolean r0 = kotlin.jvm.internal.l.c(r4, r0)
            if (r0 == 0) goto Lea
            java.util.ArrayList r10 = r10.f87279b
            java.util.Iterator r10 = r10.iterator()
        L108:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Lea
            java.lang.Object r0 = r10.next()
            z8.f r0 = (p514z8.f) r0
            r0.f()
            goto L108
        L118:
            return
        L119:
            r9.f()
            return
        L11d:
            w8.e r10 = (p454w8.e) r10
            r2.size()
            java.lang.Object r10 = r2.get(r4)
            z8.f r10 = (p514z8.f) r10
            if (r10 != 0) goto L163
            java.util.Iterator r10 = r3.iterator()
        L12e:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L169
            java.lang.Object r0 = r10.next()
            z8.h r0 = (p514z8.h) r0
            H8.b r1 = r0.f87278a
            java.lang.String r1 = r1.getId()
            boolean r1 = kotlin.jvm.internal.l.c(r4, r1)
            if (r1 == 0) goto L12e
            java.util.ArrayList r0 = r0.f87279b
            java.util.Iterator r0 = r0.iterator()
        L14c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L15c
            java.lang.Object r1 = r0.next()
            z8.f r1 = (p514z8.f) r1
            r1.pause()
            goto L14c
        L15c:
            r10.remove()
            r2.remove(r4)
            goto L12e
        L163:
            r10.pause()
            r2.remove(r4)
        L169:
            r9.f()
            return
        L16d:
            w8.d r10 = (p454w8.d) r10
            z8.h r10 = r10.f80573b
            H8.b r0 = r10.f87278a
            boolean r0 = r9.h(r0)
            java.util.ArrayList r1 = r10.f87279b
            H8.b r2 = r10.f87278a
            if (r0 != 0) goto L189
            long r4 = r2.f6179a
            r1.size()
            r3.add(r10)
            r9.e()
            return
        L189:
            long r9 = r2.f6179a
            r1.size()
            return
    }

    public final void d() {
            r3 = this;
            java.util.LinkedHashMap r0 = r3.f77573c
            java.util.Set r1 = r0.entrySet()
            java.util.Iterator r1 = r1.iterator()
        La:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L20
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            z8.f r2 = (p514z8.f) r2
            r2.cancel()
            goto La
        L20:
            r0.clear()
            java.util.ArrayList r0 = r3.f77572b
            java.util.Iterator r1 = r0.iterator()
        L29:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L39
            java.lang.Object r2 = r1.next()
            z8.h r2 = (p514z8.h) r2
            r2.e()
            goto L29
        L39:
            r0.clear()
            z8.h r0 = r3.f77574d
            if (r0 == 0) goto L43
            r0.e()
        L43:
            r0 = 0
            r3.f77574d = r0
            Xh.b r3 = r3.f77575e
            boolean r1 = r3.p()
            if (r1 == 0) goto L58
            C8.j r1 = new C8.j
            C8.c$a r2 = C8.c.a.DOWNLOADS_CANCELED
            r1.<init>(r2, r0)
            r3.c(r1)
        L58:
            return
    }

    public final void e() {
            r10 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r10.f77578h
            boolean r0 = r0.get()
            if (r0 != 0) goto L13e
            java.util.ArrayList r0 = r10.f77572b
            boolean r1 = r0.isEmpty()
            z8.h r2 = r10.f77574d
            r3 = 0
            if (r2 == 0) goto L1a
            java.util.ListIterator r2 = r2.f87283f
            boolean r2 = r2.hasNext()
            goto L1b
        L1a:
            r2 = r3
        L1b:
            Oh.d r4 = r10.f77576f
            if (r1 != 0) goto L37
            if (r2 != 0) goto L37
            java.lang.Object r0 = r0.remove(r3)
            z8.h r0 = (p514z8.h) r0
            r10.f77574d = r0
            if (r0 == 0) goto L2d
            H8.b r1 = r0.f87278a
        L2d:
            if (r0 == 0) goto L3c
            java.lang.String r1 = "scheduler"
            kotlin.jvm.internal.l.g(r4, r1)
            r0.f87285h = r10
            goto L3c
        L37:
            z8.h r0 = r10.f77574d
            java.util.Objects.toString(r0)
        L3c:
            z8.h r0 = r10.f77574d
            if (r0 == 0) goto L13e
            if (r0 == 0) goto L47
            java.util.ListIterator r0 = r0.f87283f
            r0.hasNext()
        L47:
            java.util.LinkedHashMap r0 = r10.f77573c
            r0.size()
        L4c:
            z8.h r1 = r10.f77574d
            if (r1 == 0) goto L12e
            java.util.ListIterator r1 = r1.f87283f
            boolean r1 = r1.hasNext()
            r2 = 1
            if (r1 != r2) goto L12e
            int r1 = r0.size()
            r3 = 5
            if (r1 >= r3) goto L12e
            z8.h r1 = r10.f77574d
            r3 = 0
            if (r1 == 0) goto L74
            java.util.ListIterator r1 = r1.f87283f
            boolean r5 = r1.hasNext()
            if (r5 != r2) goto L74
            java.lang.Object r1 = r1.next()
            r3 = r1
            z8.f r3 = (p514z8.f) r3
        L74:
            if (r3 == 0) goto L4c
            java.lang.String r1 = r3.id()
            boolean r1 = r0.containsKey(r1)
            if (r1 == 0) goto L97
            java.lang.String r1 = r3.id()
            java.lang.Object r1 = r0.get(r1)
            z8.f r1 = (p514z8.f) r1
            if (r1 == 0) goto L90
            H8.b r1 = r1.b()
        L90:
            H8.b r1 = r3.b()
            long r1 = r1.f6179a
            goto L4c
        L97:
            H8.b r1 = r3.b()
            int r1 = r1.l
            long r1 = r3.d()
            H8.b r5 = r3.b()
            int r5 = r5.l
            long r6 = r3.e()
            H8.b r8 = r3.b()
            long r8 = r8.f6179a
            z8.f$c r8 = r3.state()
            H8.b r9 = r3.b()
            int r9 = r9.f6188k
            r3.h()
            java.util.Objects.toString(r8)
            r8 = 0
            int r8 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r8 <= 0) goto L10c
            long r8 = (long) r5
            int r5 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r5 != 0) goto L10c
            H8.b r5 = r3.b()
            long r5 = r5.f6179a
            H8.b r5 = r3.b()
            int r5 = r5.l
            long r5 = (long) r5
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 != 0) goto Le4
            z8.f$c r1 = z8.f.c.COMPLETED
            r3.a(r1)
            goto L4c
        Le4:
            H8.b r1 = r3.b()
            long r1 = r1.f6179a
            Xh.c r1 = r3.i()
            Kh.p r1 = r1.i(r4)
            z8.h r2 = r10.f77574d
            kotlin.jvm.internal.l.d(r2)
            r1.d(r2)
            java.lang.String r1 = r3.id()
            r0.put(r1, r3)
            H8.b r1 = r3.b()
            long r1 = r1.f6179a
            r3.f()
            goto L4c
        L10c:
            Xh.c r1 = r3.i()
            Kh.p r1 = r1.i(r4)
            z8.h r2 = r10.f77574d
            kotlin.jvm.internal.l.d(r2)
            r1.d(r2)
            java.lang.String r1 = r3.id()
            r0.put(r1, r3)
            H8.b r1 = r3.b()
            long r1 = r1.f6179a
            r3.run()
            goto L4c
        L12e:
            z8.h r10 = r10.f77574d
            if (r10 == 0) goto L134
            H8.b r1 = r10.f87278a
        L134:
            if (r10 == 0) goto L13b
            java.util.ListIterator r10 = r10.f87283f
            r10.hasNext()
        L13b:
            r0.size()
        L13e:
            return
    }

    public final int f() {
            r1 = this;
            java.util.LinkedHashMap r0 = r1.f77573c
            monitor-enter(r0)
            java.util.LinkedHashMap r1 = r1.f77573c     // Catch: java.lang.Throwable -> Lb
            int r1 = r1.size()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r0)
            return r1
        Lb:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final void g(C8.c r2) {
            r1 = this;
            java.lang.String r0 = "downloadEvent"
            kotlin.jvm.internal.l.g(r2, r0)
            Xh.b r1 = r1.f77575e
            boolean r0 = r1.p()
            if (r0 == 0) goto L10
            r1.c(r2)
        L10:
            return
    }

    public final boolean h(H8.b r4) {
            r3 = this;
            java.lang.String r0 = "queueItem"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.LinkedHashSet r0 = r3.f77571a
            monitor-enter(r0)
            java.util.LinkedHashSet r3 = r3.f77571a     // Catch: java.lang.Throwable -> L16
            long r1 = r4.f6179a     // Catch: java.lang.Throwable -> L16
            java.lang.Long r4 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L16
            boolean r3 = r3.contains(r4)     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r3
        L16:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }

    @Override // p522zh.k
    public final void onError(java.lang.Throwable r3) {
            r2 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = r3.getMessage()
            java.lang.String r1 = "DownloadableConsumer onError() e: "
            java.lang.String r0 = A.b.e(r1, r0)
            s8.a r2 = r2.f77579j
            if (r2 == 0) goto L23
            v8.a r2 = new v8.a
            java.lang.String r1 = "errorMessage"
            kotlin.jvm.internal.l.g(r0, r1)
            r2.<init>(r0)
            r2.getMessage()
            p080dc.c.c(r2)
        L23:
            r3.getMessage()
            return
    }
}
