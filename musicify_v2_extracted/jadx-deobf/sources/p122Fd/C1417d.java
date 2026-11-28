package p122Fd;

import ai.C8537n;
import bi.C10077p;
import bi.C10080s;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17249s5;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17242r5;
import dj.C18167f;
import hk.AbstractC18993a;
import hk.C18968A;
import hk.C18973F;
import hk.C18974G;
import hk.C18986T;
import hk.C19000f;
import hk.C19019y;
import hk.C19020z;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p040Bi.AbstractC0422m;
import p1001zi.C25943l;
import p1001zi.InterfaceC25939h;
import p106Ei.AbstractC1153l0;
import p106Ei.C1109E;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1148j;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1159o0;
import p106Ei.InterfaceC1168v;
import p128Fj.C1467p;
import p128Fj.InterfaceC1460i;
import p168Hi.C1987K;
import p195J3.C2505j;
import p363R6.C5033b;
import p371Re.C5266e;
import p371Re.InterfaceC5193Q;
import p372Rf.C5396B;
import p372Rf.InterfaceC5418q;
import p438V0.C6982b;
import p438V0.C6992g;
import p478X0.C7564a;
import p569bk.InterfaceC10091c;
import p659gj.C18791j;
import p660gk.C18823r;
import p660gk.EnumC18807b;
import p738kj.C19955d;
import p803oi.InterfaceC21237p;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import p903uj.C23582i0;
import p903uj.C23590m0;
import p939wk.C24731F;
import p980yi.C25473h0;
import p980yi.C25489p0;
import p984z0.C25613q;

