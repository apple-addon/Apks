package p498yd;

import Bd.e;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.k;
import java.io.IOException;
import java.util.Map;
import p164hd.p;
import p303od.c;
import p303od.l;
import p303od.u;
import p303od.w;
import p440vd.d;
import p478xd.g;
import p478xd.h;
import p518zd.U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public final class i extends g<Map.Entry<?, ?>> implements h {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final p.a f85214y = p.a.NON_EMPTY;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f85215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f85216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p303od.g f85217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p303od.g f85218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l<Object> f85219g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l<Object> f85220h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f85221j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public l f85222k;
    public final Object l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f85223x;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85224a;

        static {
            int[] iArr = new int[p.a.values().length];
            f85224a = iArr;
            try {
                iArr[p.a.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85224a[p.a.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85224a[p.a.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85224a[p.a.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f85224a[p.a.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f85224a[p.a.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public i(p303od.g gVar, p303od.g gVar2, p303od.g gVar3, boolean z10, d dVar, c cVar) {
        super(gVar);
        this.f85217e = gVar2;
        this.f85218f = gVar3;
        this.f85216d = z10;
        this.f85221j = dVar;
        this.f85215c = cVar;
        this.f85222k = l.b.f85235a;
        this.l = null;
        this.f85223x = false;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00b3  */
    @Override // p478xd.h
    public final l<?> a(w wVar, c cVar) throws p303od.i {
        l<Object> lVarX;
        l<?> lVarX2;
        boolean zT;
        boolean z10;
        Object obj;
        p.b bVarC;
        u uVar = wVar.f67407a;
        p303od.a aVarC = uVar.c();
        Object objA = null;
        p422ud.g gVarA = cVar == null ? null : cVar.a();
        if (gVarA != null) {
            Object objL = aVarC.l(gVarA);
            lVarX2 = objL != null ? wVar.x(gVarA, objL) : null;
            Object objC = aVarC.c(gVarA);
            lVarX = objC != null ? wVar.x(gVarA, objC) : null;
        } else {
            lVarX = null;
            lVarX2 = null;
        }
        if (lVarX == null) {
            lVarX = this.f85220h;
        }
        l<Object> lVarJ = U.j(wVar, cVar, lVarX);
        p303od.g gVar = this.f85218f;
        if (lVarJ == null && this.f85216d && !gVar.y1()) {
            lVarJ = wVar.n(gVar, cVar);
        }
        l<Object> lVar = lVarJ;
        if (lVarX2 == null) {
            lVarX2 = this.f85219g;
        }
        l<?> lVarI = lVarX2 == null ? wVar.i(this.f85217e, cVar) : wVar.r(lVarX2, cVar);
        if (cVar == null || (bVarC = cVar.c(uVar, null)) == null) {
            objA = this.l;
            zT = this.f85223x;
            z10 = zT;
            obj = objA;
        } else {
            p.a aVar = p.a.USE_DEFAULTS;
            p.a aVar2 = bVarC.f59218b;
            if (aVar2 != aVar) {
                int i10 = a.f85224a[aVar2.ordinal()];
                zT = true;
                if (i10 != 1) {
                    p.a aVar3 = f85214y;
                    if (i10 != 2) {
                        if (i10 == 3) {
                            z10 = true;
                            obj = aVar3;
                        } else if (i10 == 4) {
                            objA = wVar.s(bVarC.f59220d);
                            if (objA != null) {
                                zT = wVar.t(objA);
                            }
                        } else if (i10 != 5) {
                            zT = false;
                        }
                    } else if (gVar.Y0()) {
                        objA = aVar3;
                    }
                } else {
                    objA = e.a(gVar);
                    if (objA != null && objA.getClass().isArray()) {
                        objA = Bd.c.j(objA);
                    }
                }
            } else {
                objA = this.l;
                zT = this.f85223x;
            }
            z10 = zT;
            obj = objA;
        }
        return new i(this, lVarI, lVar, obj, z10);
    }

    @Override // p303od.l
    public final boolean d(Object obj, w wVar) {
        Object value = ((Map.Entry) obj).getValue();
        if (value == null) {
            return this.f85223x;
        }
        Object obj2 = this.l;
        if (obj2 == null) {
            return false;
        }
        l<Object> lVar = this.f85220h;
        if (lVar == null) {
            Class<?> cls = value.getClass();
            l<Object> lVarC = this.f85222k.c(cls);
            if (lVarC == null) {
                try {
                    l lVar2 = this.f85222k;
                    lVar2.getClass();
                    l<Object> lVarM = wVar.m(cls, this.f85215c);
                    l lVarB = lVar2.b(cls, lVarM);
                    if (lVar2 != lVarB) {
                        this.f85222k = lVarB;
                    }
                    lVar = lVarM;
                } catch (p303od.i unused) {
                    return false;
                }
            } else {
                lVar = lVarC;
            }
        }
        return obj2 == f85214y ? lVar.d(value, wVar) : obj2.equals(value);
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        Map.Entry<?, ?> entry = (Map.Entry) obj;
        fVar.l0(entry);
        p(entry, fVar, wVar);
        fVar.m();
    }

    @Override // p303od.l
    public final void g(Object obj, f fVar, w wVar, d dVar) throws IOException {
        Map.Entry<?, ?> entry = (Map.Entry) obj;
        fVar.h(entry);
        p264md.a aVarE = dVar.e(fVar, dVar.d(entry, k.START_OBJECT));
        p(entry, fVar, wVar);
        dVar.f(fVar, aVarE);
    }

    @Override // p478xd.g
    public final g<?> o(d dVar) {
        return new i(this, this.f85219g, this.f85220h, this.l, this.f85223x);
    }

    public final void p(Map.Entry<?, ?> entry, f fVar, w wVar) throws IOException {
        l<Object> lVar;
        Object key = entry.getKey();
        l lVar2 = key == null ? wVar.f67413g : this.f85219g;
        Object value = entry.getValue();
        if (value != null) {
            lVar = this.f85220h;
            if (lVar == null) {
                Class<?> cls = value.getClass();
                l<Object> lVarC = this.f85222k.c(cls);
                if (lVarC == null) {
                    p303od.g gVar = this.f85218f;
                    boolean zT1 = gVar.t1();
                    c cVar = this.f85215c;
                    if (zT1) {
                        l lVar3 = this.f85222k;
                        l.d dVarA = lVar3.a(wVar.a(cls, gVar), wVar, cVar);
                        l lVar4 = dVarA.f85238b;
                        if (lVar3 != lVar4) {
                            this.f85222k = lVar4;
                        }
                        lVar = dVarA.f85237a;
                    } else {
                        l lVar5 = this.f85222k;
                        lVar5.getClass();
                        l<Object> lVarM = wVar.m(cls, cVar);
                        l lVarB = lVar5.b(cls, lVarM);
                        if (lVar5 != lVarB) {
                            this.f85222k = lVarB;
                        }
                        lVar = lVarM;
                    }
                } else {
                    lVar = lVarC;
                }
            }
            Object obj = this.l;
            if (obj != null && ((obj == f85214y && lVar.d(value, wVar)) || obj.equals(value))) {
                return;
            }
        } else if (this.f85223x) {
            return;
        } else {
            lVar = wVar.f67412f;
        }
        lVar2.f(key, fVar, wVar);
        d dVar = this.f85221j;
        try {
            if (dVar == null) {
                lVar.f(value, fVar, wVar);
            } else {
                lVar.g(value, fVar, wVar, dVar);
            }
        } catch (Exception e10) {
            U.n(wVar, e10, entry, "" + key);
            throw null;
        }
    }

    public i(i iVar, l lVar, l lVar2, Object obj, boolean z10) {
        super(0, Map.class);
        iVar.getClass();
        this.f85217e = iVar.f85217e;
        this.f85218f = iVar.f85218f;
        this.f85216d = iVar.f85216d;
        this.f85221j = iVar.f85221j;
        this.f85219g = lVar;
        this.f85220h = lVar2;
        this.f85222k = l.b.f85235a;
        this.f85215c = iVar.f85215c;
        this.l = obj;
        this.f85223x = z10;
    }
}
