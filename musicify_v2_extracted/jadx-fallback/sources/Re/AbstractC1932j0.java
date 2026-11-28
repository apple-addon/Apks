package Re;

/* JADX INFO: renamed from: Re.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1932j0 extends Re.O {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17900b;

    public AbstractC1932j0(Re.R0 r1) {
            r0 = this;
            r0.<init>(r1)
            Re.R0 r0 = r0.f18141a
            int r1 = r0.f17594f0
            int r1 = r1 + 1
            r0.f17594f0 = r1
            return
    }

    public abstract boolean m();

    public final void n() {
            r1 = this;
            boolean r1 = r1.f17900b
            if (r1 == 0) goto L5
            return
        L5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Not initialized"
            r1.<init>(r0)
            throw r1
    }

    public final void o() {
            r1 = this;
            boolean r0 = r1.f17900b
            if (r0 != 0) goto L15
            boolean r0 = r1.m()
            if (r0 != 0) goto L14
            Re.R0 r0 = r1.f18141a
            java.util.concurrent.atomic.AtomicInteger r0 = r0.f17598h0
            r0.incrementAndGet()
            r0 = 1
            r1.f17900b = r0
        L14:
            return
        L15:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Can't initialize twice"
            r1.<init>(r0)
            throw r1
    }
}
