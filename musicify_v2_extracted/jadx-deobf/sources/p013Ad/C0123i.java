package p013Ad;

import p798od.AbstractC21189g;
import p915vd.AbstractC23742d;

/* JADX INFO: renamed from: Ad.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0123i extends C0125k {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: l */
    public final AbstractC21189g f400l;

    /* JADX INFO: renamed from: x */
    public final C0123i f401x;

    public C0123i(Class cls, C0127m c0127m, AbstractC21189g abstractC21189g, AbstractC21189g[] abstractC21189gArr, AbstractC21189g abstractC21189g2, C0123i c0123i, Object obj, Object obj2, boolean z10) {
        super(cls, c0127m, abstractC21189g, abstractC21189gArr, abstractC21189g2.f69048c, obj, obj2, z10);
        this.f400l = abstractC21189g2;
        this.f401x = c0123i == null ? this : c0123i;
    }

    @Override // p013Ad.C0125k, p798od.AbstractC21189g
    /* JADX INFO: renamed from: A1 */
    public final AbstractC21189g mo245A1(Class<?> cls, C0127m c0127m, AbstractC21189g abstractC21189g, AbstractC21189g[] abstractC21189gArr) {
        return new C0123i(cls, this.f406j, abstractC21189g, abstractC21189gArr, this.f400l, this.f401x, this.f69049d, this.f69050e, this.f69051f);
    }

    @Override // p013Ad.C0125k, p798od.AbstractC21189g
    /* JADX INFO: renamed from: B1 */
    public final AbstractC21189g mo246B1(AbstractC21189g abstractC21189g) {
        if (this.f400l == abstractC21189g) {
            return this;
        }
        return new C0123i(this.f69047b, this.f406j, this.f404g, this.f405h, abstractC21189g, this.f401x, this.f69049d, this.f69050e, this.f69051f);
    }

    @Override // p013Ad.C0125k, p798od.AbstractC21189g
    /* JADX INFO: renamed from: C1 */
    public final AbstractC21189g mo247C1(AbstractC23742d abstractC23742d) {
        AbstractC21189g abstractC21189g = this.f400l;
        if (abstractC23742d == abstractC21189g.f69050e) {
            return this;
        }
        return new C0123i(this.f69047b, this.f406j, this.f404g, this.f405h, abstractC21189g.mo249F1(abstractC23742d), this.f401x, this.f69049d, this.f69050e, this.f69051f);
    }

    @Override // p013Ad.C0125k, p798od.AbstractC21189g
    /* JADX INFO: renamed from: F1 */
    public final AbstractC21189g mo249F1(Object obj) {
        if (obj == this.f69050e) {
            return this;
        }
        return new C0123i(this.f69047b, this.f406j, this.f404g, this.f405h, this.f400l, this.f401x, this.f69049d, obj, this.f69051f);
    }

    @Override // p013Ad.C0125k, p798od.AbstractC21189g
    /* JADX INFO: renamed from: G1 */
    public final AbstractC21189g mo250G1(Object obj) {
        if (obj == this.f69049d) {
            return this;
        }
        return new C0123i(this.f69047b, this.f406j, this.f404g, this.f405h, this.f400l, this.f401x, obj, this.f69050e, this.f69051f);
    }

    @Override // p013Ad.C0125k, p013Ad.AbstractC0126l
    /* JADX INFO: renamed from: I1 */
    public final String mo258I1() {
        return this.f69047b.getName() + '<' + this.f400l.mo286f1() + '>';
    }

    @Override // p013Ad.C0125k
    /* JADX INFO: renamed from: L1 */
    public final C0125k mo249F1(Object obj) {
        if (obj == this.f69050e) {
            return this;
        }
        return new C0123i(this.f69047b, this.f406j, this.f404g, this.f405h, this.f400l, this.f401x, this.f69049d, obj, this.f69051f);
    }

    @Override // p013Ad.C0125k
    /* JADX INFO: renamed from: M1 */
    public final C0125k mo250G1(Object obj) {
        if (obj == this.f69049d) {
            return this;
        }
        return new C0123i(this.f69047b, this.f406j, this.f404g, this.f405h, this.f400l, this.f401x, obj, this.f69050e, this.f69051f);
    }

    @Override // p013Ad.C0125k
    /* JADX INFO: renamed from: N1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C0123i mo274K1() {
        if (this.f69051f) {
            return this;
        }
        return new C0123i(this.f69047b, this.f406j, this.f404g, this.f405h, this.f400l.mo274K1(), this.f401x, this.f69049d, this.f69050e, true);
    }

    @Override // p798od.AbstractC21189g, de.AbstractC18125f
    /* JADX INFO: renamed from: U0 */
    public final AbstractC21189g mo278U0() {
        return this.f400l;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: Y0 */
    public final boolean mo279Y0() {
        return true;
    }

    @Override // p013Ad.C0125k, p798od.AbstractC21189g
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != C0123i.class) {
            return false;
        }
        C0123i c0123i = (C0123i) obj;
        if (c0123i.f69047b != this.f69047b) {
            return false;
        }
        return this.f400l.equals(c0123i.f400l);
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: l1 */
    public final AbstractC21189g mo251l1() {
        return this.f400l;
    }

    @Override // p013Ad.C0125k, p798od.AbstractC21189g
    /* JADX INFO: renamed from: m1 */
    public final StringBuilder mo252m1(StringBuilder sb2) {
        AbstractC0126l.m284H1(this.f69047b, sb2);
        sb2.append('<');
        StringBuilder sbMo252m1 = this.f400l.mo252m1(sb2);
        sbMo252m1.append(">;");
        return sbMo252m1;
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: q1 */
    public final AbstractC21189g mo278U0() {
        return this.f400l;
    }

    @Override // p013Ad.C0125k
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("[reference type, class ");
        sb2.append(mo258I1());
        sb2.append('<');
        sb2.append(this.f400l);
        sb2.append(">]");
        return sb2.toString();
    }
}
