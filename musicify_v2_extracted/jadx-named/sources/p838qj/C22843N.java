package p838qj;

import ai.C8537n;
import bi.C10076o;
import bi.C10077p;
import bi.C10080s;
import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import com.google.android.exoplayer2.C16311C;
import dj.C18163b;
import dj.C18164c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p040Bi.AbstractC0422m;
import p040Bi.C0418i;
import p040Bi.C0428s;
import p062Ci.AbstractC0649f;
import p067D1.C0748c;
import p106Ei.C1110F;
import p106Ei.C1111G;
import p106Ei.C1116L;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1141f0;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p127Fi.C1442h;
import p127Fi.InterfaceC1441g;
import p128Fj.C1467p;
import p128Fj.C1471t;
import p128Fj.C1475x;
import p515Yi.C8011p;
import p515Yi.C8013r;
import p552aj.C8551b;
import p552aj.C8555f;
import p552aj.C8556g;
import p738kj.C19955d;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p903uj.C23551L;
import p903uj.C23552M;
import p903uj.C23554O;
import p903uj.C23557S;
import p903uj.C23558T;
import p903uj.C23561W;
import p903uj.C23576f0;
import p903uj.C23590m0;
import p903uj.C23591n;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23560V;
import p903uj.InterfaceC23563Y;
import p903uj.InterfaceC23572d0;
import p938wj.C24724l;
import p938wj.EnumC24723k;
import sj.C23210a;
import sj.C23233x;
import tj.InterfaceC23365h;

