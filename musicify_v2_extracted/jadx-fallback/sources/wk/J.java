package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final wk.J.a f82393d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f82394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f82395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f82396c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends wk.J {
        @Override // wk.J
        public final wk.J d(long r1) {
                r0 = this;
                return r0
        }

        @Override // wk.J
        public final void f() {
                r0 = this;
                return
        }

        @Override // wk.J
        public final wk.J g(long r1) {
                r0 = this;
                java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS
                java.lang.String r2 = "unit"
                kotlin.jvm.internal.l.g(r1, r2)
                return r0
        }
    }

    static {
            wk.J$a r0 = new wk.J$a
            r0.<init>()
            wk.J.f82393d = r0
            return
    }

    public J() {
            r0 = this;
            r0.<init>()
            return
    }

    public wk.J a() {
            r1 = this;
            r0 = 0
            r1.f82394a = r0
            return r1
    }

    public wk.J b() {
            r2 = this;
            r0 = 0
            r2.f82396c = r0
            return r2
    }

    public long c() {
            r2 = this;
            boolean r0 = r2.f82394a
            if (r0 == 0) goto L7
            long r0 = r2.f82395b
            return r0
        L7:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "No deadline"
            r2.<init>(r0)
            throw r2
    }

    public wk.J d(long r2) {
            r1 = this;
            r0 = 1
            r1.f82394a = r0
            r1.f82395b = r2
            return r1
    }

    public boolean e() {
            r0 = this;
            boolean r0 = r0.f82394a
            return r0
    }

    public void f() throws java.io.IOException {
            r4 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r0 = r0.isInterrupted()
            if (r0 != 0) goto L25
            boolean r0 = r4.f82394a
            if (r0 == 0) goto L24
            long r0 = r4.f82395b
            long r2 = java.lang.System.nanoTime()
            long r0 = r0 - r2
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L1c
            goto L24
        L1c:
            java.io.InterruptedIOException r4 = new java.io.InterruptedIOException
            java.lang.String r0 = "deadline reached"
            r4.<init>(r0)
            throw r4
        L24:
            return
        L25:
            java.io.InterruptedIOException r4 = new java.io.InterruptedIOException
            java.lang.String r0 = "interrupted"
            r4.<init>(r0)
            throw r4
    }

    public wk.J g(long r4) {
            r3 = this;
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.lang.String r1 = "unit"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = 0
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 < 0) goto L14
            long r4 = r0.toNanos(r4)
            r3.f82396c = r4
            return r3
        L14:
            java.lang.String r3 = "timeout < 0: "
            java.lang.String r3 = C3.J.b(r4, r3)
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }
}
