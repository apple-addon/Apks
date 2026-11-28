package Fd;

import Bi.m;
import Ei.E;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1077j;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.U;
import Ei.X;
import Ei.l0;
import Ei.n0;
import Ei.o0;
import Fj.i;
import Fj.p;
import Hi.K;
import J3.C1344j;
import Re.C1906e;
import Re.Q;
import Rf.B;
import Rf.q;
import V0.C2536b;
import V0.C2541g;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.C;
import com.google.android.gms.internal.measurement.C4690s5;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.InterfaceC4683r5;
import com.google.android.gms.internal.measurement.L4;
import gk.EnumC5004b;
import gk.r;
import hk.A;
import hk.AbstractC5019a;
import hk.C5024f;
import hk.C5042y;
import hk.C5043z;
import hk.F;
import hk.G;
import hk.T;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.l;
import p020ai.n;
import p042bi.s;
import p087dj.f;
import p151gj.j;
import p426uj.AbstractC6333z;
import p426uj.H;
import p426uj.i0;
import p426uj.m0;
import p503yi.h0;
import p503yi.p0;
import p506z0.C6994q;
import p523zi.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements q, Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C2541g f4394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C2536b f4395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static X0.a f4396d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4397a;

    public /* synthetic */ d(int i10) {
        this.f4397a = i10;
    }

    public static /* synthetic */ void b(int i10) {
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

    public static final Object c(Object obj, InterfaceC1069b interfaceC1069b) {
        AbstractC6333z abstractC6333zG;
        Class clsQ;
        return (((interfaceC1069b instanceof U) && j.e((o0) interfaceC1069b)) || (abstractC6333zG = g(interfaceC1069b)) == null || (clsQ = q(abstractC6333zG)) == null) ? obj : h(clsQ, interfaceC1069b).invoke(obj, new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x0082  */
    /* JADX WARN: Code duplicated, block: B:31:0x0089  */
    /* JADX WARN: Code duplicated, block: B:40:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:? A[LOOP:0: B:21:0x0061->B:41:?, LOOP_END, SYNTHETIC] */
    public static final h d(InterfaceC1088v descriptor, h hVar, boolean z10) {
        List<n0> list;
        Iterator<T> it;
        AbstractC6333z type;
        AbstractC6333z returnType;
        AbstractC6333z abstractC6333zG;
        l.g(descriptor, "descriptor");
        if (!j.a(descriptor)) {
            List<X> listW0 = descriptor.w0();
            l.f(listW0, "getContextReceiverParameters(...)");
            List<X> list2 = listW0;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                List<n0> listG = descriptor.g();
                l.f(listG, "getValueParameters(...)");
                list = listG;
                if (!(list instanceof Collection)) {
                    it = list.iterator();
                    while (it.hasNext()) {
                        type = ((n0) it.next()).getType();
                        l.f(type, "getType(...)");
                        if (j.g(type)) {
                        }
                    }
                    returnType = descriptor.getReturnType();
                    if (returnType != null) {
                    }
                }
                it = list.iterator();
                while (it.hasNext()) {
                    type = ((n0) it.next()).getType();
                    l.f(type, "getType(...)");
                    if (j.g(type)) {
                    }
                }
                returnType = descriptor.getReturnType();
                if (returnType != null) {
                }
            }
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                AbstractC6333z type2 = ((X) it2.next()).getType();
                l.f(type2, "getType(...)");
                if (j.g(type2)) {
                }
            }
            List<n0> listG2 = descriptor.g();
            l.f(listG2, "getValueParameters(...)");
            list = listG2;
            if (!(list instanceof Collection) && list.isEmpty()) {
                returnType = descriptor.getReturnType();
                return returnType != null ? hVar : hVar;
            }
            it = list.iterator();
            while (it.hasNext()) {
                type = ((n0) it.next()).getType();
                l.f(type, "getType(...)");
                if (j.g(type)) {
                }
            }
            returnType = descriptor.getReturnType();
            if ((returnType != null || !j.c(returnType)) && ((abstractC6333zG = g(descriptor)) == null || !j.g(abstractC6333zG))) {
            }
        }
        return new p523zi.l(descriptor, hVar, z10);
    }

    public static final Object e(r rVar, p044bk.c deserializer, InputStream inputStream) {
        l.g(rVar, "<this>");
        l.g(deserializer, "deserializer");
        K k10 = new K(inputStream);
        try {
            return G.a(rVar, deserializer, k10);
        } finally {
            k10.a();
        }
    }

    public static final i f(r rVar, InputStream inputStream, p044bk.c deserializer, EnumC5004b format) {
        EnumC5004b enumC5004b;
        Iterator a10;
        l.g(rVar, "<this>");
        l.g(deserializer, "deserializer");
        l.g(format, "format");
        T tC = R6.b.c(rVar, new K(inputStream), new char[C.ROLE_FLAG_HAS_CHAPTER_TRACK]);
        int[] iArr = C5043z.f59381a;
        int i10 = iArr[format.ordinal()];
        if (i10 == 1) {
            enumC5004b = EnumC5004b.WHITESPACE_SEPARATED;
        } else if (i10 != 2) {
            if (i10 != 3) {
                throw new n();
            }
            if (tC.w() == 8) {
                tC.g((byte) 8);
                enumC5004b = EnumC5004b.ARRAY_WRAPPED;
            } else {
                enumC5004b = EnumC5004b.WHITESPACE_SEPARATED;
            }
        } else {
            if (tC.w() != 8) {
                String strE = C1906e.e((byte) 8);
                int i11 = tC.f59330a;
                int i12 = i11 - 1;
                C5024f c5024f = tC.f59305h;
                AbstractC5019a.r(tC, C1344j.e("Expected ", strE, ", but had '", (i11 == c5024f.f59349b || i12 < 0) ? "EOF" : String.valueOf(c5024f.f59348a[i12]), "' instead"), i12, null, 4);
                throw null;
            }
            tC.g((byte) 8);
            enumC5004b = EnumC5004b.ARRAY_WRAPPED;
        }
        int i13 = iArr[enumC5004b.ordinal()];
        if (i13 == 1) {
            a10 = new A(rVar, tC, deserializer);
        } else {
            if (i13 != 2) {
                if (i13 != 3) {
                    throw new n();
                }
                throw new IllegalStateException("AbstractJsonLexer.determineFormat must be called beforehand.");
            }
            a10 = new C5042y(rVar, tC, deserializer);
        }
        return p.u(new F(a10));
    }

    public static final AbstractC6333z g(InterfaceC1069b interfaceC1069b) {
        X xO = interfaceC1069b.O();
        X xL = interfaceC1069b.L();
        if (xO != null) {
            return xO.getType();
        }
        if (xL != null) {
            if (interfaceC1069b instanceof InterfaceC1077j) {
                return xL.getType();
            }
            InterfaceC1078k interfaceC1078kD = interfaceC1069b.d();
            InterfaceC1072e interfaceC1072e = interfaceC1078kD instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1078kD : null;
            if (interfaceC1072e != null) {
                return interfaceC1072e.m();
            }
        }
        return null;
    }

    public static final Method h(Class cls, InterfaceC1069b descriptor) {
        l.g(descriptor, "descriptor");
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", new Class[0]);
            l.d(declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new h0("No unbox method found in inline class: " + cls + " (calling " + descriptor + ')');
        }
    }

    public static final ArrayList i(H h3) {
        ArrayList arrayListJ = j(i0.a(h3));
        if (arrayListJ == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(p042bi.p.A(arrayListJ, 10));
        Iterator it = arrayListJ.iterator();
        while (it.hasNext()) {
            arrayList.add("unbox-impl-" + ((String) it.next()));
        }
        InterfaceC1075h interfaceC1075hD = h3.n0().d();
        l.e(interfaceC1075hD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Class<?> clsK = p0.k((InterfaceC1072e) interfaceC1075hD);
        l.d(clsK);
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(clsK.getDeclaredMethod((String) it2.next(), new Class[0]));
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    public static final ArrayList j(H h3) {
        ?? L5;
        if (!j.h(h3)) {
            return null;
        }
        InterfaceC1075h interfaceC1075hD = h3.n0().d();
        l.e(interfaceC1075hD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        int i10 = p232kj.d.f62951a;
        l0<H> l0VarT = ((InterfaceC1072e) interfaceC1075hD).T();
        E e10 = l0VarT instanceof E ? (E) l0VarT : null;
        l.d(e10);
        ArrayList<Pair> arrayList = e10.f3399a;
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            f fVar = (f) pair.component1();
            ArrayList arrayListJ = j((H) pair.component2());
            if (arrayListJ != null) {
                L5 = new ArrayList(p042bi.p.A(arrayListJ, 10));
                Iterator it = arrayListJ.iterator();
                while (it.hasNext()) {
                    L5.add(fVar.g() + '-' + ((String) it.next()));
                }
            } else {
                L5 = Bd.c.l(fVar.g());
            }
            s.D((Iterable) L5, arrayList2);
        }
        return arrayList2;
    }

    public static long k(CharSequence charSequence) {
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

    public static final void l(C6994q c6994q, p308oi.p pVar) {
        l.e(pVar, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        J.d(2, pVar);
        pVar.invoke(c6994q, 1);
    }

    public static String m(String str, String str2) {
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
    public static final int n(wk.F f10, int i10) {
        int i11;
        l.g(f10, "<this>");
        int i12 = i10 + 1;
        int length = f10.f82390e.length;
        int[] iArr = f10.f82391f;
        l.g(iArr, "<this>");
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

    public static final Class p(InterfaceC1078k interfaceC1078k) {
        if (!(interfaceC1078k instanceof InterfaceC1072e) || !j.b(interfaceC1078k)) {
            return null;
        }
        InterfaceC1072e interfaceC1072e = (InterfaceC1072e) interfaceC1078k;
        Class<?> clsK = p0.k(interfaceC1072e);
        if (clsK != null) {
            return clsK;
        }
        throw new h0("Class object for the class " + interfaceC1072e.getName() + " cannot be found (classId=" + p232kj.d.f((InterfaceC1075h) interfaceC1078k) + ')');
    }

    public static final Class q(AbstractC6333z abstractC6333z) {
        H hI;
        Class clsP = p(abstractC6333z.n0().d());
        if (clsP == null) {
            return null;
        }
        if (m0.e(abstractC6333z) && ((hI = j.i(abstractC6333z)) == null || m0.e(hI) || m.H(hI))) {
            return null;
        }
        return clsP;
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f4397a) {
            case 3:
                return Integer.valueOf((int) ((L4) I4.f53457b.get()).n0());
            default:
                return ((InterfaceC4683r5) C4690s5.f53879b.get()).d();
        }
    }

    @Override // Rf.s
    public /* synthetic */ Object o() {
        return new B("StandardIntegrity");
    }
}
