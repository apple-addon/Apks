package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Hi.N f6403a;

    public M(Hi.N r1) {
            r0 = this;
            r0.<init>()
            r0.f6403a = r1
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            Hi.N r3 = r3.f6403a
            Hi.K r0 = r3.f6408g
            if (r0 == 0) goto L62
            java.lang.Object r0 = r0.f6400b
            java.util.List r0 = (java.util.List) r0
            r3.L0()
            r0.contains(r3)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r1 = r0.iterator()
        L16:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L26
            java.lang.Object r2 = r1.next()
            Hi.N r2 = (Hi.N) r2
            r2.getClass()
            goto L16
        L26:
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L35:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L4a
            java.lang.Object r2 = r0.next()
            Hi.N r2 = (Hi.N) r2
            Ei.J r2 = r2.f6409h
            kotlin.jvm.internal.l.d(r2)
            r1.add(r2)
            goto L35
        L4a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "CompositeProvider@ModuleDescriptor for "
            r0.<init>(r2)
            dj.f r3 = r3.getName()
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            Hi.r r0 = new Hi.r
            r0.<init>(r1, r3)
            return r0
        L62:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Dependencies of module "
            r0.<init>(r1)
            dj.f r3 = r3.getName()
            java.lang.String r3 = r3.f56905a
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.l.f(r3, r1)
            r0.append(r3)
            java.lang.String r3 = " were not set before querying module content"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>(r3)
            throw r0
    }
}
