package p371Re;

/* JADX INFO: renamed from: Re.x1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5382x1 extends C5364u1 {

    /* JADX INFO: renamed from: b */
    public boolean f18443b;

    public AbstractC5382x1(C5198R0 c5198r0) {
        super(c5198r0);
        this.f18376a.f17822f0++;
    }

    /* JADX INFO: renamed from: h */
    public final void m7992h() {
        if (!this.f18443b) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m7993i() {
        if (this.f18443b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (mo7410l()) {
            return;
        }
        this.f18376a.f17826h0.incrementAndGet();
        this.f18443b = true;
    }

    /* JADX INFO: renamed from: l */
    public abstract boolean mo7410l();
}
