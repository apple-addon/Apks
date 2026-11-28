package p954xd;

import de.AbstractC18125f;
import id.AbstractC19141a;
import java.io.IOException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import p006A6.C0087m;
import p013Ad.C0116b;
import p013Ad.C0128n;
import p035Bd.C0358g;
import p035Bd.C0361j;
import p035Bd.C0367p;
import p674hd.AbstractC18925G;
import p715jd.C19501e;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.C21200r;
import p798od.C21203u;
import p798od.EnumC21196n;
import p798od.EnumC21204v;
import p976yd.C25394t;
import sd.C23186a;

/* JADX INFO: renamed from: xd.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC25106i extends AbstractC21205w implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: H */
    public transient ArrayList<AbstractC18925G<?>> f85668H;

    /* JADX INFO: renamed from: L */
    public transient AbstractC19141a f85669L;

    /* JADX INFO: renamed from: y */
    public transient AbstractMap f85670y;

    /* JADX INFO: renamed from: xd.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25106i {
        private static final long serialVersionUID = 1;
    }

    /* JADX INFO: renamed from: y */
    public static IOException m31216y(AbstractC19141a abstractC19141a, Exception exc) {
        if (exc instanceof IOException) {
            return (IOException) exc;
        }
        String strM582f = C0358g.m582f(exc);
        if (strM582f == null) {
            strM582f = "[no message for " + exc.getClass().getName() + "]";
        }
        return new C21191i(abstractC19141a, strM582f, exc);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    @Override // p798od.AbstractC21205w
    /* JADX INFO: renamed from: j */
    public final C25394t mo27970j(Object obj, AbstractC18925G<?> abstractC18925G) {
        AbstractC18925G<?> abstractC18925GMo25137e;
        AbstractMap abstractMap = this.f85670y;
        if (abstractMap == null) {
            this.f85670y = this.f69085a.m27962j(EnumC21204v.USE_EQUALITY_FOR_OBJECT_ID) ? new HashMap() : new IdentityHashMap();
        } else {
            C25394t c25394t = (C25394t) abstractMap.get(obj);
            if (c25394t != null) {
                return c25394t;
            }
        }
        ArrayList<AbstractC18925G<?>> arrayList = this.f85668H;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 < size) {
                    abstractC18925GMo25137e = this.f85668H.get(i10);
                    if (abstractC18925GMo25137e.mo25133a(abstractC18925G)) {
                        break;
                    }
                    i10++;
                }
            }
            if (abstractC18925GMo25137e == null) {
                abstractC18925GMo25137e = abstractC18925G.mo25137e();
                this.f85668H.add(abstractC18925GMo25137e);
            }
            C25394t c25394t2 = new C25394t(abstractC18925GMo25137e);
            this.f85670y.put(obj, c25394t2);
            return c25394t2;
        }
        this.f85668H = new ArrayList<>(8);
        abstractC18925GMo25137e = null;
        if (abstractC18925GMo25137e == null) {
            abstractC18925GMo25137e = abstractC18925G.mo25137e();
            this.f85668H.add(abstractC18925GMo25137e);
        }
        C25394t c25394t3 = new C25394t(abstractC18925GMo25137e);
        this.f85670y.put(obj, c25394t3);
        return c25394t3;
    }

    @Override // p798od.AbstractC21205w
    /* JADX INFO: renamed from: s */
    public final Object mo27979s(Class cls) {
        if (cls == null) {
            return null;
        }
        C21203u c21203u = this.f69085a;
        c21203u.m29123e();
        return C0358g.m581e(cls, c21203u.m29125g(EnumC21196n.CAN_OVERRIDE_ACCESS_MODIFIERS));
    }

    @Override // p798od.AbstractC21205w
    /* JADX INFO: renamed from: t */
    public final boolean mo27980t(Object obj) throws C21191i {
        try {
            return obj.equals(null);
        } catch (Throwable th2) {
            String name = obj.getClass().getName();
            String name2 = th2.getClass().getName();
            String strM582f = C0358g.m582f(th2);
            StringBuilder sbM226b = C0087m.m226b("Problem determining whether filter of type '", name, "' should filter out `null` values: (", name2, ") ");
            sbM226b.append(strM582f);
            String string = sbM226b.toString();
            Class<?> cls = obj.getClass();
            AbstractC19141a abstractC19141a = this.f85669L;
            m27975o().m302b(null, cls, C0128n.f434d);
            C23186a c23186a = new C23186a(abstractC19141a, string);
            c23186a.initCause(th2);
            throw c23186a;
        }
    }

    @Override // p798od.AbstractC21205w
    /* JADX INFO: renamed from: x */
    public final AbstractC21194l<Object> mo27984x(AbstractC18125f abstractC18125f, Object obj) throws C21191i {
        AbstractC21194l<Object> abstractC21194l;
        if (obj instanceof AbstractC21194l) {
            abstractC21194l = (AbstractC21194l) obj;
        } else {
            if (!(obj instanceof Class)) {
                abstractC18125f.mo24115V0();
                m27981u("AnnotationIntrospector returned serializer definition of type " + obj.getClass().getName() + "; expected type JsonSerializer or Class<JsonSerializer> instead");
                throw null;
            }
            Class cls = (Class) obj;
            if (cls == AbstractC21194l.a.class || C0358g.m588l(cls)) {
                return null;
            }
            if (!AbstractC21194l.class.isAssignableFrom(cls)) {
                abstractC18125f.mo24115V0();
                m27981u("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<JsonSerializer>");
                throw null;
            }
            C21203u c21203u = this.f69085a;
            c21203u.m29123e();
            abstractC21194l = (AbstractC21194l) C0358g.m581e(cls, c21203u.m29125g(EnumC21196n.CAN_OVERRIDE_ACCESS_MODIFIERS));
        }
        if (abstractC21194l instanceof InterfaceC25109l) {
            ((InterfaceC25109l) abstractC21194l).mo31219b(this);
        }
        return abstractC21194l;
    }

    /* JADX INFO: renamed from: z */
    public final void m31217z(AbstractC19141a abstractC19141a, Object obj) throws IOException {
        this.f85669L = abstractC19141a;
        if (obj == null) {
            try {
                this.f69090f.getClass();
                abstractC19141a.mo638p();
                return;
            } catch (Exception e10) {
                throw m31216y(abstractC19141a, e10);
            }
        }
        Class<?> cls = obj.getClass();
        AbstractC21194l abstractC21194lM27972l = m27972l(cls, null);
        C21203u c21203u = this.f69085a;
        c21203u.getClass();
        if (!c21203u.m27962j(EnumC21204v.WRAP_ROOT_VALUE)) {
            try {
                abstractC21194lM27972l.mo27947f(obj, abstractC19141a, this);
                return;
            } catch (Exception e11) {
                throw m31216y(abstractC19141a, e11);
            }
        }
        C0367p c0367p = c21203u.f76002g;
        c0367p.getClass();
        C0116b c0116b = new C0116b();
        c0116b.f389b = cls;
        String name = cls.getName();
        c0116b.f388a = name;
        c0116b.f390c = name.hashCode();
        C0361j<C0116b, C21200r> c0361j = c0367p.f1248a;
        C21200r c21200rM27953a = c0361j.f1239b.get(c0116b);
        if (c21200rM27953a == null) {
            C21200r c21200rMo27879C = c21203u.m29121c().mo27879C(c21203u.m29124f(c21203u.m29120b(cls)).f78554e);
            c21200rM27953a = (c21200rMo27879C == null || c21200rMo27879C.f69077a.length() <= 0) ? C21200r.m27953a(cls.getSimpleName()) : c21200rMo27879C;
            c0361j.m599a(c0116b, c21200rM27953a);
        }
        try {
            abstractC19141a.mo628f0();
            C21203u c21203u2 = this.f69085a;
            C19501e c19501e = c21200rM27953a.f69079c;
            if (c19501e == null) {
                String str = c21200rM27953a.f69077a;
                c19501e = c21203u2 == null ? new C19501e(str) : new C19501e(str);
                c21200rM27953a.f69079c = c19501e;
            }
            abstractC19141a.mo636o(c19501e);
            abstractC21194lM27972l.mo27947f(obj, abstractC19141a, this);
            abstractC19141a.mo634m();
        } catch (Exception e12) {
            throw m31216y(abstractC19141a, e12);
        }
    }
}
