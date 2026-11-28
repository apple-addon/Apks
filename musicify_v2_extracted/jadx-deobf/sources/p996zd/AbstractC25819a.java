package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.EnumC16307k;
import java.io.IOException;
import md.C20652a;
import p674hd.InterfaceC18939i;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.EnumC21204v;
import p798od.InterfaceC21185c;
import p915vd.AbstractC23742d;
import p954xd.AbstractC25104g;
import p954xd.InterfaceC25105h;

/* JADX INFO: renamed from: zd.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC25819a<T> extends AbstractC25104g<T> implements InterfaceC25105h {

    /* JADX INFO: renamed from: c */
    public final InterfaceC21185c f89338c;

    /* JADX INFO: renamed from: d */
    public final Boolean f89339d;

    public AbstractC25819a(Class<T> cls) {
        super(cls);
        this.f89338c = null;
        this.f89339d = null;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC21194l<?> mo31215a(AbstractC21205w abstractC21205w, InterfaceC21185c interfaceC21185c) throws C21191i {
        InterfaceC18939i.d dVarM32210k;
        Boolean boolM25141b;
        return (interfaceC21185c == null || (dVarM32210k = AbstractC25813U.m32210k(abstractC21205w, interfaceC21185c, this.f89335a)) == null || (boolM25141b = dVarM32210k.m25141b(InterfaceC18939i.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) == this.f89339d) ? this : mo31406q(interfaceC21185c, boolM25141b);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: g */
    public final void mo27948g(T t9, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        abstractC16302f.mo20139h(t9);
        C20652a c20652aMo30095e = abstractC23742d.mo30095e(abstractC16302f, abstractC23742d.m30094d(t9, EnumC16307k.START_ARRAY));
        mo31407r(t9, abstractC16302f, abstractC21205w);
        abstractC23742d.mo30096f(abstractC16302f, c20652aMo30095e);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m32216p(AbstractC21205w abstractC21205w) {
        Boolean bool = this.f89339d;
        if (bool != null) {
            return bool.booleanValue();
        }
        return abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED);
    }

    /* JADX INFO: renamed from: q */
    public abstract AbstractC21194l<?> mo31406q(InterfaceC21185c interfaceC21185c, Boolean bool);

    /* JADX INFO: renamed from: r */
    public abstract void mo31407r(T t9, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException;

    public AbstractC25819a(AbstractC25819a<?> abstractC25819a, InterfaceC21185c interfaceC21185c, Boolean bool) {
        super(0, abstractC25819a.f89335a);
        this.f89338c = interfaceC21185c;
        this.f89339d = bool;
    }
}
