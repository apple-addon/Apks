package p518zd;

import Bd.n;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.k;
import java.io.IOException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Set;
import p164hd.InterfaceC5015i;
import p303od.g;
import p303od.i;
import p303od.r;
import p303od.w;
import p440vd.d;
import p478xd.c;
import p478xd.e;
import p478xd.h;
import p478xd.l;
import p498yd.j;
import p498yd.t;

/* JADX INFO: renamed from: zd.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7063d extends U<Object> implements h, l {
    public static final c[] l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f87400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c[] f87401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c[] f87402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p478xd.a f87403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f87404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p422ud.g f87405h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j f87406j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final InterfaceC5015i.c f87407k;

    /* JADX INFO: renamed from: zd.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f87408a;

        static {
            int[] iArr = new int[InterfaceC5015i.c.values().length];
            f87408a = iArr;
            try {
                iArr[InterfaceC5015i.c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87408a[InterfaceC5015i.c.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87408a[InterfaceC5015i.c.NUMBER_INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        new r("#object-ref", null);
        l = new c[0];
    }

    public AbstractC7063d(g gVar, e eVar, c[] cVarArr, c[] cVarArr2) {
        super(gVar);
        this.f87400c = gVar;
        this.f87401d = cVarArr;
        this.f87402e = cVarArr2;
        if (eVar == null) {
            this.f87405h = null;
            this.f87403f = null;
            this.f87404g = null;
            this.f87406j = null;
            this.f87407k = null;
            return;
        }
        this.f87405h = eVar.f83809g;
        this.f87403f = eVar.f83807e;
        this.f87404g = eVar.f83808f;
        this.f87406j = eVar.f83810h;
        InterfaceC5015i.d dVarB = eVar.f83803a.b();
        this.f87407k = dVarB != null ? dVarB.f59204b : null;
    }

    public static final c[] s(c[] cVarArr, n nVar) {
        if (cVarArr == null || cVarArr.length == 0 || nVar == null || nVar == n.f1263a) {
            return cVarArr;
        }
        int length = cVarArr.length;
        c[] cVarArr2 = new c[length];
        for (int i10 = 0; i10 < length; i10++) {
            c cVar = cVarArr[i10];
            if (cVar != null) {
                cVarArr2[i10] = cVar.h(nVar);
            }
        }
        return cVarArr2;
    }

    /* JADX WARN: Failed to calculate best type for var: r10v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v5 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v7 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v6 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @Override // p478xd.h
    public final p303od.l<?> a(p303od.w r28, p303od.c r29) throws p303od.i {
        /*
            Method dump skipped, instruction units count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p518zd.AbstractC7063d.a(od.w, od.c):od.l");
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00a6  */
    @Override // p478xd.l
    public final void b(w wVar) throws i {
        c cVar;
        d dVar;
        Object objE;
        C7079u c7079u;
        c cVar2;
        c[] cVarArr = this.f87402e;
        int length = cVarArr == null ? 0 : cVarArr.length;
        c[] cVarArr2 = this.f87401d;
        int length2 = cVarArr2.length;
        for (int i10 = 0; i10 < length2; i10++) {
            c cVar3 = cVarArr2[i10];
            if (!cVar3.f83788L && cVar3.f83800x == null && (c7079u = wVar.f67412f) != null) {
                cVar3.f(c7079u);
                if (i10 < length && (cVar2 = cVarArr[i10]) != null) {
                    cVar2.f(c7079u);
                }
            }
            if (cVar3.l == null) {
                p303od.a aVarC = wVar.f67407a.c();
                p303od.l<Object> lVarN = null;
                p422ud.g gVar = cVar3.f83797h;
                if (gVar != null && (objE = aVarC.E(gVar)) != null) {
                    Bd.h hVarB = wVar.b(objE);
                    wVar.o();
                    g gVarA = hVarB.a();
                    lVarN = new M(hVarB, gVarA, gVarA.y1() ? null : wVar.n(gVarA, cVar3));
                }
                if (lVarN == null) {
                    g gVar2 = cVar3.f83795f;
                    if (gVar2 == null) {
                        gVar2 = cVar3.f83794e;
                        if (!Modifier.isFinal(gVar2.f67370b.getModifiers())) {
                            if (gVar2.x1() || gVar2.i1() > 0) {
                                cVar3.f83796g = gVar2;
                            }
                        }
                    }
                    lVarN = wVar.n(gVar2, cVar3);
                    if (gVar2.x1() && (dVar = (d) gVar2.l1().f67373e) != null && (lVarN instanceof p478xd.g)) {
                        lVarN = ((p478xd.g) lVarN).o(dVar);
                    }
                    if (i10 < length) {
                        cVar3.g(lVarN);
                    } else {
                        cVar3.g(lVarN);
                    }
                } else if (i10 < length || (cVar = cVarArr[i10]) == null) {
                    cVar3.g(lVarN);
                } else {
                    cVar.g(lVarN);
                }
            }
        }
        p478xd.a aVar = this.f87403f;
        if (aVar != null) {
            p303od.l<?> lVar = aVar.f83780c;
            if (lVar instanceof h) {
                p303od.l<?> lVarQ = wVar.q(lVar, aVar.f83778a);
                aVar.f83780c = lVarQ;
                if (lVarQ instanceof C7078t) {
                    aVar.f83781d = (C7078t) lVarQ;
                }
            }
        }
    }

    @Override // p303od.l
    public void g(Object obj, f fVar, w wVar, d dVar) throws IOException {
        if (this.f87406j != null) {
            fVar.h(obj);
            o(obj, fVar, wVar, dVar);
            return;
        }
        fVar.h(obj);
        p264md.a aVarQ = q(dVar, obj, k.START_OBJECT);
        dVar.e(fVar, aVarQ);
        if (this.f87404g != null) {
            u(wVar);
            throw null;
        }
        t(obj, fVar, wVar);
        dVar.f(fVar, aVarQ);
    }

    @Override // p303od.l
    public final boolean i() {
        return this.f87406j != null;
    }

    public final void o(Object obj, f fVar, w wVar, d dVar) throws IOException {
        j jVar = this.f87406j;
        t tVarJ = wVar.j(obj, jVar.f85227c);
        Object obj2 = tVarJ.f85258b;
        boolean z10 = jVar.f85229e;
        p303od.l<Object> lVar = jVar.f85228d;
        if (obj2 != null && (tVarJ.f85259c || z10)) {
            fVar.getClass();
            lVar.f(tVarJ.f85258b, fVar, wVar);
            return;
        }
        if (obj2 == null) {
            tVarJ.f85258b = tVarJ.f85257a.c(obj);
        }
        Object obj3 = tVarJ.f85258b;
        if (z10) {
            lVar.f(obj3, fVar, wVar);
            return;
        }
        p264md.a aVarQ = q(dVar, obj, k.START_OBJECT);
        dVar.e(fVar, aVarQ);
        tVarJ.f85259c = true;
        fVar.getClass();
        p205jd.e eVar = jVar.f85226b;
        if (eVar != null) {
            fVar.o(eVar);
            lVar.f(tVarJ.f85258b, fVar, wVar);
        }
        if (this.f87404g != null) {
            u(wVar);
            throw null;
        }
        t(obj, fVar, wVar);
        dVar.f(fVar, aVarQ);
    }

    public final void p(Object obj, f fVar, w wVar, boolean z10) throws IOException {
        j jVar = this.f87406j;
        t tVarJ = wVar.j(obj, jVar.f85227c);
        Object obj2 = tVarJ.f85258b;
        boolean z11 = jVar.f85229e;
        p303od.l<Object> lVar = jVar.f85228d;
        if (obj2 != null && (tVarJ.f85259c || z11)) {
            lVar.f(obj2, fVar, wVar);
            return;
        }
        if (obj2 == null) {
            tVarJ.f85258b = tVarJ.f85257a.c(obj);
        }
        Object obj3 = tVarJ.f85258b;
        if (z11) {
            lVar.f(obj3, fVar, wVar);
            return;
        }
        if (z10) {
            fVar.l0(obj);
        }
        tVarJ.f85259c = true;
        p205jd.e eVar = jVar.f85226b;
        if (eVar != null) {
            fVar.o(eVar);
            lVar.f(tVarJ.f85258b, fVar, wVar);
        }
        if (this.f87404g != null) {
            u(wVar);
            throw null;
        }
        t(obj, fVar, wVar);
        if (z10) {
            fVar.m();
        }
    }

    public final p264md.a q(d dVar, Object obj, k kVar) {
        p422ud.g gVar = this.f87405h;
        if (gVar == null) {
            return dVar.d(obj, kVar);
        }
        Object objK1 = gVar.k1(obj);
        if (objK1 == null) {
            objK1 = "";
        }
        p264md.a aVarD = dVar.d(obj, kVar);
        aVarD.f65461c = objK1;
        return aVarD;
    }

    public abstract AbstractC7063d r();

    public final void t(Object obj, f fVar, w wVar) throws IOException {
        if (this.f87402e != null) {
            wVar.getClass();
        }
        c[] cVarArr = this.f87401d;
        int i10 = 0;
        try {
            int length = cVarArr.length;
            while (i10 < length) {
                c cVar = cVarArr[i10];
                if (cVar != null) {
                    cVar.j(obj, fVar, wVar);
                }
                i10++;
            }
            p478xd.a aVar = this.f87403f;
            if (aVar != null) {
                aVar.a(obj, fVar, wVar);
            }
        } catch (Exception e10) {
            U.n(wVar, e10, obj, i10 != cVarArr.length ? cVarArr[i10].f83792c.f61106a : "[anySetter]");
            throw null;
        } catch (StackOverflowError e11) {
            i iVar = new i(fVar, "Infinite recursion (StackOverflowError)", e11);
            iVar.d(new i.a(obj, i10 != cVarArr.length ? cVarArr[i10].f83792c.f61106a : "[anySetter]"));
            throw iVar;
        }
    }

    public final void u(w wVar) throws IOException {
        if (this.f87402e != null) {
            wVar.getClass();
        }
        l(this.f87404g, wVar);
        throw null;
    }

    public abstract AbstractC7063d v(Object obj);

    public abstract AbstractC7063d w(Set<String> set);

    public abstract AbstractC7063d x(j jVar);

    public AbstractC7063d(AbstractC7063d abstractC7063d, j jVar, Object obj) {
        super(abstractC7063d.f87388a);
        this.f87400c = abstractC7063d.f87400c;
        this.f87401d = abstractC7063d.f87401d;
        this.f87402e = abstractC7063d.f87402e;
        this.f87405h = abstractC7063d.f87405h;
        this.f87403f = abstractC7063d.f87403f;
        this.f87406j = jVar;
        this.f87404g = obj;
        this.f87407k = abstractC7063d.f87407k;
    }

    public AbstractC7063d(AbstractC7063d abstractC7063d, Set<String> set) {
        super(abstractC7063d.f87388a);
        this.f87400c = abstractC7063d.f87400c;
        c[] cVarArr = abstractC7063d.f87401d;
        c[] cVarArr2 = abstractC7063d.f87402e;
        int length = cVarArr.length;
        ArrayList arrayList = new ArrayList(length);
        ArrayList arrayList2 = cVarArr2 == null ? null : new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            c cVar = cVarArr[i10];
            if (!set.contains(cVar.f83792c.f61106a)) {
                arrayList.add(cVar);
                if (cVarArr2 != null) {
                    arrayList2.add(cVarArr2[i10]);
                }
            }
        }
        this.f87401d = (c[]) arrayList.toArray(new c[arrayList.size()]);
        this.f87402e = arrayList2 != null ? (c[]) arrayList2.toArray(new c[arrayList2.size()]) : null;
        this.f87405h = abstractC7063d.f87405h;
        this.f87403f = abstractC7063d.f87403f;
        this.f87406j = abstractC7063d.f87406j;
        this.f87404g = abstractC7063d.f87404g;
        this.f87407k = abstractC7063d.f87407k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC7063d(AbstractC7063d abstractC7063d, n nVar) {
        super(abstractC7063d.f87388a);
        c[] cVarArrS = s(abstractC7063d.f87401d, nVar);
        c[] cVarArrS2 = s(abstractC7063d.f87402e, nVar);
        this.f87400c = abstractC7063d.f87400c;
        this.f87401d = cVarArrS;
        this.f87402e = cVarArrS2;
        this.f87405h = abstractC7063d.f87405h;
        this.f87403f = abstractC7063d.f87403f;
        this.f87406j = abstractC7063d.f87406j;
        this.f87404g = abstractC7063d.f87404g;
        this.f87407k = abstractC7063d.f87407k;
    }
}
