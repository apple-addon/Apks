package kotlin.jvm.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J {
    public J() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.util.Collection a(java.lang.Object r1) {
            boolean r0 = r1 instanceof p328pi.a
            if (r0 == 0) goto L10
            boolean r0 = r1 instanceof p328pi.b
            if (r0 == 0) goto L9
            goto L10
        L9:
            java.lang.String r0 = "kotlin.collections.MutableCollection"
            h(r1, r0)
            r1 = 0
            throw r1
        L10:
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.ClassCastException -> L13
            return r1
        L13:
            r1 = move-exception
            java.lang.Class<kotlin.jvm.internal.J> r0 = kotlin.jvm.internal.J.class
            java.lang.String r0 = r0.getName()
            kotlin.jvm.internal.l.k(r1, r0)
            throw r1
    }

    public static java.util.Map b(java.lang.Object r1) {
            boolean r0 = r1 instanceof p328pi.a
            if (r0 == 0) goto L10
            boolean r0 = r1 instanceof p328pi.d
            if (r0 == 0) goto L9
            goto L10
        L9:
            java.lang.String r0 = "kotlin.collections.MutableMap"
            h(r1, r0)
            r1 = 0
            throw r1
        L10:
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.ClassCastException -> L13
            return r1
        L13:
            r1 = move-exception
            java.lang.Class<kotlin.jvm.internal.J> r0 = kotlin.jvm.internal.J.class
            java.lang.String r0 = r0.getName()
            kotlin.jvm.internal.l.k(r1, r0)
            throw r1
    }

    public static java.util.Set c(java.lang.Object r1) {
            boolean r0 = r1 instanceof p328pi.a
            if (r0 == 0) goto L10
            boolean r0 = r1 instanceof p328pi.e
            if (r0 == 0) goto L9
            goto L10
        L9:
            java.lang.String r0 = "kotlin.collections.MutableSet"
            h(r1, r0)
            r1 = 0
            throw r1
        L10:
            java.util.Set r1 = (java.util.Set) r1     // Catch: java.lang.ClassCastException -> L13
            return r1
        L13:
            r1 = move-exception
            java.lang.Class<kotlin.jvm.internal.J> r0 = kotlin.jvm.internal.J.class
            java.lang.String r0 = r0.getName()
            kotlin.jvm.internal.l.k(r1, r0)
            throw r1
    }

    public static void d(int r2, java.lang.Object r3) {
            if (r3 == 0) goto L1c
            boolean r0 = e(r2, r3)
            if (r0 == 0) goto L9
            goto L1c
        L9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "kotlin.jvm.functions.Function"
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            h(r3, r2)
            r2 = 0
            throw r2
        L1c:
            return
    }

    public static boolean e(int r3, java.lang.Object r4) {
            boolean r0 = r4 instanceof p020ai.InterfaceC2826f
            r1 = 0
            if (r0 == 0) goto Lb9
            boolean r0 = r4 instanceof kotlin.jvm.internal.InterfaceC5265i
            r2 = 1
            if (r0 == 0) goto L12
            kotlin.jvm.internal.i r4 = (kotlin.jvm.internal.InterfaceC5265i) r4
            int r4 = r4.getArity()
            goto Lb6
        L12:
            boolean r0 = r4 instanceof p308oi.a
            if (r0 == 0) goto L19
            r4 = r1
            goto Lb6
        L19:
            boolean r0 = r4 instanceof p308oi.l
            if (r0 == 0) goto L20
            r4 = r2
            goto Lb6
        L20:
            boolean r0 = r4 instanceof p308oi.p
            if (r0 == 0) goto L27
            r4 = 2
            goto Lb6
        L27:
            boolean r0 = r4 instanceof p308oi.q
            if (r0 == 0) goto L2e
            r4 = 3
            goto Lb6
        L2e:
            boolean r0 = r4 instanceof p308oi.r
            if (r0 == 0) goto L35
            r4 = 4
            goto Lb6
        L35:
            boolean r0 = r4 instanceof p308oi.s
            if (r0 == 0) goto L3c
            r4 = 5
            goto Lb6
        L3c:
            boolean r0 = r4 instanceof p308oi.t
            if (r0 == 0) goto L43
            r4 = 6
            goto Lb6
        L43:
            boolean r0 = r4 instanceof p308oi.u
            if (r0 == 0) goto L4a
            r4 = 7
            goto Lb6
        L4a:
            boolean r0 = r4 instanceof p308oi.v
            if (r0 == 0) goto L52
            r4 = 8
            goto Lb6
        L52:
            boolean r0 = r4 instanceof p308oi.w
            if (r0 == 0) goto L5a
            r4 = 9
            goto Lb6
        L5a:
            boolean r0 = r4 instanceof p308oi.b
            if (r0 == 0) goto L61
            r4 = 10
            goto Lb6
        L61:
            boolean r0 = r4 instanceof p308oi.c
            if (r0 == 0) goto L68
            r4 = 11
            goto Lb6
        L68:
            boolean r0 = r4 instanceof p308oi.d
            if (r0 == 0) goto L6f
            r4 = 12
            goto Lb6
        L6f:
            boolean r0 = r4 instanceof p308oi.e
            if (r0 == 0) goto L76
            r4 = 13
            goto Lb6
        L76:
            boolean r0 = r4 instanceof p308oi.f
            if (r0 == 0) goto L7d
            r4 = 14
            goto Lb6
        L7d:
            boolean r0 = r4 instanceof p308oi.g
            if (r0 == 0) goto L84
            r4 = 15
            goto Lb6
        L84:
            boolean r0 = r4 instanceof p308oi.h
            if (r0 == 0) goto L8b
            r4 = 16
            goto Lb6
        L8b:
            boolean r0 = r4 instanceof p308oi.i
            if (r0 == 0) goto L92
            r4 = 17
            goto Lb6
        L92:
            boolean r0 = r4 instanceof p308oi.j
            if (r0 == 0) goto L99
            r4 = 18
            goto Lb6
        L99:
            boolean r0 = r4 instanceof p308oi.k
            if (r0 == 0) goto La0
            r4 = 19
            goto Lb6
        La0:
            boolean r0 = r4 instanceof p308oi.m
            if (r0 == 0) goto La7
            r4 = 20
            goto Lb6
        La7:
            boolean r0 = r4 instanceof p308oi.n
            if (r0 == 0) goto Lae
            r4 = 21
            goto Lb6
        Lae:
            boolean r4 = r4 instanceof p308oi.o
            if (r4 == 0) goto Lb5
            r4 = 22
            goto Lb6
        Lb5:
            r4 = -1
        Lb6:
            if (r4 != r3) goto Lb9
            return r2
        Lb9:
            return r1
    }

    public static boolean f(java.lang.Object r1) {
            boolean r0 = r1 instanceof java.util.List
            if (r0 == 0) goto Le
            boolean r0 = r1 instanceof p328pi.a
            if (r0 == 0) goto Lc
            boolean r1 = r1 instanceof p328pi.c
            if (r1 == 0) goto Le
        Lc:
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    public static boolean g(java.lang.Object r1) {
            boolean r0 = r1 instanceof java.util.Set
            if (r0 == 0) goto Le
            boolean r0 = r1 instanceof p328pi.a
            if (r0 == 0) goto Lc
            boolean r1 = r1 instanceof p328pi.e
            if (r1 == 0) goto Le
        Lc:
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    public static void h(java.lang.Object r1, java.lang.String r2) {
            if (r1 != 0) goto L5
            java.lang.String r1 = "null"
            goto Ld
        L5:
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
        Ld:
            java.lang.String r0 = " cannot be cast to "
            java.lang.String r1 = J3.C1334e.a(r1, r0, r2)
            java.lang.ClassCastException r2 = new java.lang.ClassCastException
            r2.<init>(r1)
            java.lang.Class<kotlin.jvm.internal.J> r1 = kotlin.jvm.internal.J.class
            java.lang.String r1 = r1.getName()
            kotlin.jvm.internal.l.k(r2, r1)
            throw r2
    }
}
