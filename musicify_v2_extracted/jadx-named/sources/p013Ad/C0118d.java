package p013Ad;

import p195J3.C2460I;
import p798od.AbstractC21189g;
import p915vd.AbstractC23742d;

/* JADX INFO: renamed from: Ad.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C0118d extends AbstractC0126l {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: l */
    public final AbstractC21189g f395l;

    public C0118d(Class<?> cls, C0127m c0127m, AbstractC21189g abstractC21189g, AbstractC21189g[] abstractC21189gArr, AbstractC21189g abstractC21189g2, Object obj, Object obj2, boolean z10) {
        super(cls, c0127m, abstractC21189g, abstractC21189gArr, abstractC21189g2.f69048c, obj, obj2, z10);
        this.f395l = abstractC21189g2;
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: A1 */
    public AbstractC21189g mo245A1(Class<?> cls, C0127m c0127m, AbstractC21189g abstractC21189g, AbstractC21189g[] abstractC21189gArr) {
        return new C0118d(cls, c0127m, abstractC21189g, abstractC21189gArr, this.f395l, this.f69049d, this.f69050e, this.f69051f);
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: B1 */
    public AbstractC21189g mo246B1(AbstractC21189g abstractC21189g) {
        if (this.f395l == abstractC21189g) {
            return this;
        }
        return new C0118d(this.f69047b, this.f406j, this.f404g, this.f405h, abstractC21189g, this.f69049d, this.f69050e, this.f69051f);
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: D1 */
    public final AbstractC21189g mo257D1(AbstractC21189g abstractC21189g) {
        AbstractC21189g abstractC21189g2;
        AbstractC21189g abstractC21189gMo257D1;
        AbstractC21189g abstractC21189gMo257D2 = super.mo257D1(abstractC21189g);
        AbstractC21189g abstractC21189gMo251l1 = abstractC21189g.mo251l1();
        return (abstractC21189gMo251l1 == null || (abstractC21189gMo257D1 = (abstractC21189g2 = this.f395l).mo257D1(abstractC21189gMo251l1)) == abstractC21189g2) ? abstractC21189gMo257D2 : abstractC21189gMo257D2.mo246B1(abstractC21189gMo257D1);
    }

    @Override // p013Ad.AbstractC0126l
    /* JADX INFO: renamed from: I1 */
    public final String mo258I1() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f69047b.getName());
        AbstractC21189g abstractC21189g = this.f395l;
        if (abstractC21189g != null) {
            sb2.append('<');
            sb2.append(abstractC21189g.mo286f1());
            sb2.append('>');
        }
        return sb2.toString();
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: J1, reason: merged with bridge method [inline-methods] */
    public C0118d mo247C1(AbstractC23742d abstractC23742d) {
        AbstractC21189g abstractC21189gMo249F1 = this.f395l.mo249F1(abstractC23742d);
        return new C0118d(this.f69047b, this.f406j, this.f404g, this.f405h, abstractC21189gMo249F1, this.f69049d, this.f69050e, this.f69051f);
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: K1, reason: merged with bridge method [inline-methods] */
    public C0118d mo274K1() {
        if (this.f69051f) {
            return this;
        }
        AbstractC21189g abstractC21189gMo248E1 = this.f395l.mo274K1();
        return new C0118d(this.f69047b, this.f406j, this.f404g, this.f405h, abstractC21189gMo248E1, this.f69049d, this.f69050e, true);
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: L1, reason: merged with bridge method [inline-methods] */
    public C0118d mo249F1(Object obj) {
        return new C0118d(this.f69047b, this.f406j, this.f404g, this.f405h, this.f395l, this.f69049d, obj, this.f69051f);
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: M1, reason: merged with bridge method [inline-methods] */
    public C0118d mo250G1(Object obj) {
        return new C0118d(this.f69047b, this.f406j, this.f404g, this.f405h, this.f395l, obj, this.f69050e, this.f69051f);
    }

    @Override // p798od.AbstractC21189g
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        C0118d c0118d = (C0118d) obj;
        return this.f69047b == c0118d.f69047b && this.f395l.equals(c0118d.f395l);
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: l1 */
    public final AbstractC21189g mo251l1() {
        return this.f395l;
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: m1 */
    public final StringBuilder mo252m1(StringBuilder sb2) {
        AbstractC0126l.m284H1(this.f69047b, sb2);
        sb2.append('<');
        this.f395l.mo252m1(sb2);
        sb2.append(">;");
        return sb2;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[collection-like type; class ");
        C2460I.m3874b(this.f69047b, sb2, ", contains ");
        sb2.append(this.f395l);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: u1 */
    public final boolean mo254u1() {
        return super.mo254u1() || this.f395l.mo254u1();
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: w1 */
    public final boolean mo263w1() {
        return true;
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: x1 */
    public final boolean mo255x1() {
        return true;
    }
}
