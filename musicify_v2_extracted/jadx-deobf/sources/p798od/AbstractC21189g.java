package p798od;

import de.AbstractC18125f;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.List;
import p013Ad.C0127m;
import p915vd.AbstractC23742d;

/* JADX INFO: renamed from: od.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC21189g extends AbstractC18125f implements Serializable, Type {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b */
    public final Class<?> f69047b;

    /* JADX INFO: renamed from: c */
    public final int f69048c;

    /* JADX INFO: renamed from: d */
    public final Object f69049d;

    /* JADX INFO: renamed from: e */
    public final Object f69050e;

    /* JADX INFO: renamed from: f */
    public final boolean f69051f;

    public AbstractC21189g(Class<?> cls, int i10, Object obj, Object obj2, boolean z10) {
        super(false, 21);
        this.f69047b = cls;
        this.f69048c = cls.getName().hashCode() + i10;
        this.f69049d = obj;
        this.f69050e = obj2;
        this.f69051f = z10;
    }

    /* JADX INFO: renamed from: A1 */
    public abstract AbstractC21189g mo245A1(Class<?> cls, C0127m c0127m, AbstractC21189g abstractC21189g, AbstractC21189g[] abstractC21189gArr);

    /* JADX INFO: renamed from: B1 */
    public abstract AbstractC21189g mo246B1(AbstractC21189g abstractC21189g);

    /* JADX INFO: renamed from: C1 */
    public abstract AbstractC21189g mo247C1(AbstractC23742d abstractC23742d);

    /* JADX INFO: renamed from: D1 */
    public AbstractC21189g mo257D1(AbstractC21189g abstractC21189g) {
        Object obj = abstractC21189g.f69050e;
        AbstractC21189g abstractC21189gMo249F1 = obj != this.f69050e ? mo249F1(obj) : this;
        Object obj2 = this.f69049d;
        Object obj3 = abstractC21189g.f69049d;
        return obj3 != obj2 ? abstractC21189gMo249F1.mo250G1(obj3) : abstractC21189gMo249F1;
    }

    /* JADX INFO: renamed from: E1 */
    public abstract AbstractC21189g mo248E1();

    /* JADX INFO: renamed from: F1 */
    public abstract AbstractC21189g mo249F1(Object obj);

    /* JADX INFO: renamed from: G1 */
    public abstract AbstractC21189g mo250G1(Object obj);

    public abstract boolean equals(Object obj);

    /* JADX INFO: renamed from: h1 */
    public abstract AbstractC21189g mo287h1(int i10);

    public final int hashCode() {
        return this.f69048c;
    }

    /* JADX INFO: renamed from: i1 */
    public abstract int mo288i1();

    /* JADX INFO: renamed from: j1 */
    public abstract AbstractC21189g mo289j1(Class<?> cls);

    /* JADX INFO: renamed from: k1 */
    public abstract C0127m mo281k1();

    /* JADX INFO: renamed from: l1 */
    public AbstractC21189g mo251l1() {
        return null;
    }

    /* JADX INFO: renamed from: m1 */
    public abstract StringBuilder mo252m1(StringBuilder sb2);

    /* JADX INFO: renamed from: n1 */
    public abstract List<AbstractC21189g> mo290n1();

    /* JADX INFO: renamed from: o1 */
    public AbstractC21189g mo270o1() {
        return null;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] */
    public AbstractC21189g mo278U0() {
        return null;
    }

    /* JADX INFO: renamed from: r1 */
    public abstract AbstractC21189g mo282r1();

    /* JADX INFO: renamed from: t1 */
    public boolean mo253t1() {
        return mo288i1() > 0;
    }

    /* JADX INFO: renamed from: u1 */
    public boolean mo254u1() {
        return (this.f69050e == null && this.f69049d == null) ? false : true;
    }

    /* JADX INFO: renamed from: v1 */
    public final boolean m27939v1(Class<?> cls) {
        return this.f69047b == cls;
    }

    /* JADX INFO: renamed from: w1 */
    public boolean mo263w1() {
        return false;
    }

    /* JADX INFO: renamed from: x1 */
    public abstract boolean mo255x1();

    /* JADX INFO: renamed from: y1 */
    public final boolean m27940y1() {
        return this.f69047b == Object.class;
    }

    /* JADX INFO: renamed from: z1 */
    public boolean mo271z1() {
        return false;
    }
}
