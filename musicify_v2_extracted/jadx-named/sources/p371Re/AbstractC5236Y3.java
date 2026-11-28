package p371Re;

/* JADX INFO: renamed from: Re.Y3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5236Y3 extends C5211T3 {

    /* JADX INFO: renamed from: c */
    public boolean f17914c;

    public AbstractC5236Y3(C5259c4 c5259c4) {
        super(c5259c4);
        this.f17874b.f17979T++;
    }

    /* JADX INFO: renamed from: m */
    public final void m7639m() {
        if (!this.f17914c) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m7640n() {
        if (this.f17914c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        mo7415o();
        this.f17874b.f17980U++;
        this.f17914c = true;
    }

    /* JADX INFO: renamed from: o */
    public abstract boolean mo7415o();
}
