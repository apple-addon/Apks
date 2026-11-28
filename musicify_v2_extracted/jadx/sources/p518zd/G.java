package p518zd;

import Ad.i;
import Bd.n;
import java.io.IOException;
import java.lang.reflect.Modifier;
import java.util.concurrent.atomic.AtomicReference;
import p164hd.p;
import p303od.c;
import p303od.g;
import p303od.l;
import p303od.t;
import p303od.w;
import p323pd.e;
import p342qd.f;
import p440vd.d;
import p478xd.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class G<T> extends U<T> implements h {
    public static final p.a l = p.a.NON_EMPTY;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f87368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f87369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f87370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l<Object> f87371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f87372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient p498yd.l f87373h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f87374j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f87375k;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f87376a;

        static {
            int[] iArr = new int[p.a.values().length];
            f87376a = iArr;
            try {
                iArr[p.a.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87376a[p.a.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87376a[p.a.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87376a[p.a.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87376a[p.a.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87376a[p.a.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public G(i iVar, d dVar, l lVar) {
        super(iVar);
        this.f87368c = iVar.l;
        this.f87369d = null;
        this.f87370e = dVar;
        this.f87371f = lVar;
        this.f87372g = null;
        this.f87374j = null;
        this.f87375k = false;
        this.f87373h = yd.l.b.f85235a;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    @Override // p478xd.h
    public final l<?> a(w wVar, c cVar) throws p303od.i {
        l<?> lVarQ;
        G<T> c7062c;
        p.b bVarC;
        Object obj;
        boolean z10;
        boolean zG;
        Object objC;
        d dVar = this.f87370e;
        d dVarA = dVar != null ? dVar.a(cVar) : dVar;
        f<?> fVar = wVar.f67407a;
        Object objA = null;
        if (cVar != null) {
            p422ud.g gVarA = cVar.a();
            p303od.a aVarC = fVar.c();
            if (gVarA == null || (objC = aVarC.c(gVarA)) == null) {
                lVarQ = null;
            } else {
                lVarQ = wVar.x(gVarA, objC);
            }
        } else {
            lVarQ = null;
        }
        boolean zT = false;
        l<?> lVar = this.f87371f;
        g gVar = this.f87368c;
        if (lVarQ == null) {
            if (lVar == null) {
                if (gVar.y1()) {
                    zG = false;
                } else if (Modifier.isFinal(gVar.f67370b.getModifiers()) || gVar.f67374f) {
                    zG = true;
                } else {
                    p303od.a aVarC2 = fVar.c();
                    if (cVar != null && cVar.a() != null) {
                        e.b bVarH = aVarC2.H(cVar.a());
                        if (bVarH == e.b.STATIC) {
                            zG = true;
                        } else if (bVarH == e.b.DYNAMIC) {
                            zG = false;
                        }
                    }
                    zG = fVar.g(p303od.n.USE_STATIC_TYPING);
                }
                lVarQ = zG ? wVar.n(gVar, cVar) : lVar;
            } else {
                lVarQ = wVar.q(lVar, cVar);
            }
        }
        if (this.f87369d == cVar && dVar == dVarA && lVar == lVarQ) {
            c7062c = this;
        } else {
            l<?> lVar2 = lVarQ;
            C7062c c7062c2 = (C7062c) this;
            c7062c = new C7062c(c7062c2, cVar, dVarA, lVar2, this.f87372g, c7062c2.f87374j, c7062c2.f87375k);
        }
        if (cVar != null && (bVarC = cVar.c(fVar, this.f87388a)) != null) {
            p.a aVar = p.a.USE_DEFAULTS;
            p.a aVar2 = bVarC.f59218b;
            if (aVar2 != aVar) {
                int i10 = a.f87376a[aVar2.ordinal()];
                if (i10 != 1) {
                    p.a aVar3 = l;
                    if (i10 != 2) {
                        if (i10 == 3) {
                            obj = aVar3;
                            z10 = true;
                        } else if (i10 == 4) {
                            objA = wVar.s(bVarC.f59220d);
                            if (objA != null) {
                                zT = wVar.t(objA);
                                obj = objA;
                                z10 = zT;
                            }
                        } else if (i10 != 5) {
                            obj = objA;
                            z10 = zT;
                        }
                        if (this.f87374j == obj || this.f87375k != z10) {
                            C7062c c7062c3 = (C7062c) c7062c;
                            return new C7062c(c7062c3, c7062c3.f87369d, c7062c3.f87370e, c7062c3.f87371f, c7062c3.f87372g, obj, z10);
                        }
                    } else if (gVar.Y0()) {
                        objA = aVar3;
                    }
                } else {
                    objA = Bd.e.a(gVar);
                    if (objA != null && objA.getClass().isArray()) {
                        objA = Bd.c.j(objA);
                    }
                }
                obj = objA;
                z10 = true;
                if (this.f87374j == obj) {
                }
                C7062c c7062c4 = (C7062c) c7062c;
                return new C7062c(c7062c4, c7062c4.f87369d, c7062c4.f87370e, c7062c4.f87371f, c7062c4.f87372g, obj, z10);
            }
        }
        return c7062c;
    }

    @Override // p303od.l
    public final boolean d(Object obj, w wVar) {
        AtomicReference atomicReference = (AtomicReference) obj;
        if (atomicReference.get() == null) {
            return true;
        }
        Object obj2 = atomicReference.get();
        if (obj2 == null) {
            return this.f87375k;
        }
        Object obj3 = this.f87374j;
        if (obj3 == null) {
            return false;
        }
        l<Object> lVarO = this.f87371f;
        if (lVarO == null) {
            try {
                lVarO = o(wVar, obj2.getClass());
            } catch (p303od.i e10) {
                throw new t(e10);
            }
        }
        return obj3 == l ? lVarO.d(obj2, wVar) : obj3.equals(obj2);
    }

    @Override // p303od.l
    public final boolean e() {
        return this.f87372g != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p303od.l
    public final void f(T t9, com.fasterxml.jackson.core.f fVar, w wVar) throws IOException {
        Object obj = ((AtomicReference) t9).get();
        if (obj == null) {
            if (this.f87372g == null) {
                wVar.h(fVar);
                return;
            }
            return;
        }
        l<Object> lVarO = this.f87371f;
        if (lVarO == null) {
            lVarO = o(wVar, obj.getClass());
        }
        d dVar = this.f87370e;
        if (dVar != null) {
            lVarO.g(obj, fVar, wVar, dVar);
        } else {
            lVarO.f(obj, fVar, wVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p303od.l
    public final void g(T t9, com.fasterxml.jackson.core.f fVar, w wVar, d dVar) throws IOException {
        Object obj = ((AtomicReference) t9).get();
        if (obj == null) {
            if (this.f87372g == null) {
                wVar.h(fVar);
            }
        } else {
            l<Object> lVarO = this.f87371f;
            if (lVarO == null) {
                lVarO = o(wVar, obj.getClass());
            }
            lVarO.g(obj, fVar, wVar, dVar);
        }
    }

    @Override // p303od.l
    public final l<T> h(n nVar) {
        l<Object> lVar = this.f87371f;
        l<Object> lVarH = lVar != null ? lVar.h(nVar) : lVar;
        n nVar2 = this.f87372g;
        n aVar = nVar2 == null ? nVar : new n.a(nVar, nVar2);
        if (lVar == lVarH && nVar2 == aVar) {
            return this;
        }
        C7062c c7062c = (C7062c) this;
        return new C7062c(c7062c, this.f87369d, this.f87370e, lVarH, aVar, c7062c.f87374j, c7062c.f87375k);
    }

    public final l<Object> o(w wVar, Class<?> cls) throws p303od.i {
        l<Object> lVarC = this.f87373h.c(cls);
        if (lVarC != null) {
            return lVarC;
        }
        g gVar = this.f87368c;
        boolean zT1 = gVar.t1();
        c cVar = this.f87369d;
        l<Object> lVarN = zT1 ? wVar.n(wVar.a(cls, gVar), cVar) : wVar.m(cls, cVar);
        n nVar = this.f87372g;
        if (nVar != null) {
            lVarN = lVarN.h(nVar);
        }
        this.f87373h = this.f87373h.b(cls, lVarN);
        return lVarN;
    }

    public G(C7062c c7062c, c cVar, d dVar, l lVar, n nVar, Object obj, boolean z10) {
        super(c7062c);
        this.f87368c = c7062c.f87368c;
        this.f87373h = yd.l.b.f85235a;
        this.f87369d = cVar;
        this.f87370e = dVar;
        this.f87371f = lVar;
        this.f87372g = nVar;
        this.f87374j = obj;
        this.f87375k = z10;
    }
}
