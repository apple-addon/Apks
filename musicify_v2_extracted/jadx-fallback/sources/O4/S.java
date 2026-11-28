package O4;

import O4.G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class S<D extends O4.G> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public O4.C1812w.a f14694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14695b;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Target({java.lang.annotation.ElementType.TYPE, java.lang.annotation.ElementType.ANNOTATION_TYPE})
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
    public @interface b {
        java.lang.String value();
    }

    public S() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract D a();

    public final O4.U b() {
            r1 = this;
            O4.w$a r1 = r1.f14694a
            if (r1 == 0) goto L5
            return r1
        L5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "You cannot access the Navigator's state until the Navigator is attached"
            r1.<init>(r0)
            throw r1
    }

    public O4.G c(D r1, android.os.Bundle r2, O4.L r3, O4.S.a r4) {
            r0 = this;
            return r1
    }

    public void d(java.util.List<O4.C1808s> r3, O4.L r4, O4.S.a r5) {
            r2 = this;
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            bi.u r3 = p042bi.v.Q(r3)
            L0.i r0 = new L0.i
            r1 = 1
            r0.<init>(r2, r4, r5, r1)
            Fj.x r3 = Fj.t.H(r3, r0)
            Fj.q r4 = new Fj.q
            r5 = 0
            r4.<init>(r5)
            Fj.e r3 = Fj.t.C(r3, r4)
            Fj.e$a r4 = new Fj.e$a
            r4.<init>(r3)
        L1f:
            boolean r3 = r4.hasNext()
            if (r3 == 0) goto L33
            java.lang.Object r3 = r4.next()
            O4.s r3 = (O4.C1808s) r3
            O4.U r5 = r2.b()
            r5.h(r3)
            goto L1f
        L33:
            return
    }

    public void e(O4.C1812w.a r1) {
            r0 = this;
            r0.f14694a = r1
            r1 = 1
            r0.f14695b = r1
            return
    }

    public void f(O4.C1808s r6) {
            r5 = this;
            O4.G r0 = r6.f14721b
            r1 = 0
            if (r0 == 0) goto L6
            goto L7
        L6:
            r0 = r1
        L7:
            if (r0 != 0) goto La
            return
        La:
            O4.M r2 = new O4.M
            r2.<init>()
            r3 = 1
            r2.f14668b = r3
            kotlin.Unit r3 = kotlin.Unit.f62964a
            boolean r3 = r2.f14668b
            O4.L$a r4 = r2.f14667a
            r4.f14658a = r3
            boolean r3 = r2.f14669c
            r4.f14659b = r3
            int r3 = r2.f14670d
            boolean r2 = r2.f14671e
            r4.f14660c = r3
            r3 = 0
            r4.f14661d = r3
            r4.f14662e = r2
            O4.L r2 = r4.a()
            r5.c(r0, r1, r2, r1)
            O4.U r5 = r5.b()
            r5.c(r6)
            return
    }

    public void g(android.os.Bundle r1) {
            r0 = this;
            return
    }

    public android.os.Bundle h() {
            r0 = this;
            r0 = 0
            return r0
    }

    public void i(O4.C1808s r4, boolean r5) {
            r3 = this;
            O4.U r0 = r3.b()
            Qj.l0 r0 = r0.f14702e
            Qj.j0 r0 = r0.f16135a
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            boolean r1 = r0.contains(r4)
            if (r1 == 0) goto L3a
            int r1 = r0.size()
            java.util.ListIterator r1 = r0.listIterator(r1)
            r0 = 0
        L1d:
            boolean r2 = r3.j()
            if (r2 != 0) goto L24
            goto L30
        L24:
            java.lang.Object r0 = r1.previous()
            O4.s r0 = (O4.C1808s) r0
            boolean r2 = kotlin.jvm.internal.l.c(r0, r4)
            if (r2 == 0) goto L1d
        L30:
            if (r0 == 0) goto L39
            O4.U r3 = r3.b()
            r3.e(r0, r5)
        L39:
            return
        L3a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "popBackStack was called with "
            r3.<init>(r5)
            r3.append(r4)
            java.lang.String r4 = " which does not exist in back stack "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public boolean j() {
            r0 = this;
            r0 = 1
            return r0
    }
}
