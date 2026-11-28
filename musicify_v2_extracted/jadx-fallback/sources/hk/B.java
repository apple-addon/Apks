package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hk.C5036s.a<java.util.Map<java.lang.String, java.lang.Integer>> f59264a = null;

    static {
            hk.s$a r0 = new hk.s$a
            r0.<init>()
            hk.B.f59264a = r0
            return
    }

    public static final int a(p088dk.e r5, gk.AbstractC5005c r6, java.lang.String r7) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r7, r0)
            d(r5, r6)
            int r0 = r5.c(r7)
            r1 = -3
            if (r0 == r1) goto L1a
            goto L20
        L1a:
            gk.i r2 = r6.f58900a
            boolean r2 = r2.f58929i
            if (r2 != 0) goto L21
        L20:
            return r0
        L21:
            hk.s$a<java.util.Map<java.lang.String, java.lang.Integer>> r0 = hk.B.f59264a
            G5.k r2 = new G5.k
            r3 = 5
            r2.<init>(r5, r3, r6)
            hk.s r6 = r6.f58902c
            r6.getClass()
            java.lang.Object r3 = r6.a(r5, r0)
            if (r3 == 0) goto L35
            goto L4f
        L35:
            java.lang.Object r3 = r2.invoke()
            java.util.concurrent.ConcurrentHashMap r6 = r6.f59371a
            java.lang.Object r2 = r6.get(r5)
            if (r2 != 0) goto L4a
            java.util.concurrent.ConcurrentHashMap r2 = new java.util.concurrent.ConcurrentHashMap
            r4 = 2
            r2.<init>(r4)
            r6.put(r5, r2)
        L4a:
            java.util.Map r2 = (java.util.Map) r2
            r2.put(r0, r3)
        L4f:
            java.util.Map r3 = (java.util.Map) r3
            java.lang.Object r5 = r3.get(r7)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L5e
            int r5 = r5.intValue()
            return r5
        L5e:
            return r1
    }

    public static final int b(p088dk.e r1, gk.AbstractC5005c r2, java.lang.String r3, java.lang.String r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "suffix"
            kotlin.jvm.internal.l.g(r4, r0)
            int r2 = a(r1, r2, r3)
            r0 = -3
            if (r2 == r0) goto L1c
            return r2
        L1c:
            bk.i r2 = new bk.i
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r1.h()
            r0.append(r1)
            java.lang.String r1 = " does not contain element with name '"
            r0.append(r1)
            r0.append(r3)
            r1 = 39
            r0.append(r1)
            r0.append(r4)
            java.lang.String r1 = r0.toString()
            r2.<init>(r1)
            throw r2
    }

    public static final boolean c(p088dk.e r1, gk.AbstractC5005c r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r2, r0)
            gk.i r2 = r2.f58900a
            boolean r2 = r2.f58922b
            if (r2 != 0) goto L3b
            java.util.List r1 = r1.getAnnotations()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r2 = r1 instanceof java.util.Collection
            if (r2 == 0) goto L24
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L24
            goto L39
        L24:
            java.util.Iterator r1 = r1.iterator()
        L28:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L39
            java.lang.Object r2 = r1.next()
            java.lang.annotation.Annotation r2 = (java.lang.annotation.Annotation) r2
            boolean r2 = r2 instanceof gk.q
            if (r2 == 0) goto L28
            goto L3b
        L39:
            r1 = 0
            return r1
        L3b:
            r1 = 1
            return r1
    }

    public static final void d(p088dk.e r1, gk.AbstractC5005c r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.i r1 = r1.getKind()
            dk.j$a r2 = dk.j.a.f56976a
            kotlin.jvm.internal.l.c(r1, r2)
            return
    }
}
