package p422ud;

import Bd.e;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import p164hd.InterfaceC5008b;
import p164hd.InterfaceC5011e;
import p164hd.InterfaceC5013g;
import p303od.a;
import p303od.g;
import p303od.n;
import p303od.r;
import p303od.s;
import p303od.u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f76834a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f76836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f76837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C6303a f76838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F<?> f76839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f76840g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f76841h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f76843j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LinkedHashMap<String, x> f76844k;
    public LinkedList<x> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LinkedList<g> f76845m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LinkedList<h> f76846n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public LinkedList<g> f76847o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LinkedList<g> f76848p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public HashSet<String> f76849q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LinkedHashMap<Object, g> f76850r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f76835b = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f76842i = "set";

    /* JADX WARN: Code duplicated, block: B:17:0x0067  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f5  */
    public w(g gVar, u uVar, C6303a c6303a) {
        F.a aVar;
        this.f76834a = uVar;
        this.f76836c = uVar.g(n.USE_STD_BEAN_NAMING);
        this.f76837d = gVar;
        this.f76838e = c6303a;
        if (uVar.g(n.USE_ANNOTATIONS)) {
            this.f76841h = true;
            this.f76840g = uVar.c();
        } else {
            this.f76841h = false;
            this.f76840g = u.f76827a;
        }
        Class<?> cls = gVar.f67370b;
        uVar.f74290h.getClass();
        F.a aVar2 = F.a.f76728f;
        int i10 = p342qd.g.l;
        if ((uVar.f74282a & i10) != i10) {
            if (uVar.g(n.AUTO_DETECT_FIELDS)) {
                aVar = aVar2;
            } else {
                InterfaceC5011e.b bVar = InterfaceC5011e.b.NONE;
                if (bVar == InterfaceC5011e.b.DEFAULT) {
                    aVar2.getClass();
                    bVar = aVar2.f76733e;
                }
                InterfaceC5011e.b bVar2 = bVar;
                if (aVar2.f76733e == bVar2) {
                    aVar = aVar2;
                } else {
                    aVar = new F.a(aVar2.f76729a, aVar2.f76730b, aVar2.f76731c, aVar2.f76732d, bVar2);
                }
            }
            if (!uVar.g(n.AUTO_DETECT_GETTERS)) {
                InterfaceC5011e.b bVar3 = InterfaceC5011e.b.NONE;
                if (bVar3 == InterfaceC5011e.b.DEFAULT) {
                    aVar.getClass();
                    bVar3 = aVar2.f76729a;
                }
                InterfaceC5011e.b bVar4 = bVar3;
                if (aVar.f76729a != bVar4) {
                    aVar = new F.a(bVar4, aVar.f76730b, aVar.f76731c, aVar.f76732d, aVar.f76733e);
                }
            }
            if (!uVar.g(n.AUTO_DETECT_IS_GETTERS)) {
                InterfaceC5011e.b bVar5 = InterfaceC5011e.b.NONE;
                if (bVar5 == InterfaceC5011e.b.DEFAULT) {
                    aVar.getClass();
                    bVar5 = aVar2.f76730b;
                }
                InterfaceC5011e.b bVar6 = bVar5;
                if (aVar.f76730b != bVar6) {
                    aVar = new F.a(aVar.f76729a, bVar6, aVar.f76731c, aVar.f76732d, aVar.f76733e);
                }
            }
            if (!uVar.g(n.AUTO_DETECT_SETTERS)) {
                InterfaceC5011e.b bVar7 = InterfaceC5011e.b.NONE;
                if (bVar7 == InterfaceC5011e.b.DEFAULT) {
                    aVar.getClass();
                    bVar7 = aVar2.f76731c;
                }
                InterfaceC5011e.b bVar8 = bVar7;
                if (aVar.f76731c != bVar8) {
                    aVar = new F.a(aVar.f76729a, aVar.f76730b, bVar8, aVar.f76732d, aVar.f76733e);
                }
            }
            if (uVar.g(n.AUTO_DETECT_CREATORS)) {
                aVar2 = aVar;
            } else {
                InterfaceC5011e.b bVar9 = InterfaceC5011e.b.NONE;
                if (bVar9 == InterfaceC5011e.b.DEFAULT) {
                    aVar.getClass();
                    bVar9 = aVar2.f76732d;
                }
                InterfaceC5011e.b bVar10 = bVar9;
                if (aVar.f76732d == bVar10) {
                    aVar2 = aVar;
                } else {
                    aVar2 = new F.a(aVar.f76729a, aVar.f76730b, aVar.f76731c, bVar10, aVar.f76733e);
                }
            }
        }
        this.f76839f = uVar.c().b(c6303a, aVar2);
    }

    public static void e(x xVar, LinkedList linkedList) {
        if (linkedList != null) {
            String str = xVar.f76856f.f67400a;
            int size = linkedList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((x) linkedList.get(i10)).f76856f.f67400a.equals(str)) {
                    linkedList.set(i10, xVar);
                    return;
                }
            }
        }
    }

    public final void a(LinkedHashMap linkedHashMap, k kVar) {
        x xVarD;
        InterfaceC5013g.a aVarD;
        a aVar = this.f76840g;
        String strI = aVar.i(kVar);
        if (strI == null) {
            strI = "";
        }
        r rVarN = aVar.n(kVar);
        boolean z10 = (rVarN == null || rVarN.c()) ? false : true;
        u uVar = this.f76834a;
        if (!z10) {
            if (strI.isEmpty() || (aVarD = aVar.d(uVar, kVar.f76783d)) == null || aVarD == InterfaceC5013g.a.DISABLED) {
                return;
            } else {
                rVarN = r.a(strI);
            }
        }
        r rVar = rVarN;
        if (z10 && strI.isEmpty()) {
            String str = rVar.f67400a;
            xVarD = (x) linkedHashMap.get(str);
            if (xVarD == null) {
                x xVar = new x(uVar, this.f76840g, this.f76835b, rVar, rVar);
                linkedHashMap.put(str, xVar);
                xVarD = xVar;
            }
        } else {
            xVarD = d(linkedHashMap, strI);
        }
        x xVar2 = xVarD;
        xVar2.f76858h = new x.e<>(kVar, xVar2.f76858h, rVar, z10, true, false);
        this.l.add(xVar2);
    }

    public final void b(String str) {
        if (this.f76835b) {
            return;
        }
        if (this.f76849q == null) {
            this.f76849q = new HashSet<>();
        }
        this.f76849q.add(str);
    }

    public final void c(InterfaceC5008b.a aVar, g gVar) {
        if (aVar == null) {
            return;
        }
        if (this.f76850r == null) {
            this.f76850r = new LinkedHashMap<>();
        }
        LinkedHashMap<Object, g> linkedHashMap = this.f76850r;
        Object obj = aVar.f59195a;
        g gVarPut = linkedHashMap.put(obj, gVar);
        if (gVarPut == null || gVarPut.getClass() != gVar.getClass()) {
            return;
        }
        throw new IllegalArgumentException("Duplicate injectable value with id '" + String.valueOf(obj) + "' (of type " + obj.getClass().getName() + ")");
    }

    public final x d(LinkedHashMap linkedHashMap, String str) {
        x xVar = (x) linkedHashMap.get(str);
        if (xVar != null) {
            return xVar;
        }
        r rVarA = r.a(str);
        x xVar2 = new x(this.f76834a, this.f76840g, this.f76835b, rVarA, rVarA);
        linkedHashMap.put(str, xVar2);
        return xVar2;
    }

    /* JADX WARN: Code duplicated, block: B:173:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:405:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:407:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:436:0x0775  */
    /* JADX WARN: Code duplicated, block: B:447:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:450:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:451:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:456:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:459:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:463:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:467:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:471:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:475:0x0806  */
    /* JADX WARN: Code duplicated, block: B:478:0x0814 A[LOOP:15: B:476:0x080e->B:478:0x0814, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:481:0x082a  */
    /* JADX WARN: Code duplicated, block: B:482:0x0831  */
    /* JADX WARN: Code duplicated, block: B:489:0x0843  */
    /* JADX WARN: Code duplicated, block: B:491:0x0849  */
    /* JADX WARN: Code duplicated, block: B:492:0x084f  */
    /* JADX WARN: Code duplicated, block: B:496:0x0864 A[LOOP:16: B:494:0x085e->B:496:0x0864, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:499:0x087a  */
    /* JADX WARN: Code duplicated, block: B:501:0x087e  */
    /* JADX WARN: Code duplicated, block: B:503:0x0888  */
    /* JADX WARN: Code duplicated, block: B:506:0x0896  */
    /* JADX WARN: Code duplicated, block: B:510:0x08ad  */
    /* JADX WARN: Code duplicated, block: B:514:0x08b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:515:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:518:0x08cc A[LOOP:19: B:516:0x08c6->B:518:0x08cc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:523:0x08e8  */
    /* JADX WARN: Code duplicated, block: B:629:0x07fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:634:0x08b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:636:0x08a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:? A[LOOP:18: B:504:0x0890->B:637:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:640:0x08f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:642:0x08e2 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:405:0x06dc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:499:0x087a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final void f() {
        F<?> f10;
        a aVar;
        s sVar;
        Boolean boolG;
        boolean zBooleanValue;
        String[] strArrF;
        int size;
        Map<? extends Object, ? extends Object> linkedHashMap;
        LinkedHashMap linkedHashMap2;
        Collection<x> collectionValues;
        String strT;
        TreeMap treeMap;
        int i10;
        x xVar;
        Iterator<Map.Entry<String, x>> it;
        x.e<C6307e> eVarB;
        x.e<h> eVarB2;
        x.e<h> eVarB3;
        x.e<k> eVarB4;
        x[] xVarArr;
        int i11;
        r rVar;
        String strC;
        x xVar2;
        x.e<k> eVar;
        x.e<h> eVar2;
        x.e<C6307e> eVar3;
        x.e<h> eVar4;
        hd.s.a aVarT;
        x.e<h> eVar5;
        x.e<C6307e> eVar6;
        x.e<k> eVar7;
        x.e<h> eVar8;
        boolean z10;
        int i12;
        String strI;
        boolean zA;
        String strI2;
        boolean z11;
        r rVar2;
        boolean z12;
        boolean zA2;
        boolean z13;
        boolean z14;
        boolean z15;
        int i13 = 1;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        u uVar = this.f76834a;
        boolean z16 = this.f76835b;
        boolean z17 = (z16 || uVar.g(n.ALLOW_FINAL_FIELDS_AS_MUTATORS)) ? false : true;
        boolean zG = uVar.g(n.PROPAGATE_TRANSIENT_MARKER);
        C6303a c6303a = this.f76838e;
        Iterator it2 = c6303a.i1().iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            f10 = this.f76839f;
            aVar = this.f76840g;
            if (!zHasNext) {
                break;
            }
            C6307e c6307e = (C6307e) it2.next();
            String strI3 = aVar.i(c6307e);
            Boolean bool = Boolean.TRUE;
            if (bool.equals(aVar.S(c6307e))) {
                if (this.f76848p == null) {
                    this.f76848p = new LinkedList<>();
                }
                this.f76848p.add(c6307e);
            } else if (bool.equals(aVar.R(c6307e))) {
                if (this.f76847o == null) {
                    this.f76847o = new LinkedList<>();
                }
                this.f76847o.add(c6307e);
            } else {
                if (strI3 == null) {
                    strI3 = c6307e.f76761d.getName();
                }
                r rVarO = z16 ? aVar.o(c6307e) : aVar.n(c6307e);
                boolean z18 = rVarO != null;
                if (z18 && rVarO.c()) {
                    rVarO = r.b(strI3, null);
                    z13 = false;
                } else {
                    z13 = z18;
                }
                r rVar3 = rVarO;
                boolean zA3 = rVar3 != null;
                if (!zA3) {
                    F.a aVar2 = (F.a) f10;
                    aVar2.getClass();
                    zA3 = aVar2.f76733e.a(c6307e.f76761d);
                }
                boolean zV = aVar.V(c6307e);
                if (!Modifier.isTransient(c6307e.f76761d.getModifiers()) || z18) {
                    z14 = zA3;
                    z15 = zV;
                } else {
                    z15 = zG ? true : zV;
                    z14 = false;
                }
                if (!z17 || rVar3 != null || z15 || !Modifier.isFinal(c6307e.f76761d.getModifiers())) {
                    x xVarD = d(linkedHashMap3, strI3);
                    xVarD.f76857g = new x.e<>(c6307e, xVarD.f76857g, rVar3, z13, z14, z15);
                }
            }
        }
        for (h hVar : c6303a.j1()) {
            int length = hVar.r1().length;
            Method method = hVar.f76772e;
            boolean z19 = this.f76836c;
            if (length == 0) {
                Class<?> returnType = method.getReturnType();
                if (returnType != Void.TYPE && returnType != Void.class) {
                    Boolean bool2 = Boolean.TRUE;
                    if (bool2.equals(aVar.P(hVar))) {
                        if (this.f76845m == null) {
                            this.f76845m = new LinkedList<>();
                        }
                        this.f76845m.add(hVar);
                    } else if (bool2.equals(aVar.S(hVar))) {
                        if (this.f76848p == null) {
                            this.f76848p = new LinkedList<>();
                        }
                        this.f76848p.add(hVar);
                    } else {
                        r rVarO2 = aVar.o(hVar);
                        int i14 = rVarO2 != null ? i13 : 0;
                        if (i14 == 0) {
                            strI2 = aVar.i(hVar);
                            if (strI2 == null) {
                                strI2 = e.d(hVar, method.getName(), z19);
                            }
                            if (strI2 == null) {
                                strI2 = e.c(hVar, method.getName(), z19);
                                if (strI2 != null) {
                                    F.a aVar3 = (F.a) f10;
                                    aVar3.getClass();
                                    zA2 = aVar3.f76730b.a(method);
                                }
                            } else {
                                F.a aVar4 = (F.a) f10;
                                aVar4.getClass();
                                zA2 = aVar4.f76729a.a(method);
                            }
                            rVar2 = rVarO2;
                            z12 = i14;
                            z11 = zA2;
                        } else {
                            strI2 = aVar.i(hVar);
                            if (strI2 == null) {
                                String name = method.getName();
                                String strC2 = e.c(hVar, name, z19);
                                strI2 = strC2 == null ? e.d(hVar, name, z19) : strC2;
                            }
                            if (strI2 == null) {
                                strI2 = method.getName();
                            }
                            if (rVarO2.c()) {
                                rVarO2 = r.b(strI2, null);
                                i14 = 0;
                            }
                            z11 = i13;
                            rVar2 = rVarO2;
                            z12 = i14;
                        }
                        boolean zV2 = aVar.V(hVar);
                        x xVarD2 = d(linkedHashMap3, strI2);
                        xVarD2.f76859j = new x.e<>(hVar, xVarD2.f76859j, rVar2, z12, z11, zV2);
                    }
                }
                i12 = i13;
            } else if (length == i13) {
                r rVarN = aVar == null ? null : aVar.n(hVar);
                int i15 = rVarN != null ? i13 : 0;
                String str = this.f76842i;
                if (i15 == 0) {
                    String strI4 = aVar == null ? null : aVar.i(hVar);
                    i12 = i13;
                    if (strI4 == null) {
                        String name2 = method.getName();
                        strI4 = name2.startsWith(str) ? z19 ? e.e(str.length(), name2) : e.b(str.length(), name2) : null;
                    }
                    if (strI4 != null) {
                        F.a aVar5 = (F.a) f10;
                        aVar5.getClass();
                        zA = aVar5.f76731c.a(method);
                        strI = strI4;
                    }
                } else {
                    i12 = i13;
                    strI = aVar == null ? null : aVar.i(hVar);
                    if (strI == null) {
                        String name3 = method.getName();
                        strI = name3.startsWith(str) ? z19 ? e.e(str.length(), name3) : e.b(str.length(), name3) : null;
                    }
                    if (strI == null) {
                        strI = method.getName();
                    }
                    if (rVarN.c()) {
                        rVarN = r.b(strI, null);
                        i15 = 0;
                    }
                    zA = i12;
                }
                r rVar4 = rVarN;
                boolean z20 = i15;
                boolean zV3 = aVar == null ? false : aVar.V(hVar);
                x xVarD3 = d(linkedHashMap3, strI);
                xVarD3.f76860k = new x.e<>(hVar, xVarD3.f76860k, rVar4, z20, zA, zV3);
            } else {
                i12 = i13;
                if (length == 2 && aVar != null && Boolean.TRUE.equals(aVar.R(hVar))) {
                    if (this.f76846n == null) {
                        this.f76846n = new LinkedList<>();
                    }
                    this.f76846n.add(hVar);
                }
            }
            i13 = i12;
        }
        int i16 = i13;
        Boolean boolValueOf = c6303a.f76735H;
        if (boolValueOf == null) {
            Annotation[] annotationArr = Bd.g.f1245a;
            Class<?> cls = c6303a.f76737c;
            if (Modifier.isStatic(cls.getModifiers())) {
                z10 = 0;
            } else if ((Bd.g.n(cls) ? null : cls.getEnclosingClass()) != null) {
                z10 = i16;
            } else {
                z10 = 0;
            }
            boolValueOf = Boolean.valueOf(z10);
            c6303a.f76735H = boolValueOf;
        }
        if (!boolValueOf.booleanValue() && this.f76841h) {
            for (C6305c c6305c : c6303a.h1().f76748b) {
                if (this.l == null) {
                    this.l = new LinkedList<>();
                }
                int length2 = c6305c.f76755e.getParameterTypes().length;
                for (int i17 = 0; i17 < length2; i17++) {
                    a(linkedHashMap3, c6305c.o1(i17));
                }
            }
            for (h hVar2 : c6303a.h1().f76749c) {
                if (this.l == null) {
                    this.l = new LinkedList<>();
                }
                int length3 = hVar2.r1().length;
                for (int i18 = 0; i18 < length3; i18++) {
                    a(linkedHashMap3, hVar2.o1(i18));
                }
            }
        }
        for (g gVar : c6303a.i1()) {
            c(aVar.j(gVar), gVar);
        }
        for (h hVar3 : c6303a.j1()) {
            int i19 = i16;
            if (hVar3.r1().length != i19) {
                i16 = i19;
            } else {
                c(aVar.j(hVar3), hVar3);
                i16 = 1;
            }
        }
        Iterator<x> it3 = linkedHashMap3.values().iterator();
        while (it3.hasNext()) {
            x next = it3.next();
            if (!x.C(next.f76857g) && !x.C(next.f76859j) && !x.C(next.f76860k) && !x.C(next.f76858h)) {
                it3.remove();
            } else if (x.B(next.f76857g) || x.B(next.f76859j) || x.B(next.f76860k) || x.B(next.f76858h)) {
                if (next.x()) {
                    x.e<C6307e> eVarD = next.f76857g;
                    if (eVarD != null) {
                        eVarD = eVarD.d();
                    }
                    next.f76857g = eVarD;
                    x.e<h> eVarD2 = next.f76859j;
                    if (eVarD2 != null) {
                        eVarD2 = eVarD2.d();
                    }
                    next.f76859j = eVarD2;
                    x.e<h> eVarD3 = next.f76860k;
                    if (eVarD3 != null) {
                        eVarD3 = eVarD3.d();
                    }
                    next.f76860k = eVarD3;
                    x.e<k> eVarD4 = next.f76858h;
                    if (eVarD4 != null) {
                        eVarD4 = eVarD4.d();
                    }
                    next.f76858h = eVarD4;
                    if (!next.a()) {
                        b(next.t());
                    }
                } else {
                    it3.remove();
                    b(next.t());
                }
            }
        }
        boolean zG2 = uVar.g(n.INFER_PROPERTY_MUTATORS);
        for (x xVar3 : linkedHashMap3.values()) {
            hd.s.a aVar6 = hd.s.a.AUTO;
            boolean z21 = xVar3.f76852b;
            a aVar7 = xVar3.f76854d;
            if (aVar7 == null || (!z21 ? ((eVar = xVar3.f76858h) == null || (aVarT = aVar7.t(eVar.f76866a)) == null || aVarT == aVar6) && (((eVar2 = xVar3.f76860k) == null || (aVarT = aVar7.t(eVar2.f76866a)) == null || aVarT == aVar6) && (((eVar3 = xVar3.f76857g) == null || (aVarT = aVar7.t(eVar3.f76866a)) == null || aVarT == aVar6) && ((eVar4 = xVar3.f76859j) == null || (aVarT = aVar7.t(eVar4.f76866a)) == null || aVarT == aVar6))) : ((eVar5 = xVar3.f76859j) == null || (aVarT = aVar7.t(eVar5.f76866a)) == null || aVarT == aVar6) && (((eVar6 = xVar3.f76857g) == null || (aVarT = aVar7.t(eVar6.f76866a)) == null || aVarT == aVar6) && (((eVar7 = xVar3.f76858h) == null || (aVarT = aVar7.t(eVar7.f76866a)) == null || aVarT == aVar6) && ((eVar8 = xVar3.f76860k) == null || (aVarT = aVar7.t(eVar8.f76866a)) == null || aVarT == aVar6))))) {
                aVarT = null;
            }
            if (aVarT != null) {
                aVar6 = aVarT;
            }
            int i20 = x.a.f76862a[aVar6.ordinal()];
            if (i20 == 1) {
                xVar3.f76860k = null;
                xVar3.f76858h = null;
                if (!z21) {
                    xVar3.f76857g = null;
                }
            } else if (i20 != 2) {
                if (i20 != 3) {
                    x.e<h> eVarE = xVar3.f76859j;
                    if (eVarE != null) {
                        eVarE = eVarE.e();
                    }
                    xVar3.f76859j = eVarE;
                    x.e<k> eVarE2 = xVar3.f76858h;
                    if (eVarE2 != null) {
                        eVarE2 = eVarE2.e();
                    }
                    xVar3.f76858h = eVarE2;
                    if (!zG2 || xVar3.f76859j == null) {
                        x.e<C6307e> eVarE3 = xVar3.f76857g;
                        if (eVarE3 != null) {
                            eVarE3 = eVarE3.e();
                        }
                        xVar3.f76857g = eVarE3;
                        x.e<h> eVarE4 = xVar3.f76860k;
                        if (eVarE4 != null) {
                            eVarE4 = eVarE4.e();
                        }
                        xVar3.f76860k = eVarE4;
                    }
                } else {
                    xVar3.f76859j = null;
                    if (z21) {
                        xVar3.f76857g = null;
                    }
                }
            }
            if (aVar6 == hd.s.a.READ_ONLY) {
                b(xVar3.t());
            }
        }
        Iterator<Map.Entry<String, x>> it4 = linkedHashMap3.entrySet().iterator();
        LinkedList<x> linkedList = null;
        while (it4.hasNext()) {
            x value = it4.next().getValue();
            Set setF = x.F(value.f76858h, x.F(value.f76860k, x.F(value.f76859j, x.F(value.f76857g, null))));
            if (setF == null) {
                setF = Collections.EMPTY_SET;
            }
            if (!setF.isEmpty()) {
                it4.remove();
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                if (setF.size() == 1) {
                    linkedList.add(new x(value, (r) setF.iterator().next()));
                } else {
                    HashMap map = new HashMap();
                    Set set = setF;
                    value.E(set, map, value.f76857g);
                    value.E(set, map, value.f76859j);
                    value.E(set, map, value.f76860k);
                    value.E(set, map, value.f76858h);
                    linkedList.addAll(map.values());
                }
            }
        }
        if (linkedList != null) {
            for (x xVar4 : linkedList) {
                String strT2 = xVar4.t();
                x xVar5 = linkedHashMap3.get(strT2);
                if (xVar5 == null) {
                    linkedHashMap3.put(strT2, xVar4);
                } else {
                    xVar5.J(xVar4);
                }
                e(xVar4, this.l);
                HashSet<String> hashSet = this.f76849q;
                if (hashSet != null) {
                    hashSet.remove(strT2);
                }
            }
        }
        for (x xVar6 : linkedHashMap3.values()) {
            if (z16) {
                x.e<h> eVar9 = xVar6.f76859j;
                if (eVar9 != null) {
                    xVar6.f76859j = x.D(xVar6.f76859j, x.I(0, eVar9, xVar6.f76857g, xVar6.f76858h, xVar6.f76860k));
                } else {
                    x.e<C6307e> eVar10 = xVar6.f76857g;
                    if (eVar10 != null) {
                        xVar6.f76857g = x.D(xVar6.f76857g, x.I(0, eVar10, xVar6.f76858h, xVar6.f76860k));
                    }
                }
            } else {
                x.e<k> eVar11 = xVar6.f76858h;
                if (eVar11 != null) {
                    xVar6.f76858h = x.D(xVar6.f76858h, x.I(0, eVar11, xVar6.f76860k, xVar6.f76857g, xVar6.f76859j));
                } else {
                    x.e<h> eVar12 = xVar6.f76860k;
                    if (eVar12 != null) {
                        xVar6.f76860k = x.D(xVar6.f76860k, x.I(0, eVar12, xVar6.f76857g, xVar6.f76859j));
                    } else {
                        x.e<C6307e> eVar13 = xVar6.f76857g;
                        if (eVar13 != null) {
                            xVar6.f76857g = x.D(xVar6.f76857g, x.I(0, eVar13, xVar6.f76859j));
                        }
                    }
                }
            }
        }
        Object objP = aVar.p(c6303a);
        if (objP != null) {
            if (objP instanceof s) {
                sVar = (s) objP;
            } else {
                Class cls2 = (Class) objP;
                if (cls2 != s.class) {
                    if (!s.class.isAssignableFrom(cls2)) {
                        throw new IllegalStateException("AnnotationIntrospector returned Class " + cls2.getName() + "; expected Class<PropertyNamingStrategy>");
                    }
                    uVar.e();
                    sVar = (s) Bd.g.e(cls2, uVar.g(n.CAN_OVERRIDE_ACCESS_MODIFIERS));
                }
            }
            if (sVar != null) {
                xVarArr = (x[]) linkedHashMap3.values().toArray(new x[linkedHashMap3.size()]);
                linkedHashMap3.clear();
                for (x xVar7 : xVarArr) {
                    rVar = xVar7.f76855e;
                    if ((!x.z(xVar7.f76857g) || x.z(xVar7.f76859j) || x.z(xVar7.f76860k) || x.z(xVar7.f76858h)) && !uVar.g(n.ALLOW_EXPLICIT_PROPERTY_RENAMING)) {
                        strC = null;
                    } else if (z16) {
                        if (xVar7.f76859j != null) {
                            xVar7.r();
                            strC = sVar.c(rVar.f67400a);
                        } else if (xVar7.f76857g != null) {
                            xVar7.q();
                            strC = sVar.b(rVar.f67400a);
                        } else {
                            strC = null;
                        }
                    } else if (xVar7.f76860k != null) {
                        xVar7.v();
                        strC = sVar.d(rVar.f67400a);
                    } else if (xVar7.f76858h != null) {
                        xVar7.p();
                        strC = sVar.a(rVar.f67400a);
                    } else if (xVar7.f76857g != null) {
                        xVar7.q();
                        strC = sVar.b(rVar.f67400a);
                    } else if (xVar7.f76859j != null) {
                        xVar7.r();
                        strC = sVar.c(rVar.f67400a);
                    } else {
                        strC = null;
                    }
                    if (strC != null || rVar.f67400a.equals(strC)) {
                        strC = rVar.f67400a;
                    } else {
                        r rVar5 = xVar7.f76855e;
                        rVar5.getClass();
                        r rVar6 = strC.equals(rVar5.f67400a) ? rVar5 : new r(strC, rVar5.f67401b);
                        if (rVar6 != rVar5) {
                            xVar7 = new x(xVar7, rVar6);
                        }
                    }
                    xVar2 = linkedHashMap3.get(strC);
                    if (xVar2 == null) {
                        linkedHashMap3.put(strC, xVar7);
                    } else {
                        xVar2.J(xVar7);
                    }
                    e(xVar7, this.l);
                }
            }
            for (x xVar8 : linkedHashMap3.values()) {
                eVarB = xVar8.f76857g;
                if (eVarB != null) {
                    eVarB = eVarB.b();
                }
                xVar8.f76857g = eVarB;
                eVarB2 = xVar8.f76859j;
                if (eVarB2 != null) {
                    eVarB2 = eVarB2.b();
                }
                xVar8.f76859j = eVarB2;
                eVarB3 = xVar8.f76860k;
                if (eVarB3 != null) {
                    eVarB3 = eVarB3.b();
                }
                xVar8.f76860k = eVarB3;
                eVarB4 = xVar8.f76858h;
                if (eVarB4 == null) {
                    eVarB4 = eVarB4.b();
                }
                xVar8.f76858h = eVarB4;
            }
            if (uVar.g(n.USE_WRAPPER_NAME_AS_PROPERTY_NAME)) {
                it = linkedHashMap3.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().L();
                }
            }
            boolG = aVar.G(c6303a);
            if (boolG == null) {
                zBooleanValue = uVar.g(n.SORT_PROPERTIES_ALPHABETICALLY);
            } else {
                zBooleanValue = boolG.booleanValue();
            }
            strArrF = aVar.F(c6303a);
            if (zBooleanValue || this.l != null || strArrF != null) {
                size = linkedHashMap3.size();
                if (zBooleanValue) {
                    linkedHashMap = new TreeMap<>();
                } else {
                    linkedHashMap = new LinkedHashMap<>(size + size);
                }
                for (x xVar9 : linkedHashMap3.values()) {
                    linkedHashMap.put(xVar9.t(), xVar9);
                }
                linkedHashMap2 = new LinkedHashMap(size + size);
                if (strArrF != null) {
                    for (String strT3 : strArrF) {
                        xVar = (x) linkedHashMap.get(strT3);
                        if (xVar == null) {
                            for (x xVar10 : linkedHashMap3.values()) {
                                if (strT3.equals(xVar10.f76856f.f67400a)) {
                                    strT3 = xVar10.t();
                                    xVar = xVar10;
                                    break;
                                }
                            }
                        }
                        if (xVar != null) {
                            linkedHashMap2.put(strT3, xVar);
                        }
                    }
                }
                collectionValues = this.l;
                if (collectionValues != null) {
                    if (zBooleanValue) {
                        treeMap = new TreeMap();
                        for (x xVar11 : this.l) {
                            treeMap.put(xVar11.t(), xVar11);
                        }
                        collectionValues = treeMap.values();
                    }
                    for (x xVar12 : collectionValues) {
                        strT = xVar12.t();
                        if (linkedHashMap.containsKey(strT)) {
                            linkedHashMap2.put(strT, xVar12);
                        }
                    }
                }
                linkedHashMap2.putAll(linkedHashMap);
                linkedHashMap3.clear();
                linkedHashMap3.putAll(linkedHashMap2);
            }
            this.f76844k = linkedHashMap3;
            this.f76843j = true;
        }
        uVar.f74283b.getClass();
        sVar = null;
        if (sVar != null) {
            xVarArr = (x[]) linkedHashMap3.values().toArray(new x[linkedHashMap3.size()]);
            linkedHashMap3.clear();
            while (i11 < r6) {
                rVar = xVar7.f76855e;
                if (x.z(xVar7.f76857g)) {
                }
                strC = null;
                if (strC != null) {
                    strC = rVar.f67400a;
                } else {
                    strC = rVar.f67400a;
                }
                xVar2 = linkedHashMap3.get(strC);
                if (xVar2 == null) {
                    linkedHashMap3.put(strC, xVar7);
                } else {
                    xVar2.J(xVar7);
                }
                e(xVar7, this.l);
            }
        }
        while (r1.hasNext()) {
            eVarB = xVar8.f76857g;
            if (eVarB != null) {
                eVarB = eVarB.b();
            }
            xVar8.f76857g = eVarB;
            eVarB2 = xVar8.f76859j;
            if (eVarB2 != null) {
                eVarB2 = eVarB2.b();
            }
            xVar8.f76859j = eVarB2;
            eVarB3 = xVar8.f76860k;
            if (eVarB3 != null) {
                eVarB3 = eVarB3.b();
            }
            xVar8.f76860k = eVarB3;
            eVarB4 = xVar8.f76858h;
            if (eVarB4 == null) {
                eVarB4 = eVarB4.b();
            }
            xVar8.f76858h = eVarB4;
        }
        if (uVar.g(n.USE_WRAPPER_NAME_AS_PROPERTY_NAME)) {
            it = linkedHashMap3.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().L();
            }
        }
        boolG = aVar.G(c6303a);
        if (boolG == null) {
            zBooleanValue = uVar.g(n.SORT_PROPERTIES_ALPHABETICALLY);
        } else {
            zBooleanValue = boolG.booleanValue();
        }
        strArrF = aVar.F(c6303a);
        if (zBooleanValue) {
            size = linkedHashMap3.size();
            if (zBooleanValue) {
                linkedHashMap = new TreeMap<>();
            } else {
                linkedHashMap = new LinkedHashMap<>(size + size);
            }
            while (r6.hasNext()) {
                linkedHashMap.put(xVar9.t(), xVar9);
            }
            linkedHashMap2 = new LinkedHashMap(size + size);
            if (strArrF != null) {
                while (i10 < r4) {
                    xVar = (x) linkedHashMap.get(strT3);
                    if (xVar == null) {
                        while (r10.hasNext()) {
                            if (strT3.equals(xVar10.f76856f.f67400a)) {
                                strT3 = xVar10.t();
                                xVar = xVar10;
                                break;
                            }
                        }
                    }
                    if (xVar != null) {
                        linkedHashMap2.put(strT3, xVar);
                    }
                }
            }
            collectionValues = this.l;
            if (collectionValues != null) {
                if (zBooleanValue) {
                    treeMap = new TreeMap();
                    while (r3.hasNext()) {
                        treeMap.put(xVar11.t(), xVar11);
                    }
                    collectionValues = treeMap.values();
                }
                while (r1.hasNext()) {
                    strT = xVar12.t();
                    if (linkedHashMap.containsKey(strT)) {
                        linkedHashMap2.put(strT, xVar12);
                    }
                }
            }
            linkedHashMap2.putAll(linkedHashMap);
            linkedHashMap3.clear();
            linkedHashMap3.putAll(linkedHashMap2);
        } else {
            size = linkedHashMap3.size();
            if (zBooleanValue) {
                linkedHashMap = new TreeMap<>();
            } else {
                linkedHashMap = new LinkedHashMap<>(size + size);
            }
            while (r6.hasNext()) {
                linkedHashMap.put(xVar9.t(), xVar9);
            }
            linkedHashMap2 = new LinkedHashMap(size + size);
            if (strArrF != null) {
                while (i10 < r4) {
                    xVar = (x) linkedHashMap.get(strT3);
                    if (xVar == null) {
                        while (r10.hasNext()) {
                            if (strT3.equals(xVar10.f76856f.f67400a)) {
                                strT3 = xVar10.t();
                                xVar = xVar10;
                                break;
                            }
                        }
                    }
                    if (xVar != null) {
                        linkedHashMap2.put(strT3, xVar);
                    }
                }
            }
            collectionValues = this.l;
            if (collectionValues != null) {
                if (zBooleanValue) {
                    treeMap = new TreeMap();
                    while (r3.hasNext()) {
                        treeMap.put(xVar11.t(), xVar11);
                    }
                    collectionValues = treeMap.values();
                }
                while (r1.hasNext()) {
                    strT = xVar12.t();
                    if (linkedHashMap.containsKey(strT)) {
                        linkedHashMap2.put(strT, xVar12);
                    }
                }
            }
            linkedHashMap2.putAll(linkedHashMap);
            linkedHashMap3.clear();
            linkedHashMap3.putAll(linkedHashMap2);
        }
        this.f76844k = linkedHashMap3;
        this.f76843j = true;
    }

    public final void g(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        throw new IllegalArgumentException("Problem with definition of " + this.f76838e + ": " + str);
    }
}
