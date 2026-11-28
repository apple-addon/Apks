package Hi;

import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y extends p288nj.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ei.D f6465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p087dj.c f6466c;

    public Y(Ei.D moduleDescriptor, p087dj.c fqName) {
        kotlin.jvm.internal.l.g(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.l.g(fqName, "fqName");
        this.f6465b = moduleDescriptor;
        this.f6466c = fqName;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
    
        if (r6.f66116a.contains(nj.c.b.f66099a) != false) goto L9;
     */
    @Override // p288nj.m, p288nj.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Collection<Ei.InterfaceC1078k> d(p288nj.d r6, p308oi.l<? super p087dj.f, java.lang.Boolean> r7) {
        /*
            r5 = this;
            java.lang.String r0 = "kindFilter"
            kotlin.jvm.internal.l.g(r6, r0)
            int r0 = p288nj.d.f66105h
            boolean r0 = r6.a(r0)
            bi.x r1 = p042bi.x.f36258a
            if (r0 != 0) goto L10
            goto L24
        L10:
            dj.c r0 = r5.f6466c
            dj.d r2 = r0.f56897a
            boolean r2 = r2.c()
            if (r2 == 0) goto L25
            nj.c$b r2 = nj.c.b.f66099a
            java.util.List<nj.c> r6 = r6.f66116a
            boolean r6 = r6.contains(r2)
            if (r6 == 0) goto L25
        L24:
            return r1
        L25:
            Ei.D r5 = r5.f6465b
            java.util.Collection r6 = r5.s(r0, r7)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r6.size()
            r1.<init>(r2)
            java.util.Iterator r6 = r6.iterator()
        L38:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L70
            java.lang.Object r2 = r6.next()
            dj.c r2 = (p087dj.c) r2
            dj.d r2 = r2.f56897a
            dj.f r2 = r2.f()
            java.lang.Object r3 = r7.invoke(r2)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L38
            boolean r3 = r2.f56906b
            r4 = 0
            if (r3 == 0) goto L5c
            goto L6c
        L5c:
            dj.c r2 = r0.a(r2)
            Ei.P r2 = r5.o0(r2)
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L6b
            goto L6c
        L6b:
            r4 = r2
        L6c:
            B3.h.e(r1, r4)
            goto L38
        L70:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Hi.Y.d(nj.d, oi.l):java.util.Collection");
    }

    @Override // p288nj.m, p288nj.l
    public final Set<p087dj.f> e() {
        return p042bi.z.f36260a;
    }

    public final String toString() {
        return "subpackages of " + this.f6466c + " from " + this.f6465b;
    }
}
