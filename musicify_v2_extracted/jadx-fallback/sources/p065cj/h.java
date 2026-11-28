package p065cj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p109ej.f f37361a = null;

    static {
            ej.f r0 = new ej.f
            r0.<init>()
            ej.h$f<Yi.c, bj.a$b> r1 = p043bj.a.f36261a
            r0.a(r1)
            ej.h$f<Yi.h, bj.a$b> r1 = p043bj.a.f36262b
            r0.a(r1)
            ej.h$f<Yi.h, java.lang.Integer> r1 = p043bj.a.f36263c
            r0.a(r1)
            ej.h$f<Yi.m, bj.a$c> r1 = p043bj.a.f36264d
            r0.a(r1)
            ej.h$f<Yi.m, java.lang.Integer> r1 = p043bj.a.f36265e
            r0.a(r1)
            ej.h$f<Yi.p, java.util.List<Yi.a>> r1 = p043bj.a.f36266f
            r0.a(r1)
            ej.h$f<Yi.p, java.lang.Boolean> r1 = p043bj.a.f36267g
            r0.a(r1)
            ej.h$f<Yi.r, java.util.List<Yi.a>> r1 = p043bj.a.f36268h
            r0.a(r1)
            ej.h$f<Yi.b, java.lang.Integer> r1 = p043bj.a.f36269i
            r0.a(r1)
            ej.h$f<Yi.b, java.util.List<Yi.m>> r1 = p043bj.a.f36270j
            r0.a(r1)
            ej.h$f<Yi.b, java.lang.Integer> r1 = p043bj.a.f36271k
            r0.a(r1)
            ej.h$f<Yi.b, java.lang.Integer> r1 = p043bj.a.l
            r0.a(r1)
            ej.h$f<Yi.k, java.lang.Integer> r1 = p043bj.a.f36272m
            r0.a(r1)
            ej.h$f<Yi.k, java.util.List<Yi.m>> r1 = p043bj.a.f36273n
            r0.a(r1)
            p065cj.h.f37361a = r0
            return
    }

    public static cj.d.b a(Yi.c r8, p021aj.c r9, p021aj.g r10) {
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.l.g(r10, r0)
            ej.h$f<Yi.c, bj.a$b> r0 = p043bj.a.f36261a
            java.lang.String r1 = "constructorSignature"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = p021aj.e.a(r8, r0)
            bj.a$b r0 = (bj.a.b) r0
            if (r0 == 0) goto L2b
            int r1 = r0.f36288b
            r2 = 1
            r1 = r1 & r2
            if (r1 != r2) goto L2b
            int r1 = r0.f36289c
            java.lang.String r1 = r9.c(r1)
            goto L2d
        L2b:
            java.lang.String r1 = "<init>"
        L2d:
            if (r0 == 0) goto L3c
            int r2 = r0.f36288b
            r3 = 2
            r2 = r2 & r3
            if (r2 != r3) goto L3c
            int r8 = r0.f36290d
            java.lang.String r8 = r9.c(r8)
            goto L80
        L3c:
            java.util.List<Yi.t> r8 = r8.f27100e
            java.lang.String r0 = "getValueParameterList(...)"
            kotlin.jvm.internal.l.f(r8, r0)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = p042bi.p.A(r8, r0)
            r2.<init>(r0)
            java.util.Iterator r8 = r8.iterator()
        L54:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L73
            java.lang.Object r0 = r8.next()
            Yi.t r0 = (Yi.t) r0
            kotlin.jvm.internal.l.d(r0)
            Yi.p r0 = p021aj.f.e(r0, r10)
            java.lang.String r0 = e(r0, r9)
            if (r0 != 0) goto L6f
            r8 = 0
            return r8
        L6f:
            r2.add(r0)
            goto L54
        L73:
            java.lang.String r5 = ")V"
            r6 = 0
            java.lang.String r3 = ""
            java.lang.String r4 = "("
            r7 = 56
            java.lang.String r8 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
        L80:
            cj.d$b r9 = new cj.d$b
            r9.<init>(r1, r8)
            return r9
    }

    public static cj.d.a b(Yi.m r4, p021aj.c r5, p021aj.g r6, boolean r7) {
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.l.g(r6, r0)
            ej.h$f<Yi.m, bj.a$c> r0 = p043bj.a.f36264d
            java.lang.String r1 = "propertySignature"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = p021aj.e.a(r4, r0)
            bj.a$c r0 = (bj.a.c) r0
            r1 = 0
            if (r0 != 0) goto L20
            goto L54
        L20:
            int r2 = r0.f36298b
            r3 = 1
            r2 = r2 & r3
            if (r2 != r3) goto L29
            bj.a$a r0 = r0.f36299c
            goto L2a
        L29:
            r0 = r1
        L2a:
            if (r0 != 0) goto L2f
            if (r7 == 0) goto L2f
            goto L54
        L2f:
            if (r0 == 0) goto L39
            int r7 = r0.f36277b
            r7 = r7 & r3
            if (r7 != r3) goto L39
            int r7 = r0.f36278c
            goto L3b
        L39:
            int r7 = r4.f27237f
        L3b:
            if (r0 == 0) goto L4a
            int r2 = r0.f36277b
            r3 = 2
            r2 = r2 & r3
            if (r2 != r3) goto L4a
            int r4 = r0.f36279d
            java.lang.String r4 = r5.c(r4)
            goto L55
        L4a:
            Yi.p r4 = p021aj.f.d(r4, r6)
            java.lang.String r4 = e(r4, r5)
            if (r4 != 0) goto L55
        L54:
            return r1
        L55:
            cj.d$a r6 = new cj.d$a
            java.lang.String r5 = r5.c(r7)
            r6.<init>(r5, r4)
            return r6
    }

    public static cj.d.b c(Yi.h r11, p021aj.c r12, p021aj.g r13) {
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.l.g(r13, r0)
            ej.h$f<Yi.h, bj.a$b> r0 = p043bj.a.f36262b
            java.lang.String r1 = "methodSignature"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = p021aj.e.a(r11, r0)
            bj.a$b r0 = (bj.a.b) r0
            if (r0 == 0) goto L27
            int r1 = r0.f36288b
            r2 = 1
            r1 = r1 & r2
            if (r1 != r2) goto L27
            int r1 = r0.f36289c
            goto L29
        L27:
            int r1 = r11.f27173f
        L29:
            if (r0 == 0) goto L39
            int r2 = r0.f36288b
            r3 = 2
            r2 = r2 & r3
            if (r2 != r3) goto L39
            int r11 = r0.f36290d
            java.lang.String r11 = r12.c(r11)
            goto Lbc
        L39:
            Yi.p r0 = p021aj.f.b(r11, r13)
            java.util.List r0 = p042bi.o.u(r0)
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.List<Yi.t> r2 = r11.f27163L
            java.lang.String r3 = "getValueParameterList(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r5 = p042bi.p.A(r2, r4)
            r3.<init>(r5)
            java.util.Iterator r2 = r2.iterator()
        L5b:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L72
            java.lang.Object r5 = r2.next()
            Yi.t r5 = (Yi.t) r5
            kotlin.jvm.internal.l.d(r5)
            Yi.p r5 = p021aj.f.e(r5, r13)
            r3.add(r5)
            goto L5b
        L72:
            java.util.ArrayList r0 = p042bi.v.u0(r3, r0)
            java.util.ArrayList r5 = new java.util.ArrayList
            int r2 = p042bi.p.A(r0, r4)
            r5.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L83:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L9a
            java.lang.Object r2 = r0.next()
            Yi.p r2 = (Yi.p) r2
            java.lang.String r2 = e(r2, r12)
            if (r2 != 0) goto L96
            goto La4
        L96:
            r5.add(r2)
            goto L83
        L9a:
            Yi.p r11 = p021aj.f.c(r11, r13)
            java.lang.String r11 = e(r11, r12)
            if (r11 != 0) goto La6
        La4:
            r11 = 0
            return r11
        La6:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r8 = ")"
            r9 = 0
            java.lang.String r6 = ""
            java.lang.String r7 = "("
            r10 = 56
            java.lang.String r0 = p042bi.v.j0(r5, r6, r7, r8, r9, r10)
            java.lang.String r11 = J3.B.a(r13, r0, r11)
        Lbc:
            cj.d$b r13 = new cj.d$b
            java.lang.String r12 = r12.c(r1)
            r13.<init>(r12, r11)
            return r13
    }

    public static final boolean d(Yi.m r2) {
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r2, r0)
            aj.b$a r0 = p065cj.c.f37348a
            ej.h$f<Yi.m, java.lang.Integer> r1 = p043bj.a.f36265e
            java.lang.Object r2 = r2.f(r1)
            java.lang.String r1 = "getExtension(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Boolean r2 = r0.c(r2)
            boolean r2 = r2.booleanValue()
            return r2
    }

    public static java.lang.String e(Yi.p r2, p021aj.c r3) {
            int r0 = r2.f27296c
            r1 = 16
            r0 = r0 & r1
            if (r0 != r1) goto L12
            int r2 = r2.f27302j
            java.lang.String r2 = r3.b(r2)
            java.lang.String r2 = p065cj.b.b(r2)
            return r2
        L12:
            r2 = 0
            return r2
    }

    public static final kotlin.Pair<p065cj.f, Yi.b> f(java.lang.String[] r3, java.lang.String[] r4) {
            java.lang.String r0 = "strings"
            kotlin.jvm.internal.l.g(r4, r0)
            byte[] r3 = p065cj.a.a(r3)
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            r0.<init>(r3)
            kotlin.Pair r3 = new kotlin.Pair
            cj.f r4 = g(r0, r4)
            Yi.b$a r1 = Yi.b.f27037m0
            r1.getClass()
            ej.d r2 = new ej.d
            r2.<init>(r0)
            ej.f r0 = p065cj.h.f37361a
            java.lang.Object r0 = r1.a(r2, r0)
            ej.p r0 = (p109ej.p) r0
            r1 = 0
            r2.a(r1)     // Catch: p109ej.j -> L33
            p109ej.b.b(r0)
            Yi.b r0 = (Yi.b) r0
            r3.<init>(r4, r0)
            return r3
        L33:
            r3 = move-exception
            r3.f57396a = r0
            throw r3
    }

    public static p065cj.f g(java.io.ByteArrayInputStream r6, java.lang.String[] r7) {
            cj.f r0 = new cj.f
            bj.a$d$a r1 = bj.a.d.f36313h
            ej.f r2 = p065cj.h.f37361a
            ej.p r6 = r1.c(r6, r2)
            bj.a$d r6 = (bj.a.d) r6
            java.lang.String r1 = "parseDelimitedFrom(...)"
            kotlin.jvm.internal.l.f(r6, r1)
            java.lang.String r1 = "strings"
            kotlin.jvm.internal.l.g(r7, r1)
            java.util.List<java.lang.Integer> r1 = r6.f36316c
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L21
            bi.z r1 = p042bi.z.f36260a
            goto L27
        L21:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Set r1 = p042bi.v.R0(r1)
        L27:
            java.util.List<bj.a$d$c> r6 = r6.f36315b
            java.lang.String r2 = "getRecordList(...)"
            kotlin.jvm.internal.l.f(r6, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r3 = r6.size()
            r2.ensureCapacity(r3)
            java.util.Iterator r6 = r6.iterator()
        L3e:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L55
            java.lang.Object r3 = r6.next()
            bj.a$d$c r3 = (bj.a.d.c) r3
            int r4 = r3.f36327c
            r5 = 0
        L4d:
            if (r5 >= r4) goto L3e
            r2.add(r3)
            int r5 = r5 + 1
            goto L4d
        L55:
            r2.trimToSize()
            r0.<init>(r7, r1, r2)
            return r0
    }

    public static final kotlin.Pair<p065cj.f, Yi.k> h(java.lang.String[] r3, java.lang.String[] r4) {
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "strings"
            kotlin.jvm.internal.l.g(r4, r0)
            byte[] r3 = p065cj.a.a(r3)
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            r0.<init>(r3)
            kotlin.Pair r3 = new kotlin.Pair
            cj.f r4 = g(r0, r4)
            Yi.k$a r1 = Yi.k.f27194x
            r1.getClass()
            ej.d r2 = new ej.d
            r2.<init>(r0)
            ej.f r0 = p065cj.h.f37361a
            java.lang.Object r0 = r1.a(r2, r0)
            ej.p r0 = (p109ej.p) r0
            r1 = 0
            r2.a(r1)     // Catch: p109ej.j -> L38
            p109ej.b.b(r0)
            Yi.k r0 = (Yi.k) r0
            r3.<init>(r4, r0)
            return r3
        L38:
            r3 = move-exception
            r3.f57396a = r0
            throw r3
    }
}
