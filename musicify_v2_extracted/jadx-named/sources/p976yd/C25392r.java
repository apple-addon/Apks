package p976yd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.lang.reflect.Method;
import p035Bd.AbstractC0365n;
import p715jd.C19501e;
import p798od.AbstractC21189g;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p915vd.AbstractC23742d;
import p954xd.C25100c;

/* JADX INFO: renamed from: yd.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25392r extends C25100c {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: V */
    public final AbstractC0365n f87149V;

    public C25392r(C25392r c25392r, AbstractC0365n.a aVar, C19501e c19501e) {
        super(c25392r, c19501e);
        this.f87149V = aVar;
    }

    @Override // p954xd.C25100c
    /* JADX INFO: renamed from: d */
    public final AbstractC21194l<Object> mo31197d(AbstractC25386l abstractC25386l, Class<?> cls, AbstractC21205w abstractC21205w) throws C21191i {
        AbstractC21189g abstractC21189g = this.f85651g;
        AbstractC21194l<Object> abstractC21194lM27974n = abstractC21189g != null ? abstractC21205w.m27974n(abstractC21205w.m27934a(cls, abstractC21189g), this) : abstractC21205w.m27973m(cls, this);
        boolean zMo27946e = abstractC21194lM27974n.mo27946e();
        AbstractC0365n aVar = this.f87149V;
        if (zMo27946e && (abstractC21194lM27974n instanceof C25393s)) {
            aVar = new AbstractC0365n.a(aVar, ((C25393s) abstractC21194lM27974n).f87150x);
        }
        AbstractC21194l<Object> abstractC21194lMo27949h = abstractC21194lM27974n.mo27949h(aVar);
        this.f85642H = this.f85642H.mo31402b(cls, abstractC21194lMo27949h);
        return abstractC21194lMo27949h;
    }

    @Override // p954xd.C25100c
    /* JADX INFO: renamed from: g */
    public final void mo31200g(AbstractC21194l<Object> abstractC21194l) {
        if (abstractC21194l != null) {
            boolean zMo27946e = abstractC21194l.mo27946e();
            AbstractC0365n aVar = this.f87149V;
            if (zMo27946e && (abstractC21194l instanceof C25393s)) {
                aVar = new AbstractC0365n.a(aVar, ((C25393s) abstractC21194l).f87150x);
            }
            abstractC21194l = abstractC21194l.mo27949h(aVar);
        }
        super.mo31200g(abstractC21194l);
    }

    @Override // p954xd.C25100c
    /* JADX INFO: renamed from: h */
    public final C25100c mo31201h(AbstractC0365n abstractC0365n) {
        return new C25392r(this, new AbstractC0365n.a(abstractC0365n, this.f87149V), new C19501e(abstractC0365n.mo601a(this.f85647c.f62695a)));
    }

    @Override // p954xd.C25100c
    /* JADX INFO: renamed from: j */
    public final void mo31203j(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws Exception {
        Method method = this.f85653j;
        Object objInvoke = method == null ? this.f85654k.get(obj) : method.invoke(obj, null);
        if (objInvoke == null) {
            return;
        }
        AbstractC21194l<Object> abstractC21194lMo31197d = this.f85655l;
        if (abstractC21194lMo31197d == null) {
            Class<?> cls = objInvoke.getClass();
            AbstractC25386l abstractC25386l = this.f85642H;
            AbstractC21194l<Object> abstractC21194lMo31403c = abstractC25386l.mo31403c(cls);
            abstractC21194lMo31197d = abstractC21194lMo31403c == null ? mo31197d(abstractC25386l, cls, abstractC21205w) : abstractC21194lMo31403c;
        }
        Object obj2 = this.f85644M;
        if (obj2 != null) {
            if (C25100c.f85641U == obj2) {
                if (abstractC21194lMo31197d.mo27945d(objInvoke, abstractC21205w)) {
                    return;
                }
            } else if (obj2.equals(objInvoke)) {
                return;
            }
        }
        if (objInvoke == obj) {
            m31198e(abstractC21205w, abstractC21194lMo31197d);
        }
        if (!abstractC21194lMo31197d.mo27946e()) {
            abstractC16302f.mo636o(this.f85647c);
        }
        AbstractC23742d abstractC23742d = this.f85657y;
        if (abstractC23742d == null) {
            abstractC21194lMo31197d.mo27947f(objInvoke, abstractC16302f, abstractC21205w);
        } else {
            abstractC21194lMo31197d.mo27948g(objInvoke, abstractC16302f, abstractC21205w, abstractC23742d);
        }
    }

    public C25392r(C25100c c25100c, AbstractC0365n abstractC0365n) {
        super(c25100c, c25100c.f85647c);
        this.f87149V = abstractC0365n;
    }
}
