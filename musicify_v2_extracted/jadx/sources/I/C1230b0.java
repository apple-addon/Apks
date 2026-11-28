package I;

/* JADX INFO: renamed from: I.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1230b0<S> extends Q0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.C0 f6712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.C0 f6713c;

    public C1230b0(S s10) {
        super(0);
        this.f6712b = C4.f.h(s10);
        this.f6713c = C4.f.h(s10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean C() {
        return kotlin.jvm.internal.l.c(this.f6712b.getValue(), this.f6713c.getValue()) && !((Boolean) ((p506z0.C0) this.f6668a).getValue()).booleanValue();
    }

    public final void F(S s10) {
        this.f6712b.setValue(s10);
    }

    public final void I(Boolean bool) {
        this.f6713c.setValue(bool);
    }
}
