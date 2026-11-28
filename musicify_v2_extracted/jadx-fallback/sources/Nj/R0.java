package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class R0<U, T extends U> extends Uj.u<T> implements java.lang.Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f13582e;

    public R0(long r2, kotlin.coroutines.Continuation<? super U> r4) {
            r1 = this;
            ei.e r0 = r4.getContext()
            r1.<init>(r4, r0)
            r1.f13582e = r2
            return
    }

    @Override // Nj.C1733x0
    public final java.lang.String o0() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.o0()
            r0.append(r1)
            java.lang.String r1 = "(timeMillis="
            r0.append(r1)
            long r1 = r3.f13582e
            r0.append(r1)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            ei.e r0 = r4.f13599c
            Nj.P r0 = Nj.S.d(r0)
            boolean r1 = r0 instanceof Nj.T
            if (r1 == 0) goto Ld
            Nj.T r0 = (Nj.T) r0
            goto Le
        Ld:
            r0 = 0
        Le:
            long r1 = r4.f13582e
            if (r0 == 0) goto L1f
            int r3 = Hj.a.f6551d
            Hj.c r3 = Hj.c.MILLISECONDS
            Gj.C1149a.v(r1, r3)
            java.lang.String r0 = r0.j()
            if (r0 != 0) goto L32
        L1f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "Timed out waiting for "
            r0.<init>(r3)
            r0.append(r1)
            java.lang.String r1 = " ms"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L32:
            Nj.Q0 r1 = new Nj.Q0
            r1.<init>(r0, r4)
            r4.P(r1)
            return
    }
}