/* JADX INFO: renamed from: qj.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22843N {

    /* JADX INFO: renamed from: a */
    public final C22858n f76125a;

    /* JADX INFO: renamed from: b */
    public final C22843N f76126b;

    /* JADX INFO: renamed from: c */
    public final String f76127c;

    /* JADX INFO: renamed from: d */
    public final String f76128d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC23365h f76129e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC23365h f76130f;

    /* JADX INFO: renamed from: g */
    public final Object f76131g;

    /* JADX INFO: renamed from: qj.N$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C19993x {

        /* JADX INFO: renamed from: a */
        public static final a f76132a = new a(C18163b.class, "outerClassId", "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;", 0);

        @Override // kotlin.jvm.internal.C19993x, vi.InterfaceC23825n
        public final Object get(Object obj) {
            return ((C18163b) obj).m24163e();
        }
    }

    public C22843N(C22858n c10, C22843N c22843n, List<C8013r> typeParameterProtos, String debugName, String str) {
        Map linkedHashMap;
        C19981l.m26525g(c10, "c");
        C19981l.m26525g(typeParameterProtos, "typeParameterProtos");
        C19981l.m26525g(debugName, "debugName");
        this.f76125a = c10;
        this.f76126b = c22843n;
        this.f76127c = debugName;
        this.f76128d = str;
        C22856l c22856l = c10.f76176a;
        this.f76129e = c22856l.f76155a.m29659f(new C1110F(this, 2));
        this.f76130f = c22856l.f76155a.m29659f(new C1111G(this, 3));
        if (typeParameterProtos.isEmpty()) {
            linkedHashMap = C10086y.f36820a;
        } else {
            linkedHashMap = new LinkedHashMap();
            int i10 = 0;
            for (C8013r c8013r : typeParameterProtos) {
                linkedHashMap.put(Integer.valueOf(c8013r.f27743d), new C23233x(this.f76125a, c8013r, i10));
                i10++;
            }
        }
        this.f76131g = linkedHashMap;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC23547H m29149a(AbstractC23547H abstractC23547H, AbstractC23607z abstractC23607z) {
        AbstractC0422m abstractC0422mM1372m = C0748c.m1372m(abstractC23547H);
        InterfaceC1441g annotations = abstractC23547H.getAnnotations();
        AbstractC23607z abstractC23607zM750f = C0418i.m750f(abstractC23547H);
        List<AbstractC23607z> listM748d = C0418i.m748d(abstractC23547H);
        List listM14441W = C10083v.m14441W(C0418i.m751g(abstractC23547H));
        ArrayList arrayList = new ArrayList(C10077p.m14397A(listM14441W, 10));
        Iterator it = listM14441W.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC23572d0) it.next()).getType());
        }
        return C0418i.m746b(abstractC0422mM1372m, annotations, abstractC23607zM750f, listM748d, arrayList, abstractC23607z, true).mo8493L0(abstractC23547H.mo9719I0());
    }

    /* JADX INFO: renamed from: e */
    public static final ArrayList m29150e(C8011p c8011p, C22843N c22843n) {
        List<C8011p.b> list = c8011p.f27675d;
        C19981l.m26524f(list, "getArgumentList(...)");
        List<C8011p.b> list2 = list;
        C8011p c8011pM11047a = C8555f.m11047a(c8011p, c22843n.f76125a.f76179d);
        Iterable iterableM29150e = c8011pM11047a != null ? m29150e(c8011pM11047a, c22843n) : null;
        if (iterableM29150e == null) {
            iterableM29150e = C10085x.f36819a;
        }
        return C10083v.m14465u0(iterableM29150e, list2);
    }

    /* JADX INFO: renamed from: f */
    public static C23561W m29151f(List list, InterfaceC1441g interfaceC1441g, InterfaceC23563Y interfaceC23563Y, InterfaceC1150k interfaceC1150k) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC23560V) it.next()).mo29896a(interfaceC1441g));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C10080s.m14400D((Iterable) it2.next(), arrayList2);
        }
        C23561W.f78775b.getClass();
        return C23561W.a.m29897j(arrayList2);
    }

    /* JADX INFO: renamed from: h */
    public static final InterfaceC1138e m29152h(C22843N c22843n, C8011p c8011p, int i10) {
        C18163b c18163bM29143a = C22835F.m29143a(c22843n.f76125a.f76177b, i10);
        C1475x c1475xM2516H = C1471t.m2516H(C1467p.m2508x(new C1116L(c22843n, 3), c8011p), C22842M.f76124a);
        ArrayList arrayList = new ArrayList();
        Iterator it = c1475xM2516H.iterator();
        while (true) {
            C1475x.a aVar = (C1475x.a) it;
            if (!aVar.hasNext()) {
                break;
            }
            arrayList.add(aVar.next());
        }
        int iM2524z = C1471t.m2524z(C1467p.m2508x(a.f76132a, c18163bM29143a));
        while (arrayList.size() < iM2524z) {
            arrayList.add(0);
        }
        return c22843n.f76125a.f76176a.f76166l.m1822a(c18163bM29143a, arrayList);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: b */
    public final List<InterfaceC1143g0> m29153b() {
        return C10083v.m14426M0(this.f76131g.values());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: c */
    public final InterfaceC1143g0 m29154c(int i10) {
        InterfaceC1143g0 interfaceC1143g0 = (InterfaceC1143g0) this.f76131g.get(Integer.valueOf(i10));
        if (interfaceC1143g0 != null) {
            return interfaceC1143g0;
        }
        C22843N c22843n = this.f76126b;
        if (c22843n != null) {
            return c22843n.m29154c(i10);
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
    /* JADX INFO: renamed from: d */
    public final AbstractC23547H m29155d(C8011p proto, boolean z10) {
        InterfaceC23563Y interfaceC23563YM30717d;
        InterfaceC1144h interfaceC1144hM29152h;
        Object next;
        C22856l c22856l;
        InterfaceC1150k interfaceC1150k;
        C23561W c23561wM29151f;
        ArrayList arrayList;
        Iterator it;
        int i10;
        boolean zHasNext;
        C8556g c8556g;
        List arguments;
        C8011p c8011p;
        AbstractC23547H abstractC23547HM29870c;
        C23591n c23591nM29957a;
        boolean z11;
        int size;
        AbstractC23547H abstractC23547HM29870c2;
        InterfaceC1144h interfaceC1144hMo1235d;
        AbstractC0649f abstractC0649fM749e;
        InterfaceC23572d0 interfaceC23572d0;
        AbstractC23607z type;
        InterfaceC1144h interfaceC1144hMo1235d2;
        C18164c c18164cM26453g;
        AbstractC23607z type2;
        InterfaceC1130a interfaceC1130a;
        C18164c c18164cM26449c;
        int size2;
        int i11;
        C8011p c8011pM11052a;
        Object next2;
        int i12;
        C8011p.b bVar;
        InterfaceC1143g0 interfaceC1143g0;
        C8011p.b.c cVar;
        int i13;
        EnumC23596p0 enumC23596p0;
        int i14;
        C8011p c8011pM11052a2;
        InterfaceC23572d0 c23576f0;
        C19981l.m26525g(proto, "proto");
        int i15 = proto.f27674c;
        boolean z12 = (i15 & 16) == 16;
        C22858n c22858n = this.f76125a;
        if (z12) {
            if (C22835F.m29143a(c22858n.f76177b, proto.f27680j).f58404c) {
                c22858n.f76176a.f76161g.getClass();
            }
        } else if ((i15 & 128) == 128) {
            if (C22835F.m29143a(c22858n.f76177b, proto.f27683x).f58404c) {
                c22858n.f76176a.f76161g.getClass();
            }
        }
        int i16 = proto.f27674c;
        if ((i16 & 16) == 16) {
            interfaceC1144hM29152h = (InterfaceC1144h) this.f76129e.invoke(Integer.valueOf(proto.f27680j));
            if (interfaceC1144hM29152h == null) {
                interfaceC1144hM29152h = m29152h(this, proto, proto.f27680j);
            }
        } else {
            if ((i16 & 32) == 32) {
                interfaceC1144hM29152h = m29154c(proto.f27681k);
                if (interfaceC1144hM29152h == null) {
                    C24724l c24724l = C24724l.f84205a;
                    interfaceC23563YM30717d = C24724l.m30717d(EnumC24723k.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER, String.valueOf(proto.f27681k), this.f76128d);
                }
            } else if ((i16 & 64) == 64) {
                String strMo11043c = c22858n.f76177b.mo11043c(proto.f27682l);
                Iterator<T> it2 = m29153b().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!C19981l.m26521c(((InterfaceC1143g0) next).getName().m24185e(), strMo11043c));
                InterfaceC1143g0 interfaceC1143g1 = (InterfaceC1143g0) next;
                if (interfaceC1143g1 == null) {
                    C24724l c24724l2 = C24724l.f84205a;
                    interfaceC23563YM30717d = C24724l.m30717d(EnumC24723k.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME, strMo11043c, c22858n.f76178c.toString());
                } else {
                    interfaceC1144hM29152h = interfaceC1143g1;
                }
            } else if ((i16 & 128) == 128) {
                interfaceC1144hM29152h = (InterfaceC1144h) this.f76130f.invoke(Integer.valueOf(proto.f27683x));
                if (interfaceC1144hM29152h == null) {
                    interfaceC1144hM29152h = m29152h(this, proto, proto.f27683x);
                }
            } else {
                C24724l c24724l3 = C24724l.f84205a;
                interfaceC23563YM30717d = C24724l.m30717d(EnumC24723k.UNKNOWN_TYPE, new String[0]);
            }
            if (C24724l.m30719f(interfaceC23563YM30717d.mo1235d())) {
                C24724l c24724l4 = C24724l.f84205a;
                EnumC24723k kind = EnumC24723k.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR;
                String[] strArr = {interfaceC23563YM30717d.toString()};
                C19981l.m26525g(kind, "kind");
                return C24724l.m30718e(kind, C10085x.f36819a, interfaceC23563YM30717d, (String[]) Arrays.copyOf(strArr, 1));
            }
            C23210a c23210a = new C23210a(c22858n.f76176a.f76155a, new C22841L(proto, this));
            c22856l = c22858n.f76176a;
            List<InterfaceC23560V> list = c22856l.f76172r;
            interfaceC1150k = c22858n.f76178c;
            c23561wM29151f = m29151f(list, c23210a, interfaceC23563YM30717d, interfaceC1150k);
            ArrayList arrayListM29150e = m29150e(proto, this);
            arrayList = new ArrayList(C10077p.m14397A(arrayListM29150e, 10));
            it = arrayListM29150e.iterator();
            i10 = 0;
            while (true) {
                zHasNext = it.hasNext();
                c8556g = c22858n.f76179d;
                if (zHasNext) {
                    arguments = C10083v.m14426M0(arrayList);
                    InterfaceC1144h interfaceC1144hMo1235d3 = interfaceC23563YM30717d.mo1235d();
                    if (z10 || !(interfaceC1144hMo1235d3 instanceof InterfaceC1141f0)) {
                        if (C8551b.f29564a.m11037c(proto.f27670Q).booleanValue()) {
                            z11 = proto.f27676e;
                            size = interfaceC23563YM30717d.getParameters().size() - arguments.size();
                            if (size == 0) {
                                abstractC23547HM29870c2 = C23542C.m29870c(c23561wM29151f, interfaceC23563YM30717d, arguments, z11, null);
                                interfaceC1144hMo1235d = abstractC23547HM29870c2.mo25157n0().mo1235d();
                                if (interfaceC1144hMo1235d != null) {
                                    abstractC0649fM749e = C0418i.m749e(interfaceC1144hMo1235d);
                                } else {
                                    abstractC0649fM749e = null;
                                }
                                if (C19981l.m26521c(abstractC0649fM749e, AbstractC0649f.a.f2184c) || (interfaceC23572d0 = (InterfaceC23572d0) C10083v.m14457m0(C0418i.m751g(abstractC23547HM29870c2))) == null || (type = interfaceC23572d0.getType()) == null) {
                                    abstractC23547HM29870c2 = null;
                                } else {
                                    interfaceC1144hMo1235d2 = type.mo25157n0().mo1235d();
                                    if (interfaceC1144hMo1235d2 != null) {
                                        c18164cM26453g = C19955d.m26453g(interfaceC1144hMo1235d2);
                                    } else {
                                        c18164cM26453g = null;
                                    }
                                    if (type.mo25158y().size() == 1 && (C19981l.m26521c(c18164cM26453g, C0428s.f1471g) || C19981l.m26521c(c18164cM26453g, C22844O.f76133a))) {
                                        type2 = ((InterfaceC23572d0) C10083v.m14470z0(type.mo25158y())).getType();
                                        C19981l.m26524f(type2, "getType(...)");
                                        if (interfaceC1150k instanceof InterfaceC1130a) {
                                            interfaceC1130a = (InterfaceC1130a) interfaceC1150k;
                                        } else {
                                            interfaceC1130a = null;
                                        }
                                        if (interfaceC1130a != null) {
                                            c18164cM26449c = C19955d.m26449c(interfaceC1130a);
                                        } else {
                                            c18164cM26449c = null;
                                        }
                                        if (C19981l.m26521c(c18164cM26449c, C22840K.f76121a)) {
                                            abstractC23547HM29870c2 = m29149a(abstractC23547HM29870c2, type2);
                                        } else {
                                            abstractC23547HM29870c2 = m29149a(abstractC23547HM29870c2, type2);
                                        }
                                    }
                                }
                            } else if (size != 1) {
                                abstractC23547HM29870c2 = null;
                            } else {
                                size2 = arguments.size() - 1;
                                if (size2 >= 0) {
                                    InterfaceC23563Y interfaceC23563YMo1227i = interfaceC23563YM30717d.mo3338j().m789w(size2).mo1227i();
                                    C19981l.m26524f(interfaceC23563YMo1227i, "getTypeConstructor(...)");
                                    abstractC23547HM29870c2 = C23542C.m29870c(c23561wM29151f, interfaceC23563YMo1227i, arguments, z11, null);
                                } else {
                                    abstractC23547HM29870c2 = null;
                                }
                            }
                            if (abstractC23547HM29870c2 == null) {
                                C24724l c24724l5 = C24724l.f84205a;
                                abstractC23547HM29870c = C24724l.m30718e(EnumC24723k.INCONSISTENT_SUSPEND_FUNCTION, arguments, interfaceC23563YM30717d, new String[0]);
                            } else {
                                abstractC23547HM29870c = abstractC23547HM29870c2;
                            }
                        } else {
                            c8011p = null;
                            abstractC23547HM29870c = C23542C.m29870c(c23561wM29151f, interfaceC23563YM30717d, arguments, proto.f27676e, null);
                            if (C8551b.f29565b.m11037c(proto.f27670Q).booleanValue()) {
                                c23591nM29957a = C23591n.a.m29957a(abstractC23547HM29870c, true);
                                if (c23591nM29957a == null) {
                                    throw new IllegalStateException(("null DefinitelyNotNullType for '" + abstractC23547HM29870c + '\'').toString());
                                }
                                abstractC23547HM29870c = c23591nM29957a;
                            }
                        }
                        i11 = proto.f27674c;
                        if ((i11 & 1024) == 1024) {
                            c8011pM11052a = proto.f27668L;
                        } else if ((i11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 2048) {
                            c8011pM11052a = c8556g.m11052a(proto.f27669M);
                        } else {
                            c8011pM11052a = c8011p;
                        }
                        if (c8011pM11052a != null) {
                            return C23551L.m29880c(abstractC23547HM29870c, m29155d(c8011pM11052a, false));
                        }
                        return abstractC23547HM29870c;
                    }
                    InterfaceC1141f0 interfaceC1141f0 = (InterfaceC1141f0) interfaceC1144hMo1235d3;
                    C19981l.m26525g(interfaceC1141f0, "<this>");
                    C19981l.m26525g(arguments, "arguments");
                    C23557S c23557s = new C23557S();
                    C23558T c23558tM29892a = C23558T.a.m29892a(null, interfaceC1141f0, arguments);
                    C23561W.f78775b.getClass();
                    C23561W attributes = C23561W.f78776c;
                    C19981l.m26525g(attributes, "attributes");
                    AbstractC23547H abstractC23547HM29888c = c23557s.m29888c(c23558tM29892a, attributes, false, 0, true);
                    List<InterfaceC23560V> list2 = c22856l.f76172r;
                    ArrayList arrayListM14463s0 = C10083v.m14463s0(c23210a, abstractC23547HM29888c.getAnnotations());
                    abstractC23547HM29870c = abstractC23547HM29888c.mo8493L0(C23590m0.m29947e(abstractC23547HM29888c) || proto.f27676e).mo8495N0(m29151f(list2, arrayListM14463s0.isEmpty() ? InterfaceC1441g.a.f4468a : new C1442h(arrayListM14463s0), interfaceC23563YM30717d, interfaceC1150k));
                    c8011p = null;
                    i11 = proto.f27674c;
                    if ((i11 & 1024) == 1024) {
                        c8011pM11052a = proto.f27668L;
                    } else if ((i11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 2048) {
                        c8011pM11052a = c8556g.m11052a(proto.f27669M);
                    } else {
                        c8011pM11052a = c8011p;
                    }
                    if (c8011pM11052a != null) {
                        return C23551L.m29880c(abstractC23547HM29870c, m29155d(c8011pM11052a, false));
                    }
                    return abstractC23547HM29870c;
                }
                next2 = it.next();
                i12 = i10 + 1;
                if (i10 >= 0) {
                    C10076o.m14396z();
                    throw null;
                }
                bVar = (C8011p.b) next2;
                List<InterfaceC1143g0> parameters = interfaceC23563YM30717d.getParameters();
                C19981l.m26524f(parameters, "getParameters(...)");
                interfaceC1143g0 = (InterfaceC1143g0) C10083v.m14449e0(i10, parameters);
                cVar = bVar.f27689c;
                if (cVar == C8011p.b.c.STAR) {
                    C19981l.m26524f(cVar, "getProjection(...)");
                    i13 = C22838I.a.f76118d[cVar.ordinal()];
                    if (i13 != 1) {
                        enumC23596p0 = EnumC23596p0.IN_VARIANCE;
                    } else if (i13 != 2) {
                        enumC23596p0 = EnumC23596p0.OUT_VARIANCE;
                    } else {
                        if (i13 != 3) {
                            if (i13 != 4) {
                                throw new C8537n();
                            }
                            throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + cVar);
                        }
                        enumC23596p0 = EnumC23596p0.INVARIANT;
                    }
                    i14 = bVar.f27688b;
                    if ((i14 & 2) == 2) {
                        c8011pM11052a2 = bVar.f27690d;
                    } else if ((i14 & 4) == 4) {
                        c8011pM11052a2 = c8556g.m11052a(bVar.f27691e);
                    } else {
                        c8011pM11052a2 = null;
                    }
                    if (c8011pM11052a2 == null) {
                        c23576f0 = new C23576f0(C24724l.m30716c(EnumC24723k.NO_RECORDED_TYPE, bVar.toString()));
                    } else {
                        c23576f0 = new C23576f0(m29156g(c8011pM11052a2), enumC23596p0);
                    }
                } else if (interfaceC1143g0 == null) {
                    c23576f0 = new C23552M(c22856l.f76156b.mo1816j());
                } else {
                    c23576f0 = new C23554O(interfaceC1143g0);
                }
                arrayList.add(c23576f0);
                i10 = i12;
            }
        }
        interfaceC23563YM30717d = interfaceC1144hM29152h.mo1227i();
        C19981l.m26524f(interfaceC23563YM30717d, "getTypeConstructor(...)");
        if (C24724l.m30719f(interfaceC23563YM30717d.mo1235d())) {
            C24724l c24724l6 = C24724l.f84205a;
            EnumC24723k kind2 = EnumC24723k.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR;
            String[] strArr2 = {interfaceC23563YM30717d.toString()};
            C19981l.m26525g(kind2, "kind");
            return C24724l.m30718e(kind2, C10085x.f36819a, interfaceC23563YM30717d, (String[]) Arrays.copyOf(strArr2, 1));
        }
        C23210a c23210a2 = new C23210a(c22858n.f76176a.f76155a, new C22841L(proto, this));
        c22856l = c22858n.f76176a;
        List<InterfaceC23560V> list3 = c22856l.f76172r;
        interfaceC1150k = c22858n.f76178c;
        c23561wM29151f = m29151f(list3, c23210a2, interfaceC23563YM30717d, interfaceC1150k);
        ArrayList arrayListM29150e2 = m29150e(proto, this);
        arrayList = new ArrayList(C10077p.m14397A(arrayListM29150e2, 10));
        it = arrayListM29150e2.iterator();
        i10 = 0;
        while (true) {
            zHasNext = it.hasNext();
            c8556g = c22858n.f76179d;
            if (zHasNext) {
                arguments = C10083v.m14426M0(arrayList);
                InterfaceC1144h interfaceC1144hMo1235d4 = interfaceC23563YM30717d.mo1235d();
                if (z10) {
                    if (C8551b.f29564a.m11037c(proto.f27670Q).booleanValue()) {
                        z11 = proto.f27676e;
                        size = interfaceC23563YM30717d.getParameters().size() - arguments.size();
                        if (size == 0) {
                            abstractC23547HM29870c2 = C23542C.m29870c(c23561wM29151f, interfaceC23563YM30717d, arguments, z11, null);
                            interfaceC1144hMo1235d = abstractC23547HM29870c2.mo25157n0().mo1235d();
                            if (interfaceC1144hMo1235d != null) {
                                abstractC0649fM749e = C0418i.m749e(interfaceC1144hMo1235d);
                            } else {
                                abstractC0649fM749e = null;
                            }
                            if (C19981l.m26521c(abstractC0649fM749e, AbstractC0649f.a.f2184c)) {
                                abstractC23547HM29870c2 = null;
                            } else {
                                interfaceC1144hMo1235d2 = type.mo25157n0().mo1235d();
                                if (interfaceC1144hMo1235d2 != null) {
                                    c18164cM26453g = C19955d.m26453g(interfaceC1144hMo1235d2);
                                } else {
                                    c18164cM26453g = null;
                                }
                                if (type.mo25158y().size() == 1) {
                                    type2 = ((InterfaceC23572d0) C10083v.m14470z0(type.mo25158y())).getType();
                                    C19981l.m26524f(type2, "getType(...)");
                                    if (interfaceC1150k instanceof InterfaceC1130a) {
                                        interfaceC1130a = (InterfaceC1130a) interfaceC1150k;
                                    } else {
                                        interfaceC1130a = null;
                                    }
                                    if (interfaceC1130a != null) {
                                        c18164cM26449c = C19955d.m26449c(interfaceC1130a);
                                    } else {
                                        c18164cM26449c = null;
                                    }
                                    if (C19981l.m26521c(c18164cM26449c, C22840K.f76121a)) {
                                        abstractC23547HM29870c2 = m29149a(abstractC23547HM29870c2, type2);
                                    } else {
                                        abstractC23547HM29870c2 = m29149a(abstractC23547HM29870c2, type2);
                                    }
                                }
                            }
                        } else if (size != 1) {
                            abstractC23547HM29870c2 = null;
                        } else {
                            size2 = arguments.size() - 1;
                            if (size2 >= 0) {
                                InterfaceC23563Y interfaceC23563YMo1227i2 = interfaceC23563YM30717d.mo3338j().m789w(size2).mo1227i();
                                C19981l.m26524f(interfaceC23563YMo1227i2, "getTypeConstructor(...)");
                                abstractC23547HM29870c2 = C23542C.m29870c(c23561wM29151f, interfaceC23563YMo1227i2, arguments, z11, null);
                            } else {
                                abstractC23547HM29870c2 = null;
                            }
                        }
                        if (abstractC23547HM29870c2 == null) {
                            C24724l c24724l7 = C24724l.f84205a;
                            abstractC23547HM29870c = C24724l.m30718e(EnumC24723k.INCONSISTENT_SUSPEND_FUNCTION, arguments, interfaceC23563YM30717d, new String[0]);
                        } else {
                            abstractC23547HM29870c = abstractC23547HM29870c2;
                        }
                        c8011p = null;
                    } else {
                        c8011p = null;
                        abstractC23547HM29870c = C23542C.m29870c(c23561wM29151f, interfaceC23563YM30717d, arguments, proto.f27676e, null);
                        if (C8551b.f29565b.m11037c(proto.f27670Q).booleanValue()) {
                            c23591nM29957a = C23591n.a.m29957a(abstractC23547HM29870c, true);
                            if (c23591nM29957a == null) {
                                throw new IllegalStateException(("null DefinitelyNotNullType for '" + abstractC23547HM29870c + '\'').toString());
                            }
                            abstractC23547HM29870c = c23591nM29957a;
                        }
                    }
                } else if (C8551b.f29564a.m11037c(proto.f27670Q).booleanValue()) {
                    z11 = proto.f27676e;
                    size = interfaceC23563YM30717d.getParameters().size() - arguments.size();
                    if (size == 0) {
                        abstractC23547HM29870c2 = C23542C.m29870c(c23561wM29151f, interfaceC23563YM30717d, arguments, z11, null);
                        interfaceC1144hMo1235d = abstractC23547HM29870c2.mo25157n0().mo1235d();
                        if (interfaceC1144hMo1235d != null) {
                            abstractC0649fM749e = C0418i.m749e(interfaceC1144hMo1235d);
                        } else {
                            abstractC0649fM749e = null;
                        }
                        if (C19981l.m26521c(abstractC0649fM749e, AbstractC0649f.a.f2184c)) {
                            abstractC23547HM29870c2 = null;
                        } else {
                            interfaceC1144hMo1235d2 = type.mo25157n0().mo1235d();
                            if (interfaceC1144hMo1235d2 != null) {
                                c18164cM26453g = C19955d.m26453g(interfaceC1144hMo1235d2);
                            } else {
                                c18164cM26453g = null;
                            }
                            if (type.mo25158y().size() == 1) {
                                type2 = ((InterfaceC23572d0) C10083v.m14470z0(type.mo25158y())).getType();
                                C19981l.m26524f(type2, "getType(...)");
                                if (interfaceC1150k instanceof InterfaceC1130a) {
                                    interfaceC1130a = (InterfaceC1130a) interfaceC1150k;
                                } else {
                                    interfaceC1130a = null;
                                }
                                if (interfaceC1130a != null) {
                                    c18164cM26449c = C19955d.m26449c(interfaceC1130a);
                                } else {
                                    c18164cM26449c = null;
                                }
                                if (C19981l.m26521c(c18164cM26449c, C22840K.f76121a)) {
                                    abstractC23547HM29870c2 = m29149a(abstractC23547HM29870c2, type2);
                                } else {
                                    abstractC23547HM29870c2 = m29149a(abstractC23547HM29870c2, type2);
                                }
                            }
                        }
                    } else if (size != 1) {
                        abstractC23547HM29870c2 = null;
                    } else {
                        size2 = arguments.size() - 1;
                        if (size2 >= 0) {
                            InterfaceC23563Y interfaceC23563YMo1227i3 = interfaceC23563YM30717d.mo3338j().m789w(size2).mo1227i();
                            C19981l.m26524f(interfaceC23563YMo1227i3, "getTypeConstructor(...)");
                            abstractC23547HM29870c2 = C23542C.m29870c(c23561wM29151f, interfaceC23563YMo1227i3, arguments, z11, null);
                        } else {
                            abstractC23547HM29870c2 = null;
                        }
                    }
                    if (abstractC23547HM29870c2 == null) {
                        C24724l c24724l8 = C24724l.f84205a;
                        abstractC23547HM29870c = C24724l.m30718e(EnumC24723k.INCONSISTENT_SUSPEND_FUNCTION, arguments, interfaceC23563YM30717d, new String[0]);
                    } else {
                        abstractC23547HM29870c = abstractC23547HM29870c2;
                    }
                    c8011p = null;
                } else {
                    c8011p = null;
                    abstractC23547HM29870c = C23542C.m29870c(c23561wM29151f, interfaceC23563YM30717d, arguments, proto.f27676e, null);
                    if (C8551b.f29565b.m11037c(proto.f27670Q).booleanValue()) {
                        c23591nM29957a = C23591n.a.m29957a(abstractC23547HM29870c, true);
                        if (c23591nM29957a == null) {
                            throw new IllegalStateException(("null DefinitelyNotNullType for '" + abstractC23547HM29870c + '\'').toString());
                        }
                        abstractC23547HM29870c = c23591nM29957a;
                    }
                }
                i11 = proto.f27674c;
                if ((i11 & 1024) == 1024) {
                    c8011pM11052a = proto.f27668L;
                } else if ((i11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 2048) {
                    c8011pM11052a = c8556g.m11052a(proto.f27669M);
                } else {
                    c8011pM11052a = c8011p;
                }
                if (c8011pM11052a != null) {
                    return C23551L.m29880c(abstractC23547HM29870c, m29155d(c8011pM11052a, false));
                }
                return abstractC23547HM29870c;
            }
            next2 = it.next();
            i12 = i10 + 1;
            if (i10 >= 0) {
                C10076o.m14396z();
                throw null;
            }
            bVar = (C8011p.b) next2;
            List<InterfaceC1143g0> parameters2 = interfaceC23563YM30717d.getParameters();
            C19981l.m26524f(parameters2, "getParameters(...)");
            interfaceC1143g0 = (InterfaceC1143g0) C10083v.m14449e0(i10, parameters2);
            cVar = bVar.f27689c;
            if (cVar == C8011p.b.c.STAR) {
                C19981l.m26524f(cVar, "getProjection(...)");
                i13 = C22838I.a.f76118d[cVar.ordinal()];
                if (i13 != 1) {
                    enumC23596p0 = EnumC23596p0.IN_VARIANCE;
                } else if (i13 != 2) {
                    enumC23596p0 = EnumC23596p0.OUT_VARIANCE;
                } else {
                    if (i13 != 3) {
                        if (i13 != 4) {
                            throw new C8537n();
                        }
                        throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + cVar);
                    }
                    enumC23596p0 = EnumC23596p0.INVARIANT;
                }
                i14 = bVar.f27688b;
                if ((i14 & 2) == 2) {
                    c8011pM11052a2 = bVar.f27690d;
                } else if ((i14 & 4) == 4) {
                    c8011pM11052a2 = c8556g.m11052a(bVar.f27691e);
                } else {
                    c8011pM11052a2 = null;
                }
                if (c8011pM11052a2 == null) {
                    c23576f0 = new C23576f0(C24724l.m30716c(EnumC24723k.NO_RECORDED_TYPE, bVar.toString()));
                } else {
                    c23576f0 = new C23576f0(m29156g(c8011pM11052a2), enumC23596p0);
                }
            } else if (interfaceC1143g0 == null) {
                c23576f0 = new C23552M(c22856l.f76156b.mo1816j());
            } else {
                c23576f0 = new C23554O(interfaceC1143g0);
            }
            arrayList.add(c23576f0);
            i10 = i12;
        }
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC23607z m29156g(C8011p proto) {
        C8011p c8011pM11052a;
        C19981l.m26525g(proto, "proto");
        if (!((proto.f27674c & 2) == 2)) {
            return m29155d(proto, true);
        }
        C22858n c22858n = this.f76125a;
        String strMo11043c = c22858n.f76177b.mo11043c(proto.f27677f);
        AbstractC23547H abstractC23547HM29155d = m29155d(proto, true);
        C8556g c8556g = c22858n.f76179d;
        int i10 = proto.f27674c;
        if ((i10 & 4) == 4) {
            c8011pM11052a = proto.f27678g;
        } else {
            c8011pM11052a = (i10 & 8) == 8 ? c8556g.m11052a(proto.f27679h) : null;
        }
        C19981l.m26522d(c8011pM11052a);
        return c22858n.f76176a.f76164j.mo9953a(proto, strMo11043c, abstractC23547HM29155d, m29155d(c8011pM11052a, true));
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f76127c);
        C22843N c22843n = this.f76126b;
        if (c22843n == null) {
            str = "";
        } else {
            str = ". Child of " + c22843n.f76127c;
        }
        sb2.append(str);
        return sb2.toString();
    }
}
