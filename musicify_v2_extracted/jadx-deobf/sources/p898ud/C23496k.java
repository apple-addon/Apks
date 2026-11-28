package p898ud;

import de.AbstractC18125f;
import java.lang.reflect.Member;
import p035Bd.C0358g;
import p238L4.C3466h;
import p798od.AbstractC21189g;

/* JADX INFO: renamed from: ud.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23496k extends AbstractC23492g {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: d */
    public final AbstractC23497l f78535d;

    /* JADX INFO: renamed from: e */
    public final AbstractC21189g f78536e;

    /* JADX INFO: renamed from: f */
    public final int f78537f;

    public C23496k(AbstractC23497l abstractC23497l, AbstractC21189g abstractC21189g, InterfaceC23483D interfaceC23483D, C3466h c3466h, int i10) {
        super(interfaceC23483D, c3466h);
        this.f78535d = abstractC23497l;
        this.f78536e = abstractC21189g;
        this.f78537f = i10;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: T0 */
    public final Class<?> mo24114T0() {
        return this.f78536e.f69047b;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: V0 */
    public final AbstractC21189g mo24115V0() {
        return this.f78536e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!C0358g.m587k(C23496k.class, obj)) {
            return false;
        }
        C23496k c23496k = (C23496k) obj;
        return c23496k.f78535d.equals(this.f78535d) && c23496k.f78537f == this.f78537f;
    }

    @Override // de.AbstractC18125f
    public final String getName() {
        return "";
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: h1 */
    public final Class<?> mo29751h1() {
        return this.f78535d.mo29751h1();
    }

    public final int hashCode() {
        return this.f78535d.hashCode() + this.f78537f;
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: j1 */
    public final Member mo29752j1() {
        return this.f78535d.mo29752j1();
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: k1 */
    public final Object mo29753k1(Object obj) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot call getValue() on constructor parameter of ".concat(this.f78535d.mo29751h1().getName()));
    }

    @Override // p898ud.AbstractC23492g
    /* JADX INFO: renamed from: n1 */
    public final AbstractC18125f mo29754n1(C3466h c3466h) {
        if (c3466h == this.f78523c) {
            return this;
        }
        AbstractC23497l abstractC23497l = this.f78535d;
        C3466h[] c3466hArr = abstractC23497l.f78538d;
        int i10 = this.f78537f;
        c3466hArr[i10] = c3466h;
        return abstractC23497l.m29775o1(i10);
    }

    public final String toString() {
        return "[parameter #" + this.f78537f + ", annotations: " + this.f78523c + "]";
    }
}
