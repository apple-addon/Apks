package vj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final vj.t f77931a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<vj.t.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ vj.t.a[] $VALUES = null;
        public static final vj.t.a ACCEPT_NULL = null;
        public static final vj.t.a NOT_NULL = null;
        public static final vj.t.a START = null;
        public static final vj.t.a UNKNOWN = null;

        /* JADX INFO: renamed from: vj.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0858a extends vj.t.a {
            public C0858a() {
                    r2 = this;
                    java.lang.String r0 = "ACCEPT_NULL"
                    r1 = 1
                    r2.<init>(r0, r1)
                    return
            }

            @Override // vj.t.a
            public final vj.t.a a(p426uj.o0 r1) {
                    r0 = this;
                    java.lang.String r0 = "nextType"
                    kotlin.jvm.internal.l.g(r1, r0)
                    vj.t$a r0 = vj.t.a.e(r1)
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends vj.t.a {
            public b() {
                    r2 = this;
                    java.lang.String r0 = "NOT_NULL"
                    r1 = 3
                    r2.<init>(r0, r1)
                    return
            }

            @Override // vj.t.a
            public final vj.t.a a(p426uj.o0 r2) {
                    r1 = this;
                    java.lang.String r0 = "nextType"
                    kotlin.jvm.internal.l.g(r2, r0)
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends vj.t.a {
            public c() {
                    r2 = this;
                    java.lang.String r0 = "START"
                    r1 = 0
                    r2.<init>(r0, r1)
                    return
            }

            @Override // vj.t.a
            public final vj.t.a a(p426uj.o0 r1) {
                    r0 = this;
                    java.lang.String r0 = "nextType"
                    kotlin.jvm.internal.l.g(r1, r0)
                    vj.t$a r0 = vj.t.a.e(r1)
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends vj.t.a {
            public d() {
                    r2 = this;
                    java.lang.String r0 = "UNKNOWN"
                    r1 = 2
                    r2.<init>(r0, r1)
                    return
            }

            @Override // vj.t.a
            public final vj.t.a a(p426uj.o0 r2) {
                    r1 = this;
                    java.lang.String r0 = "nextType"
                    kotlin.jvm.internal.l.g(r2, r0)
                    vj.t$a r2 = vj.t.a.e(r2)
                    vj.t$a r0 = vj.t.a.ACCEPT_NULL
                    if (r2 != r0) goto Le
                    return r1
                Le:
                    return r2
            }
        }

        static {
                vj.t$a$c r0 = new vj.t$a$c
                r0.<init>()
                vj.t.a.START = r0
                vj.t$a$a r1 = new vj.t$a$a
                r1.<init>()
                vj.t.a.ACCEPT_NULL = r1
                vj.t$a$d r2 = new vj.t$a$d
                r2.<init>()
                vj.t.a.UNKNOWN = r2
                vj.t$a$b r3 = new vj.t$a$b
                r3.<init>()
                vj.t.a.NOT_NULL = r3
                r4 = 4
                vj.t$a[] r4 = new vj.t.a[r4]
                r5 = 0
                r4[r5] = r0
                r0 = 1
                r4[r0] = r1
                r0 = 2
                r4[r0] = r2
                r0 = 3
                r4[r0] = r3
                vj.t.a.$VALUES = r4
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r4)
                vj.t.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static vj.t.a e(p426uj.o0 r3) {
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r3, r0)
                boolean r0 = r3.I0()
                if (r0 == 0) goto Le
                vj.t$a r3 = vj.t.a.ACCEPT_NULL
                return r3
            Le:
                boolean r0 = r3 instanceof p426uj.C6322n
                if (r0 == 0) goto L1e
                r0 = r3
                uj.n r0 = (p426uj.C6322n) r0
                uj.H r0 = r0.f77070b
                boolean r0 = r0 instanceof p426uj.Q
                if (r0 == 0) goto L1e
                vj.t$a r3 = vj.t.a.NOT_NULL
                return r3
            L1e:
                boolean r0 = r3 instanceof p426uj.Q
                if (r0 == 0) goto L25
                vj.t$a r3 = vj.t.a.UNKNOWN
                return r3
            L25:
                r0 = 0
                r1 = 24
                r2 = 0
                uj.X r0 = vj.a.a(r0, r2, r2, r1)
                uj.H r3 = L0.a.r(r3)
                uj.X$b$b r1 = uj.X.b.C0841b.f77029a
                boolean r3 = p426uj.C6311c.a(r0, r3, r1)
                if (r3 == 0) goto L3c
                vj.t$a r3 = vj.t.a.NOT_NULL
                return r3
            L3c:
                vj.t$a r3 = vj.t.a.UNKNOWN
                return r3
        }

        public static vj.t.a valueOf(java.lang.String r1) {
                java.lang.Class<vj.t$a> r0 = vj.t.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                vj.t$a r1 = (vj.t.a) r1
                return r1
        }

        public static vj.t.a[] values() {
                vj.t$a[] r0 = vj.t.a.$VALUES
                java.lang.Object r0 = r0.clone()
                vj.t$a[] r0 = (vj.t.a[]) r0
                return r0
        }

        public abstract vj.t.a a(p426uj.o0 r1);
    }

    static {
            vj.t r0 = new vj.t
            r0.<init>()
            vj.t.f77931a = r0
            return
    }

    public t() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.util.ArrayList a(java.util.AbstractCollection r4, p308oi.p r5) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r4)
            java.util.Iterator r4 = r0.iterator()
            java.lang.String r1 = "iterator(...)"
            kotlin.jvm.internal.l.f(r4, r1)
        Le:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L49
            java.lang.Object r1 = r4.next()
            uj.H r1 = (p426uj.H) r1
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L21
            goto Le
        L21:
            java.util.Iterator r2 = r0.iterator()
        L25:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto Le
            java.lang.Object r3 = r2.next()
            uj.H r3 = (p426uj.H) r3
            if (r3 == r1) goto L25
            kotlin.jvm.internal.l.d(r3)
            kotlin.jvm.internal.l.d(r1)
            java.lang.Object r3 = r5.invoke(r3, r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L25
            r4.remove()
            goto Le
        L49:
            return r0
    }

    public final p426uj.H b(java.util.ArrayList r18) {
            r17 = this;
            r18.size()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r18.iterator()
        Lc:
            boolean r2 = r1.hasNext()
            r3 = 1
            r4 = 10
            if (r2 == 0) goto L68
            java.lang.Object r2 = r1.next()
            uj.H r2 = (p426uj.H) r2
            uj.Y r5 = r2.n0()
            boolean r5 = r5 instanceof p426uj.C6332y
            if (r5 == 0) goto L64
            uj.Y r5 = r2.n0()
            java.util.Collection r5 = r5.b()
            java.lang.String r6 = "getSupertypes(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r6 = new java.util.ArrayList
            int r4 = p042bi.p.A(r5, r4)
            r6.<init>(r4)
            java.util.Iterator r4 = r5.iterator()
        L3f:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L60
            java.lang.Object r5 = r4.next()
            uj.z r5 = (p426uj.AbstractC6333z) r5
            kotlin.jvm.internal.l.d(r5)
            uj.H r5 = L0.a.x(r5)
            boolean r7 = r2.I0()
            if (r7 == 0) goto L5c
            uj.H r5 = r5.O0(r3)
        L5c:
            r6.add(r5)
            goto L3f
        L60:
            r0.addAll(r6)
            goto Lc
        L64:
            r0.add(r2)
            goto Lc
        L68:
            vj.t$a r1 = vj.t.a.START
            java.util.Iterator r2 = r0.iterator()
        L6e:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L7f
            java.lang.Object r5 = r2.next()
            uj.o0 r5 = (p426uj.o0) r5
            vj.t$a r1 = r1.a(r5)
            goto L6e
        L7f:
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
        L88:
            boolean r5 = r0.hasNext()
            r6 = 0
            if (r5 == 0) goto Lce
            java.lang.Object r5 = r0.next()
            uj.H r5 = (p426uj.H) r5
            vj.t$a r7 = vj.t.a.NOT_NULL
            if (r1 != r7) goto Lca
            boolean r7 = r5 instanceof vj.i
            java.lang.String r8 = "<this>"
            if (r7 == 0) goto Lb5
            vj.i r5 = (vj.i) r5
            kotlin.jvm.internal.l.g(r5, r8)
            vj.i r9 = new vj.i
            uj.o0 r12 = r5.f77909d
            r15 = 1
            xj.b r10 = r5.f77907b
            vj.m r11 = r5.f77908c
            uj.W r13 = r5.f77910e
            boolean r14 = r5.f77911f
            r9.<init>(r10, r11, r12, r13, r14, r15)
            r5 = r9
        Lb5:
            kotlin.jvm.internal.l.g(r5, r8)
            uj.n r7 = p426uj.C6322n.a.a(r5, r6)
            if (r7 == 0) goto Lc0
        Lbe:
            r5 = r7
            goto Lca
        Lc0:
            uj.H r7 = p426uj.L.b(r5)
            if (r7 != 0) goto Lbe
            uj.H r5 = r5.O0(r6)
        Lca:
            r2.add(r5)
            goto L88
        Lce:
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = r18
            int r4 = p042bi.p.A(r1, r4)
            r0.<init>(r4)
            java.util.Iterator r1 = r1.iterator()
        Ldd:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto Lf1
            java.lang.Object r4 = r1.next()
            uj.H r4 = (p426uj.H) r4
            uj.W r4 = r4.U()
            r0.add(r4)
            goto Ldd
        Lf1:
            java.util.Iterator r0 = r0.iterator()
            boolean r1 = r0.hasNext()
            java.lang.String r4 = "Empty collection can't be reduced."
            if (r1 == 0) goto L29a
            java.lang.Object r1 = r0.next()
        L101:
            boolean r5 = r0.hasNext()
            r7 = 0
            if (r5 == 0) goto L175
            java.lang.Object r5 = r0.next()
            uj.W r5 = (p426uj.W) r5
            uj.W r1 = (p426uj.W) r1
            r1.getClass()
            java.lang.String r8 = "other"
            kotlin.jvm.internal.l.g(r5, r8)
            boolean r8 = r1.isEmpty()
            if (r8 == 0) goto L125
            boolean r8 = r5.isEmpty()
            if (r8 == 0) goto L125
            goto L101
        L125:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            uj.W$a r9 = p426uj.W.f77019b
            java.lang.Object r9 = r9.f499a
            java.util.concurrent.ConcurrentHashMap r9 = (java.util.concurrent.ConcurrentHashMap) r9
            java.util.Collection r9 = r9.values()
            java.lang.String r10 = "<get-values>(...)"
            kotlin.jvm.internal.l.f(r9, r10)
            java.util.Iterator r9 = r9.iterator()
        L13d:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L170
            java.lang.Object r10 = r9.next()
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            Aj.c<T> r11 = r1.f511a
            java.lang.Object r11 = r11.get(r10)
            uj.U r11 = (p426uj.U) r11
            Aj.c<T> r12 = r5.f511a
            java.lang.Object r10 = r12.get(r10)
            uj.U r10 = (p426uj.U) r10
            if (r11 != 0) goto L168
            if (r10 == 0) goto L166
            uj.h r10 = r10.c(r11)
            goto L16c
        L166:
            r10 = r7
            goto L16c
        L168:
            uj.h r10 = r11.c(r10)
        L16c:
            B3.h.e(r8, r10)
            goto L13d
        L170:
            uj.W r1 = uj.W.a.j(r8)
            goto L101
        L175:
            uj.W r1 = (p426uj.W) r1
            int r0 = r2.size()
            if (r0 != r3) goto L185
            java.lang.Object r0 = p042bi.v.y0(r2)
            uj.H r0 = (p426uj.H) r0
            goto L28f
        L185:
            vj.u r8 = new vj.u
            java.lang.String r13 = "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z"
            r14 = 0
            r9 = 2
            java.lang.Class<vj.t> r11 = vj.t.class
            java.lang.String r12 = "isStrictSupertype"
            r10 = r17
            r8.<init>(r9, r10, r11, r12, r13, r14)
            java.util.ArrayList r0 = a(r2, r8)
            r0.isEmpty()
            ij.o r5 = p190ij.o.INTERSECTION_TYPE
            boolean r8 = r0.isEmpty()
            r9 = 2
            if (r8 == 0) goto L1a6
            goto L259
        L1a6:
            java.util.Iterator r8 = r0.iterator()
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L294
            java.lang.Object r4 = r8.next()
        L1b4:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L256
            java.lang.Object r10 = r8.next()
            uj.H r10 = (p426uj.H) r10
            uj.H r4 = (p426uj.H) r4
            if (r4 == 0) goto L253
            if (r10 != 0) goto L1c8
            goto L253
        L1c8:
            uj.Y r11 = r4.n0()
            uj.Y r12 = r10.n0()
            boolean r13 = r11 instanceof p190ij.q
            if (r13 == 0) goto L232
            boolean r14 = r12 instanceof p190ij.q
            if (r14 == 0) goto L232
            ij.q r11 = (p190ij.q) r11
            ij.q r12 = (p190ij.q) r12
            int[] r4 = p190ij.p.f59911a
            int r10 = r5.ordinal()
            r4 = r4[r10]
            if (r4 == r3) goto L1ff
            if (r4 != r9) goto L1f9
            java.util.Set<uj.z> r4 = r11.f59912a
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Set<uj.z> r10 = r12.f59912a
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Set r4 = (java.util.Set) r4
            java.util.Set r10 = (java.util.Set) r10
            java.util.Set r4 = p042bi.v.S0(r4, r10)
            goto L20b
        L1f9:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L1ff:
            java.util.Set<uj.z> r4 = r11.f59912a
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Set<uj.z> r10 = r12.f59912a
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Set r4 = p042bi.v.f0(r4, r10)
        L20b:
            ij.q r10 = new ij.q
            r11.getClass()
            r10.<init>(r4)
            uj.W$a r4 = p426uj.W.f77019b
            r4.getClass()
            uj.W r4 = p426uj.W.f77020c
            java.lang.String r11 = "attributes"
            kotlin.jvm.internal.l.g(r4, r11)
            bi.x r11 = p042bi.x.f36258a
            wj.h r12 = wj.h.INTEGER_LITERAL_TYPE_SCOPE
            java.lang.String r13 = "unknown integer literal type"
            java.lang.String[] r13 = new java.lang.String[]{r13}
            wj.g r12 = wj.l.a(r12, r3, r13)
            uj.H r4 = p426uj.C.d(r11, r12, r4, r10, r6)
            goto L1b4
        L232:
            if (r13 == 0) goto L243
            ij.q r11 = (p190ij.q) r11
            java.util.Set<uj.z> r4 = r11.f59912a
            boolean r4 = r4.contains(r10)
            if (r4 == 0) goto L23f
            goto L240
        L23f:
            r10 = r7
        L240:
            r4 = r10
            goto L1b4
        L243:
            boolean r10 = r12 instanceof p190ij.q
            if (r10 == 0) goto L253
            ij.q r12 = (p190ij.q) r12
            java.util.Set<uj.z> r10 = r12.f59912a
            boolean r10 = r10.contains(r4)
            if (r10 == 0) goto L253
            goto L1b4
        L253:
            r4 = r7
            goto L1b4
        L256:
            r7 = r4
            uj.H r7 = (p426uj.H) r7
        L259:
            if (r7 == 0) goto L25d
            r0 = r7
            goto L28f
        L25d:
            vj.v r10 = new vj.v
            vj.n$a r3 = vj.n.f77922b
            r3.getClass()
            vj.o r12 = vj.n.a.f77924b
            java.lang.String r15 = "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z"
            r16 = 0
            r11 = 2
            java.lang.Class<vj.o> r13 = vj.o.class
            java.lang.String r14 = "equalTypes"
            r10.<init>(r11, r12, r13, r14, r15, r16)
            java.util.ArrayList r0 = a(r0, r10)
            r0.isEmpty()
            int r3 = r0.size()
            if (r3 >= r9) goto L286
            java.lang.Object r0 = p042bi.v.y0(r0)
            uj.H r0 = (p426uj.H) r0
            goto L28f
        L286:
            uj.y r0 = new uj.y
            r0.<init>(r2)
            uj.H r0 = r0.f()
        L28f:
            uj.H r0 = r0.P0(r1)
            return r0
        L294:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>(r4)
            throw r0
        L29a:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>(r4)
            throw r0
    }
}
