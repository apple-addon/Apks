package p903uj;

import kotlin.jvm.internal.C19981l;
import p918vj.AbstractC23843g;

/* JADX INFO: renamed from: uj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23565a extends AbstractC23593o {

    /* JADX INFO: renamed from: b */
    public final AbstractC23547H f78789b;

    /* JADX INFO: renamed from: c */
    public final AbstractC23547H f78790c;

    public C23565a(AbstractC23547H delegate, AbstractC23547H abbreviation) {
        C19981l.m26525g(delegate, "delegate");
        C19981l.m26525g(abbreviation, "abbreviation");
        this.f78789b = delegate;
        this.f78790c = abbreviation;
    }

    @Override // p903uj.AbstractC23547H
    /* JADX INFO: renamed from: P0 */
    public final AbstractC23547H mo8495N0(C23561W newAttributes) {
        C19981l.m26525g(newAttributes, "newAttributes");
        return new C23565a(this.f78789b.mo8495N0(newAttributes), this.f78790c);
    }

    @Override // p903uj.AbstractC23593o
    /* JADX INFO: renamed from: Q0 */
    public final AbstractC23547H mo9722Q0() {
        return this.f78789b;
    }

    @Override // p903uj.AbstractC23593o
    /* JADX INFO: renamed from: S0 */
    public final AbstractC23593o mo9723S0(AbstractC23547H abstractC23547H) {
        return new C23565a(abstractC23547H, this.f78790c);
    }

    @Override // p903uj.AbstractC23547H
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public final C23565a mo8493L0(boolean z10) {
        return new C23565a(this.f78789b.mo8493L0(z10), this.f78790c.mo8493L0(z10));
    }

    @Override // p903uj.AbstractC23593o
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C23565a mo8494M0(AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C23565a((AbstractC23547H) kotlinTypeRefiner.mo29925c(this.f78789b), (AbstractC23547H) kotlinTypeRefiner.mo29925c(this.f78790c));
    }
}
