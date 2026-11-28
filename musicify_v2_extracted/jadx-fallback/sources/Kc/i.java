package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i<Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f10783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f10784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.bumptech.glide.e f10785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Object f10786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10788f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.Class<?> f10789g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Kc.m.c f10790h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Ic.i f10791i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p103ed.b f10792j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.Class<Transcode> f10793k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f10794m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Ic.f f10795n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.bumptech.glide.g f10796o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Kc.l f10797p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f10798q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f10799r;

    public i() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f10783a = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f10784b = r0
            return
    }

    public final java.util.ArrayList a() {
            r8 = this;
            boolean r0 = r8.f10794m
            java.util.ArrayList r1 = r8.f10784b
            if (r0 != 0) goto L4b
            r0 = 1
            r8.f10794m = r0
            r1.clear()
            java.util.ArrayList r8 = r8.b()
            int r0 = r8.size()
            r2 = 0
            r3 = r2
        L16:
            if (r3 >= r0) goto L4b
            java.lang.Object r4 = r8.get(r3)
            Oc.r$a r4 = (Oc.r.a) r4
            Ic.f r5 = r4.f14973a
            boolean r5 = r1.contains(r5)
            if (r5 != 0) goto L2b
            Ic.f r5 = r4.f14973a
            r1.add(r5)
        L2b:
            r5 = r2
        L2c:
            java.util.List<Ic.f> r6 = r4.f14974b
            int r7 = r6.size()
            if (r5 >= r7) goto L48
            java.lang.Object r7 = r6.get(r5)
            boolean r7 = r1.contains(r7)
            if (r7 != 0) goto L45
            java.lang.Object r6 = r6.get(r5)
            r1.add(r6)
        L45:
            int r5 = r5 + 1
            goto L2c
        L48:
            int r3 = r3 + 1
            goto L16
        L4b:
            return r1
    }

    public final java.util.ArrayList b() {
            r9 = this;
            boolean r0 = r9.l
            java.util.ArrayList r1 = r9.f10783a
            if (r0 != 0) goto L39
            r0 = 1
            r9.l = r0
            r1.clear()
            com.bumptech.glide.e r0 = r9.f10785c
            com.bumptech.glide.h r0 = r0.a()
            java.lang.Object r2 = r9.f10786d
            java.util.List r0 = r0.f(r2)
            int r2 = r0.size()
            r3 = 0
        L1d:
            if (r3 >= r2) goto L39
            java.lang.Object r4 = r0.get(r3)
            Oc.r r4 = (Oc.r) r4
            java.lang.Object r5 = r9.f10786d
            int r6 = r9.f10787e
            int r7 = r9.f10788f
            Ic.i r8 = r9.f10791i
            Oc.r$a r4 = r4.b(r5, r6, r7, r8)
            if (r4 == 0) goto L36
            r1.add(r4)
        L36:
            int r3 = r3 + 1
            goto L1d
        L39:
            return r1
    }

    public final <Data> Kc.t<Data, ?, Transcode> c(java.lang.Class<Data> r17) {
            r16 = this;
            r0 = r16
            r1 = r17
            com.bumptech.glide.e r2 = r0.f10785c
            com.bumptech.glide.h r7 = r2.a()
            java.lang.Class<?> r8 = r0.f10789g
            java.lang.Class<Transcode> r9 = r0.f10793k
            Zc.b r0 = r7.f52387i
            java.util.concurrent.atomic.AtomicReference<ed.k> r2 = r0.f28320b
            r10 = 0
            java.lang.Object r2 = r2.getAndSet(r10)
            ed.k r2 = (p103ed.k) r2
            if (r2 != 0) goto L20
            ed.k r2 = new ed.k
            r2.<init>()
        L20:
            r2.f57239a = r1
            r2.f57240b = r8
            r2.f57241c = r9
            F.a<ed.k, Kc.t<?, ?, ?>> r3 = r0.f28319a
            monitor-enter(r3)
            F.a<ed.k, Kc.t<?, ?, ?>> r4 = r0.f28319a     // Catch: java.lang.Throwable -> L179
            java.lang.Object r4 = r4.get(r2)     // Catch: java.lang.Throwable -> L179
            Kc.t r4 = (Kc.t) r4     // Catch: java.lang.Throwable -> L179
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L179
            java.util.concurrent.atomic.AtomicReference<ed.k> r0 = r0.f28320b
            r0.set(r2)
            Zc.b r0 = r7.f52387i
            r0.getClass()
            Kc.t<?, ?, ?> r0 = Zc.b.f28318c
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L45
            return r10
        L45:
            if (r4 != 0) goto L178
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            Zc.d r0 = r7.f52381c
            java.util.ArrayList r0 = r0.b(r1, r8)
            java.util.Iterator r12 = r0.iterator()
        L56:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L145
            java.lang.Object r0 = r12.next()
            r2 = r0
            java.lang.Class r2 = (java.lang.Class) r2
            Wc.d r0 = r7.f52384f
            java.util.ArrayList r0 = r0.a(r2, r9)
            java.util.Iterator r13 = r0.iterator()
        L6d:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto L141
            java.lang.Object r0 = r13.next()
            r3 = r0
            java.lang.Class r3 = (java.lang.Class) r3
            Zc.d r4 = r7.f52381c
            monitor-enter(r4)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lcc
            r0.<init>()     // Catch: java.lang.Throwable -> Lcc
            java.util.ArrayList r5 = r4.f28323a     // Catch: java.lang.Throwable -> Lcc
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> Lcc
        L88:
            boolean r6 = r5.hasNext()     // Catch: java.lang.Throwable -> Lcc
            r15 = 1
            if (r6 == 0) goto Lcf
            java.lang.Object r6 = r5.next()     // Catch: java.lang.Throwable -> Lcc
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> Lcc
            java.util.HashMap r10 = r4.f28324b     // Catch: java.lang.Throwable -> Lcc
            java.lang.Object r6 = r10.get(r6)     // Catch: java.lang.Throwable -> Lcc
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Throwable -> Lcc
            if (r6 != 0) goto La1
        L9f:
            r10 = 0
            goto L88
        La1:
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> Lcc
        La5:
            boolean r10 = r6.hasNext()     // Catch: java.lang.Throwable -> Lcc
            if (r10 == 0) goto L9f
            java.lang.Object r10 = r6.next()     // Catch: java.lang.Throwable -> Lcc
            Zc.d$a r10 = (Zc.d.a) r10     // Catch: java.lang.Throwable -> Lcc
            java.lang.Class<T> r14 = r10.f28325a     // Catch: java.lang.Throwable -> Lcc
            boolean r14 = r14.isAssignableFrom(r1)     // Catch: java.lang.Throwable -> Lcc
            if (r14 == 0) goto Lc3
            java.lang.Class<R> r14 = r10.f28326b     // Catch: java.lang.Throwable -> Lcc
            boolean r14 = r2.isAssignableFrom(r14)     // Catch: java.lang.Throwable -> Lcc
            if (r14 == 0) goto Lc3
            r14 = r15
            goto Lc4
        Lc3:
            r14 = 0
        Lc4:
            if (r14 == 0) goto La5
            Ic.k<T, R> r10 = r10.f28327c     // Catch: java.lang.Throwable -> Lcc
            r0.add(r10)     // Catch: java.lang.Throwable -> Lcc
            goto La5
        Lcc:
            r0 = move-exception
            goto L13f
        Lcf:
            monitor-exit(r4)
            Wc.d r5 = r7.f52384f
            monitor-enter(r5)
            boolean r4 = r3.isAssignableFrom(r2)     // Catch: java.lang.Throwable -> L119
            if (r4 == 0) goto Ldf
            Wc.e<?> r4 = Wc.e.f24997a     // Catch: java.lang.Throwable -> L119
            monitor-exit(r5)
        Ldc:
            r5 = r4
            r4 = r0
            goto L10a
        Ldf:
            java.util.ArrayList r4 = r5.f24993a     // Catch: java.lang.Throwable -> L119
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L119
        Le5:
            boolean r6 = r4.hasNext()     // Catch: java.lang.Throwable -> L119
            if (r6 == 0) goto L11e
            java.lang.Object r6 = r4.next()     // Catch: java.lang.Throwable -> L119
            Wc.d$a r6 = (Wc.d.a) r6     // Catch: java.lang.Throwable -> L119
            java.lang.Class<Z> r10 = r6.f24994a     // Catch: java.lang.Throwable -> L119
            boolean r10 = r10.isAssignableFrom(r2)     // Catch: java.lang.Throwable -> L119
            if (r10 == 0) goto L103
            java.lang.Class<R> r10 = r6.f24995b     // Catch: java.lang.Throwable -> L119
            boolean r10 = r3.isAssignableFrom(r10)     // Catch: java.lang.Throwable -> L119
            if (r10 == 0) goto L103
            r10 = r15
            goto L104
        L103:
            r10 = 0
        L104:
            if (r10 == 0) goto L11b
            Wc.c<Z, R> r4 = r6.f24996c     // Catch: java.lang.Throwable -> L119
            monitor-exit(r5)
            goto Ldc
        L10a:
            Kc.k r0 = new Kc.k
            fd.a$c r6 = r7.f52388j
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r11.add(r0)
            r1 = r17
            r10 = 0
            goto L6d
        L119:
            r0 = move-exception
            goto L13d
        L11b:
            r1 = r17
            goto Le5
        L11e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L119
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L119
            r1.<init>()     // Catch: java.lang.Throwable -> L119
            java.lang.String r4 = "No transcoder registered to transcode from "
            r1.append(r4)     // Catch: java.lang.Throwable -> L119
            r1.append(r2)     // Catch: java.lang.Throwable -> L119
            java.lang.String r2 = " to "
            r1.append(r2)     // Catch: java.lang.Throwable -> L119
            r1.append(r3)     // Catch: java.lang.Throwable -> L119
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L119
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L119
            throw r0     // Catch: java.lang.Throwable -> L119
        L13d:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L119
            throw r0
        L13f:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lcc
            throw r0
        L141:
            r1 = r17
            goto L56
        L145:
            boolean r0 = r11.isEmpty()
            if (r0 == 0) goto L151
            r1 = r17
            r2 = r8
            r3 = r9
            r10 = 0
            goto L15e
        L151:
            Kc.t r0 = new Kc.t
            fd.a$c r5 = r7.f52388j
            r1 = r17
            r2 = r8
            r3 = r9
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r10 = r0
        L15e:
            Zc.b r0 = r7.f52387i
            F.a<ed.k, Kc.t<?, ?, ?>> r5 = r0.f28319a
            monitor-enter(r5)
            F.a<ed.k, Kc.t<?, ?, ?>> r0 = r0.f28319a     // Catch: java.lang.Throwable -> L175
            ed.k r4 = new ed.k     // Catch: java.lang.Throwable -> L175
            r4.<init>(r1, r2, r3)     // Catch: java.lang.Throwable -> L175
            if (r10 == 0) goto L16e
            r1 = r10
            goto L170
        L16e:
            Kc.t<?, ?, ?> r1 = Zc.b.f28318c     // Catch: java.lang.Throwable -> L175
        L170:
            r0.put(r4, r1)     // Catch: java.lang.Throwable -> L175
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L175
            return r10
        L175:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L175
            throw r0
        L178:
            return r4
        L179:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L179
            throw r0
    }

    public final <X> Ic.d<X> d(X r5) throws com.bumptech.glide.h.e {
            r4 = this;
            com.bumptech.glide.e r4 = r4.f10785c
            com.bumptech.glide.h r4 = r4.a()
            Zc.a r4 = r4.f52380b
            java.lang.Class r0 = r5.getClass()
            monitor-enter(r4)
            java.util.ArrayList r1 = r4.f28315a     // Catch: java.lang.Throwable -> L2b
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L2b
        L13:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L2b
            if (r2 == 0) goto L2d
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L2b
            Zc.a$a r2 = (Zc.a.C0320a) r2     // Catch: java.lang.Throwable -> L2b
            java.lang.Class<T> r3 = r2.f28316a     // Catch: java.lang.Throwable -> L2b
            boolean r3 = r3.isAssignableFrom(r0)     // Catch: java.lang.Throwable -> L2b
            if (r3 == 0) goto L13
            Ic.d<T> r0 = r2.f28317b     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r4)
            goto L2f
        L2b:
            r5 = move-exception
            goto L42
        L2d:
            monitor-exit(r4)
            r0 = 0
        L2f:
            if (r0 == 0) goto L32
            return r0
        L32:
            com.bumptech.glide.h$e r4 = new com.bumptech.glide.h$e
            java.lang.Class r5 = r5.getClass()
            java.lang.String r0 = "Failed to find source encoder for data class: "
            java.lang.String r5 = Hd.a.c(r5, r0)
            r4.<init>(r5)
            throw r4
        L42:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2b
            throw r5
    }

    public final <Z> Ic.m<Z> e(java.lang.Class<Z> r5) {
            r4 = this;
            ed.b r0 = r4.f10792j
            java.lang.Object r0 = r0.get(r5)
            Ic.m r0 = (Ic.m) r0
            if (r0 != 0) goto L34
            ed.b r1 = r4.f10792j
            java.util.Set r1 = r1.entrySet()
            F.a$a r1 = (F.C1093a.C0045a) r1
            java.util.Iterator r1 = r1.iterator()
        L16:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L34
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.Class r3 = (java.lang.Class) r3
            boolean r3 = r3.isAssignableFrom(r5)
            if (r3 == 0) goto L16
            java.lang.Object r0 = r2.getValue()
            Ic.m r0 = (Ic.m) r0
        L34:
            if (r0 != 0) goto L5f
            ed.b r0 = r4.f10792j
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5c
            boolean r4 = r4.f10798q
            if (r4 != 0) goto L43
            goto L5c
        L43:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Missing transformation for "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = ". If you wish to ignore unknown resource types, use the optional transformation methods."
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.<init>(r5)
            throw r4
        L5c:
            Qc.b r4 = Qc.b.f15819b
            return r4
        L5f:
            return r0
    }
}
