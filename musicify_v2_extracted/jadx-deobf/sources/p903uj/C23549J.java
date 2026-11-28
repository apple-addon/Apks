package p903uj;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: uj.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23549J extends AbstractC23595p {

    /* JADX INFO: renamed from: c */
    public final C23561W f78763c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23549J(AbstractC23547H abstractC23547H, C23561W attributes) {
        super(abstractC23547H);
        C19981l.m26525g(attributes, "attributes");
        this.f78763c = attributes;
    }

    @Override // p903uj.AbstractC23593o
    /* JADX INFO: renamed from: S0 */
    public final AbstractC23593o mo9723S0(AbstractC23547H abstractC23547H) {
        return new C23549J(abstractC23547H, this.f78763c);
    }

    @Override // p903uj.AbstractC23593o, p903uj.AbstractC23607z
    /* JADX INFO: renamed from: U */
    public final C23561W mo25156U() {
        return this.f78763c;
    }
}
