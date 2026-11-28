package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Y3 extends T3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17685c;

    public Y3(c4 c4Var) {
        super(c4Var);
        this.f17645b.f17749T++;
    }

    public final void m() {
        if (!this.f17685c) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void n() {
        if (this.f17685c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        o();
        this.f17645b.f17750U++;
        this.f17685c = true;
    }

    public abstract boolean o();
}
