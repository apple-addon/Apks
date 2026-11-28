package p426uj;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J extends AbstractC6324p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W f77007c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(H h3, W attributes) {
        super(h3);
        l.g(attributes, "attributes");
        this.f77007c = attributes;
    }

    @Override // p426uj.AbstractC6323o
    public final AbstractC6323o S0(H h3) {
        return new J(h3, this.f77007c);
    }

    @Override // p426uj.AbstractC6323o, p426uj.AbstractC6333z
    public final W U() {
        return this.f77007c;
    }
}
