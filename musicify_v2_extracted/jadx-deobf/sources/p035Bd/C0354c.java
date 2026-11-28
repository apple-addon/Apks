package p035Bd;

import ai.C8537n;
import bi.C10077p;
import bi.C10083v;
import ci.C10359b;
import com.apple.android.music.library3.C12947Q0;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17256t5;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17277w5;
import dj.C18163b;
import dj.C18164c;
import dj.C18165d;
import dj.C18167f;
import dj.C18169h;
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
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p040Bi.AbstractC0422m;
import p040Bi.C0418i;
import p040Bi.C0428s;
import p040Bi.C0429t;
import p040Bi.EnumC0425p;
import p067D1.C0748c;
import p084Di.C0880c;
import p085Dj.C0906c;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1141f0;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p112F3.C1255m;
import p127Fi.InterfaceC1441g;
import p149Gj.C1732w;
import p168Hi.C1991O;
import p195J3.C2491c;
import p212K.C2965M;
import p234L0.C3408a;
import p291Ni.C4003B;
import p371Re.InterfaceC5193Q;
import p438V0.C6997i0;
import p476Wi.AbstractC7503q;
import p476Wi.C7485C;
import p476Wi.C7486D;
import p476Wi.C7504r;
import p659gj.C18791j;
import p738kj.C19955d;
import p754lj.C20408b;
import p754lj.EnumC20409c;
import p758m2.C20559a;
import p758m2.C20560b;
import p758m2.C20568j;
import p771n2.C20727a;
import p803oi.InterfaceC21238q;
import p902ui.C23539j;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23601t;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p903uj.C23561W;
import p903uj.C23606y;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23563Y;
import p903uj.InterfaceC23572d0;
import p918vj.InterfaceC23838b;
import p938wj.C24724l;

