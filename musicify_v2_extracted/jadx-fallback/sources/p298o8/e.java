package p298o8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e<T> implements p298o8.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashMap f67075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashMap f67076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f67077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f67078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.ArrayList f67079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f67080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f67081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.util.ArrayList f67082h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public java.util.ArrayList f67083i;

    public e(java.util.LinkedHashMap r1, java.util.LinkedHashMap r2, java.util.ArrayList r3, java.util.ArrayList r4, int r5) {
            r0 = this;
            r0.<init>()
            r0.f67075a = r1
            r0.f67076b = r2
            r1 = 0
            r0.f67077c = r1
            r0.f67078d = r3
            r0.f67079e = r4
            r0.f67080f = r5
            return
    }

    @Override // p298o8.b
    public final java.util.List<p298o8.h<T>> a(java.lang.String r4) {
            r3 = this;
            java.util.ArrayList r3 = r3.f67078d
            if (r4 != 0) goto L9
            java.util.List r3 = p042bi.v.M0(r3)
            return r3
        L9:
            int r0 = r3.size()
            java.util.ListIterator r0 = r3.listIterator(r0)
        L11:
            boolean r1 = r0.hasPrevious()
            r2 = -1
            if (r1 == 0) goto L2b
            java.lang.Object r1 = r0.previous()
            o8.h r1 = (p298o8.h) r1
            java.lang.String r1 = r1.f67093a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r4)
            if (r1 == 0) goto L11
            int r4 = r0.nextIndex()
            goto L2c
        L2b:
            r4 = r2
        L2c:
            if (r4 != r2) goto L31
            bi.x r3 = p042bi.x.f36258a
            return r3
        L31:
            int r4 = r4 + 1
            int r0 = r3.size()
            java.util.List r3 = r3.subList(r4, r0)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.List r3 = p042bi.v.M0(r3)
            return r3
    }

    @Override // p298o8.b
    public final java.util.List<T> b() {
            r1 = this;
            java.util.ArrayList r0 = r1.f67083i
            if (r0 == 0) goto L5
            return r0
        L5:
            r1.n()
            java.util.ArrayList r1 = r1.f67083i
            kotlin.jvm.internal.l.d(r1)
            return r1
    }

    @Override // p298o8.b
    public final boolean c() {
            r1 = this;
            java.util.ArrayList r0 = r1.f67078d
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L10
            int r0 = r1.f67081g
            int r1 = r1.f67080f
            if (r0 >= r1) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    @Override // p298o8.b
    public final T d(int r2) {
            r1 = this;
            java.util.ArrayList r0 = r1.f67083i
            if (r0 == 0) goto L5
            goto Ld
        L5:
            r1.n()
            java.util.ArrayList r0 = r1.f67083i
            kotlin.jvm.internal.l.d(r0)
        Ld:
            if (r2 < 0) goto L1b
            int r1 = r0.size()
            if (r2 < r1) goto L16
            goto L1b
        L16:
            java.lang.Object r1 = r0.get(r2)
            return r1
        L1b:
            r1 = 0
            return r1
    }

    @Override // p298o8.b
    public final void e(p298o8.h<T> r4) {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List<o8.a<T>> r1 = r4.f67094b
            java.util.Iterator r1 = r1.iterator()
        Lb:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3d
            java.lang.Object r2 = r1.next()
            o8.a r2 = (p298o8.a) r2
            o8.a r2 = r3.k(r2)     // Catch: java.lang.Exception -> L1f
            r0.add(r2)     // Catch: java.lang.Exception -> L1f
            goto Lb
        L1f:
            r4 = move-exception
            java.util.List r0 = p042bi.v.x0(r0)
            java.util.Iterator r0 = r0.iterator()
        L28:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3c
            java.lang.Object r1 = r0.next()
            o8.a r1 = (p298o8.a) r1
            o8.a r1 = r1.a()
            r3.k(r1)
            goto L28
        L3c:
            throw r4
        L3d:
            o8.h r1 = new o8.h
            java.lang.String r4 = r4.f67093a
            r1.<init>(r4, r0)
            java.util.ArrayList r4 = r3.f67078d
            r4.add(r1)
            r4 = 0
            r3.f67081g = r4
            java.util.ArrayList r3 = r3.f67079e
            r3.clear()
            return
    }

    @Override // p298o8.b
    public final java.lang.String f(java.lang.String r1) {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f67076b
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // p298o8.b
    public final boolean g() {
            r0 = this;
            java.util.ArrayList r0 = r0.f67079e
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
    }

    @Override // p298o8.b
    public final java.util.Map<java.lang.String, java.lang.String> getMetadata() {
            r4 = this;
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.ArrayList r4 = r4.f67078d
            java.util.Iterator r4 = r4.iterator()
        Lb:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L35
            java.lang.Object r1 = r4.next()
            o8.h r1 = (p298o8.h) r1
            java.util.List<o8.a<T>> r1 = r1.f67094b
            java.util.Iterator r1 = r1.iterator()
        L1d:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lb
            java.lang.Object r2 = r1.next()
            o8.a r2 = (p298o8.a) r2
            boolean r3 = r2 instanceof o8.a.f
            if (r3 == 0) goto L1d
            o8.a$f r2 = (o8.a.f) r2
            ci.c r2 = r2.f67074a
            r0.putAll(r2)
            goto L1d
        L35:
            return r0
    }

    @Override // p298o8.b
    public final void h() {
            r4 = this;
            java.util.ArrayList r0 = r4.f67079e
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L48
            int r1 = p042bi.o.s(r0)
            java.lang.Object r0 = r0.remove(r1)
            o8.h r0 = (p298o8.h) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List<o8.a<T>> r2 = r0.f67094b
            java.util.Iterator r2 = r2.iterator()
        L1d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L35
            java.lang.Object r3 = r2.next()
            o8.a r3 = (p298o8.a) r3
            o8.a r3 = r3.a()
            o8.a r3 = r4.k(r3)
            r1.add(r3)
            goto L1d
        L35:
            o8.h r2 = new o8.h
            java.lang.String r0 = r0.f67093a
            r2.<init>(r0, r1)
            java.util.ArrayList r0 = r4.f67078d
            r0.add(r2)
            int r0 = r4.f67081g
            int r0 = r0 + (-1)
            r4.f67081g = r0
            return
        L48:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Nothing to redo"
            r4.<init>(r0)
            throw r4
    }

    @Override // p298o8.b
    public final void i() {
            r5 = this;
            boolean r0 = r5.c()
            if (r0 == 0) goto L4f
            java.util.ArrayList r0 = r5.f67078d
            int r1 = p042bi.o.s(r0)
            java.lang.Object r0 = r0.remove(r1)
            o8.h r0 = (p298o8.h) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List<o8.a<T>> r2 = r0.f67094b
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.List r2 = p042bi.v.x0(r2)
            java.util.Iterator r2 = r2.iterator()
        L23:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L3c
            java.lang.Object r3 = r2.next()
            o8.a r3 = (p298o8.a) r3
            o8.a r3 = r3.a()
            o8.a r3 = r5.k(r3)
            r4 = 0
            r1.add(r4, r3)
            goto L23
        L3c:
            o8.h r2 = new o8.h
            java.lang.String r0 = r0.f67093a
            r2.<init>(r0, r1)
            java.util.ArrayList r0 = r5.f67079e
            r0.add(r2)
            int r0 = r5.f67081g
            int r0 = r0 + 1
            r5.f67081g = r0
            return
        L4f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Nothing to undo"
            r5.<init>(r0)
            throw r5
    }

    public final p298o8.a.C0786a j(p298o8.a.C0786a r12) {
            r11 = this;
            java.lang.String r0 = r12.f67058a
            java.util.LinkedHashMap r1 = r11.f67076b
            boolean r0 = r1.containsKey(r0)
            java.lang.String r3 = r12.f67058a
            if (r0 != 0) goto L6e
            o8.f r0 = r12.f67061d
            java.lang.String r10 = r11.o(r0)
            if (r10 == 0) goto L1f
            java.lang.Object r2 = r1.get(r10)
            kotlin.jvm.internal.l.d(r2)
            java.lang.String r2 = (java.lang.String) r2
        L1d:
            r6 = r2
            goto L21
        L1f:
            r2 = 0
            goto L1d
        L21:
            long r4 = r11.f67077c
            r7 = 1
            long r8 = r4 + r7
            java.lang.String r2 = "id"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "positionUUID"
            java.lang.String r4 = r12.f67059b
            kotlin.jvm.internal.l.g(r4, r2)
            o8.g r2 = new o8.g
            r7 = 0
            T r5 = r12.f67060c
            r2.<init>(r3, r4, r5, r6, r7, r8)
            java.util.LinkedHashMap r5 = r11.f67075a
            r5.put(r4, r2)
            r1.put(r3, r4)
            r11.f67077c = r8
            java.util.ArrayList r1 = r11.f67082h
            if (r1 == 0) goto L5f
            if (r10 == 0) goto L52
            int r2 = r1.indexOf(r10)
            int r2 = r2 + 1
            goto L53
        L52:
            r2 = 0
        L53:
            r1.add(r2, r3)
            java.util.ArrayList r11 = r11.f67083i
            if (r11 == 0) goto L5f
            T r1 = r12.f67060c
            r11.add(r2, r1)
        L5f:
            java.lang.String r11 = "position"
            kotlin.jvm.internal.l.g(r0, r11)
            o8.a$a r2 = new o8.a$a
            T r5 = r12.f67060c
            r7 = r4
            r6 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
        L6e:
            java.lang.String r11 = "ID '"
            java.lang.String r12 = "' already exists"
            java.lang.String r11 = F9.j.c(r11, r3, r12)
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
    }

    public final p298o8.a<T> k(p298o8.a<T> r23) {
            r22 = this;
            r0 = r22
            r1 = r23
            boolean r2 = r1 instanceof p298o8.a.C0786a
            if (r2 == 0) goto Lf
            o8.a$a r1 = (p298o8.a.C0786a) r1
            o8.a$a r0 = r0.j(r1)
            return r0
        Lf:
            boolean r2 = r1 instanceof o8.a.d
            if (r2 == 0) goto L1a
            o8.a$d r1 = (o8.a.d) r1
            o8.a$d r0 = r0.l(r1)
            return r0
        L1a:
            boolean r2 = r1 instanceof o8.a.c
            if (r2 == 0) goto L12d
            o8.a$c r1 = (o8.a.c) r1
            java.lang.String r2 = r1.f67064a
            java.util.LinkedHashMap r4 = r0.f67076b
            java.lang.Object r2 = r4.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r5 = "' does not exist"
            java.lang.String r6 = "ID '"
            java.lang.String r8 = r1.f67064a
            if (r2 == 0) goto L123
            java.util.LinkedHashMap r7 = r0.f67075a
            java.lang.Object r9 = r7.get(r2)
            r10 = r9
            o8.g r10 = (p298o8.g) r10
            if (r10 == 0) goto L119
            boolean r9 = r10.f67091e
            if (r9 != 0) goto L10b
            java.util.ArrayList r5 = r0.m()
            java.lang.String r6 = r10.f67087a
            int r6 = r5.indexOf(r6)
            if (r6 <= 0) goto L56
            int r6 = r6 + (-1)
            java.lang.Object r5 = r5.get(r6)
            java.lang.String r5 = (java.lang.String) r5
            goto L57
        L56:
            r5 = 0
        L57:
            if (r5 == 0) goto L63
            java.lang.Object r5 = r4.get(r5)
            kotlin.jvm.internal.l.d(r5)
            java.lang.String r5 = (java.lang.String) r5
            goto L64
        L63:
            r5 = 0
        L64:
            o8.f r6 = r1.f67066c
            java.lang.String r9 = r0.o(r6)
            if (r9 == 0) goto L85
            boolean r11 = r9.equals(r8)
            if (r11 != 0) goto L7d
            java.lang.Object r9 = r4.get(r9)
            kotlin.jvm.internal.l.d(r9)
            java.lang.String r9 = (java.lang.String) r9
            r12 = r9
            goto L86
        L7d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Cannot move an item after itself"
            r0.<init>(r1)
            throw r0
        L85:
            r12 = 0
        L86:
            long r13 = r0.f67077c
            r15 = 1
            long r13 = r13 + r15
            java.util.Set r9 = r7.entrySet()
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.List r9 = p042bi.v.M0(r9)
            java.util.Iterator r9 = r9.iterator()
        L99:
            boolean r11 = r9.hasNext()
            if (r11 == 0) goto Ld3
            java.lang.Object r11 = r9.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r15 = r11.getKey()
            java.lang.String r15 = (java.lang.String) r15
            java.lang.Object r11 = r11.getValue()
            o8.g r11 = (p298o8.g) r11
            boolean r16 = kotlin.jvm.internal.l.c(r15, r2)
            if (r16 != 0) goto L99
            java.lang.String r3 = r11.f67090d
            boolean r3 = kotlin.jvm.internal.l.c(r3, r2)
            if (r3 == 0) goto L99
            java.lang.String r3 = r10.f67090d
            r21 = 55
            r17 = 0
            r19 = 0
            r18 = r3
            r16 = r11
            o8.g r3 = p298o8.g.a(r16, r17, r18, r19, r21)
            r7.put(r15, r3)
            goto L99
        Ld3:
            r7.remove(r2)
            r15 = 21
            java.lang.String r11 = r1.f67065b
            o8.g r2 = p298o8.g.a(r10, r11, r12, r13, r15)
            r7.put(r11, r2)
            java.lang.String r9 = r1.f67065b
            r4.put(r8, r9)
            r0.f67077c = r13
            r1 = 0
            r0.f67082h = r1
            r0.f67083i = r1
            java.lang.String r0 = "previousPositionUUID"
            java.lang.String r11 = r10.f67088b
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "newPositionUUID"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "position"
            kotlin.jvm.internal.l.g(r6, r0)
            o8.a$c r7 = new o8.a$c
            r12 = r5
            r10 = r6
            r7.<init>(r8, r9, r10, r11, r12)
            return r7
        L10b:
            java.lang.String r0 = F9.j.c(r6, r8, r5)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L119:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = F9.j.c(r6, r8, r5)
            r0.<init>(r1)
            throw r0
        L123:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = F9.j.c(r6, r8, r5)
            r0.<init>(r1)
            throw r0
        L12d:
            boolean r2 = r1 instanceof o8.a.e
            if (r2 == 0) goto L16a
            o8.a$e r1 = (o8.a.e) r1
            java.util.ArrayList r2 = r0.m()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.List r2 = p042bi.v.x0(r2)
            java.util.Iterator r2 = r2.iterator()
        L144:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L161
            java.lang.Object r4 = r2.next()
            java.lang.String r4 = (java.lang.String) r4
            o8.a$d r5 = new o8.a$d
            r6 = 14
            r7 = 0
            r5.<init>(r6, r7, r4, r7)
            o8.a$d r4 = r0.l(r5)
            r5 = 0
            r3.add(r5, r4)
            goto L144
        L161:
            r1.getClass()
            o8.a$e r0 = new o8.a$e
            r0.<init>(r3)
            return r0
        L16a:
            boolean r2 = r1 instanceof o8.a.b
            if (r2 == 0) goto L18d
            o8.a$b r1 = (o8.a.b) r1
            java.util.List<o8.a$d<T>> r2 = r1.f67063a
            java.util.Iterator r2 = r2.iterator()
        L176:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L18c
            java.lang.Object r3 = r2.next()
            o8.a$d r3 = (o8.a.d) r3
            o8.a r3 = r3.a()
            o8.a$a r3 = (p298o8.a.C0786a) r3
            r0.j(r3)
            goto L176
        L18c:
            return r1
        L18d:
            boolean r0 = r1 instanceof o8.a.f
            if (r0 == 0) goto L192
            return r1
        L192:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
    }

    public final o8.a.d l(o8.a.d r13) {
            r12 = this;
            java.lang.String r0 = r13.f67069a
            java.util.LinkedHashMap r1 = r12.f67076b
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r2 = "' does not exist"
            java.lang.String r3 = "ID '"
            java.lang.String r13 = r13.f67069a
            if (r0 == 0) goto L94
            java.util.LinkedHashMap r4 = r12.f67075a
            java.lang.Object r5 = r4.get(r0)
            r6 = r5
            o8.g r6 = (p298o8.g) r6
            if (r6 == 0) goto L8a
            boolean r5 = r6.f67091e
            if (r5 != 0) goto L7c
            java.util.ArrayList r2 = r12.m()
            java.lang.String r3 = r6.f67087a
            int r3 = r2.indexOf(r3)
            r5 = 0
            if (r3 <= 0) goto L37
            int r3 = r3 + (-1)
            java.lang.Object r2 = r2.get(r3)
            java.lang.String r2 = (java.lang.String) r2
            goto L38
        L37:
            r2 = r5
        L38:
            if (r2 == 0) goto L44
            java.lang.Object r2 = r1.get(r2)
            kotlin.jvm.internal.l.d(r2)
            r5 = r2
            java.lang.String r5 = (java.lang.String) r5
        L44:
            r8 = 0
            r9 = 0
            r7 = 0
            r11 = 47
            o8.g r2 = p298o8.g.a(r6, r7, r8, r9, r11)
            r4.put(r0, r2)
            r1.remove(r13)
            java.util.ArrayList r0 = r12.f67082h
            if (r0 == 0) goto L68
            int r1 = r0.indexOf(r13)
            if (r1 < 0) goto L68
            r0.remove(r1)
            java.util.ArrayList r12 = r12.f67083i
            if (r12 == 0) goto L68
            r12.remove(r1)
        L68:
            java.lang.String r12 = r6.f67088b
            java.lang.String r0 = "positionUUID"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r13, r0)
            o8.a$d r0 = new o8.a$d
            T r1 = r6.f67089c
            r0.<init>(r13, r1, r12, r5)
            return r0
        L7c:
            java.lang.String r12 = F9.j.c(r3, r13, r2)
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r12 = r12.toString()
            r13.<init>(r12)
            throw r13
        L8a:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r13 = F9.j.c(r3, r13, r2)
            r12.<init>(r13)
            throw r12
        L94:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r13 = F9.j.c(r3, r13, r2)
            r12.<init>(r13)
            throw r12
    }

    public final java.util.ArrayList m() {
            r1 = this;
            java.util.ArrayList r0 = r1.f67082h
            if (r0 == 0) goto L5
            return r0
        L5:
            r1.n()
            java.util.ArrayList r1 = r1.f67082h
            kotlin.jvm.internal.l.d(r1)
            return r1
    }

    public final void n() {
            r9 = this;
            java.util.ArrayList r0 = r9.f67082h
            if (r0 == 0) goto L5
            return
        L5:
            java.util.LinkedHashMap r0 = r9.f67075a
            java.util.Collection r1 = r0.values()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L16:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L39
            java.lang.Object r3 = r1.next()
            r4 = r3
            o8.g r4 = (p298o8.g) r4
            java.lang.String r4 = r4.f67090d
            java.lang.Object r5 = r2.get(r4)
            if (r5 != 0) goto L33
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r2.put(r4, r5)
        L33:
            java.util.List r5 = (java.util.List) r5
            r5.add(r3)
            goto L16
        L39:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            bi.l r3 = new bi.l
            r3.<init>()
            r4 = 0
            java.lang.Object r5 = r2.get(r4)
            java.util.List r5 = (java.util.List) r5
            if (r5 == 0) goto L58
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            o8.c r6 = new o8.c
            r6.<init>()
            java.util.List r5 = p042bi.v.E0(r5, r6)
            goto L5a
        L58:
            bi.x r5 = p042bi.x.f36258a
        L5a:
            r6 = r5
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L66
            r3.addLast(r5)
        L66:
            boolean r5 = r3.isEmpty()
            if (r5 != 0) goto Lb6
            java.lang.Object r5 = r3.removeLast()
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r6 = p042bi.v.b0(r5)
            o8.g r6 = (p298o8.g) r6
            int r7 = r5.size()
            r8 = 1
            if (r7 <= r8) goto L8a
            int r7 = r5.size()
            java.util.List r5 = r5.subList(r8, r7)
            r3.addLast(r5)
        L8a:
            java.lang.String r5 = r6.f67088b
            r1.add(r5)
            java.lang.String r5 = r6.f67088b
            java.lang.Object r5 = r2.get(r5)
            java.util.List r5 = (java.util.List) r5
            if (r5 == 0) goto La5
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            o8.d r6 = new o8.d
            r6.<init>()
            java.util.List r5 = p042bi.v.E0(r5, r6)
            goto La6
        La5:
            r5 = r4
        La6:
            r6 = r5
            java.util.Collection r6 = (java.util.Collection) r6
            if (r6 == 0) goto L66
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto Lb2
            goto L66
        Lb2:
            r3.addLast(r5)
            goto L66
        Lb6:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        Lbf:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto Ld7
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r3 = r0.get(r3)
            o8.g r3 = (p298o8.g) r3
            if (r3 == 0) goto Lbf
            r2.add(r3)
            goto Lbf
        Ld7:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r2.iterator()
        Le0:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lf5
            java.lang.Object r2 = r1.next()
            r3 = r2
            o8.g r3 = (p298o8.g) r3
            boolean r3 = r3.f67091e
            if (r3 != 0) goto Le0
            r0.add(r2)
            goto Le0
        Lf5:
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r3 = p042bi.p.A(r0, r2)
            r1.<init>(r3)
            java.util.Iterator r3 = r0.iterator()
        L104:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L116
            java.lang.Object r4 = r3.next()
            o8.g r4 = (p298o8.g) r4
            java.lang.String r4 = r4.f67087a
            r1.add(r4)
            goto L104
        L116:
            java.util.ArrayList r1 = p042bi.v.O0(r1)
            r9.f67082h = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L129:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L13b
            java.lang.Object r2 = r0.next()
            o8.g r2 = (p298o8.g) r2
            T r2 = r2.f67089c
            r1.add(r2)
            goto L129
        L13b:
            java.util.ArrayList r0 = p042bi.v.O0(r1)
            r9.f67083i = r0
            return
    }

    public final java.lang.String o(p298o8.f r3) {
            r2 = this;
            boolean r0 = r3 instanceof o8.f.b
            if (r0 == 0) goto L6
            r2 = 0
            return r2
        L6:
            boolean r0 = r3 instanceof o8.f.c
            if (r0 == 0) goto L15
            java.util.ArrayList r2 = r2.m()
            java.lang.Object r2 = p042bi.v.m0(r2)
            java.lang.String r2 = (java.lang.String) r2
            return r2
        L15:
            boolean r0 = r3 instanceof o8.f.a
            if (r0 == 0) goto L4e
            o8.f$a r3 = (o8.f.a) r3
            java.lang.String r0 = r3.f67084a
            java.util.LinkedHashMap r2 = r2.f67075a
            java.lang.Object r2 = r2.get(r0)
            o8.g r2 = (p298o8.g) r2
            java.lang.String r3 = r3.f67084a
            java.lang.String r0 = "positionUUID '"
            if (r2 == 0) goto L42
            boolean r1 = r2.f67091e
            if (r1 != 0) goto L32
            java.lang.String r2 = r2.f67087a
            return r2
        L32:
            java.lang.String r2 = "' references a removed item"
            java.lang.String r2 = F9.j.c(r0, r3, r2)
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L42:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "' does not exist"
            java.lang.String r3 = F9.j.c(r0, r3, r1)
            r2.<init>(r3)
            throw r2
        L4e:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
    }

    @Override // p298o8.b
    public final int size() {
            r2 = this;
            java.util.LinkedHashMap r2 = r2.f67075a
            java.util.Collection r2 = r2.values()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r0 = r2 instanceof java.util.Collection
            r1 = 0
            if (r0 == 0) goto L17
            r0 = r2
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L17
            return r1
        L17:
            java.util.Iterator r2 = r2.iterator()
        L1b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L35
            java.lang.Object r0 = r2.next()
            o8.g r0 = (p298o8.g) r0
            boolean r0 = r0.f67091e
            if (r0 != 0) goto L1b
            int r1 = r1 + 1
            if (r1 < 0) goto L30
            goto L1b
        L30:
            p042bi.o.y()
            r2 = 0
            throw r2
        L35:
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.util.ArrayList r0 = r3.m()
            int r3 = r3.size()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "OrderedList(ids="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", size="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
