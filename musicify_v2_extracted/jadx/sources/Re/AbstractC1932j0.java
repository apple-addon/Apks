package Re;

/* JADX INFO: renamed from: Re.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1932j0 extends O {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17900b;

    public AbstractC1932j0(R0 r10) {
        super(r10);
        this.f18141a.f17594f0++;
    }

    public abstract boolean m();

    public final void n() {
        if (!this.f17900b) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void o() {
        if (this.f17900b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (m()) {
            return;
        }
        this.f18141a.f17598h0.incrementAndGet();
        this.f17900b = true;
    }
}
