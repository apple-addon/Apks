package p1001zi;

import ai.C8543t;
import bi.C10075n;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p980yi.C25473h0;

/* JADX INFO: renamed from: zi.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25935d implements InvocationHandler {

    /* JADX INFO: renamed from: a */
    public final Class f89493a;

    /* JADX INFO: renamed from: b */
    public final Map f89494b;

    /* JADX INFO: renamed from: c */
    public final C8543t f89495c;

    /* JADX INFO: renamed from: d */
    public final C8543t f89496d;

    /* JADX INFO: renamed from: e */
    public final List f89497e;

    public C25935d(Class cls, Map map, C8543t c8543t, C8543t c8543t2, List list) {
        this.f89493a = cls;
        this.f89494b = map;
        this.f89495c = c8543t;
        this.f89496d = c8543t2;
        this.f89497e = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws IllegalAccessException, InvocationTargetException {
        boolean zM26521c;
        boolean z10;
        String name = method.getName();
        Class cls = this.f89493a;
        if (name != null) {
            int iHashCode = name.hashCode();
            if (iHashCode != -1776922004) {
                if (iHashCode != 147696667) {
                    if (iHashCode == 1444986633 && name.equals("annotationType")) {
                        return cls;
                    }
                } else if (name.equals("hashCode")) {
                    return Integer.valueOf(((Number) this.f89496d.getValue()).intValue());
                }
            } else if (name.equals("toString")) {
                return (String) this.f89495c.getValue();
            }
        }
        boolean zM26521c2 = C19981l.m26521c(name, "equals");
        Map map = this.f89494b;
        boolean z11 = false;
        if (!zM26521c2 || objArr == null || objArr.length != 1) {
            if (map.containsKey(name)) {
                return map.get(name);
            }
            StringBuilder sb2 = new StringBuilder("Method is not supported: ");
            sb2.append(method);
            sb2.append(" (args: ");
            if (objArr == null) {
                objArr = new Object[0];
            }
            sb2.append(C10075n.m14379m0(objArr));
            sb2.append(')');
            throw new C25473h0(sb2.toString());
        }
        Object objM14372f0 = C10075n.m14372f0(objArr);
        Annotation annotation = objM14372f0 instanceof Annotation ? (Annotation) objM14372f0 : null;
        if (C19981l.m26521c(annotation != null ? C20883a.m27451h(C20883a.m27449f(annotation)) : null, cls)) {
            List list = this.f89497e;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z10 = true;
                        break;
                    }
                    Method method2 = (Method) it.next();
                    Object obj2 = map.get(method2.getName());
                    Object objInvoke = method2.invoke(objM14372f0, new Object[0]);
                    if (obj2 instanceof boolean[]) {
                        C19981l.m26523e(objInvoke, "null cannot be cast to non-null type kotlin.BooleanArray");
                        zM26521c = Arrays.equals((boolean[]) obj2, (boolean[]) objInvoke);
                    } else if (obj2 instanceof char[]) {
                        C19981l.m26523e(objInvoke, "null cannot be cast to non-null type kotlin.CharArray");
                        zM26521c = Arrays.equals((char[]) obj2, (char[]) objInvoke);
                    } else if (obj2 instanceof byte[]) {
                        C19981l.m26523e(objInvoke, "null cannot be cast to non-null type kotlin.ByteArray");
                        zM26521c = Arrays.equals((byte[]) obj2, (byte[]) objInvoke);
                    } else if (obj2 instanceof short[]) {
                        C19981l.m26523e(objInvoke, "null cannot be cast to non-null type kotlin.ShortArray");
                        zM26521c = Arrays.equals((short[]) obj2, (short[]) objInvoke);
                    } else if (obj2 instanceof int[]) {
                        C19981l.m26523e(objInvoke, "null cannot be cast to non-null type kotlin.IntArray");
                        zM26521c = Arrays.equals((int[]) obj2, (int[]) objInvoke);
                    } else if (obj2 instanceof float[]) {
                        C19981l.m26523e(objInvoke, "null cannot be cast to non-null type kotlin.FloatArray");
                        zM26521c = Arrays.equals((float[]) obj2, (float[]) objInvoke);
                    } else if (obj2 instanceof long[]) {
                        C19981l.m26523e(objInvoke, "null cannot be cast to non-null type kotlin.LongArray");
                        zM26521c = Arrays.equals((long[]) obj2, (long[]) objInvoke);
                    } else if (obj2 instanceof double[]) {
                        C19981l.m26523e(objInvoke, "null cannot be cast to non-null type kotlin.DoubleArray");
                        zM26521c = Arrays.equals((double[]) obj2, (double[]) objInvoke);
                    } else if (obj2 instanceof Object[]) {
                        C19981l.m26523e(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
                        zM26521c = Arrays.equals((Object[]) obj2, (Object[]) objInvoke);
                    } else {
                        zM26521c = C19981l.m26521c(obj2, objInvoke);
                    }
                    if (!zM26521c) {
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
