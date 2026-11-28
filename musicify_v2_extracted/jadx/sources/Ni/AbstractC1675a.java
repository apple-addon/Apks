package Ni;

import Ei.InterfaceC1072e;
import Vi.C2615l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;

/* JADX INFO: renamed from: Ni.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1675a<TAnnotation> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f13509c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f13510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap<Object, TAnnotation> f13511b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (EnumC1676b enumC1676b : EnumC1676b.values()) {
            String strA = enumC1676b.a();
            if (linkedHashMap.get(strA) == null) {
                linkedHashMap.put(strA, enumC1676b);
            }
        }
        f13509c = linkedHashMap;
    }

    public AbstractC1675a(w javaTypeEnhancementState) {
        kotlin.jvm.internal.l.g(javaTypeEnhancementState, "javaTypeEnhancementState");
        this.f13510a = javaTypeEnhancementState;
        this.f13511b = new ConcurrentHashMap<>();
    }

    public abstract ArrayList a(Object obj, boolean z10);

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Code duplicated, block: B:76:0x0130  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object, java.util.Map] */
    public final x b(x xVar, Fi.g annotations) {
        boolean z10;
        q qVar;
        F fI;
        q qVar2;
        Object objC;
        Object next;
        Pair pair;
        C2615l c2615lH;
        kotlin.jvm.internal.l.g(annotations, "annotations");
        w wVar = this.f13510a;
        if (!wVar.f13548c) {
            ArrayList<q> arrayList = new ArrayList();
            Iterator<Fi.b> it = annotations.iterator();
            while (true) {
                z10 = false;
                if (!it.hasNext()) {
                    break;
                }
                Fi.b next2 = it.next();
                q qVar3 = null;
                if (wVar.f13548c || (qVar = (q) r.f13532e.get(d(next2))) == null) {
                    qVar2 = null;
                } else {
                    p087dj.c cVarD = d(next2);
                    if (cVarD == null || !r.f13530c.containsKey(cVarD)) {
                        fI = i(next2);
                        if (fI == null) {
                            fI = wVar.f13546a.f13553a;
                        }
                    } else {
                        fI = (F) wVar.f13547b.invoke(cVarD);
                    }
                    if (fI == F.IGNORE) {
                        fI = null;
                    }
                    if (fI == null) {
                        qVar2 = null;
                    } else {
                        C2615l c2615lA = C2615l.a(qVar.f13525a, null, fI == F.WARN, 1);
                        Collection<EnumC1676b> qualifierApplicabilityTypes = qVar.f13526b;
                        kotlin.jvm.internal.l.g(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
                        qVar2 = new q(c2615lA, qualifierApplicabilityTypes, qVar.f13527c);
                    }
                }
                if (qVar2 != null) {
                    qVar3 = qVar2;
                } else {
                    if (wVar.f13546a.f13556d || (objC = c(next2, C.f13474f)) == null) {
                        pair = null;
                    } else {
                        Iterator it2 = f(next2).iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (j(next) == null);
                        if (next == null) {
                            pair = null;
                        } else {
                            ArrayList arrayListA = a(objC, true);
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            Iterator it3 = arrayListA.iterator();
                            while (it3.hasNext()) {
                                EnumC1676b enumC1676b = (EnumC1676b) f13509c.get((String) it3.next());
                                if (enumC1676b != null) {
                                    linkedHashSet.add(enumC1676b);
                                }
                            }
                            if (linkedHashSet.contains(EnumC1676b.TYPE_USE)) {
                                linkedHashSet = p042bi.L.u(p042bi.L.r(p042bi.n.q0(EnumC1676b.values()), EnumC1676b.TYPE_PARAMETER_BOUNDS), linkedHashSet);
                            }
                            pair = new Pair(next, linkedHashSet);
                        }
                    }
                    if (pair != null) {
                        Object extractNullability = pair.component1();
                        Set set = (Set) pair.component2();
                        F fI2 = i(next2);
                        if (fI2 == null && (fI2 = i(extractNullability)) == null) {
                            fI2 = wVar.f13546a.f13553a;
                        }
                        fI2.getClass();
                        F f10 = F.IGNORE;
                        if (fI2 != f10) {
                            kotlin.jvm.internal.l.g(extractNullability, "$this$extractNullability");
                            C2615l c2615lH2 = h(extractNullability, false);
                            if (c2615lH2 == null) {
                                Object objJ = j(extractNullability);
                                if (objJ != null) {
                                    F fI3 = i(extractNullability);
                                    if (fI3 == null) {
                                        fI3 = wVar.f13546a.f13553a;
                                    }
                                    fI3.getClass();
                                    if (fI3 == f10 || (c2615lH = h(objJ, false)) == null) {
                                        c2615lH2 = null;
                                    } else {
                                        c2615lH2 = C2615l.a(c2615lH, null, fI3 == F.WARN, 1);
                                    }
                                } else {
                                    c2615lH2 = null;
                                }
                            }
                            if (c2615lH2 != null) {
                                qVar3 = new q(C2615l.a(c2615lH2, null, fI2 == F.WARN, 1), set);
                            }
                        }
                    }
                }
                if (qVar3 != null) {
                    arrayList.add(qVar3);
                }
            }
            if (!arrayList.isEmpty()) {
                EnumMap enumMap = new EnumMap(EnumC1676b.class);
                for (q qVar4 : arrayList) {
                    for (EnumC1676b enumC1676b2 : qVar4.f13526b) {
                        enumMap.containsKey(enumC1676b2);
                        enumMap.put(enumC1676b2, qVar4);
                    }
                }
                EnumMap enumMap2 = xVar != null ? new EnumMap((EnumMap) xVar.f13550a) : new EnumMap(EnumC1676b.class);
                for (Map.Entry entry : enumMap.entrySet()) {
                    EnumC1676b enumC1676b3 = (EnumC1676b) entry.getKey();
                    q qVar5 = (q) entry.getValue();
                    if (qVar5 != null) {
                        enumMap2.put(enumC1676b3, qVar5);
                        z10 = true;
                    }
                }
                if (z10) {
                    return new x(enumMap2);
                }
            }
        }
        return xVar;
    }

    public final TAnnotation c(TAnnotation tannotation, p087dj.c cVar) {
        for (TAnnotation tannotation2 : f(tannotation)) {
            if (kotlin.jvm.internal.l.c(d(tannotation2), cVar)) {
                return tannotation2;
            }
        }
        return null;
    }

    public abstract p087dj.c d(TAnnotation tannotation);

    public abstract InterfaceC1072e e(Object obj);

    public abstract Iterable<TAnnotation> f(TAnnotation tannotation);

    public final boolean g(TAnnotation tannotation, p087dj.c cVar) {
        Iterable<TAnnotation> iterableF = f(tannotation);
        if ((iterableF instanceof Collection) && ((Collection) iterableF).isEmpty()) {
            return false;
        }
        Iterator<TAnnotation> it = iterableF.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.l.c(d(it.next()), cVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        if (r5.equals("ALWAYS") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0074, code lost:
    
        if (r5.equals("NEVER") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007d, code lost:
    
        if (r5.equals("MAYBE") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0080, code lost:
    
        r5 = Vi.EnumC2614k.NULLABLE;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Vi.C2615l h(TAnnotation r6, boolean r7) {
        /*
            r5 = this;
            dj.c r0 = r5.d(r6)
            r1 = 0
            if (r0 != 0) goto L9
            goto L93
        L9:
            Ni.w r2 = r5.f13510a
            Ni.w$a r2 = r2.f13547b
            java.lang.Object r2 = r2.invoke(r0)
            Ni.F r2 = (Ni.F) r2
            r2.getClass()
            Ni.F r3 = Ni.F.IGNORE
            if (r2 != r3) goto L1b
            return r1
        L1b:
            java.util.Set<dj.c> r3 = Ni.C.f13479k
            boolean r3 = r3.contains(r0)
            r4 = 0
            if (r3 == 0) goto L27
            Vi.k r5 = Vi.EnumC2614k.NOT_NULL
            goto L85
        L27:
            java.util.Set<dj.c> r3 = Ni.C.l
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L32
            Vi.k r5 = Vi.EnumC2614k.NULLABLE
            goto L85
        L32:
            java.util.Set<dj.c> r3 = Ni.C.f13480m
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L3d
            Vi.k r5 = Vi.EnumC2614k.FORCE_FLEXIBILITY
            goto L85
        L3d:
            dj.c r3 = Ni.C.f13475g
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L93
            java.util.ArrayList r5 = r5.a(r6, r4)
            java.lang.Object r5 = p042bi.v.c0(r5)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L83
            int r6 = r5.hashCode()
            switch(r6) {
                case 73135176: goto L77;
                case 74175084: goto L6e;
                case 433141802: goto L62;
                case 1933739535: goto L59;
                default: goto L58;
            }
        L58:
            goto L93
        L59:
            java.lang.String r6 = "ALWAYS"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L93
            goto L83
        L62:
            java.lang.String r6 = "UNKNOWN"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L6b
            goto L93
        L6b:
            Vi.k r5 = Vi.EnumC2614k.FORCE_FLEXIBILITY
            goto L85
        L6e:
            java.lang.String r6 = "NEVER"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L80
            goto L93
        L77:
            java.lang.String r6 = "MAYBE"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L80
            goto L93
        L80:
            Vi.k r5 = Vi.EnumC2614k.NULLABLE
            goto L85
        L83:
            Vi.k r5 = Vi.EnumC2614k.NOT_NULL
        L85:
            Vi.l r6 = new Vi.l
            Ni.F r0 = Ni.F.WARN
            if (r2 != r0) goto L8c
            goto L8e
        L8c:
            if (r7 == 0) goto L8f
        L8e:
            r4 = 1
        L8f:
            r6.<init>(r5, r4)
            return r6
        L93:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Ni.AbstractC1675a.h(java.lang.Object, boolean):Vi.l");
    }

    public final F i(TAnnotation tannotation) {
        String str;
        w wVar = this.f13510a;
        F f10 = wVar.f13546a.f13555c.get(d(tannotation));
        if (f10 != null) {
            return f10;
        }
        TAnnotation tannotationC = c(tannotation, C.f13484q);
        if (tannotationC == null || (str = (String) p042bi.v.c0(a(tannotationC, false))) == null) {
            return null;
        }
        F f11 = wVar.f13546a.f13554b;
        if (f11 != null) {
            return f11;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -2137067054) {
            if (str.equals("IGNORE")) {
                return F.IGNORE;
            }
            return null;
        }
        if (iHashCode == -1838656823) {
            if (str.equals("STRICT")) {
                return F.STRICT;
            }
            return null;
        }
        if (iHashCode == 2656902 && str.equals("WARN")) {
            return F.WARN;
        }
        return null;
    }

    public final TAnnotation j(TAnnotation annotation) {
        TAnnotation tannotationJ;
        kotlin.jvm.internal.l.g(annotation, "annotation");
        if (!this.f13510a.f13546a.f13556d) {
            if (p042bi.v.T(C.f13478j, d(annotation)) || g(annotation, C.f13472d)) {
                return annotation;
            }
            if (g(annotation, C.f13473e)) {
                ConcurrentHashMap<Object, TAnnotation> concurrentHashMap = this.f13511b;
                InterfaceC1072e interfaceC1072eE = e(annotation);
                TAnnotation tannotation = concurrentHashMap.get(interfaceC1072eE);
                if (tannotation != null) {
                    return tannotation;
                }
                Iterator<TAnnotation> it = f(annotation).iterator();
                do {
                    if (!it.hasNext()) {
                        tannotationJ = null;
                        break;
                    }
                    tannotationJ = j(it.next());
                } while (tannotationJ == null);
                if (tannotationJ != null) {
                    TAnnotation tannotationPutIfAbsent = concurrentHashMap.putIfAbsent(interfaceC1072eE, tannotationJ);
                    return tannotationPutIfAbsent == null ? tannotationJ : tannotationPutIfAbsent;
                }
            }
        }
        return null;
    }
}
