package p903uj;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: uj.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23595p extends AbstractC23593o {

    /* JADX INFO: renamed from: b */
    public final AbstractC23547H f78828b;

    public AbstractC23595p(AbstractC23547H abstractC23547H) {
        this.f78828b = abstractC23547H;
    }

    @Override // p903uj.AbstractC23547H
    /* JADX INFO: renamed from: O0 */
    public final AbstractC23547H mo8493L0(boolean z10) {
        return z10 == mo9719I0() ? this : this.f78828b.mo8493L0(z10).mo8495N0(mo25156U());
    }

    @Override // p903uj.AbstractC23547H
    /* JADX INFO: renamed from: P0 */
    public final AbstractC23547H mo8495N0(C23561W newAttributes) {
        C19981l.m26525g(newAttributes, "newAttributes");
        return newAttributes != mo25156U() ? new C23549J(this, newAttributes) : this;
    }

    @Override // p903uj.AbstractC23593o
    /* JADX INFO: renamed from: Q0 */
    public final AbstractC23547H mo9722Q0() {
        return this.f78828b;
    }
}
