package p348qj;

/* JADX INFO: renamed from: qj.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6238a<A> implements p348qj.InterfaceC6244g<A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p369rj.a f74420a;

    /* JADX INFO: renamed from: qj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C0816a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f74421a = null;

        static {
                qj.c[] r0 = p348qj.EnumC6240c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                qj.c r1 = p348qj.EnumC6240c.PROPERTY     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                qj.c r1 = p348qj.EnumC6240c.PROPERTY_GETTER     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                qj.c r1 = p348qj.EnumC6240c.PROPERTY_SETTER     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                p348qj.AbstractC6238a.C0816a.f74421a = r0
                return
        }
    }

    public AbstractC6238a(p369rj.a r2) {
            r1 = this;
            java.lang.String r0 = "protocol"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f74420a = r2
            return
    }

    @Override // p348qj.InterfaceC6244g
    public final java.util.ArrayList a(qj.H.a r6) {
            r5 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r6, r0)
            rj.a r0 = r5.f74420a
            ej.h$f<Yi.b, java.util.List<Yi.a>> r0 = r0.f68617c
            Yi.b r1 = r6.f74395d
            java.lang.Object r0 = r1.f(r0)
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L15
            bi.x r0 = p042bi.x.f36258a
        L15:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L26:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r0.next()
            Yi.a r2 = (Yi.a) r2
            r3 = r5
            qj.e r3 = (p348qj.C6242e) r3
            aj.c r4 = r6.f74392a
            Fi.c r2 = r3.l(r2, r4)
            r1.add(r2)
            goto L26
        L3f:
            return r1
    }

    @Override // p348qj.InterfaceC6244g
    public final java.util.List<A> b(p348qj.H r5, Yi.m r6) {
            r4 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r6, r0)
            rj.a r6 = r4.f74420a
            r6.getClass()
            bi.x r6 = p042bi.x.f36258a
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r6, r1)
            r0.<init>(r1)
            java.util.Iterator r6 = r6.iterator()
        L1d:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L36
            java.lang.Object r1 = r6.next()
            Yi.a r1 = (Yi.a) r1
            r2 = r4
            qj.e r2 = (p348qj.C6242e) r2
            aj.c r3 = r5.f74392a
            Fi.c r1 = r2.l(r1, r3)
            r0.add(r1)
            goto L1d
        L36:
            return r0
    }

    @Override // p348qj.InterfaceC6244g
    public final java.util.List<A> c(p348qj.H r5, Yi.m r6) {
            r4 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r6, r0)
            rj.a r6 = r4.f74420a
            r6.getClass()
            bi.x r6 = p042bi.x.f36258a
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r6, r1)
            r0.<init>(r1)
            java.util.Iterator r6 = r6.iterator()
        L1d:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L36
            java.lang.Object r1 = r6.next()
            Yi.a r1 = (Yi.a) r1
            r2 = r4
            qj.e r2 = (p348qj.C6242e) r2
            aj.c r3 = r5.f74392a
            Fi.c r1 = r2.l(r1, r3)
            r0.add(r1)
            goto L1d
        L36:
            return r0
    }

    @Override // p348qj.InterfaceC6244g
    public final java.util.List d(p348qj.H r4, ej.h.d r5, p348qj.EnumC6240c r6) {
            r3 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r6, r0)
            boolean r0 = r5 instanceof Yi.c
            rj.a r1 = r3.f74420a
            if (r0 == 0) goto L1b
            Yi.c r5 = (Yi.c) r5
            ej.h$f<Yi.c, java.util.List<Yi.a>> r6 = r1.f68616b
            java.lang.Object r5 = r5.f(r6)
            java.util.List r5 = (java.util.List) r5
            goto L67
        L1b:
            boolean r0 = r5 instanceof Yi.h
            if (r0 == 0) goto L2a
            Yi.h r5 = (Yi.h) r5
            ej.h$f<Yi.h, java.util.List<Yi.a>> r6 = r1.f68618d
            java.lang.Object r5 = r5.f(r6)
            java.util.List r5 = (java.util.List) r5
            goto L67
        L2a:
            boolean r0 = r5 instanceof Yi.m
            if (r0 == 0) goto L96
            int[] r0 = p348qj.AbstractC6238a.C0816a.f74421a
            int r6 = r6.ordinal()
            r6 = r0[r6]
            r0 = 1
            if (r6 == r0) goto L5d
            r0 = 2
            if (r6 == r0) goto L52
            r0 = 3
            if (r6 != r0) goto L4a
            Yi.m r5 = (Yi.m) r5
            ej.h$f<Yi.m, java.util.List<Yi.a>> r6 = r1.f68621g
            java.lang.Object r5 = r5.f(r6)
            java.util.List r5 = (java.util.List) r5
            goto L67
        L4a:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Unsupported callable kind with property proto"
            r3.<init>(r4)
            throw r3
        L52:
            Yi.m r5 = (Yi.m) r5
            ej.h$f<Yi.m, java.util.List<Yi.a>> r6 = r1.f68620f
            java.lang.Object r5 = r5.f(r6)
            java.util.List r5 = (java.util.List) r5
            goto L67
        L5d:
            Yi.m r5 = (Yi.m) r5
            ej.h$f<Yi.m, java.util.List<Yi.a>> r6 = r1.f68619e
            java.lang.Object r5 = r5.f(r6)
            java.util.List r5 = (java.util.List) r5
        L67:
            if (r5 != 0) goto L6b
            bi.x r5 = p042bi.x.f36258a
        L6b:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r6 = new java.util.ArrayList
            r0 = 10
            int r0 = p042bi.p.A(r5, r0)
            r6.<init>(r0)
            java.util.Iterator r5 = r5.iterator()
        L7c:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L95
            java.lang.Object r0 = r5.next()
            Yi.a r0 = (Yi.a) r0
            r1 = r3
            qj.e r1 = (p348qj.C6242e) r1
            aj.c r2 = r4.f74392a
            Fi.c r0 = r1.l(r0, r2)
            r6.add(r0)
            goto L7c
        L95:
            return r6
        L96:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "Unknown message: "
            r4.<init>(r6)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    @Override // p348qj.InterfaceC6244g
    public final java.util.ArrayList f(Yi.p r4, p021aj.c r5) {
            r3 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.l.g(r5, r0)
            rj.a r0 = r3.f74420a
            ej.h$f<Yi.p, java.util.List<Yi.a>> r0 = r0.f68625k
            java.lang.Object r4 = r4.f(r0)
            java.util.List r4 = (java.util.List) r4
            if (r4 != 0) goto L18
            bi.x r4 = p042bi.x.f36258a
        L18:
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r4, r1)
            r0.<init>(r1)
            java.util.Iterator r4 = r4.iterator()
        L29:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L40
            java.lang.Object r1 = r4.next()
            Yi.a r1 = (Yi.a) r1
            r2 = r3
            qj.e r2 = (p348qj.C6242e) r2
            Fi.c r1 = r2.l(r1, r5)
            r0.add(r1)
            goto L29
        L40:
            return r0
    }

    @Override // p348qj.InterfaceC6244g
    public final java.util.List h(p348qj.H r4, ej.h.d r5, p348qj.EnumC6240c r6) {
            r3 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r6, r0)
            boolean r0 = r5 instanceof Yi.h
            rj.a r1 = r3.f74420a
            if (r0 == 0) goto L14
            r1.getClass()
            goto L45
        L14:
            boolean r0 = r5 instanceof Yi.m
            if (r0 == 0) goto L72
            int[] r5 = p348qj.AbstractC6238a.C0816a.f74421a
            int r0 = r6.ordinal()
            r5 = r5[r0]
            r0 = 1
            if (r5 == r0) goto L42
            r0 = 2
            if (r5 == r0) goto L42
            r0 = 3
            if (r5 != r0) goto L2a
            goto L42
        L2a:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Unsupported callable kind with property proto for receiver annotations: "
            r4.<init>(r5)
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L42:
            r1.getClass()
        L45:
            bi.x r5 = p042bi.x.f36258a
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r6 = new java.util.ArrayList
            r0 = 10
            int r0 = p042bi.p.A(r5, r0)
            r6.<init>(r0)
            java.util.Iterator r5 = r5.iterator()
        L58:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r0 = r5.next()
            Yi.a r0 = (Yi.a) r0
            r1 = r3
            qj.e r1 = (p348qj.C6242e) r1
            aj.c r2 = r4.f74392a
            Fi.c r0 = r1.l(r0, r2)
            r6.add(r0)
            goto L58
        L71:
            return r6
        L72:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "Unknown message: "
            r4.<init>(r6)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    @Override // p348qj.InterfaceC6244g
    public final java.util.List<A> i(p348qj.H r5, Yi.f r6) {
            r4 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r5, r0)
            rj.a r0 = r4.f74420a
            ej.h$f<Yi.f, java.util.List<Yi.a>> r0 = r0.f68622h
            java.lang.Object r6 = r6.f(r0)
            java.util.List r6 = (java.util.List) r6
            if (r6 != 0) goto L13
            bi.x r6 = p042bi.x.f36258a
        L13:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r6, r1)
            r0.<init>(r1)
            java.util.Iterator r6 = r6.iterator()
        L24:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L3d
            java.lang.Object r1 = r6.next()
            Yi.a r1 = (Yi.a) r1
            r2 = r4
            qj.e r2 = (p348qj.C6242e) r2
            aj.c r3 = r5.f74392a
            Fi.c r1 = r2.l(r1, r3)
            r0.add(r1)
            goto L24
        L3d:
            return r0
    }

    @Override // p348qj.InterfaceC6244g
    public final java.util.List j(p348qj.H r2, ej.h.d r3, p348qj.EnumC6240c r4, int r5, Yi.t r6) {
            r1 = this;
            java.lang.String r5 = "callableProto"
            kotlin.jvm.internal.l.g(r3, r5)
            java.lang.String r3 = "kind"
            kotlin.jvm.internal.l.g(r4, r3)
            rj.a r3 = r1.f74420a
            ej.h$f<Yi.t, java.util.List<Yi.a>> r3 = r3.f68624j
            java.lang.Object r3 = r6.f(r3)
            java.util.List r3 = (java.util.List) r3
            if (r3 != 0) goto L18
            bi.x r3 = p042bi.x.f36258a
        L18:
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 10
            int r5 = p042bi.p.A(r3, r5)
            r4.<init>(r5)
            java.util.Iterator r3 = r3.iterator()
        L29:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L42
            java.lang.Object r5 = r3.next()
            Yi.a r5 = (Yi.a) r5
            r6 = r1
            qj.e r6 = (p348qj.C6242e) r6
            aj.c r0 = r2.f74392a
            Fi.c r5 = r6.l(r5, r0)
            r4.add(r5)
            goto L29
        L42:
            return r4
    }

    @Override // p348qj.InterfaceC6244g
    public final java.util.ArrayList k(Yi.r r4, p021aj.c r5) {
            r3 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.l.g(r5, r0)
            rj.a r0 = r3.f74420a
            ej.h$f<Yi.r, java.util.List<Yi.a>> r0 = r0.l
            java.lang.Object r4 = r4.f(r0)
            java.util.List r4 = (java.util.List) r4
            if (r4 != 0) goto L18
            bi.x r4 = p042bi.x.f36258a
        L18:
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r4, r1)
            r0.<init>(r1)
            java.util.Iterator r4 = r4.iterator()
        L29:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L40
            java.lang.Object r1 = r4.next()
            Yi.a r1 = (Yi.a) r1
            r2 = r3
            qj.e r2 = (p348qj.C6242e) r2
            Fi.c r1 = r2.l(r1, r5)
            r0.add(r1)
            goto L29
        L40:
            return r0
    }
}
