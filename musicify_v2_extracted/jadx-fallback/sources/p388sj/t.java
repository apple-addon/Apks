package p388sj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends p388sj.q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ei.I f75777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f75778h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p087dj.c f75779i;

    public t(Ei.I r9, Yi.k r10, p021aj.c r11, p021aj.a r12, Wi.p r13, p348qj.C6249l r14, java.lang.String r15, p308oi.a r16) {
            r8 = this;
            r7 = r15
            java.lang.String r0 = "packageDescriptor"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "metadataVersion"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "components"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "debugName"
            kotlin.jvm.internal.l.g(r15, r0)
            aj.g r3 = new aj.g
            Yi.s r0 = r10.f27200g
            java.lang.String r4 = "getTypeTable(...)"
            kotlin.jvm.internal.l.f(r0, r4)
            r3.<init>(r0)
            aj.h r0 = p021aj.h.f29181b
            Yi.v r0 = r10.f27201h
            java.lang.String r4 = "getVersionRequirementTable(...)"
            kotlin.jvm.internal.l.f(r0, r4)
            aj.h r4 = aj.h.a.a(r0)
            r1 = r9
            r2 = r11
            r5 = r12
            r6 = r13
            r0 = r14
            qj.n r0 = r0.a(r1, r2, r3, r4, r5, r6)
            java.util.List<Yi.h> r2 = r10.f27197d
            java.lang.String r1 = "getFunctionList(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            java.util.List<Yi.m> r3 = r10.f27198e
            java.lang.String r1 = "getPropertyList(...)"
            kotlin.jvm.internal.l.f(r3, r1)
            java.util.List<Yi.q> r4 = r10.f27199f
            java.lang.String r1 = "getTypeAliasList(...)"
            kotlin.jvm.internal.l.f(r4, r1)
            r5 = r16
            r1 = r0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r8.f75777g = r9
            r8.f75778h = r7
            dj.c r1 = r9.c()
            r8.f75779i = r1
            return
    }

    @Override // p288nj.m, p288nj.o
    public final java.util.Collection d(p288nj.d r4, p308oi.l r5) {
            r3 = this;
            java.lang.String r0 = "kindFilter"
            kotlin.jvm.internal.l.g(r4, r0)
            Mi.c r0 = Mi.c.WHEN_GET_ALL_DESCRIPTORS
            java.util.Collection r4 = r3.i(r4, r5, r0)
            qj.n r5 = r3.f75756b
            qj.l r5 = r5.f74461a
            java.lang.Iterable<Gi.b> r5 = r5.f74451k
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r5 = r5.iterator()
        L1a:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L32
            java.lang.Object r1 = r5.next()
            Gi.b r1 = (Gi.b) r1
            dj.c r2 = r3.f75779i
            java.util.Collection r1 = r1.b(r2)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            p042bi.s.D(r1, r0)
            goto L1a
        L32:
            java.util.ArrayList r3 = p042bi.v.u0(r0, r4)
            return r3
    }

    @Override // p388sj.q, p288nj.m, p288nj.o
    public final Ei.InterfaceC1075h g(p087dj.f r3, Mi.a r4) {
            r2 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r4, r0)
            qj.n r0 = r2.f75756b
            qj.l r0 = r0.f74461a
            Mi.b r0 = r0.f74449i
            Ei.I r1 = r2.f75777g
            E1.C1059s.f(r0, r4, r1, r3)
            Ei.h r2 = super.g(r3, r4)
            return r2
    }

    @Override // p388sj.q
    public final void h(java.util.ArrayList r1, p308oi.l r2) {
            r0 = this;
            return
    }

    @Override // p388sj.q
    public final p087dj.b l(p087dj.f r2) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            dj.b r0 = new dj.b
            dj.c r1 = r1.f75779i
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p388sj.q
    public final java.util.Set<p087dj.f> n() {
            r0 = this;
            bi.z r0 = p042bi.z.f36260a
            return r0
    }

    @Override // p388sj.q
    public final java.util.Set<p087dj.f> o() {
            r0 = this;
            bi.z r0 = p042bi.z.f36260a
            return r0
    }

    @Override // p388sj.q
    public final java.util.Set<p087dj.f> p() {
            r0 = this;
            bi.z r0 = p042bi.z.f36260a
            return r0
    }

    @Override // p388sj.q
    public final boolean q(p087dj.f r4) {
            r3 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = super.q(r4)
            if (r0 != 0) goto L3a
            qj.n r0 = r3.f75756b
            qj.l r0 = r0.f74461a
            java.lang.Iterable<Gi.b> r0 = r0.f74451k
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L1f
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L1f
            goto L38
        L1f:
            java.util.Iterator r0 = r0.iterator()
        L23:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L38
            java.lang.Object r1 = r0.next()
            Gi.b r1 = (Gi.b) r1
            dj.c r2 = r3.f75779i
            boolean r1 = r1.a(r2, r4)
            if (r1 == 0) goto L23
            goto L3a
        L38:
            r3 = 0
            return r3
        L3a:
            r3 = 1
            return r3
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f75778h
            return r0
    }
}
