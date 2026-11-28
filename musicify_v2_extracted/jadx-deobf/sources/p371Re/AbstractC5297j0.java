package p371Re;

/* JADX INFO: renamed from: Re.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5297j0 extends C5183O {

    /* JADX INFO: renamed from: b */
    public boolean f18132b;

    public AbstractC5297j0(C5198R0 c5198r0) {
        super(c5198r0);
        this.f18376a.f17822f0++;
    }

    /* JADX INFO: renamed from: m */
    public abstract boolean mo7418m();

    /* JADX INFO: renamed from: n */
    public final void m7749n() {
        if (!this.f18132b) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m7750o() {
        if (this.f18132b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (mo7418m()) {
            return;
        }
        this.f18376a.f17826h0.incrementAndGet();
        this.f18132b = true;
    }
}
