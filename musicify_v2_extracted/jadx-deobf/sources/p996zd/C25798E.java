package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;
import p674hd.InterfaceC18939i;
import p798od.AbstractC21183a;
import p798od.AbstractC21189g;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.EnumC21204v;
import p798od.InterfaceC21185c;
import p818pd.InterfaceC21625a;
import p898ud.AbstractC23492g;
import p915vd.AbstractC23742d;
import p954xd.AbstractC25104g;
import p976yd.AbstractC25386l;

/* JADX INFO: renamed from: zd.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC21625a
public final class C25798E extends AbstractC25819a<Object[]> {

    /* JADX INFO: renamed from: e */
    public final boolean f89309e;

    /* JADX INFO: renamed from: f */
    public final AbstractC21189g f89310f;

    /* JADX INFO: renamed from: g */
    public final AbstractC23742d f89311g;

    /* JADX INFO: renamed from: h */
    public final AbstractC21194l<Object> f89312h;

    /* JADX INFO: renamed from: j */
    public AbstractC25386l f89313j;

    public C25798E(AbstractC21189g abstractC21189g, boolean z10, AbstractC23742d abstractC23742d, AbstractC21194l<Object> abstractC21194l) {
        super(Object[].class);
        this.f89310f = abstractC21189g;
        this.f89309e = z10;
        this.f89311g = abstractC23742d;
        this.f89313j = AbstractC25386l.b.f87129a;
        this.f89312h = abstractC21194l;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // p996zd.AbstractC25819a, p954xd.InterfaceC25105h
    /* JADX INFO: renamed from: a */
    public final AbstractC21194l<?> mo31215a(AbstractC21205w abstractC21205w, InterfaceC21185c interfaceC21185c) throws C21191i {
        AbstractC21194l<Object> abstractC21194lMo27984x;
        AbstractC21189g abstractC21189g;
        Object objMo27907c;
        AbstractC23742d abstractC23742d = this.f89311g;
        AbstractC23742d abstractC23742dMo30091a = abstractC23742d != null ? abstractC23742d.mo30091a(interfaceC21185c) : abstractC23742d;
        if (interfaceC21185c != null) {
            AbstractC23492g abstractC23492gMo27931a = interfaceC21185c.mo27931a();
            AbstractC21183a abstractC21183aM29121c = abstractC21205w.f69085a.m29121c();
            if (abstractC23492gMo27931a == null || (objMo27907c = abstractC21183aM29121c.mo27907c(abstractC23492gMo27931a)) == null) {
                abstractC21194lMo27984x = null;
            } else {
                abstractC21194lMo27984x = abstractC21205w.mo27984x(abstractC23492gMo27931a, objMo27907c);
            }
        } else {
            abstractC21194lMo27984x = null;
        }
        InterfaceC18939i.d dVarM32210k = AbstractC25813U.m32210k(abstractC21205w, interfaceC21185c, this.f89335a);
        Boolean boolM25141b = dVarM32210k != null ? dVarM32210k.m25141b(InterfaceC18939i.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED) : null;
        AbstractC21194l<Object> abstractC21194l = this.f89312h;
        if (abstractC21194lMo27984x == null) {
            abstractC21194lMo27984x = abstractC21194l;
        }
        AbstractC21194l<Object> abstractC21194lM32209j = AbstractC25813U.m32209j(abstractC21205w, interfaceC21185c, abstractC21194lMo27984x);
        if (abstractC21194lM32209j == null && (abstractC21189g = this.f89310f) != null && this.f89309e && !abstractC21189g.m27940y1()) {
            abstractC21194lM32209j = abstractC21205w.m27974n(abstractC21189g, interfaceC21185c);
        }
        AbstractC21194l<Object> abstractC21194l2 = abstractC21194lM32209j;
        return (this.f89338c == interfaceC21185c && abstractC21194l2 == abstractC21194l && abstractC23742d == abstractC23742dMo30091a && this.f89339d == boolM25141b) ? this : new C25798E(this, interfaceC21185c, abstractC23742dMo30091a, abstractC21194l2, boolM25141b);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: d */
    public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
        return ((Object[]) obj).length == 0;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        if (r0 == java.lang.Boolean.TRUE) goto L10;
     */
    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        Object[] objArr = (Object[]) obj;
        if (objArr.length == 1) {
            Boolean bool = this.f89339d;
            if (bool == null) {
                if (!abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) {
                }
            }
            mo31407r(objArr, abstractC16302f, abstractC21205w);
            return;
        }
        abstractC16302f.mo627e0();
        mo31407r(objArr, abstractC16302f, abstractC21205w);
        abstractC16302f.mo632l();
    }

    @Override // p954xd.AbstractC25104g
    /* JADX INFO: renamed from: o */
    public final AbstractC25104g<?> mo31214o(AbstractC23742d abstractC23742d) {
        return new C25798E(this.f89310f, this.f89309e, abstractC23742d, this.f89312h);
    }

    @Override // p996zd.AbstractC25819a
    /* JADX INFO: renamed from: q */
    public final AbstractC21194l<?> mo31406q(InterfaceC21185c interfaceC21185c, Boolean bool) {
        return new C25798E(this, interfaceC21185c, this.f89311g, this.f89312h, bool);
    }

    @Override // p996zd.AbstractC25819a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void mo31407r(Object[] objArr, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        Object obj;
        Object obj2;
        AbstractC25386l abstractC25386lMo31402b;
        AbstractC21189g abstractC21189g = this.f89310f;
        int length = objArr.length;
        if (length == 0) {
            return;
        }
        AbstractC21194l<Object> abstractC21194l = this.f89312h;
        AbstractC23742d abstractC23742d = this.f89311g;
        int i10 = 0;
        if (abstractC21194l != null) {
            int length2 = objArr.length;
            Object obj3 = null;
            while (i10 < length2) {
                try {
                    obj3 = objArr[i10];
                    if (obj3 == null) {
                        abstractC21205w.m27968h(abstractC16302f);
                    } else if (abstractC23742d == null) {
                        abstractC21194l.mo27947f(obj3, abstractC16302f, abstractC21205w);
                    } else {
                        abstractC21194l.mo27948g(obj3, abstractC16302f, abstractC21205w, abstractC23742d);
                    }
                    i10++;
                } catch (Exception e10) {
                    AbstractC25813U.m32211m(abstractC21205w, e10, obj3, i10);
                    throw null;
                }
            }
            return;
        }
        InterfaceC21185c interfaceC21185c = this.f89338c;
        if (abstractC23742d != null) {
            int length3 = objArr.length;
            try {
                AbstractC25386l abstractC25386l = this.f89313j;
                obj2 = null;
                while (i10 < length3) {
                    try {
                        obj2 = objArr[i10];
                        if (obj2 == null) {
                            abstractC21205w.m27968h(abstractC16302f);
                        } else {
                            Class<?> cls = obj2.getClass();
                            AbstractC21194l<Object> abstractC21194lMo31403c = abstractC25386l.mo31403c(cls);
                            if (abstractC21194lMo31403c == null && abstractC25386l != (abstractC25386lMo31402b = abstractC25386l.mo31402b(cls, (abstractC21194lMo31403c = abstractC21205w.m27973m(cls, interfaceC21185c))))) {
                                this.f89313j = abstractC25386lMo31402b;
                            }
                            abstractC21194lMo31403c.mo27948g(obj2, abstractC16302f, abstractC21205w, abstractC23742d);
                        }
                        i10++;
                    } catch (Exception e11) {
                        e = e11;
                        AbstractC25813U.m32211m(abstractC21205w, e, obj2, i10);
                        throw null;
                    }
                }
            } catch (Exception e12) {
                e = e12;
                obj2 = null;
            }
        } else {
            try {
                AbstractC25386l abstractC25386l2 = this.f89313j;
                obj = null;
                while (i10 < length) {
                    try {
                        obj = objArr[i10];
                        if (obj == null) {
                            abstractC21205w.m27968h(abstractC16302f);
                        } else {
                            Class<?> cls2 = obj.getClass();
                            AbstractC21194l<Object> abstractC21194lMo31403c2 = abstractC25386l2.mo31403c(cls2);
                            if (abstractC21194lMo31403c2 == null) {
                                if (abstractC21189g.mo253t1()) {
                                    AbstractC25386l.d dVarM31401a = abstractC25386l2.m31401a(abstractC21205w.m27934a(cls2, abstractC21189g), abstractC21205w, interfaceC21185c);
                                    AbstractC25386l abstractC25386l3 = dVarM31401a.f87132b;
                                    if (abstractC25386l2 != abstractC25386l3) {
                                        this.f89313j = abstractC25386l3;
                                    }
                                    abstractC21194lMo31403c2 = dVarM31401a.f87131a;
                                } else {
                                    abstractC21194lMo31403c2 = abstractC21205w.m27973m(cls2, interfaceC21185c);
                                    AbstractC25386l abstractC25386lMo31402b2 = abstractC25386l2.mo31402b(cls2, abstractC21194lMo31403c2);
                                    if (abstractC25386l2 != abstractC25386lMo31402b2) {
                                        this.f89313j = abstractC25386lMo31402b2;
                                    }
                                }
                            }
                            abstractC21194lMo31403c2.mo27947f(obj, abstractC16302f, abstractC21205w);
                        }
                        i10++;
                    } catch (Exception e13) {
                        e = e13;
                        AbstractC25813U.m32211m(abstractC21205w, e, obj, i10);
                        throw null;
                    }
                }
            } catch (Exception e14) {
                e = e14;
                obj = null;
            }
        }
    }

    public C25798E(C25798E c25798e, InterfaceC21185c interfaceC21185c, AbstractC23742d abstractC23742d, AbstractC21194l<?> abstractC21194l, Boolean bool) {
        super(c25798e, interfaceC21185c, bool);
        this.f89310f = c25798e.f89310f;
        this.f89311g = abstractC23742d;
        this.f89309e = c25798e.f89309e;
        this.f89313j = AbstractC25386l.b.f87129a;
        this.f89312h = abstractC21194l;
    }
}
