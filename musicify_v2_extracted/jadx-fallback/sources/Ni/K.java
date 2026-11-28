package Ni;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.ArrayList f13493a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.ArrayList f13494b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.Object f13495c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.LinkedHashMap f13496d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.Set<p087dj.f> f13497e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.util.Set<java.lang.String> f13498f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Ni.K.a.C0134a f13499g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.Object f13500h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final java.util.LinkedHashMap f13501i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.util.HashSet f13502j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final java.util.LinkedHashMap f13503k = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: Ni.K$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0134a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.lang.String f13504a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final p087dj.f f13505b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final java.lang.String f13506c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final java.lang.String f13507d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final java.lang.String f13508e;

            public C0134a(java.lang.String r2, p087dj.f r3, java.lang.String r4, java.lang.String r5) {
                    r1 = this;
                    java.lang.String r0 = "classInternalName"
                    kotlin.jvm.internal.l.g(r2, r0)
                    r1.<init>()
                    r1.f13504a = r2
                    r1.f13505b = r3
                    r1.f13506c = r4
                    r1.f13507d = r5
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    r0.<init>()
                    r0.append(r3)
                    r3 = 40
                    r0.append(r3)
                    r0.append(r4)
                    r3 = 41
                    r0.append(r3)
                    r0.append(r5)
                    java.lang.String r3 = r0.toString()
                    java.lang.String r4 = "jvmDescriptor"
                    kotlin.jvm.internal.l.g(r3, r4)
                    java.lang.StringBuilder r4 = new java.lang.StringBuilder
                    r4.<init>()
                    r4.append(r2)
                    r2 = 46
                    r4.append(r2)
                    r4.append(r3)
                    java.lang.String r2 = r4.toString()
                    r1.f13508e = r2
                    return
            }

            public final boolean equals(java.lang.Object r5) {
                    r4 = this;
                    r0 = 1
                    if (r4 != r5) goto L4
                    return r0
                L4:
                    boolean r1 = r5 instanceof Ni.K.a.C0134a
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    Ni.K$a$a r5 = (Ni.K.a.C0134a) r5
                    java.lang.String r1 = r5.f13504a
                    java.lang.String r3 = r4.f13504a
                    boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                    if (r1 != 0) goto L17
                    return r2
                L17:
                    dj.f r1 = r4.f13505b
                    dj.f r3 = r5.f13505b
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                    if (r1 != 0) goto L22
                    return r2
                L22:
                    java.lang.String r1 = r4.f13506c
                    java.lang.String r3 = r5.f13506c
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                    if (r1 != 0) goto L2d
                    return r2
                L2d:
                    java.lang.String r4 = r4.f13507d
                    java.lang.String r5 = r5.f13507d
                    boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                    if (r4 != 0) goto L38
                    return r2
                L38:
                    return r0
            }

            public final int hashCode() {
                    r3 = this;
                    java.lang.String r0 = r3.f13504a
                    int r0 = r0.hashCode()
                    r1 = 31
                    int r0 = r0 * r1
                    dj.f r2 = r3.f13505b
                    int r2 = r2.hashCode()
                    int r2 = r2 + r0
                    int r2 = r2 * r1
                    java.lang.String r0 = r3.f13506c
                    int r0 = J3.C.a(r2, r1, r0)
                    java.lang.String r3 = r3.f13507d
                    int r3 = r3.hashCode()
                    int r3 = r3 + r0
                    return r3
            }

            public final java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "NameAndSignature(classInternalName="
                    r0.<init>(r1)
                    java.lang.String r1 = r2.f13504a
                    r0.append(r1)
                    java.lang.String r1 = ", name="
                    r0.append(r1)
                    dj.f r1 = r2.f13505b
                    r0.append(r1)
                    java.lang.String r1 = ", parameters="
                    r0.append(r1)
                    java.lang.String r1 = r2.f13506c
                    r0.append(r1)
                    java.lang.String r1 = ", returnType="
                    r0.append(r1)
                    java.lang.String r2 = r2.f13507d
                    r1 = 41
                    java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                    return r2
            }
        }

        public static final Ni.K.a.C0134a a(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
                java.util.ArrayList r0 = Ni.K.f13493a
                Ni.K$a$a r0 = new Ni.K$a$a
                dj.f r2 = p087dj.f.o(r2)
                r0.<init>(r1, r2, r3, r4)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<Ni.K.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ Ni.K.b[] $VALUES = null;
        public static final Ni.K.b OBJECT_PARAMETER_GENERIC = null;
        public static final Ni.K.b OBJECT_PARAMETER_NON_GENERIC = null;
        public static final Ni.K.b ONE_COLLECTION_PARAMETER = null;
        private final boolean isObjectReplacedWithTypeParameter;
        private final java.lang.String valueParametersSignature;

        static {
                Ni.K$b r0 = new Ni.K$b
                java.lang.String r1 = "Ljava/util/Collection<+Ljava/lang/Object;>;"
                java.lang.String r2 = "ONE_COLLECTION_PARAMETER"
                r3 = 0
                r0.<init>(r2, r1, r3, r3)
                Ni.K.b.ONE_COLLECTION_PARAMETER = r0
                Ni.K$b r1 = new Ni.K$b
                java.lang.String r2 = "OBJECT_PARAMETER_NON_GENERIC"
                r3 = 1
                r4 = 0
                r1.<init>(r2, r4, r3, r3)
                Ni.K.b.OBJECT_PARAMETER_NON_GENERIC = r1
                Ni.K$b r2 = new Ni.K$b
                java.lang.String r4 = "Ljava/lang/Object;"
                java.lang.String r5 = "OBJECT_PARAMETER_GENERIC"
                r6 = 2
                r2.<init>(r5, r4, r6, r3)
                Ni.K.b.OBJECT_PARAMETER_GENERIC = r2
                Ni.K$b[] r0 = new Ni.K.b[]{r0, r1, r2}
                Ni.K.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                Ni.K.b.$ENTRIES = r0
                return
        }

        public b(java.lang.String r1, java.lang.String r2, int r3, boolean r4) {
                r0 = this;
                r0.<init>(r1, r3)
                r0.valueParametersSignature = r2
                r0.isObjectReplacedWithTypeParameter = r4
                return
        }

        public static Ni.K.b valueOf(java.lang.String r1) {
                java.lang.Class<Ni.K$b> r0 = Ni.K.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Ni.K$b r1 = (Ni.K.b) r1
                return r1
        }

        public static Ni.K.b[] values() {
                Ni.K$b[] r0 = Ni.K.b.$VALUES
                java.lang.Object r0 = r0.clone()
                Ni.K$b[] r0 = (Ni.K.b[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<Ni.K.c> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ Ni.K.c[] $VALUES = null;
        public static final Ni.K.c FALSE = null;
        public static final Ni.K.c INDEX = null;
        public static final Ni.K.c MAP_GET_OR_DEFAULT = null;
        public static final Ni.K.c NULL = null;
        private final java.lang.Object defaultValue;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends Ni.K.c {
        }

        static {
                r0 = 3
                Ni.K$c r1 = new Ni.K$c
                java.lang.String r2 = "NULL"
                r3 = 0
                r4 = 0
                r1.<init>(r2, r3, r4)
                Ni.K.c.NULL = r1
                Ni.K$c r2 = new Ni.K$c
                r5 = -1
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.String r6 = "INDEX"
                r7 = 1
                r2.<init>(r6, r7, r5)
                Ni.K.c.INDEX = r2
                Ni.K$c r5 = new Ni.K$c
                java.lang.Boolean r6 = java.lang.Boolean.FALSE
                java.lang.String r8 = "FALSE"
                r9 = 2
                r5.<init>(r8, r9, r6)
                Ni.K.c.FALSE = r5
                Ni.K$c$a r6 = new Ni.K$c$a
                java.lang.String r8 = "MAP_GET_OR_DEFAULT"
                r6.<init>(r8, r0, r4)
                Ni.K.c.MAP_GET_OR_DEFAULT = r6
                r4 = 4
                Ni.K$c[] r4 = new Ni.K.c[r4]
                r4[r3] = r1
                r4[r7] = r2
                r4[r9] = r5
                r4[r0] = r6
                Ni.K.c.$VALUES = r4
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r4)
                Ni.K.c.$ENTRIES = r0
                return
        }

        public c(java.lang.String r1, int r2, java.lang.Object r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.defaultValue = r3
                return
        }

        public static Ni.K.c valueOf(java.lang.String r1) {
                java.lang.Class<Ni.K$c> r0 = Ni.K.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Ni.K$c r1 = (Ni.K.c) r1
                return r1
        }

        public static Ni.K.c[] values() {
                Ni.K$c[] r0 = Ni.K.c.$VALUES
                java.lang.Object r0 = r0.clone()
                Ni.K$c[] r0 = (Ni.K.c[]) r0
                return r0
        }
    }

    static {
            java.lang.String r0 = "retainAll"
            java.lang.String r1 = "containsAll"
            java.lang.String r2 = "removeAll"
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r0}
            java.util.Set r0 = p042bi.n.q0(r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r3 = p042bi.p.A(r0, r2)
            r1.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L1f:
            boolean r3 = r0.hasNext()
            java.lang.String r4 = "getDesc(...)"
            if (r3 == 0) goto L42
            java.lang.Object r3 = r0.next()
            java.lang.String r3 = (java.lang.String) r3
            lj.c r5 = p249lj.c.BOOLEAN
            java.lang.String r5 = r5.n()
            kotlin.jvm.internal.l.f(r5, r4)
            java.lang.String r4 = "java/util/Collection"
            java.lang.String r6 = "Ljava/util/Collection;"
            Ni.K$a$a r3 = Ni.K.a.a(r4, r3, r6, r5)
            r1.add(r3)
            goto L1f
        L42:
            Ni.K.f13493a = r1
            java.util.ArrayList r0 = new java.util.ArrayList
            int r3 = p042bi.p.A(r1, r2)
            r0.<init>(r3)
            java.util.Iterator r1 = r1.iterator()
        L51:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L63
            java.lang.Object r3 = r1.next()
            Ni.K$a$a r3 = (Ni.K.a.C0134a) r3
            java.lang.String r3 = r3.f13508e
            r0.add(r3)
            goto L51
        L63:
            Ni.K.f13494b = r0
            java.util.ArrayList r0 = Ni.K.f13493a
            java.util.ArrayList r1 = new java.util.ArrayList
            int r3 = p042bi.p.A(r0, r2)
            r1.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L74:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L8a
            java.lang.Object r3 = r0.next()
            Ni.K$a$a r3 = (Ni.K.a.C0134a) r3
            dj.f r3 = r3.f13505b
            java.lang.String r3 = r3.e()
            r1.add(r3)
            goto L74
        L8a:
            java.lang.String r0 = "java/util/"
            java.lang.String r1 = "Collection"
            java.lang.String r3 = r0.concat(r1)
            lj.c r5 = p249lj.c.BOOLEAN
            java.lang.String r6 = r5.n()
            kotlin.jvm.internal.l.f(r6, r4)
            java.lang.String r7 = "contains"
            java.lang.String r8 = "Ljava/lang/Object;"
            Ni.K$a$a r3 = Ni.K.a.a(r3, r7, r8, r6)
            Ni.K$c r6 = Ni.K.c.FALSE
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r3, r6)
            java.lang.String r1 = r0.concat(r1)
            java.lang.String r3 = r5.n()
            kotlin.jvm.internal.l.f(r3, r4)
            java.lang.String r7 = "remove"
            Ni.K$a$a r1 = Ni.K.a.a(r1, r7, r8, r3)
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r1, r6)
            java.lang.String r1 = "Map"
            java.lang.String r3 = r0.concat(r1)
            java.lang.String r11 = r5.n()
            kotlin.jvm.internal.l.f(r11, r4)
            java.lang.String r12 = "containsKey"
            Ni.K$a$a r3 = Ni.K.a.a(r3, r12, r8, r11)
            kotlin.Pair r11 = new kotlin.Pair
            r11.<init>(r3, r6)
            java.lang.String r3 = r0.concat(r1)
            java.lang.String r12 = r5.n()
            kotlin.jvm.internal.l.f(r12, r4)
            java.lang.String r13 = "containsValue"
            Ni.K$a$a r3 = Ni.K.a.a(r3, r13, r8, r12)
            kotlin.Pair r12 = new kotlin.Pair
            r12.<init>(r3, r6)
            java.lang.String r3 = r0.concat(r1)
            java.lang.String r5 = r5.n()
            kotlin.jvm.internal.l.f(r5, r4)
            java.lang.String r13 = "Ljava/lang/Object;Ljava/lang/Object;"
            Ni.K$a$a r3 = Ni.K.a.a(r3, r7, r13, r5)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r3, r6)
            java.lang.String r3 = r0.concat(r1)
            java.lang.String r6 = "getOrDefault"
            Ni.K$a$a r3 = Ni.K.a.a(r3, r6, r13, r8)
            Ni.K$c r6 = Ni.K.c.MAP_GET_OR_DEFAULT
            kotlin.Pair r14 = new kotlin.Pair
            r14.<init>(r3, r6)
            java.lang.String r3 = r0.concat(r1)
            java.lang.String r6 = "get"
            Ni.K$a$a r3 = Ni.K.a.a(r3, r6, r8, r8)
            Ni.K$c r13 = Ni.K.c.NULL
            kotlin.Pair r15 = new kotlin.Pair
            r15.<init>(r3, r13)
            java.lang.String r1 = r0.concat(r1)
            Ni.K$a$a r1 = Ni.K.a.a(r1, r7, r8, r8)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r1, r13)
            java.lang.String r1 = "List"
            java.lang.String r13 = r0.concat(r1)
            lj.c r16 = p249lj.c.INT
            java.lang.String r2 = r16.n()
            kotlin.jvm.internal.l.f(r2, r4)
            r17 = r3
            java.lang.String r3 = "indexOf"
            Ni.K$a$a r2 = Ni.K.a.a(r13, r3, r8, r2)
            Ni.K$c r3 = Ni.K.c.INDEX
            kotlin.Pair r13 = new kotlin.Pair
            r13.<init>(r2, r3)
            java.lang.String r0 = r0.concat(r1)
            java.lang.String r1 = r16.n()
            kotlin.jvm.internal.l.f(r1, r4)
            java.lang.String r2 = "lastIndexOf"
            Ni.K$a$a r0 = Ni.K.a.a(r0, r2, r8, r1)
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r0, r3)
            r18 = r1
            r16 = r17
            r17 = r13
            r13 = r5
            kotlin.Pair[] r0 = new kotlin.Pair[]{r9, r10, r11, r12, r13, r14, r15, r16, r17, r18}
            java.util.Map r0 = p042bi.H.s(r0)
            Ni.K.f13495c = r0
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            int r2 = r0.size()
            int r2 = p042bi.G.n(r2)
            r1.<init>(r2)
            java.util.Set r0 = r0.entrySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L18f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1ab
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            Ni.K$a$a r3 = (Ni.K.a.C0134a) r3
            java.lang.String r3 = r3.f13508e
            java.lang.Object r2 = r2.getValue()
            r1.put(r3, r2)
            goto L18f
        L1ab:
            Ni.K.f13496d = r1
            java.lang.Object r0 = Ni.K.f13495c
            java.util.Set r0 = r0.keySet()
            java.util.ArrayList r1 = Ni.K.f13493a
            java.util.LinkedHashSet r0 = p042bi.L.u(r0, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r3 = p042bi.p.A(r0, r2)
            r1.<init>(r3)
            java.util.Iterator r2 = r0.iterator()
        L1c8:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L1da
            java.lang.Object r3 = r2.next()
            Ni.K$a$a r3 = (Ni.K.a.C0134a) r3
            dj.f r3 = r3.f13505b
            r1.add(r3)
            goto L1c8
        L1da:
            java.util.Set r1 = p042bi.v.R0(r1)
            Ni.K.f13497e = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r3 = p042bi.p.A(r0, r2)
            r1.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L1ef:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L201
            java.lang.Object r2 = r0.next()
            Ni.K$a$a r2 = (Ni.K.a.C0134a) r2
            java.lang.String r2 = r2.f13508e
            r1.add(r2)
            goto L1ef
        L201:
            java.util.Set r0 = p042bi.v.R0(r1)
            Ni.K.f13498f = r0
            lj.c r0 = p249lj.c.INT
            java.lang.String r1 = r0.n()
            kotlin.jvm.internal.l.f(r1, r4)
            java.lang.String r2 = "java/util/List"
            java.lang.String r3 = "removeAt"
            Ni.K$a$a r1 = Ni.K.a.a(r2, r3, r1, r8)
            Ni.K.f13499g = r1
            java.lang.String r2 = "java/lang/"
            java.lang.String r3 = "Number"
            java.lang.String r5 = r2.concat(r3)
            lj.c r8 = p249lj.c.BYTE
            java.lang.String r8 = r8.n()
            kotlin.jvm.internal.l.f(r8, r4)
            java.lang.String r9 = "toByte"
            java.lang.String r10 = ""
            Ni.K$a$a r5 = Ni.K.a.a(r5, r9, r10, r8)
            java.lang.String r8 = "byteValue"
            dj.f r8 = p087dj.f.o(r8)
            kotlin.Pair r11 = new kotlin.Pair
            r11.<init>(r5, r8)
            java.lang.String r5 = r2.concat(r3)
            lj.c r8 = p249lj.c.SHORT
            java.lang.String r8 = r8.n()
            kotlin.jvm.internal.l.f(r8, r4)
            java.lang.String r9 = "toShort"
            Ni.K$a$a r5 = Ni.K.a.a(r5, r9, r10, r8)
            java.lang.String r8 = "shortValue"
            dj.f r8 = p087dj.f.o(r8)
            kotlin.Pair r12 = new kotlin.Pair
            r12.<init>(r5, r8)
            java.lang.String r5 = r2.concat(r3)
            java.lang.String r8 = r0.n()
            kotlin.jvm.internal.l.f(r8, r4)
            java.lang.String r9 = "toInt"
            Ni.K$a$a r5 = Ni.K.a.a(r5, r9, r10, r8)
            java.lang.String r8 = "intValue"
            dj.f r8 = p087dj.f.o(r8)
            kotlin.Pair r13 = new kotlin.Pair
            r13.<init>(r5, r8)
            java.lang.String r5 = r2.concat(r3)
            lj.c r8 = p249lj.c.LONG
            java.lang.String r8 = r8.n()
            kotlin.jvm.internal.l.f(r8, r4)
            java.lang.String r9 = "toLong"
            Ni.K$a$a r5 = Ni.K.a.a(r5, r9, r10, r8)
            java.lang.String r8 = "longValue"
            dj.f r8 = p087dj.f.o(r8)
            kotlin.Pair r14 = new kotlin.Pair
            r14.<init>(r5, r8)
            java.lang.String r5 = r2.concat(r3)
            lj.c r8 = p249lj.c.FLOAT
            java.lang.String r8 = r8.n()
            kotlin.jvm.internal.l.f(r8, r4)
            java.lang.String r9 = "toFloat"
            Ni.K$a$a r5 = Ni.K.a.a(r5, r9, r10, r8)
            java.lang.String r8 = "floatValue"
            dj.f r8 = p087dj.f.o(r8)
            kotlin.Pair r15 = new kotlin.Pair
            r15.<init>(r5, r8)
            java.lang.String r3 = r2.concat(r3)
            lj.c r5 = p249lj.c.DOUBLE
            java.lang.String r5 = r5.n()
            kotlin.jvm.internal.l.f(r5, r4)
            java.lang.String r8 = "toDouble"
            Ni.K$a$a r3 = Ni.K.a.a(r3, r8, r10, r5)
            java.lang.String r5 = "doubleValue"
            dj.f r5 = p087dj.f.o(r5)
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r3, r5)
            dj.f r3 = p087dj.f.o(r7)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r1, r3)
            java.lang.String r1 = "CharSequence"
            java.lang.String r1 = r2.concat(r1)
            java.lang.String r0 = r0.n()
            kotlin.jvm.internal.l.f(r0, r4)
            lj.c r2 = p249lj.c.CHAR
            java.lang.String r2 = r2.n()
            kotlin.jvm.internal.l.f(r2, r4)
            Ni.K$a$a r0 = Ni.K.a.a(r1, r6, r0, r2)
            java.lang.String r1 = "charAt"
            dj.f r1 = p087dj.f.o(r1)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r0, r1)
            r18 = r2
            r17 = r5
            r16 = r8
            kotlin.Pair[] r0 = new kotlin.Pair[]{r11, r12, r13, r14, r15, r16, r17, r18}
            java.util.Map r0 = p042bi.H.s(r0)
            Ni.K.f13500h = r0
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            int r2 = r0.size()
            int r2 = p042bi.G.n(r2)
            r1.<init>(r2)
            java.util.Set r0 = r0.entrySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L327:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L343
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            Ni.K$a$a r3 = (Ni.K.a.C0134a) r3
            java.lang.String r3 = r3.f13508e
            java.lang.Object r2 = r2.getValue()
            r1.put(r3, r2)
            goto L327
        L343:
            Ni.K.f13501i = r1
            java.lang.Object r0 = Ni.K.f13500h
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L354:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3b5
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            Ni.K$a$a r3 = (Ni.K.a.C0134a) r3
            java.lang.Object r2 = r2.getValue()
            dj.f r2 = (p087dj.f) r2
            java.lang.String r4 = r3.f13504a
            java.lang.String r5 = r3.f13506c
            java.lang.String r3 = r3.f13507d
            java.lang.String r6 = "classInternalName"
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.String r6 = "name"
            kotlin.jvm.internal.l.g(r2, r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r2)
            r2 = 40
            r6.append(r2)
            r6.append(r5)
            r2 = 41
            r6.append(r2)
            r6.append(r3)
            java.lang.String r2 = r6.toString()
            java.lang.String r3 = "jvmDescriptor"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r4)
            r4 = 46
            r3.append(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r1.add(r2)
            goto L354
        L3b5:
            java.lang.Object r0 = Ni.K.f13500h
            java.util.Set r0 = r0.keySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L3c6:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3d8
            java.lang.Object r2 = r0.next()
            Ni.K$a$a r2 = (Ni.K.a.C0134a) r2
            dj.f r2 = r2.f13505b
            r1.add(r2)
            goto L3c6
        L3d8:
            Ni.K.f13502j = r1
            java.lang.Object r0 = Ni.K.f13500h
            java.util.Set r0 = r0.entrySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r3 = p042bi.p.A(r0, r2)
            r1.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L3f1:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L412
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.Object r4 = r2.getKey()
            Ni.K$a$a r4 = (Ni.K.a.C0134a) r4
            dj.f r4 = r4.f13505b
            java.lang.Object r2 = r2.getValue()
            r3.<init>(r4, r2)
            r1.add(r3)
            goto L3f1
        L412:
            r2 = 10
            int r0 = p042bi.p.A(r1, r2)
            int r0 = p042bi.G.n(r0)
            r2 = 16
            if (r0 >= r2) goto L421
            r0 = r2
        L421:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>(r0)
            java.util.Iterator r0 = r1.iterator()
        L42a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L446
            java.lang.Object r1 = r0.next()
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r3 = r1.getSecond()
            dj.f r3 = (p087dj.f) r3
            java.lang.Object r1 = r1.getFirst()
            dj.f r1 = (p087dj.f) r1
            r2.put(r3, r1)
            goto L42a
        L446:
            Ni.K.f13503k = r2
            return
    }
}
