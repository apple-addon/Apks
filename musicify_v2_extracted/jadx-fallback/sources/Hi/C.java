package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f6334b;

    public /* synthetic */ C(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6333a = r2
            r0.f6334b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            int r0 = r7.f6333a
            switch(r0) {
                case 0: goto Laf;
                default: goto L5;
            }
        L5:
            nj.d r0 = p288nj.d.f66109m
            nj.l$a r1 = p288nj.l.f66132a
            r1.getClass()
            nj.k r1 = p288nj.k.f66131a
            java.lang.Object r7 = r7.f6334b
            Ri.L r7 = (Ri.L) r7
            r7.getClass()
            java.lang.String r2 = "kindFilter"
            kotlin.jvm.internal.l.g(r0, r2)
            Mi.c r2 = Mi.c.WHEN_GET_ALL_DESCRIPTORS
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            int r4 = p288nj.d.l
            boolean r4 = r0.a(r4)
            if (r4 == 0) goto L48
            java.util.Set r4 = r7.h(r0, r1)
            java.util.Iterator r4 = r4.iterator()
        L31:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L48
            java.lang.Object r5 = r4.next()
            dj.f r5 = (p087dj.f) r5
            r1.invoke(r5)
            Ei.h r5 = r7.g(r5, r2)
            B3.h.e(r3, r5)
            goto L31
        L48:
            int r4 = p288nj.d.f66106i
            boolean r4 = r0.a(r4)
            java.util.List<nj.c> r5 = r0.f66116a
            if (r4 == 0) goto L79
            nj.c$a r4 = nj.c.a.f66097a
            boolean r4 = r5.contains(r4)
            if (r4 != 0) goto L79
            java.util.Set r4 = r7.i(r0, r1)
            java.util.Iterator r4 = r4.iterator()
        L62:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L79
            java.lang.Object r6 = r4.next()
            dj.f r6 = (p087dj.f) r6
            r1.invoke(r6)
            java.util.Collection r6 = r7.f(r6, r2)
            r3.addAll(r6)
            goto L62
        L79:
            int r4 = p288nj.d.f66107j
            boolean r4 = r0.a(r4)
            if (r4 == 0) goto La8
            nj.c$a r4 = nj.c.a.f66097a
            boolean r4 = r5.contains(r4)
            if (r4 != 0) goto La8
            java.util.Set r0 = r7.o(r0)
            java.util.Iterator r0 = r0.iterator()
        L91:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto La8
            java.lang.Object r4 = r0.next()
            dj.f r4 = (p087dj.f) r4
            r1.invoke(r4)
            java.util.Collection r4 = r7.b(r4, r2)
            r3.addAll(r4)
            goto L91
        La8:
            java.util.List r7 = p042bi.v.M0(r3)
            java.util.Collection r7 = (java.util.Collection) r7
            return r7
        Laf:
            java.lang.Object r7 = r7.f6334b
            java.util.List r7 = (java.util.List) r7
            return r7
    }
}