/* JADX INFO: renamed from: Fd.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1417d implements InterfaceC5418q, InterfaceC5193Q {

    /* JADX INFO: renamed from: b */
    public static C6992g f4414b;

    /* JADX INFO: renamed from: c */
    public static C6982b f4415c;

    /* JADX INFO: renamed from: d */
    public static C7564a f4416d;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4417a;

    public /* synthetic */ C1417d(int i10) {
        this.f4417a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m2437b(int i10) {
        Object[] objArr = new Object[3];
        switch (i10) {
            case 1:
            case 4:
                objArr[0] = "b";
                break;
            case 2:
            case 7:
                objArr[0] = "typeCheckingProcedure";
                break;
            case 3:
            default:
                objArr[0] = CarrierLinkQueryParameters.ADAM_ID;
                break;
            case 5:
            case 10:
                objArr[0] = "subtype";
                break;
            case 6:
            case 11:
                objArr[0] = "supertype";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 9:
                objArr[0] = "typeProjection";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl";
        switch (i10) {
            case 3:
            case 4:
                objArr[2] = "assertEqualTypeConstructors";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "assertSubtype";
                break;
            case 8:
            case 9:
                objArr[2] = "capture";
                break;
            case 10:
            case 11:
                objArr[2] = "noCorrespondingSupertype";
                break;
            default:
                objArr[2] = "assertEqualTypes";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX INFO: renamed from: c */
    public static final Object m2438c(Object obj, InterfaceC1132b interfaceC1132b) {
        AbstractC23607z abstractC23607zM2442g;
        Class clsM2451q;
        return (((interfaceC1132b instanceof InterfaceC1124U) && C18791j.m24949e((InterfaceC1159o0) interfaceC1132b)) || (abstractC23607zM2442g = m2442g(interfaceC1132b)) == null || (clsM2451q = m2451q(abstractC23607zM2442g)) == null) ? obj : m2443h(clsM2451q, interfaceC1132b).invoke(obj, new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x0082  */
    /* JADX WARN: Code duplicated, block: B:31:0x0089  */
    /* JADX WARN: Code duplicated, block: B:40:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:? A[LOOP:0: B:21:0x0061->B:41:?, LOOP_END, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final InterfaceC25939h m2439d(InterfaceC1168v descriptor, InterfaceC25939h interfaceC25939h, boolean z10) {
        List<InterfaceC1157n0> list;
        Iterator<T> it;
        AbstractC23607z type;
        AbstractC23607z returnType;
        AbstractC23607z abstractC23607zM2442g;
        C19981l.m26525g(descriptor, "descriptor");
        if (!C18791j.m24945a(descriptor)) {
            List<InterfaceC1127X> listMo1858w0 = descriptor.mo1858w0();
            C19981l.m26524f(listMo1858w0, "getContextReceiverParameters(...)");
            List<InterfaceC1127X> list2 = listMo1858w0;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                List<InterfaceC1157n0> listMo1855g = descriptor.mo1855g();
                C19981l.m26524f(listMo1855g, "getValueParameters(...)");
                list = listMo1855g;
                if (!(list instanceof Collection)) {
                    it = list.iterator();
                    while (it.hasNext()) {
                        type = ((InterfaceC1157n0) it.next()).getType();
                        C19981l.m26524f(type, "getType(...)");
                        if (C18791j.m24951g(type)) {
                        }
                    }
                    returnType = descriptor.getReturnType();
                    if (returnType != null) {
                    }
                }
                it = list.iterator();
                while (it.hasNext()) {
                    type = ((InterfaceC1157n0) it.next()).getType();
                    C19981l.m26524f(type, "getType(...)");
                    if (C18791j.m24951g(type)) {
                    }
                }
                returnType = descriptor.getReturnType();
                if (returnType != null) {
                }
            }
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                AbstractC23607z type2 = ((InterfaceC1127X) it2.next()).getType();
                C19981l.m26524f(type2, "getType(...)");
                if (C18791j.m24951g(type2)) {
                }
            }
            List<InterfaceC1157n0> listMo1855g2 = descriptor.mo1855g();
            C19981l.m26524f(listMo1855g2, "getValueParameters(...)");
            list = listMo1855g2;
            if (!(list instanceof Collection) && list.isEmpty()) {
                returnType = descriptor.getReturnType();
                return returnType != null ? interfaceC25939h : interfaceC25939h;
            }
            it = list.iterator();
            while (it.hasNext()) {
                type = ((InterfaceC1157n0) it.next()).getType();
                C19981l.m26524f(type, "getType(...)");
                if (C18791j.m24951g(type)) {
                }
            }
            returnType = descriptor.getReturnType();
            if ((returnType != null || !C18791j.m24947c(returnType)) && ((abstractC23607zM2442g = m2442g(descriptor)) == null || !C18791j.m24951g(abstractC23607zM2442g))) {
            }
        }
        return new C25943l(descriptor, interfaceC25939h, z10);
    }

    /* JADX INFO: renamed from: e */
    public static final Object m2440e(C18823r c18823r, InterfaceC10091c deserializer, InputStream inputStream) {
        C19981l.m26525g(c18823r, "<this>");
        C19981l.m26525g(deserializer, "deserializer");
        C1987K c1987k = new C1987K(inputStream);
        try {
            return C18974G.m25174a(c18823r, deserializer, c1987k);
        } finally {
            c1987k.m3289a();
        }
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC1460i m2441f(C18823r c18823r, InputStream inputStream, InterfaceC10091c deserializer, EnumC18807b format) {
        EnumC18807b enumC18807b;
        Iterator c18968a;
        C19981l.m26525g(c18823r, "<this>");
        C19981l.m26525g(deserializer, "deserializer");
        C19981l.m26525g(format, "format");
        C18986T c18986tM7327c = C5033b.m7327c(c18823r, new C1987K(inputStream), new char[C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK]);
        int[] iArr = C19020z.f60943a;
        int i10 = iArr[format.ordinal()];
        if (i10 == 1) {
            enumC18807b = EnumC18807b.WHITESPACE_SEPARATED;
        } else if (i10 != 2) {
            if (i10 != 3) {
                throw new C8537n();
            }
            if (c18986tM7327c.m25222w() == 8) {
                c18986tM7327c.m25212g((byte) 8);
                enumC18807b = EnumC18807b.ARRAY_WRAPPED;
            } else {
                enumC18807b = EnumC18807b.WHITESPACE_SEPARATED;
            }
        } else {
            if (c18986tM7327c.m25222w() != 8) {
                String strM7720e = C5266e.m7720e((byte) 8);
                int i11 = c18986tM7327c.f60892a;
                int i12 = i11 - 1;
                C19000f c19000f = c18986tM7327c.f60867h;
                AbstractC18993a.m25205r(c18986tM7327c, C2505j.m3999e("Expected ", strM7720e, ", but had '", (i11 == c19000f.f60911b || i12 < 0) ? "EOF" : String.valueOf(c19000f.f60910a[i12]), "' instead"), i12, null, 4);
                throw null;
            }
            c18986tM7327c.m25212g((byte) 8);
            enumC18807b = EnumC18807b.ARRAY_WRAPPED;
        }
        int i13 = iArr[enumC18807b.ordinal()];
        if (i13 == 1) {
            c18968a = new C18968A(c18823r, c18986tM7327c, deserializer);
        } else {
            if (i13 != 2) {
                if (i13 != 3) {
                    throw new C8537n();
                }
                throw new IllegalStateException("AbstractJsonLexer.determineFormat must be called beforehand.");
            }
            c18968a = new C19019y(c18823r, c18986tM7327c, deserializer);
        }
        return C1467p.m2505u(new C18973F(c18968a));
    }

    /* JADX INFO: renamed from: g */
    public static final AbstractC23607z m2442g(InterfaceC1132b interfaceC1132b) {
        InterfaceC1127X interfaceC1127XMo1853O = interfaceC1132b.mo1853O();
        InterfaceC1127X interfaceC1127XMo1852L = interfaceC1132b.mo1852L();
        if (interfaceC1127XMo1853O != null) {
            return interfaceC1127XMo1853O.getType();
        }
        if (interfaceC1127XMo1852L != null) {
            if (interfaceC1132b instanceof InterfaceC1148j) {
                return interfaceC1127XMo1852L.getType();
            }
            InterfaceC1150k interfaceC1150kMo1223d = interfaceC1132b.mo1223d();
            InterfaceC1138e interfaceC1138e = interfaceC1150kMo1223d instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1150kMo1223d : null;
            if (interfaceC1138e != null) {
                return interfaceC1138e.mo1865m();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static final Method m2443h(Class cls, InterfaceC1132b descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", new Class[0]);
            C19981l.m26522d(declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new C25473h0("No unbox method found in inline class: " + cls + " (calling " + descriptor + ')');
        }
    }

    /* JADX INFO: renamed from: i */
    public static final ArrayList m2444i(AbstractC23547H abstractC23547H) {
        ArrayList arrayListM2445j = m2445j(C23582i0.m29927a(abstractC23547H));
        if (arrayListM2445j == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(C10077p.m14397A(arrayListM2445j, 10));
        Iterator it = arrayListM2445j.iterator();
        while (it.hasNext()) {
            arrayList.add("unbox-impl-" + ((String) it.next()));
        }
        InterfaceC1144h interfaceC1144hMo1235d = abstractC23547H.mo25157n0().mo1235d();
        C19981l.m26523e(interfaceC1144hMo1235d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Class<?> clsM31632k = C25489p0.m31632k((InterfaceC1138e) interfaceC1144hMo1235d);
        C19981l.m26522d(clsM31632k);
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(clsM31632k.getDeclaredMethod((String) it2.next(), new Class[0]));
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: j */
    public static final ArrayList m2445j(AbstractC23547H abstractC23547H) {
        ?? M568l;
        if (!C18791j.m24952h(abstractC23547H)) {
            return null;
        }
        InterfaceC1144h interfaceC1144hMo1235d = abstractC23547H.mo25157n0().mo1235d();
        C19981l.m26523e(interfaceC1144hMo1235d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        int i10 = C19955d.f64569a;
        AbstractC1153l0<AbstractC23547H> abstractC1153l0Mo1219T = ((InterfaceC1138e) interfaceC1144hMo1235d).mo1219T();
        C1109E c1109e = abstractC1153l0Mo1219T instanceof C1109E ? (C1109E) abstractC1153l0Mo1219T : null;
        C19981l.m26522d(c1109e);
        ArrayList<Pair> arrayList = c1109e.f3407a;
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            C18167f c18167f = (C18167f) pair.component1();
            ArrayList arrayListM2445j = m2445j((AbstractC23547H) pair.component2());
            if (arrayListM2445j != null) {
                M568l = new ArrayList(C10077p.m14397A(arrayListM2445j, 10));
                Iterator it = arrayListM2445j.iterator();
                while (it.hasNext()) {
                    M568l.add(c18167f.m24186g() + '-' + ((String) it.next()));
                }
            } else {
                M568l = C0354c.m568l(c18167f.m24186g());
            }
            C10080s.m14400D((Iterable) M568l, arrayList2);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: k */
    public static long m2446k(CharSequence charSequence) {
        if (charSequence == null) {
            return 0L;
        }
        int length = charSequence.length();
        long jCharAt = -3750763034362895579L;
        for (int i10 = 0; i10 < length; i10++) {
            jCharAt = (jCharAt ^ ((long) charSequence.charAt(i10))) * 1099511628211L;
        }
        return jCharAt;
    }

    /* JADX INFO: renamed from: l */
    public static final void m2447l(C25613q c25613q, InterfaceC21237p interfaceC21237p) {
        C19981l.m26523e(interfaceC21237p, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        C19968J.m26506d(2, interfaceC21237p);
        interfaceC21237p.invoke(c25613q, 1);
    }

    /* JADX INFO: renamed from: m */
    public static String m2448m(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb2 = new StringBuilder(str2.length() + str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            sb2.append(str.charAt(i10));
            if (str2.length() > i10) {
                sb2.append(str2.charAt(i10));
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    /* JADX INFO: renamed from: n */
    public static final int m2449n(C24731F c24731f, int i10) {
        int i11;
        C19981l.m26525g(c24731f, "<this>");
        int i12 = i10 + 1;
        int length = c24731f.f84234e.length;
        int[] iArr = c24731f.f84235f;
        C19981l.m26525g(iArr, "<this>");
        int i13 = length - 1;
        int i14 = 0;
        while (i14 <= i13) {
            i11 = (i14 + i13) >>> 1;
            int i15 = iArr[i11];
            if (i15 < i12) {
                i14 = i11 + 1;
            } else {
                if (i15 <= i12) {
                    if (i11 >= 0) {
                        return i11;
                    }
                    return ~i11;
                }
                i13 = i11 - 1;
            }
        }
        i11 = (-i14) - 1;
        if (i11 >= 0) {
            return i11;
        }
        return ~i11;
    }

    /* JADX INFO: renamed from: p */
    public static final Class m2450p(InterfaceC1150k interfaceC1150k) {
        if (!(interfaceC1150k instanceof InterfaceC1138e) || !C18791j.m24946b(interfaceC1150k)) {
            return null;
        }
        InterfaceC1138e interfaceC1138e = (InterfaceC1138e) interfaceC1150k;
        Class<?> clsM31632k = C25489p0.m31632k(interfaceC1138e);
        if (clsM31632k != null) {
            return clsM31632k;
        }
        throw new C25473h0("Class object for the class " + interfaceC1138e.getName() + " cannot be found (classId=" + C19955d.m26452f((InterfaceC1144h) interfaceC1150k) + ')');
    }

    /* JADX INFO: renamed from: q */
    public static final Class m2451q(AbstractC23607z abstractC23607z) {
        AbstractC23547H abstractC23547HM24953i;
        Class clsM2450p = m2450p(abstractC23607z.mo25157n0().mo1235d());
        if (clsM2450p == null) {
            return null;
        }
        if (C23590m0.m29947e(abstractC23607z) && ((abstractC23547HM24953i = C18791j.m24953i(abstractC23607z)) == null || C23590m0.m29947e(abstractC23547HM24953i) || AbstractC0422m.m761H(abstractC23547HM24953i))) {
            return null;
        }
        return clsM2450p;
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f4417a) {
            case 3:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20940n0());
            default:
                return ((InterfaceC17242r5) C17249s5.f55324b.get()).mo21673d();
        }
    }

    @Override // p372Rf.InterfaceC5420s
    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object mo1280o() {
        return new C5396B("StandardIntegrity");
    }
}
