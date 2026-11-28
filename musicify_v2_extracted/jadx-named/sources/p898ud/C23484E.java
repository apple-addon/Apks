package p898ud;

import de.AbstractC18125f;
import java.lang.reflect.Member;
import p035Bd.C0358g;
import p195J3.C2446B;
import p238L4.C3466h;
import p798od.AbstractC21189g;

/* JADX INFO: renamed from: ud.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23484E extends AbstractC23492g {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: d */
    public final Class<?> f78476d;

    /* JADX INFO: renamed from: e */
    public final AbstractC21189g f78477e;

    /* JADX INFO: renamed from: f */
    public final String f78478f;

    public C23484E(C23486a c23486a, Class cls, String str, AbstractC21189g abstractC21189g) {
        super(c23486a, null);
        this.f78476d = cls;
        this.f78477e = abstractC21189g;
        this.f78478f = str;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: T0 */
    public final Class<?> mo24114T0() {
        return this.f78477e.f69047b;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: V0 */
    public final AbstractC21189g mo24115V0() {
        return this.f78477e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!C0358g.m587k(C23484E.class, obj)) {
            return false;
        }
        C23484E c23484e = (C23484E) obj;
        return c23484e.f78476d == this.f78476d && c23484e.f78478f.equals(this.f78478f);
    }

    @Override // de.AbstractC18125f
    public final String getName() {
        return this.f78478f;
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: h1 */
    public final Class<?> mo29751h1() {
        return this.f78476d;
    }

    public final int hashCode() {
        return this.f78478f.hashCode();
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: j1 */
    public final Member mo29752j1() {
        return null;
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: k1 */
    public final Object mo29753k1(Object obj) throws IllegalArgumentException {
        throw new IllegalArgumentException(C2446B.m3847a(new StringBuilder("Cannot get virtual property '"), this.f78478f, "'"));
    }

    public final String toString() {
        return "[virtual " + mo29769i1() + "]";
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: n1 */
    public final AbstractC18125f mo29754n1(C3466h c3466h) {
        return this;
    }
}
