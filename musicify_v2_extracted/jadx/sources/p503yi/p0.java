package p503yi;

import Bi.p;
import Ei.InterfaceC1068a;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.X;
import Ei.b0;
import Fi.b;
import Fi.g;
import Gj.w;
import Ji.e;
import Ji.j;
import Ji.k;
import Ki.C1633f;
import Ki.C1634g;
import Ki.t;
import Ki.x;
import Yi.m;
import Yi.r;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.C5266j;
import kotlin.jvm.internal.I;
import kotlin.jvm.internal.l;
import p020ai.n;
import p042bi.H;
import p042bi.s;
import p042bi.v;
import p087dj.c;
import p087dj.f;
import p109ej.h;
import p190ij.C5078a;
import p190ij.C5079b;
import p190ij.y;
import p232kj.d;
import p242la.C5335f0;
import p348qj.C6249l;
import p348qj.C6251n;
import p348qj.E;
import p426uj.AbstractC6333z;
import p426uj.d0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f85781a = new c("kotlin.jvm.JvmStatic");

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85782a;

        static {
            int[] iArr = new int[p.values().length];
            try {
                iArr[p.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[p.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[p.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[p.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f85782a = iArr;
        }
    }

    public static final AbstractC6943p a(p445vi.c cVar) {
        AbstractC6943p abstractC6943p = cVar instanceof AbstractC6943p ? (AbstractC6943p) cVar : null;
        if (abstractC6943p != null) {
            return abstractC6943p;
        }
        H hB = b(cVar);
        return hB != null ? hB : c(cVar);
    }

    public static final H b(Object obj) {
        H h3 = obj instanceof H ? (H) obj : null;
        if (h3 != null) {
            return h3;
        }
        C5266j c5266j = obj instanceof C5266j ? (C5266j) obj : null;
        p445vi.c cVarCompute = c5266j != null ? c5266j.compute() : null;
        if (cVarCompute instanceof H) {
            return (H) cVarCompute;
        }
        return null;
    }

    public static final a0<?> c(Object obj) {
        a0<?> a0Var = obj instanceof a0 ? (a0) obj : null;
        if (a0Var != null) {
            return a0Var;
        }
        A a10 = obj instanceof A ? (A) obj : null;
        p445vi.c cVarCompute = a10 != null ? a10.compute() : null;
        if (cVarCompute instanceof a0) {
            return (a0) cVarCompute;
        }
        return null;
    }

    public static final ArrayList d(Fi.a aVar) throws IllegalAccessException, InvocationTargetException {
        List listL;
        Annotation annotationJ;
        l.g(aVar, "<this>");
        g annotations = aVar.getAnnotations();
        ArrayList<Annotation> arrayList = new ArrayList();
        for (b bVar : annotations) {
            b0 b0VarH = bVar.h();
            if (b0VarH instanceof Ji.b) {
                annotationJ = ((Ji.b) b0VarH).f9409b;
            } else if (b0VarH instanceof k.a) {
                x xVar = ((k.a) b0VarH).f9421b;
                C1634g c1634g = xVar instanceof C1634g ? (C1634g) xVar : null;
                annotationJ = c1634g != null ? c1634g.f11244a : null;
            } else {
                annotationJ = j(bVar);
            }
            if (annotationJ != null) {
                arrayList.add(annotationJ);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (p287ni.a.h(p287ni.a.f((Annotation) it.next())).getSimpleName().equals("Container")) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Annotation annotation : arrayList) {
                        Class clsH = p287ni.a.h(p287ni.a.f(annotation));
                        if (!clsH.getSimpleName().equals("Container") || clsH.getAnnotation(I.class) == null) {
                            listL = Bd.c.l(annotation);
                        } else {
                            Object objInvoke = clsH.getDeclaredMethod("value", new Class[0]).invoke(annotation, new Object[0]);
                            l.e(objInvoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                            listL = C5335f0.d((Annotation[]) objInvoke);
                        }
                        s.D(listL, arrayList2);
                    }
                    return arrayList2;
                }
            }
        }
        return arrayList;
    }

    public static final Object e(Type type) {
        l.g(type, "type");
        if (!(type instanceof Class)) {
            return null;
        }
        Class cls = (Class) type;
        if (!cls.isPrimitive()) {
            return null;
        }
        if (cls.equals(Boolean.TYPE)) {
            return Boolean.FALSE;
        }
        if (cls.equals(Character.TYPE)) {
            return (char) 0;
        }
        if (cls.equals(Byte.TYPE)) {
            return (byte) 0;
        }
        if (cls.equals(Short.TYPE)) {
            return (short) 0;
        }
        if (cls.equals(Integer.TYPE)) {
            return 0;
        }
        if (cls.equals(Float.TYPE)) {
            return Float.valueOf(0.0f);
        }
        if (cls.equals(Long.TYPE)) {
            return 0L;
        }
        if (cls.equals(Double.TYPE)) {
            return Double.valueOf(0.0d);
        }
        if (cls.equals(Void.TYPE)) {
            throw new IllegalStateException("Parameter with void type is illegal");
        }
        throw new UnsupportedOperationException("Unknown primitive: " + type);
    }

    public static final InterfaceC1068a f(Class moduleAnchor, h.d proto, p021aj.c nameResolver, p021aj.g gVar, p021aj.a metadataVersion, p308oi.p createDescriptor) {
        List<r> list;
        l.g(moduleAnchor, "moduleAnchor");
        l.g(proto, "proto");
        l.g(nameResolver, "nameResolver");
        l.g(metadataVersion, "metadataVersion");
        l.g(createDescriptor, "createDescriptor");
        j jVarA = i0.a(moduleAnchor);
        if (proto instanceof Yi.h) {
            list = ((Yi.h) proto).f27176j;
        } else {
            if (!(proto instanceof m)) {
                throw new IllegalStateException(("Unsupported message: " + proto).toString());
            }
            list = ((m) proto).f27240j;
        }
        List<r> list2 = list;
        C6249l c6249l = jVarA.f9418a;
        p021aj.h hVar = p021aj.h.f29181b;
        l.d(list2);
        return (InterfaceC1068a) createDescriptor.invoke(new E(new C6251n(c6249l, nameResolver, c6249l.f74442b, gVar, hVar, metadataVersion, null, null, list2)), proto);
    }

    public static final X g(InterfaceC1069b interfaceC1069b) {
        l.g(interfaceC1069b, "<this>");
        if (interfaceC1069b.L() == null) {
            return null;
        }
        InterfaceC1078k interfaceC1078kD = interfaceC1069b.d();
        l.e(interfaceC1078kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return ((InterfaceC1072e) interfaceC1078kD).H0();
    }

    public static final boolean h(p445vi.p pVar) {
        AbstractC6333z abstractC6333z;
        l.g(pVar, "<this>");
        e0 e0Var = pVar instanceof e0 ? (e0) pVar : null;
        return (e0Var == null || (abstractC6333z = e0Var.f85726a) == null || !p151gj.j.h(abstractC6333z)) ? false : true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class<?> i(ClassLoader classLoader, p087dj.b bVar, int i10) {
        String str = Di.c.f2901a;
        p087dj.b bVarF = Di.c.f(bVar.a().f56897a);
        if (bVarF != null) {
            bVar = bVarF;
        }
        String str2 = bVar.f56893a.f56897a.f56900a;
        String str3 = bVar.f56894b.f56897a.f56900a;
        if (l.c(str2, "kotlin")) {
            switch (str3.hashCode()) {
                case -901856463:
                    if (str3.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (str3.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (str3.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (str3.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (str3.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (str3.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (str3.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (str3.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (str3.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        if (i10 > 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append("[");
            }
            sb2.append("L");
        }
        if (str2.length() > 0) {
            sb2.append(str2.concat("."));
        }
        sb2.append(w.C(str3, '.', '$'));
        if (i10 > 0) {
            sb2.append(";");
        }
        return e.i(classLoader, sb2.toString());
    }

    public static final Annotation j(b bVar) {
        InterfaceC1072e interfaceC1072eD = d.d(bVar);
        Class<?> clsK = interfaceC1072eD != null ? k(interfaceC1072eD) : null;
        if (clsK == null) {
            clsK = null;
        }
        if (clsK == null) {
            return null;
        }
        Set<Map.Entry<f, p190ij.g<?>>> setEntrySet = bVar.a().entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            f fVar = (f) entry.getKey();
            p190ij.g gVar = (p190ij.g) entry.getValue();
            ClassLoader classLoader = clsK.getClassLoader();
            l.f(classLoader, "getClassLoader(...)");
            Object objL = l(gVar, classLoader);
            Pair pair = objL != null ? new Pair(fVar.e(), objL) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mapY = H.y(arrayList);
        Set setKeySet = mapY.keySet();
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(setKeySet, 10));
        Iterator it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            arrayList2.add(clsK.getDeclaredMethod((String) it2.next(), new Class[0]));
        }
        return (Annotation) p523zi.f.a(clsK, mapY, arrayList2);
    }

    public static final Class<?> k(InterfaceC1072e interfaceC1072e) {
        l.g(interfaceC1072e, "<this>");
        b0 b0VarH = interfaceC1072e.h();
        l.f(b0VarH, "getSource(...)");
        if (b0VarH instanceof Wi.w) {
            return ((Ji.f) ((Wi.w) b0VarH).f25151b).f9412a;
        }
        if (b0VarH instanceof k.a) {
            x xVar = ((k.a) b0VarH).f9421b;
            l.e(xVar, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((t) xVar).f11260a;
        }
        p087dj.b bVarF = d.f(interfaceC1072e);
        if (bVarF == null) {
            return null;
        }
        return i(C1633f.d(interfaceC1072e.getClass()), bVarF, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object l(p190ij.g<?> gVar, ClassLoader classLoader) {
        AbstractC6333z abstractC6333z;
        Class<?> clsI;
        if (gVar instanceof C5078a) {
            return j((b) ((C5078a) gVar).f59905a);
        }
        int i10 = 0;
        if (gVar instanceof C5079b) {
            C5079b c5079b = (C5079b) gVar;
            y yVar = c5079b instanceof y ? (y) c5079b : null;
            if (yVar != null && (abstractC6333z = yVar.f59916c) != null) {
                Iterable iterable = (Iterable) c5079b.f59905a;
                ArrayList arrayList = new ArrayList(p042bi.p.A(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(l((p190ij.g) it.next(), classLoader));
                }
                f fVar = Bi.m.f1460e;
                InterfaceC1075h interfaceC1075hD = abstractC6333z.n0().d();
                p pVarS = interfaceC1075hD == null ? null : Bi.m.s(interfaceC1075hD);
                int i11 = pVarS == null ? -1 : a.f85782a[pVarS.ordinal()];
                T t9 = c5079b.f59905a;
                switch (i11) {
                    case -1:
                        if (!Bi.m.z(abstractC6333z)) {
                            throw new IllegalStateException(("Not an array type: " + abstractC6333z).toString());
                        }
                        AbstractC6333z type = ((d0) v.z0(abstractC6333z.y())).getType();
                        l.f(type, "getType(...)");
                        InterfaceC1075h interfaceC1075hD2 = type.n0().d();
                        InterfaceC1072e interfaceC1072e = interfaceC1075hD2 instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1075hD2 : null;
                        if (interfaceC1072e == null) {
                            throw new IllegalStateException(("Not a class type: " + type).toString());
                        }
                        if (Bi.m.I(type)) {
                            int size = ((List) t9).size();
                            String[] strArr = new String[size];
                            while (i10 < size) {
                                Object obj = arrayList.get(i10);
                                l.e(obj, "null cannot be cast to non-null type kotlin.String");
                                strArr[i10] = obj;
                                i10++;
                            }
                            return strArr;
                        }
                        if (Bi.m.b(interfaceC1072e, Bi.s.a.f1509Q)) {
                            int size2 = ((List) t9).size();
                            Class[] clsArr = new Class[size2];
                            while (i10 < size2) {
                                Object obj2 = arrayList.get(i10);
                                l.e(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                                clsArr[i10] = obj2;
                                i10++;
                            }
                            return clsArr;
                        }
                        p087dj.b bVarF = d.f(interfaceC1072e);
                        if (bVarF != null && (clsI = i(classLoader, bVarF, 0)) != null) {
                            Object objNewInstance = Array.newInstance(clsI, ((List) t9).size());
                            l.e(objNewInstance, "null cannot be cast to non-null type kotlin.Array<in kotlin.Any?>");
                            Object[] objArr = (Object[]) objNewInstance;
                            int size3 = arrayList.size();
                            while (i10 < size3) {
                                objArr[i10] = arrayList.get(i10);
                                i10++;
                            }
                            return objArr;
                        }
                        break;
                    case 0:
                    default:
                        throw new n();
                    case 1:
                        int size4 = ((List) t9).size();
                        boolean[] zArr = new boolean[size4];
                        while (i10 < size4) {
                            Object obj3 = arrayList.get(i10);
                            l.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            zArr[i10] = ((Boolean) obj3).booleanValue();
                            i10++;
                        }
                        return zArr;
                    case 2:
                        int size5 = ((List) t9).size();
                        char[] cArr = new char[size5];
                        while (i10 < size5) {
                            Object obj4 = arrayList.get(i10);
                            l.e(obj4, "null cannot be cast to non-null type kotlin.Char");
                            cArr[i10] = ((Character) obj4).charValue();
                            i10++;
                        }
                        return cArr;
                    case 3:
                        int size6 = ((List) t9).size();
                        byte[] bArr = new byte[size6];
                        while (i10 < size6) {
                            Object obj5 = arrayList.get(i10);
                            l.e(obj5, "null cannot be cast to non-null type kotlin.Byte");
                            bArr[i10] = ((Byte) obj5).byteValue();
                            i10++;
                        }
                        return bArr;
                    case 4:
                        int size7 = ((List) t9).size();
                        short[] sArr = new short[size7];
                        while (i10 < size7) {
                            Object obj6 = arrayList.get(i10);
                            l.e(obj6, "null cannot be cast to non-null type kotlin.Short");
                            sArr[i10] = ((Short) obj6).shortValue();
                            i10++;
                        }
                        return sArr;
                    case 5:
                        int size8 = ((List) t9).size();
                        int[] iArr = new int[size8];
                        while (i10 < size8) {
                            Object obj7 = arrayList.get(i10);
                            l.e(obj7, "null cannot be cast to non-null type kotlin.Int");
                            iArr[i10] = ((Integer) obj7).intValue();
                            i10++;
                        }
                        return iArr;
                    case 6:
                        int size9 = ((List) t9).size();
                        float[] fArr = new float[size9];
                        while (i10 < size9) {
                            Object obj8 = arrayList.get(i10);
                            l.e(obj8, "null cannot be cast to non-null type kotlin.Float");
                            fArr[i10] = ((Float) obj8).floatValue();
                            i10++;
                        }
                        return fArr;
                    case 7:
                        int size10 = ((List) t9).size();
                        long[] jArr = new long[size10];
                        while (i10 < size10) {
                            Object obj9 = arrayList.get(i10);
                            l.e(obj9, "null cannot be cast to non-null type kotlin.Long");
                            jArr[i10] = ((Long) obj9).longValue();
                            i10++;
                        }
                        return jArr;
                    case 8:
                        int size11 = ((List) t9).size();
                        double[] dArr = new double[size11];
                        while (i10 < size11) {
                            Object obj10 = arrayList.get(i10);
                            l.e(obj10, "null cannot be cast to non-null type kotlin.Double");
                            dArr[i10] = ((Double) obj10).doubleValue();
                            i10++;
                        }
                        return dArr;
                }
            }
        } else if (gVar instanceof p190ij.j) {
            Pair pair = (Pair) ((p190ij.j) gVar).f59905a;
            p087dj.b bVar = (p087dj.b) pair.component1();
            f fVar2 = (f) pair.component2();
            Class<?> clsI2 = i(classLoader, bVar, 0);
            if (clsI2 != null) {
                return Enum.valueOf(clsI2, fVar2.e());
            }
        } else {
            if (!(gVar instanceof p190ij.t)) {
                if ((gVar instanceof p190ij.k) || (gVar instanceof p190ij.v)) {
                    return null;
                }
                return gVar.b();
            }
            ij.t.a aVar = (ij.t.a) ((p190ij.t) gVar).f59905a;
            if (aVar instanceof ij.t.a.b) {
                p190ij.f fVar3 = ((ij.t.a.b) aVar).f59915a;
                return i(classLoader, fVar3.f59903a, fVar3.f59904b);
            }
            if (!(aVar instanceof ij.t.a.C0711a)) {
                throw new n();
            }
            InterfaceC1075h interfaceC1075hD3 = ((ij.t.a.C0711a) aVar).f59914a.n0().d();
            InterfaceC1072e interfaceC1072e2 = interfaceC1075hD3 instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1075hD3 : null;
            if (interfaceC1072e2 != null) {
                return k(interfaceC1072e2);
            }
        }
        return null;
    }
}
