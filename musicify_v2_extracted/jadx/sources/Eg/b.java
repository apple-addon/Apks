package Eg;

import C3.C0984b;
import Gj.p;
import Gj.w;
import H.e1;
import I.C1250l0;
import I.C1251m;
import I.InterfaceC1274y;
import I.x1;
import Nj.C1726u;
import Nj.H;
import Nj.Y;
import O.v1;
import O1.n;
import P.i;
import Re.Q;
import Uj.C2505d;
import X.C2677d;
import X.O;
import X.r;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import fk.C4956a0;
import fk.C4981y;
import fk.V;
import fk.h0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p042bi.x;
import p044bk.e;
import p044bk.f;
import p044bk.h;
import p312p1.C5675o0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class b implements c, Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3390a;

    public /* synthetic */ b(int i10) {
        this.f3390a = i10;
    }

    public static v1 c(C2677d c2677d, O o10, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12 = 0;
        boolean z10 = true;
        if ((i11 & 2) != 0) {
            o10 = new O(1);
        }
        InterfaceC1274y interfaceC1274yA = e1.a(interfaceC6988n);
        Object obj = x1.f6938a;
        C1250l0 c1250l0E = C1251m.e(0.0f, 400.0f, Float.valueOf(1), 1);
        Object obj2 = (O1.c) interfaceC6988n.y(C5675o0.f67966h);
        n nVar = (n) interfaceC6988n.y(C5675o0.f67971n);
        boolean zO = ((((i10 & 14) ^ 6) > 4 && interfaceC6988n.O(c2677d)) || (i10 & 6) == 4) | interfaceC6988n.O(interfaceC1274yA) | interfaceC6988n.O(c1250l0E);
        if ((((i10 & 112) ^ 48) <= 32 || !interfaceC6988n.O(o10)) && (i10 & 48) != 32) {
            z10 = false;
        }
        boolean zO2 = zO | z10 | interfaceC6988n.O(obj2) | interfaceC6988n.e(nVar.ordinal());
        Object objA = interfaceC6988n.A();
        if (zO2 || objA == InterfaceC6988n.a.f86081a) {
            P.c cVar = new P.c(c2677d, new r(c2677d, nVar, i12), o10);
            float f10 = P.n.f15243a;
            objA = new i(cVar, interfaceC1274yA, c1250l0E);
            interfaceC6988n.t(objA);
        }
        return (v1) objA;
    }

    public static final p044bk.c d(ik.c module, p445vi.d kClass) {
        l.g(module, "module");
        l.g(kClass, "kClass");
        p044bk.c cVarQ0 = module.Q0(kClass, x.f36258a);
        if (cVarQ0 != null) {
            return cVarQ0;
        }
        C4956a0.c(kClass);
        throw null;
    }

    public static N2.c e(String name, L2.b bVar, p308oi.l produceMigrations, int i10) {
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        if ((i10 & 4) != 0) {
            produceMigrations = N2.a.f12662a;
        }
        Xj.c cVar = Y.f13596a;
        C2505d c2505dA = H.a(Xj.b.f26480b.plus(p.c()));
        l.g(name, "name");
        l.g(produceMigrations, "produceMigrations");
        return new N2.c(name, bVar, produceMigrations, c2505dA);
    }

    public static final Object f(Object obj) {
        return obj instanceof C1726u ? p020ai.r.a(((C1726u) obj).f13662a) : obj;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:56:0x0121  */
    public static final p044bk.c g(p445vi.d dVar) {
        Object obj;
        p044bk.c cVarH;
        Class<?> cls;
        boolean z10;
        Object obj2;
        f fVar;
        Object obj3;
        p044bk.c cVar;
        Field field;
        f fVar2;
        p044bk.c cVarH2;
        l.g(dVar, "<this>");
        p044bk.c[] args = new p044bk.c[0];
        l.g(dVar, "<this>");
        l.g(args, "args");
        Class clsH = p287ni.a.h(dVar);
        p044bk.c[] args2 = (p044bk.c[]) Arrays.copyOf(args, args.length);
        l.g(args2, "args");
        if (clsH.isEnum() && clsH.getAnnotation(h.class) == null && clsH.getAnnotation(e.class) == null) {
            Object[] enumConstants = clsH.getEnumConstants();
            String canonicalName = clsH.getCanonicalName();
            l.f(canonicalName, "getCanonicalName(...)");
            l.e(enumConstants, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
            cVarH = new C4981y(canonicalName, (Enum[]) enumConstants);
        } else {
            p044bk.c[] cVarArr = (p044bk.c[]) Arrays.copyOf(args2, args2.length);
            try {
                Field declaredField = clsH.getDeclaredField("Companion");
                declaredField.setAccessible(true);
                obj = declaredField.get(null);
            } catch (Throwable unused) {
                obj = null;
            }
            cVarH = obj == null ? null : C0984b.h(obj, (p044bk.c[]) Arrays.copyOf(cVarArr, cVarArr.length));
            if (cVarH == null) {
                String canonicalName2 = clsH.getCanonicalName();
                int i10 = 0;
                if (canonicalName2 == null || w.E(canonicalName2, "java.", false) || w.E(canonicalName2, "kotlin.", false)) {
                    cVarH = null;
                } else {
                    Field[] declaredFields = clsH.getDeclaredFields();
                    l.f(declaredFields, "getDeclaredFields(...)");
                    int length = declaredFields.length;
                    int i11 = 0;
                    boolean z11 = false;
                    Field field2 = null;
                    while (true) {
                        if (i11 >= length) {
                            if (!z11) {
                                break;
                            }
                            break;
                        }
                        Field field3 = declaredFields[i11];
                        if (l.c(field3.getName(), "INSTANCE") && l.c(field3.getType(), clsH) && Modifier.isStatic(field3.getModifiers())) {
                            if (!z11) {
                                z11 = true;
                                field2 = field3;
                            }
                        }
                        i11++;
                        field2 = null;
                        break;
                    }
                    if (field2 == null) {
                        cVarH = null;
                    } else {
                        Object obj4 = field2.get(null);
                        Method[] methods = clsH.getMethods();
                        l.f(methods, "getMethods(...)");
                        int length2 = methods.length;
                        int i12 = 0;
                        boolean z12 = false;
                        Method method = null;
                        while (true) {
                            if (i12 >= length2) {
                                if (!z12) {
                                    break;
                                }
                                break;
                            }
                            Method method2 = methods[i12];
                            if (l.c(method2.getName(), "serializer")) {
                                Class<?>[] parameterTypes = method2.getParameterTypes();
                                l.f(parameterTypes, "getParameterTypes(...)");
                                if (parameterTypes.length == 0 && l.c(method2.getReturnType(), p044bk.c.class)) {
                                    if (!z12) {
                                        method = method2;
                                        z12 = true;
                                    }
                                }
                            }
                            i12++;
                            method = null;
                            break;
                        }
                        if (method == null) {
                            cVarH = null;
                        } else {
                            Object objInvoke = method.invoke(obj4, new Object[0]);
                            if (objInvoke instanceof p044bk.c) {
                                cVarH = (p044bk.c) objInvoke;
                            } else {
                                cVarH = null;
                            }
                        }
                    }
                }
                if (cVarH == null) {
                    p044bk.c[] cVarArr2 = (p044bk.c[]) Arrays.copyOf(args2, args2.length);
                    Class<?>[] declaredClasses = clsH.getDeclaredClasses();
                    l.f(declaredClasses, "getDeclaredClasses(...)");
                    int length3 = declaredClasses.length;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= length3) {
                            cls = null;
                            break;
                        }
                        cls = declaredClasses[i13];
                        if (cls.getAnnotation(V.class) != null) {
                            break;
                        }
                        i13++;
                    }
                    if (cls == null) {
                        z10 = true;
                        obj2 = null;
                    } else {
                        try {
                            Field declaredField2 = clsH.getDeclaredField(cls.getSimpleName());
                            z10 = true;
                            try {
                                declaredField2.setAccessible(true);
                                obj2 = declaredField2.get(null);
                            } catch (Throwable unused2) {
                                obj2 = null;
                            }
                        } catch (Throwable unused3) {
                            z10 = true;
                        }
                    }
                    if (obj2 == null || (cVarH2 = C0984b.h(obj2, (p044bk.c[]) Arrays.copyOf(cVarArr2, cVarArr2.length))) == null) {
                        try {
                            Class<?>[] declaredClasses2 = clsH.getDeclaredClasses();
                            l.f(declaredClasses2, "getDeclaredClasses(...)");
                            int length4 = declaredClasses2.length;
                            boolean z13 = false;
                            Class<?> cls2 = null;
                            while (true) {
                                if (i10 < length4) {
                                    Class<?> cls3 = declaredClasses2[i10];
                                    if (cls3.getSimpleName().equals("$serializer")) {
                                        if (!z13) {
                                            z13 = z10;
                                            cls2 = cls3;
                                        }
                                    }
                                    i10++;
                                } else if (!z13) {
                                }
                                cls2 = null;
                                break;
                            }
                            if (cls2 == null || (field = cls2.getField("INSTANCE")) == null) {
                                fVar = null;
                                obj3 = null;
                            } else {
                                fVar = null;
                                try {
                                    obj3 = field.get(null);
                                } catch (NoSuchFieldException unused4) {
                                }
                            }
                            cVar = obj3 instanceof p044bk.c ? (p044bk.c) obj3 : fVar;
                        } catch (NoSuchFieldException unused5) {
                            fVar = null;
                        }
                    } else {
                        cVar = cVarH2;
                        fVar = null;
                    }
                    if (cVar != null) {
                        cVarH = cVar;
                    } else {
                        if (clsH.getAnnotation(e.class) == null) {
                            h hVar = (h) clsH.getAnnotation(h.class);
                            if (hVar != null) {
                                Class<? extends p044bk.c<?>> clsWith = hVar.with();
                                kotlin.jvm.internal.H h3 = G.f62970a;
                                if (h3.b(clsWith).equals(h3.b(f.class))) {
                                    fVar2 = new f(p287ni.a.k(clsH));
                                }
                            }
                            fVar2 = fVar;
                        } else {
                            fVar2 = new f(p287ni.a.k(clsH));
                        }
                        cVarH = fVar2;
                    }
                }
            }
        }
        return cVarH == null ? (p044bk.c) h0.f58319a.get(dVar) : cVarH;
    }

    public static int h(int i10, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i11 <= i10) {
            return i10;
        }
        int i12 = i10 + (i10 >> 1) + 1;
        if (i12 < i11) {
            int iHighestOneBit = Integer.highestOneBit(i11 - 1);
            i12 = iHighestOneBit + iHighestOneBit;
        }
        return i12 < 0 ? Log.LOG_LEVEL_OFF : i12;
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f3390a) {
            case 3:
                return Long.valueOf(((L4) I4.f53457b.get()).s());
            default:
                return Boolean.valueOf(((L4) I4.f53457b.get()).V());
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    @Override // Eg.c
    public StackTraceElement[] b(StackTraceElement[] stackTraceElementArr) {
        int i10;
        HashMap map = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i11 = 1;
        int i12 = 0;
        int i13 = 0;
        while (i12 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i12];
            Integer num = (Integer) map.get(stackTraceElement);
            if (num == null) {
                stackTraceElementArr2[i13] = stackTraceElementArr[i12];
                i13++;
                i11 = 1;
                i10 = i12;
                break;
                break;
            }
            int iIntValue = num.intValue();
            int i14 = i12 - iIntValue;
            if (i12 + i14 <= stackTraceElementArr.length) {
                int i15 = 0;
                while (true) {
                    if (i15 >= i14) {
                        int iIntValue2 = i12 - num.intValue();
                        if (i11 < 10) {
                            System.arraycopy(stackTraceElementArr, i12, stackTraceElementArr2, i13, iIntValue2);
                            i13 += iIntValue2;
                            i11++;
                        }
                        i10 = (iIntValue2 - 1) + i12;
                        break;
                    }
                    if (!stackTraceElementArr[iIntValue + i15].equals(stackTraceElementArr[i12 + i15])) {
                        stackTraceElementArr2[i13] = stackTraceElementArr[i12];
                        i13++;
                        i11 = 1;
                        i10 = i12;
                        break;
                        break;
                    }
                    i15++;
                }
            } else {
                stackTraceElementArr2[i13] = stackTraceElementArr[i12];
                i13++;
                i11 = 1;
                i10 = i12;
                break;
            }
            map.put(stackTraceElement, Integer.valueOf(i12));
            i12 = i10 + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i13];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i13);
        return i13 < stackTraceElementArr.length ? stackTraceElementArr3 : stackTraceElementArr;
    }
}
