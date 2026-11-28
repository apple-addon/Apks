package p996zd;

import java.util.Collection;
import p013Ad.C0128n;
import p035Bd.C0358g;
import p674hd.InterfaceC18939i;
import p798od.AbstractC21183a;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.InterfaceC21185c;
import p898ud.AbstractC23492g;
import p954xd.InterfaceC25105h;

/* JADX INFO: renamed from: zd.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC25804K<T extends Collection<?>> extends AbstractC25813U<T> implements InterfaceC25105h {

    /* JADX INFO: renamed from: c */
    public final Boolean f89325c;

    public AbstractC25804K(Class<?> cls) {
        super(0, cls);
        this.f89325c = null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    @Override // p954xd.InterfaceC25105h
    /* JADX INFO: renamed from: a */
    public final AbstractC21194l<?> mo31215a(AbstractC21205w abstractC21205w, InterfaceC21185c interfaceC21185c) throws C21191i {
        AbstractC21194l<Object> abstractC21194lMo27984x;
        Object objMo27907c;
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
        AbstractC21194l<Object> abstractC21194lM32209j = AbstractC25813U.m32209j(abstractC21205w, interfaceC21185c, abstractC21194lMo27984x);
        if (abstractC21194lM32209j == null) {
            abstractC21194lM32209j = abstractC21205w.m27973m(String.class, interfaceC21185c);
        }
        if (C0358g.m589m(abstractC21194lM32209j)) {
            return boolM25141b == this.f89325c ? this : mo31397o(interfaceC21185c, boolM25141b);
        }
        return new C25828j(abstractC21205w.m27975o().m302b(null, String.class, C0128n.f434d), true, null, abstractC21194lM32209j);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: d */
    public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
        return ((Collection) obj).size() == 0;
    }

    /* JADX INFO: renamed from: o */
    public abstract AbstractC21194l<?> mo31397o(InterfaceC21185c interfaceC21185c, Boolean bool);

    public AbstractC25804K(AbstractC25804K<?> abstractC25804K, Boolean bool) {
        super(abstractC25804K);
        this.f89325c = bool;
    }
}
