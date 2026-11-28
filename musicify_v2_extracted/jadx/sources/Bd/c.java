package Bd;

import Ei.EnumC1073f;
import Ei.I;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.f0;
import Ei.g0;
import Gj.w;
import Hi.O;
import J3.C1330c;
import K.M;
import Ni.B;
import Re.Q;
import V0.i0;
import Wi.C;
import Wi.D;
import com.apple.android.music.library3.Q0;
import com.google.android.gms.internal.measurement.C4697t5;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.InterfaceC4718w5;
import com.google.android.gms.internal.measurement.L4;
import java.io.Closeable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.G;
import p042bi.v;
import p426uj.AbstractC6327t;
import p426uj.AbstractC6333z;
import p426uj.C6332y;
import p426uj.H;
import p426uj.W;
import p426uj.Y;
import p426uj.d0;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1241a;

    public /* synthetic */ c(int i10) {
        this.f1241a = i10;
    }

    public static final M b(long j10, float f10) {
        return new M(f10, new i0(j10));
    }

    public static final long c(long j10) {
        float[] fArr = {0.0f, 0.0f, 0.0f};
        int iL = F3.m.L(j10);
        ThreadLocal<double[]> threadLocal = p272n2.a.f65668a;
        p253m2.a.b(iL, p253m2.j.f65067k, null, fArr);
        float fB = p253m2.b.b(iL);
        fArr[2] = fB;
        return F3.m.c(p253m2.a.d(fArr[0], fArr[1], p425ui.j.g(fB + (fB > 50.0f ? 5.0f : -10.0f), 0.0f, 100.0f)));
    }

    public static p064ci.b d(p064ci.b bVar) {
        bVar.s();
        bVar.f37304c = true;
        return bVar.f37303b > 0 ? bVar : p064ci.b.f37301d;
    }

    public static float e(float f10, float f11, float f12) {
        if (f10 < f11) {
            return f11;
        }
        return f10 > f12 ? f12 : f10;
    }

    public static int f(int i10, int i11, int i12) {
        if (i10 < i11) {
            return i11;
        }
        return i10 > i12 ? i12 : i10;
    }

    public static final void g(Closeable closeable, Throwable th2) {
        if (closeable != null) {
            if (th2 == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th3) {
                L0.a.g(th2, th3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    public static final String h(InterfaceC1072e classDescriptor, C typeMappingConfiguration) {
        kotlin.jvm.internal.l.g(classDescriptor, "klass");
        kotlin.jvm.internal.l.g(typeMappingConfiguration, "typeMappingConfiguration");
        typeMappingConfiguration.getClass();
        kotlin.jvm.internal.l.g(classDescriptor, "classDescriptor");
        InterfaceC1078k interfaceC1078kD = classDescriptor.d();
        kotlin.jvm.internal.l.f(interfaceC1078kD, "getContainingDeclaration(...)");
        p087dj.f name = classDescriptor.getName();
        if (name != null) {
            p087dj.f fVar = p087dj.h.f56909a;
            if (name.f56906b) {
                name = p087dj.h.f56911c;
            }
        } else {
            name = p087dj.h.f56911c;
        }
        String strG = name.g();
        if (interfaceC1078kD instanceof I) {
            p087dj.c cVarC = ((I) interfaceC1078kD).c();
            if (cVarC.f56897a.c()) {
                return strG;
            }
            return w.C(cVarC.f56897a.f56900a, '.', '/') + '/' + strG;
        }
        InterfaceC1072e interfaceC1072e = interfaceC1078kD instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1078kD : null;
        if (interfaceC1072e == null) {
            throw new IllegalArgumentException("Unexpected container: " + interfaceC1078kD + " for " + classDescriptor);
        }
        return h(interfaceC1072e, typeMappingConfiguration) + '$' + strG;
    }

    public static p064ci.b i() {
        return new p064ci.b(10);
    }

    public static b j(Object obj) {
        return new b(Array.getLength(obj), obj.getClass(), obj);
    }

    public static String k(String str, Object... objArr) {
        int iIndexOf;
        String string;
        String strValueOf = String.valueOf(str);
        int i10 = 0;
        for (int i11 = 0; i11 < objArr.length; i11++) {
            Object obj = objArr[i11];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e10) {
                    String name = obj.getClass().getName();
                    String hexString = Integer.toHexString(System.identityHashCode(obj));
                    StringBuilder sb2 = new StringBuilder(A.c.c(name.length() + 1, hexString));
                    sb2.append(name);
                    sb2.append('@');
                    sb2.append(hexString);
                    String string2 = sb2.toString();
                    Logger logger = Logger.getLogger("com.google.common.base.Strings");
                    Level level = Level.WARNING;
                    String strValueOf2 = String.valueOf(string2);
                    logger.log(level, strValueOf2.length() != 0 ? "Exception during lenientFormat for ".concat(strValueOf2) : new String("Exception during lenientFormat for "), (Throwable) e10);
                    String name2 = e10.getClass().getName();
                    StringBuilder sb3 = new StringBuilder(name2.length() + A.c.c(9, string2));
                    sb3.append("<");
                    sb3.append(string2);
                    sb3.append(" threw ");
                    sb3.append(name2);
                    sb3.append(">");
                    string = sb3.toString();
                }
            }
            objArr[i11] = string;
        }
        StringBuilder sb4 = new StringBuilder((objArr.length * 16) + strValueOf.length());
        int i12 = 0;
        while (i10 < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i12)) != -1) {
            sb4.append((CharSequence) strValueOf, i12, iIndexOf);
            sb4.append(objArr[i10]);
            i12 = iIndexOf + 2;
            i10++;
        }
        sb4.append((CharSequence) strValueOf, i12, strValueOf.length());
        if (i10 < objArr.length) {
            sb4.append(" [");
            sb4.append(objArr[i10]);
            for (int i13 = i10 + 1; i13 < objArr.length; i13++) {
                sb4.append(", ");
                sb4.append(objArr[i13]);
            }
            sb4.append(']');
        }
        return sb4.toString();
    }

    public static List l(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        kotlin.jvm.internal.l.f(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    /* JADX WARN: Code duplicated, block: B:150:0x0372  */
    /* JADX WARN: Code duplicated, block: B:152:0x0385  */
    /* JADX WARN: Code duplicated, block: B:42:0x0136  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f7 A[EDGE_INSN: B:80:0x01f7->B:83:0x0220 BREAK  A[LOOP:1: B:75:0x01e2->B:182:?]] */
    public static final Object m(AbstractC6333z kotlinType, D d10, p308oi.q writeGenericType) {
        InterfaceC1072e interfaceC1072e;
        Wi.q.b bVar;
        AbstractC6333z abstractC6333z;
        D d11;
        Object objM;
        int i10;
        p249lj.c cVar;
        Wi.q.c possiblyPrimitiveType;
        boolean z10;
        p249lj.c cVar2;
        AbstractC6327t abstractC6327tG;
        C c10 = C.f25069a;
        kotlin.jvm.internal.l.g(kotlinType, "kotlinType");
        kotlin.jvm.internal.l.g(writeGenericType, "writeGenericType");
        Object bVar2 = null;
        if (Bi.i.i(kotlinType)) {
            O o10 = Bi.t.f1547a;
            Bi.i.i(kotlinType);
            Bi.m mVarM = D1.c.m(kotlinType);
            Fi.g annotations = kotlinType.getAnnotations();
            AbstractC6333z abstractC6333zF = Bi.i.f(kotlinType);
            List<AbstractC6333z> listD = Bi.i.d(kotlinType);
            List<d0> listG = Bi.i.g(kotlinType);
            ArrayList arrayList = new ArrayList(p042bi.p.A(listG, 10));
            Iterator<T> it = listG.iterator();
            while (it.hasNext()) {
                arrayList.add(((d0) it.next()).getType());
            }
            W.f77019b.getClass();
            W w = W.f77020c;
            Y yI = Bi.t.f1547a.i();
            Bi.i.h(kotlinType);
            AbstractC6333z type = ((d0) v.l0(kotlinType.y())).getType();
            kotlin.jvm.internal.l.f(type, "getType(...)");
            ArrayList arrayListV0 = v.v0(p426uj.C.c(w, yI, l(D1.c.d(type)), false, null), arrayList);
            H hP = D1.c.m(kotlinType).p();
            kotlin.jvm.internal.l.f(hP, "getNullableAnyType(...)");
            return m(Bi.i.b(mVarM, annotations, abstractC6333zF, listD, arrayListV0, hP, false).L0(kotlinType.I0()), d10, writeGenericType);
        }
        H h3 = vj.b.a.h(kotlinType);
        if (h3 == null && ((abstractC6327tG = vj.b.a.g(kotlinType)) == null || (h3 = vj.b.a.M(abstractC6327tG)) == null)) {
            h3 = vj.b.a.h(kotlinType);
            kotlin.jvm.internal.l.d(h3);
        }
        Y receiver = vj.b.a.U(h3);
        if (vj.b.a.x(receiver)) {
            kotlin.jvm.internal.l.g(receiver, "$receiver");
            if (!(receiver instanceof Y)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(receiver);
                sb2.append(", ");
                throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb2).toString());
            }
            InterfaceC1075h interfaceC1075hD = receiver.d();
            kotlin.jvm.internal.l.e(interfaceC1075hD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Bi.p pVarU = Bi.m.u((InterfaceC1072e) interfaceC1075hD);
            if (pVarU != null) {
                switch (Wi.r.a.f25147a[pVarU.ordinal()]) {
                    case 1:
                        possiblyPrimitiveType = Wi.q.f25136a;
                        break;
                    case 2:
                        possiblyPrimitiveType = Wi.q.f25137b;
                        break;
                    case 3:
                        possiblyPrimitiveType = Wi.q.f25138c;
                        break;
                    case 4:
                        possiblyPrimitiveType = Wi.q.f25139d;
                        break;
                    case 5:
                        possiblyPrimitiveType = Wi.q.f25140e;
                        break;
                    case 6:
                        possiblyPrimitiveType = Wi.q.f25141f;
                        break;
                    case 7:
                        possiblyPrimitiveType = Wi.q.f25142g;
                        break;
                    case 8:
                        possiblyPrimitiveType = Wi.q.f25143h;
                        break;
                    default:
                        throw new p020ai.n();
                }
                if (vj.b.a.G(kotlinType)) {
                    z10 = true;
                } else {
                    p087dj.c ENHANCED_NULLABILITY_ANNOTATION = B.f13467p;
                    kotlin.jvm.internal.l.f(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
                    if (vj.b.a.t(kotlinType, ENHANCED_NULLABILITY_ANNOTATION)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                kotlin.jvm.internal.l.g(possiblyPrimitiveType, "possiblyPrimitiveType");
                if (!z10 || (cVar2 = possiblyPrimitiveType.f25146i) == null) {
                    bVar2 = possiblyPrimitiveType;
                } else {
                    String strD = p249lj.b.b(cVar2.q()).d();
                    kotlin.jvm.internal.l.f(strD, "getInternalName(...)");
                    bVar2 = new Wi.q.b(strD);
                }
            } else {
                kotlin.jvm.internal.l.g(receiver, "$receiver");
                if (!(receiver instanceof Y)) {
                    StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb3.append(receiver);
                    sb3.append(", ");
                    throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb3).toString());
                }
                InterfaceC1075h interfaceC1075hD2 = receiver.d();
                kotlin.jvm.internal.l.e(interfaceC1075hD2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                Bi.p pVarS = Bi.m.s((InterfaceC1072e) interfaceC1075hD2);
                if (pVarS != null) {
                    bVar2 = Wi.r.a("[" + p249lj.c.e(pVarS).n());
                } else {
                    kotlin.jvm.internal.l.g(receiver, "$receiver");
                    if (!(receiver instanceof Y)) {
                        StringBuilder sb4 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb4.append(receiver);
                        sb4.append(", ");
                        throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb4).toString());
                    }
                    InterfaceC1075h interfaceC1075hD3 = receiver.d();
                    if (interfaceC1075hD3 != null && Bi.m.K(interfaceC1075hD3)) {
                        kotlin.jvm.internal.l.g(receiver, "$receiver");
                        if (!(receiver instanceof Y)) {
                            StringBuilder sb5 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                            sb5.append(receiver);
                            sb5.append(", ");
                            throw new IllegalArgumentException(C1330c.c(G.f62970a, receiver.getClass(), sb5).toString());
                        }
                        InterfaceC1075h interfaceC1075hD4 = receiver.d();
                        kotlin.jvm.internal.l.e(interfaceC1075hD4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        p087dj.d dVarH = p232kj.d.h((InterfaceC1072e) interfaceC1075hD4);
                        String str = Di.c.f2901a;
                        p087dj.b bVarF = Di.c.f(dVarH);
                        if (bVarF != null) {
                            if (!d10.f25077g) {
                                List<Di.c.a> list = Di.c.f2913n;
                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                    Iterator<T> it2 = list.iterator();
                                    do {
                                        if (!it2.hasNext()) {
                                            bVar2 = new Wi.q.b(p249lj.b.e(bVarF));
                                            break;
                                        }
                                    } while (!((Di.c.a) it2.next()).f2914a.equals(bVarF));
                                } else {
                                    bVar2 = new Wi.q.b(p249lj.b.e(bVarF));
                                    break;
                                }
                            } else {
                                bVar2 = new Wi.q.b(p249lj.b.e(bVarF));
                                break;
                            }
                        }
                    }
                }
            }
        }
        if (bVar2 != null) {
            if (d10.f25071a && (bVar2 instanceof Wi.q.c) && (cVar = ((Wi.q.c) bVar2).f25146i) != null) {
                String strD2 = p249lj.b.b(cVar.q()).d();
                kotlin.jvm.internal.l.f(strD2, "getInternalName(...)");
                bVar2 = new Wi.q.b(strD2);
            }
            writeGenericType.invoke(kotlinType, bVar2, d10);
            return bVar2;
        }
        Y yN0 = kotlinType.n0();
        if (yN0 instanceof C6332y) {
            C6332y c6332y = (C6332y) yN0;
            AbstractC6333z abstractC6333z2 = c6332y.f77085a;
            if (abstractC6333z2 != null) {
                return m(D1.c.v(abstractC6333z2), d10, writeGenericType);
            }
            LinkedHashSet<AbstractC6333z> types = c6332y.f77086b;
            kotlin.jvm.internal.l.g(types, "types");
            throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + v.j0(types, null, null, null, null, 63));
        }
        InterfaceC1075h interfaceC1075hD5 = yN0.d();
        if (interfaceC1075hD5 == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + kotlinType);
        }
        if (wj.l.f(interfaceC1075hD5)) {
            return new Wi.q.b("error/NonExistentClass");
        }
        boolean z11 = interfaceC1075hD5 instanceof InterfaceC1072e;
        boolean z12 = d10.f25073c;
        if (z11 && Bi.m.z(kotlinType)) {
            if (kotlinType.y().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            d0 d0Var = kotlinType.y().get(0);
            AbstractC6333z type2 = d0Var.getType();
            kotlin.jvm.internal.l.f(type2, "getType(...)");
            if (d0Var.c() == p0.IN_VARIANCE) {
                objM = new Wi.q.b("java/lang/Object");
            } else {
                p0 p0VarC = d0Var.c();
                kotlin.jvm.internal.l.f(p0VarC, "getProjectionKind(...)");
                if (z12 || ((i10 = D.a.f25081a[p0VarC.ordinal()]) == 1 ? (d11 = d10.f25078h) == null : !(i10 == 2 ? (d11 = d10.f25079i) != null : (d11 = d10.f25076f) != null))) {
                    d11 = d10;
                }
                objM = m(type2, d11, writeGenericType);
            }
            return Wi.r.a("[" + Wi.r.b((Wi.q) objM));
        }
        if (!z11) {
            if (interfaceC1075hD5 instanceof g0) {
                AbstractC6333z abstractC6333zN = D1.c.n((g0) interfaceC1075hD5);
                if (kotlinType.I0()) {
                    abstractC6333zN = D1.c.t(abstractC6333zN);
                }
                return m(abstractC6333zN, d10, Dj.c.f2977a);
            }
            if ((interfaceC1075hD5 instanceof f0) && d10.f25080j) {
                return m(((f0) interfaceC1075hD5).H(), d10, writeGenericType);
            }
            throw new UnsupportedOperationException("Unknown type " + kotlinType);
        }
        if (p151gj.j.b(interfaceC1075hD5) && !d10.f25072b && (abstractC6333z = (AbstractC6333z) Q0.l(kotlinType, new HashSet())) != null) {
            return m(abstractC6333z, new D(d10.f25071a, true, d10.f25073c, d10.f25074d, d10.f25075e, d10.f25076f, d10.f25077g, d10.f25078h, d10.f25079i, 512), writeGenericType);
        }
        if (z12) {
            p087dj.f fVar = Bi.m.f1460e;
            if (Bi.m.b((InterfaceC1072e) interfaceC1075hD5, Bi.s.a.f1509Q)) {
                bVar = new Wi.q.b("java/lang/Class");
            } else {
                interfaceC1072e = (InterfaceC1072e) interfaceC1075hD5;
                kotlin.jvm.internal.l.f(interfaceC1072e.a(), "getOriginal(...)");
                if (interfaceC1072e.getKind() == EnumC1073f.ENUM_ENTRY) {
                    InterfaceC1078k interfaceC1078kD = interfaceC1072e.d();
                    kotlin.jvm.internal.l.e(interfaceC1078kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    interfaceC1072e = (InterfaceC1072e) interfaceC1078kD;
                }
                InterfaceC1072e interfaceC1072eA = interfaceC1072e.a();
                kotlin.jvm.internal.l.f(interfaceC1072eA, "getOriginal(...)");
                String internalName = h(interfaceC1072eA, c10);
                kotlin.jvm.internal.l.g(internalName, "internalName");
                bVar = new Wi.q.b(internalName);
            }
        } else {
            interfaceC1072e = (InterfaceC1072e) interfaceC1075hD5;
            kotlin.jvm.internal.l.f(interfaceC1072e.a(), "getOriginal(...)");
            if (interfaceC1072e.getKind() == EnumC1073f.ENUM_ENTRY) {
                InterfaceC1078k interfaceC1078kD2 = interfaceC1072e.d();
                kotlin.jvm.internal.l.e(interfaceC1078kD2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                interfaceC1072e = (InterfaceC1072e) interfaceC1078kD2;
            }
            InterfaceC1072e interfaceC1072eA2 = interfaceC1072e.a();
            kotlin.jvm.internal.l.f(interfaceC1072eA2, "getOriginal(...)");
            String internalName2 = h(interfaceC1072eA2, c10);
            kotlin.jvm.internal.l.g(internalName2, "internalName");
            bVar = new Wi.q.b(internalName2);
        }
        writeGenericType.invoke(kotlinType, bVar, d10);
        return bVar;
    }

    public static int n(int i10) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i10) * (-862048943)), 15)) * 461845907);
    }

    public static int o(Object obj) {
        return n(obj == null ? 0 : obj.hashCode());
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f1241a) {
            case 3:
                return Boolean.valueOf(((InterfaceC4718w5) C4697t5.f53887b.get()).e());
            default:
                return Long.valueOf(((L4) I4.f53457b.get()).Z());
        }
    }
}
