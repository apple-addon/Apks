package Vi;

/* JADX INFO: renamed from: Vi.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2607d<TAnnotation> {

    /* JADX INFO: renamed from: Vi.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p484xj.f f24302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ni.x f24303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p484xj.l f24304c;

        public a(p484xj.f r1, Ni.x r2, p484xj.l r3) {
                r0 = this;
                r0.<init>()
                r0.f24302a = r1
                r0.f24303b = r2
                r0.f24304c = r3
                return
        }
    }

    public static void a(java.lang.Object r1, java.util.ArrayList r2, Vi.C2606c r3) {
            r2.add(r1)
            java.lang.Object r1 = r3.invoke(r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            if (r1 == 0) goto L1d
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r1.next()
            a(r0, r2, r3)
            goto Lf
        L1d:
            return
    }

    public static Vi.EnumC2614k c(p484xj.f r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            uj.t r0 = vj.b.a.g(r1)
            if (r0 == 0) goto L11
            uj.H r0 = vj.b.a.M(r0)
            if (r0 != 0) goto L18
        L11:
            uj.H r0 = vj.b.a.h(r1)
            kotlin.jvm.internal.l.d(r0)
        L18:
            boolean r0 = vj.b.a.E(r0)
            if (r0 == 0) goto L21
            Vi.k r1 = Vi.EnumC2614k.NULLABLE
            return r1
        L21:
            uj.t r0 = vj.b.a.g(r1)
            if (r0 == 0) goto L2d
            uj.H r0 = vj.b.a.W(r0)
            if (r0 != 0) goto L34
        L2d:
            uj.H r0 = vj.b.a.h(r1)
            kotlin.jvm.internal.l.d(r0)
        L34:
            boolean r1 = vj.b.a.E(r0)
            if (r1 != 0) goto L3d
            Vi.k r1 = Vi.EnumC2614k.NOT_NULL
            return r1
        L3d:
            r1 = 0
            return r1
    }

    public final Vi.C2615l b(p484xj.l r5) {
            r4 = this;
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.l.g(r5, r4)
            boolean r0 = r5 instanceof Ri.V
            if (r0 != 0) goto Lb
            goto Le9
        Lb:
            boolean r0 = r5 instanceof Ei.g0
            if (r0 == 0) goto Leb
            Ei.g0 r5 = (Ei.g0) r5
            java.util.List r5 = r5.getUpperBounds()
            java.lang.String r0 = "getUpperBounds(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            r0 = r5
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L2c
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L2c
            goto Le9
        L2c:
            java.util.Iterator r2 = r0.iterator()
        L30:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto Le9
            java.lang.Object r3 = r2.next()
            xj.f r3 = (p484xj.f) r3
            boolean r3 = vj.b.a.A(r3)
            if (r3 != 0) goto L30
            if (r1 == 0) goto L4e
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L4e
            goto L66
        L4e:
            java.util.Iterator r2 = r0.iterator()
        L52:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L66
            java.lang.Object r3 = r2.next()
            xj.f r3 = (p484xj.f) r3
            Vi.k r3 = c(r3)
            if (r3 == 0) goto L52
            r1 = r5
            goto Lb2
        L66:
            if (r1 == 0) goto L73
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L73
            goto Le9
        L73:
            java.util.Iterator r1 = r0.iterator()
        L77:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Le9
            java.lang.Object r2 = r1.next()
            xj.f r2 = (p484xj.f) r2
            kotlin.jvm.internal.l.g(r2, r4)
            uj.z r2 = (p426uj.AbstractC6333z) r2
            uj.z r2 = P0.o.j(r2)
            if (r2 == 0) goto L77
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L97:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Lb2
            java.lang.Object r2 = r0.next()
            xj.f r2 = (p484xj.f) r2
            kotlin.jvm.internal.l.g(r2, r4)
            uj.z r2 = (p426uj.AbstractC6333z) r2
            uj.z r2 = P0.o.j(r2)
            if (r2 == 0) goto L97
            r1.add(r2)
            goto L97
        Lb2:
            r4 = r1
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            boolean r0 = r4 instanceof java.util.Collection
            if (r0 == 0) goto Lc3
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lc3
            goto Ldc
        Lc3:
            java.util.Iterator r4 = r4.iterator()
        Lc7:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Ldc
            java.lang.Object r0 = r4.next()
            xj.f r0 = (p484xj.f) r0
            boolean r0 = vj.b.a.G(r0)
            if (r0 != 0) goto Lc7
            Vi.k r4 = Vi.EnumC2614k.NOT_NULL
            goto Lde
        Ldc:
            Vi.k r4 = Vi.EnumC2614k.NULLABLE
        Lde:
            Vi.l r0 = new Vi.l
            if (r1 == r5) goto Le4
            r5 = 1
            goto Le5
        Le4:
            r5 = 0
        Le5:
            r0.<init>(r4, r5)
            return r0
        Le9:
            r4 = 0
            return r4
        Leb:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "ClassicTypeSystemContext couldn't handle: "
            r4.<init>(r0)
            r4.append(r5)
            java.lang.String r0 = ", "
            r4.append(r0)
            java.lang.Class r5 = r5.getClass()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.String r4 = J3.C1330c.c(r0, r5, r4)
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }

    public final java.util.ArrayList d(p484xj.f r5) {
            r4 = this;
            Vi.d$a r0 = new Vi.d$a
            r1 = r4
            Vi.a0 r1 = (Vi.a0) r1
            Qi.i r2 = r1.f24293c
            java.lang.Object r2 = r2.f15909c
            java.lang.Object r2 = r2.getValue()
            Ni.x r2 = (Ni.x) r2
            Ni.c r1 = r1.e()
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.l.g(r5, r3)
            r3 = r5
            uj.z r3 = (p426uj.AbstractC6333z) r3
            Fi.g r3 = r3.getAnnotations()
            Ni.x r1 = r1.b(r2, r3)
            r2 = 0
            r0.<init>(r5, r1, r2)
            Vi.c r5 = new Vi.c
            r1 = 0
            r5.<init>(r4, r1)
            java.util.ArrayList r4 = new java.util.ArrayList
            r1 = 1
            r4.<init>(r1)
            a(r0, r4, r5)
            return r4
    }
}
