package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H {
    public static final Uj.C2505d a(p108ei.e r2) {
            Uj.d r0 = new Uj.d
            Nj.r0$a r1 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r1 = r2.get(r1)
            if (r1 == 0) goto Lb
            goto L13
        Lb:
            Nj.t0 r1 = Nj.C1727u0.c()
            ei.e r2 = r2.plus(r1)
        L13:
            r0.<init>(r2)
            return r0
    }

    public static final Uj.C2505d b() {
            Uj.d r0 = new Uj.d
            Nj.L0 r1 = Gj.p.c()
            Xj.c r2 = Nj.Y.f13596a
            Oj.e r2 = Uj.q.f22955a
            ei.e r1 = ei.e.a.C0675a.c(r1, r2)
            r0.<init>(r1)
            return r0
    }

    public static final void c(Nj.G r0, java.lang.String r1, java.lang.Throwable r2) {
            java.util.concurrent.CancellationException r1 = L0.a.c(r1, r2)
            d(r0, r1)
            return
    }

    public static final void d(Nj.G r2, java.util.concurrent.CancellationException r3) {
            ei.e r0 = r2.getCoroutineContext()
            Nj.r0$a r1 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r0 = r0.get(r1)
            Nj.r0 r0 = (Nj.InterfaceC1721r0) r0
            if (r0 == 0) goto L12
            r0.a(r3)
            return
        L12:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Scope cannot be cancelled because it does not have a job: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    public static final <R> java.lang.Object e(p308oi.p<? super Nj.G, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super R> r3) {
            Uj.u r0 = new Uj.u
            ei.e r1 = r3.getContext()
            r0.<init>(r3, r1)
            r3 = 1
            java.lang.Object r2 = H1.a.l(r0, r3, r0, r2)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            return r2
    }

    public static final void f(Nj.G r0) {
            ei.e r0 = r0.getCoroutineContext()
            Nj.C1727u0.i(r0)
            return
    }

    public static final boolean g(Nj.G r1) {
            ei.e r1 = r1.getCoroutineContext()
            Nj.r0$a r0 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r1 = r1.get(r0)
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
            if (r1 == 0) goto L13
            boolean r1 = r1.isActive()
            return r1
        L13:
            r1 = 1
            return r1
    }
}
