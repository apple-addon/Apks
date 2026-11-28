package p013Ad;

import p798od.AbstractC21189g;
import p915vd.AbstractC23742d;

/* JADX INFO: renamed from: Ad.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0124j extends AbstractC0126l {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: l */
    public AbstractC21189g f402l;

    public C0124j() {
        throw null;
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: A1 */
    public final AbstractC21189g mo245A1(Class<?> cls, C0127m c0127m, AbstractC21189g abstractC21189g, AbstractC21189g[] abstractC21189gArr) {
        return null;
    }

    @Override // p798od.AbstractC21189g
    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // p013Ad.AbstractC0126l, p798od.AbstractC21189g
    /* JADX INFO: renamed from: k1 */
    public final C0127m mo281k1() {
        AbstractC21189g abstractC21189g = this.f402l;
        return abstractC21189g != null ? abstractC21189g.mo281k1() : this.f406j;
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: m1 */
    public final StringBuilder mo252m1(StringBuilder sb2) {
        AbstractC21189g abstractC21189g = this.f402l;
        if (abstractC21189g != null) {
            return abstractC21189g.mo252m1(sb2);
        }
        sb2.append("?");
        return sb2;
    }

    @Override // p013Ad.AbstractC0126l, p798od.AbstractC21189g
    /* JADX INFO: renamed from: r1 */
    public final AbstractC21189g mo282r1() {
        AbstractC21189g abstractC21189g = this.f402l;
        return abstractC21189g != null ? abstractC21189g.mo282r1() : this.f404g;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("[recursive type; ");
        AbstractC21189g abstractC21189g = this.f402l;
        if (abstractC21189g == null) {
            sb2.append("UNRESOLVED");
        } else {
            sb2.append(abstractC21189g.f69047b.getName());
        }
        return sb2.toString();
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: x1 */
    public final boolean mo255x1() {
        return false;
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: E1 */
    public final AbstractC21189g mo274K1() {
        return this;
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: B1 */
    public final AbstractC21189g mo246B1(AbstractC21189g abstractC21189g) {
        return this;
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: C1 */
    public final AbstractC21189g mo247C1(AbstractC23742d abstractC23742d) {
        return this;
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: F1 */
    public final AbstractC21189g mo249F1(Object obj) {
        return this;
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: G1 */
    public final AbstractC21189g mo250G1(Object obj) {
        return this;
    }
}
