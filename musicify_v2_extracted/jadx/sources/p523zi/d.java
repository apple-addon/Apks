package p523zi;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;
import p020ai.t;
import p042bi.n;
import p287ni.a;
import p503yi.h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f87542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f87543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f87544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f87545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f87546e;

    public d(Class cls, Map map, t tVar, t tVar2, List list) {
        this.f87542a = cls;
        this.f87543b = map;
        this.f87544c = tVar;
        this.f87545d = tVar2;
        this.f87546e = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws IllegalAccessException, InvocationTargetException {
        boolean zC;
        boolean z10;
        String name = method.getName();
        Class cls = this.f87542a;
        if (name != null) {
            int iHashCode = name.hashCode();
            if (iHashCode != -1776922004) {
                if (iHashCode != 147696667) {
                    if (iHashCode == 1444986633 && name.equals("annotationType")) {
                        return cls;
                    }
                } else if (name.equals("hashCode")) {
                    return Integer.valueOf(((Number) this.f87545d.getValue()).intValue());
                }
            } else if (name.equals("toString")) {
                return (String) this.f87544c.getValue();
            }
        }
        boolean zC2 = l.c(name, "equals");
        Map map = this.f87543b;
        boolean z11 = false;
        if (!zC2 || objArr == null || objArr.length != 1) {
            if (map.containsKey(name)) {
                return map.get(name);
            }
            StringBuilder sb2 = new StringBuilder("Method is not supported: ");
            sb2.append(method);
            sb2.append(" (args: ");
            if (objArr == null) {
                objArr = new Object[0];
            }
            sb2.append(n.m0(objArr));
            sb2.append(')');
            throw new h0(sb2.toString());
        }
        Object objF0 = n.f0(objArr);
        Annotation annotation = objF0 instanceof Annotation ? (Annotation) objF0 : null;
        if (l.c(annotation != null ? a.h(a.f(annotation)) : null, cls)) {
            List list = this.f87546e;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z10 = true;
                        break;
                    }
                    Method method2 = (Method) it.next();
                    Object obj2 = map.get(method2.getName());
                    Object objInvoke = method2.invoke(objF0, new Object[0]);
                    if (obj2 instanceof boolean[]) {
                        l.e(objInvoke, "null cannot be cast to non-null type kotlin.BooleanArray");
                        zC = Arrays.equals((boolean[]) obj2, (boolean[]) objInvoke);
                    } else if (obj2 instanceof char[]) {
                        l.e(objInvoke, "null cannot be cast to non-null type kotlin.CharArray");
                        zC = Arrays.equals((char[]) obj2, (char[]) objInvoke);
                    } else if (obj2 instanceof byte[]) {
                        l.e(objInvoke, "null cannot be cast to non-null type kotlin.ByteArray");
                        zC = Arrays.equals((byte[]) obj2, (byte[]) objInvoke);
                    } else if (obj2 instanceof short[]) {
                        l.e(objInvoke, "null cannot be cast to non-null type kotlin.ShortArray");
                        zC = Arrays.equals((short[]) obj2, (short[]) objInvoke);
                    } else if (obj2 instanceof int[]) {
                        l.e(objInvoke, "null cannot be cast to non-null type kotlin.IntArray");
                        zC = Arrays.equals((int[]) obj2, (int[]) objInvoke);
                    } else if (obj2 instanceof float[]) {
                        l.e(objInvoke, "null cannot be cast to non-null type kotlin.FloatArray");
                        zC = Arrays.equals((float[]) obj2, (float[]) objInvoke);
                    } else if (obj2 instanceof long[]) {
                        l.e(objInvoke, "null cannot be cast to non-null type kotlin.LongArray");
                        zC = Arrays.equals((long[]) obj2, (long[]) objInvoke);
                    } else if (obj2 instanceof double[]) {
                        l.e(objInvoke, "null cannot be cast to non-null type kotlin.DoubleArray");
                        zC = Arrays.equals((double[]) obj2, (double[]) objInvoke);
                    } else if (obj2 instanceof Object[]) {
                        l.e(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
                        zC = Arrays.equals((Object[]) obj2, (Object[]) objInvoke);
                    } else {
                        zC = l.c(obj2, objInvoke);
                    }
                    if (!zC) {
                        z10 = false;
                        break;
                    }
                }
            } else {
                z10 = true;
                break;
            }
            if (z10) {
                z11 = true;
            }
        }
        return Boolean.valueOf(z11);
    }
}
