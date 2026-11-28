package Ad;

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
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n implements Serializable {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final k f455H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final k f456L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final k f457M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final k f458Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final k f459T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final k f460U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final k f461V;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p303od.g[] f462b = new p303od.g[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f463c = new n();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f464d = m.f439g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class<?> f465e = String.class;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class<?> f466f = Object.class;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Class<?> f467g = Comparable.class;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Class<?> f468h = Class.class;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Class<?> f469j = Enum.class;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Class<?> f470k;
    public static final Class<?> l;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Class<?> f471x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final k f472y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bd.j<Object, p303od.g> f473a = new Bd.j<>(16, 200);

    static {
        Class<?> cls = Boolean.TYPE;
        f470k = cls;
        Class<?> cls2 = Integer.TYPE;
        l = cls2;
        Class<?> cls3 = Long.TYPE;
        f471x = cls3;
        f472y = new k(cls);
        f455H = new k(cls2);
        f456L = new k(cls3);
        f457M = new k(String.class);
        f458Q = new k(Object.class);
        f459T = new k(Comparable.class);
        f460U = new k(Enum.class);
        f461V = new k(Class.class);
    }

    public static k a(Class cls) {
        if (!cls.isPrimitive()) {
            if (cls == f465e) {
                return f457M;
            }
            if (cls == f466f) {
                return f458Q;
            }
            return null;
        }
        if (cls == f470k) {
            return f472y;
        }
        if (cls == l) {
            return f455H;
        }
        if (cls == f471x) {
            return f456L;
        }
        return null;
    }

    public static boolean e(p303od.g gVar, p303od.g gVar2) {
        if (gVar2 instanceof h) {
            ((h) gVar2).f431x = gVar;
            return true;
        }
        if (gVar.f67370b == gVar2.f67370b) {
            List<p303od.g> listD = gVar.k1().d();
            List<p303od.g> listD2 = gVar2.k1().d();
            int size = listD.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (e(listD.get(i10), listD2.get(i10))) {
                }
            }
            return true;
        }
        return false;
    }

    public static p303od.g f(Class cls, p303od.g gVar) {
        Class<?> cls2 = gVar.f67370b;
        if (cls2 == cls) {
            return gVar;
        }
        p303od.g gVarJ1 = gVar.j1(cls);
        if (gVarJ1 != null) {
            return gVarJ1;
        }
        if (cls.isAssignableFrom(cls2)) {
            throw new IllegalArgumentException(String.format("Internal error: class %s not included as super-type for %s", cls.getName(), gVar));
        }
        throw new IllegalArgumentException(String.format("Class %s not a super-type of %s", cls.getName(), gVar));
    }

    public static p303od.g[] h(Class cls, p303od.g gVar) {
        p303od.g gVarJ1 = gVar.j1(cls);
        return gVarJ1 == null ? f462b : gVarJ1.k1().f441b;
    }

    @Deprecated
    public static void i(Class cls) {
        m mVar = f464d;
        if (mVar.f441b.length != 0 || a(cls) == null) {
            new k(cls, mVar, null, null);
        }
    }

    public static k j() {
        f463c.getClass();
        return f458Q;
    }

    public final p303od.g b(c cVar, Type type, m mVar) {
        p303od.g gVar;
        Type[] bounds;
        p303od.g gVar2;
        m mVarC;
        if (type instanceof Class) {
            return c(cVar, (Class) type, f464d);
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Class<?> cls = (Class) parameterizedType.getRawType();
            if (cls == f469j) {
                return f460U;
            }
            if (cls == f467g) {
                return f459T;
            }
            if (cls == f468h) {
                return f461V;
            }
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments == null ? 0 : actualTypeArguments.length;
            if (length == 0) {
                mVarC = f464d;
            } else {
                p303od.g[] gVarArr = new p303od.g[length];
                for (int i10 = 0; i10 < length; i10++) {
                    gVarArr[i10] = b(cVar, actualTypeArguments[i10], mVar);
                }
                mVarC = m.c(cls, gVarArr);
            }
            return c(cVar, cls, mVarC);
        }
        if (type instanceof p303od.g) {
            return (p303od.g) type;
        }
        if (type instanceof GenericArrayType) {
            p303od.g gVarB = b(cVar, ((GenericArrayType) type).getGenericComponentType(), mVar);
            int i11 = a.f421y;
            return new a(gVarB, mVar, Array.newInstance(gVarB.f67370b, 0), null, null, false);
        }
        if (!(type instanceof TypeVariable)) {
            if (type instanceof WildcardType) {
                return b(cVar, ((WildcardType) type).getUpperBounds()[0], mVar);
            }
            StringBuilder sb2 = new StringBuilder("Unrecognized Type: ");
            sb2.append(type == null ? "[null]" : type.toString());
            throw new IllegalArgumentException(sb2.toString());
        }
        TypeVariable typeVariable = (TypeVariable) type;
        String name = typeVariable.getName();
        if (mVar == null) {
            throw new IllegalArgumentException(F9.j.c("Null `bindings` passed (type variable \"", name, "\")"));
        }
        String[] strArr = mVar.f440a;
        int length2 = strArr.length;
        int i12 = 0;
        while (true) {
            if (i12 >= length2) {
                gVar = null;
                break;
            }
            if (name.equals(strArr[i12])) {
                gVar = mVar.f441b[i12];
                if (!(gVar instanceof j) || (gVar2 = ((j) gVar).l) == null) {
                    break;
                    break;
                }
                gVar = gVar2;
                break;
            }
            i12++;
        }
        if (gVar != null) {
            return gVar;
        }
        String[] strArr2 = mVar.f442c;
        if (strArr2 != null) {
            int length3 = strArr2.length;
            do {
                length3--;
                if (length3 >= 0) {
                }
            } while (!name.equals(strArr2[length3]));
            return f458Q;
        }
        String[] strArr3 = mVar.f442c;
        int length4 = strArr3 == null ? 0 : strArr3.length;
        String[] strArr4 = length4 == 0 ? new String[1] : (String[]) Arrays.copyOf(strArr3, 1 + length4);
        strArr4[length4] = name;
        m mVar2 = new m(mVar.f440a, mVar.f441b, strArr4);
        synchronized (typeVariable) {
            bounds = typeVariable.getBounds();
        }
        return b(cVar, bounds[0], mVar2);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    public final p303od.g c(c cVar, Class<?> cls, m mVar) {
        Object aVar;
        c cVar2;
        c cVar3;
        p303od.g gVarB;
        p303od.g[] gVarArrD;
        p303od.g[] gVarArr;
        p303od.g gVarA1;
        p303od.g gVar;
        m mVar2;
        Class<?> cls2;
        m mVar3;
        Class<?> cls3;
        p303od.g gVar2;
        Class<?> cls4 = cls;
        k kVarA = a(cls4);
        if (kVarA != null) {
            return kVarA;
        }
        if (mVar != null) {
            p303od.g[] gVarArr2 = mVar.f441b;
            if (gVarArr2.length == 0) {
                aVar = cls4;
            } else {
                aVar = new m.a(cls4, gVarArr2, mVar.f443d);
            }
        } else {
            aVar = cls4;
        }
        Bd.j<Object, p303od.g> jVar = this.f473a;
        p303od.g gVar3 = jVar.f1257b.get(aVar);
        if (gVar3 != null) {
            return gVar3;
        }
        if (cVar == null) {
            cVar3 = new c(null, cls4);
        } else {
            if (((Class) cVar.f428c) != cls4) {
                Object obj = cVar.f427b;
                while (true) {
                    c cVar4 = (c) obj;
                    if (cVar4 == null) {
                        cVar2 = null;
                        break;
                    }
                    if (((Class) cVar4.f428c) == cls4) {
                        cVar2 = cVar4;
                        break;
                    }
                    obj = cVar4.f427b;
                }
            } else {
                cVar2 = cVar;
            }
            if (cVar2 != null) {
                j jVar2 = new j(cls, f464d, null, null, 0, null, null, false);
                if (((ArrayList) cVar2.f429d) == null) {
                    cVar2.f429d = new ArrayList();
                }
                ((ArrayList) cVar2.f429d).add(jVar2);
                return jVar2;
            }
            cVar3 = new c(cVar, cls4);
        }
        int i10 = 0;
        if (cls4.isArray()) {
            p303od.g gVarB2 = b(cVar3, cls4.getComponentType(), mVar);
            int i11 = a.f421y;
            gVarA1 = new a(gVarB2, mVar, Array.newInstance(gVarB2.f67370b, 0), null, null, false);
        } else {
            if (cls4.isInterface()) {
                gVarArrD = d(cVar3, cls4, mVar);
                gVarB = null;
            } else {
                Annotation[] annotationArr = Bd.g.f1245a;
                Type genericSuperclass = cls4.getGenericSuperclass();
                gVarB = genericSuperclass == null ? null : b(cVar3, genericSuperclass, mVar);
                gVarArrD = d(cVar3, cls4, mVar);
            }
            p303od.g gVar4 = f457M;
            if (cls4 == Properties.class) {
                gVarArr = gVarArrD;
                gVar = gVarB;
                cls2 = Properties.class;
                gVarA1 = new g(cls4, mVar, gVar, gVarArr, gVar4, gVar4, null, null, false);
                cls4 = cls4;
                mVar2 = mVar;
            } else {
                gVarArr = gVarArrD;
                gVarA1 = gVar3;
                gVar = gVarB;
                mVar2 = mVar;
                cls2 = Properties.class;
                if (gVar != null) {
                    gVarA1 = gVar.A1(cls4, mVar2, gVar, gVarArr);
                }
            }
            if (gVarA1 == null) {
                m mVar4 = mVar2 == null ? f464d : mVar2;
                p303od.g gVar5 = f458Q;
                if (cls4 == Map.class) {
                    if (cls4 == cls2) {
                        gVar5 = gVar4;
                    } else {
                        List<p303od.g> listD = mVar4.d();
                        int size = listD.size();
                        if (size == 0) {
                            gVar4 = gVar5;
                        } else {
                            if (size != 2) {
                                throw new IllegalArgumentException("Strange Map type " + cls4.getName() + ": cannot determine type parameters");
                            }
                            p303od.g gVar6 = listD.get(0);
                            gVar5 = listD.get(1);
                            gVar4 = gVar6;
                        }
                    }
                    mVar3 = mVar2;
                    cls3 = cls;
                    gVarA1 = new g(cls3, mVar4, gVar, gVarArr, gVar4, gVar5, null, null, false);
                } else {
                    mVar3 = mVar2;
                    cls3 = cls4;
                    m mVar5 = mVar4;
                    if (cls3 == Collection.class) {
                        List<p303od.g> listD2 = mVar5.d();
                        if (!listD2.isEmpty()) {
                            if (listD2.size() != 1) {
                                throw new IllegalArgumentException("Strange Collection type " + cls3.getName() + ": cannot determine type parameters");
                            }
                            gVar5 = listD2.get(0);
                        }
                        gVarA1 = new e(cls3, mVar5, gVar, gVarArr, gVar5, null, null, false);
                    } else if (cls3 == AtomicReference.class) {
                        List<p303od.g> listD3 = mVar5.d();
                        if (!listD3.isEmpty()) {
                            if (listD3.size() != 1) {
                                throw new IllegalArgumentException("Strange Reference type " + cls3.getName() + ": cannot determine type parameters");
                            }
                            gVar5 = listD3.get(0);
                        }
                        gVarA1 = new i(cls3, mVar5, gVar, gVarArr, gVar5, null, null, null, false);
                    } else {
                        gVarA1 = null;
                    }
                }
                if (gVarA1 == null) {
                    int length = gVarArr.length;
                    while (true) {
                        if (i10 >= length) {
                            gVar2 = null;
                            break;
                        }
                        p303od.g gVarA2 = gVarArr[i10].A1(cls3, mVar3, gVar, gVarArr);
                        if (gVarA2 != null) {
                            gVar2 = gVarA2;
                            break;
                        }
                        i10++;
                    }
                    gVarA1 = gVar2 == null ? new k(cls3, mVar3, gVar, gVarArr) : gVar2;
                }
            }
        }
        ArrayList<j> arrayList = (ArrayList) cVar3.f429d;
        if (arrayList != null) {
            for (j jVar3 : arrayList) {
                if (jVar3.l != null) {
                    throw new IllegalStateException("Trying to re-set self reference; old value = " + jVar3.l + ", new = " + gVarA1);
                }
                jVar3.l = gVarA1;
            }
        }
        if (!gVarA1.u1()) {
            jVar.b(aVar, gVarA1);
        }
        return gVarA1;
    }

    public final p303od.g[] d(c cVar, Class<?> cls, m mVar) {
        Annotation[] annotationArr = Bd.g.f1245a;
        Type[] genericInterfaces = cls.getGenericInterfaces();
        if (genericInterfaces == null || genericInterfaces.length == 0) {
            return f462b;
        }
        int length = genericInterfaces.length;
        p303od.g[] gVarArr = new p303od.g[length];
        for (int i10 = 0; i10 < length; i10++) {
            gVarArr[i10] = b(cVar, genericInterfaces[i10], mVar);
        }
        return gVarArr;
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p303od.g g(java.lang.Class r14, p303od.g r15) {
        /*
            Method dump skipped, instruction units count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ad.n.g(java.lang.Class, od.g):od.g");
    }
}
