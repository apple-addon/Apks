package p013Ad;

import p195J3.C2460I;
import p798od.AbstractC21189g;
import p915vd.AbstractC23742d;

/* JADX INFO: renamed from: Ad.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0119e extends C0118d {
    private static final long serialVersionUID = 1;

    public C0119e() {
        throw null;
    }

    @Override // p013Ad.C0118d, p798od.AbstractC21189g
    /* JADX INFO: renamed from: A1 */
    public final AbstractC21189g mo245A1(Class<?> cls, C0127m c0127m, AbstractC21189g abstractC21189g, AbstractC21189g[] abstractC21189gArr) {
        return new C0119e(cls, c0127m, abstractC21189g, abstractC21189gArr, this.f395l, this.f69049d, this.f69050e, this.f69051f);
    }

    @Override // p013Ad.C0118d, p798od.AbstractC21189g
    /* JADX INFO: renamed from: B1 */
    public final AbstractC21189g mo246B1(AbstractC21189g abstractC21189g) {
        return this.f395l == abstractC21189g ? this : new C0119e(this.f69047b, this.f406j, this.f404g, this.f405h, abstractC21189g, this.f69049d, this.f69050e, this.f69051f);
    }

    @Override // p013Ad.C0118d, p798od.AbstractC21189g
    /* JADX INFO: renamed from: C1 */
    public final AbstractC21189g mo247C1(AbstractC23742d abstractC23742d) {
        AbstractC21189g abstractC21189gMo249F1 = this.f395l.mo249F1(abstractC23742d);
        return new C0119e(this.f69047b, this.f406j, this.f404g, this.f405h, abstractC21189gMo249F1, this.f69049d, this.f69050e, this.f69051f);
    }

    @Override // p013Ad.C0118d, p798od.AbstractC21189g
    /* JADX INFO: renamed from: F1 */
    public final AbstractC21189g mo249F1(Object obj) {
        return new C0119e(this.f69047b, this.f406j, this.f404g, this.f405h, this.f395l, this.f69049d, obj, this.f69051f);
    }

    @Override // p013Ad.C0118d, p798od.AbstractC21189g
    /* JADX INFO: renamed from: G1 */
    public final AbstractC21189g mo250G1(Object obj) {
        return new C0119e(this.f69047b, this.f406j, this.f404g, this.f405h, this.f395l, obj, this.f69050e, this.f69051f);
    }

    @Override // p013Ad.C0118d
    /* JADX INFO: renamed from: J1 */
    public final C0118d mo247C1(AbstractC23742d abstractC23742d) {
        AbstractC21189g abstractC21189gMo249F1 = this.f395l.mo249F1(abstractC23742d);
        return new C0119e(this.f69047b, this.f406j, this.f404g, this.f405h, abstractC21189gMo249F1, this.f69049d, this.f69050e, this.f69051f);
    }

    @Override // p013Ad.C0118d
    /* JADX INFO: renamed from: L1 */
    public final C0118d mo249F1(Object obj) {
        return new C0119e(this.f69047b, this.f406j, this.f404g, this.f405h, this.f395l, this.f69049d, obj, this.f69051f);
    }

    @Override // p013Ad.C0118d
    /* JADX INFO: renamed from: M1 */
    public final C0118d mo250G1(Object obj) {
        return new C0119e(this.f69047b, this.f406j, this.f404g, this.f405h, this.f395l, obj, this.f69050e, this.f69051f);
    }

    @Override // p013Ad.C0118d
    /* JADX INFO: renamed from: N1, reason: merged with bridge method [inline-methods] */
    public final C0119e mo248E1() {
        if (this.f69051f) {
            return this;
        }
        return new C0119e(this.f69047b, this.f406j, this.f404g, this.f405h, this.f395l.mo274K1(), this.f69049d, this.f69050e, true);
    }

    @Override // p013Ad.C0118d
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[collection type; class ");
        C2460I.m3874b(this.f69047b, sb2, ", contains ");
        sb2.append(this.f395l);
        sb2.append("]");
        return sb2.toString();
    }
}
