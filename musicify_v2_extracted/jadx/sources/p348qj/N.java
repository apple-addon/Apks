package p348qj;

import Bi.i;
import Bi.m;
import D1.c;
import Ei.F;
import Ei.G;
import Ei.InterfaceC1068a;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.L;
import Ei.f0;
import Ei.g0;
import Fi.g;
import Fj.t;
import Yi.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.x;
import p020ai.n;
import p021aj.f;
import p042bi.o;
import p042bi.p;
import p042bi.s;
import p042bi.v;
import p042bi.y;
import p087dj.b;
import p232kj.d;
import p408tj.h;
import p426uj.AbstractC6333z;
import p426uj.C;
import p426uj.C6322n;
import p426uj.H;
import p426uj.M;
import p426uj.O;
import p426uj.S;
import p426uj.T;
import p426uj.V;
import p426uj.W;
import p426uj.Y;
import p426uj.d0;
import p426uj.m0;
import p426uj.p0;
import wj.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6251n f74411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N f74412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f74413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f74414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f74415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f74416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f74417g;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f74418a = new a(b.class, "outerClassId", "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;", 0);

        @Override // kotlin.jvm.internal.x, p445vi.n
        public final Object get(Object obj) {
            return ((b) obj).e();
        }
    }

    public N(C6251n c10, N n10, List<r> typeParameterProtos, String debugName, String str) {
        Map linkedHashMap;
        l.g(c10, "c");
        l.g(typeParameterProtos, "typeParameterProtos");
        l.g(debugName, "debugName");
        this.f74411a = c10;
        this.f74412b = n10;
        this.f74413c = debugName;
        this.f74414d = str;
        C6249l c6249l = c10.f74461a;
        this.f74415e = c6249l.f74441a.f(new F(this, 2));
        this.f74416f = c6249l.f74441a.f(new G(this, 3));
        if (typeParameterProtos.isEmpty()) {
            linkedHashMap = y.f36259a;
        } else {
            linkedHashMap = new LinkedHashMap();
            int i10 = 0;
            for (r rVar : typeParameterProtos) {
                linkedHashMap.put(Integer.valueOf(rVar.f27360d), new p388sj.x(this.f74411a, rVar, i10));
                i10++;
            }
        }
        this.f74417g = linkedHashMap;
    }

    public static H a(H h3, AbstractC6333z abstractC6333z) {
        m mVarM = c.m(h3);
        g annotations = h3.getAnnotations();
        AbstractC6333z abstractC6333zF = i.f(h3);
        List<AbstractC6333z> listD = i.d(h3);
        List listW = v.W(i.g(h3));
        ArrayList arrayList = new ArrayList(p.A(listW, 10));
        Iterator it = listW.iterator();
        while (it.hasNext()) {
            arrayList.add(((d0) it.next()).getType());
        }
        return i.b(mVarM, annotations, abstractC6333zF, listD, arrayList, abstractC6333z, true).L0(h3.I0());
    }

    public static final ArrayList e(Yi.p pVar, N n10) {
        List<Yi.p.b> list = pVar.f27297d;
        l.f(list, "getArgumentList(...)");
        List<Yi.p.b> list2 = list;
        Yi.p pVarA = f.a(pVar, n10.f74411a.f74464d);
        Iterable iterableE = pVarA != null ? e(pVarA, n10) : null;
        if (iterableE == null) {
            iterableE = p042bi.x.f36258a;
        }
        return v.u0(iterableE, list2);
    }

    public static W f(List list, g gVar, Y y10, InterfaceC1078k interfaceC1078k) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(p.A(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((V) it.next()).a(gVar));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            s.D((Iterable) it2.next(), arrayList2);
        }
        W.f77019b.getClass();
        return W.a.j(arrayList2);
    }

    public static final InterfaceC1072e h(N n10, Yi.p pVar, int i10) {
        b bVarA = F.a(n10.f74411a.f74462b, i10);
        Fj.x xVarH = t.H(Fj.p.x(new L(n10, 3), pVar), M.f74410a);
        ArrayList arrayList = new ArrayList();
        Iterator it = xVarH.iterator();
        while (true) {
            Fj.x.a aVar = (Fj.x.a) it;
            if (!aVar.hasNext()) {
                break;
            }
            arrayList.add(aVar.next());
        }
        int iZ = t.z(Fj.p.x(a.f74418a, bVarA));
        while (arrayList.size() < iZ) {
            arrayList.add(0);
        }
        return n10.f74411a.f74461a.l.a(bVarA, arrayList);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    public final List<g0> b() {
        return v.M0(this.f74417g.values());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public final g0 c(int i10) {
        g0 g0Var = (g0) this.f74417g.get(Integer.valueOf(i10));
        if (g0Var != null) {
            return g0Var;
        }
        N n10 = this.f74412b;
        if (n10 != null) {
            return n10.c(i10);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0295  */
    /* JADX WARN: Code duplicated, block: B:112:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:114:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:116:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:119:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:120:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:121:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:123:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:124:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:128:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:135:0x0318  */
    /* JADX WARN: Code duplicated, block: B:136:0x031d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0329  */
    /* JADX WARN: Code duplicated, block: B:146:0x0351  */
    /* JADX WARN: Code duplicated, block: B:147:0x0355  */
    /* JADX WARN: Code duplicated, block: B:149:0x0358  */
    /* JADX WARN: Code duplicated, block: B:150:0x035d  */
    /* JADX WARN: Code duplicated, block: B:153:0x0366  */
    /* JADX WARN: Code duplicated, block: B:154:0x036b  */
    /* JADX WARN: Code duplicated, block: B:156:0x0371  */
    /* JADX WARN: Code duplicated, block: B:157:0x037e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0381  */
    /* JADX WARN: Code duplicated, block: B:160:0x0396  */
    /* JADX WARN: Code duplicated, block: B:162:0x039d  */
    /* JADX WARN: Code duplicated, block: B:163:0x039f  */
    /* JADX WARN: Code duplicated, block: B:167:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:168:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:170:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:171:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:173:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:175:0x03e0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:176:0x01b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x021e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0114  */
    /* JADX WARN: Code duplicated, block: B:54:0x0132  */
    /* JADX WARN: Code duplicated, block: B:57:0x0168  */
    /* JADX WARN: Code duplicated, block: B:59:0x0170  */
    /* JADX WARN: Code duplicated, block: B:61:0x0189 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x018b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0199  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:75:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:89:0x020c  */
    /* JADX WARN: Instruction removed from duplicated block: B:163:0x039f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x01bf, please report this as an issue */
    public final H d(Yi.p proto, boolean z10) {
        Y yD;
        InterfaceC1075h interfaceC1075hH;
        Object next;
        C6249l c6249l;
        InterfaceC1078k interfaceC1078k;
        W wF;
        ArrayList arrayList;
        Iterator it;
        int i10;
        boolean zHasNext;
        p021aj.g gVar;
        List arguments;
        Yi.p pVar;
        H hC;
        C6322n c6322nA;
        boolean z11;
        int size;
        H hC2;
        InterfaceC1075h interfaceC1075hD;
        Ci.f fVarE;
        d0 d0Var;
        AbstractC6333z type;
        InterfaceC1075h interfaceC1075hD2;
        p087dj.c cVarG;
        AbstractC6333z type2;
        InterfaceC1068a interfaceC1068a;
        p087dj.c cVarC;
        int size2;
        int i11;
        Yi.p pVarA;
        Object next2;
        int i12;
        Yi.p.b bVar;
        g0 g0Var;
        Yi.p.b.c cVar;
        int i13;
        p0 p0Var;
        int i14;
        Yi.p pVarA2;
        d0 f0Var;
        l.g(proto, "proto");
        int i15 = proto.f27296c;
        boolean z12 = (i15 & 16) == 16;
        C6251n c6251n = this.f74411a;
        if (z12) {
            if (F.a(c6251n.f74462b, proto.f27302j).f56895c) {
                c6251n.f74461a.f74447g.getClass();
            }
        } else if ((i15 & 128) == 128) {
            if (F.a(c6251n.f74462b, proto.f27304x).f56895c) {
                c6251n.f74461a.f74447g.getClass();
            }
        }
        int i16 = proto.f27296c;
        if ((i16 & 16) == 16) {
            interfaceC1075hH = (InterfaceC1075h) this.f74415e.invoke(Integer.valueOf(proto.f27302j));
            if (interfaceC1075hH == null) {
                interfaceC1075hH = h(this, proto, proto.f27302j);
            }
        } else {
            if ((i16 & 32) == 32) {
                interfaceC1075hH = c(proto.f27303k);
                if (interfaceC1075hH == null) {
                    wj.l lVar = wj.l.f82361a;
                    yD = wj.l.d(k.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER, String.valueOf(proto.f27303k), this.f74414d);
                }
            } else if ((i16 & 64) == 64) {
                String strC = c6251n.f74462b.c(proto.l);
                Iterator<T> it2 = b().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!l.c(((g0) next).getName().e(), strC));
                g0 g0Var2 = (g0) next;
                if (g0Var2 == null) {
                    wj.l lVar2 = wj.l.f82361a;
                    yD = wj.l.d(k.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME, strC, c6251n.f74463c.toString());
                } else {
                    interfaceC1075hH = g0Var2;
                }
            } else if ((i16 & 128) == 128) {
                interfaceC1075hH = (InterfaceC1075h) this.f74416f.invoke(Integer.valueOf(proto.f27304x));
                if (interfaceC1075hH == null) {
                    interfaceC1075hH = h(this, proto, proto.f27304x);
                }
            } else {
                wj.l lVar3 = wj.l.f82361a;
                yD = wj.l.d(k.UNKNOWN_TYPE, new String[0]);
            }
            if (wj.l.f(yD.d())) {
                wj.l lVar4 = wj.l.f82361a;
                k kind = k.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR;
                String[] strArr = {yD.toString()};
                l.g(kind, "kind");
                return wj.l.e(kind, p042bi.x.f36258a, yD, (String[]) Arrays.copyOf(strArr, 1));
            }
            p388sj.a aVar = new p388sj.a(c6251n.f74461a.f74441a, new L(proto, this));
            c6249l = c6251n.f74461a;
            List<V> list = c6249l.f74457r;
            interfaceC1078k = c6251n.f74463c;
            wF = f(list, aVar, yD, interfaceC1078k);
            ArrayList arrayListE = e(proto, this);
            arrayList = new ArrayList(p.A(arrayListE, 10));
            it = arrayListE.iterator();
            i10 = 0;
            while (true) {
                zHasNext = it.hasNext();
                gVar = c6251n.f74464d;
                if (zHasNext) {
                    arguments = v.M0(arrayList);
                    InterfaceC1075h interfaceC1075hD3 = yD.d();
                    if (z10 || !(interfaceC1075hD3 instanceof f0)) {
                        if (p021aj.b.f29150a.c(proto.f27292Q).booleanValue()) {
                            z11 = proto.f27298e;
                            size = yD.getParameters().size() - arguments.size();
                            if (size == 0) {
                                hC2 = C.c(wF, yD, arguments, z11, null);
                                interfaceC1075hD = hC2.n0().d();
                                if (interfaceC1075hD != null) {
                                    fVarE = i.e(interfaceC1075hD);
                                } else {
                                    fVarE = null;
                                }
                                if (l.c(fVarE, Ci.f.a.f2186c) || (d0Var = (d0) v.m0(i.g(hC2))) == null || (type = d0Var.getType()) == null) {
                                    hC2 = null;
                                } else {
                                    interfaceC1075hD2 = type.n0().d();
                                    if (interfaceC1075hD2 != null) {
                                        cVarG = d.g(interfaceC1075hD2);
                                    } else {
                                        cVarG = null;
                                    }
                                    if (type.y().size() == 1 && (l.c(cVarG, Bi.s.f1483g) || l.c(cVarG, O.f74419a))) {
                                        type2 = ((d0) v.z0(type.y())).getType();
                                        l.f(type2, "getType(...)");
                                        if (interfaceC1078k instanceof InterfaceC1068a) {
                                            interfaceC1068a = (InterfaceC1068a) interfaceC1078k;
                                        } else {
                                            interfaceC1068a = null;
                                        }
                                        if (interfaceC1068a != null) {
                                            cVarC = d.c(interfaceC1068a);
                                        } else {
                                            cVarC = null;
                                        }
                                        if (l.c(cVarC, K.f74407a)) {
                                            hC2 = a(hC2, type2);
                                        } else {
                                            hC2 = a(hC2, type2);
                                        }
                                    }
                                }
                            } else if (size != 1) {
                                hC2 = null;
                            } else {
                                size2 = arguments.size() - 1;
                                if (size2 >= 0) {
                                    Y yI = yD.j().w(size2).i();
                                    l.f(yI, "getTypeConstructor(...)");
                                    hC2 = C.c(wF, yI, arguments, z11, null);
                                } else {
                                    hC2 = null;
                                }
                            }
                            if (hC2 == null) {
                                wj.l lVar5 = wj.l.f82361a;
                                hC = wj.l.e(k.INCONSISTENT_SUSPEND_FUNCTION, arguments, yD, new String[0]);
                            } else {
                                hC = hC2;
                            }
                        } else {
                            pVar = null;
                            hC = C.c(wF, yD, arguments, proto.f27298e, null);
                            if (p021aj.b.f29151b.c(proto.f27292Q).booleanValue()) {
                                c6322nA = C6322n.a.a(hC, true);
                                if (c6322nA == null) {
                                    throw new IllegalStateException(("null DefinitelyNotNullType for '" + hC + '\'').toString());
                                }
                                hC = c6322nA;
                            }
                        }
                        i11 = proto.f27296c;
                        if ((i11 & 1024) == 1024) {
                            pVarA = proto.f27290L;
                        } else if ((i11 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 2048) {
                            pVarA = gVar.a(proto.f27291M);
                        } else {
                            pVarA = pVar;
                        }
                        if (pVarA != null) {
                            return p426uj.L.c(hC, d(pVarA, false));
                        }
                        return hC;
                    }
                    f0 f0Var2 = (f0) interfaceC1075hD3;
                    l.g(f0Var2, "<this>");
                    l.g(arguments, "arguments");
                    S s10 = new S();
                    T tA = T.a.a(null, f0Var2, arguments);
                    W.f77019b.getClass();
                    W attributes = W.f77020c;
                    l.g(attributes, "attributes");
                    H hC3 = s10.c(tA, attributes, false, 0, true);
                    List<V> list2 = c6249l.f74457r;
                    ArrayList arrayListS0 = v.s0(aVar, hC3.getAnnotations());
                    hC = hC3.L0(m0.e(hC3) || proto.f27298e).N0(f(list2, arrayListS0.isEmpty() ? g.a.f4448a : new Fi.h(arrayListS0), yD, interfaceC1078k));
                    pVar = null;
                    i11 = proto.f27296c;
                    if ((i11 & 1024) == 1024) {
                        pVarA = proto.f27290L;
                    } else if ((i11 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 2048) {
                        pVarA = gVar.a(proto.f27291M);
                    } else {
                        pVarA = pVar;
                    }
                    if (pVarA != null) {
                        return p426uj.L.c(hC, d(pVarA, false));
                    }
                    return hC;
                }
                next2 = it.next();
                i12 = i10 + 1;
                if (i10 >= 0) {
                    o.z();
                    throw null;
                }
                bVar = (Yi.p.b) next2;
                List<g0> parameters = yD.getParameters();
                l.f(parameters, "getParameters(...)");
                g0Var = (g0) v.e0(i10, parameters);
                cVar = bVar.f27310c;
                if (cVar == Yi.p.b.c.STAR) {
                    l.f(cVar, "getProjection(...)");
                    i13 = I.a.f74404d[cVar.ordinal()];
                    if (i13 != 1) {
                        p0Var = p0.IN_VARIANCE;
                    } else if (i13 != 2) {
                        p0Var = p0.OUT_VARIANCE;
                    } else {
                        if (i13 != 3) {
                            if (i13 != 4) {
                                throw new n();
                            }
                            throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + cVar);
                        }
                        p0Var = p0.INVARIANT;
                    }
                    i14 = bVar.f27309b;
                    if ((i14 & 2) == 2) {
                        pVarA2 = bVar.f27311d;
                    } else if ((i14 & 4) == 4) {
                        pVarA2 = gVar.a(bVar.f27312e);
                    } else {
                        pVarA2 = null;
                    }
                    if (pVarA2 == null) {
                        f0Var = new p426uj.f0(wj.l.c(k.NO_RECORDED_TYPE, bVar.toString()));
                    } else {
                        f0Var = new p426uj.f0(g(pVarA2), p0Var);
                    }
                } else if (g0Var == null) {
                    f0Var = new M(c6249l.f74442b.j());
                } else {
                    f0Var = new O(g0Var);
                }
                arrayList.add(f0Var);
                i10 = i12;
            }
        }
        yD = interfaceC1075hH.i();
        l.f(yD, "getTypeConstructor(...)");
        if (wj.l.f(yD.d())) {
            wj.l lVar6 = wj.l.f82361a;
            k kind2 = k.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR;
            String[] strArr2 = {yD.toString()};
            l.g(kind2, "kind");
            return wj.l.e(kind2, p042bi.x.f36258a, yD, (String[]) Arrays.copyOf(strArr2, 1));
        }
        p388sj.a aVar2 = new p388sj.a(c6251n.f74461a.f74441a, new L(proto, this));
        c6249l = c6251n.f74461a;
        List<V> list3 = c6249l.f74457r;
        interfaceC1078k = c6251n.f74463c;
        wF = f(list3, aVar2, yD, interfaceC1078k);
        ArrayList arrayListE2 = e(proto, this);
        arrayList = new ArrayList(p.A(arrayListE2, 10));
        it = arrayListE2.iterator();
        i10 = 0;
        while (true) {
            zHasNext = it.hasNext();
            gVar = c6251n.f74464d;
            if (zHasNext) {
                arguments = v.M0(arrayList);
                InterfaceC1075h interfaceC1075hD4 = yD.d();
                if (z10) {
                    if (p021aj.b.f29150a.c(proto.f27292Q).booleanValue()) {
                        z11 = proto.f27298e;
                        size = yD.getParameters().size() - arguments.size();
                        if (size == 0) {
                            hC2 = C.c(wF, yD, arguments, z11, null);
                            interfaceC1075hD = hC2.n0().d();
                            if (interfaceC1075hD != null) {
                                fVarE = i.e(interfaceC1075hD);
                            } else {
                                fVarE = null;
                            }
                            if (l.c(fVarE, Ci.f.a.f2186c)) {
                                hC2 = null;
                            } else {
                                interfaceC1075hD2 = type.n0().d();
                                if (interfaceC1075hD2 != null) {
                                    cVarG = d.g(interfaceC1075hD2);
                                } else {
                                    cVarG = null;
                                }
                                if (type.y().size() == 1) {
                                    type2 = ((d0) v.z0(type.y())).getType();
                                    l.f(type2, "getType(...)");
                                    if (interfaceC1078k instanceof InterfaceC1068a) {
                                        interfaceC1068a = (InterfaceC1068a) interfaceC1078k;
                                    } else {
                                        interfaceC1068a = null;
                                    }
                                    if (interfaceC1068a != null) {
                                        cVarC = d.c(interfaceC1068a);
                                    } else {
                                        cVarC = null;
                                    }
                                    if (l.c(cVarC, K.f74407a)) {
                                        hC2 = a(hC2, type2);
                                    } else {
                                        hC2 = a(hC2, type2);
                                    }
                                }
                            }
                        } else if (size != 1) {
                            hC2 = null;
                        } else {
                            size2 = arguments.size() - 1;
                            if (size2 >= 0) {
                                Y yI2 = yD.j().w(size2).i();
                                l.f(yI2, "getTypeConstructor(...)");
                                hC2 = C.c(wF, yI2, arguments, z11, null);
                            } else {
                                hC2 = null;
                            }
                        }
                        if (hC2 == null) {
                            wj.l lVar7 = wj.l.f82361a;
                            hC = wj.l.e(k.INCONSISTENT_SUSPEND_FUNCTION, arguments, yD, new String[0]);
                        } else {
                            hC = hC2;
                        }
                        pVar = null;
                    } else {
                        pVar = null;
                        hC = C.c(wF, yD, arguments, proto.f27298e, null);
                        if (p021aj.b.f29151b.c(proto.f27292Q).booleanValue()) {
                            c6322nA = C6322n.a.a(hC, true);
                            if (c6322nA == null) {
                                throw new IllegalStateException(("null DefinitelyNotNullType for '" + hC + '\'').toString());
                            }
                            hC = c6322nA;
                        }
                    }
                } else if (p021aj.b.f29150a.c(proto.f27292Q).booleanValue()) {
                    z11 = proto.f27298e;
                    size = yD.getParameters().size() - arguments.size();
                    if (size == 0) {
                        hC2 = C.c(wF, yD, arguments, z11, null);
                        interfaceC1075hD = hC2.n0().d();
                        if (interfaceC1075hD != null) {
                            fVarE = i.e(interfaceC1075hD);
                        } else {
                            fVarE = null;
                        }
                        if (l.c(fVarE, Ci.f.a.f2186c)) {
                            hC2 = null;
                        } else {
                            interfaceC1075hD2 = type.n0().d();
                            if (interfaceC1075hD2 != null) {
                                cVarG = d.g(interfaceC1075hD2);
                            } else {
                                cVarG = null;
                            }
                            if (type.y().size() == 1) {
                                type2 = ((d0) v.z0(type.y())).getType();
                                l.f(type2, "getType(...)");
                                if (interfaceC1078k instanceof InterfaceC1068a) {
                                    interfaceC1068a = (InterfaceC1068a) interfaceC1078k;
                                } else {
                                    interfaceC1068a = null;
                                }
                                if (interfaceC1068a != null) {
                                    cVarC = d.c(interfaceC1068a);
                                } else {
                                    cVarC = null;
                                }
                                if (l.c(cVarC, K.f74407a)) {
                                    hC2 = a(hC2, type2);
                                } else {
                                    hC2 = a(hC2, type2);
                                }
                            }
                        }
                    } else if (size != 1) {
                        hC2 = null;
                    } else {
                        size2 = arguments.size() - 1;
                        if (size2 >= 0) {
                            Y yI3 = yD.j().w(size2).i();
                            l.f(yI3, "getTypeConstructor(...)");
                            hC2 = C.c(wF, yI3, arguments, z11, null);
                        } else {
                            hC2 = null;
                        }
                    }
                    if (hC2 == null) {
                        wj.l lVar8 = wj.l.f82361a;
                        hC = wj.l.e(k.INCONSISTENT_SUSPEND_FUNCTION, arguments, yD, new String[0]);
                    } else {
                        hC = hC2;
                    }
                    pVar = null;
                } else {
                    pVar = null;
                    hC = C.c(wF, yD, arguments, proto.f27298e, null);
                    if (p021aj.b.f29151b.c(proto.f27292Q).booleanValue()) {
                        c6322nA = C6322n.a.a(hC, true);
                        if (c6322nA == null) {
                            throw new IllegalStateException(("null DefinitelyNotNullType for '" + hC + '\'').toString());
                        }
                        hC = c6322nA;
                    }
                }
                i11 = proto.f27296c;
                if ((i11 & 1024) == 1024) {
                    pVarA = proto.f27290L;
                } else if ((i11 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 2048) {
                    pVarA = gVar.a(proto.f27291M);
                } else {
                    pVarA = pVar;
                }
                if (pVarA != null) {
                    return p426uj.L.c(hC, d(pVarA, false));
                }
                return hC;
            }
            next2 = it.next();
            i12 = i10 + 1;
            if (i10 >= 0) {
                o.z();
                throw null;
            }
            bVar = (Yi.p.b) next2;
            List<g0> parameters2 = yD.getParameters();
            l.f(parameters2, "getParameters(...)");
            g0Var = (g0) v.e0(i10, parameters2);
            cVar = bVar.f27310c;
            if (cVar == Yi.p.b.c.STAR) {
                l.f(cVar, "getProjection(...)");
                i13 = I.a.f74404d[cVar.ordinal()];
                if (i13 != 1) {
                    p0Var = p0.IN_VARIANCE;
                } else if (i13 != 2) {
                    p0Var = p0.OUT_VARIANCE;
                } else {
                    if (i13 != 3) {
                        if (i13 != 4) {
                            throw new n();
                        }
                        throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + cVar);
                    }
                    p0Var = p0.INVARIANT;
                }
                i14 = bVar.f27309b;
                if ((i14 & 2) == 2) {
                    pVarA2 = bVar.f27311d;
                } else if ((i14 & 4) == 4) {
                    pVarA2 = gVar.a(bVar.f27312e);
                } else {
                    pVarA2 = null;
                }
                if (pVarA2 == null) {
                    f0Var = new p426uj.f0(wj.l.c(k.NO_RECORDED_TYPE, bVar.toString()));
                } else {
                    f0Var = new p426uj.f0(g(pVarA2), p0Var);
                }
            } else if (g0Var == null) {
                f0Var = new M(c6249l.f74442b.j());
            } else {
                f0Var = new O(g0Var);
            }
            arrayList.add(f0Var);
            i10 = i12;
        }
    }

    public final AbstractC6333z g(Yi.p proto) {
        Yi.p pVarA;
        l.g(proto, "proto");
        if (!((proto.f27296c & 2) == 2)) {
            return d(proto, true);
        }
        C6251n c6251n = this.f74411a;
        String strC = c6251n.f74462b.c(proto.f27299f);
        H hD = d(proto, true);
        p021aj.g gVar = c6251n.f74464d;
        int i10 = proto.f27296c;
        if ((i10 & 4) == 4) {
            pVarA = proto.f27300g;
        } else {
            pVarA = (i10 & 8) == 8 ? gVar.a(proto.f27301h) : null;
        }
        l.d(pVarA);
        return c6251n.f74461a.f74450j.a(proto, strC, hD, d(pVarA, true));
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f74413c);
        N n10 = this.f74412b;
        if (n10 == null) {
            str = "";
        } else {
            str = ". Child of " + n10.f74413c;
        }
        sb2.append(str);
        return sb2.toString();
    }
}
