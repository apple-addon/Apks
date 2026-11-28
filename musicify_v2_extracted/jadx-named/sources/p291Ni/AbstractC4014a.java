package p291Ni;

import bi.C10060L;
import bi.C10075n;
import bi.C10083v;
import dj.C18164c;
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
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1138e;
import p127Fi.InterfaceC1436b;
import p127Fi.InterfaceC1441g;
import p456Vi.C7261l;
import p456Vi.EnumC7260k;

/* JADX INFO: renamed from: Ni.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4014a<TAnnotation> {

    /* JADX INFO: renamed from: c */
    public static final LinkedHashMap f13681c;

    /* JADX INFO: renamed from: a */
    public final C4036w f13682a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap<Object, TAnnotation> f13683b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (EnumC4015b enumC4015b : EnumC4015b.values()) {
            String strM6103a = enumC4015b.m6103a();
            if (linkedHashMap.get(strM6103a) == null) {
                linkedHashMap.put(strM6103a, enumC4015b);
            }
        }
        f13681c = linkedHashMap;
    }

    public AbstractC4014a(C4036w javaTypeEnhancementState) {
        C19981l.m26525g(javaTypeEnhancementState, "javaTypeEnhancementState");
        this.f13682a = javaTypeEnhancementState;
        this.f13683b = new ConcurrentHashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public abstract ArrayList mo6093a(Object obj, boolean z10);

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Code duplicated, block: B:76:0x0130  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: b */
    public final C4037x m6094b(C4037x c4037x, InterfaceC1441g annotations) {
        boolean z10;
        C4030q c4030q;
        EnumC4007F enumC4007FM6101i;
        C4030q c4030q2;
        Object objM6095c;
        Object next;
        Pair pair;
        C7261l c7261lM6100h;
        C19981l.m26525g(annotations, "annotations");
        C4036w c4036w = this.f13682a;
        if (!c4036w.f13722c) {
            ArrayList<C4030q> arrayList = new ArrayList();
            Iterator<InterfaceC1436b> it = annotations.iterator();
            while (true) {
                z10 = false;
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC1436b next2 = it.next();
                C4030q c4030q3 = null;
                if (c4036w.f13722c || (c4030q = (C4030q) C4031r.f13706e.get(mo6096d(next2))) == null) {
                    c4030q2 = null;
                } else {
                    C18164c c18164cMo6096d = mo6096d(next2);
                    if (c18164cMo6096d == null || !C4031r.f13704c.containsKey(c18164cMo6096d)) {
                        enumC4007FM6101i = m6101i(next2);
                        if (enumC4007FM6101i == null) {
                            enumC4007FM6101i = c4036w.f13720a.f13727a;
                        }
                    } else {
                        enumC4007FM6101i = (EnumC4007F) c4036w.f13721b.invoke(c18164cMo6096d);
                    }
                    if (enumC4007FM6101i == EnumC4007F.IGNORE) {
                        enumC4007FM6101i = null;
                    }
                    if (enumC4007FM6101i == null) {
                        c4030q2 = null;
                    } else {
                        C7261l c7261lM9726a = C7261l.m9726a(c4030q.f13699a, null, enumC4007FM6101i == EnumC4007F.WARN, 1);
                        Collection<EnumC4015b> qualifierApplicabilityTypes = c4030q.f13700b;
                        C19981l.m26525g(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
                        c4030q2 = new C4030q(c7261lM9726a, qualifierApplicabilityTypes, c4030q.f13701c);
                    }
                }
                if (c4030q2 != null) {
                    c4030q3 = c4030q2;
                } else {
                    if (c4036w.f13720a.f13730d || (objM6095c = m6095c(next2, C4004C.f13645f)) == null) {
                        pair = null;
                    } else {
                        Iterator it2 = mo6098f(next2).iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (m6102j(next) == null);
                        if (next == null) {
                            pair = null;
                        } else {
                            ArrayList arrayListMo6093a = mo6093a(objM6095c, true);
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            Iterator it3 = arrayListMo6093a.iterator();
                            while (it3.hasNext()) {
                                EnumC4015b enumC4015b = (EnumC4015b) f13681c.get((String) it3.next());
                                if (enumC4015b != null) {
                                    linkedHashSet.add(enumC4015b);
                                }
                            }
                            if (linkedHashSet.contains(EnumC4015b.TYPE_USE)) {
                                linkedHashSet = C10060L.m14338u(C10060L.m14335r(C10075n.m14383q0(EnumC4015b.values()), EnumC4015b.TYPE_PARAMETER_BOUNDS), linkedHashSet);
                            }
                            pair = new Pair(next, linkedHashSet);
                        }
                    }
                    if (pair != null) {
                        Object extractNullability = pair.component1();
                        Set set = (Set) pair.component2();
                        EnumC4007F enumC4007FM6101i2 = m6101i(next2);
                        if (enumC4007FM6101i2 == null && (enumC4007FM6101i2 = m6101i(extractNullability)) == null) {
                            enumC4007FM6101i2 = c4036w.f13720a.f13727a;
                        }
                        enumC4007FM6101i2.getClass();
                        EnumC4007F enumC4007F = EnumC4007F.IGNORE;
                        if (enumC4007FM6101i2 != enumC4007F) {
                            C19981l.m26525g(extractNullability, "$this$extractNullability");
                            C7261l c7261lM6100h2 = m6100h(extractNullability, false);
                            if (c7261lM6100h2 == null) {
                                Object objM6102j = m6102j(extractNullability);
                                if (objM6102j != null) {
                                    EnumC4007F enumC4007FM6101i3 = m6101i(extractNullability);
                                    if (enumC4007FM6101i3 == null) {
                                        enumC4007FM6101i3 = c4036w.f13720a.f13727a;
                                    }
                                    enumC4007FM6101i3.getClass();
                                    if (enumC4007FM6101i3 == enumC4007F || (c7261lM6100h = m6100h(objM6102j, false)) == null) {
                                        c7261lM6100h2 = null;
                                    } else {
                                        c7261lM6100h2 = C7261l.m9726a(c7261lM6100h, null, enumC4007FM6101i3 == EnumC4007F.WARN, 1);
                                    }
                                } else {
                                    c7261lM6100h2 = null;
                                }
                            }
                            if (c7261lM6100h2 != null) {
                                c4030q3 = new C4030q(C7261l.m9726a(c7261lM6100h2, null, enumC4007FM6101i2 == EnumC4007F.WARN, 1), set);
                            }
                        }
                    }
                }
                if (c4030q3 != null) {
                    arrayList.add(c4030q3);
                }
            }
            if (!arrayList.isEmpty()) {
                EnumMap enumMap = new EnumMap(EnumC4015b.class);
                for (C4030q c4030q4 : arrayList) {
                    for (EnumC4015b enumC4015b2 : c4030q4.f13700b) {
                        enumMap.containsKey(enumC4015b2);
                        enumMap.put(enumC4015b2, c4030q4);
                    }
                }
                EnumMap enumMap2 = c4037x != null ? new EnumMap((EnumMap) c4037x.f13724a) : new EnumMap(EnumC4015b.class);
                for (Map.Entry entry : enumMap.entrySet()) {
                    EnumC4015b enumC4015b3 = (EnumC4015b) entry.getKey();
                    C4030q c4030q5 = (C4030q) entry.getValue();
                    if (c4030q5 != null) {
                        enumMap2.put(enumC4015b3, c4030q5);
                        z10 = true;
                    }
                }
                if (z10) {
                    return new C4037x(enumMap2);
                }
            }
        }
        return c4037x;
    }

    /* JADX INFO: renamed from: c */
    public final TAnnotation m6095c(TAnnotation tannotation, C18164c c18164c) {
        for (TAnnotation tannotation2 : mo6098f(tannotation)) {
            if (C19981l.m26521c(mo6096d(tannotation2), c18164c)) {
                return tannotation2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public abstract C18164c mo6096d(TAnnotation tannotation);

    /* JADX INFO: renamed from: e */
    public abstract InterfaceC1138e mo6097e(Object obj);

    /* JADX INFO: renamed from: f */
    public abstract Iterable<TAnnotation> mo6098f(TAnnotation tannotation);

    /* JADX INFO: renamed from: g */
    public final boolean m6099g(TAnnotation tannotation, C18164c c18164c) {
        Iterable<TAnnotation> iterableMo6098f = mo6098f(tannotation);
        if ((iterableMo6098f instanceof Collection) && ((Collection) iterableMo6098f).isEmpty()) {
            return false;
        }
        Iterator<TAnnotation> it = iterableMo6098f.iterator();
        while (it.hasNext()) {
            if (C19981l.m26521c(mo6096d(it.next()), c18164c)) {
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
    
        r5 = p456Vi.EnumC7260k.NULLABLE;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C7261l m6100h(TAnnotation tannotation, boolean z10) {
        EnumC7260k enumC7260k;
        C18164c c18164cMo6096d = mo6096d(tannotation);
        if (c18164cMo6096d != null) {
            EnumC4007F enumC4007F = (EnumC4007F) this.f13682a.f13721b.invoke(c18164cMo6096d);
            enumC4007F.getClass();
            if (enumC4007F == EnumC4007F.IGNORE) {
                return null;
            }
            if (C4004C.f13650k.contains(c18164cMo6096d)) {
                enumC7260k = EnumC7260k.NOT_NULL;
            } else if (C4004C.f13651l.contains(c18164cMo6096d)) {
                enumC7260k = EnumC7260k.NULLABLE;
            } else if (C4004C.f13652m.contains(c18164cMo6096d)) {
                enumC7260k = EnumC7260k.FORCE_FLEXIBILITY;
            } else if (c18164cMo6096d.equals(C4004C.f13646g)) {
                String str = (String) C10083v.m14447c0(mo6093a(tannotation, false));
                if (str != null) {
                    switch (str.hashCode()) {
                        case 73135176:
                            break;
                        case 74175084:
                            break;
                        case 433141802:
                            if (str.equals("UNKNOWN")) {
                                enumC7260k = EnumC7260k.FORCE_FLEXIBILITY;
                            }
                            break;
                        case 1933739535:
                            break;
                    }
                } else {
                    enumC7260k = EnumC7260k.NOT_NULL;
                }
            }
            return new C7261l(enumC7260k, enumC4007F == EnumC4007F.WARN || z10);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final EnumC4007F m6101i(TAnnotation tannotation) {
        String str;
        C4036w c4036w = this.f13682a;
        EnumC4007F enumC4007F = c4036w.f13720a.f13729c.get(mo6096d(tannotation));
        if (enumC4007F != null) {
            return enumC4007F;
        }
        TAnnotation tannotationM6095c = m6095c(tannotation, C4004C.f13656q);
        if (tannotationM6095c == null || (str = (String) C10083v.m14447c0(mo6093a(tannotationM6095c, false))) == null) {
            return null;
        }
        EnumC4007F enumC4007F2 = c4036w.f13720a.f13728b;
        if (enumC4007F2 != null) {
            return enumC4007F2;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -2137067054) {
            if (str.equals("IGNORE")) {
                return EnumC4007F.IGNORE;
            }
            return null;
        }
        if (iHashCode == -1838656823) {
            if (str.equals("STRICT")) {
                return EnumC4007F.STRICT;
            }
            return null;
        }
        if (iHashCode == 2656902 && str.equals("WARN")) {
            return EnumC4007F.WARN;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final TAnnotation m6102j(TAnnotation annotation) {
        TAnnotation tannotationM6102j;
        C19981l.m26525g(annotation, "annotation");
        if (!this.f13682a.f13720a.f13730d) {
            if (C10083v.m14436T(C4004C.f13649j, mo6096d(annotation)) || m6099g(annotation, C4004C.f13643d)) {
                return annotation;
            }
            if (m6099g(annotation, C4004C.f13644e)) {
                ConcurrentHashMap<Object, TAnnotation> concurrentHashMap = this.f13683b;
                InterfaceC1138e interfaceC1138eMo6097e = mo6097e(annotation);
                TAnnotation tannotation = concurrentHashMap.get(interfaceC1138eMo6097e);
                if (tannotation != null) {
                    return tannotation;
                }
                Iterator<TAnnotation> it = mo6098f(annotation).iterator();
                do {
                    if (!it.hasNext()) {
                        tannotationM6102j = null;
                        break;
                    }
                    tannotationM6102j = m6102j(it.next());
                } while (tannotationM6102j == null);
                if (tannotationM6102j != null) {
                    TAnnotation tannotationPutIfAbsent = concurrentHashMap.putIfAbsent(interfaceC1138eMo6097e, tannotationM6102j);
                    return tannotationPutIfAbsent == null ? tannotationM6102j : tannotationPutIfAbsent;
                }
            }
        }
        return null;
    }
}
