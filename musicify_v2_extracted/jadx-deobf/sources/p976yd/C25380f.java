package p976yd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;
import java.util.List;
import p798od.AbstractC21189g;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.EnumC21204v;
import p798od.InterfaceC21185c;
import p818pd.InterfaceC21625a;
import p915vd.AbstractC23742d;
import p954xd.AbstractC25104g;
import p996zd.AbstractC25813U;
import p996zd.AbstractC25820b;

/* JADX INFO: renamed from: yd.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC21625a
public final class C25380f extends AbstractC25820b<List<?>> {
    private static final long serialVersionUID = 1;

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: d */
    public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
        return ((List) obj).isEmpty();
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
        List<?> list = (List) obj;
        if (list.size() == 1) {
            Boolean bool = this.f89343f;
            if (bool == null) {
                if (!abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) {
                }
            }
            mo31393q(list, abstractC16302f, abstractC21205w);
            return;
        }
        abstractC16302f.mo627e0();
        mo31393q(list, abstractC16302f, abstractC21205w);
        abstractC16302f.mo632l();
    }

    @Override // p954xd.AbstractC25104g
    /* JADX INFO: renamed from: o */
    public final AbstractC25104g<?> mo31214o(AbstractC23742d abstractC23742d) {
        return new C25380f(this, this.f89341d, abstractC23742d, this.f89345h, this.f89343f);
    }

    @Override // p996zd.AbstractC25820b
    /* JADX INFO: renamed from: r */
    public final AbstractC25820b<List<?>> mo31394r(InterfaceC21185c interfaceC21185c, AbstractC23742d abstractC23742d, AbstractC21194l abstractC21194l, Boolean bool) {
        return new C25380f(this, interfaceC21185c, abstractC23742d, abstractC21194l, bool);
    }

    @Override // p996zd.AbstractC25820b
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void mo31393q(List<?> list, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        AbstractC23742d abstractC23742d = this.f89344g;
        int i10 = 0;
        AbstractC21194l<Object> abstractC21194l = this.f89345h;
        if (abstractC21194l != null) {
            int size = list.size();
            if (size == 0) {
                return;
            }
            while (i10 < size) {
                Object obj = list.get(i10);
                if (obj == null) {
                    try {
                        abstractC21205w.m27968h(abstractC16302f);
                    } catch (Exception e10) {
                        AbstractC25813U.m32211m(abstractC21205w, e10, list, i10);
                        throw null;
                    }
                } else if (abstractC23742d == null) {
                    abstractC21194l.mo27947f(obj, abstractC16302f, abstractC21205w);
                } else {
                    abstractC21194l.mo27948g(obj, abstractC16302f, abstractC21205w, abstractC23742d);
                }
                i10++;
            }
            return;
        }
        InterfaceC21185c interfaceC21185c = this.f89341d;
        AbstractC21189g abstractC21189g = this.f89340c;
        if (abstractC23742d != null) {
            int size2 = list.size();
            if (size2 == 0) {
                return;
            }
            try {
                AbstractC25386l abstractC25386l = this.f89346j;
                while (i10 < size2) {
                    Object obj2 = list.get(i10);
                    if (obj2 == null) {
                        abstractC21205w.m27968h(abstractC16302f);
                    } else {
                        Class<?> cls = obj2.getClass();
                        AbstractC21194l<Object> abstractC21194lMo31403c = abstractC25386l.mo31403c(cls);
                        if (abstractC21194lMo31403c == null) {
                            if (abstractC21189g.mo253t1()) {
                                abstractC21194lMo31403c = m32217p(abstractC25386l, abstractC21205w.m27934a(cls, abstractC21189g), abstractC21205w);
                            } else {
                                abstractC21194lMo31403c = abstractC21205w.m27973m(cls, interfaceC21185c);
                                AbstractC25386l abstractC25386lMo31402b = abstractC25386l.mo31402b(cls, abstractC21194lMo31403c);
                                if (abstractC25386l != abstractC25386lMo31402b) {
                                    this.f89346j = abstractC25386lMo31402b;
                                }
                            }
                            abstractC25386l = this.f89346j;
                        }
                        abstractC21194lMo31403c.mo27948g(obj2, abstractC16302f, abstractC21205w, abstractC23742d);
                    }
                    i10++;
                }
                return;
            } catch (Exception e11) {
                AbstractC25813U.m32211m(abstractC21205w, e11, list, i10);
                throw null;
            }
        }
        int size3 = list.size();
        if (size3 == 0) {
            return;
        }
        try {
            AbstractC25386l abstractC25386l2 = this.f89346j;
            while (i10 < size3) {
                Object obj3 = list.get(i10);
                if (obj3 == null) {
                    abstractC21205w.m27968h(abstractC16302f);
                } else {
                    Class<?> cls2 = obj3.getClass();
                    AbstractC21194l<Object> abstractC21194lMo31403c2 = abstractC25386l2.mo31403c(cls2);
                    if (abstractC21194lMo31403c2 == null) {
                        if (abstractC21189g.mo253t1()) {
                            abstractC21194lMo31403c2 = m32217p(abstractC25386l2, abstractC21205w.m27934a(cls2, abstractC21189g), abstractC21205w);
                        } else {
                            abstractC21194lMo31403c2 = abstractC21205w.m27973m(cls2, interfaceC21185c);
                            AbstractC25386l abstractC25386lMo31402b2 = abstractC25386l2.mo31402b(cls2, abstractC21194lMo31403c2);
                            if (abstractC25386l2 != abstractC25386lMo31402b2) {
                                this.f89346j = abstractC25386lMo31402b2;
                            }
                        }
                        abstractC25386l2 = this.f89346j;
                    }
                    abstractC21194lMo31403c2.mo27947f(obj3, abstractC16302f, abstractC21205w);
                }
                i10++;
            }
        } catch (Exception e12) {
            AbstractC25813U.m32211m(abstractC21205w, e12, list, i10);
            throw null;
        }
    }
}
