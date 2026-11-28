package Di;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Di.f f2919a = null;

    static {
            Di.f r0 = new Di.f
            r0.<init>()
            Di.f.f2919a = r0
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            Ei.D r3 = (Ei.D) r3
            Di.g$a r2 = Di.g.f2920d
            java.lang.String r2 = "module"
            kotlin.jvm.internal.l.g(r3, r2)
            dj.c r2 = Di.g.f2922f
            Ei.P r2 = r3.o0(r2)
            java.util.List r2 = r2.f0()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L1e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L30
            java.lang.Object r0 = r2.next()
            boolean r1 = r0 instanceof Bi.c
            if (r1 == 0) goto L1e
            r3.add(r0)
            goto L1e
        L30:
            java.lang.Object r2 = p042bi.v.b0(r3)
            Bi.c r2 = (Bi.c) r2
            return r2
    }
}
