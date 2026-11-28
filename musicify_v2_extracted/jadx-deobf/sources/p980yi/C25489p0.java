package p980yi;

import ai.C8537n;
import bi.C10056H;
import bi.C10077p;
import bi.C10080s;
import bi.C10083v;
import dj.C18163b;
import dj.C18164c;
import dj.C18167f;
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
import kotlin.jvm.internal.AbstractC19959A;
import kotlin.jvm.internal.C19979j;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.InterfaceC19967I;
import la.C20236f0;
import ni.C20883a;
import p035Bd.C0354c;
import p040Bi.AbstractC0422m;
import p040Bi.C0428s;
import p040Bi.EnumC0425p;
import p084Di.C0880c;
import p1001zi.C25937f;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p127Fi.InterfaceC1435a;
import p127Fi.InterfaceC1436b;
import p127Fi.InterfaceC1441g;
import p149Gj.C1732w;
import p210Ji.C2930b;
import p210Ji.C2933e;
import p210Ji.C2934f;
import p210Ji.C2938j;
import p210Ji.C2939k;
import p231Ki.AbstractC3379x;
import p231Ki.C3361f;
import p231Ki.C3362g;
import p231Ki.C3375t;
import p476Wi.C7509w;
import p515Yi.C8003h;
import p515Yi.C8008m;
import p515Yi.C8013r;
import p552aj.AbstractC8550a;
import p552aj.C8556g;
import p552aj.C8557h;
import p552aj.InterfaceC8552c;
import p626ej.AbstractC18320h;
import p659gj.C18791j;
import p699ij.AbstractC19227g;
import p699ij.AbstractC19231k;
import p699ij.C19221a;
import p699ij.C19222b;
import p699ij.C19226f;
import p699ij.C19230j;
import p699ij.C19240t;
import p699ij.C19242v;
import p699ij.C19245y;
import p738kj.C19955d;
import p803oi.InterfaceC21237p;
import p838qj.C22834E;
import p838qj.C22856l;
import p838qj.C22858n;
import p903uj.AbstractC23607z;
import p903uj.InterfaceC23572d0;
import vi.InterfaceC23814c;
import vi.InterfaceC23827p;

