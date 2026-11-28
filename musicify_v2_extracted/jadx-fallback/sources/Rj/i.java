package Rj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i<S, T> extends Rj.g<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Qj.InterfaceC1832g<S> f18480d;

    public i(int r1, Pj.a r2, Qj.InterfaceC1832g r3, p108ei.e r4) {
            r0 = this;
            r0.<init>(r4, r1, r2)
            r0.f18480d = r3
            return
    }

    @Override // Rj.g, Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super T> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            int r0 = r4.f18475b
            r1 = -3
            if (r0 != r1) goto L74
            ei.e r0 = r6.getContext()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            Nj.x r2 = new Nj.x
            r3 = 0
            r2.<init>(r3)
            ei.e r3 = r4.f18474a
            java.lang.Object r1 = r3.fold(r1, r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L24
            ei.e r1 = r0.plus(r3)
            goto L29
        L24:
            r1 = 0
            ei.e r1 = Nj.A.a(r0, r3, r1)
        L29:
            boolean r2 = kotlin.jvm.internal.l.c(r1, r0)
            if (r2 == 0) goto L3b
            java.lang.Object r4 = r4.k(r5, r6)
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            if (r4 != r5) goto L38
            return r4
        L38:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L3b:
            ei.d$a r2 = ei.d.a.f57340a
            ei.e$a r3 = r1.get(r2)
            ei.e$a r0 = r0.get(r2)
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto L74
            ei.e r0 = r6.getContext()
            boolean r2 = r5 instanceof Rj.y
            if (r2 != 0) goto L5e
            boolean r2 = r5 instanceof Rj.t
            if (r2 == 0) goto L58
            goto L5e
        L58:
            Rj.B r2 = new Rj.B
            r2.<init>(r5, r0)
            r5 = r2
        L5e:
            Rj.h r0 = new Rj.h
            r2 = 0
            r0.<init>(r4, r2)
            java.lang.Object r4 = Uj.C.b(r1)
            java.lang.Object r4 = E5.c.d(r1, r5, r4, r0, r6)
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            if (r4 != r5) goto L71
            return r4
        L71:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L74:
            java.lang.Object r4 = super.collect(r5, r6)
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            if (r4 != r5) goto L7d
            return r4
        L7d:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    @Override // Rj.g
    public final java.lang.Object f(Pj.t<? super T> r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r1 = this;
            Rj.y r0 = new Rj.y
            r0.<init>(r2)
            java.lang.Object r1 = r1.k(r0, r3)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto Le
            return r1
        Le:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public abstract java.lang.Object k(Qj.InterfaceC1833h<? super T> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2);

    @Override // Rj.g
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            Qj.g<S> r1 = r2.f18480d
            r0.append(r1)
            java.lang.String r1 = " -> "
            r0.append(r1)
            java.lang.String r2 = super.toString()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
