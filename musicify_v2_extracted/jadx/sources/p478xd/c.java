package p478xd;

import Bd.n;
import J4.C1480w1;
import com.fasterxml.jackson.core.f;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import p146ge.A;
import p164hd.p;
import p205jd.e;
import p303od.g;
import p303od.i;
import p303od.q;
import p303od.r;
import p303od.v;
import p303od.w;
import p323pd.a;
import p422ud.C6307e;
import p422ud.h;
import p440vd.d;
import p498yd.l;
import p518zd.AbstractC7063d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@a
public class c extends k {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final p.a f83786U = p.a.NON_EMPTY;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public transient l f83787H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final boolean f83788L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final Object f83789M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final Class<?>[] f83790Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final transient HashMap<Object, Object> f83791T;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f83792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f83793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f83794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f83795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g f83796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p422ud.g f83797h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient Method f83798j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient Field f83799k;
    public p303od.l<Object> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p303od.l<Object> f83800x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public d f83801y;

    public c(p422ud.p pVar, p422ud.g gVar, Bd.a aVar, g gVar2, p303od.l<?> lVar, d dVar, g gVar3, boolean z10, Object obj, Class<?>[] clsArr) {
        super(pVar.s());
        this.f83797h = gVar;
        this.f83792c = new e(pVar.t());
        pVar.w();
        this.f83793d = null;
        this.f83794e = gVar2;
        this.l = lVar;
        this.f83787H = lVar == null ? l.b.f85235a : null;
        this.f83801y = dVar;
        this.f83795f = gVar3;
        if (gVar instanceof C6307e) {
            this.f83798j = null;
            this.f83799k = ((C6307e) gVar).f76761d;
        } else if (gVar instanceof h) {
            this.f83798j = ((h) gVar).f76772e;
            this.f83799k = null;
        } else {
            this.f83798j = null;
            this.f83799k = null;
        }
        this.f83788L = z10;
        this.f83789M = obj;
        this.f83800x = null;
        this.f83790Q = clsArr;
    }

    @Override // p303od.c
    public final p422ud.g a() {
        return this.f83797h;
    }

    public p303od.l<Object> d(l lVar, Class<?> cls, w wVar) throws i {
        p303od.l<?> lVarQ;
        l.d dVar;
        g gVar = this.f83796g;
        if (gVar != null) {
            g gVarA = wVar.a(cls, gVar);
            lVar.getClass();
            p303od.l<Object> lVarK = wVar.k(gVarA, this);
            dVar = new l.d(lVarK, lVar.b(gVarA.f67370b, lVarK));
        } else {
            lVar.getClass();
            p303od.l lVarA = wVar.f67414h.a(cls);
            if (lVarA != null) {
                lVarQ = wVar.q(lVarA, this);
            } else {
                A a10 = wVar.f67409c;
                p303od.l lVarA2 = a10.a(cls);
                if (lVarA2 == null) {
                    lVarA = a10.b(wVar.f67407a.b(cls));
                    if (lVarA == null && (lVarA = wVar.d(cls)) == null) {
                        lVarQ = wVar.p(cls);
                    }
                } else {
                    lVarA = lVarA2;
                }
                lVarQ = wVar.q(lVarA, this);
            }
            dVar = new l.d(lVarQ, lVar.b(cls, lVarQ));
        }
        l lVar2 = dVar.f85238b;
        if (lVar != lVar2) {
            this.f83787H = lVar2;
        }
        return dVar.f85237a;
    }

    public final void e(w wVar, p303od.l lVar) throws i {
        if (wVar.f67407a.j(v.FAIL_ON_SELF_REFERENCES) && !lVar.i() && (lVar instanceof AbstractC7063d)) {
            wVar.u("Direct self-reference leading to cycle");
            throw null;
        }
    }

    public void f(p303od.l<Object> lVar) {
        p303od.l<Object> lVar2 = this.f83800x;
        if (lVar2 != null && lVar2 != lVar) {
            throw new IllegalStateException(C1480w1.d("Cannot override _nullSerializer: had a ", Bd.g.d(this.f83800x), ", trying to set to ", Bd.g.d(lVar)));
        }
        this.f83800x = lVar;
    }

    public void g(p303od.l<Object> lVar) {
        p303od.l<Object> lVar2 = this.l;
        if (lVar2 != null && lVar2 != lVar) {
            throw new IllegalStateException(C1480w1.d("Cannot override _serializer: had a ", Bd.g.d(this.l), ", trying to set to ", Bd.g.d(lVar)));
        }
        this.l = lVar;
    }

    public c h(n nVar) {
        e eVar = this.f83792c;
        String strA = nVar.a(eVar.f61106a);
        return strA.equals(eVar.f61106a) ? this : new c(this, r.a(strA));
    }

    public void i(Object obj, f fVar, w wVar) throws Exception {
        Method method = this.f83798j;
        Object objInvoke = method == null ? this.f83799k.get(obj) : method.invoke(obj, null);
        if (objInvoke == null) {
            p303od.l<Object> lVar = this.f83800x;
            if (lVar != null) {
                lVar.f(null, fVar, wVar);
                return;
            } else {
                fVar.p();
                return;
            }
        }
        p303od.l<Object> lVarD = this.l;
        if (lVarD == null) {
            Class<?> cls = objInvoke.getClass();
            l lVar2 = this.f83787H;
            p303od.l<Object> lVarC = lVar2.c(cls);
            lVarD = lVarC == null ? d(lVar2, cls, wVar) : lVarC;
        }
        Object obj2 = this.f83789M;
        if (obj2 != null) {
            if (f83786U == obj2) {
                if (lVarD.d(objInvoke, wVar)) {
                    k(fVar, wVar);
                    return;
                }
            } else if (obj2.equals(objInvoke)) {
                k(fVar, wVar);
                return;
            }
        }
        if (objInvoke == obj) {
            e(wVar, lVarD);
        }
        d dVar = this.f83801y;
        if (dVar == null) {
            lVarD.f(objInvoke, fVar, wVar);
        } else {
            lVarD.g(objInvoke, fVar, wVar, dVar);
        }
    }

