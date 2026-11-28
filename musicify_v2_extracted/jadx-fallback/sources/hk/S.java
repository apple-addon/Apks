package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59301a = null;

        static {
                gk.a[] r0 = gk.EnumC5003a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                gk.a r1 = gk.EnumC5003a.NONE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                gk.a r1 = gk.EnumC5003a.POLYMORPHIC     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                gk.a r1 = gk.EnumC5003a.ALL_JSON_OBJECTS     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                hk.S.a.f59301a = r0
                return
        }
    }

    public static final void a(p044bk.j r4, p044bk.j r5, java.lang.String r6) {
            boolean r0 = r4 instanceof p044bk.g
            if (r0 != 0) goto L5
            goto L18
        L5:
            dk.e r0 = r5.getDescriptor()
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)
            java.util.Set r0 = fk.C4956a0.a(r0)
            boolean r0 = r0.contains(r6)
            if (r0 != 0) goto L19
        L18:
            return
        L19:
            bk.g r4 = (p044bk.g) r4
            dk.e r4 = r4.getDescriptor()
            java.lang.String r4 = r4.h()
            dk.e r5 = r5.getDescriptor()
            java.lang.String r5 = r5.h()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Sealed class '"
            java.lang.String r2 = "' cannot be serialized as base class '"
            java.lang.String r3 = "' because it has property name that conflicts with JSON class discriminator '"
            java.lang.StringBuilder r4 = A6.m.b(r1, r5, r2, r4, r3)
            r4.append(r6)
            java.lang.String r5 = "'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    public static final void b(p088dk.i r1) {
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof dk.i.b
            if (r0 != 0) goto L22
            boolean r0 = r1 instanceof p088dk.d
            if (r0 != 0) goto L1a
            boolean r1 = r1 instanceof p088dk.c
            if (r1 != 0) goto L12
            return
        L12:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Actual serializer for polymorphic cannot be polymorphic itself"
            r1.<init>(r0)
            throw r1
        L1a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead"
            r1.<init>(r0)
            throw r1
        L22:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead"
            r1.<init>(r0)
            throw r1
    }

    public static final java.lang.String c(p088dk.e r2, gk.AbstractC5005c r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.List r2 = r2.getAnnotations()
            java.util.Iterator r2 = r2.iterator()
        L12:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L29
            java.lang.Object r0 = r2.next()
            java.lang.annotation.Annotation r0 = (java.lang.annotation.Annotation) r0
            boolean r1 = r0 instanceof gk.h
            if (r1 == 0) goto L12
            gk.h r0 = (gk.h) r0
            java.lang.String r2 = r0.discriminator()
            return r2
        L29:
            gk.i r2 = r3.f58900a
            java.lang.String r2 = r2.f58928h
            return r2
    }

    public static final void d(gk.l r3, java.lang.String r4) {
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r3, r0)
            hk.w r0 = new hk.w
            java.lang.String r1 = "Class with serial name "
            java.lang.String r2 = " cannot be serialized polymorphically because it is represented as "
            java.lang.StringBuilder r4 = H.C1151a.h(r1, r4, r2)
            java.lang.Class r3 = r3.getClass()
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r3 = r1.b(r3)
            java.lang.String r3 = r3.i()
            r4.append(r3)
            java.lang.String r3 = ". Make sure that its JsonTransformingSerializer returns JsonObject, so class discriminator can be added to it."
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r0.<init>(r3)
            throw r0
    }
}
