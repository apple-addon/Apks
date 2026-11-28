package p898ud;

import java.io.Serializable;
import p674hd.InterfaceC18939i;
import p674hd.InterfaceC18946p;
import p798od.AbstractC21183a;
import p798od.C21199q;
import p798od.InterfaceC21185c;
import p832qd.AbstractC22801f;
import p832qd.AbstractC22802g;
import p954xd.C25100c;

/* JADX INFO: renamed from: ud.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC23503r implements InterfaceC21185c, Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public final C21199q f78568a;

    /* JADX INFO: renamed from: b */
    public transient InterfaceC18939i.d f78569b;

    public AbstractC23503r(C21199q c21199q) {
        this.f78568a = c21199q == null ? C21199q.f69067k : c21199q;
    }

    @Override // p798od.InterfaceC21185c
    /* JADX INFO: renamed from: b */
    public final InterfaceC18939i.d mo27932b(AbstractC22801f<?> abstractC22801f, Class<?> cls) {
        InterfaceC18939i.d dVar = this.f78569b;
        if (dVar != null) {
            return dVar;
        }
        InterfaceC18939i.d dVarMo29122d = abstractC22801f.mo29122d(cls);
        AbstractC21183a abstractC21183aM29121c = abstractC22801f.m29121c();
        AbstractC23492g abstractC23492gMo27931a = mo27931a();
        InterfaceC18939i.d dVarMo27912h = abstractC23492gMo27931a != null ? abstractC21183aM29121c.mo27912h(abstractC23492gMo27931a) : null;
        if (dVarMo29122d != null) {
            if (dVarMo27912h != null) {
                dVarMo29122d = dVarMo29122d.m25143d(dVarMo27912h);
            }
            dVarMo27912h = dVarMo29122d;
        } else if (dVarMo27912h == null) {
            dVarMo27912h = InterfaceC21185c.f69043J;
        }
        this.f78569b = dVarMo27912h;
        return dVarMo27912h;
    }

    @Override // p798od.InterfaceC21185c
    /* JADX INFO: renamed from: c */
    public final InterfaceC18946p.b mo27933c(AbstractC22801f<?> abstractC22801f, Class<?> cls) {
        AbstractC21183a abstractC21183aM29121c = abstractC22801f.m29121c();
        AbstractC23492g abstractC23492gMo27931a = mo27931a();
        if (abstractC23492gMo27931a == null) {
            AbstractC22802g abstractC22802g = (AbstractC22802g) abstractC22801f;
            abstractC22802g.m29126h(cls).getClass();
            InterfaceC18946p.b bVar = abstractC22802g.f76003h.f75988a;
            if (bVar == null) {
                return null;
            }
            return bVar;
        }
        AbstractC22802g abstractC22802g2 = (AbstractC22802g) abstractC22801f;
        abstractC22802g2.m29126h(abstractC23492gMo27931a.mo24114T0()).getClass();
        abstractC22802g2.m29126h(cls).getClass();
        InterfaceC18946p.b bVar2 = abstractC22802g2.f76003h.f75988a;
        if (bVar2 == null) {
            bVar2 = null;
        }
        InterfaceC18946p.b bVar3 = bVar2 != null ? bVar2 : null;
        InterfaceC18946p.b bVarMo27929y = abstractC21183aM29121c.mo27929y(abstractC23492gMo27931a);
        return bVar3 == null ? bVarMo27929y : bVar3.m25145a(bVarMo27929y);
    }

    public AbstractC23503r(C25100c c25100c) {
        this.f78568a = c25100c.f78568a;
        this.f78569b = c25100c.f78569b;
    }
}
