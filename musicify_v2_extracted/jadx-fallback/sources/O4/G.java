package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class G {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f14631f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f14632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final R4.o f14633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public O4.H f14634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.CharSequence f14635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F.c0<O4.C1807q> f14636e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static java.lang.String a(R4.e r1, int r2) {
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r1, r0)
                r0 = 16777215(0xffffff, float:2.3509886E-38)
                if (r2 > r0) goto Lf
                java.lang.String r1 = java.lang.String.valueOf(r2)
                return r1
            Lf:
                android.content.Context r1 = r1.f16866a     // Catch: android.content.res.Resources.NotFoundException -> L1d
                android.content.res.Resources r1 = r1.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L1d
                java.lang.String r1 = r1.getResourceName(r2)     // Catch: android.content.res.Resources.NotFoundException -> L1d
                kotlin.jvm.internal.l.d(r1)     // Catch: android.content.res.Resources.NotFoundException -> L1d
                return r1
            L1d:
                java.lang.String r1 = java.lang.String.valueOf(r2)
                return r1
        }

        public static Fj.i b(O4.G r2) {
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r2, r0)
                Aa.g r0 = new Aa.g
                r1 = 3
                r0.<init>(r1)
                Fj.i r2 = Fj.p.x(r0, r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements java.lang.Comparable<O4.G.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final O4.G f14637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.os.Bundle f14638b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f14639c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f14640d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f14641e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f14642f;

        public b(O4.G r2, android.os.Bundle r3, boolean r4, int r5, boolean r6, int r7) {
                r1 = this;
                java.lang.String r0 = "destination"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f14637a = r2
                r1.f14638b = r3
                r1.f14639c = r4
                r1.f14640d = r5
                r1.f14641e = r6
                r1.f14642f = r7
                return
        }

        public final int a(O4.G.b r6) {
                r5 = this;
                java.lang.String r0 = "other"
                kotlin.jvm.internal.l.g(r6, r0)
                r0 = 1
                boolean r1 = r6.f14639c
                boolean r2 = r5.f14639c
                if (r2 == 0) goto Lf
                if (r1 != 0) goto Lf
                return r0
            Lf:
                r3 = -1
                if (r2 != 0) goto L15
                if (r1 == 0) goto L15
                return r3
            L15:
                int r1 = r5.f14640d
                int r2 = r6.f14640d
                int r1 = r1 - r2
                if (r1 <= 0) goto L1d
                return r0
            L1d:
                if (r1 >= 0) goto L20
                return r3
            L20:
                android.os.Bundle r1 = r6.f14638b
                android.os.Bundle r2 = r5.f14638b
                if (r2 == 0) goto L29
                if (r1 != 0) goto L29
                return r0
            L29:
                if (r2 != 0) goto L2e
                if (r1 == 0) goto L2e
                return r3
            L2e:
                if (r2 == 0) goto L47
                java.lang.String r4 = "source"
                kotlin.jvm.internal.l.g(r2, r4)
                int r2 = r2.size()
                kotlin.jvm.internal.l.d(r1)
                int r1 = r1.size()
                int r2 = r2 - r1
                if (r2 <= 0) goto L44
                return r0
            L44:
                if (r2 >= 0) goto L47
                return r3
            L47:
                boolean r1 = r6.f14641e
                boolean r2 = r5.f14641e
                if (r2 == 0) goto L50
                if (r1 != 0) goto L50
                return r0
            L50:
                if (r2 != 0) goto L55
                if (r1 == 0) goto L55
                return r3
            L55:
                int r5 = r5.f14642f
                int r6 = r6.f14642f
                int r5 = r5 - r6
                return r5
        }

        @Override // java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(O4.G.b r1) {
                r0 = this;
                O4.G$b r1 = (O4.G.b) r1
                int r0 = r0.a(r1)
                return r0
        }
    }

    static {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            return
    }

    public G(O4.S<? extends O4.G> r2) {
            r1 = this;
            java.lang.String r0 = "navigator"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.LinkedHashMap r0 = O4.T.f14696b
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = O4.T.a.a(r2)
            r1.<init>()
            r1.f14632a = r2
            R4.o r2 = new R4.o
            r2.<init>(r1)
            r1.f14633b = r2
            F.c0 r2 = new F.c0
            r0 = 0
            r2.<init>(r0)
            r1.f14636e = r2
            return
    }

    public final android.os.Bundle d(android.os.Bundle r6) {
            r5 = this;
            R4.o r5 = r5.f14633b
            java.util.LinkedHashMap r5 = r5.f16918d
            if (r6 != 0) goto Le
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto Le
            r5 = 0
            return r5
        Le:
            r0 = 0
            kotlin.Pair[] r1 = new kotlin.Pair[r0]
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
            kotlin.Pair[] r0 = (kotlin.Pair[]) r0
            android.os.Bundle r0 = p352r2.c.a(r0)
            java.util.Set r1 = r5.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L23:
            boolean r2 = r1.hasNext()
            java.lang.String r3 = "name"
            if (r2 == 0) goto L51
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r4 = r2.getKey()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r2 = r2.getValue()
            O4.r r2 = (O4.r) r2
            r2.getClass()
            kotlin.jvm.internal.l.g(r4, r3)
            boolean r3 = r2.f14718c
            if (r3 == 0) goto L23
            java.lang.Object r3 = r2.f14719d
            if (r3 == 0) goto L23
            O4.N<java.lang.Object> r2 = r2.f14716a
            r2.e(r0, r4, r3)
            goto L23
        L51:
            if (r6 == 0) goto Lb4
            r0.putAll(r6)
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L5e:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto Lb4
            java.lang.Object r6 = r5.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r1 = r6.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r6 = r6.getValue()
            O4.r r6 = (O4.r) r6
            r6.getClass()
            kotlin.jvm.internal.l.g(r1, r3)
            O4.N<java.lang.Object> r2 = r6.f14716a
            boolean r6 = r6.f14717b
            if (r6 != 0) goto L8e
            boolean r6 = r0.containsKey(r1)
            if (r6 == 0) goto L8e
            boolean r6 = p218k5.b.d(r1, r0)
            if (r6 != 0) goto L92
        L8e:
            r2.a(r1, r0)     // Catch: java.lang.IllegalStateException -> L92
            goto L5e
        L92:
            java.lang.String r5 = "Wrong argument type for '"
            java.lang.String r6 = "' in argument savedState. "
            java.lang.StringBuilder r5 = H.C1151a.h(r5, r1, r6)
            java.lang.String r6 = r2.b()
            r5.append(r6)
            java.lang.String r6 = " expected."
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        Lb4:
            return r0
    }

    public final int[] e(O4.G r6) {
            r5 = this;
            bi.l r0 = new bi.l
            r0.<init>()
        L5:
            O4.H r1 = r5.f14634c
            if (r6 == 0) goto Lc
            O4.H r2 = r6.f14634c
            goto Ld
        Lc:
            r2 = 0
        Ld:
            R4.o r3 = r5.f14633b
            if (r2 == 0) goto L22
            O4.H r2 = r6.f14634c
            kotlin.jvm.internal.l.d(r2)
            int r4 = r3.f16919e
            O4.G r2 = r2.y(r4)
            if (r2 != r5) goto L22
            r0.addFirst(r5)
            goto L38
        L22:
            if (r1 == 0) goto L2c
            R4.q r2 = r1.f14644g
            int r2 = r2.f16926c
            int r3 = r3.f16919e
            if (r2 == r3) goto L2f
        L2c:
            r0.addFirst(r5)
        L2f:
            boolean r5 = kotlin.jvm.internal.l.c(r1, r6)
            if (r5 == 0) goto L36
            goto L38
        L36:
            if (r1 != 0) goto L6a
        L38:
            java.util.List r5 = p042bi.v.M0(r0)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r6 = new java.util.ArrayList
            r0 = 10
            int r0 = p042bi.p.A(r5, r0)
            r6.<init>(r0)
            java.util.Iterator r5 = r5.iterator()
        L4d:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L65
            java.lang.Object r0 = r5.next()
            O4.G r0 = (O4.G) r0
            R4.o r0 = r0.f14633b
            int r0 = r0.f16919e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.add(r0)
            goto L4d
        L65:
            int[] r5 = p042bi.v.L0(r6)
            return r5
        L6a:
            r5 = r1
            goto L5
    }

    public boolean equals(java.lang.Object r11) {
            r10 = this;
            r0 = 1
            if (r10 != r11) goto L5
            goto Lcb
        L5:
            r1 = 0
            if (r11 == 0) goto Lcc
            boolean r2 = r11 instanceof O4.G
            if (r2 != 0) goto Le
            goto Lcc
        Le:
            R4.o r2 = r10.f14633b
            java.util.ArrayList r3 = r2.f16917c
            O4.G r11 = (O4.G) r11
            R4.o r4 = r11.f14633b
            java.util.ArrayList r5 = r4.f16917c
            boolean r3 = kotlin.jvm.internal.l.c(r3, r5)
            F.c0<O4.q> r5 = r10.f14636e
            int r6 = r5.h()
            F.c0<O4.q> r7 = r11.f14636e
            int r8 = r7.h()
            if (r6 != r8) goto L5a
            F.e0 r6 = new F.e0
            r6.<init>(r5)
            Fj.i r6 = Fj.p.t(r6)
            Fj.a r6 = (Fj.a) r6
            java.util.Iterator r6 = r6.iterator()
        L39:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L58
            java.lang.Object r8 = r6.next()
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            java.lang.Object r9 = r5.e(r8)
            java.lang.Object r8 = r7.e(r8)
            boolean r8 = kotlin.jvm.internal.l.c(r9, r8)
            if (r8 != 0) goto L39
            goto L5a
        L58:
            r5 = r0
            goto L5b
        L5a:
            r5 = r1
        L5b:
            java.util.Map r6 = r10.g()
            int r6 = r6.size()
            java.util.Map r7 = r11.g()
            int r7 = r7.size()
            if (r6 != r7) goto Lb4
            java.util.Map r10 = r10.g()
            java.util.Set r10 = r10.entrySet()
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            bi.u r10 = p042bi.v.Q(r10)
            java.lang.Iterable r10 = r10.f36256b
            java.util.Iterator r10 = r10.iterator()
        L81:
            boolean r6 = r10.hasNext()
            if (r6 == 0) goto Lb2
            java.lang.Object r6 = r10.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.util.Map r7 = r11.g()
            java.lang.Object r8 = r6.getKey()
            boolean r7 = r7.containsKey(r8)
            if (r7 == 0) goto Lb4
            java.util.Map r7 = r11.g()
            java.lang.Object r8 = r6.getKey()
            java.lang.Object r7 = r7.get(r8)
            java.lang.Object r6 = r6.getValue()
            boolean r6 = kotlin.jvm.internal.l.c(r7, r6)
            if (r6 == 0) goto Lb4
            goto L81
        Lb2:
            r10 = r0
            goto Lb5
        Lb4:
            r10 = r1
        Lb5:
            int r11 = r2.f16919e
            int r6 = r4.f16919e
            if (r11 != r6) goto Lcc
            java.lang.String r11 = r2.f16920f
            java.lang.String r2 = r4.f16920f
            boolean r11 = kotlin.jvm.internal.l.c(r11, r2)
            if (r11 == 0) goto Lcc
            if (r3 == 0) goto Lcc
            if (r5 == 0) goto Lcc
            if (r10 == 0) goto Lcc
        Lcb:
            return r0
        Lcc:
            return r1
    }

    public final O4.C1807q f(int r4) {
            r3 = this;
            F.c0<O4.q> r0 = r3.f14636e
            int r1 = r0.h()
            r2 = 0
            if (r1 != 0) goto Lb
            r0 = r2
            goto L11
        Lb:
            java.lang.Object r0 = r0.e(r4)
            O4.q r0 = (O4.C1807q) r0
        L11:
            if (r0 != 0) goto L1d
            O4.H r3 = r3.f14634c
            if (r3 == 0) goto L1c
            O4.q r3 = r3.f(r4)
            return r3
        L1c:
            return r2
        L1d:
            return r0
    }

    public final java.util.Map<java.lang.String, O4.r> g() {
            r0 = this;
            R4.o r0 = r0.f14633b
            java.util.LinkedHashMap r0 = r0.f16918d
            java.util.Map r0 = p042bi.H.z(r0)
            return r0
    }

    public int hashCode() {
            r7 = this;
            R4.o r0 = r7.f14633b
            int r1 = r0.f16919e
            r2 = 31
            int r1 = r1 * r2
            java.lang.String r3 = r0.f16920f
            r4 = 0
            if (r3 == 0) goto L11
            int r3 = r3.hashCode()
            goto L12
        L11:
            r3 = r4
        L12:
            int r1 = r1 + r3
            java.util.ArrayList r0 = r0.f16917c
            java.util.Iterator r0 = r0.iterator()
        L19:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L4b
            java.lang.Object r3 = r0.next()
            O4.E r3 = (O4.E) r3
            int r1 = r1 * 31
            java.lang.String r5 = r3.f14607a
            if (r5 == 0) goto L30
            int r5 = r5.hashCode()
            goto L31
        L30:
            r5 = r4
        L31:
            int r1 = r1 + r5
            int r1 = r1 * r2
            java.lang.String r5 = r3.f14608b
            if (r5 == 0) goto L3c
            int r5 = r5.hashCode()
            goto L3d
        L3c:
            r5 = r4
        L3d:
            int r1 = r1 + r5
            int r1 = r1 * r2
            java.lang.String r3 = r3.f14609c
            if (r3 == 0) goto L48
            int r3 = r3.hashCode()
            goto L49
        L48:
            r3 = r4
        L49:
            int r1 = r1 + r3
            goto L19
        L4b:
            java.lang.String r0 = "<this>"
            F.c0<O4.q> r3 = r7.f14636e
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = r4
        L53:
            int r5 = r3.h()
            if (r0 >= r5) goto L5b
            r5 = 1
            goto L5c
        L5b:
            r5 = r4
        L5c:
            if (r5 == 0) goto L85
            int r5 = r0 + 1
            java.lang.Object r0 = r3.i(r0)
            O4.q r0 = (O4.C1807q) r0
            int r1 = r1 * 31
            int r6 = r0.f14713a
            int r1 = r1 + r6
            int r1 = r1 * r2
            O4.L r6 = r0.f14714b
            if (r6 == 0) goto L75
            int r6 = r6.hashCode()
            goto L76
        L75:
            r6 = r4
        L76:
            int r1 = r1 + r6
            android.os.Bundle r0 = r0.f14715c
            if (r0 == 0) goto L83
            int r1 = r1 * 31
            int r0 = Bf.d.b(r0)
            int r0 = r0 + r1
            r1 = r0
        L83:
            r0 = r5
            goto L53
        L85:
            java.util.Map r0 = r7.g()
            java.util.Set r0 = r0.keySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L93:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto Lb7
            java.lang.Object r3 = r0.next()
            java.lang.String r3 = (java.lang.String) r3
            int r1 = r1 * 31
            int r1 = J3.C.a(r1, r2, r3)
            java.util.Map r5 = r7.g()
            java.lang.Object r3 = r5.get(r3)
            if (r3 == 0) goto Lb4
            int r3 = r3.hashCode()
            goto Lb5
        Lb4:
            r3 = r4
        Lb5:
            int r1 = r1 + r3
            goto L93
        Lb7:
            return r1
    }

    public O4.G.b q(Ei.S r28) {
            r27 = this;
            r0 = r28
            r1 = r27
            R4.o r1 = r1.f14633b
            r1.getClass()
            java.util.ArrayList r2 = r1.f16917c
            boolean r3 = r2.isEmpty()
            r4 = 0
            if (r3 == 0) goto L13
            return r4
        L13:
            java.util.Iterator r2 = r2.iterator()
            r3 = r4
        L18:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L2fa
            java.lang.Object r5 = r2.next()
            O4.E r5 = (O4.E) r5
            r5.getClass()
            ai.t r6 = r5.f14612f
            java.lang.Object r7 = r6.getValue()
            Gj.n r7 = (Gj.n) r7
            java.lang.Object r10 = r0.f3420b
            android.net.Uri r10 = (android.net.Uri) r10
            if (r7 != 0) goto L37
            r7 = 1
            goto L4c
        L37:
            if (r10 != 0) goto L3b
            r7 = 0
            goto L4c
        L3b:
            java.lang.Object r7 = r6.getValue()
            Gj.n r7 = (Gj.n) r7
            kotlin.jvm.internal.l.d(r7)
            java.lang.String r11 = r10.toString()
            boolean r7 = r7.e(r11)
        L4c:
            ai.t r11 = r5.f14620o
            java.lang.Object r12 = r0.f3422d
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r13 = r0.f3421c
            java.lang.String r13 = (java.lang.String) r13
            java.lang.String r14 = r5.f14609c
            java.lang.String r15 = r5.f14608b
            if (r7 == 0) goto L83
            if (r15 != 0) goto L60
            r7 = 1
            goto L68
        L60:
            if (r13 != 0) goto L64
            r7 = 0
            goto L68
        L64:
            boolean r7 = r15.equals(r13)
        L68:
            if (r7 == 0) goto L83
            if (r14 != 0) goto L6e
            r7 = 1
            goto L7f
        L6e:
            if (r12 != 0) goto L72
            r7 = 0
            goto L7f
        L72:
            java.lang.Object r7 = r11.getValue()
            Gj.n r7 = (Gj.n) r7
            kotlin.jvm.internal.l.d(r7)
            boolean r7 = r7.e(r12)
        L7f:
            if (r7 == 0) goto L83
            r7 = 1
            goto L84
        L83:
            r7 = 0
        L84:
            if (r7 == 0) goto L2f1
            java.util.LinkedHashMap r7 = r1.f16918d
            if (r10 == 0) goto L181
            r5.getClass()
            java.lang.String r4 = "deepLink"
            kotlin.jvm.internal.l.g(r10, r4)
            java.lang.String r4 = "arguments"
            kotlin.jvm.internal.l.g(r7, r4)
            ai.t r4 = r5.f14612f
            java.lang.Object r4 = r4.getValue()
            Gj.n r4 = (Gj.n) r4
            r16 = 0
            if (r4 == 0) goto L178
            r17 = 1
            java.lang.String r8 = r10.toString()
            Gj.k r4 = r4.d(r8)
            if (r4 != 0) goto Lb5
        Laf:
            r19 = r2
            r18 = r6
            goto L17e
        Lb5:
            r8 = 0
            kotlin.Pair[] r9 = new kotlin.Pair[r8]
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r9, r8)
            kotlin.Pair[] r9 = (kotlin.Pair[]) r9
            android.os.Bundle r9 = p352r2.c.a(r9)
            boolean r4 = r5.c(r4, r9, r7)
            if (r4 != 0) goto Lc9
            goto Laf
        Lc9:
            ai.t r4 = r5.f14613g
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto Lde
            boolean r4 = r5.d(r10, r9, r7)
            if (r4 != 0) goto Lde
            goto Laf
        Lde:
            java.lang.String r4 = r10.getFragment()
            ai.t r8 = r5.f14618m
            java.lang.Object r8 = r8.getValue()
            Gj.n r8 = (Gj.n) r8
            if (r8 == 0) goto Lf6
            java.lang.String r4 = java.lang.String.valueOf(r4)
            Gj.k r4 = r8.d(r4)
            if (r4 != 0) goto Lfb
        Lf6:
            r19 = r2
        Lf8:
            r18 = r6
            goto L164
        Lfb:
            java.lang.Object r8 = r5.f14617k
            java.lang.Object r8 = r8.getValue()
            java.util.List r8 = (java.util.List) r8
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r0 = new java.util.ArrayList
            r19 = r2
            r2 = 10
            int r2 = p042bi.p.A(r8, r2)
            r0.<init>(r2)
            java.util.Iterator r2 = r8.iterator()
            r8 = 0
        L117:
            boolean r18 = r2.hasNext()
            if (r18 == 0) goto Lf8
            java.lang.Object r18 = r2.next()
            r20 = r2
            int r2 = r8 + 1
            if (r8 < 0) goto L160
            r8 = r18
            java.lang.String r8 = (java.lang.String) r8
            r18 = r6
            Gj.k$b r6 = r4.f5557c
            Gj.h r6 = r6.e(r2)
            if (r6 == 0) goto L143
            java.lang.String r6 = r6.f5553a
            java.lang.String r6 = android.net.Uri.decode(r6)
            r21 = r2
            java.lang.String r2 = "decode(...)"
            kotlin.jvm.internal.l.f(r6, r2)
            goto L147
        L143:
            r21 = r2
            r6 = r16
        L147:
            if (r6 != 0) goto L14b
            java.lang.String r6 = ""
        L14b:
            java.lang.Object r2 = r7.get(r8)
            O4.r r2 = (O4.r) r2
            O4.E.e(r9, r8, r6, r2)     // Catch: java.lang.IllegalArgumentException -> L164
            kotlin.Unit r2 = kotlin.Unit.f62964a
            r0.add(r2)
            r6 = r18
            r2 = r20
            r8 = r21
            goto L117
        L160:
            p042bi.o.z()
            throw r16
        L164:
            O4.D r0 = new O4.D
            r2 = 0
            r0.<init>(r9, r2)
            java.util.ArrayList r0 = Bi.e.j(r7, r0)
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L175
            goto L17e
        L175:
            r16 = r9
            goto L17e
        L178:
            r19 = r2
            r18 = r6
            r17 = 1
        L17e:
            r22 = r16
            goto L189
        L181:
            r19 = r2
            r18 = r6
            r17 = 1
            r22 = 0
        L189:
            if (r10 == 0) goto L1b0
            java.lang.String r0 = r5.f14607a
            if (r0 != 0) goto L190
            goto L1b3
        L190:
            java.util.List r2 = r10.getPathSegments()
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.String r4 = "parse(...)"
            kotlin.jvm.internal.l.f(r0, r4)
            java.util.List r0 = r0.getPathSegments()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Set r0 = p042bi.v.f0(r2, r0)
            int r0 = r0.size()
        L1ad:
            r24 = r0
            goto L1b5
        L1b0:
            r5.getClass()
        L1b3:
            r0 = 0
            goto L1ad
        L1b5:
            if (r13 == 0) goto L1c0
            boolean r0 = r13.equals(r15)
            if (r0 == 0) goto L1c0
            r25 = r17
            goto L1c2
        L1c0:
            r25 = 0
        L1c2:
            r0 = -1
            if (r12 == 0) goto L27d
            if (r14 == 0) goto L27d
            java.lang.Object r2 = r11.getValue()
            Gj.n r2 = (Gj.n) r2
            kotlin.jvm.internal.l.d(r2)
            boolean r2 = r2.e(r12)
            if (r2 != 0) goto L1d8
            goto L27d
        L1d8:
            Gj.n r2 = new Gj.n
            java.lang.String r4 = "/"
            r2.<init>(r4)
            r6 = 0
            java.util.List r2 = r2.h(r6, r14)
            boolean r6 = r2.isEmpty()
            bi.x r8 = p042bi.x.f36258a
            if (r6 != 0) goto L215
            int r6 = r2.size()
            java.util.ListIterator r6 = r2.listIterator(r6)
        L1f4:
            boolean r9 = r6.hasPrevious()
            if (r9 == 0) goto L215
            java.lang.Object r9 = r6.previous()
            java.lang.String r9 = (java.lang.String) r9
            int r9 = r9.length()
            if (r9 != 0) goto L207
            goto L1f4
        L207:
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            int r6 = r6.nextIndex()
            int r6 = r6 + 1
            java.util.List r2 = p042bi.v.G0(r2, r6)
        L213:
            r6 = 0
            goto L217
        L215:
            r2 = r8
            goto L213
        L217:
            java.lang.Object r9 = r2.get(r6)
            java.lang.String r9 = (java.lang.String) r9
            r11 = r17
            java.lang.Object r2 = r2.get(r11)
            java.lang.String r2 = (java.lang.String) r2
            Gj.n r11 = new Gj.n
            r11.<init>(r4)
            java.util.List r4 = r11.h(r6, r12)
            boolean r6 = r4.isEmpty()
            if (r6 != 0) goto L25d
            int r6 = r4.size()
            java.util.ListIterator r6 = r4.listIterator(r6)
        L23c:
            boolean r11 = r6.hasPrevious()
            if (r11 == 0) goto L25d
            java.lang.Object r11 = r6.previous()
            java.lang.String r11 = (java.lang.String) r11
            int r11 = r11.length()
            if (r11 != 0) goto L24f
            goto L23c
        L24f:
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            int r6 = r6.nextIndex()
            r11 = 1
            int r6 = r6 + r11
            java.util.List r8 = p042bi.v.G0(r4, r6)
        L25b:
            r6 = 0
            goto L25f
        L25d:
            r11 = 1
            goto L25b
        L25f:
            java.lang.Object r4 = r8.get(r6)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r6 = r8.get(r11)
            java.lang.String r6 = (java.lang.String) r6
            boolean r4 = kotlin.jvm.internal.l.c(r9, r4)
            if (r4 == 0) goto L273
            r4 = 2
            goto L274
        L273:
            r4 = 0
        L274:
            boolean r2 = kotlin.jvm.internal.l.c(r2, r6)
            if (r2 == 0) goto L27e
            int r4 = r4 + 1
            goto L27e
        L27d:
            r4 = r0
        L27e:
            if (r22 != 0) goto L2d0
            if (r25 != 0) goto L284
            if (r4 <= r0) goto L2f3
        L284:
            java.lang.String r0 = "arguments"
            kotlin.jvm.internal.l.g(r7, r0)
            r6 = 0
            kotlin.Pair[] r0 = new kotlin.Pair[r6]
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r6)
            kotlin.Pair[] r0 = (kotlin.Pair[]) r0
            android.os.Bundle r0 = p352r2.c.a(r0)
            if (r10 != 0) goto L299
            goto L2c0
        L299:
            java.lang.Object r2 = r18.getValue()
            Gj.n r2 = (Gj.n) r2
            if (r2 == 0) goto L2c0
            java.lang.String r6 = r10.toString()
            Gj.k r2 = r2.d(r6)
            if (r2 != 0) goto L2ac
            goto L2c0
        L2ac:
            r5.c(r2, r0, r7)
            ai.t r2 = r5.f14613g
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L2c0
            r5.d(r10, r0, r7)
        L2c0:
            Ba.X r2 = new Ba.X
            r6 = 1
            r2.<init>(r0, r6)
            java.util.ArrayList r0 = Bi.e.j(r7, r2)
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L2f3
        L2d0:
            O4.G$b r20 = new O4.G$b
            boolean r0 = r5.f14621p
            O4.G r2 = r1.f16915a
            r23 = r0
            r21 = r2
            r26 = r4
            r20.<init>(r21, r22, r23, r24, r25, r26)
            r0 = r20
            if (r3 == 0) goto L2e9
            int r2 = r0.a(r3)
            if (r2 <= 0) goto L2f3
        L2e9:
            r3 = r0
            r2 = r19
            r4 = 0
            r0 = r28
            goto L18
        L2f1:
            r19 = r2
        L2f3:
            r0 = r28
            r2 = r19
            r4 = 0
            goto L18
        L2fa:
            return r3
    }

    public void s(android.content.Context r10, android.util.AttributeSet r11) {
            r9 = this;
            r0 = 1
            android.content.res.Resources r1 = r10.getResources()
            int[] r2 = P4.a.f15299e
            android.content.res.TypedArray r11 = r1.obtainAttributes(r11, r2)
            java.lang.String r1 = "obtainAttributes(...)"
            kotlin.jvm.internal.l.f(r11, r1)
            r1 = 2
            java.lang.String r1 = r11.getString(r1)
            R4.o r2 = r9.f14633b
            r3 = 0
            r4 = 0
            if (r1 != 0) goto L20
            r2.f16919e = r4
            r2.f16916b = r3
            goto L5b
        L20:
            r2.getClass()
            boolean r5 = Gj.A.Q(r1)
            if (r5 != 0) goto La7
            java.lang.String r5 = "android-app://androidx.navigation/"
            java.lang.String r5 = r5.concat(r1)
            java.lang.String r6 = "uriPattern"
            kotlin.jvm.internal.l.g(r5, r6)
            O4.E r6 = new O4.E
            r6.<init>(r5, r3, r3)
            java.util.LinkedHashMap r7 = r2.f16918d
            Ac.a r8 = new Ac.a
            r8.<init>(r6, r0)
            java.util.ArrayList r6 = Bi.e.j(r7, r8)
            boolean r7 = r6.isEmpty()
            if (r7 == 0) goto L84
            Ck.C r6 = new Ck.C
            r7 = 3
            r6.<init>(r5, r7)
            p020ai.l.b(r6)
            int r5 = r5.hashCode()
            r2.f16919e = r5
            r2.f16916b = r3
        L5b:
            r2.f16920f = r1
            boolean r1 = r11.hasValue(r0)
            if (r1 == 0) goto L78
            int r0 = r11.getResourceId(r0, r4)
            r2.f16919e = r0
            r2.f16916b = r3
            R4.e r0 = new R4.e
            r0.<init>(r10)
            int r10 = r2.f16919e
            java.lang.String r10 = O4.G.a.a(r0, r10)
            r2.f16916b = r10
        L78:
            java.lang.CharSequence r10 = r11.getText(r4)
            r9.f14635d = r10
            kotlin.Unit r9 = kotlin.Unit.f62964a
            r11.recycle()
            return
        L84:
            java.lang.String r9 = "Cannot set route \""
            java.lang.String r10 = "\" for destination "
            java.lang.StringBuilder r9 = H.C1151a.h(r9, r1, r10)
            O4.G r10 = r2.f16915a
            r9.append(r10)
            java.lang.String r10 = ". Following required arguments are missing: "
            r9.append(r10)
            r9.append(r6)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        La7:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Cannot have an empty route"
            r9.<init>(r10)
            throw r9
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r3.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            java.lang.String r1 = "("
            r0.append(r1)
            R4.o r1 = r3.f14633b
            java.lang.String r2 = r1.f16916b
            if (r2 != 0) goto L2a
            java.lang.String r2 = "0x"
            r0.append(r2)
            int r2 = r1.f16919e
            java.lang.String r2 = java.lang.Integer.toHexString(r2)
            r0.append(r2)
            goto L2d
        L2a:
            r0.append(r2)
        L2d:
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r1.f16920f
            if (r2 == 0) goto L47
            boolean r2 = Gj.A.Q(r2)
            if (r2 == 0) goto L3d
            goto L47
        L3d:
            java.lang.String r2 = " route="
            r0.append(r2)
            java.lang.String r1 = r1.f16920f
            r0.append(r1)
        L47:
            java.lang.CharSequence r1 = r3.f14635d
            if (r1 == 0) goto L55
            java.lang.String r1 = " label="
            r0.append(r1)
            java.lang.CharSequence r3 = r3.f14635d
            r0.append(r3)
        L55:
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            return r3
    }
}
