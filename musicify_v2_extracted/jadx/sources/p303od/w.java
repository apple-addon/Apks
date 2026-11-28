package p303od;

import Ad.n;
import Bd.g;
import Bd.u;
import F9.j;
import J4.C1480w1;
import java.io.IOException;
import java.text.DateFormat;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import p082de.AbstractC4927f;
import p146ge.A;
import p164hd.G;
import p342qd.e;
import p440vd.d;
import p478xd.f;
import p478xd.h;
import p478xd.i;
import p478xd.l;
import p498yd.c;
import p498yd.m;
import p498yd.p;
import p498yd.q;
import p498yd.t;
import p518zd.C7077s;
import p518zd.C7079u;
import p518zd.S;
import p518zd.U;
import sd.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class w extends d {
    public static final c l = new c();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final q f67406x = new q(Object.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f67407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f67408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A f67409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient e.a f67410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f67411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C7079u f67412f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f67413g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m f67414h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public DateFormat f67415j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f67416k;

    public w() {
        this.f67411e = f67406x;
        this.f67412f = C7079u.f87440c;
        this.f67413g = l;
        this.f67407a = null;
        this.f67408b = null;
        this.f67409c = new A();
        this.f67414h = null;
        this.f67410d = null;
        this.f67416k = true;
    }

    @Override // p303od.d
    public final p342qd.f c() {
        return this.f67407a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final l<Object> d(Class<?> cls) throws i {
        g gVarB = this.f67407a.b(cls);
        try {
            l<Object> lVarF = f(gVarB);
            if (lVarF == 0) {
                return lVarF;
            }
            A a10 = this.f67409c;
            synchronized (a10) {
                try {
                    Object objPut = ((HashMap) a10.f58723a).put(new u(cls, false), lVarF);
                    Object objPut2 = ((HashMap) a10.f58723a).put(new u(gVarB), lVarF);
                    if (objPut == null || objPut2 == null) {
                        ((AtomicReference) a10.f58724b).set(null);
                    }
                    if (lVarF instanceof l) {
                        ((l) lVarF).b(this);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return lVarF;
        } catch (IllegalArgumentException e10) {
            throw new i(((i) this).f83813L, g.f(e10), e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final l<Object> e(g gVar) throws i {
        try {
            l<Object> lVarF = f(gVar);
            if (lVarF == 0) {
                return lVarF;
            }
            A a10 = this.f67409c;
            synchronized (a10) {
                try {
                    if (((HashMap) a10.f58723a).put(new u(gVar), lVarF) == null) {
                        ((AtomicReference) a10.f58724b).set(null);
                    }
                    if (lVarF instanceof l) {
                        ((l) lVarF).b(this);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return lVarF;
        } catch (IllegalArgumentException e10) {
            throw new i(((i) this).f83813L, g.f(e10), e10);
        }
    }

    public final l<Object> f(g gVar) throws i {
        l<Object> lVarK;
        synchronized (this.f67409c) {
            lVarK = this.f67408b.k(this, gVar);
        }
        return lVarK;
    }

    public final DateFormat g() {
        DateFormat dateFormat = this.f67415j;
        if (dateFormat != null) {
            return dateFormat;
        }
        DateFormat dateFormat2 = (DateFormat) this.f67407a.f74283b.f74272d.clone();
        this.f67415j = dateFormat2;
        return dateFormat2;
    }

    public final void h(com.fasterxml.jackson.core.f fVar) throws IOException {
        if (this.f67416k) {
            fVar.p();
        } else {
            this.f67412f.f(null, fVar, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0065  */
    public final l<Object> i(g gVar, c cVar) throws i {
        l<?> aVar;
        this.f67408b.getClass();
        Class<?> cls = gVar.f67370b;
        u uVar = this.f67407a;
        uVar.f(uVar.b(cls));
        Class<?> cls2 = gVar.f67370b;
        l<?> lVarA = S.a(cls2, false);
        if (lVarA == null) {
            p422ud.g gVarC = uVar.i(gVar).c();
            if (gVarC != null) {
                U uA = S.a(gVarC.T0(), true);
                if (uVar.g(n.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                    g.c(gVarC.j1(), uVar.g(n.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                }
                lVarA = new C7077s(gVarC, uA);
            } else if (cls2 == null) {
                aVar = new S.a(8, cls2);
                lVarA = aVar;
            } else if (cls2 == Enum.class) {
                aVar = new S.b();
                lVarA = aVar;
            } else if (cls2.isEnum()) {
                lVarA = new S.c(cls2, Bd.i.a(uVar, cls2));
            } else {
                aVar = new S.a(8, cls2);
                lVarA = aVar;
            }
        }
        if (lVarA instanceof l) {
            ((l) lVarA).b(this);
        }
        return r(lVarA, cVar);
    }

    public abstract t j(Object obj, G<?> g10);

    public final l<Object> k(g gVar, c cVar) throws i {
        l lVarB = this.f67414h.b(gVar);
        return (lVarB == null && (lVarB = this.f67409c.b(gVar)) == null && (lVarB = e(gVar)) == null) ? p(gVar.f67370b) : q(lVarB, cVar);
    }

    public final l l(Class cls, c cVar) throws i {
        l<Object> lVar;
        l lVar2;
        m mVar = this.f67414h;
        mVar.getClass();
        m.a aVar = mVar.f85243a[(cls.getName().hashCode() + 1) & mVar.f85244b];
        if (aVar == null) {
            lVar = null;
            break;
        }
        if (aVar.f85247c != cls || !aVar.f85249e) {
            while (true) {
                aVar = aVar.f85246b;
                if (aVar == null) {
                    lVar = null;
                    break;
                }
                if (aVar.f85247c == cls && aVar.f85249e) {
                    lVar = aVar.f85245a;
                    break;
                }
            }
        } else {
            lVar = aVar.f85245a;
        }
        if (lVar != null) {
            return lVar;
        }
        A a10 = this.f67409c;
        synchronized (a10) {
            lVar2 = (l) ((HashMap) a10.f58723a).get(new u(cls, true));
        }
        if (lVar2 != null) {
            return lVar2;
        }
        l<Object> lVarM = m(cls, cVar);
        f fVar = this.f67408b;
        u uVar = this.f67407a;
        d dVarE = fVar.e(uVar, uVar.b(cls));
        if (dVarE != null) {
            lVarM = new p(dVarE.a(cVar), lVarM);
        }
        A a11 = this.f67409c;
        synchronized (a11) {
            try {
                if (((HashMap) a11.f58723a).put(new u(cls, true), lVarM) == null) {
                    ((AtomicReference) a11.f58724b).set(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return lVarM;
    }

    public final l<Object> m(Class<?> cls, c cVar) throws i {
        l lVarA = this.f67414h.a(cls);
        if (lVarA == null) {
            A a10 = this.f67409c;
            l lVarA2 = a10.a(cls);
            if (lVarA2 == null) {
                lVarA = a10.b(this.f67407a.b(cls));
                if (lVarA == null && (lVarA = d(cls)) == null) {
                    return p(cls);
                }
            } else {
                lVarA = lVarA2;
            }
        }
        return r(lVarA, cVar);
    }

    public final l<Object> n(g gVar, c cVar) throws i {
        if (gVar == null) {
            throw new i(((i) this).f83813L, "Null passed for `valueType` of `findValueSerializer()`", null);
        }
        l lVarB = this.f67414h.b(gVar);
        return (lVarB == null && (lVarB = this.f67409c.b(gVar)) == null && (lVarB = e(gVar)) == null) ? p(gVar.f67370b) : r(lVarB, cVar);
    }

    public final n o() {
        return this.f67407a.f74283b.f74271c;
    }

    public final l<Object> p(Class<?> cls) {
        return cls == Object.class ? this.f67411e : new q(0, cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final l<?> q(l<?> lVar, c cVar) throws i {
        return (lVar == 0 || !(lVar instanceof h)) ? lVar : ((h) lVar).a(this, cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final l<?> r(l<?> lVar, c cVar) throws i {
        return (lVar == 0 || !(lVar instanceof h)) ? lVar : ((h) lVar).a(this, cVar);
    }

    public abstract Object s(Class cls) throws i;

    public abstract boolean t(Object obj) throws i;

    public final Object u(String str) throws i {
        throw new a(((i) this).f83813L, str);
    }

    public final void v(p422ud.n nVar, p422ud.p pVar, String str, Object... objArr) throws i {
        String strC;
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        String strT = pVar.t();
        if (strT != null) {
            if (strT.length() > 500) {
                strT = strT.substring(0, 500) + "]...[" + strT.substring(strT.length() - 500);
            }
            strC = j.c("\"", strT, "\"");
        } else {
            strC = "[N/A]";
        }
        StringBuilder sbB = A6.m.b("Invalid definition for property ", strC, " (of type ", g.o(nVar.f67365a.f67370b), "): ");
        sbB.append(str);
        throw new a(((i) this).f83813L, sbB.toString());
    }

    public final void w(p422ud.n nVar, String str, Object... objArr) throws i {
        String strO = g.o(nVar.f67365a.f67370b);
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        throw new a(((i) this).f83813L, C1480w1.d("Invalid type definition for type ", strO, ": ", str));
    }

    public abstract l<Object> x(AbstractC4927f abstractC4927f, Object obj) throws i;

    public w(w wVar, u uVar, f fVar) {
        this.f67411e = f67406x;
        this.f67412f = C7079u.f87440c;
        c cVar = l;
        this.f67413g = cVar;
        this.f67408b = fVar;
        this.f67407a = uVar;
        A a10 = wVar.f67409c;
        this.f67409c = a10;
        this.f67411e = wVar.f67411e;
        C7079u c7079u = wVar.f67412f;
        this.f67412f = c7079u;
        this.f67413g = wVar.f67413g;
        this.f67416k = c7079u == cVar;
        uVar.getClass();
        this.f67410d = uVar.f74288f;
        m mVar = (m) ((AtomicReference) a10.f58724b).get();
        if (mVar == null) {
            synchronized (a10) {
                mVar = (m) ((AtomicReference) a10.f58724b).get();
                if (mVar == null) {
                    m mVar2 = new m((HashMap) a10.f58723a);
                    ((AtomicReference) a10.f58724b).set(mVar2);
                    mVar = mVar2;
                }
            }
        }
        this.f67414h = mVar;
    }
}
