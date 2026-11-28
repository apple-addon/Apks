package p954xd;

import com.fasterxml.jackson.core.AbstractC16302f;
import ge.C18720A;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import p035Bd.AbstractC0365n;
import p035Bd.C0358g;
import p035Bd.InterfaceC0352a;
import p196J4.C2802w1;
import p674hd.InterfaceC18946p;
import p715jd.C19501e;
import p798od.AbstractC21189g;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.C21199q;
import p798od.C21200r;
import p798od.EnumC21204v;
import p818pd.InterfaceC21625a;
import p898ud.AbstractC23492g;
import p898ud.AbstractC23501p;
import p898ud.C23490e;
import p898ud.C23493h;
import p915vd.AbstractC23742d;
import p976yd.AbstractC25386l;
import p996zd.AbstractC25822d;

/* JADX INFO: renamed from: xd.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC21625a
public class C25100c extends AbstractC25108k {

    /* JADX INFO: renamed from: U */
    public static final InterfaceC18946p.a f85641U = InterfaceC18946p.a.NON_EMPTY;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: H */
    public transient AbstractC25386l f85642H;

    /* JADX INFO: renamed from: L */
    public final boolean f85643L;

    /* JADX INFO: renamed from: M */
    public final Object f85644M;

    /* JADX INFO: renamed from: Q */
    public final Class<?>[] f85645Q;

    /* JADX INFO: renamed from: T */
    public final transient HashMap<Object, Object> f85646T;

    /* JADX INFO: renamed from: c */
    public final C19501e f85647c;

    /* JADX INFO: renamed from: d */
    public final C21200r f85648d;

    /* JADX INFO: renamed from: e */
    public final AbstractC21189g f85649e;

    /* JADX INFO: renamed from: f */
    public final AbstractC21189g f85650f;

    /* JADX INFO: renamed from: g */
    public AbstractC21189g f85651g;

    /* JADX INFO: renamed from: h */
    public final AbstractC23492g f85652h;

    /* JADX INFO: renamed from: j */
    public transient Method f85653j;

    /* JADX INFO: renamed from: k */
    public transient Field f85654k;

    /* JADX INFO: renamed from: l */
    public AbstractC21194l<Object> f85655l;

    /* JADX INFO: renamed from: x */
    public AbstractC21194l<Object> f85656x;

    /* JADX INFO: renamed from: y */
    public AbstractC23742d f85657y;

    public C25100c(AbstractC23501p abstractC23501p, AbstractC23492g abstractC23492g, InterfaceC0352a interfaceC0352a, AbstractC21189g abstractC21189g, AbstractC21194l<?> abstractC21194l, AbstractC23742d abstractC23742d, AbstractC21189g abstractC21189g2, boolean z10, Object obj, Class<?>[] clsArr) {
        super(abstractC23501p.mo607s());
        this.f85652h = abstractC23492g;
        this.f85647c = new C19501e(abstractC23501p.mo608t());
        abstractC23501p.mo611w();
        this.f85648d = null;
        this.f85649e = abstractC21189g;
        this.f85655l = abstractC21194l;
        this.f85642H = abstractC21194l == null ? AbstractC25386l.b.f87129a : null;
        this.f85657y = abstractC23742d;
        this.f85650f = abstractC21189g2;
        if (abstractC23492g instanceof C23490e) {
            this.f85653j = null;
            this.f85654k = ((C23490e) abstractC23492g).f78513d;
        } else if (abstractC23492g instanceof C23493h) {
            this.f85653j = ((C23493h) abstractC23492g).f78524e;
            this.f85654k = null;
        } else {
            this.f85653j = null;
            this.f85654k = null;
        }
        this.f85643L = z10;
        this.f85644M = obj;
        this.f85656x = null;
        this.f85645Q = clsArr;
    }

    @Override // p798od.InterfaceC21185c
    /* JADX INFO: renamed from: a */
    public final AbstractC23492g mo27931a() {
        return this.f85652h;
    }

    /* JADX INFO: renamed from: d */
    public AbstractC21194l<Object> mo31197d(AbstractC25386l abstractC25386l, Class<?> cls, AbstractC21205w abstractC21205w) throws C21191i {
        AbstractC21194l<?> abstractC21194lM27977q;
        AbstractC25386l.d dVar;
        AbstractC21189g abstractC21189g = this.f85651g;
        if (abstractC21189g != null) {
            AbstractC21189g abstractC21189gM27934a = abstractC21205w.m27934a(cls, abstractC21189g);
            abstractC25386l.getClass();
            AbstractC21194l<Object> abstractC21194lM27971k = abstractC21205w.m27971k(abstractC21189gM27934a, this);
            dVar = new AbstractC25386l.d(abstractC21194lM27971k, abstractC25386l.mo31402b(abstractC21189gM27934a.f69047b, abstractC21194lM27971k));
        } else {
            abstractC25386l.getClass();
            AbstractC21194l abstractC21194lM31404a = abstractC21205w.f69092h.m31404a(cls);
            if (abstractC21194lM31404a != null) {
                abstractC21194lM27977q = abstractC21205w.m27977q(abstractC21194lM31404a, this);
            } else {
                C18720A c18720a = abstractC21205w.f69087c;
                AbstractC21194l abstractC21194lM24838a = c18720a.m24838a(cls);
                if (abstractC21194lM24838a == null) {
                    abstractC21194lM31404a = c18720a.m24839b(abstractC21205w.f69085a.m29120b(cls));
                    if (abstractC21194lM31404a == null && (abstractC21194lM31404a = abstractC21205w.m27964d(cls)) == null) {
                        abstractC21194lM27977q = abstractC21205w.m27976p(cls);
                    }
                } else {
                    abstractC21194lM31404a = abstractC21194lM24838a;
                }
                abstractC21194lM27977q = abstractC21205w.m27977q(abstractC21194lM31404a, this);
            }
            dVar = new AbstractC25386l.d(abstractC21194lM27977q, abstractC25386l.mo31402b(cls, abstractC21194lM27977q));
        }
        AbstractC25386l abstractC25386l2 = dVar.f87132b;
        if (abstractC25386l != abstractC25386l2) {
            this.f85642H = abstractC25386l2;
        }
        return dVar.f87131a;
    }

    /* JADX INFO: renamed from: e */
    public final void m31198e(AbstractC21205w abstractC21205w, AbstractC21194l abstractC21194l) throws C21191i {
        if (abstractC21205w.f69085a.m27962j(EnumC21204v.FAIL_ON_SELF_REFERENCES) && !abstractC21194l.mo27950i() && (abstractC21194l instanceof AbstractC25822d)) {
            abstractC21205w.m27981u("Direct self-reference leading to cycle");
            throw null;
        }
    }

    /* JADX INFO: renamed from: f */
    public void mo31199f(AbstractC21194l<Object> abstractC21194l) {
        AbstractC21194l<Object> abstractC21194l2 = this.f85656x;
        if (abstractC21194l2 != null && abstractC21194l2 != abstractC21194l) {
            throw new IllegalStateException(C2802w1.m4655d("Cannot override _nullSerializer: had a ", C0358g.m580d(this.f85656x), ", trying to set to ", C0358g.m580d(abstractC21194l)));
        }
        this.f85656x = abstractC21194l;
    }

    /* JADX INFO: renamed from: g */
    public void mo31200g(AbstractC21194l<Object> abstractC21194l) {
        AbstractC21194l<Object> abstractC21194l2 = this.f85655l;
        if (abstractC21194l2 != null && abstractC21194l2 != abstractC21194l) {
            throw new IllegalStateException(C2802w1.m4655d("Cannot override _serializer: had a ", C0358g.m580d(this.f85655l), ", trying to set to ", C0358g.m580d(abstractC21194l)));
        }
        this.f85655l = abstractC21194l;
    }

    /* JADX INFO: renamed from: h */
    public C25100c mo31201h(AbstractC0365n abstractC0365n) {
        C19501e c19501e = this.f85647c;
        String strMo601a = abstractC0365n.mo601a(c19501e.f62695a);
        return strMo601a.equals(c19501e.f62695a) ? this : new C25100c(this, C21200r.m27953a(strMo601a));
    }

    /* JADX INFO: renamed from: i */
    public void mo31202i(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws Exception {
        Method method = this.f85653j;
        Object objInvoke = method == null ? this.f85654k.get(obj) : method.invoke(obj, null);
        if (objInvoke == null) {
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
            Class<?> cls = objInvoke.getClass();
            AbstractC25386l abstractC25386l = this.f85642H;
            AbstractC21194l<Object> abstractC21194lMo31403c = abstractC25386l.mo31403c(cls);
            abstractC21194lMo31197d = abstractC21194lMo31403c == null ? mo31197d(abstractC25386l, cls, abstractC21205w) : abstractC21194lMo31403c;
        }
        Object obj2 = this.f85644M;
        if (obj2 != null) {
            if (f85641U == obj2) {
                if (abstractC21194lMo31197d.mo27945d(objInvoke, abstractC21205w)) {
                    m31204k(abstractC16302f, abstractC21205w);
                    return;
                }
            } else if (obj2.equals(objInvoke)) {
                m31204k(abstractC16302f, abstractC21205w);
                return;
            }
        }
        if (objInvoke == obj) {
            m31198e(abstractC21205w, abstractC21194lMo31197d);
        }
        AbstractC23742d abstractC23742d = this.f85657y;
        if (abstractC23742d == null) {
            abstractC21194lMo31197d.mo27947f(objInvoke, abstractC16302f, abstractC21205w);
        } else {
            abstractC21194lMo31197d.mo27948g(objInvoke, abstractC16302f, abstractC21205w, abstractC23742d);
        }
    }

    /* JADX INFO: renamed from: j */
    public void mo31203j(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws Exception {
        Method method = this.f85653j;
        Object objInvoke = method == null ? this.f85654k.get(obj) : method.invoke(obj, null);
        C19501e c19501e = this.f85647c;
        if (objInvoke == null) {
            if (this.f85656x != null) {
                abstractC16302f.mo636o(c19501e);
                this.f85656x.mo27947f(null, abstractC16302f, abstractC21205w);
                return;
            }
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
            if (f85641U == obj2) {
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
        abstractC16302f.mo636o(c19501e);
        AbstractC23742d abstractC23742d = this.f85657y;
        if (abstractC23742d == null) {
            abstractC21194lMo31197d.mo27947f(objInvoke, abstractC16302f, abstractC21205w);
        } else {
            abstractC21194lMo31197d.mo27948g(objInvoke, abstractC16302f, abstractC21205w, abstractC23742d);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m31204k(AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws Exception {
        AbstractC21194l<Object> abstractC21194l = this.f85656x;
        if (abstractC21194l != null) {
            abstractC21194l.mo27947f(null, abstractC16302f, abstractC21205w);
        } else {
            abstractC16302f.mo638p();
        }
    }

    public Object readResolve() {
        AbstractC23492g abstractC23492g = this.f85652h;
        if (abstractC23492g instanceof C23490e) {
            this.f85653j = null;
            this.f85654k = (Field) abstractC23492g.mo29752j1();
        } else if (abstractC23492g instanceof C23493h) {
            this.f85653j = (Method) abstractC23492g.mo29752j1();
            this.f85654k = null;
        }
        if (this.f85655l == null) {
            this.f85642H = AbstractC25386l.b.f87129a;
        }
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("property '");
        sb2.append(this.f85647c.f62695a);
        sb2.append("' (");
        if (this.f85653j != null) {
            sb2.append("via method ");
            sb2.append(this.f85653j.getDeclaringClass().getName());
            sb2.append("#");
            sb2.append(this.f85653j.getName());
        } else if (this.f85654k != null) {
            sb2.append("field \"");
            sb2.append(this.f85654k.getDeclaringClass().getName());
            sb2.append("#");
            sb2.append(this.f85654k.getName());
        } else {
            sb2.append("virtual");
        }
        AbstractC21194l<Object> abstractC21194l = this.f85655l;
        if (abstractC21194l == null) {
            sb2.append(", no static serializer");
        } else {
            sb2.append(", static serializer of type ".concat(abstractC21194l.getClass().getName()));
        }
        sb2.append(')');
        return sb2.toString();
    }

    public C25100c(C25100c c25100c, C19501e c19501e) {
        super(c25100c);
        this.f85647c = c19501e;
        this.f85648d = c25100c.f85648d;
        this.f85652h = c25100c.f85652h;
        this.f85649e = c25100c.f85649e;
        this.f85653j = c25100c.f85653j;
        this.f85654k = c25100c.f85654k;
        this.f85655l = c25100c.f85655l;
        this.f85656x = c25100c.f85656x;
        if (c25100c.f85646T != null) {
            this.f85646T = new HashMap<>(c25100c.f85646T);
        }
        this.f85650f = c25100c.f85650f;
        this.f85642H = c25100c.f85642H;
        this.f85643L = c25100c.f85643L;
        this.f85644M = c25100c.f85644M;
        this.f85645Q = c25100c.f85645Q;
        this.f85657y = c25100c.f85657y;
        this.f85651g = c25100c.f85651g;
    }

    public C25100c(C25100c c25100c, C21200r c21200r) {
        super(c25100c);
        this.f85647c = new C19501e(c21200r.f69077a);
        this.f85648d = c25100c.f85648d;
        this.f85649e = c25100c.f85649e;
        this.f85652h = c25100c.f85652h;
        this.f85653j = c25100c.f85653j;
        this.f85654k = c25100c.f85654k;
        this.f85655l = c25100c.f85655l;
        this.f85656x = c25100c.f85656x;
        if (c25100c.f85646T != null) {
            this.f85646T = new HashMap<>(c25100c.f85646T);
        }
        this.f85650f = c25100c.f85650f;
        this.f85642H = c25100c.f85642H;
        this.f85643L = c25100c.f85643L;
        this.f85644M = c25100c.f85644M;
        this.f85645Q = c25100c.f85645Q;
        this.f85657y = c25100c.f85657y;
        this.f85651g = c25100c.f85651g;
    }

    public C25100c() {
        super(C21199q.f69067k);
        this.f85652h = null;
        this.f85647c = null;
        this.f85648d = null;
        this.f85645Q = null;
        this.f85649e = null;
        this.f85655l = null;
        this.f85642H = null;
        this.f85657y = null;
        this.f85650f = null;
        this.f85653j = null;
        this.f85654k = null;
        this.f85643L = false;
        this.f85644M = null;
        this.f85656x = null;
    }

    public C25100c(C25100c c25100c) {
        this(c25100c, c25100c.f85647c);
    }
}
