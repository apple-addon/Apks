package p013Ad;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicReference;
import p035Bd.C0358g;
import p035Bd.C0361j;
import p118F9.C1364j;
import p196J4.C2802w1;
import p798od.AbstractC21189g;

/* JADX INFO: renamed from: Ad.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0128n implements Serializable {

    /* JADX INFO: renamed from: H */
    public static final C0125k f425H;

    /* JADX INFO: renamed from: L */
    public static final C0125k f426L;

    /* JADX INFO: renamed from: M */
    public static final C0125k f427M;

    /* JADX INFO: renamed from: Q */
    public static final C0125k f428Q;

    /* JADX INFO: renamed from: T */
    public static final C0125k f429T;

    /* JADX INFO: renamed from: U */
    public static final C0125k f430U;

    /* JADX INFO: renamed from: V */
    public static final C0125k f431V;

    /* JADX INFO: renamed from: b */
    public static final AbstractC21189g[] f432b = new AbstractC21189g[0];

    /* JADX INFO: renamed from: c */
    public static final C0128n f433c = new C0128n();

    /* JADX INFO: renamed from: d */
    public static final C0127m f434d = C0127m.f409g;

    /* JADX INFO: renamed from: e */
    public static final Class<?> f435e = String.class;

    /* JADX INFO: renamed from: f */
    public static final Class<?> f436f = Object.class;

    /* JADX INFO: renamed from: g */
    public static final Class<?> f437g = Comparable.class;

    /* JADX INFO: renamed from: h */
    public static final Class<?> f438h = Class.class;

    /* JADX INFO: renamed from: j */
    public static final Class<?> f439j = Enum.class;

    /* JADX INFO: renamed from: k */
    public static final Class<?> f440k;

    /* JADX INFO: renamed from: l */
    public static final Class<?> f441l;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: x */
    public static final Class<?> f442x;

    /* JADX INFO: renamed from: y */
    public static final C0125k f443y;

    /* JADX INFO: renamed from: a */
    public final C0361j<Object, AbstractC21189g> f444a = new C0361j<>(16, 200);

    static {
        Class<?> cls = Boolean.TYPE;
        f440k = cls;
        Class<?> cls2 = Integer.TYPE;
        f441l = cls2;
        Class<?> cls3 = Long.TYPE;
        f442x = cls3;
        f443y = new C0125k(cls);
        f425H = new C0125k(cls2);
        f426L = new C0125k(cls3);
        f427M = new C0125k(String.class);
        f428Q = new C0125k(Object.class);
        f429T = new C0125k(Comparable.class);
        f430U = new C0125k(Enum.class);
        f431V = new C0125k(Class.class);
    }

    /* JADX INFO: renamed from: a */
    public static C0125k m296a(Class cls) {
        if (!cls.isPrimitive()) {
            if (cls == f435e) {
                return f427M;
            }
            if (cls == f436f) {
                return f428Q;
            }
            return null;
        }
        if (cls == f440k) {
            return f443y;
        }
        if (cls == f441l) {
            return f425H;
        }
        if (cls == f442x) {
            return f426L;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m297e(AbstractC21189g abstractC21189g, AbstractC21189g abstractC21189g2) {
        if (abstractC21189g2 instanceof C0122h) {
            ((C0122h) abstractC21189g2).f399x = abstractC21189g;
            return true;
        }
        if (abstractC21189g.f69047b == abstractC21189g2.f69047b) {
            List<AbstractC21189g> listM295d = abstractC21189g.mo281k1().m295d();
            List<AbstractC21189g> listM295d2 = abstractC21189g2.mo281k1().m295d();
            int size = listM295d.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (m297e(listM295d.get(i10), listM295d2.get(i10))) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC21189g m298f(Class cls, AbstractC21189g abstractC21189g) {
        Class<?> cls2 = abstractC21189g.f69047b;
        if (cls2 == cls) {
            return abstractC21189g;
        }
        AbstractC21189g abstractC21189gMo289j1 = abstractC21189g.mo289j1(cls);
        if (abstractC21189gMo289j1 != null) {
            return abstractC21189gMo289j1;
        }
        if (cls.isAssignableFrom(cls2)) {
            throw new IllegalArgumentException(String.format("Internal error: class %s not included as super-type for %s", cls.getName(), abstractC21189g));
        }
        throw new IllegalArgumentException(String.format("Class %s not a super-type of %s", cls.getName(), abstractC21189g));
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC21189g[] m299h(Class cls, AbstractC21189g abstractC21189g) {
        AbstractC21189g abstractC21189gMo289j1 = abstractC21189g.mo289j1(cls);
        return abstractC21189gMo289j1 == null ? f432b : abstractC21189gMo289j1.mo281k1().f411b;
    }

    @Deprecated
    /* JADX INFO: renamed from: i */
    public static void m300i(Class cls) {
        C0127m c0127m = f434d;
        if (c0127m.f411b.length != 0 || m296a(cls) == null) {
            new C0125k(cls, c0127m, null, null);
        }
    }

    /* JADX INFO: renamed from: j */
    public static C0125k m301j() {
        f433c.getClass();
        return f428Q;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC21189g m302b(C0117c c0117c, Type type, C0127m c0127m) {
        AbstractC21189g abstractC21189g;
        Type[] bounds;
        AbstractC21189g abstractC21189g2;
        C0127m c0127mM294c;
        if (type instanceof Class) {
            return m303c(c0117c, (Class) type, f434d);
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Class<?> cls = (Class) parameterizedType.getRawType();
            if (cls == f439j) {
                return f430U;
            }
            if (cls == f437g) {
                return f429T;
            }
            if (cls == f438h) {
                return f431V;
            }
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments == null ? 0 : actualTypeArguments.length;
            if (length == 0) {
                c0127mM294c = f434d;
            } else {
                AbstractC21189g[] abstractC21189gArr = new AbstractC21189g[length];
                for (int i10 = 0; i10 < length; i10++) {
                    abstractC21189gArr[i10] = m302b(c0117c, actualTypeArguments[i10], c0127m);
                }
                c0127mM294c = C0127m.m294c(cls, abstractC21189gArr);
            }
            return m303c(c0117c, cls, c0127mM294c);
        }
        if (type instanceof AbstractC21189g) {
            return (AbstractC21189g) type;
        }
        if (type instanceof GenericArrayType) {
            AbstractC21189g abstractC21189gM302b = m302b(c0117c, ((GenericArrayType) type).getGenericComponentType(), c0127m);
            int i11 = C0115a.f385y;
            return new C0115a(abstractC21189gM302b, c0127m, Array.newInstance(abstractC21189gM302b.f69047b, 0), null, null, false);
        }
        if (!(type instanceof TypeVariable)) {
            if (type instanceof WildcardType) {
                return m302b(c0117c, ((WildcardType) type).getUpperBounds()[0], c0127m);
            }
            StringBuilder sb2 = new StringBuilder("Unrecognized Type: ");
            sb2.append(type == null ? "[null]" : type.toString());
            throw new IllegalArgumentException(sb2.toString());
        }
        TypeVariable typeVariable = (TypeVariable) type;
        String name = typeVariable.getName();
        if (c0127m == null) {
            throw new IllegalArgumentException(C1364j.m2297c("Null `bindings` passed (type variable \"", name, "\")"));
        }
        String[] strArr = c0127m.f410a;
        int length2 = strArr.length;
        int i12 = 0;
        while (true) {
            if (i12 >= length2) {
                abstractC21189g = null;
                break;
            }
            if (name.equals(strArr[i12])) {
                abstractC21189g = c0127m.f411b[i12];
                if (!(abstractC21189g instanceof C0124j) || (abstractC21189g2 = ((C0124j) abstractC21189g).f402l) == null) {
                    break;
                    break;
                }
                abstractC21189g = abstractC21189g2;
                break;
            }
            i12++;
        }
        if (abstractC21189g != null) {
            return abstractC21189g;
        }
        String[] strArr2 = c0127m.f412c;
        if (strArr2 != null) {
            int length3 = strArr2.length;
            do {
                length3--;
                if (length3 >= 0) {
                }
            } while (!name.equals(strArr2[length3]));
            return f428Q;
        }
        String[] strArr3 = c0127m.f412c;
        int length4 = strArr3 == null ? 0 : strArr3.length;
        String[] strArr4 = length4 == 0 ? new String[1] : (String[]) Arrays.copyOf(strArr3, 1 + length4);
        strArr4[length4] = name;
        C0127m c0127m2 = new C0127m(c0127m.f410a, c0127m.f411b, strArr4);
        synchronized (typeVariable) {
            bounds = typeVariable.getBounds();
        }
        return m302b(c0117c, bounds[0], c0127m2);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX INFO: renamed from: c */
    public final AbstractC21189g m303c(C0117c c0117c, Class<?> cls, C0127m c0127m) {
        Object aVar;
        C0117c c0117c2;
        C0117c c0117c3;
        AbstractC21189g abstractC21189gM302b;
        AbstractC21189g[] abstractC21189gArrM304d;
        AbstractC21189g[] abstractC21189gArr;
        AbstractC21189g abstractC21189gMo245A1;
        AbstractC21189g abstractC21189g;
        C0127m c0127m2;
        Class<?> cls2;
        C0127m c0127m3;
        Class<?> cls3;
        AbstractC21189g abstractC21189g2;
        Class<?> cls4 = cls;
        C0125k c0125kM296a = m296a(cls4);
        if (c0125kM296a != null) {
            return c0125kM296a;
        }
        if (c0127m != null) {
            AbstractC21189g[] abstractC21189gArr2 = c0127m.f411b;
            if (abstractC21189gArr2.length == 0) {
                aVar = cls4;
            } else {
                aVar = new C0127m.a(cls4, abstractC21189gArr2, c0127m.f413d);
            }
        } else {
            aVar = cls4;
        }
        C0361j<Object, AbstractC21189g> c0361j = this.f444a;
        AbstractC21189g abstractC21189g3 = c0361j.f1239b.get(aVar);
        if (abstractC21189g3 != null) {
            return abstractC21189g3;
        }
        if (c0117c == null) {
            c0117c3 = new C0117c(null, cls4);
        } else {
            if (((Class) c0117c.f393c) != cls4) {
                Object obj = c0117c.f392b;
                while (true) {
                    C0117c c0117c4 = (C0117c) obj;
                    if (c0117c4 == null) {
                        c0117c2 = null;
                        break;
                    }
                    if (((Class) c0117c4.f393c) == cls4) {
                        c0117c2 = c0117c4;
                        break;
                    }
                    obj = c0117c4.f392b;
                }
            } else {
                c0117c2 = c0117c;
            }
            if (c0117c2 != null) {
                C0124j c0124j = new C0124j(cls, f434d, null, null, 0, null, null, false);
                if (((ArrayList) c0117c2.f394d) == null) {
                    c0117c2.f394d = new ArrayList();
                }
                ((ArrayList) c0117c2.f394d).add(c0124j);
                return c0124j;
            }
            c0117c3 = new C0117c(c0117c, cls4);
        }
        int i10 = 0;
        if (cls4.isArray()) {
            AbstractC21189g abstractC21189gM302b2 = m302b(c0117c3, cls4.getComponentType(), c0127m);
            int i11 = C0115a.f385y;
            abstractC21189gMo245A1 = new C0115a(abstractC21189gM302b2, c0127m, Array.newInstance(abstractC21189gM302b2.f69047b, 0), null, null, false);
        } else {
            if (cls4.isInterface()) {
                abstractC21189gArrM304d = m304d(c0117c3, cls4, c0127m);
                abstractC21189gM302b = null;
            } else {
                Annotation[] annotationArr = C0358g.f1227a;
                Type genericSuperclass = cls4.getGenericSuperclass();
                abstractC21189gM302b = genericSuperclass == null ? null : m302b(c0117c3, genericSuperclass, c0127m);
                abstractC21189gArrM304d = m304d(c0117c3, cls4, c0127m);
            }
            AbstractC21189g abstractC21189g4 = f427M;
            if (cls4 == Properties.class) {
                abstractC21189gArr = abstractC21189gArrM304d;
                abstractC21189g = abstractC21189gM302b;
                cls2 = Properties.class;
                abstractC21189gMo245A1 = new C0121g(cls4, c0127m, abstractC21189g, abstractC21189gArr, abstractC21189g4, abstractC21189g4, null, null, false);
                cls4 = cls4;
                c0127m2 = c0127m;
            } else {
                abstractC21189gArr = abstractC21189gArrM304d;
                abstractC21189gMo245A1 = abstractC21189g3;
                abstractC21189g = abstractC21189gM302b;
                c0127m2 = c0127m;
                cls2 = Properties.class;
                if (abstractC21189g != null) {
                    abstractC21189gMo245A1 = abstractC21189g.mo245A1(cls4, c0127m2, abstractC21189g, abstractC21189gArr);
                }
            }
            if (abstractC21189gMo245A1 == null) {
                C0127m c0127m4 = c0127m2 == null ? f434d : c0127m2;
                AbstractC21189g abstractC21189g5 = f428Q;
                if (cls4 == Map.class) {
                    if (cls4 == cls2) {
                        abstractC21189g5 = abstractC21189g4;
                    } else {
                        List<AbstractC21189g> listM295d = c0127m4.m295d();
                        int size = listM295d.size();
                        if (size == 0) {
                            abstractC21189g4 = abstractC21189g5;
                        } else {
                            if (size != 2) {
                                throw new IllegalArgumentException("Strange Map type " + cls4.getName() + ": cannot determine type parameters");
                            }
                            AbstractC21189g abstractC21189g6 = listM295d.get(0);
                            abstractC21189g5 = listM295d.get(1);
                            abstractC21189g4 = abstractC21189g6;
                        }
                    }
                    c0127m3 = c0127m2;
                    cls3 = cls;
                    abstractC21189gMo245A1 = new C0121g(cls3, c0127m4, abstractC21189g, abstractC21189gArr, abstractC21189g4, abstractC21189g5, null, null, false);
                } else {
                    c0127m3 = c0127m2;
                    cls3 = cls4;
                    C0127m c0127m5 = c0127m4;
                    if (cls3 == Collection.class) {
                        List<AbstractC21189g> listM295d2 = c0127m5.m295d();
                        if (!listM295d2.isEmpty()) {
                            if (listM295d2.size() != 1) {
                                throw new IllegalArgumentException("Strange Collection type " + cls3.getName() + ": cannot determine type parameters");
                            }
                            abstractC21189g5 = listM295d2.get(0);
                        }
                        abstractC21189gMo245A1 = new C0119e(cls3, c0127m5, abstractC21189g, abstractC21189gArr, abstractC21189g5, null, null, false);
                    } else if (cls3 == AtomicReference.class) {
                        List<AbstractC21189g> listM295d3 = c0127m5.m295d();
                        if (!listM295d3.isEmpty()) {
                            if (listM295d3.size() != 1) {
                                throw new IllegalArgumentException("Strange Reference type " + cls3.getName() + ": cannot determine type parameters");
                            }
                            abstractC21189g5 = listM295d3.get(0);
                        }
                        abstractC21189gMo245A1 = new C0123i(cls3, c0127m5, abstractC21189g, abstractC21189gArr, abstractC21189g5, null, null, null, false);
                    } else {
                        abstractC21189gMo245A1 = null;
                    }
                }
                if (abstractC21189gMo245A1 == null) {
                    int length = abstractC21189gArr.length;
                    while (true) {
                        if (i10 >= length) {
                            abstractC21189g2 = null;
                            break;
                        }
                        AbstractC21189g abstractC21189gMo245A2 = abstractC21189gArr[i10].mo245A1(cls3, c0127m3, abstractC21189g, abstractC21189gArr);
                        if (abstractC21189gMo245A2 != null) {
                            abstractC21189g2 = abstractC21189gMo245A2;
                            break;
                        }
                        i10++;
                    }
                    abstractC21189gMo245A1 = abstractC21189g2 == null ? new C0125k(cls3, c0127m3, abstractC21189g, abstractC21189gArr) : abstractC21189g2;
                }
            }
        }
        ArrayList<C0124j> arrayList = (ArrayList) c0117c3.f394d;
        if (arrayList != null) {
            for (C0124j c0124j2 : arrayList) {
                if (c0124j2.f402l != null) {
                    throw new IllegalStateException("Trying to re-set self reference; old value = " + c0124j2.f402l + ", new = " + abstractC21189gMo245A1);
                }
                c0124j2.f402l = abstractC21189gMo245A1;
            }
        }
        if (!abstractC21189gMo245A1.mo254u1()) {
            c0361j.m600b(aVar, abstractC21189gMo245A1);
        }
        return abstractC21189gMo245A1;
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC21189g[] m304d(C0117c c0117c, Class<?> cls, C0127m c0127m) {
        Annotation[] annotationArr = C0358g.f1227a;
        Type[] genericInterfaces = cls.getGenericInterfaces();
        if (genericInterfaces == null || genericInterfaces.length == 0) {
            return f432b;
        }
        int length = genericInterfaces.length;
        AbstractC21189g[] abstractC21189gArr = new AbstractC21189g[length];
        for (int i10 = 0; i10 < length; i10++) {
            abstractC21189gArr[i10] = m302b(c0117c, genericInterfaces[i10], c0127m);
        }
        return abstractC21189gArr;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x0087  */
    /* JADX WARN: Code duplicated, block: B:44:0x008d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0093 A[LOOP:0: B:45:0x0091->B:46:0x0093, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x0124  */
    /* JADX WARN: Code duplicated, block: B:75:0x0128  */
    /* JADX WARN: Code duplicated, block: B:77:0x012e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0144  */
    /* JADX WARN: Code duplicated, block: B:84:0x0170  */
    /* JADX WARN: Code duplicated, block: B:90:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x011e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006f, code lost:
    
        if (r0 == java.util.EnumSet.class) goto L39;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:82:0x0144, please report this as an issue */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC21189g m305g(Class cls, AbstractC21189g abstractC21189g) {
        int length;
        C0122h[] c0122hArr;
        int i10;
        int i11;
        Class<?> cls2;
        AbstractC21189g abstractC21189gMo289j1;
        List<AbstractC21189g> listM295d;
        List<AbstractC21189g> listM295d2;
        int size;
        int i12;
        String str;
        AbstractC21189g[] abstractC21189gArr;
        AbstractC21189g abstractC21189gM303c;
        AbstractC21189g abstractC21189gM301j;
        AbstractC21189g abstractC21189g2;
        AbstractC21189g abstractC21189g3;
        Class<?> cls3;
        Class<?> cls4 = abstractC21189g.f69047b;
        if (cls4 != cls) {
            C0127m c0127m = f434d;
            if (cls4 == Object.class) {
                abstractC21189gM303c = m303c(null, cls, c0127m);
            } else {
                if (!cls4.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException(String.format("Class %s not subtype of %s", cls.getName(), abstractC21189g));
                }
                if (abstractC21189g.mo281k1().f411b.length == 0) {
                    abstractC21189gM303c = m303c(null, cls, c0127m);
                } else if (!abstractC21189g.mo255x1()) {
                    length = cls.getTypeParameters().length;
                    if (length == 0) {
                        abstractC21189gM303c = m303c(null, cls, c0127m);
                    } else {
                        c0122hArr = new C0122h[length];
                        for (i11 = 0; i11 < length; i11++) {
                            c0122hArr[i11] = new C0122h(i11);
                        }
                        AbstractC21189g abstractC21189gM303c2 = m303c(null, cls, C0127m.m294c(cls, c0122hArr));
                        cls2 = abstractC21189g.f69047b;
                        abstractC21189gMo289j1 = abstractC21189gM303c2.mo289j1(cls2);
                        if (abstractC21189gMo289j1 == null) {
                            throw new IllegalArgumentException(C2802w1.m4655d("Internal error: unable to locate supertype (", cls2.getName(), ") from resolved subtype ", cls.getName()));
                        }
                        listM295d = abstractC21189g.mo281k1().m295d();
                        listM295d2 = abstractC21189gMo289j1.mo281k1().m295d();
                        size = listM295d.size();
                        i12 = 0;
                        while (true) {
                            if (i12 >= size) {
                                str = null;
                                break;
                            }
                            abstractC21189g2 = listM295d.get(i12);
                            abstractC21189g3 = listM295d2.get(i12);
                            if (m297e(abstractC21189g2, abstractC21189g3) && !abstractC21189g2.m27939v1(Object.class) && (i12 != 0 || !abstractC21189g.m27939v1(Map.class) || !abstractC21189g3.m27939v1(Object.class))) {
                                Class<?> cls5 = abstractC21189g2.f69047b;
                                if (!cls5.isInterface() || (cls5 != (cls3 = abstractC21189g3.f69047b) && !cls5.isAssignableFrom(cls3))) {
                                    str = String.format("Type parameter #%d/%d differs; can not specialize %s with %s", Integer.valueOf(i12 + 1), Integer.valueOf(size), abstractC21189g2.mo286f1(), abstractC21189g3.mo286f1());
                                    break;
                                }
                            }
                            i12++;
                        }
                        if (str != null) {
                            throw new IllegalArgumentException("Failed to specialize base type " + abstractC21189g.mo286f1() + " as " + cls.getName() + ", problem: " + str);
                        }
                        abstractC21189gArr = new AbstractC21189g[length];
                        for (i10 = 0; i10 < length; i10++) {
                            abstractC21189gM301j = c0122hArr[i10].f399x;
                            if (abstractC21189gM301j == null) {
                                abstractC21189gM301j = m301j();
                            }
                            abstractC21189gArr[i10] = abstractC21189gM301j;
                        }
                        abstractC21189gM303c = m303c(null, cls, C0127m.m294c(cls, abstractC21189gArr));
                    }
                } else if (abstractC21189g.mo271z1()) {
                    if (cls == HashMap.class || cls == LinkedHashMap.class || cls == EnumMap.class || cls == TreeMap.class) {
                        abstractC21189gM303c = m303c(null, cls, C0127m.m293b(cls, abstractC21189g.mo270o1(), abstractC21189g.mo251l1()));
                    } else {
                        length = cls.getTypeParameters().length;
                        if (length == 0) {
                            abstractC21189gM303c = m303c(null, cls, c0127m);
                        } else {
                            c0122hArr = new C0122h[length];
                            while (i11 < length) {
                                c0122hArr[i11] = new C0122h(i11);
                            }
                            AbstractC21189g abstractC21189gM303c3 = m303c(null, cls, C0127m.m294c(cls, c0122hArr));
                            cls2 = abstractC21189g.f69047b;
                            abstractC21189gMo289j1 = abstractC21189gM303c3.mo289j1(cls2);
                            if (abstractC21189gMo289j1 == null) {
                                throw new IllegalArgumentException(C2802w1.m4655d("Internal error: unable to locate supertype (", cls2.getName(), ") from resolved subtype ", cls.getName()));
                            }
                            listM295d = abstractC21189g.mo281k1().m295d();
                            listM295d2 = abstractC21189gMo289j1.mo281k1().m295d();
                            size = listM295d.size();
                            i12 = 0;
                            while (true) {
                                if (i12 >= size) {
                                    str = null;
                                    break;
                                }
                                abstractC21189g2 = listM295d.get(i12);
                                abstractC21189g3 = listM295d2.get(i12);
                                if (m297e(abstractC21189g2, abstractC21189g3)) {
                                }
                                i12++;
                            }
                            if (str != null) {
                                throw new IllegalArgumentException("Failed to specialize base type " + abstractC21189g.mo286f1() + " as " + cls.getName() + ", problem: " + str);
                            }
                            abstractC21189gArr = new AbstractC21189g[length];
                            while (i10 < length) {
                                abstractC21189gM301j = c0122hArr[i10].f399x;
                                if (abstractC21189gM301j == null) {
                                    abstractC21189gM301j = m301j();
                                }
                                abstractC21189gArr[i10] = abstractC21189gM301j;
                            }
                            abstractC21189gM303c = m303c(null, cls, C0127m.m294c(cls, abstractC21189gArr));
                        }
                    }
                } else if (!abstractC21189g.mo263w1()) {
                    length = cls.getTypeParameters().length;
                    if (length == 0) {
                        abstractC21189gM303c = m303c(null, cls, c0127m);
                    } else {
                        c0122hArr = new C0122h[length];
                        while (i11 < length) {
                            c0122hArr[i11] = new C0122h(i11);
                        }
                        AbstractC21189g abstractC21189gM303c4 = m303c(null, cls, C0127m.m294c(cls, c0122hArr));
                        cls2 = abstractC21189g.f69047b;
                        abstractC21189gMo289j1 = abstractC21189gM303c4.mo289j1(cls2);
                        if (abstractC21189gMo289j1 == null) {
                            throw new IllegalArgumentException(C2802w1.m4655d("Internal error: unable to locate supertype (", cls2.getName(), ") from resolved subtype ", cls.getName()));
                        }
                        listM295d = abstractC21189g.mo281k1().m295d();
                        listM295d2 = abstractC21189gMo289j1.mo281k1().m295d();
                        size = listM295d.size();
                        i12 = 0;
                        while (true) {
                            if (i12 >= size) {
                                str = null;
                                break;
                            }
                            abstractC21189g2 = listM295d.get(i12);
                            abstractC21189g3 = listM295d2.get(i12);
                            if (m297e(abstractC21189g2, abstractC21189g3)) {
                            }
                            i12++;
                        }
                        if (str != null) {
                            throw new IllegalArgumentException("Failed to specialize base type " + abstractC21189g.mo286f1() + " as " + cls.getName() + ", problem: " + str);
                        }
                        abstractC21189gArr = new AbstractC21189g[length];
                        while (i10 < length) {
                            abstractC21189gM301j = c0122hArr[i10].f399x;
                            if (abstractC21189gM301j == null) {
                                abstractC21189gM301j = m301j();
                            }
                            abstractC21189gArr[i10] = abstractC21189gM301j;
                        }
                        abstractC21189gM303c = m303c(null, cls, C0127m.m294c(cls, abstractC21189gArr));
                    }
                } else if (cls == ArrayList.class || cls == LinkedList.class || cls == HashSet.class || cls == TreeSet.class) {
                    abstractC21189gM303c = m303c(null, cls, C0127m.m292a(cls, abstractC21189g.mo251l1()));
                }
            }
            return abstractC21189gM303c.mo257D1(abstractC21189g);
        }
        return abstractC21189g;
    }
}
