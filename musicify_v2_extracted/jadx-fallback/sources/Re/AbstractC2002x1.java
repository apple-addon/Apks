package Re;

/* JADX INFO: renamed from: Re.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2002x1 extends Re.C1987u1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18207b;

    public AbstractC2002x1(Re.R0 r1) {
            r0 = this;
            r0.<init>(r1)
            Re.R0 r0 = r0.f18141a
            int r1 = r0.f17594f0
            int r1 = r1 + 1
            r0.f17594f0 = r1
            return
    }

    public final void h() {
            r1 = this;
            boolean r1 = r1.f18207b
            if (r1 == 0) goto L5
            return
        L5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Not initialized"
            r1.<init>(r0)
            throw r1
    }

    public final void i() {
            r1 = this;
            boolean r0 = r1.f18207b
            if (r0 != 0) goto L15
            boolean r0 = r1.l()
            if (r0 != 0) goto L14
            Re.R0 r0 = r1.f18141a
            java.util.concurrent.atomic.AtomicInteger r0 = r0.f17598h0
            r0.incrementAndGet()
            r0 = 1
            r1.f18207b = r0
        L14:
            return
        L15:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Can't initialize twice"
            r1.<init>(r0)
            throw r1
    }

    public abstract boolean l();
}
