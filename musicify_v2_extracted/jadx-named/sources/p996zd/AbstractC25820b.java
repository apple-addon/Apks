package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.EnumC16307k;
import java.io.IOException;
import java.lang.reflect.Modifier;
import md.C20652a;
import p674hd.InterfaceC18939i;
import p798od.AbstractC21183a;
import p798od.AbstractC21189g;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.InterfaceC21185c;
import p898ud.AbstractC23492g;
import p915vd.AbstractC23742d;
import p954xd.AbstractC25104g;
import p954xd.InterfaceC25105h;
import p976yd.AbstractC25386l;

/* JADX INFO: renamed from: zd.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC25820b<T> extends AbstractC25104g<T> implements InterfaceC25105h {

    /* JADX INFO: renamed from: c */
    public final AbstractC21189g f89340c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21185c f89341d;

    /* JADX INFO: renamed from: e */
    public final boolean f89342e;

    /* JADX INFO: renamed from: f */
    public final Boolean f89343f;

    /* JADX INFO: renamed from: g */
    public final AbstractC23742d f89344g;

    /* JADX INFO: renamed from: h */
    public final AbstractC21194l<Object> f89345h;

    /* JADX INFO: renamed from: j */
    public AbstractC25386l f89346j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC25820b(Class<?> cls, AbstractC21189g abstractC21189g, boolean z10, AbstractC23742d abstractC23742d, AbstractC21194l<Object> abstractC21194l) {
        super(0, cls);
        boolean z11 = false;
        this.f89340c = abstractC21189g;
        if (z10 || (abstractC21189g != null && Modifier.isFinal(abstractC21189g.f69047b.getModifiers()))) {
            z11 = true;
        }
        this.f89342e = z11;
        this.f89344g = abstractC23742d;
        this.f89341d = null;
        this.f89345h = abstractC21194l;
        this.f89346j = AbstractC25386l.b.f87129a;
        this.f89343f = null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    @Override // p954xd.InterfaceC25105h
    /* JADX INFO: renamed from: a */
    public final AbstractC21194l<?> mo31215a(AbstractC21205w abstractC21205w, InterfaceC21185c interfaceC21185c) throws C21191i {
        AbstractC21194l<Object> abstractC21194lMo27984x;
        AbstractC21189g abstractC21189g;
        Object objMo27907c;
        AbstractC23742d abstractC23742d = this.f89344g;
        AbstractC23742d abstractC23742dMo30091a = abstractC23742d != null ? abstractC23742d.mo30091a(interfaceC21185c) : abstractC23742d;
        if (interfaceC21185c != null) {
            AbstractC21183a abstractC21183aM29121c = abstractC21205w.f69085a.m29121c();
            AbstractC23492g abstractC23492gMo27931a = interfaceC21185c.mo27931a();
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
        AbstractC21194l<Object> abstractC21194l = this.f89345h;
        if (abstractC21194lMo27984x == null) {
            abstractC21194lMo27984x = abstractC21194l;
        }
        AbstractC21194l<Object> abstractC21194lM32209j = AbstractC25813U.m32209j(abstractC21205w, interfaceC21185c, abstractC21194lMo27984x);
        if (abstractC21194lM32209j == null && (abstractC21189g = this.f89340c) != null && this.f89342e && !abstractC21189g.m27940y1()) {
            abstractC21194lM32209j = abstractC21205w.m27974n(abstractC21189g, interfaceC21185c);
        }
        return (abstractC21194lM32209j == abstractC21194l && interfaceC21185c == this.f89341d && abstractC23742d == abstractC23742dMo30091a && this.f89343f == boolM25141b) ? this : mo31394r(interfaceC21185c, abstractC23742dMo30091a, abstractC21194lM32209j, boolM25141b);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: g */
    public final void mo27948g(T t9, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        abstractC16302f.mo20139h(t9);
        C20652a c20652aMo30095e = abstractC23742d.mo30095e(abstractC16302f, abstractC23742d.m30094d(t9, EnumC16307k.START_ARRAY));
        mo31393q(t9, abstractC16302f, abstractC21205w);
        abstractC23742d.mo30096f(abstractC16302f, c20652aMo30095e);
    }

    /* JADX INFO: renamed from: p */
    public final AbstractC21194l<Object> m32217p(AbstractC25386l abstractC25386l, AbstractC21189g abstractC21189g, AbstractC21205w abstractC21205w) throws C21191i {
        AbstractC25386l.d dVarM31401a = abstractC25386l.m31401a(abstractC21189g, abstractC21205w, this.f89341d);
        AbstractC25386l abstractC25386l2 = dVarM31401a.f87132b;
        if (abstractC25386l != abstractC25386l2) {
            this.f89346j = abstractC25386l2;
        }
        return dVarM31401a.f87131a;
    }

    /* JADX INFO: renamed from: q */
    public abstract void mo31393q(T t9, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException;

    /* JADX INFO: renamed from: r */
    public abstract AbstractC25820b<T> mo31394r(InterfaceC21185c interfaceC21185c, AbstractC23742d abstractC23742d, AbstractC21194l<?> abstractC21194l, Boolean bool);

    public AbstractC25820b(AbstractC25820b<?> abstractC25820b, InterfaceC21185c interfaceC21185c, AbstractC23742d abstractC23742d, AbstractC21194l<?> abstractC21194l, Boolean bool) {
        super(0, abstractC25820b.f89335a);
        this.f89340c = abstractC25820b.f89340c;
        this.f89342e = abstractC25820b.f89342e;
        this.f89344g = abstractC23742d;
        this.f89341d = interfaceC21185c;
        this.f89345h = abstractC21194l;
        this.f89346j = AbstractC25386l.b.f87129a;
        this.f89343f = bool;
    }
}
