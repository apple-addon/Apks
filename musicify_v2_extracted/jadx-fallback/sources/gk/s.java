package gk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s {
    public static gk.r a(p308oi.l r15) {
            gk.c$a r0 = gk.AbstractC5005c.f58899d
            java.lang.String r1 = "from"
            kotlin.jvm.internal.l.g(r0, r1)
            gk.g r1 = new gk.g
            r1.<init>()
            gk.i r2 = r0.f58900a
            boolean r3 = r2.f58921a
            r1.f58910a = r3
            boolean r3 = r2.f58925e
            r1.f58911b = r3
            boolean r3 = r2.f58922b
            r1.f58912c = r3
            boolean r3 = r2.f58923c
            r1.f58913d = r3
            boolean r3 = r2.f58924d
            r1.f58914e = r3
            java.lang.String r3 = r2.f58926f
            r1.f58915f = r3
            boolean r4 = r2.f58927g
            r1.f58916g = r4
            java.lang.String r4 = r2.f58928h
            r1.f58917h = r4
            gk.a r4 = r2.f58930j
            r1.f58918i = r4
            boolean r2 = r2.f58929i
            r1.f58919j = r2
            ik.c r0 = r0.f58901b
            r1.f58920k = r0
            r15.invoke(r1)
            boolean r15 = r1.f58914e
            r0 = 0
            java.lang.String r2 = "    "
            if (r15 != 0) goto L53
            boolean r15 = kotlin.jvm.internal.l.c(r3, r2)
            if (r15 == 0) goto L4b
            goto L88
        L4b:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Indent should not be specified when default printing mode is used"
            r15.<init>(r0)
            throw r15
        L53:
            boolean r15 = kotlin.jvm.internal.l.c(r3, r2)
            if (r15 != 0) goto L88
            r15 = r0
        L5a:
            int r2 = r3.length()
            if (r15 >= r2) goto L88
            char r2 = r3.charAt(r15)
            r4 = 32
            if (r2 == r4) goto L85
            r4 = 9
            if (r2 == r4) goto L85
            r4 = 13
            if (r2 == r4) goto L85
            r4 = 10
            if (r2 != r4) goto L75
            goto L85
        L75:
            java.lang.String r15 = "Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had "
            java.lang.String r15 = r15.concat(r3)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r15 = r15.toString()
            r0.<init>(r15)
            throw r0
        L85:
            int r15 = r15 + 1
            goto L5a
        L88:
            gk.i r4 = new gk.i
            boolean r5 = r1.f58910a
            boolean r6 = r1.f58912c
            boolean r7 = r1.f58913d
            boolean r8 = r1.f58914e
            boolean r9 = r1.f58911b
            boolean r11 = r1.f58916g
            java.lang.String r12 = r1.f58917h
            boolean r13 = r1.f58919j
            gk.a r14 = r1.f58918i
            java.lang.String r10 = r1.f58915f
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            gk.r r15 = new gk.r
            ik.c r1 = r1.f58920k
            java.lang.String r2 = "module"
            kotlin.jvm.internal.l.g(r1, r2)
            r15.<init>(r4, r1)
            ik.c r2 = ik.f.f59933a
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto Lb7
            goto L268
        Lb7:
            gk.a r2 = gk.EnumC5003a.NONE
            gk.a r3 = r4.f58930j
            r5 = 1
            if (r3 == r2) goto Lc0
            r2 = r5
            goto Lc1
        Lc0:
            r2 = r0
        Lc1:
            java.lang.Object r3 = r1.f59922b
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        Lcb:
            boolean r6 = r3.hasNext()
            java.lang.String r7 = "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>"
            if (r6 == 0) goto L10f
            java.lang.Object r6 = r3.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r8 = r6.getKey()
            vi.d r8 = (p445vi.d) r8
            java.lang.Object r6 = r6.getValue()
            ik.a r6 = (ik.a) r6
            boolean r9 = r6 instanceof ik.a.C0712a
            if (r9 == 0) goto Lf6
            kotlin.jvm.internal.l.e(r8, r7)
            ik.a$a r6 = (ik.a.C0712a) r6
            bk.c<?> r6 = r6.f59917a
            java.lang.String r7 = "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>"
            kotlin.jvm.internal.l.e(r6, r7)
            goto Lcb
        Lf6:
            boolean r7 = r6 instanceof ik.a.b
            if (r7 == 0) goto L109
            ik.a$b r6 = (ik.a.b) r6
            oi.l<java.util.List<? extends bk.c<?>>, bk.c<?>> r6 = r6.f59918a
            java.lang.String r7 = "kClass"
            kotlin.jvm.internal.l.g(r8, r7)
            java.lang.String r7 = "provider"
            kotlin.jvm.internal.l.g(r6, r7)
            goto Lcb
        L109:
            ai.n r15 = new ai.n
            r15.<init>()
            throw r15
        L10f:
            java.lang.Object r3 = r1.f59923c
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L119:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L20c
            java.lang.Object r6 = r3.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r8 = r6.getKey()
            vi.d r8 = (p445vi.d) r8
            java.lang.Object r6 = r6.getValue()
            java.util.Map r6 = (java.util.Map) r6
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L139:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L119
            java.lang.Object r9 = r6.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            java.lang.Object r10 = r9.getKey()
            vi.d r10 = (p445vi.d) r10
            java.lang.Object r9 = r9.getValue()
            bk.c r9 = (p044bk.c) r9
            kotlin.jvm.internal.l.e(r8, r7)
            kotlin.jvm.internal.l.e(r10, r7)
            java.lang.String r11 = "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>"
            kotlin.jvm.internal.l.e(r9, r11)
            dk.e r9 = r9.getDescriptor()
            dk.i r11 = r9.getKind()
            boolean r12 = r11 instanceof p088dk.c
            java.lang.String r13 = "Serializer for "
            if (r12 != 0) goto L1e9
            dk.i$a r12 = dk.i.a.f56974a
            boolean r12 = kotlin.jvm.internal.l.c(r11, r12)
            if (r12 != 0) goto L1e9
            if (r2 != 0) goto L175
            goto L18d
        L175:
            dk.j$b r12 = dk.j.b.f56977a
            boolean r12 = kotlin.jvm.internal.l.c(r11, r12)
            if (r12 != 0) goto L1c6
            dk.j$c r12 = dk.j.c.f56978a
            boolean r12 = kotlin.jvm.internal.l.c(r11, r12)
            if (r12 != 0) goto L1c6
            boolean r12 = r11 instanceof p088dk.d
            if (r12 != 0) goto L1c6
            boolean r12 = r11 instanceof dk.i.b
            if (r12 != 0) goto L1c6
        L18d:
            if (r2 == 0) goto L139
            int r11 = r9.d()
            r12 = r0
        L194:
            if (r12 >= r11) goto L139
            java.lang.String r13 = r9.e(r12)
            java.lang.String r14 = r4.f58928h
            boolean r14 = kotlin.jvm.internal.l.c(r13, r14)
            if (r14 != 0) goto L1a5
            int r12 = r12 + 1
            goto L194
        L1a5:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Polymorphic serializer for "
            r0.<init>(r1)
            r0.append(r10)
            java.lang.String r1 = " has property '"
            r0.append(r1)
            r0.append(r13)
            java.lang.String r1 = "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r15.<init>(r0)
            throw r15
        L1c6:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r13)
            java.lang.String r1 = r10.i()
            r0.append(r1)
            java.lang.String r1 = " of kind "
            r0.append(r1)
            r0.append(r11)
            java.lang.String r1 = " cannot be serialized polymorphically with class discriminator."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r15.<init>(r0)
            throw r15
        L1e9:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r13)
            java.lang.String r1 = r10.i()
            r0.append(r1)
            java.lang.String r1 = " can't be registered as a subclass for polymorphic serialization because its kind "
            r0.append(r1)
            r0.append(r11)
            java.lang.String r1 = " is not concrete. To work with multiple hierarchies, register it as a base class."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r15.<init>(r0)
            throw r15
        L20c:
            java.lang.Object r0 = r1.f59924d
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L216:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L23a
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            vi.d r3 = (p445vi.d) r3
            java.lang.Object r2 = r2.getValue()
            oi.l r2 = (p308oi.l) r2
            kotlin.jvm.internal.l.e(r3, r7)
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"value\")] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>"
            kotlin.jvm.internal.l.e(r2, r3)
            kotlin.jvm.internal.J.d(r5, r2)
            goto L216
        L23a:
            java.lang.Object r0 = r1.f59926f
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L244:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L268
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            vi.d r2 = (p445vi.d) r2
            java.lang.Object r1 = r1.getValue()
            oi.l r1 = (p308oi.l) r1
            kotlin.jvm.internal.l.e(r2, r7)
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"className\")] kotlin.String?, kotlinx.serialization.DeserializationStrategy<kotlin.Any>?>"
            kotlin.jvm.internal.l.e(r1, r2)
            kotlin.jvm.internal.J.d(r5, r1)
            goto L244
        L268:
            return r15
    }
}
