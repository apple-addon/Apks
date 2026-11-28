package p954xd;

import com.fasterxml.jackson.core.AbstractC16302f;
import p715jd.C19501e;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p915vd.AbstractC23742d;
import p976yd.AbstractC25386l;

/* JADX INFO: renamed from: xd.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC25111n extends C25100c {
    private static final long serialVersionUID = 1;

    @Override // p954xd.C25100c
    /* JADX INFO: renamed from: i */
    public final void mo31202i(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws Exception {
        Object objMo31227l = mo31227l(abstractC21205w);
        if (objMo31227l == null) {
            AbstractC21194l<Object> abstractC21194l = this.f85656x;
            if (abstractC21194l != null) {
                abstractC21194l.mo27947f(null, abstractC16302f, abstractC21205w);
                return;
            } else {
                abstractC16302f.mo638p();
                return;
            }
        }
        AbstractC21194l<Object> abstractC21194lMo31197d = this.f85655l;
        if (abstractC21194lMo31197d == null) {
            Class<?> cls = objMo31227l.getClass();
            AbstractC25386l abstractC25386l = this.f85642H;
            AbstractC21194l<Object> abstractC21194lMo31403c = abstractC25386l.mo31403c(cls);
            abstractC21194lMo31197d = abstractC21194lMo31403c == null ? mo31197d(abstractC25386l, cls, abstractC21205w) : abstractC21194lMo31403c;
        }
        Object obj2 = this.f85644M;
        if (obj2 != null) {
            if (C25100c.f85641U == obj2) {
                if (abstractC21194lMo31197d.mo27945d(objMo31227l, abstractC21205w)) {
                    m31204k(abstractC16302f, abstractC21205w);
                    return;
                }
            } else if (obj2.equals(objMo31227l)) {
                m31204k(abstractC16302f, abstractC21205w);
                return;
            }
        }
        if (objMo31227l == obj) {
            m31198e(abstractC21205w, abstractC21194lMo31197d);
        }
        AbstractC23742d abstractC23742d = this.f85657y;
        if (abstractC23742d == null) {
            abstractC21194lMo31197d.mo27947f(objMo31227l, abstractC16302f, abstractC21205w);
        } else {
            abstractC21194lMo31197d.mo27948g(objMo31227l, abstractC16302f, abstractC21205w, abstractC23742d);
        }
    }

    @Override // p954xd.C25100c
    /* JADX INFO: renamed from: j */
    public final void mo31203j(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws Exception {
        Object objMo31227l = mo31227l(abstractC21205w);
        C19501e c19501e = this.f85647c;
        if (objMo31227l == null) {
            if (this.f85656x != null) {
                abstractC16302f.mo636o(c19501e);
                this.f85656x.mo27947f(null, abstractC16302f, abstractC21205w);
                return;
            }
            return;
        }
        AbstractC21194l<Object> abstractC21194lMo31197d = this.f85655l;
        if (abstractC21194lMo31197d == null) {
            Class<?> cls = objMo31227l.getClass();
            AbstractC25386l abstractC25386l = this.f85642H;
            AbstractC21194l<Object> abstractC21194lMo31403c = abstractC25386l.mo31403c(cls);
            abstractC21194lMo31197d = abstractC21194lMo31403c == null ? mo31197d(abstractC25386l, cls, abstractC21205w) : abstractC21194lMo31403c;
        }
        Object obj2 = this.f85644M;
        if (obj2 != null) {
            if (C25100c.f85641U == obj2) {
                if (abstractC21194lMo31197d.mo27945d(objMo31227l, abstractC21205w)) {
                    return;
                }
            } else if (obj2.equals(objMo31227l)) {
                return;
            }
        }
        if (objMo31227l == obj) {
            m31198e(abstractC21205w, abstractC21194lMo31197d);
        }
        abstractC16302f.mo636o(c19501e);
        AbstractC23742d abstractC23742d = this.f85657y;
        if (abstractC23742d == null) {
            abstractC21194lMo31197d.mo27947f(objMo31227l, abstractC16302f, abstractC21205w);
        } else {
            abstractC21194lMo31197d.mo27948g(objMo31227l, abstractC16302f, abstractC21205w, abstractC23742d);
        }
    }

    /* JADX INFO: renamed from: l */
    public abstract Object mo31227l(AbstractC21205w abstractC21205w) throws Exception;

    /* JADX INFO: renamed from: m */
    public abstract AbstractC25111n mo31228m();
}