/* JADX INFO: renamed from: Bd.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C0354c implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1223a;

    public /* synthetic */ C0354c(int i10) {
        this.f1223a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final C2965M m558b(long j10, float f10) {
        return new C2965M(f10, new C6997i0(j10));
    }

    /* JADX INFO: renamed from: c */
    public static final long m559c(long j10) {
        float[] fArr = {0.0f, 0.0f, 0.0f};
        int iM2187L = C1255m.m2187L(j10);
        ThreadLocal<double[]> threadLocal = C20727a.f67324a;
        C20559a.m27097b(iM2187L, C20568j.f66718k, null, fArr);
        float fM27102b = C20560b.m27102b(iM2187L);
        fArr[2] = fM27102b;
        return C1255m.m2189c(C20559a.m27099d(fArr[0], fArr[1], C23539j.m29859g(fM27102b + (fM27102b > 50.0f ? 5.0f : -10.0f), 0.0f, 100.0f)));
    }

    /* JADX INFO: renamed from: d */
    public static C10359b m560d(C10359b c10359b) {
        c10359b.m14828s();
        c10359b.f37886c = true;
        return c10359b.f37885b > 0 ? c10359b : C10359b.f37883d;
    }

    /* JADX INFO: renamed from: e */
    public static float m561e(float f10, float f11, float f12) {
        if (f10 < f11) {
            return f11;
        }
        return f10 > f12 ? f12 : f10;
    }

    /* JADX INFO: renamed from: f */
    public static int m562f(int i10, int i11, int i12) {
        if (i10 < i11) {
            return i11;
        }
        return i10 > i12 ? i12 : i10;
    }

    /* JADX INFO: renamed from: g */
    public static final void m563g(Closeable closeable, Throwable th2) {
        if (closeable != null) {
            if (th2 == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th3) {
                C3408a.m5302g(th2, th3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    /* JADX INFO: renamed from: h */
    public static final String m564h(InterfaceC1138e classDescriptor, C7485C typeMappingConfiguration) {
        C19981l.m26525g(classDescriptor, "klass");
        C19981l.m26525g(typeMappingConfiguration, "typeMappingConfiguration");
        typeMappingConfiguration.getClass();
        C19981l.m26525g(classDescriptor, "classDescriptor");
        InterfaceC1150k interfaceC1150kMo1223d = classDescriptor.mo1223d();
        C19981l.m26524f(interfaceC1150kMo1223d, "getContainingDeclaration(...)");
        C18167f name = classDescriptor.getName();
        if (name != null) {
            C18167f c18167f = C18169h.f58418a;
            if (name.f58415b) {
                name = C18169h.f58420c;
            }
        } else {
            name = C18169h.f58420c;
        }
        String strM24186g = name.m24186g();
        if (interfaceC1150kMo1223d instanceof InterfaceC1113I) {
            C18164c c18164cMo1823c = ((InterfaceC1113I) interfaceC1150kMo1223d).mo1823c();
            if (c18164cMo1823c.f58406a.m24175c()) {
                return strM24186g;
            }
            return C1732w.m2971C(c18164cMo1823c.f58406a.f58409a, '.', '/') + '/' + strM24186g;
        }
        InterfaceC1138e interfaceC1138e = interfaceC1150kMo1223d instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1150kMo1223d : null;
        if (interfaceC1138e == null) {
            throw new IllegalArgumentException("Unexpected container: " + interfaceC1150kMo1223d + " for " + classDescriptor);
        }
        return m564h(interfaceC1138e, typeMappingConfiguration) + '$' + strM24186g;
    }

    /* JADX INFO: renamed from: i */
    public static C10359b m565i() {
        return new C10359b(10);
    }

    /* JADX INFO: renamed from: j */
    public static C0353b m566j(Object obj) {
        return new C0353b(Array.getLength(obj), obj.getClass(), obj);
    }

    /* JADX INFO: renamed from: k */
    public static String m567k(String str, Object... objArr) {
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
                    StringBuilder sb2 = new StringBuilder(C0002c.m9c(name.length() + 1, hexString));
                    sb2.append(name);
                    sb2.append('@');
                    sb2.append(hexString);
                    String string2 = sb2.toString();
                    Logger logger = Logger.getLogger("com.google.common.base.Strings");
                    Level level = Level.WARNING;
                    String strValueOf2 = String.valueOf(string2);
                    logger.log(level, strValueOf2.length() != 0 ? "Exception during lenientFormat for ".concat(strValueOf2) : new String("Exception during lenientFormat for "), (Throwable) e10);
                    String name2 = e10.getClass().getName();
                    StringBuilder sb3 = new StringBuilder(name2.length() + C0002c.m9c(9, string2));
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

    /* JADX INFO: renamed from: l */
    public static List m568l(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        C19981l.m26524f(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    /* JADX WARN: Code duplicated, block: B:150:0x0372  */
    /* JADX WARN: Code duplicated, block: B:152:0x0385  */
    /* JADX WARN: Code duplicated, block: B:42:0x0136  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f7 A[EDGE_INSN: B:80:0x01f7->B:83:0x0220 BREAK  A[LOOP:1: B:75:0x01e2->B:182:?]] */
    /* JADX INFO: renamed from: m */
    public static final Object m569m(AbstractC23607z kotlinType, C7486D c7486d, InterfaceC21238q writeGenericType) {
        InterfaceC1138e interfaceC1138e;
        AbstractC7503q.b bVar;
        AbstractC23607z abstractC23607z;
        C7486D c7486d2;
        Object objM569m;
        int i10;
        EnumC20409c enumC20409c;
        AbstractC7503q.c possiblyPrimitiveType;
        boolean z10;
        EnumC20409c enumC20409c2;
        AbstractC23601t abstractC23601tM30216g;
        C7485C c7485c = C7485C.f25406a;
        C19981l.m26525g(kotlinType, "kotlinType");
        C19981l.m26525g(writeGenericType, "writeGenericType");
        Object bVar2 = null;
        if (C0418i.m753i(kotlinType)) {
            C1991O c1991o = C0429t.f1538a;
            C0418i.m753i(kotlinType);
            AbstractC0422m abstractC0422mM1372m = C0748c.m1372m(kotlinType);
            InterfaceC1441g annotations = kotlinType.getAnnotations();
            AbstractC23607z abstractC23607zM750f = C0418i.m750f(kotlinType);
            List<AbstractC23607z> listM748d = C0418i.m748d(kotlinType);
            List<InterfaceC23572d0> listM751g = C0418i.m751g(kotlinType);
            ArrayList arrayList = new ArrayList(C10077p.m14397A(listM751g, 10));
            Iterator<T> it = listM751g.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC23572d0) it.next()).getType());
            }
            C23561W.f78775b.getClass();
            C23561W c23561w = C23561W.f78776c;
            InterfaceC23563Y interfaceC23563YMo1227i = C0429t.f1538a.mo1227i();
            C0418i.m752h(kotlinType);
            AbstractC23607z type = ((InterfaceC23572d0) C10083v.m14456l0(kotlinType.mo25158y())).getType();
            C19981l.m26524f(type, "getType(...)");
            ArrayList arrayListM14466v0 = C10083v.m14466v0(C23542C.m29870c(c23561w, interfaceC23563YMo1227i, m568l(C0748c.m1363d(type)), false, null), arrayList);
            AbstractC23547H abstractC23547HM784p = C0748c.m1372m(kotlinType).m784p();
            C19981l.m26524f(abstractC23547HM784p, "getNullableAnyType(...)");
            return m569m(C0418i.m746b(abstractC0422mM1372m, annotations, abstractC23607zM750f, listM748d, arrayListM14466v0, abstractC23547HM784p, false).mo8493L0(kotlinType.mo9719I0()), c7486d, writeGenericType);
        }
        AbstractC23547H abstractC23547HM30217h = InterfaceC23838b.a.m30217h(kotlinType);
        if (abstractC23547HM30217h == null && ((abstractC23601tM30216g = InterfaceC23838b.a.m30216g(kotlinType)) == null || (abstractC23547HM30217h = InterfaceC23838b.a.m30197M(abstractC23601tM30216g)) == null)) {
            abstractC23547HM30217h = InterfaceC23838b.a.m30217h(kotlinType);
            C19981l.m26522d(abstractC23547HM30217h);
        }
        InterfaceC23563Y receiver = InterfaceC23838b.a.m30205U(abstractC23547HM30217h);
        if (InterfaceC23838b.a.m30233x(receiver)) {
            C19981l.m26525g(receiver, "$receiver");
            if (!(receiver instanceof InterfaceC23563Y)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(receiver);
                sb2.append(", ");
                throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb2).toString());
            }
            InterfaceC1144h interfaceC1144hMo1235d = receiver.mo1235d();
            C19981l.m26523e(interfaceC1144hMo1235d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            EnumC0425p enumC0425pM768u = AbstractC0422m.m768u((InterfaceC1138e) interfaceC1144hMo1235d);
            if (enumC0425pM768u != null) {
                switch (C7504r.a.f25484a[enumC0425pM768u.ordinal()]) {
                    case 1:
                        possiblyPrimitiveType = AbstractC7503q.f25473a;
                        break;
                    case 2:
                        possiblyPrimitiveType = AbstractC7503q.f25474b;
                        break;
                    case 3:
                        possiblyPrimitiveType = AbstractC7503q.f25475c;
                        break;
                    case 4:
                        possiblyPrimitiveType = AbstractC7503q.f25476d;
                        break;
                    case 5:
                        possiblyPrimitiveType = AbstractC7503q.f25477e;
                        break;
                    case 6:
                        possiblyPrimitiveType = AbstractC7503q.f25478f;
                        break;
                    case 7:
                        possiblyPrimitiveType = AbstractC7503q.f25479g;
                        break;
                    case 8:
                        possiblyPrimitiveType = AbstractC7503q.f25480h;
                        break;
                    default:
                        throw new C8537n();
                }
                if (InterfaceC23838b.a.m30191G(kotlinType)) {
                    z10 = true;
                } else {
                    C18164c ENHANCED_NULLABILITY_ANNOTATION = C4003B.f13638p;
                    C19981l.m26524f(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
                    if (InterfaceC23838b.a.m30229t(kotlinType, ENHANCED_NULLABILITY_ANNOTATION)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                C19981l.m26525g(possiblyPrimitiveType, "possiblyPrimitiveType");
                if (!z10 || (enumC20409c2 = possiblyPrimitiveType.f25483i) == null) {
                    bVar2 = possiblyPrimitiveType;
                } else {
                    String strM26900d = C20408b.m26897b(enumC20409c2.m26907q()).m26900d();
                    C19981l.m26524f(strM26900d, "getInternalName(...)");
                    bVar2 = new AbstractC7503q.b(strM26900d);
                }
            } else {
                C19981l.m26525g(receiver, "$receiver");
                if (!(receiver instanceof InterfaceC23563Y)) {
                    StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb3.append(receiver);
                    sb3.append(", ");
                    throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb3).toString());
                }
                InterfaceC1144h interfaceC1144hMo1235d2 = receiver.mo1235d();
                C19981l.m26523e(interfaceC1144hMo1235d2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                EnumC0425p enumC0425pM767s = AbstractC0422m.m767s((InterfaceC1138e) interfaceC1144hMo1235d2);
                if (enumC0425pM767s != null) {
                    bVar2 = C7504r.m9955a("[" + EnumC20409c.m26902e(enumC0425pM767s).m26904n());
                } else {
                    C19981l.m26525g(receiver, "$receiver");
                    if (!(receiver instanceof InterfaceC23563Y)) {
                        StringBuilder sb4 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb4.append(receiver);
                        sb4.append(", ");
                        throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb4).toString());
                    }
                    InterfaceC1144h interfaceC1144hMo1235d3 = receiver.mo1235d();
                    if (interfaceC1144hMo1235d3 != null && AbstractC0422m.m764K(interfaceC1144hMo1235d3)) {
                        C19981l.m26525g(receiver, "$receiver");
                        if (!(receiver instanceof InterfaceC23563Y)) {
                            StringBuilder sb5 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                            sb5.append(receiver);
                            sb5.append(", ");
                            throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, receiver.getClass(), sb5).toString());
                        }
                        InterfaceC1144h interfaceC1144hMo1235d4 = receiver.mo1235d();
                        C19981l.m26523e(interfaceC1144hMo1235d4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        C18165d c18165dM26454h = C19955d.m26454h((InterfaceC1138e) interfaceC1144hMo1235d4);
                        String str = C0880c.f2903a;
                        C18163b c18163bM1541f = C0880c.m1541f(c18165dM26454h);
                        if (c18163bM1541f != null) {
                            if (!c7486d.f25414g) {
                                List<C0880c.a> list = C0880c.f2916n;
                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                    Iterator<T> it2 = list.iterator();
                                    do {
                                        if (!it2.hasNext()) {
                                            bVar2 = new AbstractC7503q.b(C20408b.m26899e(c18163bM1541f));
                                            break;
                                        }
                                    } while (!((C0880c.a) it2.next()).f2917a.equals(c18163bM1541f));
                                } else {
                                    bVar2 = new AbstractC7503q.b(C20408b.m26899e(c18163bM1541f));
                                    break;
                                }
                            } else {
                                bVar2 = new AbstractC7503q.b(C20408b.m26899e(c18163bM1541f));
                                break;
                            }
                        }
                    }
                }
            }
        }
        if (bVar2 != null) {
            if (c7486d.f25408a && (bVar2 instanceof AbstractC7503q.c) && (enumC20409c = ((AbstractC7503q.c) bVar2).f25483i) != null) {
                String strM26900d2 = C20408b.m26897b(enumC20409c.m26907q()).m26900d();
                C19981l.m26524f(strM26900d2, "getInternalName(...)");
                bVar2 = new AbstractC7503q.b(strM26900d2);
            }
            writeGenericType.invoke(kotlinType, bVar2, c7486d);
            return bVar2;
        }
        InterfaceC23563Y interfaceC23563YMo25157n0 = kotlinType.mo25157n0();
        if (interfaceC23563YMo25157n0 instanceof C23606y) {
            C23606y c23606y = (C23606y) interfaceC23563YMo25157n0;
            AbstractC23607z abstractC23607z2 = c23606y.f78841a;
            if (abstractC23607z2 != null) {
                return m569m(C0748c.m1381v(abstractC23607z2), c7486d, writeGenericType);
            }
            LinkedHashSet<AbstractC23607z> types = c23606y.f78842b;
            C19981l.m26525g(types, "types");
            throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + C10083v.m14454j0(types, null, null, null, null, 63));
        }
        InterfaceC1144h interfaceC1144hMo1235d5 = interfaceC23563YMo25157n0.mo1235d();
        if (interfaceC1144hMo1235d5 == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + kotlinType);
        }
        if (C24724l.m30719f(interfaceC1144hMo1235d5)) {
            return new AbstractC7503q.b("error/NonExistentClass");
        }
        boolean z11 = interfaceC1144hMo1235d5 instanceof InterfaceC1138e;
        boolean z12 = c7486d.f25410c;
        if (z11 && AbstractC0422m.m770z(kotlinType)) {
            if (kotlinType.mo25158y().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            InterfaceC23572d0 interfaceC23572d0 = kotlinType.mo25158y().get(0);
            AbstractC23607z type2 = interfaceC23572d0.getType();
            C19981l.m26524f(type2, "getType(...)");
            if (interfaceC23572d0.mo29883c() == EnumC23596p0.IN_VARIANCE) {
                objM569m = new AbstractC7503q.b("java/lang/Object");
            } else {
                EnumC23596p0 enumC23596p0Mo29883c = interfaceC23572d0.mo29883c();
                C19981l.m26524f(enumC23596p0Mo29883c, "getProjectionKind(...)");
                if (z12 || ((i10 = C7486D.a.f25418a[enumC23596p0Mo29883c.ordinal()]) == 1 ? (c7486d2 = c7486d.f25415h) == null : !(i10 == 2 ? (c7486d2 = c7486d.f25416i) != null : (c7486d2 = c7486d.f25413f) != null))) {
                    c7486d2 = c7486d;
                }
                objM569m = m569m(type2, c7486d2, writeGenericType);
            }
            return C7504r.m9955a("[" + C7504r.m9956b((AbstractC7503q) objM569m));
        }
        if (!z11) {
            if (interfaceC1144hMo1235d5 instanceof InterfaceC1143g0) {
                AbstractC23607z abstractC23607zM1373n = C0748c.m1373n((InterfaceC1143g0) interfaceC1144hMo1235d5);
                if (kotlinType.mo9719I0()) {
                    abstractC23607zM1373n = C0748c.m1379t(abstractC23607zM1373n);
                }
                return m569m(abstractC23607zM1373n, c7486d, C0906c.f2980a);
            }
            if ((interfaceC1144hMo1235d5 instanceof InterfaceC1141f0) && c7486d.f25417j) {
                return m569m(((InterfaceC1141f0) interfaceC1144hMo1235d5).mo1874H(), c7486d, writeGenericType);
            }
            throw new UnsupportedOperationException("Unknown type " + kotlinType);
        }
        if (C18791j.m24946b(interfaceC1144hMo1235d5) && !c7486d.f25409b && (abstractC23607z = (AbstractC23607z) C12947Q0.m16682l(kotlinType, new HashSet())) != null) {
            return m569m(abstractC23607z, new C7486D(c7486d.f25408a, true, c7486d.f25410c, c7486d.f25411d, c7486d.f25412e, c7486d.f25413f, c7486d.f25414g, c7486d.f25415h, c7486d.f25416i, 512), writeGenericType);
        }
        if (z12) {
            C18167f c18167f = AbstractC0422m.f1448e;
            if (AbstractC0422m.m766b((InterfaceC1138e) interfaceC1144hMo1235d5, C0428s.a.f1498Q)) {
                bVar = new AbstractC7503q.b("java/lang/Class");
            } else {
                interfaceC1138e = (InterfaceC1138e) interfaceC1144hMo1235d5;
                C19981l.m26524f(interfaceC1138e.mo1846a(), "getOriginal(...)");
                if (interfaceC1138e.getKind() == EnumC1140f.ENUM_ENTRY) {
                    InterfaceC1150k interfaceC1150kMo1223d = interfaceC1138e.mo1223d();
                    C19981l.m26523e(interfaceC1150kMo1223d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    interfaceC1138e = (InterfaceC1138e) interfaceC1150kMo1223d;
                }
                InterfaceC1138e interfaceC1138eMo1846a = interfaceC1138e.mo1846a();
                C19981l.m26524f(interfaceC1138eMo1846a, "getOriginal(...)");
                String internalName = m564h(interfaceC1138eMo1846a, c7485c);
                C19981l.m26525g(internalName, "internalName");
                bVar = new AbstractC7503q.b(internalName);
            }
        } else {
            interfaceC1138e = (InterfaceC1138e) interfaceC1144hMo1235d5;
            C19981l.m26524f(interfaceC1138e.mo1846a(), "getOriginal(...)");
            if (interfaceC1138e.getKind() == EnumC1140f.ENUM_ENTRY) {
                InterfaceC1150k interfaceC1150kMo1223d2 = interfaceC1138e.mo1223d();
                C19981l.m26523e(interfaceC1150kMo1223d2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                interfaceC1138e = (InterfaceC1138e) interfaceC1150kMo1223d2;
            }
            InterfaceC1138e interfaceC1138eMo1846a2 = interfaceC1138e.mo1846a();
            C19981l.m26524f(interfaceC1138eMo1846a2, "getOriginal(...)");
            String internalName2 = m564h(interfaceC1138eMo1846a2, c7485c);
            C19981l.m26525g(internalName2, "internalName");
            bVar = new AbstractC7503q.b(internalName2);
        }
        writeGenericType.invoke(kotlinType, bVar, c7486d);
        return bVar;
    }

    /* JADX INFO: renamed from: n */
    public static int m570n(int i10) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i10) * (-862048943)), 15)) * 461845907);
    }

    /* JADX INFO: renamed from: o */
    public static int m571o(Object obj) {
        return m570n(obj == null ? 0 : obj.hashCode());
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f1223a) {
            case 3:
                return Boolean.valueOf(((InterfaceC17277w5) C17256t5.f55332b.get()).mo21736e());
            default:
                return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20912Z());
        }
    }
}