    public void j(Object obj, f fVar, w wVar) throws Exception {
        Method method = this.f83798j;
        Object objInvoke = method == null ? this.f83799k.get(obj) : method.invoke(obj, null);
        e eVar = this.f83792c;
        if (objInvoke == null) {
            if (this.f83800x != null) {
                fVar.o(eVar);
                this.f83800x.f(null, fVar, wVar);
                return;
            }
            return;
        }
        p303od.l<Object> lVarD = this.l;
        if (lVarD == null) {
            Class<?> cls = objInvoke.getClass();
            l lVar = this.f83787H;
            p303od.l<Object> lVarC = lVar.c(cls);
            lVarD = lVarC == null ? d(lVar, cls, wVar) : lVarC;
        }
        Object obj2 = this.f83789M;
        if (obj2 != null) {
            if (f83786U == obj2) {
                if (lVarD.d(objInvoke, wVar)) {
                    return;
                }
            } else if (obj2.equals(objInvoke)) {
                return;
            }
        }
        if (objInvoke == obj) {
            e(wVar, lVarD);
        }
        fVar.o(eVar);
        d dVar = this.f83801y;
        if (dVar == null) {
            lVarD.f(objInvoke, fVar, wVar);
        } else {
            lVarD.g(objInvoke, fVar, wVar, dVar);
        }
    }

    public final void k(f fVar, w wVar) throws Exception {
        p303od.l<Object> lVar = this.f83800x;
        if (lVar != null) {
            lVar.f(null, fVar, wVar);
        } else {
            fVar.p();
        }
    }

    public Object readResolve() {
        p422ud.g gVar = this.f83797h;
        if (gVar instanceof C6307e) {
            this.f83798j = null;
            this.f83799k = (Field) gVar.j1();
        } else if (gVar instanceof h) {
            this.f83798j = (Method) gVar.j1();
            this.f83799k = null;
        }
        if (this.l == null) {
            this.f83787H = l.b.f85235a;
        }
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("property '");
        sb2.append(this.f83792c.f61106a);
        sb2.append("' (");
        if (this.f83798j != null) {
            sb2.append("via method ");
            sb2.append(this.f83798j.getDeclaringClass().getName());
            sb2.append("#");
            sb2.append(this.f83798j.getName());
        } else if (this.f83799k != null) {
            sb2.append("field \"");
            sb2.append(this.f83799k.getDeclaringClass().getName());
            sb2.append("#");
            sb2.append(this.f83799k.getName());
        } else {
            sb2.append("virtual");
        }
        p303od.l<Object> lVar = this.l;
        if (lVar == null) {
            sb2.append(", no static serializer");
        } else {
            sb2.append(", static serializer of type ".concat(lVar.getClass().getName()));
        }
        sb2.append(')');
        return sb2.toString();
    }

    public c(c cVar, e eVar) {
        super(cVar);
        this.f83792c = eVar;
        this.f83793d = cVar.f83793d;
        this.f83797h = cVar.f83797h;
        this.f83794e = cVar.f83794e;
        this.f83798j = cVar.f83798j;
        this.f83799k = cVar.f83799k;
        this.l = cVar.l;
        this.f83800x = cVar.f83800x;
        if (cVar.f83791T != null) {
            this.f83791T = new HashMap<>(cVar.f83791T);
        }
        this.f83795f = cVar.f83795f;
        this.f83787H = cVar.f83787H;
        this.f83788L = cVar.f83788L;
        this.f83789M = cVar.f83789M;
        this.f83790Q = cVar.f83790Q;
        this.f83801y = cVar.f83801y;
        this.f83796g = cVar.f83796g;
    }

    public c(c cVar, r rVar) {
        super(cVar);
        this.f83792c = new e(rVar.f67400a);
        this.f83793d = cVar.f83793d;
        this.f83794e = cVar.f83794e;
        this.f83797h = cVar.f83797h;
        this.f83798j = cVar.f83798j;
        this.f83799k = cVar.f83799k;
        this.l = cVar.l;
        this.f83800x = cVar.f83800x;
        if (cVar.f83791T != null) {
            this.f83791T = new HashMap<>(cVar.f83791T);
        }
        this.f83795f = cVar.f83795f;
        this.f83787H = cVar.f83787H;
        this.f83788L = cVar.f83788L;
        this.f83789M = cVar.f83789M;
        this.f83790Q = cVar.f83790Q;
        this.f83801y = cVar.f83801y;
        this.f83796g = cVar.f83796g;
    }

    public c() {
        super(q.f67390k);
        this.f83797h = null;
        this.f83792c = null;
        this.f83793d = null;
        this.f83790Q = null;
        this.f83794e = null;
        this.l = null;
        this.f83787H = null;
        this.f83801y = null;
        this.f83795f = null;
        this.f83798j = null;
        this.f83799k = null;
        this.f83788L = false;
        this.f83789M = null;
        this.f83800x = null;
    }

    public c(c cVar) {
        this(cVar, cVar.f83792c);
    }
}
