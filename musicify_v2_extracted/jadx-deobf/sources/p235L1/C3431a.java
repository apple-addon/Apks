package p235L1;

import ai.InterfaceC8527d;
import bi.AbstractC10052D;
import bi.C10077p;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p149Gj.C1732w;
import p688i6.C19112q;
import p902ui.C23534e;
import p902ui.C23535f;
import p902ui.C23539j;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: L1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC8527d
public final class C3431a {
    /* JADX WARN: Code duplicated, block: B:31:0x0090 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0091  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX INFO: renamed from: a */
    public static Method m5333a(Method[] methodArr, String str, Class... clsArr) throws NoSuchMethodException {
        Method method;
        int length = methodArr.length;
        boolean z10 = false;
        int i10 = 0;
        while (i10 < length) {
            method = methodArr[i10];
            if (str.equals(method.getName()) || C1732w.m2973E(method.getName(), str.concat("-"), z10)) {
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
                        arrayList.add(Boolean.valueOf(C20883a.m27454k(cls).equals(C20883a.m27454k(cls2)) || cls.isAssignableFrom(cls2)));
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

    /* JADX INFO: renamed from: b */
    public static void m5334b(String str, String str2, InterfaceC25604n interfaceC25604n, Object... objArr) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        Method methodM5333a;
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
                C23535f c23535fM29866n = C23539j.m29866n(0, iCeil);
                ArrayList arrayList2 = new ArrayList(C10077p.m14397A(c23535fM29866n, 10));
                Iterator<Integer> it = c23535fM29866n.iterator();
                while (((C23534e) it).f78737c) {
                    ((AbstractC10052D) it).mo2110a();
                    arrayList2.add(cls3);
                }
                Class[] clsArr2 = (Class[]) arrayList2.toArray(new Class[0]);
                Method[] declaredMethods = cls.getDeclaredMethods();
                C19112q c19112q = new C19112q(3);
                ArrayList arrayList3 = (ArrayList) c19112q.f61234a;
                c19112q.m25321b(clsArr);
                c19112q.m25320a(InterfaceC25604n.class);
                c19112q.m25321b(clsArr2);
                methodM5333a = m5333a(declaredMethods, str2, (Class[]) arrayList3.toArray(new Class[arrayList3.size()]));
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
                    if (C19981l.m26521c(method.getName(), str2)) {
                        break;
                    }
                    if (C1732w.m2973E(method.getName(), str2 + '-', false)) {
                        break;
                    } else {
                        i11++;
                    }
                }
                methodM5333a = method;
            }
        } catch (ReflectiveOperationException unused2) {
            methodM5333a = null;
        }
        if (methodM5333a != null) {
            methodM5333a.setAccessible(true);
            if (Modifier.isStatic(methodM5333a.getModifiers())) {
                m5335c(methodM5333a, null, interfaceC25604n, Arrays.copyOf(objArr, objArr.length));
                return;
            } else {
                m5335c(methodM5333a, cls.getConstructor(new Class[0]).newInstance(new Object[0]), interfaceC25604n, Arrays.copyOf(objArr, objArr.length));
                return;
            }
        }
        throw new NoSuchMethodException("Composable " + str + '.' + str2 + " not found");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:64:0x00dd  */
    /* JADX INFO: renamed from: c */
    public static void m5335c(Method method, Object obj, InterfaceC25604n interfaceC25604n, Object... objArr) throws IllegalAccessException, InvocationTargetException {
        Object objValueOf;
        Class<?>[] parameterTypes = method.getParameterTypes();
        int i10 = -1;
        int length = parameterTypes.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (C19981l.m26521c(parameterTypes[length], InterfaceC25604n.class)) {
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
                    objValueOf = interfaceC25604n;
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
