package Ni;

/* JADX INFO: renamed from: Ni.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1675a<TAnnotation> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.LinkedHashMap f13509c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ni.w f13510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap<java.lang.Object, TAnnotation> f13511b;

    static {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            Ni.b[] r1 = Ni.EnumC1676b.values()
            int r2 = r1.length
            r3 = 0
        Lb:
            if (r3 >= r2) goto L1f
            r4 = r1[r3]
            java.lang.String r5 = r4.a()
            java.lang.Object r6 = r0.get(r5)
            if (r6 != 0) goto L1c
            r0.put(r5, r4)
        L1c:
            int r3 = r3 + 1
            goto Lb
        L1f:
            Ni.AbstractC1675a.f13509c = r0
            return
    }

    public AbstractC1675a(Ni.w r2) {
            r1 = this;
            java.lang.String r0 = "javaTypeEnhancementState"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f13510a = r2
            java.util.concurrent.ConcurrentHashMap r2 = new java.util.concurrent.ConcurrentHashMap
            r2.<init>()
            r1.f13511b = r2
            return
    }

    public abstract java.util.ArrayList a(java.lang.Object r1, boolean r2);

    public final Ni.x b(Ni.x r12, Fi.g r13) {
            r11 = this;
            java.lang.String r0 = "annotations"
            kotlin.jvm.internal.l.g(r13, r0)
            Ni.w r0 = r11.f13510a
            boolean r1 = r0.f13548c
            if (r1 == 0) goto Ld
            goto L1de
        Ld:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r13 = r13.iterator()
        L16:
            boolean r2 = r13.hasNext()
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L16f
            java.lang.Object r2 = r13.next()
            r5 = 0
            boolean r6 = r0.f13548c
            if (r6 == 0) goto L29
        L27:
            r9 = r5
            goto L7d
        L29:
            java.util.LinkedHashMap r6 = Ni.r.f13532e
            dj.c r7 = r11.d(r2)
            java.lang.Object r6 = r6.get(r7)
            Ni.q r6 = (Ni.q) r6
            if (r6 == 0) goto L27
            dj.c r7 = r11.d(r2)
            if (r7 == 0) goto L4e
            java.lang.Object r8 = Ni.r.f13530c
            boolean r8 = r8.containsKey(r7)
            if (r8 == 0) goto L4e
            Ni.w$a r8 = r0.f13547b
            java.lang.Object r7 = r8.invoke(r7)
            Ni.F r7 = (Ni.F) r7
            goto L59
        L4e:
            Ni.F r7 = r11.i(r2)
            if (r7 == 0) goto L55
            goto L59
        L55:
            Ni.z r7 = r0.f13546a
            Ni.F r7 = r7.f13553a
        L59:
            Ni.F r8 = Ni.F.IGNORE
            if (r7 == r8) goto L5e
            goto L5f
        L5e:
            r7 = r5
        L5f:
            if (r7 != 0) goto L62
            goto L27
        L62:
            Ni.F r8 = Ni.F.WARN
            if (r7 != r8) goto L68
            r7 = r3
            goto L69
        L68:
            r7 = r4
        L69:
            Vi.l r8 = r6.f13525a
            Vi.l r7 = Vi.C2615l.a(r8, r5, r7, r3)
            java.util.Collection<Ni.b> r8 = r6.f13526b
            java.lang.String r9 = "qualifierApplicabilityTypes"
            kotlin.jvm.internal.l.g(r8, r9)
            Ni.q r9 = new Ni.q
            boolean r6 = r6.f13527c
            r9.<init>(r7, r8, r6)
        L7d:
            if (r9 == 0) goto L82
            r5 = r9
            goto L168
        L82:
            Ni.z r6 = r0.f13546a
            boolean r6 = r6.f13556d
            if (r6 == 0) goto L8b
        L88:
            r6 = r5
            goto Lf7
        L8b:
            dj.c r6 = Ni.C.f13474f
            java.lang.Object r6 = r11.c(r2, r6)
            if (r6 != 0) goto L94
            goto L88
        L94:
            java.lang.Iterable r7 = r11.f(r2)
            java.util.Iterator r7 = r7.iterator()
        L9c:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Lad
            java.lang.Object r8 = r7.next()
            java.lang.Object r9 = r11.j(r8)
            if (r9 == 0) goto L9c
            goto Lae
        Lad:
            r8 = r5
        Lae:
            if (r8 != 0) goto Lb1
            goto L88
        Lb1:
            java.util.ArrayList r6 = r11.a(r6, r3)
            java.util.LinkedHashSet r7 = new java.util.LinkedHashSet
            r7.<init>()
            java.util.Iterator r6 = r6.iterator()
        Lbe:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto Ld8
            java.lang.Object r9 = r6.next()
            java.lang.String r9 = (java.lang.String) r9
            java.util.LinkedHashMap r10 = Ni.AbstractC1675a.f13509c
            java.lang.Object r9 = r10.get(r9)
            Ni.b r9 = (Ni.EnumC1676b) r9
            if (r9 == 0) goto Lbe
            r7.add(r9)
            goto Lbe
        Ld8:
            kotlin.Pair r6 = new kotlin.Pair
            Ni.b r9 = Ni.EnumC1676b.TYPE_USE
            boolean r9 = r7.contains(r9)
            if (r9 == 0) goto Lf4
            Ni.b[] r9 = Ni.EnumC1676b.values()
            java.util.Set r9 = p042bi.n.q0(r9)
            Ni.b r10 = Ni.EnumC1676b.TYPE_PARAMETER_BOUNDS
            java.util.LinkedHashSet r9 = p042bi.L.r(r9, r10)
            java.util.LinkedHashSet r7 = p042bi.L.u(r9, r7)
        Lf4:
            r6.<init>(r8, r7)
        Lf7:
            if (r6 != 0) goto Lfb
            goto L168
        Lfb:
            java.lang.Object r7 = r6.component1()
            java.lang.Object r6 = r6.component2()
            java.util.Set r6 = (java.util.Set) r6
            Ni.F r2 = r11.i(r2)
            if (r2 != 0) goto L116
            Ni.F r2 = r11.i(r7)
            if (r2 == 0) goto L112
            goto L116
        L112:
            Ni.z r2 = r0.f13546a
            Ni.F r2 = r2.f13553a
        L116:
            r2.getClass()
            Ni.F r8 = Ni.F.IGNORE
            if (r2 != r8) goto L11e
            goto L168
        L11e:
            java.lang.String r9 = "$this$extractNullability"
            kotlin.jvm.internal.l.g(r7, r9)
            Vi.l r9 = r11.h(r7, r4)
            if (r9 == 0) goto L12a
            goto L154
        L12a:
            java.lang.Object r9 = r11.j(r7)
            if (r9 != 0) goto L132
        L130:
            r9 = r5
            goto L154
        L132:
            Ni.F r7 = r11.i(r7)
            if (r7 == 0) goto L139
            goto L13d
        L139:
            Ni.z r7 = r0.f13546a
            Ni.F r7 = r7.f13553a
        L13d:
            r7.getClass()
            if (r7 != r8) goto L143
            goto L130
        L143:
            Vi.l r8 = r11.h(r9, r4)
            if (r8 == 0) goto L130
            Ni.F r9 = Ni.F.WARN
            if (r7 != r9) goto L14f
            r7 = r3
            goto L150
        L14f:
            r7 = r4
        L150:
            Vi.l r9 = Vi.C2615l.a(r8, r5, r7, r3)
        L154:
            if (r9 != 0) goto L157
            goto L168
        L157:
            Ni.q r7 = new Ni.q
            Ni.F r8 = Ni.F.WARN
            if (r2 != r8) goto L15e
            r4 = r3
        L15e:
            Vi.l r2 = Vi.C2615l.a(r9, r5, r4, r3)
            java.util.Collection r6 = (java.util.Collection) r6
            r7.<init>(r2, r6)
            r5 = r7
        L168:
            if (r5 == 0) goto L16
            r1.add(r5)
            goto L16
        L16f:
            boolean r11 = r1.isEmpty()
            if (r11 == 0) goto L176
            goto L1de
        L176:
            java.util.EnumMap r11 = new java.util.EnumMap
            java.lang.Class<Ni.b> r13 = Ni.EnumC1676b.class
            r11.<init>(r13)
            java.util.Iterator r0 = r1.iterator()
        L181:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1a6
            java.lang.Object r1 = r0.next()
            Ni.q r1 = (Ni.q) r1
            java.util.Collection<Ni.b> r2 = r1.f13526b
            java.util.Iterator r2 = r2.iterator()
        L193:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L181
            java.lang.Object r5 = r2.next()
            Ni.b r5 = (Ni.EnumC1676b) r5
            r11.containsKey(r5)
            r11.put(r5, r1)
            goto L193
        L1a6:
            if (r12 == 0) goto L1b0
            java.util.EnumMap<Ni.b, Ni.q> r13 = r12.f13550a
            java.util.EnumMap r0 = new java.util.EnumMap
            r0.<init>(r13)
            goto L1b5
        L1b0:
            java.util.EnumMap r0 = new java.util.EnumMap
            r0.<init>(r13)
        L1b5:
            java.util.Set r11 = r11.entrySet()
            java.util.Iterator r11 = r11.iterator()
        L1bd:
            boolean r13 = r11.hasNext()
            if (r13 == 0) goto L1dc
            java.lang.Object r13 = r11.next()
            java.util.Map$Entry r13 = (java.util.Map.Entry) r13
            java.lang.Object r1 = r13.getKey()
            Ni.b r1 = (Ni.EnumC1676b) r1
            java.lang.Object r13 = r13.getValue()
            Ni.q r13 = (Ni.q) r13
            if (r13 == 0) goto L1bd
            r0.put(r1, r13)
            r4 = r3
            goto L1bd
        L1dc:
            if (r4 != 0) goto L1df
        L1de:
            return r12
        L1df:
            Ni.x r11 = new Ni.x
            r11.<init>(r0)
            return r11
    }

    public final TAnnotation c(TAnnotation r3, p087dj.c r4) {
            r2 = this;
            java.lang.Iterable r3 = r2.f(r3)
            java.util.Iterator r3 = r3.iterator()
        L8:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r3.next()
            dj.c r1 = r2.d(r0)
            boolean r1 = kotlin.jvm.internal.l.c(r1, r4)
            if (r1 == 0) goto L8
            return r0
        L1d:
            r2 = 0
            return r2
    }

    public abstract p087dj.c d(TAnnotation r1);

    public abstract Ei.InterfaceC1072e e(java.lang.Object r1);

    public abstract java.lang.Iterable<TAnnotation> f(TAnnotation r1);

    public final boolean g(TAnnotation r2, p087dj.c r3) {
            r1 = this;
            java.lang.Iterable r2 = r1.f(r2)
            boolean r0 = r2 instanceof java.util.Collection
            if (r0 == 0) goto L12
            r0 = r2
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L12
            goto L2c
        L12:
            java.util.Iterator r2 = r2.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r2.next()
            dj.c r0 = r1.d(r0)
            boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
            if (r0 == 0) goto L16
            r1 = 1
            return r1
        L2c:
            r1 = 0
            return r1
    }

    public final Vi.C2615l h(TAnnotation r6, boolean r7) {
            r5 = this;
            dj.c r0 = r5.d(r6)
            r1 = 0
            if (r0 != 0) goto L9
            goto L93
        L9:
            Ni.w r2 = r5.f13510a
            Ni.w$a r2 = r2.f13547b
            java.lang.Object r2 = r2.invoke(r0)
            Ni.F r2 = (Ni.F) r2
            r2.getClass()
            Ni.F r3 = Ni.F.IGNORE
            if (r2 != r3) goto L1b
            return r1
        L1b:
            java.util.Set<dj.c> r3 = Ni.C.f13479k
            boolean r3 = r3.contains(r0)
            r4 = 0
            if (r3 == 0) goto L27
            Vi.k r5 = Vi.EnumC2614k.NOT_NULL
            goto L85
        L27:
            java.util.Set<dj.c> r3 = Ni.C.l
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L32
            Vi.k r5 = Vi.EnumC2614k.NULLABLE
            goto L85
        L32:
            java.util.Set<dj.c> r3 = Ni.C.f13480m
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L3d
            Vi.k r5 = Vi.EnumC2614k.FORCE_FLEXIBILITY
            goto L85
        L3d:
            dj.c r3 = Ni.C.f13475g
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L93
            java.util.ArrayList r5 = r5.a(r6, r4)
            java.lang.Object r5 = p042bi.v.c0(r5)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L83
            int r6 = r5.hashCode()
            switch(r6) {
                case 73135176: goto L77;
                case 74175084: goto L6e;
                case 433141802: goto L62;
                case 1933739535: goto L59;
                default: goto L58;
            }
        L58:
            goto L93
        L59:
            java.lang.String r6 = "ALWAYS"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L93
            goto L83
        L62:
            java.lang.String r6 = "UNKNOWN"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L6b
            goto L93
        L6b:
            Vi.k r5 = Vi.EnumC2614k.FORCE_FLEXIBILITY
            goto L85
        L6e:
            java.lang.String r6 = "NEVER"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L80
            goto L93
        L77:
            java.lang.String r6 = "MAYBE"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L80
            goto L93
        L80:
            Vi.k r5 = Vi.EnumC2614k.NULLABLE
            goto L85
        L83:
            Vi.k r5 = Vi.EnumC2614k.NOT_NULL
        L85:
            Vi.l r6 = new Vi.l
            Ni.F r0 = Ni.F.WARN
            if (r2 != r0) goto L8c
            goto L8e
        L8c:
            if (r7 == 0) goto L8f
        L8e:
            r4 = 1
        L8f:
            r6.<init>(r5, r4)
            return r6
        L93:
            return r1
    }

    public final Ni.F i(TAnnotation r4) {
            r3 = this;
            Ni.w r0 = r3.f13510a
            Ni.z r1 = r0.f13546a
            dj.c r2 = r3.d(r4)
            java.util.Map<dj.c, Ni.F> r1 = r1.f13555c
            java.lang.Object r1 = r1.get(r2)
            Ni.F r1 = (Ni.F) r1
            if (r1 == 0) goto L13
            return r1
        L13:
            dj.c r1 = Ni.C.f13484q
            java.lang.Object r4 = r3.c(r4, r1)
            if (r4 == 0) goto L68
            r1 = 0
            java.util.ArrayList r3 = r3.a(r4, r1)
            java.lang.Object r3 = p042bi.v.c0(r3)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L29
            goto L68
        L29:
            Ni.z r4 = r0.f13546a
            Ni.F r4 = r4.f13554b
            if (r4 != 0) goto L67
            int r4 = r3.hashCode()
            r0 = -2137067054(0xffffffff809ef1d2, float:-1.4596757E-38)
            if (r4 == r0) goto L5b
            r0 = -1838656823(0xffffffff926852c9, float:-7.3308333E-28)
            if (r4 == r0) goto L4f
            r0 = 2656902(0x288a86, float:3.723113E-39)
            if (r4 == r0) goto L43
            goto L68
        L43:
            java.lang.String r4 = "WARN"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L4c
            goto L68
        L4c:
            Ni.F r3 = Ni.F.WARN
            return r3
        L4f:
            java.lang.String r4 = "STRICT"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L58
            goto L68
        L58:
            Ni.F r3 = Ni.F.STRICT
            return r3
        L5b:
            java.lang.String r4 = "IGNORE"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L64
            goto L68
        L64:
            Ni.F r3 = Ni.F.IGNORE
            return r3
        L67:
            return r4
        L68:
            r3 = 0
            return r3
    }

    public final TAnnotation j(TAnnotation r5) {
            r4 = this;
            java.lang.String r0 = "annotation"
            kotlin.jvm.internal.l.g(r5, r0)
            Ni.w r0 = r4.f13510a
            Ni.z r0 = r0.f13546a
            boolean r0 = r0.f13556d
            r1 = 0
            if (r0 == 0) goto Lf
            goto L57
        Lf:
            java.util.Set<dj.c> r0 = Ni.C.f13478j
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            dj.c r2 = r4.d(r5)
            boolean r0 = p042bi.v.T(r0, r2)
            if (r0 != 0) goto L61
            dj.c r0 = Ni.C.f13472d
            boolean r0 = r4.g(r5, r0)
            if (r0 == 0) goto L26
            goto L61
        L26:
            dj.c r0 = Ni.C.f13473e
            boolean r0 = r4.g(r5, r0)
            if (r0 != 0) goto L2f
            goto L57
        L2f:
            java.util.concurrent.ConcurrentHashMap<java.lang.Object, TAnnotation> r0 = r4.f13511b
            Ei.e r2 = r4.e(r5)
            java.lang.Object r3 = r0.get(r2)
            if (r3 != 0) goto L60
            java.lang.Iterable r5 = r4.f(r5)
            java.util.Iterator r5 = r5.iterator()
        L43:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto L54
            java.lang.Object r3 = r5.next()
            java.lang.Object r3 = r4.j(r3)
            if (r3 == 0) goto L43
            goto L55
        L54:
            r3 = r1
        L55:
            if (r3 != 0) goto L58
        L57:
            return r1
        L58:
            java.lang.Object r4 = r0.putIfAbsent(r2, r3)
            if (r4 != 0) goto L5f
            return r3
        L5f:
            return r4
        L60:
            return r3
        L61:
            return r5
    }
}
