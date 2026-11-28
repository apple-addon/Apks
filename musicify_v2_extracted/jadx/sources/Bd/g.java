package Bd;

import J3.B;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Iterator;
import p518zd.U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Annotation[] f1245a = new Annotation[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a[] f1246b = new a[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Iterator<?> f1247c = Collections.emptyIterator();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Constructor<?> f1248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Annotation[][] f1249b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1250c = -1;

        public a(Constructor<?> constructor) {
            this.f1248a = constructor;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f1251c = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Field f1252a = a(EnumSet.class);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Field f1253b = a(EnumMap.class);

        public static Field a(Class cls) {
            Field field;
            Annotation[] annotationArr = g.f1245a;
            Field[] declaredFields = cls.getDeclaredFields();
            int length = declaredFields.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    field = null;
                    break;
                }
                field = declaredFields[i10];
                if ("elementType".equals(field.getName()) && field.getType() == Class.class) {
                    break;
                }
                i10++;
            }
            if (field == null) {
                for (Field field2 : declaredFields) {
                    if (field2.getType() == Class.class) {
                        if (field != null) {
                            return null;
                        }
                        field = field2;
                    }
                }
            }
            if (field != null) {
                try {
                    field.setAccessible(true);
                } catch (Throwable unused) {
                }
            }
            return field;
        }
    }

    public static void a(Class cls, Class cls2, ArrayList arrayList) {
        if (cls == cls2 || cls == null || cls == Object.class || arrayList.contains(cls)) {
            return;
        }
        arrayList.add(cls);
        for (Class<?> cls3 : cls.getInterfaces()) {
            a(cls3, cls2, arrayList);
        }
        a(cls.getSuperclass(), cls2, arrayList);
    }

    public static void b(p303od.g gVar, ArrayList arrayList, boolean z10) {
        Class<?> cls;
        if (gVar == null || (cls = gVar.f67370b) == null || cls == Object.class) {
            return;
        }
        if (z10) {
            if (arrayList.contains(gVar)) {
                return;
            } else {
                arrayList.add(gVar);
            }
        }
        Iterator<p303od.g> it = gVar.n1().iterator();
        while (it.hasNext()) {
            b(it.next(), arrayList, true);
        }
        b(gVar.r1(), arrayList, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(Member member, boolean z10) {
        AccessibleObject accessibleObject = (AccessibleObject) member;
        if (!z10) {
            try {
                if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(member.getDeclaringClass().getModifiers())) {
                    return;
                }
            } catch (SecurityException e10) {
                if (accessibleObject.isAccessible()) {
                    return;
                }
                throw new IllegalArgumentException("Cannot access " + member + " (from class " + member.getDeclaringClass().getName() + "; failed to set access: " + e10.getMessage());
            }
        }
        accessibleObject.setAccessible(true);
    }

    public static String d(Object obj) {
        return obj == null ? "[null]" : o(obj.getClass());
    }

    public static <T> T e(Class<T> cls, boolean z10) throws IllegalArgumentException {
        Constructor<T> declaredConstructor;
        try {
            declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (z10) {
                c(declaredConstructor, z10);
            } else if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new IllegalArgumentException("Default constructor for " + cls.getName() + " is not accessible (non-public?): not allowed to try modify access via Reflection: cannot instantiate type");
            }
        } catch (NoSuchMethodException unused) {
            declaredConstructor = null;
        } catch (Exception e10) {
            e = e10;
            String str = "Failed to find default constructor of class " + cls.getName() + ", problem: " + e.getMessage();
            while (e.getCause() != null) {
                e = e.getCause();
            }
            q(e);
            if (e instanceof Error) {
                throw ((Error) e);
            }
            throw new IllegalArgumentException(str, e);
        }
        if (declaredConstructor == null) {
            throw new IllegalArgumentException("Class " + cls.getName() + " has no default (no arg) constructor");
        }
        try {
            return declaredConstructor.newInstance(new Object[0]);
        } catch (Exception e11) {
            e = e11;
            String str2 = "Failed to instantiate class " + cls.getName() + ", problem: " + e.getMessage();
            while (e.getCause() != null) {
                e = e.getCause();
            }
            q(e);
            if (e instanceof Error) {
                throw ((Error) e);
            }
            throw new IllegalArgumentException(str2, e);
        }
    }

    public static String f(Throwable th2) {
        return th2 instanceof com.fasterxml.jackson.core.i ? ((com.fasterxml.jackson.core.i) th2).a() : th2.getMessage();
    }

    public static Annotation[] g(Class<?> cls) {
        return n(cls) ? f1245a : cls.getDeclaredAnnotations();
    }

    public static Method[] h(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e10) {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader == null) {
                throw e10;
            }
            try {
                return contextClassLoader.loadClass(cls.getName()).getDeclaredMethods();
            } catch (ClassNotFoundException e11) {
                e10.addSuppressed(e11);
                throw e10;
            }
        }
    }

    public static a[] i(Class<?> cls) {
        if (cls.isInterface() || n(cls)) {
            return f1246b;
        }
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        int length = declaredConstructors.length;
        a[] aVarArr = new a[length];
        for (int i10 = 0; i10 < length; i10++) {
            aVarArr[i10] = new a(declaredConstructors[i10]);
        }
        return aVarArr;
    }

    public static Class<?> j(Class<?> cls) {
        try {
            if ((!n(cls) && cls.getEnclosingMethod() != null) || Modifier.isStatic(cls.getModifiers()) || n(cls)) {
                return null;
            }
            return cls.getEnclosingClass();
        } catch (SecurityException unused) {
        }
        return null;
    }

    public static boolean k(Class cls, Object obj) {
        return obj != null && obj.getClass() == cls;
    }

    public static boolean l(Class<?> cls) {
        return cls == Void.class || cls == Void.TYPE || cls == p323pd.h.class;
    }

    public static boolean m(p303od.l lVar) {
        return lVar == null || lVar.getClass().getAnnotation(p323pd.a.class) != null;
    }

    public static boolean n(Class<?> cls) {
        return cls == Object.class || cls.isPrimitive();
    }

    public static String o(Class<?> cls) {
        if (cls == null) {
            return "[null]";
        }
        int i10 = 0;
        while (cls.isArray()) {
            i10++;
            cls = cls.getComponentType();
        }
        String simpleName = cls.isPrimitive() ? cls.getSimpleName() : cls.getName();
        if (i10 > 0) {
            StringBuilder sb2 = new StringBuilder(simpleName);
            do {
                sb2.append("[]");
                i10--;
            } while (i10 > 0);
            simpleName = sb2.toString();
        }
        if (simpleName == null) {
            return "[null]";
        }
        StringBuilder sb3 = new StringBuilder(simpleName.length() + 2);
        sb3.append('`');
        sb3.append(simpleName);
        sb3.append('`');
        return sb3.toString();
    }

    public static Class<?> p(Class<?> cls) {
        if (cls.isPrimitive()) {
            return cls;
        }
        if (cls == Integer.class) {
            return Integer.TYPE;
        }
        if (cls == Long.class) {
            return Long.TYPE;
        }
        if (cls == Boolean.class) {
            return Boolean.TYPE;
        }
        if (cls == Double.class) {
            return Double.TYPE;
        }
        if (cls == Float.class) {
            return Float.TYPE;
        }
        if (cls == Byte.class) {
            return Byte.TYPE;
        }
        if (cls == Short.class) {
            return Short.TYPE;
        }
        if (cls == Character.class) {
            return Character.TYPE;
        }
        return null;
    }

    public static void q(Throwable th2) {
        if (th2 instanceof RuntimeException) {
            throw ((RuntimeException) th2);
        }
    }

    public static void r(Class cls, U u9, String str) {
        if (u9.getClass() != cls) {
            throw new IllegalStateException(B.a(A6.m.b("Sub-class ", u9.getClass().getName(), " (of class ", cls.getName(), ") must override method '"), str, "'"));
        }
    }
}
