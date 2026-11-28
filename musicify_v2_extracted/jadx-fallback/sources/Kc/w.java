package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w implements Kc.h, com.bumptech.glide.load.data.d.a<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Kc.j f10938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Kc.i<?> f10939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Ic.f f10942e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.util.List<Oc.r<java.io.File, ?>> f10943f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10944g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile Oc.r.a<?> f10945h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.io.File f10946j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Kc.x f10947k;

    public w(Kc.i r2, Kc.j r3) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f10941d = r0
            r1.f10939b = r2
            r1.f10938a = r3
            return
    }

    @Override // Kc.h
    public final boolean b() {
            r22 = this;
            r0 = r22
            java.lang.String r1 = "Failed to find any load path from "
            Kc.i<?> r2 = r0.f10939b
            java.util.ArrayList r2 = r2.a()
            boolean r3 = r2.isEmpty()
            r4 = 0
            if (r3 == 0) goto L13
            goto L16e
        L13:
            Kc.i<?> r3 = r0.f10939b
            com.bumptech.glide.e r5 = r3.f10785c
            com.bumptech.glide.h r5 = r5.a()
            java.lang.Object r6 = r3.f10786d
            java.lang.Class r6 = r6.getClass()
            java.lang.Class<?> r7 = r3.f10789g
            java.lang.Class<Transcode> r3 = r3.f10793k
            Zc.c r8 = r5.f52386h
            java.lang.Object r9 = r8.f28321a
            java.util.concurrent.atomic.AtomicReference r9 = (java.util.concurrent.atomic.AtomicReference) r9
            r10 = 0
            java.lang.Object r9 = r9.getAndSet(r10)
            ed.k r9 = (p103ed.k) r9
            if (r9 != 0) goto L3a
            ed.k r9 = new ed.k
            r9.<init>(r6, r7, r3)
            goto L40
        L3a:
            r9.f57239a = r6
            r9.f57240b = r7
            r9.f57241c = r3
        L40:
            java.lang.Object r11 = r8.f28322b
            F.a r11 = (F.C1093a) r11
            monitor-enter(r11)
            java.lang.Object r12 = r8.f28322b     // Catch: java.lang.Throwable -> L1cb
            F.a r12 = (F.C1093a) r12     // Catch: java.lang.Throwable -> L1cb
            java.lang.Object r12 = r12.get(r9)     // Catch: java.lang.Throwable -> L1cb
            java.util.List r12 = (java.util.List) r12     // Catch: java.lang.Throwable -> L1cb
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L1cb
            java.lang.Object r8 = r8.f28321a
            java.util.concurrent.atomic.AtomicReference r8 = (java.util.concurrent.atomic.AtomicReference) r8
            r8.set(r9)
            if (r12 != 0) goto Lc3
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            Oc.t r8 = r5.f52379a
            monitor-enter(r8)
            Oc.v r9 = r8.f14976a     // Catch: java.lang.Throwable -> Lc0
            java.util.ArrayList r9 = r9.d(r6)     // Catch: java.lang.Throwable -> Lc0
            monitor-exit(r8)
            java.util.Iterator r8 = r9.iterator()
        L6c:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto La4
            java.lang.Object r9 = r8.next()
            java.lang.Class r9 = (java.lang.Class) r9
            Zc.d r11 = r5.f52381c
            java.util.ArrayList r9 = r11.b(r9, r7)
            java.util.Iterator r9 = r9.iterator()
        L82:
            boolean r11 = r9.hasNext()
            if (r11 == 0) goto L6c
            java.lang.Object r11 = r9.next()
            java.lang.Class r11 = (java.lang.Class) r11
            Wc.d r13 = r5.f52384f
            java.util.ArrayList r13 = r13.a(r11, r3)
            boolean r13 = r13.isEmpty()
            if (r13 != 0) goto L82
            boolean r13 = r12.contains(r11)
            if (r13 != 0) goto L82
            r12.add(r11)
            goto L82
        La4:
            Zc.c r5 = r5.f52386h
            java.util.List r8 = java.util.Collections.unmodifiableList(r12)
            java.lang.Object r9 = r5.f28322b
            F.a r9 = (F.C1093a) r9
            monitor-enter(r9)
            java.lang.Object r5 = r5.f28322b     // Catch: java.lang.Throwable -> Lbd
            F.a r5 = (F.C1093a) r5     // Catch: java.lang.Throwable -> Lbd
            ed.k r11 = new ed.k     // Catch: java.lang.Throwable -> Lbd
            r11.<init>(r6, r7, r3)     // Catch: java.lang.Throwable -> Lbd
            r5.put(r11, r8)     // Catch: java.lang.Throwable -> Lbd
            monitor-exit(r9)     // Catch: java.lang.Throwable -> Lbd
            goto Lc3
        Lbd:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> Lbd
            throw r0
        Lc0:
            r0 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> Lc0
            throw r0
        Lc3:
            boolean r3 = r12.isEmpty()
            if (r3 == 0) goto Lfd
            java.lang.Class<java.io.File> r2 = java.io.File.class
            Kc.i<?> r3 = r0.f10939b
            java.lang.Class<Transcode> r3 = r3.f10793k
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto Ld7
            goto L16e
        Ld7:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r1)
            Kc.i<?> r1 = r0.f10939b
            java.lang.Object r1 = r1.f10786d
            java.lang.Class r1 = r1.getClass()
            r3.append(r1)
            java.lang.String r1 = " to "
            r3.append(r1)
            Kc.i<?> r0 = r0.f10939b
            java.lang.Class<Transcode> r0 = r0.f10793k
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        Lfd:
            java.util.List<Oc.r<java.io.File, ?>> r1 = r0.f10943f
            r3 = 1
            if (r1 == 0) goto L158
            int r5 = r0.f10944g
            int r1 = r1.size()
            if (r5 >= r1) goto L158
            r0.f10945h = r10
        L10c:
            if (r4 != 0) goto L157
            int r1 = r0.f10944g
            java.util.List<Oc.r<java.io.File, ?>> r2 = r0.f10943f
            int r2 = r2.size()
            if (r1 >= r2) goto L157
            java.util.List<Oc.r<java.io.File, ?>> r1 = r0.f10943f
            int r2 = r0.f10944g
            int r5 = r2 + 1
            r0.f10944g = r5
            java.lang.Object r1 = r1.get(r2)
            Oc.r r1 = (Oc.r) r1
            java.io.File r2 = r0.f10946j
            Kc.i<?> r5 = r0.f10939b
            int r6 = r5.f10787e
            int r7 = r5.f10788f
            Ic.i r5 = r5.f10791i
            Oc.r$a r1 = r1.b(r2, r6, r7, r5)
            r0.f10945h = r1
            Oc.r$a<?> r1 = r0.f10945h
            if (r1 == 0) goto L10c
            Kc.i<?> r1 = r0.f10939b
            Oc.r$a<?> r2 = r0.f10945h
            com.bumptech.glide.load.data.d<Data> r2 = r2.f14975c
            java.lang.Class r2 = r2.a()
            Kc.t r1 = r1.c(r2)
            if (r1 == 0) goto L10c
            Oc.r$a<?> r1 = r0.f10945h
            com.bumptech.glide.load.data.d<Data> r1 = r1.f14975c
            Kc.i<?> r2 = r0.f10939b
            com.bumptech.glide.g r2 = r2.f10796o
            r1.e(r2, r0)
            r4 = r3
            goto L10c
        L157:
            return r4
        L158:
            int r1 = r0.f10941d
            int r1 = r1 + r3
            r0.f10941d = r1
            int r5 = r12.size()
            if (r1 < r5) goto L171
            int r1 = r0.f10940c
            int r1 = r1 + r3
            r0.f10940c = r1
            int r3 = r2.size()
            if (r1 < r3) goto L16f
        L16e:
            return r4
        L16f:
            r0.f10941d = r4
        L171:
            int r1 = r0.f10940c
            java.lang.Object r1 = r2.get(r1)
            r15 = r1
            Ic.f r15 = (Ic.f) r15
            int r1 = r0.f10941d
            java.lang.Object r1 = r12.get(r1)
            java.lang.Class r1 = (java.lang.Class) r1
            Kc.i<?> r3 = r0.f10939b
            Ic.m r19 = r3.e(r1)
            Kc.x r13 = new Kc.x
            Kc.i<?> r3 = r0.f10939b
            com.bumptech.glide.e r5 = r3.f10785c
            Lc.g r14 = r5.f52367a
            Ic.f r5 = r3.f10795n
            int r6 = r3.f10787e
            int r7 = r3.f10788f
            Ic.i r8 = r3.f10791i
            r20 = r1
            r16 = r5
            r17 = r6
            r18 = r7
            r21 = r8
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21)
            r0.f10947k = r13
            Kc.m$c r1 = r3.f10790h
            Mc.a r1 = r1.a()
            Kc.x r3 = r0.f10947k
            java.io.File r1 = r1.b(r3)
            r0.f10946j = r1
            if (r1 == 0) goto Lfd
            r0.f10942e = r15
            Kc.i<?> r3 = r0.f10939b
            com.bumptech.glide.e r3 = r3.f10785c
            com.bumptech.glide.h r3 = r3.a()
            java.util.List r1 = r3.f(r1)
            r0.f10943f = r1
            r0.f10944g = r4
            goto Lfd
        L1cb:
            r0 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L1cb
            throw r0
    }

    @Override // com.bumptech.glide.load.data.d.a
    public final void c(java.lang.Exception r4) {
            r3 = this;
            Kc.j r0 = r3.f10938a
            Kc.x r1 = r3.f10947k
            Oc.r$a<?> r3 = r3.f10945h
            com.bumptech.glide.load.data.d<Data> r3 = r3.f14975c
            Ic.a r2 = Ic.a.RESOURCE_DISK_CACHE
            r0.g(r1, r4, r3, r2)
            return
    }

    @Override // Kc.h
    public final void cancel() {
            r0 = this;
            Oc.r$a<?> r0 = r0.f10945h
            if (r0 == 0) goto L9
            com.bumptech.glide.load.data.d<Data> r0 = r0.f14975c
            r0.cancel()
        L9:
            return
    }

    @Override // com.bumptech.glide.load.data.d.a
    public final void f(java.lang.Object r7) {
            r6 = this;
            Kc.j r0 = r6.f10938a
            Ic.f r1 = r6.f10942e
            Oc.r$a<?> r2 = r6.f10945h
            com.bumptech.glide.load.data.d<Data> r3 = r2.f14975c
            Ic.a r4 = Ic.a.RESOURCE_DISK_CACHE
            Kc.x r5 = r6.f10947k
            r2 = r7
            r0.a(r1, r2, r3, r4, r5)
            return
    }
}
