package Re;

/* JADX INFO: renamed from: Re.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2002x1 extends C1987u1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18207b;

    public AbstractC2002x1(R0 r10) {
        super(r10);
        this.f18141a.f17594f0++;
    }

    public final void h() {
        if (!this.f18207b) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void i() {
        if (this.f18207b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (l()) {
            return;
        }
        this.f18141a.f17598h0.incrementAndGet();
        this.f18207b = true;
    }

    public abstract boolean l();
}
