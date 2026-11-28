package p478xd;

import A6.m;
import Ad.b;
import Bd.g;
import Bd.j;
import Bd.p;
import java.io.IOException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import p082de.AbstractC4927f;
import p164hd.G;
import p205jd.e;
import p303od.l;
import p303od.n;
import p303od.r;
import p303od.u;
import p303od.v;
import p303od.w;
import p498yd.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class i extends w implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public transient ArrayList<G<?>> f83812H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public transient p185id.a f83813L;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public transient AbstractMap f83814y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends i {
        private static final long serialVersionUID = 1;
    }

    public static IOException y(p185id.a aVar, Exception exc) {
        if (exc instanceof IOException) {
            return (IOException) exc;
        }
        String strF = g.f(exc);
        if (strF == null) {
            strF = "[no message for " + exc.getClass().getName() + "]";
        }
        return new p303od.i(aVar, strF, exc);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    @Override // p303od.w
    public final t j(Object obj, G<?> g10) {
        G<?> gE;
        AbstractMap abstractMap = this.f83814y;
        if (abstractMap == null) {
            this.f83814y = this.f67407a.j(v.USE_EQUALITY_FOR_OBJECT_ID) ? new HashMap() : new IdentityHashMap();
        } else {
            t tVar = (t) abstractMap.get(obj);
            if (tVar != null) {
                return tVar;
            }
        }
        ArrayList<G<?>> arrayList = this.f83812H;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 < size) {
                    gE = this.f83812H.get(i10);
                    if (gE.a(g10)) {
                        break;
                    }
                    i10++;
                }
            }
            if (gE == null) {
                gE = g10.e();
                this.f83812H.add(gE);
            }
            t tVar2 = new t(gE);
            this.f83814y.put(obj, tVar2);
            return tVar2;
        }
        this.f83812H = new ArrayList<>(8);
        gE = null;
        if (gE == null) {
            gE = g10.e();
            this.f83812H.add(gE);
        }
        t tVar3 = new t(gE);
        this.f83814y.put(obj, tVar3);
        return tVar3;
    }

    @Override // p303od.w
    public final Object s(Class cls) {
        if (cls == null) {
            return null;
        }
        u uVar = this.f67407a;
        uVar.e();
        return g.e(cls, uVar.g(n.CAN_OVERRIDE_ACCESS_MODIFIERS));
    }

    @Override // p303od.w
    public final boolean t(Object obj) throws p303od.i {
        try {
            return obj.equals(null);
        } catch (Throwable th2) {
            String name = obj.getClass().getName();
            String name2 = th2.getClass().getName();
            String strF = g.f(th2);
            StringBuilder sbB = m.b("Problem determining whether filter of type '", name, "' should filter out `null` values: (", name2, ") ");
            sbB.append(strF);
            String string = sbB.toString();
            Class<?> cls = obj.getClass();
            p185id.a aVar = this.f83813L;
            o().b(null, cls, Ad.n.f464d);
            sd.a aVar2 = new sd.a(aVar, string);
            aVar2.initCause(th2);
            throw aVar2;
        }
    }

    @Override // p303od.w
    public final l<Object> x(AbstractC4927f abstractC4927f, Object obj) throws p303od.i {
        l<Object> lVar;
        if (obj instanceof l) {
            lVar = (l) obj;
        } else {
            if (!(obj instanceof Class)) {
                abstractC4927f.V0();
                u("AnnotationIntrospector returned serializer definition of type " + obj.getClass().getName() + "; expected type JsonSerializer or Class<JsonSerializer> instead");
                throw null;
            }
            Class cls = (Class) obj;
            if (cls == l.a.class || g.l(cls)) {
                return null;
            }
            if (!l.class.isAssignableFrom(cls)) {
                abstractC4927f.V0();
                u("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<JsonSerializer>");
                throw null;
            }
            u uVar = this.f67407a;
            uVar.e();
            lVar = (l) g.e(cls, uVar.g(n.CAN_OVERRIDE_ACCESS_MODIFIERS));
        }
        if (lVar instanceof l) {
            ((l) lVar).b(this);
        }
        return lVar;
    }

    public final void z(p185id.a aVar, Object obj) throws IOException {
        this.f83813L = aVar;
        if (obj == null) {
            try {
                this.f67412f.getClass();
                aVar.p();
                return;
            } catch (Exception e10) {
                throw y(aVar, e10);
            }
        }
        Class<?> cls = obj.getClass();
        l lVarL = l(cls, null);
        u uVar = this.f67407a;
        uVar.getClass();
        if (!uVar.j(v.WRAP_ROOT_VALUE)) {
            try {
                lVarL.f(obj, aVar, this);
                return;
            } catch (Exception e11) {
                throw y(aVar, e11);
            }
        }
        p pVar = uVar.f74289g;
        pVar.getClass();
        b bVar = new b();
        bVar.f424b = cls;
        String name = cls.getName();
        bVar.f423a = name;
        bVar.f425c = name.hashCode();
        j<b, r> jVar = pVar.f1266a;
        r rVarA = jVar.f1257b.get(bVar);
        if (rVarA == null) {
            r rVarC = uVar.c().C(uVar.f(uVar.b(cls)).f76802e);
            rVarA = (rVarC == null || rVarC.f67400a.length() <= 0) ? r.a(cls.getSimpleName()) : rVarC;
            jVar.a(bVar, rVarA);
        }
        try {
            aVar.f0();
            u uVar2 = this.f67407a;
            e eVar = rVarA.f67402c;
            if (eVar == null) {
                String str = rVarA.f67400a;
                eVar = uVar2 == null ? new e(str) : new e(str);
                rVarA.f67402c = eVar;
            }
            aVar.o(eVar);
            lVarL.f(obj, aVar, this);
            aVar.m();
        } catch (Exception e12) {
            throw y(aVar, e12);
        }
    }
}
