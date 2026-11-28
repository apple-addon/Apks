package p013Ad;

import p798od.AbstractC21189g;
import p915vd.AbstractC23742d;

/* JADX INFO: renamed from: Ad.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C0125k extends AbstractC0126l {
    private static final long serialVersionUID = 1;

    public C0125k() {
        throw null;
    }

    public C0125k(Class<?> cls, C0127m c0127m, AbstractC21189g abstractC21189g, AbstractC21189g[] abstractC21189gArr) {
        super(cls, c0127m, abstractC21189g, abstractC21189gArr, 0, null, null, false);
    }

    /* JADX INFO: renamed from: J1 */
    public static C0125k m283J1(Class<?> cls) {
        return new C0125k(cls, null, null, null, 0, null, null, false);
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: A1 */
    public AbstractC21189g mo245A1(Class<?> cls, C0127m c0127m, AbstractC21189g abstractC21189g, AbstractC21189g[] abstractC21189gArr) {
        return null;
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: B1 */
    public AbstractC21189g mo246B1(AbstractC21189g abstractC21189g) {
        throw new IllegalArgumentException("Simple types have no content types; cannot call withContentType()");
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: C1 */
    public AbstractC21189g mo247C1(AbstractC23742d abstractC23742d) {
        throw new IllegalArgumentException("Simple types have no content types; cannot call withContenTypeHandler()");
    }

    @Override // p013Ad.AbstractC0126l
    /* JADX INFO: renamed from: I1 */
    public String mo258I1() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f69047b.getName());
        int length = this.f406j.f411b.length;
        if (length > 0) {
            sb2.append('<');
            for (int i10 = 0; i10 < length; i10++) {
                AbstractC21189g abstractC21189gMo287h1 = mo287h1(i10);
                if (i10 > 0) {
                    sb2.append(',');
                }
                sb2.append(abstractC21189gMo287h1.mo286f1());
            }
            sb2.append('>');
        }
        return sb2.toString();
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: K1 */
    public C0125k mo274K1() {
        return this.f69051f ? this : new C0125k(this.f69047b, this.f406j, this.f404g, this.f405h, 0, this.f69049d, this.f69050e, true);
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: L1, reason: merged with bridge method [inline-methods] */
    public C0125k mo249F1(Object obj) {
        return this.f69050e == obj ? this : new C0125k(this.f69047b, this.f406j, this.f404g, this.f405h, 0, this.f69049d, obj, this.f69051f);
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: M1, reason: merged with bridge method [inline-methods] */
    public C0125k mo250G1(Object obj) {
        return obj == this.f69049d ? this : new C0125k(this.f69047b, this.f406j, this.f404g, this.f405h, 0, obj, this.f69050e, this.f69051f);
    }

    @Override // p798od.AbstractC21189g
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        C0125k c0125k = (C0125k) obj;
        if (c0125k.f69047b != this.f69047b) {
            return false;
        }
        return this.f406j.equals(c0125k.f406j);
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: m1 */
    public StringBuilder mo252m1(StringBuilder sb2) {
        AbstractC0126l.m284H1(this.f69047b, sb2);
        int length = this.f406j.f411b.length;
        if (length > 0) {
            sb2.append('<');
            for (int i10 = 0; i10 < length; i10++) {
                sb2 = mo287h1(i10).mo252m1(sb2);
            }
            sb2.append('>');
        }
        sb2.append(';');
        return sb2;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("[simple type, class ");
        sb2.append(mo258I1());
        sb2.append(']');
        return sb2.toString();
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: x1 */
    public final boolean mo255x1() {
        return false;
    }

    public C0125k(Class<?> cls) {
        this(cls, C0127m.f409g, null, null);
    }
}
