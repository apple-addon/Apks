package p013Ad;

import java.lang.reflect.Array;
import p798od.AbstractC21189g;
import p915vd.AbstractC23742d;

/* JADX INFO: renamed from: Ad.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0115a extends AbstractC0126l {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: y */
    public static final /* synthetic */ int f385y = 0;

    /* JADX INFO: renamed from: l */
    public final AbstractC21189g f386l;

    /* JADX INFO: renamed from: x */
    public final Object f387x;

    public C0115a(AbstractC21189g abstractC21189g, C0127m c0127m, Object obj, Object obj2, Object obj3, boolean z10) {
        super(obj.getClass(), c0127m, null, null, abstractC21189g.f69048c, obj2, obj3, z10);
        this.f386l = abstractC21189g;
        this.f387x = obj;
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: A1 */
    public final AbstractC21189g mo245A1(Class<?> cls, C0127m c0127m, AbstractC21189g abstractC21189g, AbstractC21189g[] abstractC21189gArr) {
        return null;
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: B1 */
    public final AbstractC21189g mo246B1(AbstractC21189g abstractC21189g) {
        return new C0115a(abstractC21189g, this.f406j, Array.newInstance(abstractC21189g.f69047b, 0), this.f69049d, this.f69050e, this.f69051f);
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: C1 */
    public final AbstractC21189g mo247C1(AbstractC23742d abstractC23742d) {
        AbstractC21189g abstractC21189g = this.f386l;
        if (abstractC23742d == abstractC21189g.f69050e) {
            return this;
        }
        return new C0115a(abstractC21189g.mo249F1(abstractC23742d), this.f406j, this.f387x, this.f69049d, this.f69050e, this.f69051f);
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: E1 */
    public final AbstractC21189g mo274K1() {
        if (this.f69051f) {
            return this;
        }
        return new C0115a(this.f386l.mo274K1(), this.f406j, this.f387x, this.f69049d, this.f69050e, true);
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: F1 */
    public final AbstractC21189g mo249F1(Object obj) {
        if (obj == this.f69050e) {
            return this;
        }
        return new C0115a(this.f386l, this.f406j, this.f387x, this.f69049d, obj, this.f69051f);
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: G1 */
    public final AbstractC21189g mo250G1(Object obj) {
        if (obj == this.f69049d) {
            return this;
        }
        return new C0115a(this.f386l, this.f406j, this.f387x, obj, this.f69050e, this.f69051f);
    }

    @Override // p798od.AbstractC21189g
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == C0115a.class) {
            return this.f386l.equals(((C0115a) obj).f386l);
        }
        return false;
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: l1 */
    public final AbstractC21189g mo251l1() {
        return this.f386l;
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: m1 */
    public final StringBuilder mo252m1(StringBuilder sb2) {
        sb2.append('[');
        return this.f386l.mo252m1(sb2);
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: t1 */
    public final boolean mo253t1() {
        return this.f386l.mo253t1();
    }

    public final String toString() {
        return "[array type, component type: " + this.f386l + "]";
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: u1 */
    public final boolean mo254u1() {
        return super.mo254u1() || this.f386l.mo254u1();
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: x1 */
    public final boolean mo255x1() {
        return true;
    }
}
