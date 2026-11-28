package ik;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<Base> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p445vi.d<Base> f59919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f59920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p308oi.l<? super java.lang.String, ? extends p044bk.b<? extends Base>> f59921c;

    public b(p445vi.d r2) {
            r1 = this;
            java.lang.String r0 = "baseClass"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f59919a = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f59920b = r2
            return
    }

    public final void a(ik.e r10) {
            r9 = this;
            java.util.ArrayList r0 = r9.f59920b
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            vi.d<Base> r2 = r9.f59919a
            if (r1 == 0) goto L136
            java.lang.Object r1 = r0.next()
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r3 = r1.component1()
            vi.d r3 = (p445vi.d) r3
            java.lang.Object r1 = r1.component2()
            bk.c r1 = (p044bk.c) r1
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.reflect.KClass<Base of kotlinx.serialization.modules.PolymorphicModuleBuilder>"
            kotlin.jvm.internal.l.e(r3, r4)
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>"
            kotlin.jvm.internal.l.e(r1, r4)
            r10.getClass()
            java.lang.String r4 = "baseClass"
            kotlin.jvm.internal.l.g(r2, r4)
            java.lang.String r4 = "concreteClass"
            kotlin.jvm.internal.l.g(r3, r4)
            java.lang.String r4 = "concreteSerializer"
            kotlin.jvm.internal.l.g(r1, r4)
            dk.e r4 = r1.getDescriptor()
            java.lang.String r4 = r4.h()
            java.util.HashMap r5 = r10.f59928b
            java.lang.Object r6 = r5.get(r2)
            if (r6 != 0) goto L54
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            r5.put(r2, r6)
        L54:
            java.util.Map r6 = (java.util.Map) r6
            java.util.HashMap r5 = r10.f59930d
            java.lang.Object r7 = r5.get(r2)
            if (r7 != 0) goto L66
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            r5.put(r2, r7)
        L66:
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r5 = r6.get(r3)
            bk.c r5 = (p044bk.c) r5
            if (r5 == 0) goto L93
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L77
            goto L93
        L77:
            ik.d r9 = new ik.d
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "Serializer for "
            r10.<init>(r0)
            r10.append(r3)
            java.lang.String r0 = " already registered in the scope of "
            r10.append(r0)
            r10.append(r2)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L93:
            java.lang.Object r5 = r7.get(r4)
            bk.c r5 = (p044bk.c) r5
            if (r5 == 0) goto L12e
            boolean r8 = r5.equals(r1)
            if (r8 != 0) goto L12e
            java.util.Set r9 = r6.entrySet()
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            bi.u r9 = p042bi.v.Q(r9)
            java.lang.Iterable r9 = r9.f36256b
            java.util.Iterator r9 = r9.iterator()
        Lb1:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto Lc5
            java.lang.Object r10 = r9.next()
            r0 = r10
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            if (r0 != r5) goto Lb1
            goto Lc6
        Lc5:
            r10 = 0
        Lc6:
            java.util.Map$Entry r10 = (java.util.Map.Entry) r10
            if (r10 == 0) goto L111
            java.lang.Object r9 = r10.getKey()
            vi.d r9 = (p445vi.d) r9
            if (r9 == 0) goto L111
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r6 = "Multiple polymorphic serializers in a scope of '"
            r0.<init>(r6)
            r0.append(r2)
            java.lang.String r2 = "' have the same serial name '"
            r0.append(r2)
            r0.append(r4)
            java.lang.String r2 = "': "
            r0.append(r2)
            r0.append(r1)
            java.lang.String r1 = " for '"
            r0.append(r1)
            r0.append(r3)
            java.lang.String r2 = "' and "
            r0.append(r2)
            r0.append(r5)
            r0.append(r1)
            r0.append(r9)
            r9 = 39
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r10.<init>(r9)
            throw r10
        L111:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "Name "
            r10.<init>(r0)
            r10.append(r4)
            java.lang.String r0 = " is registered in the module but no Kotlin class is associated with it."
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L12e:
            r6.put(r3, r1)
            r7.put(r4, r1)
            goto L6
        L136:
            oi.l<? super java.lang.String, ? extends bk.b<? extends Base>> r9 = r9.f59921c
            if (r9 == 0) goto L177
            r10.getClass()
            java.lang.String r0 = "baseClass"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "defaultDeserializerProvider"
            kotlin.jvm.internal.l.g(r9, r0)
            java.util.HashMap r10 = r10.f59931e
            java.lang.Object r0 = r10.get(r2)
            oi.l r0 = (p308oi.l) r0
            if (r0 == 0) goto L174
            boolean r1 = r0.equals(r9)
            if (r1 == 0) goto L158
            goto L174
        L158:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r1 = "Default deserializers provider for "
            r10.<init>(r1)
            r10.append(r2)
            java.lang.String r1 = " is already registered: "
            r10.append(r1)
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L174:
            r10.put(r2, r9)
        L177:
            return
    }

    public final void b(p308oi.l<? super java.lang.String, ? extends p044bk.b<? extends Base>> r2) {
            r1 = this;
            oi.l<? super java.lang.String, ? extends bk.b<? extends Base>> r0 = r1.f59921c
            if (r0 != 0) goto L7
            r1.f59921c = r2
            return
        L7:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "Default deserializer provider is already registered for class "
            r2.<init>(r0)
            vi.d<Base> r0 = r1.f59919a
            r2.append(r0)
            java.lang.String r0 = ": "
            r2.append(r0)
            oi.l<? super java.lang.String, ? extends bk.b<? extends Base>> r1 = r1.f59921c
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    public final <T extends Base> void c(p445vi.d<T> r2, p044bk.c<T> r3) {
            r1 = this;
            java.lang.String r0 = "subclass"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.ArrayList r1 = r1.f59920b
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r2, r3)
            r1.add(r0)
            return
    }
}
