package p253M0;

/* JADX INFO: renamed from: M0.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3592y {

    /* JADX INFO: renamed from: a */
    public long f12096a;

    /* JADX INFO: renamed from: b */
    public AbstractC3592y f12097b;

    public AbstractC3592y(long j10) {
        this.f12096a = j10;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo5571a(AbstractC3592y abstractC3592y);

    /* JADX INFO: renamed from: b */
    public abstract AbstractC3592y mo5572b();

    /* JADX INFO: renamed from: c */
    public AbstractC3592y mo5573c(long j10) {
        AbstractC3592y abstractC3592yMo5572b = mo5572b();
        abstractC3592yMo5572b.f12096a = j10;
        return abstractC3592yMo5572b;
    }

    public AbstractC3592y() {
        this(C3581n.m5537j().mo5487g());
    }
}