/* JADX INFO: renamed from: yi.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25489p0 {

    /* JADX INFO: renamed from: a */
    public static final C18164c f87684a = new C18164c("kotlin.jvm.JvmStatic");

    /* JADX INFO: renamed from: yi.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f87685a;

        static {
            int[] iArr = new int[EnumC0425p.values().length];
            try {
                iArr[EnumC0425p.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0425p.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0425p.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC0425p.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC0425p.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC0425p.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC0425p.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC0425p.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f87685a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final AbstractC25488p m31622a(InterfaceC23814c interfaceC23814c) {
        AbstractC25488p abstractC25488p = interfaceC23814c instanceof AbstractC25488p ? (AbstractC25488p) interfaceC23814c : null;
        if (abstractC25488p != null) {
            return abstractC25488p;
        }
        C25440H c25440hM31623b = m31623b(interfaceC23814c);
        return c25440hM31623b != null ? c25440hM31623b : m31624c(interfaceC23814c);
    }

    /* JADX INFO: renamed from: b */
    public static final C25440H m31623b(Object obj) {
        C25440H c25440h = obj instanceof C25440H ? (C25440H) obj : null;
        if (c25440h != null) {
            return c25440h;
        }
        C19979j c19979j = obj instanceof C19979j ? (C19979j) obj : null;
        InterfaceC23814c interfaceC23814cCompute = c19979j != null ? c19979j.compute() : null;
        if (interfaceC23814cCompute instanceof C25440H) {
            return (C25440H) interfaceC23814cCompute;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC25459a0<?> m31624c(Object obj) {
        AbstractC25459a0<?> abstractC25459a0 = obj instanceof AbstractC25459a0 ? (AbstractC25459a0) obj : null;
        if (abstractC25459a0 != null) {
            return abstractC25459a0;
        }
        AbstractC19959A abstractC19959A = obj instanceof AbstractC19959A ? (AbstractC19959A) obj : null;
        InterfaceC23814c interfaceC23814cCompute = abstractC19959A != null ? abstractC19959A.compute() : null;
        if (interfaceC23814cCompute instanceof AbstractC25459a0) {
            return (AbstractC25459a0) interfaceC23814cCompute;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final ArrayList m31625d(InterfaceC1435a interfaceC1435a) throws IllegalAccessException, InvocationTargetException {
        List listM568l;
        Annotation annotationM31631j;
        C19981l.m26525g(interfaceC1435a, "<this>");
        InterfaceC1441g annotations = interfaceC1435a.getAnnotations();
        ArrayList<Annotation> arrayList = new ArrayList();
        for (InterfaceC1436b interfaceC1436b : annotations) {
            InterfaceC1133b0 interfaceC1133b0Mo2474h = interfaceC1436b.mo2474h();
            if (interfaceC1133b0Mo2474h instanceof C2930b) {
                annotationM31631j = ((C2930b) interfaceC1133b0Mo2474h).f9521b;
            } else if (interfaceC1133b0Mo2474h instanceof C2939k.a) {
                AbstractC3379x abstractC3379x = ((C2939k.a) interfaceC1133b0Mo2474h).f9533b;
                C3362g c3362g = abstractC3379x instanceof C3362g ? (C3362g) abstractC3379x : null;
                annotationM31631j = c3362g != null ? c3362g.f11370a : null;
            } else {
                annotationM31631j = m31631j(interfaceC1436b);
            }
            if (annotationM31631j != null) {
                arrayList.add(annotationM31631j);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (C20883a.m27451h(C20883a.m27449f((Annotation) it.next())).getSimpleName().equals("Container")) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Annotation annotation : arrayList) {
                        Class clsM27451h = C20883a.m27451h(C20883a.m27449f(annotation));
                        if (!clsM27451h.getSimpleName().equals("Container") || clsM27451h.getAnnotation(InterfaceC19967I.class) == null) {
                            listM568l = C0354c.m568l(annotation);
                        } else {
                            Object objInvoke = clsM27451h.getDeclaredMethod("value", new Class[0]).invoke(annotation, new Object[0]);
                            C19981l.m26523e(objInvoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                            listM568l = C20236f0.m26722d((Annotation[]) objInvoke);
                        }
                        C10080s.m14400D(listM568l, arrayList2);
                    }
                    return arrayList2;
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static final Object m31626e(Type type) {
        C19981l.m26525g(type, "type");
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

    /* JADX INFO: renamed from: f */
    public static final InterfaceC1130a m31627f(Class moduleAnchor, AbstractC18320h.d proto, InterfaceC8552c nameResolver, C8556g c8556g, AbstractC8550a metadataVersion, InterfaceC21237p createDescriptor) {
        List<C8013r> list;
        C19981l.m26525g(moduleAnchor, "moduleAnchor");
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(nameResolver, "nameResolver");
        C19981l.m26525g(metadataVersion, "metadataVersion");
        C19981l.m26525g(createDescriptor, "createDescriptor");
        C2938j c2938jM31607a = C25475i0.m31607a(moduleAnchor);
        if (proto instanceof C8003h) {
            list = ((C8003h) proto).f27548j;
        } else {
            if (!(proto instanceof C8008m)) {
                throw new IllegalStateException(("Unsupported message: " + proto).toString());
            }
            list = ((C8008m) proto).f27616j;
        }
        List<C8013r> list2 = list;
        C22856l c22856l = c2938jM31607a.f9530a;
        C8557h c8557h = C8557h.f29597b;
        C19981l.m26522d(list2);
        return (InterfaceC1130a) createDescriptor.invoke(new C22834E(new C22858n(c22856l, nameResolver, c22856l.f76156b, c8556g, c8557h, metadataVersion, null, null, list2)), proto);
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC1127X m31628g(InterfaceC1132b interfaceC1132b) {
        C19981l.m26525g(interfaceC1132b, "<this>");
        if (interfaceC1132b.mo1852L() == null) {
            return null;
        }
        InterfaceC1150k interfaceC1150kMo1223d = interfaceC1132b.mo1223d();
        C19981l.m26523e(interfaceC1150kMo1223d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return ((InterfaceC1138e) interfaceC1150kMo1223d).mo1867H0();
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m31629h(InterfaceC23827p interfaceC23827p) {
        AbstractC23607z abstractC23607z;
        C19981l.m26525g(interfaceC23827p, "<this>");
        C25467e0 c25467e0 = interfaceC23827p instanceof C25467e0 ? (C25467e0) interfaceC23827p : null;
        return (c25467e0 == null || (abstractC23607z = c25467e0.f87629a) == null || !C18791j.m24952h(abstractC23607z)) ? false : true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: i */
    public static final Class<?> m31630i(ClassLoader classLoader, C18163b c18163b, int i10) {
        String str = C0880c.f2903a;
        C18163b c18163bM1541f = C0880c.m1541f(c18163b.m24160a().f58406a);
        if (c18163bM1541f != null) {
            c18163b = c18163bM1541f;
        }
        String str2 = c18163b.f58402a.f58406a.f58409a;
        String str3 = c18163b.f58403b.f58406a.f58409a;
        if (C19981l.m26521c(str2, "kotlin")) {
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
        sb2.append(C1732w.m2971C(str3, '.', '$'));
        if (i10 > 0) {
            sb2.append(";");
        }
        return C2933e.m4763i(classLoader, sb2.toString());
    }

    /* JADX INFO: renamed from: j */
    public static final Annotation m31631j(InterfaceC1436b interfaceC1436b) {
        InterfaceC1138e interfaceC1138eM26450d = C19955d.m26450d(interfaceC1436b);
        Class<?> clsM31632k = interfaceC1138eM26450d != null ? m31632k(interfaceC1138eM26450d) : null;
        if (clsM31632k == null) {
            clsM31632k = null;
        }
        if (clsM31632k == null) {
            return null;
        }
        Set<Map.Entry<C18167f, AbstractC19227g<?>>> setEntrySet = interfaceC1436b.mo2472a().entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            C18167f c18167f = (C18167f) entry.getKey();
            AbstractC19227g abstractC19227g = (AbstractC19227g) entry.getValue();
            ClassLoader classLoader = clsM31632k.getClassLoader();
            C19981l.m26524f(classLoader, "getClassLoader(...)");
            Object objM31633l = m31633l(abstractC19227g, classLoader);
            Pair pair = objM31633l != null ? new Pair(c18167f.m24185e(), objM31633l) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mapM14330y = C10056H.m14330y(arrayList);
        Set setKeySet = mapM14330y.keySet();
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(setKeySet, 10));
        Iterator it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            arrayList2.add(clsM31632k.getDeclaredMethod((String) it2.next(), new Class[0]));
        }
        return (Annotation) C25937f.m32300a(clsM31632k, mapM14330y, arrayList2);
    }

    /* JADX INFO: renamed from: k */
    public static final Class<?> m31632k(InterfaceC1138e interfaceC1138e) {
        C19981l.m26525g(interfaceC1138e, "<this>");
        InterfaceC1133b0 interfaceC1133b0Mo1225h = interfaceC1138e.mo1225h();
        C19981l.m26524f(interfaceC1133b0Mo1225h, "getSource(...)");
        if (interfaceC1133b0Mo1225h instanceof C7509w) {
            return ((C2934f) ((C7509w) interfaceC1133b0Mo1225h).f25488b).f9524a;
        }
        if (interfaceC1133b0Mo1225h instanceof C2939k.a) {
            AbstractC3379x abstractC3379x = ((C2939k.a) interfaceC1133b0Mo1225h).f9533b;
            C19981l.m26523e(abstractC3379x, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((C3375t) abstractC3379x).f11386a;
        }
        C18163b c18163bM26452f = C19955d.m26452f(interfaceC1138e);
        if (c18163bM26452f == null) {
            return null;
        }
        return m31630i(C3361f.m5238d(interfaceC1138e.getClass()), c18163bM26452f, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public static final Object m31633l(AbstractC19227g<?> abstractC19227g, ClassLoader classLoader) {
        AbstractC23607z abstractC23607z;
        Class<?> clsM31630i;
        if (abstractC19227g instanceof C19221a) {
            return m31631j((InterfaceC1436b) ((C19221a) abstractC19227g).f61473a);
        }
        int i10 = 0;
        if (abstractC19227g instanceof C19222b) {
            C19222b c19222b = (C19222b) abstractC19227g;
            C19245y c19245y = c19222b instanceof C19245y ? (C19245y) c19222b : null;
            if (c19245y != null && (abstractC23607z = c19245y.f61484c) != null) {
                Iterable iterable = (Iterable) c19222b.f61473a;
                ArrayList arrayList = new ArrayList(C10077p.m14397A(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(m31633l((AbstractC19227g) it.next(), classLoader));
                }
                C18167f c18167f = AbstractC0422m.f1448e;
                InterfaceC1144h interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d();
                EnumC0425p enumC0425pM767s = interfaceC1144hMo1235d == null ? null : AbstractC0422m.m767s(interfaceC1144hMo1235d);
                int i11 = enumC0425pM767s == null ? -1 : a.f87685a[enumC0425pM767s.ordinal()];
                T t9 = c19222b.f61473a;
                switch (i11) {
                    case -1:
                        if (!AbstractC0422m.m770z(abstractC23607z)) {
                            throw new IllegalStateException(("Not an array type: " + abstractC23607z).toString());
                        }
                        AbstractC23607z type = ((InterfaceC23572d0) C10083v.m14470z0(abstractC23607z.mo25158y())).getType();
                        C19981l.m26524f(type, "getType(...)");
                        InterfaceC1144h interfaceC1144hMo1235d2 = type.mo25157n0().mo1235d();
                        InterfaceC1138e interfaceC1138e = interfaceC1144hMo1235d2 instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1144hMo1235d2 : null;
                        if (interfaceC1138e == null) {
                            throw new IllegalStateException(("Not a class type: " + type).toString());
                        }
                        if (AbstractC0422m.m762I(type)) {
                            int size = ((List) t9).size();
                            String[] strArr = new String[size];
                            while (i10 < size) {
                                Object obj = arrayList.get(i10);
                                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.String");
                                strArr[i10] = obj;
                                i10++;
                            }
                            return strArr;
                        }
                        if (AbstractC0422m.m766b(interfaceC1138e, C0428s.a.f1498Q)) {
                            int size2 = ((List) t9).size();
                            Class[] clsArr = new Class[size2];
                            while (i10 < size2) {
                                Object obj2 = arrayList.get(i10);
                                C19981l.m26523e(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                                clsArr[i10] = obj2;
                                i10++;
                            }
                            return clsArr;
                        }
                        C18163b c18163bM26452f = C19955d.m26452f(interfaceC1138e);
                        if (c18163bM26452f != null && (clsM31630i = m31630i(classLoader, c18163bM26452f, 0)) != null) {
                            Object objNewInstance = Array.newInstance(clsM31630i, ((List) t9).size());
                            C19981l.m26523e(objNewInstance, "null cannot be cast to non-null type kotlin.Array<in kotlin.Any?>");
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
                        throw new C8537n();
                    case 1:
                        int size4 = ((List) t9).size();
                        boolean[] zArr = new boolean[size4];
                        while (i10 < size4) {
                            Object obj3 = arrayList.get(i10);
                            C19981l.m26523e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            zArr[i10] = ((Boolean) obj3).booleanValue();
                            i10++;
                        }
                        return zArr;
                    case 2:
                        int size5 = ((List) t9).size();
                        char[] cArr = new char[size5];
                        while (i10 < size5) {
                            Object obj4 = arrayList.get(i10);
                            C19981l.m26523e(obj4, "null cannot be cast to non-null type kotlin.Char");
                            cArr[i10] = ((Character) obj4).charValue();
                            i10++;
                        }
                        return cArr;
                    case 3:
                        int size6 = ((List) t9).size();
                        byte[] bArr = new byte[size6];
                        while (i10 < size6) {
                            Object obj5 = arrayList.get(i10);
                            C19981l.m26523e(obj5, "null cannot be cast to non-null type kotlin.Byte");
                            bArr[i10] = ((Byte) obj5).byteValue();
                            i10++;
                        }
                        return bArr;
                    case 4:
                        int size7 = ((List) t9).size();
                        short[] sArr = new short[size7];
                        while (i10 < size7) {
                            Object obj6 = arrayList.get(i10);
                            C19981l.m26523e(obj6, "null cannot be cast to non-null type kotlin.Short");
                            sArr[i10] = ((Short) obj6).shortValue();
                            i10++;
                        }
                        return sArr;
                    case 5:
                        int size8 = ((List) t9).size();
                        int[] iArr = new int[size8];
                        while (i10 < size8) {
                            Object obj7 = arrayList.get(i10);
                            C19981l.m26523e(obj7, "null cannot be cast to non-null type kotlin.Int");
                            iArr[i10] = ((Integer) obj7).intValue();
                            i10++;
                        }
                        return iArr;
                    case 6:
                        int size9 = ((List) t9).size();
                        float[] fArr = new float[size9];
                        while (i10 < size9) {
                            Object obj8 = arrayList.get(i10);
                            C19981l.m26523e(obj8, "null cannot be cast to non-null type kotlin.Float");
                            fArr[i10] = ((Float) obj8).floatValue();
                            i10++;
                        }
                        return fArr;
                    case 7:
                        int size10 = ((List) t9).size();
                        long[] jArr = new long[size10];
                        while (i10 < size10) {
                            Object obj9 = arrayList.get(i10);
                            C19981l.m26523e(obj9, "null cannot be cast to non-null type kotlin.Long");
                            jArr[i10] = ((Long) obj9).longValue();
                            i10++;
                        }
                        return jArr;
                    case 8:
                        int size11 = ((List) t9).size();
                        double[] dArr = new double[size11];
                        while (i10 < size11) {
                            Object obj10 = arrayList.get(i10);
                            C19981l.m26523e(obj10, "null cannot be cast to non-null type kotlin.Double");
                            dArr[i10] = ((Double) obj10).doubleValue();
                            i10++;
                        }
                        return dArr;
                }
            }
        } else if (abstractC19227g instanceof C19230j) {
            Pair pair = (Pair) ((C19230j) abstractC19227g).f61473a;
            C18163b c18163b = (C18163b) pair.component1();
            C18167f c18167f2 = (C18167f) pair.component2();
            Class<?> clsM31630i2 = m31630i(classLoader, c18163b, 0);
            if (clsM31630i2 != null) {
                return Enum.valueOf(clsM31630i2, c18167f2.m24185e());
            }
        } else {
            if (!(abstractC19227g instanceof C19240t)) {
                if ((abstractC19227g instanceof AbstractC19231k) || (abstractC19227g instanceof C19242v)) {
                    return null;
                }
                return abstractC19227g.mo25600b();
            }
            C19240t.a aVar = (C19240t.a) ((C19240t) abstractC19227g).f61473a;
            if (aVar instanceof C19240t.a.b) {
                C19226f c19226f = ((C19240t.a.b) aVar).f61483a;
                return m31630i(classLoader, c19226f.f61471a, c19226f.f61472b);
            }
            if (!(aVar instanceof C19240t.a.C26224a)) {
                throw new C8537n();
            }
            InterfaceC1144h interfaceC1144hMo1235d3 = ((C19240t.a.C26224a) aVar).f61482a.mo25157n0().mo1235d();
            InterfaceC1138e interfaceC1138e2 = interfaceC1144hMo1235d3 instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1144hMo1235d3 : null;
            if (interfaceC1138e2 != null) {
                return m31632k(interfaceC1138e2);
            }
        }
        return null;
    }
}
