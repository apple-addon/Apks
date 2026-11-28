package p104Eg;

import ai.C8541r;
import bi.C10085x;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import fk.C18538a0;
import fk.C18552h0;
import fk.C18585y;
import fk.InterfaceC18532V;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p047C3.C0514b;
import p149Gj.C1725p;
import p149Gj.C1732w;
import p150H.C1801e1;
import p170I.C2126l0;
import p170I.C2128m;
import p170I.C2163x1;
import p170I.InterfaceC2164y;
import p236L2.C3441b;
import p276N2.C3804a;
import p276N2.C3806c;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4129u;
import p293O.InterfaceC4259v1;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p314P.C4542c;
import p314P.C4548i;
import p314P.C4553n;
import p371Re.InterfaceC5193Q;
import p436Uj.C6877d;
import p477X.C7527O;
import p477X.C7541d;
import p477X.C7555r;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p569bk.C10094f;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10093e;
import p569bk.InterfaceC10096h;
import p700ik.C19249c;
import p803oi.InterfaceC21233l;
import p808p1.C21471o0;
import p984z0.InterfaceC25604n;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: Eg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1097b implements InterfaceC1098c, InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3398a;

    public /* synthetic */ C1097b(int i10) {
        this.f3398a = i10;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC4259v1 m1803c(C7541d c7541d, C7527O c7527o, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        int i12 = 0;
        boolean z10 = true;
        if ((i11 & 2) != 0) {
            c7527o = new C7527O(1);
        }
        InterfaceC2164y interfaceC2164yM3035a = C1801e1.m3035a(interfaceC25604n);
        Object obj = C2163x1.f7006a;
        C2126l0 c2126l0M3508e = C2128m.m3508e(0.0f, 400.0f, Float.valueOf(1), 1);
        Object obj2 = (InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h);
        EnumC4300n enumC4300n = (EnumC4300n) interfaceC25604n.mo31835y(C21471o0.f69657n);
        boolean zMo31809O = ((((i10 & 14) ^ 6) > 4 && interfaceC25604n.mo31809O(c7541d)) || (i10 & 6) == 4) | interfaceC25604n.mo31809O(interfaceC2164yM3035a) | interfaceC25604n.mo31809O(c2126l0M3508e);
        if ((((i10 & 112) ^ 48) <= 32 || !interfaceC25604n.mo31809O(c7527o)) && (i10 & 48) != 32) {
            z10 = false;
        }
        boolean zMo31809O2 = zMo31809O | z10 | interfaceC25604n.mo31809O(obj2) | interfaceC25604n.mo31815e(enumC4300n.ordinal());
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31809O2 || objMo31795A == InterfaceC25604n.a.f87992a) {
            C4542c c4542c = new C4542c(c7541d, new C7555r(c7541d, enumC4300n, i12), c7527o);
            float f10 = C4553n.f15432a;
            objMo31795A = new C4548i(c4542c, interfaceC2164yM3035a, c2126l0M3508e);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        return (InterfaceC4259v1) objMo31795A;
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC10091c m1804d(C19249c module, InterfaceC23815d kClass) {
        C19981l.m26525g(module, "module");
        C19981l.m26525g(kClass, "kClass");
        InterfaceC10091c interfaceC10091cMo24111Q0 = module.mo24111Q0(kClass, C10085x.f36819a);
        if (interfaceC10091cMo24111Q0 != null) {
            return interfaceC10091cMo24111Q0;
        }
        C18538a0.m24720c(kClass);
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public static C3806c m1805e(String name, C3441b c3441b, InterfaceC21233l produceMigrations, int i10) {
        if ((i10 & 2) != 0) {
            c3441b = null;
        }
        if ((i10 & 4) != 0) {
            produceMigrations = C3804a.f12816a;
        }
        C7858c c7858c = C4087Y.f13770a;
        C6877d c6877dM6142a = C4054H.m6142a(ExecutorC7857b.f26834b.plus(C1725p.m2943c()));
        C19981l.m26525g(name, "name");
        C19981l.m26525g(produceMigrations, "produceMigrations");
        return new C3806c(name, c3441b, produceMigrations, c6877dM6142a);
    }

    /* JADX INFO: renamed from: f */
    public static final Object m1806f(Object obj) {
        return obj instanceof C4129u ? C8541r.m11033a(((C4129u) obj).f13836a) : obj;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:56:0x0121  */
    /* JADX INFO: renamed from: g */
    public static final InterfaceC10091c m1807g(InterfaceC23815d interfaceC23815d) {
        Object obj;
        InterfaceC10091c interfaceC10091cM949h;
        Class<?> cls;
        boolean z10;
        Object obj2;
        C10094f c10094f;
        Object obj3;
        InterfaceC10091c interfaceC10091c;
        Field field;
        C10094f c10094f2;
        InterfaceC10091c interfaceC10091cM949h2;
        C19981l.m26525g(interfaceC23815d, "<this>");
        InterfaceC10091c[] args = new InterfaceC10091c[0];
        C19981l.m26525g(interfaceC23815d, "<this>");
        C19981l.m26525g(args, "args");
        Class clsM27451h = C20883a.m27451h(interfaceC23815d);
        InterfaceC10091c[] args2 = (InterfaceC10091c[]) Arrays.copyOf(args, args.length);
        C19981l.m26525g(args2, "args");
        if (clsM27451h.isEnum() && clsM27451h.getAnnotation(InterfaceC10096h.class) == null && clsM27451h.getAnnotation(InterfaceC10093e.class) == null) {
            Object[] enumConstants = clsM27451h.getEnumConstants();
            String canonicalName = clsM27451h.getCanonicalName();
            C19981l.m26524f(canonicalName, "getCanonicalName(...)");
            C19981l.m26523e(enumConstants, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
            interfaceC10091cM949h = new C18585y(canonicalName, (Enum[]) enumConstants);
        } else {
            InterfaceC10091c[] interfaceC10091cArr = (InterfaceC10091c[]) Arrays.copyOf(args2, args2.length);
            try {
                Field declaredField = clsM27451h.getDeclaredField("Companion");
                declaredField.setAccessible(true);
                obj = declaredField.get(null);
            } catch (Throwable unused) {
                obj = null;
            }
            interfaceC10091cM949h = obj == null ? null : C0514b.m949h(obj, (InterfaceC10091c[]) Arrays.copyOf(interfaceC10091cArr, interfaceC10091cArr.length));
            if (interfaceC10091cM949h == null) {
                String canonicalName2 = clsM27451h.getCanonicalName();
                int i10 = 0;
                if (canonicalName2 == null || C1732w.m2973E(canonicalName2, "java.", false) || C1732w.m2973E(canonicalName2, "kotlin.", false)) {
                    interfaceC10091cM949h = null;
                } else {
                    Field[] declaredFields = clsM27451h.getDeclaredFields();
                    C19981l.m26524f(declaredFields, "getDeclaredFields(...)");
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
                        if (C19981l.m26521c(field3.getName(), "INSTANCE") && C19981l.m26521c(field3.getType(), clsM27451h) && Modifier.isStatic(field3.getModifiers())) {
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
                        interfaceC10091cM949h = null;
                    } else {
                        Object obj4 = field2.get(null);
                        Method[] methods = clsM27451h.getMethods();
                        C19981l.m26524f(methods, "getMethods(...)");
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
                            if (C19981l.m26521c(method2.getName(), "serializer")) {
                                Class<?>[] parameterTypes = method2.getParameterTypes();
                                C19981l.m26524f(parameterTypes, "getParameterTypes(...)");
                                if (parameterTypes.length == 0 && C19981l.m26521c(method2.getReturnType(), InterfaceC10091c.class)) {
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
                            interfaceC10091cM949h = null;
                        } else {
                            Object objInvoke = method.invoke(obj4, new Object[0]);
                            if (objInvoke instanceof InterfaceC10091c) {
                                interfaceC10091cM949h = (InterfaceC10091c) objInvoke;
                            } else {
                                interfaceC10091cM949h = null;
                            }
                        }
                    }
                }
                if (interfaceC10091cM949h == null) {
                    InterfaceC10091c[] interfaceC10091cArr2 = (InterfaceC10091c[]) Arrays.copyOf(args2, args2.length);
                    Class<?>[] declaredClasses = clsM27451h.getDeclaredClasses();
                    C19981l.m26524f(declaredClasses, "getDeclaredClasses(...)");
                    int length3 = declaredClasses.length;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= length3) {
                            cls = null;
                            break;
                        }
                        cls = declaredClasses[i13];
                        if (cls.getAnnotation(InterfaceC18532V.class) != null) {
                            break;
                        }
                        i13++;
                    }
                    if (cls == null) {
                        z10 = true;
                        obj2 = null;
                    } else {
                        try {
                            Field declaredField2 = clsM27451h.getDeclaredField(cls.getSimpleName());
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
                    if (obj2 == null || (interfaceC10091cM949h2 = C0514b.m949h(obj2, (InterfaceC10091c[]) Arrays.copyOf(interfaceC10091cArr2, interfaceC10091cArr2.length))) == null) {
                        try {
                            Class<?>[] declaredClasses2 = clsM27451h.getDeclaredClasses();
                            C19981l.m26524f(declaredClasses2, "getDeclaredClasses(...)");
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
                                c10094f = null;
                                obj3 = null;
                            } else {
                                c10094f = null;
                                try {
                                    obj3 = field.get(null);
                                } catch (NoSuchFieldException unused4) {
                                }
                            }
                            interfaceC10091c = obj3 instanceof InterfaceC10091c ? (InterfaceC10091c) obj3 : c10094f;
                        } catch (NoSuchFieldException unused5) {
                            c10094f = null;
                        }
                    } else {
                        interfaceC10091c = interfaceC10091cM949h2;
                        c10094f = null;
                    }
                    if (interfaceC10091c != null) {
                        interfaceC10091cM949h = interfaceC10091c;
                    } else {
                        if (clsM27451h.getAnnotation(InterfaceC10093e.class) == null) {
                            InterfaceC10096h interfaceC10096h = (InterfaceC10096h) clsM27451h.getAnnotation(InterfaceC10096h.class);
                            if (interfaceC10096h != null) {
                                Class<? extends InterfaceC10091c<?>> clsWith = interfaceC10096h.with();
                                C19966H c19966h = C19965G.f64588a;
                                if (c19966h.mo26494b(clsWith).equals(c19966h.mo26494b(C10094f.class))) {
                                    c10094f2 = new C10094f(C20883a.m27454k(clsM27451h));
                                }
                            }
                            c10094f2 = c10094f;
                        } else {
                            c10094f2 = new C10094f(C20883a.m27454k(clsM27451h));
                        }
                        interfaceC10091cM949h = c10094f2;
                    }
                }
            }
        }
        return interfaceC10091cM949h == null ? (InterfaceC10091c) C18552h0.f59870a.get(interfaceC23815d) : interfaceC10091cM949h;
    }

    /* JADX INFO: renamed from: h */
    public static int m1808h(int i10, int i11) {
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

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f3398a) {
            case 3:
                return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20949s());
            default:
                return Boolean.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20908V());
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    @Override // p104Eg.InterfaceC1098c
    /* JADX INFO: renamed from: b */
    public StackTraceElement[] mo1386b(StackTraceElement[] stackTraceElementArr) {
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
