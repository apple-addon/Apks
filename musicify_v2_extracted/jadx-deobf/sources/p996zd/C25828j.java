package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import p798od.AbstractC21189g;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.EnumC21204v;
import p798od.InterfaceC21185c;
import p915vd.AbstractC23742d;
import p954xd.AbstractC25104g;
import p976yd.AbstractC25386l;

/* JADX INFO: renamed from: zd.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25828j extends AbstractC25820b<Collection<?>> {
    private static final long serialVersionUID = 1;

    public C25828j(AbstractC21189g abstractC21189g, boolean z10, AbstractC23742d abstractC23742d, AbstractC21194l<Object> abstractC21194l) {
        super((Class<?>) Collection.class, abstractC21189g, z10, abstractC23742d, abstractC21194l);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: d */
    public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
        return ((Collection) obj).isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        if (r0 == java.lang.Boolean.TRUE) goto L10;
     */
    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        Collection<?> collection = (Collection) obj;
        if (collection.size() == 1) {
            Boolean bool = this.f89343f;
            if (bool == null) {
                if (!abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) {
                }
            }
            mo31393q(collection, abstractC16302f, abstractC21205w);
            return;
        }
        abstractC16302f.mo627e0();
        mo31393q(collection, abstractC16302f, abstractC21205w);
        abstractC16302f.mo632l();
    }

    @Override // p954xd.AbstractC25104g
    /* JADX INFO: renamed from: o */
    public final AbstractC25104g<?> mo31214o(AbstractC23742d abstractC23742d) {
        return new C25828j(this, this.f89341d, abstractC23742d, this.f89345h, this.f89343f);
    }

    @Override // p996zd.AbstractC25820b
    /* JADX INFO: renamed from: r */
    public final AbstractC25820b<Collection<?>> mo31394r(InterfaceC21185c interfaceC21185c, AbstractC23742d abstractC23742d, AbstractC21194l abstractC21194l, Boolean bool) {
        return new C25828j(this, interfaceC21185c, abstractC23742d, abstractC21194l, bool);
    }

    @Override // p996zd.AbstractC25820b
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void mo31393q(Collection<?> collection, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        AbstractC21189g abstractC21189g = this.f89340c;
        abstractC16302f.mo20139h(collection);
        AbstractC23742d abstractC23742d = this.f89344g;
        int i10 = 0;
        AbstractC21194l<Object> abstractC21194l = this.f89345h;
        if (abstractC21194l != null) {
            Iterator<?> it = collection.iterator();
            if (it.hasNext()) {
                do {
                    Object next = it.next();
                    if (next == null) {
                        try {
                            abstractC21205w.m27968h(abstractC16302f);
                        } catch (Exception e10) {
                            AbstractC25813U.m32211m(abstractC21205w, e10, collection, i10);
                            throw null;
                        }
                    } else if (abstractC23742d == null) {
                        abstractC21194l.mo27947f(next, abstractC16302f, abstractC21205w);
                    } else {
                        abstractC21194l.mo27948g(next, abstractC16302f, abstractC21205w, abstractC23742d);
                    }
                    i10++;
                } while (it.hasNext());
                return;
            }
            return;
        }
        Iterator<?> it2 = collection.iterator();
        if (it2.hasNext()) {
            AbstractC25386l abstractC25386l = this.f89346j;
            do {
                try {
                    Object next2 = it2.next();
                    if (next2 == null) {
                        abstractC21205w.m27968h(abstractC16302f);
                    } else {
                        Class<?> cls = next2.getClass();
                        AbstractC21194l<Object> abstractC21194lMo31403c = abstractC25386l.mo31403c(cls);
                        if (abstractC21194lMo31403c == null) {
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
                    i10++;
                } catch (Exception e11) {
                    AbstractC25813U.m32211m(abstractC21205w, e11, collection, i10);
                    throw null;
                }
            } while (it2.hasNext());
        }
    }
}
