package L1;

import Gj.w;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p042bi.D;
import p042bi.p;
import p178i6.q;
import p425ui.j;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2824d
public final class a {
    /* JADX WARN: Code duplicated, block: B:31:0x0090 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0091  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    public static Method a(Method[] methodArr, String str, Class... clsArr) throws NoSuchMethodException {
        Method method;
        int length = methodArr.length;
        boolean z10 = false;
        int i10 = 0;
        while (i10 < length) {
            method = methodArr[i10];
            if (str.equals(method.getName()) || w.E(method.getName(), str.concat("-"), z10)) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                Class<?>[] clsArr2 = (Class[]) Arrays.copyOf(clsArr, clsArr.length);
                if (parameterTypes.length == clsArr2.length) {
                    ArrayList arrayList = new ArrayList(parameterTypes.length);
                    int length2 = parameterTypes.length;
                    boolean z11 = z10;
                    ?? r12 = z11;
                    for (?? r11 = z11; r11 < length2; r11++) {
                        Class<?> cls = parameterTypes[r11];
                        int i11 = r12 + 1;
                        Class<?> cls2 = clsArr2[r12];
                        arrayList.add(Boolean.valueOf(p287ni.a.k(cls).equals(p287ni.a.k(cls2)) || cls.isAssignableFrom(cls2)));
                        r12 = i11;
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        do {
                            if (it.hasNext()) {
                            }
                        } while (((Boolean) it.next()).booleanValue());
                    }
                    if (method != null) {
                        return method;
                    }
                    throw new NoSuchMethodException(str.concat(" not found"));
                }
                continue;
            }
            i10++;
            z10 = false;
        }
        method = null;
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodException(str.concat(" not found"));
    }

    public static void b(String str, String str2, InterfaceC6988n interfaceC6988n, Object... objArr) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        Method methodA;
        Method method;
        Class<?> cls = Class.forName(str);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        ArrayList arrayList = new ArrayList();
        int length = objArrCopyOf.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            Object obj = objArrCopyOf[i10];
            Class<?> cls2 = obj != null ? obj.getClass() : null;
            if (cls2 != null) {
                arrayList.add(cls2);
            }
            i10++;
        }
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        try {
            try {
                int length2 = clsArr.length;
                int iCeil = length2 == 0 ? 1 : (int) Math.ceil(((double) length2) / 10.0d);
                Class cls3 = Integer.TYPE;
                p425ui.f fVarN = j.n(0, iCeil);
                ArrayList arrayList2 = new ArrayList(p.A(fVarN, 10));
                Iterator<Integer> it = fVarN.iterator();
                while (((p425ui.e) it).f76981c) {
                    ((D) it).a();
                    arrayList2.add(cls3);
                }
                Class[] clsArr2 = (Class[]) arrayList2.toArray(new Class[0]);
                Method[] declaredMethods = cls.getDeclaredMethods();
                q qVar = new q(3);
                ArrayList arrayList3 = (ArrayList) qVar.f59666a;
                qVar.b(clsArr);
                qVar.a(InterfaceC6988n.class);
                qVar.b(clsArr2);
                methodA = a(declaredMethods, str2, (Class[]) arrayList3.toArray(new Class[arrayList3.size()]));
            } catch (ReflectiveOperationException unused) {
                Method[] declaredMethods2 = cls.getDeclaredMethods();
                int length3 = declaredMethods2.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length3) {
                        method = null;
                        break;
                    }
                    method = declaredMethods2[i11];
                    if (l.c(method.getName(), str2)) {
                        break;
                    }
                    if (w.E(method.getName(), str2 + '-', false)) {
                        break;
                    } else {
                        i11++;
                    }
                }
                methodA = method;
            }
        } catch (ReflectiveOperationException unused2) {
            methodA = null;
        }
        if (methodA != null) {
            methodA.setAccessible(true);
            if (Modifier.isStatic(methodA.getModifiers())) {
                c(methodA, null, interfaceC6988n, Arrays.copyOf(objArr, objArr.length));
                return;
            } else {
                c(methodA, cls.getConstructor(new Class[0]).newInstance(new Object[0]), interfaceC6988n, Arrays.copyOf(objArr, objArr.length));
                return;
            }
        }
        throw new NoSuchMethodException("Composable " + str + '.' + str2 + " not found");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:64:0x00dd  */
    public static void c(Method method, Object obj, InterfaceC6988n interfaceC6988n, Object... objArr) throws IllegalAccessException, InvocationTargetException {
        Object objValueOf;
        Class<?>[] parameterTypes = method.getParameterTypes();
        int i10 = -1;
        int length = parameterTypes.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (l.c(parameterTypes[length], InterfaceC6988n.class)) {
                    i10 = length;
                    break;
                } else if (i11 < 0) {
                    break;
                } else {
                    length = i11;
                }
            }
        }
        int i12 = i10 + 1;
        int iCeil = (i10 == 0 ? 1 : (int) Math.ceil(((double) ((obj != null ? 1 : 0) + i10)) / 10.0d)) + i12;
        int length2 = method.getParameterTypes().length;
        if ((length2 != iCeil ? (int) Math.ceil(((double) i10) / 31.0d) : 0) + iCeil != length2) {
            throw new IllegalStateException("params don't add up to total params");
        }
        Object[] objArr2 = new Object[length2];
        for (int i13 = 0; i13 < length2; i13++) {
            if (i13 < 0 || i13 >= i10) {
                if (i13 == i10) {
                    objValueOf = interfaceC6988n;
                } else if (i12 <= i13 && i13 < iCeil) {
                    objValueOf = 0;
                } else {
                    if (iCeil > i13 || i13 >= length2) {
                        throw new IllegalStateException("Unexpected index");
                    }
                    objValueOf = 2097151;
                }
            } else if (i13 < 0 || i13 >= objArr.length) {
                switch (method.getParameterTypes()[i13].getName()) {
                    case "double":
                        objValueOf = Double.valueOf(0.0d);
                        break;
                    case "int":
                        objValueOf = 0;
                        break;
                    case "byte":
                        objValueOf = (byte) 0;
                        break;
                    case "char":
                        objValueOf = (char) 0;
                        break;
                    case "long":
                        objValueOf = 0L;
                        break;
                    case "boolean":
                        objValueOf = Boolean.FALSE;
                        break;
                    case "float":
                        objValueOf = Float.valueOf(0.0f);
                        break;
                    case "short":
                        objValueOf = (short) 0;
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                objValueOf = objArr[i13];
            }
            objArr2[i13] = objValueOf;
        }
        method.invoke(obj, Arrays.copyOf(objArr2, length2));
    }
}
