package Bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class e implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1452a;

    public /* synthetic */ e(int r1) {
            r0 = this;
            r0.f1452a = r1
            r0.<init>()
            return
    }

    public e(android.content.Context r2) {
            r1 = this;
            r0 = 1
            r1.f1452a = r0
            r1.<init>()
            r2.getApplicationContext()
            return
    }

    public static final void b(java.util.List r3, java.lang.Object r4, androidx.paging.n0 r5, androidx.paging.n0 r6, int r7, int r8) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            if (r5 == 0) goto Lb
            int[] r5 = r5.f32826a
            goto Lc
        Lb:
            r5 = r0
        Lc:
            if (r6 == 0) goto L10
            int[] r0 = r6.f32826a
        L10:
            if (r5 == 0) goto L43
            if (r0 == 0) goto L43
            int[] r5 = p242la.C5335f0.E(r5, r0)
            java.util.LinkedHashSet r6 = new java.util.LinkedHashSet
            int r0 = r5.length
            int r0 = p042bi.G.n(r0)
            r6.<init>(r0)
            int r0 = r5.length
            r1 = 0
        L24:
            if (r1 >= r0) goto L32
            r2 = r5[r1]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r6.add(r2)
            int r1 = r1 + 1
            goto L24
        L32:
            java.util.List r5 = p042bi.v.M0(r6)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.List r5 = p042bi.v.D0(r5)
            java.util.Collection r5 = (java.util.Collection) r5
            int[] r5 = p042bi.v.L0(r5)
            goto L4d
        L43:
            if (r5 != 0) goto L49
            if (r0 == 0) goto L49
            r5 = r0
            goto L4d
        L49:
            if (r5 == 0) goto L65
            if (r0 != 0) goto L65
        L4d:
            if (r4 != 0) goto L50
            return
        L50:
            androidx.paging.n0 r6 = new androidx.paging.n0
            java.util.List r4 = Bd.c.l(r4)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.util.List r8 = Bd.c.l(r8)
            r6.<init>(r5, r4, r7, r8)
            r3.add(r6)
            return
        L65:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Separator page expected adjacentPageBefore or adjacentPageAfter, but both were null."
            r3.<init>(r4)
            throw r3
    }

    public static final int c(p295o5.c r2, java.lang.String r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = d(r2, r3)
            if (r0 < 0) goto Lc
            return r0
        Lc:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "`"
            r0.<init>(r1)
            r0.append(r3)
            r3 = 96
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            int r2 = d(r2, r3)
            if (r2 < 0) goto L26
            return r2
        L26:
            r2 = -1
            return r2
    }

    public static final int d(p295o5.c r3, java.lang.String r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r3 instanceof p197j5.g
            if (r0 != 0) goto L25
            int r0 = r3.R()
            r1 = 0
        L13:
            if (r1 >= r0) goto L23
            java.lang.String r2 = r3.s0(r1)
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L20
            return r1
        L20:
            int r1 = r1 + 1
            goto L13
        L23:
            r3 = -1
            return r3
        L25:
            j5.g r3 = (p197j5.g) r3
            r3 = 0
            throw r3
    }

    public static final int e(p295o5.c r1, java.lang.String r2) {
            java.lang.String r0 = "stmt"
            kotlin.jvm.internal.l.g(r1, r0)
            int r1 = c(r1, r2)
            return r1
    }

    public static final int f(p295o5.c r7, java.lang.String r8) {
            java.lang.String r0 = "stmt"
            kotlin.jvm.internal.l.g(r7, r0)
            int r0 = c(r7, r8)
            if (r0 < 0) goto Lc
            return r0
        Lc:
            int r0 = r7.R()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r2 = 0
        L16:
            if (r2 >= r0) goto L22
            java.lang.String r3 = r7.s0(r2)
            r1.add(r3)
            int r2 = r2 + 1
            goto L16
        L22:
            r4 = 0
            r6 = 63
            r2 = 0
            r3 = 0
            r5 = 0
            java.lang.String r7 = p042bi.v.j0(r1, r2, r3, r4, r5, r6)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Column '"
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r8 = "' does not exist. Available columns: ["
            r1.append(r8)
            r1.append(r7)
            r7 = 93
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r0.<init>(r7)
            throw r0
    }

    public static final Nj.C1709l g(kotlin.coroutines.Continuation r6) {
            boolean r0 = r6 instanceof Uj.C2508g
            if (r0 != 0) goto Lb
            Nj.l r0 = new Nj.l
            r1 = 1
            r0.<init>(r1, r6)
            return r0
        Lb:
            r0 = r6
            Uj.g r0 = (Uj.C2508g) r0
        Le:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Uj.C2508g.f22926h
            java.lang.Object r2 = r1.get(r0)
            Uj.y r3 = Uj.C2509h.f22932b
            r4 = 0
            if (r2 != 0) goto L1e
            r1.set(r0, r3)
            r2 = r4
            goto L2a
        L1e:
            boolean r5 = r2 instanceof Nj.C1709l
            if (r5 == 0) goto L60
        L22:
            boolean r5 = r1.compareAndSet(r0, r2, r3)
            if (r5 == 0) goto L59
            Nj.l r2 = (Nj.C1709l) r2
        L2a:
            if (r2 == 0) goto L52
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1709l.f13638g
            java.lang.Object r1 = r0.get(r2)
            boolean r3 = r1 instanceof Nj.C1724t
            if (r3 == 0) goto L40
            Nj.t r1 = (Nj.C1724t) r1
            java.lang.Object r1 = r1.f13658d
            if (r1 == 0) goto L40
            r2.n()
            goto L4e
        L40:
            r1 = 536870911(0x1fffffff, float:1.0842021E-19)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = Nj.C1709l.f13637f
            r3.set(r2, r1)
            Nj.b r1 = Nj.C1689b.f13600a
            r0.set(r2, r1)
            r4 = r2
        L4e:
            if (r4 != 0) goto L51
            goto L52
        L51:
            return r4
        L52:
            Nj.l r0 = new Nj.l
            r1 = 2
            r0.<init>(r1, r6)
            return r0
        L59:
            java.lang.Object r5 = r1.get(r0)
            if (r5 == r2) goto L22
            goto Le
        L60:
            if (r2 == r3) goto Le
            boolean r1 = r2 instanceof java.lang.Throwable
            if (r1 == 0) goto L67
            goto Le
        L67:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Inconsistent state "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
    }

    public static final java.lang.Object h(androidx.paging.n0 r10, T4.m0 r11, p150gi.c r12) {
            boolean r0 = r12 instanceof T4.n0
            if (r0 == 0) goto L13
            r0 = r12
            T4.n0 r0 = (T4.n0) r0
            int r1 = r0.f21036j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21036j = r1
            goto L18
        L13:
            T4.n0 r0 = new T4.n0
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f21035h
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f21036j
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3b
            int r10 = r0.f21034g
            int r11 = r0.f21033f
            java.lang.Object r2 = r0.f21032e
            java.util.ArrayList r4 = r0.f21031d
            java.util.ArrayList r5 = r0.f21030c
            oi.q r6 = r0.f21029b
            androidx.paging.n0 r7 = r0.f21028a
            p020ai.r.b(r12)
            r9 = r4
            r4 = r0
            r0 = r6
        L37:
            r6 = r5
            r5 = r9
            goto Lbc
        L3b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L43:
            p020ai.r.b(r12)
            java.util.List<T> r12 = r10.f32827b
            boolean r12 = r12.isEmpty()
            if (r12 == 0) goto L4f
            return r10
        L4f:
            java.util.List<T> r12 = r10.f32827b
            int r2 = r12.size()
            int r2 = r2 + 4
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r2)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r2)
            java.lang.Object r2 = p042bi.v.b0(r12)
            r4.add(r2)
            java.util.List<java.lang.Integer> r2 = r10.f32829d
            if (r2 == 0) goto L77
            java.lang.Object r2 = p042bi.v.b0(r2)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            goto L78
        L77:
            r2 = 0
        L78:
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r2)
            r5.add(r6)
            int r12 = r12.size()
            r2 = r5
            r5 = r4
            r4 = r2
            r2 = r0
            r0 = r11
            r11 = r10
            r10 = r12
            r12 = r3
        L8c:
            if (r12 >= r10) goto Ldb
            java.util.List<T> r6 = r11.f32827b
            java.lang.Object r6 = r6.get(r12)
            int r7 = r12 + (-1)
            java.util.List<T> r8 = r11.f32827b
            java.lang.Object r7 = r8.get(r7)
            r2.f21028a = r11
            r2.f21029b = r0
            r2.f21030c = r5
            r2.f21031d = r4
            r2.f21032e = r6
            r2.f21033f = r12
            r2.f21034g = r10
            r2.f21036j = r3
            java.lang.Object r7 = r0.invoke(r7, r6, r2)
            if (r7 != r1) goto Lb3
            return r1
        Lb3:
            r9 = r7
            r7 = r11
            r11 = r12
            r12 = r9
            r9 = r4
            r4 = r2
            r2 = r6
            goto L37
        Lbc:
            if (r12 == 0) goto Lc9
            r6.add(r12)
            java.lang.Integer r12 = new java.lang.Integer
            r12.<init>(r11)
            r5.add(r12)
        Lc9:
            r6.add(r2)
            java.lang.Integer r12 = new java.lang.Integer
            r12.<init>(r11)
            r5.add(r12)
            int r12 = r11 + 1
            r2 = r4
            r4 = r5
            r5 = r6
            r11 = r7
            goto L8c
        Ldb:
            int r10 = r5.size()
            java.util.List<T> r12 = r11.f32827b
            int r12 = r12.size()
            if (r10 != r12) goto Le8
            return r11
        Le8:
            androidx.paging.n0 r10 = new androidx.paging.n0
            int[] r12 = r11.f32826a
            int r11 = r11.f32828c
            r10.<init>(r12, r5, r11, r4)
            return r10
    }

    public static final boolean i(Ei.InterfaceC1072e r1) {
            java.util.LinkedHashSet r0 = Bi.d.f1451a
            boolean r0 = p151gj.h.l(r1)
            if (r0 == 0) goto L1e
            java.util.LinkedHashSet r0 = Bi.d.f1451a
            dj.b r1 = p232kj.d.f(r1)
            if (r1 == 0) goto L15
            dj.b r1 = r1.e()
            goto L16
        L15:
            r1 = 0
        L16:
            boolean r1 = p042bi.v.T(r0, r1)
            if (r1 == 0) goto L1e
            r1 = 1
            return r1
        L1e:
            r1 = 0
            return r1
    }

    public static final java.util.ArrayList j(java.util.Map r4, p308oi.l r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L12:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L47
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            O4.r r2 = (O4.r) r2
            if (r2 == 0) goto L2d
            boolean r3 = r2.f14717b
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            goto L2e
        L2d:
            r3 = 0
        L2e:
            kotlin.jvm.internal.l.d(r3)
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L12
            boolean r2 = r2.f14718c
            if (r2 != 0) goto L12
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            r0.put(r2, r1)
            goto L12
        L47:
            java.util.Set r4 = r0.keySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r4 = r4.iterator()
        L56:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L73
            java.lang.Object r1 = r4.next()
            r2 = r1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r2 = r5.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L56
            r0.add(r1)
            goto L56
        L73:
            return r0
    }

    public static final p319p9.a k(com.apple.android.music.mediaapi.models.MediaEntity r5, java.lang.Long r6, java.util.Map r7) {
            p9.a r0 = new p9.a
            r0.<init>()
            java.lang.String r1 = r5.getId()
            kotlin.jvm.internal.l.d(r1)
            r0.f68159a = r1
            java.lang.String r1 = r5.getType()
            kotlin.jvm.internal.l.d(r1)
            r0.f68160b = r1
            if (r6 == 0) goto L1e
            long r1 = r6.longValue()
            goto L20
        L1e:
            r1 = 60
        L20:
            long r3 = C9.G.e()
            long r3 = r3 + r1
            java.lang.Long r6 = java.lang.Long.valueOf(r3)
            r0.f68162d = r6
            java.lang.String r5 = p474x9.a2.d(r5)
            r0.f68163e = r5
            int r5 = r5.length()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r0.f68164f = r5
            if (r7 == 0) goto L42
            int r5 = r7.hashCode()
            goto L43
        L42:
            r5 = 0
        L43:
            r0.f68161c = r5
            return r0
    }

    public static java.util.List l(java.util.List r1) {
            if (r1 != 0) goto L5
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            return r1
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r1)
            java.util.List r1 = java.util.Collections.unmodifiableList(r0)
            return r1
    }

    public static /* synthetic */ java.lang.String m(int r1, java.lang.String r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f1452a
            switch(r2) {
                case 4: goto L17;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.z()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L17:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.b()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
    }
}
