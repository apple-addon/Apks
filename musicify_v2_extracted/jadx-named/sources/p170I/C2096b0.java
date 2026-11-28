package p170I;

import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p984z0.C25512C0;

/* JADX INFO: renamed from: I.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2096b0<S> extends AbstractC2074Q0 {

    /* JADX INFO: renamed from: b */
    public final C25512C0 f6777b;

    /* JADX INFO: renamed from: c */
    public final C25512C0 f6778c;

    public C2096b0(S s10) {
        super(0);
        this.f6777b = C0558f.m1093h(s10);
        this.f6778c = C0558f.m1093h(s10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: C */
    public final boolean m3475C() {
        return C19981l.m26521c(this.f6777b.getValue(), this.f6778c.getValue()) && !((Boolean) ((C25512C0) this.f6733a).getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: F */
    public final void m3476F(S s10) {
        this.f6777b.setValue(s10);
    }

    /* JADX INFO: renamed from: I */
    public final void m3477I(Boolean bool) {
        this.f6778c.setValue(bool);
    }
}
