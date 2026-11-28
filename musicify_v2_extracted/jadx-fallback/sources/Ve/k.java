package Ve;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k<TResult> {
    public k() {
            r0 = this;
            r0.<init>()
            return
    }

    public void a(java.util.concurrent.Executor r1, Ve.InterfaceC2601d r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "addOnCanceledListener is not implemented"
            r0.<init>(r1)
            throw r0
    }

    public void b(Ve.InterfaceC2602e r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "addOnCompleteListener is not implemented"
            r0.<init>(r1)
            throw r0
    }

    public void c(java.util.concurrent.Executor r1, Ve.InterfaceC2602e r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "addOnCompleteListener is not implemented"
            r0.<init>(r1)
            throw r0
    }

    public abstract Ve.F d(Ve.InterfaceC2603f r1);

    public abstract Ve.F e(java.util.concurrent.Executor r1, Ve.InterfaceC2603f r2);

    public abstract Ve.F f(Ve.g r1);

    public abstract Ve.F g(java.util.concurrent.Executor r1, Ve.g r2);

    public <TContinuationResult> Ve.k<TContinuationResult> h(java.util.concurrent.Executor r1, Ve.InterfaceC2599b<TResult, TContinuationResult> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "continueWith is not implemented"
            r0.<init>(r1)
            throw r0
    }

    public <TContinuationResult> Ve.k<TContinuationResult> i(java.util.concurrent.Executor r1, Ve.InterfaceC2599b<TResult, Ve.k<TContinuationResult>> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "continueWithTask is not implemented"
            r0.<init>(r1)
            throw r0
    }

    public abstract java.lang.Exception j();

    public abstract TResult k();

    public abstract java.lang.Object l() throws java.lang.Throwable;

    public abstract boolean m();

    public abstract boolean n();

    public abstract boolean o();

    public <TContinuationResult> Ve.k<TContinuationResult> p(Ve.j<TResult, TContinuationResult> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "onSuccessTask is not implemented"
            r0.<init>(r1)
            throw r0
    }

    public <TContinuationResult> Ve.k<TContinuationResult> q(java.util.concurrent.Executor r1, Ve.j<TResult, TContinuationResult> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "onSuccessTask is not implemented"
            r0.<init>(r1)
            throw r0
    }
}
