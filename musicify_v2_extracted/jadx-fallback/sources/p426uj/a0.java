package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a0 extends p426uj.g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final uj.a0.a f77035b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final p426uj.g0 a(p426uj.Y r4, java.util.List<? extends p426uj.d0> r5) {
                r3 = this;
                java.lang.String r3 = "typeConstructor"
                kotlin.jvm.internal.l.g(r4, r3)
                java.lang.String r3 = "arguments"
                kotlin.jvm.internal.l.g(r5, r3)
                java.util.List r3 = r4.getParameters()
                java.lang.String r0 = "getParameters(...)"
                kotlin.jvm.internal.l.f(r3, r0)
                java.lang.Object r1 = p042bi.v.m0(r3)
                Ei.g0 r1 = (Ei.g0) r1
                if (r1 == 0) goto L5e
                boolean r1 = r1.Q()
                r2 = 1
                if (r1 != r2) goto L5e
                java.util.List r3 = r4.getParameters()
                kotlin.jvm.internal.l.f(r3, r0)
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                java.util.ArrayList r4 = new java.util.ArrayList
                r0 = 10
                int r0 = p042bi.p.A(r3, r0)
                r4.<init>(r0)
                java.util.Iterator r3 = r3.iterator()
            L3a:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L4e
                java.lang.Object r0 = r3.next()
                Ei.g0 r0 = (Ei.g0) r0
                uj.Y r0 = r0.i()
                r4.add(r0)
                goto L3a
            L4e:
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                java.util.ArrayList r3 = p042bi.v.U0(r4, r5)
                java.util.Map r3 = p042bi.H.y(r3)
                uj.Z r4 = new uj.Z
                r4.<init>(r3)
                return r4
            L5e:
                uj.w r4 = new uj.w
                java.util.Collection r3 = (java.util.Collection) r3
                r0 = 0
                Ei.g0[] r1 = new Ei.g0[r0]
                java.lang.Object[] r3 = r3.toArray(r1)
                Ei.g0[] r3 = (Ei.g0[]) r3
                java.util.Collection r5 = (java.util.Collection) r5
                uj.d0[] r1 = new p426uj.d0[r0]
                java.lang.Object[] r5 = r5.toArray(r1)
                uj.d0[] r5 = (p426uj.d0[]) r5
                r4.<init>(r3, r5, r0)
                return r4
        }
    }

    static {
            uj.a0$a r0 = new uj.a0$a
            r0.<init>()
            p426uj.a0.f77035b = r0
            return
    }

    public a0() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p426uj.g0
    public final p426uj.d0 d(p426uj.AbstractC6333z r1) {
            r0 = this;
            uj.Y r1 = r1.n0()
            uj.d0 r0 = r0.g(r1)
            return r0
    }

    public abstract p426uj.d0 g(p426uj.Y r1);
}
