package p976yd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;
import java.util.Iterator;
import p798od.AbstractC21189g;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.InterfaceC21185c;
import p818pd.InterfaceC21625a;
import p915vd.AbstractC23742d;
import p954xd.AbstractC25104g;
import p996zd.AbstractC25820b;

/* JADX INFO: renamed from: yd.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC21625a
public final class C25382h extends AbstractC25820b<Iterator<?>> {
    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: d */
    public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
        return !((Iterator) obj).hasNext();
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        abstractC16302f.mo627e0();
        mo31393q((Iterator) obj, abstractC16302f, abstractC21205w);
        abstractC16302f.mo632l();
    }

    @Override // p954xd.AbstractC25104g
    /* JADX INFO: renamed from: o */
    public final AbstractC25104g<?> mo31214o(AbstractC23742d abstractC23742d) {
        return new C25382h(this, this.f89341d, abstractC23742d, this.f89345h, this.f89343f);
    }

    @Override // p996zd.AbstractC25820b
    /* JADX INFO: renamed from: r */
    public final AbstractC25820b<Iterator<?>> mo31394r(InterfaceC21185c interfaceC21185c, AbstractC23742d abstractC23742d, AbstractC21194l abstractC21194l, Boolean bool) {
        return new C25382h(this, interfaceC21185c, abstractC23742d, abstractC21194l, bool);
    }

    @Override // p996zd.AbstractC25820b
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void mo31393q(Iterator<?> it, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        if (it.hasNext()) {
            AbstractC23742d abstractC23742d = this.f89344g;
            AbstractC21194l<Object> abstractC21194l = this.f89345h;
            if (abstractC21194l != null) {
                do {
                    Object next = it.next();
                    if (next == null) {
                        abstractC21205w.m27968h(abstractC16302f);
                    } else if (abstractC23742d == null) {
                        abstractC21194l.mo27947f(next, abstractC16302f, abstractC21205w);
                    } else {
                        abstractC21194l.mo27948g(next, abstractC16302f, abstractC21205w, abstractC23742d);
                    }
                } while (it.hasNext());
                return;
            }
            AbstractC25386l abstractC25386l = this.f89346j;
            do {
                Object next2 = it.next();
                if (next2 == null) {
                    abstractC21205w.m27968h(abstractC16302f);
                } else {
                    Class<?> cls = next2.getClass();
                    AbstractC21194l<Object> abstractC21194lMo31403c = abstractC25386l.mo31403c(cls);
                    if (abstractC21194lMo31403c == null) {
                        AbstractC21189g abstractC21189g = this.f89340c;
                        if (abstractC21189g.mo253t1()) {
                            abstractC21194lMo31403c = m32217p(abstractC25386l, abstractC21205w.m27934a(cls, abstractC21189g), abstractC21205w);
                        } else {
                            abstractC21194lMo31403c = abstractC21205w.m27973m(cls, this.f89341d);
                            AbstractC25386l abstractC25386lMo31402b = abstractC25386l.mo31402b(cls, abstractC21194lMo31403c);
                            if (abstractC25386l != abstractC25386lMo31402b) {
                                this.f89346j = abstractC25386lMo31402b;
                            }
                        }
                        abstractC25386l = this.f89346j;
                    }
                    if (abstractC23742d == null) {
                        abstractC21194lMo31403c.mo27947f(next2, abstractC16302f, abstractC21205w);
                    } else {
                        abstractC21194lMo31403c.mo27948g(next2, abstractC16302f, abstractC21205w, abstractC23742d);
                    }
                }
            } while (it.hasNext());
        }
    }
}
