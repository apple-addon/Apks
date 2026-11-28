package p035Bd;

import com.fasterxml.jackson.core.C16305i;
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
import p006A6.C0087m;
import p195J3.C2446B;
import p798od.AbstractC21189g;
import p798od.AbstractC21194l;
import p818pd.C21632h;
import p818pd.InterfaceC21625a;
import p996zd.AbstractC25813U;

/* JADX INFO: renamed from: Bd.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0358g {

    /* JADX INFO: renamed from: a */
    public static final Annotation[] f1227a = new Annotation[0];

    /* JADX INFO: renamed from: b */
    public static final a[] f1228b = new a[0];

    /* JADX INFO: renamed from: c */
    public static final Iterator<?> f1229c = Collections.emptyIterator();

    /* JADX INFO: renamed from: Bd.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Constructor<?> f1230a;

        /* JADX INFO: renamed from: b */
        public Annotation[][] f1231b;

        /* JADX INFO: renamed from: c */
        public int f1232c = -1;

        public a(Constructor<?> constructor) {
            this.f1230a = constructor;
        }
    }

    /* JADX INFO: renamed from: Bd.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: c */
        public static final b f1233c = new b();

        /* JADX INFO: renamed from: a */
        public final Field f1234a = m595a(EnumSet.class);

        /* JADX INFO: renamed from: b */
        public final Field f1235b = m595a(EnumMap.class);

        /* JADX INFO: renamed from: a */
        public static Field m595a(Class cls) {
            Field field;
            Annotation[] annotationArr = C0358g.f1227a;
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

    /* JADX INFO: renamed from: a */
    public static void m577a(Class cls, Class cls2, ArrayList arrayList) {
        if (cls == cls2 || cls == null || cls == Object.class || arrayList.contains(cls)) {
            return;
        }
        arrayList.add(cls);
        for (Class<?> cls3 : cls.getInterfaces()) {
            m577a(cls3, cls2, arrayList);
        }
        m577a(cls.getSuperclass(), cls2, arrayList);
    }

    /* JADX INFO: renamed from: b */
    public static void m578b(AbstractC21189g abstractC21189g, ArrayList arrayList, boolean z10) {
        Class<?> cls;
        if (abstractC21189g == null || (cls = abstractC21189g.f69047b) == null || cls == Object.class) {
            return;
        }
        if (z10) {
            if (arrayList.contains(abstractC21189g)) {
                return;
            } else {
                arrayList.add(abstractC21189g);
            }
        }
        Iterator<AbstractC21189g> it = abstractC21189g.mo290n1().iterator();
        while (it.hasNext()) {
            m578b(it.next(), arrayList, true);
        }
        m578b(abstractC21189g.mo282r1(), arrayList, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static void m579c(Member member, boolean z10) {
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

    /* JADX INFO: renamed from: d */
    public static String m580d(Object obj) {
        return obj == null ? "[null]" : m591o(obj.getClass());
    }

    /* JADX INFO: renamed from: e */
    public static <T> T m581e(Class<T> cls, boolean z10) throws IllegalArgumentException {
        Constructor<T> declaredConstructor;
        try {
            declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (z10) {
                m579c(declaredConstructor, z10);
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
            m593q(e);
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
            m593q(e);
            if (e instanceof Error) {
                throw ((Error) e);
            }
            throw new IllegalArgumentException(str2, e);
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m582f(Throwable th2) {
        return th2 instanceof C16305i ? ((C16305i) th2).m20144a() : th2.getMessage();
    }

    /* JADX INFO: renamed from: g */
    public static Annotation[] m583g(Class<?> cls) {
        return m590n(cls) ? f1227a : cls.getDeclaredAnnotations();
    }

    /* JADX INFO: renamed from: h */
    public static Method[] m584h(Class<?> cls) {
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

    /* JADX INFO: renamed from: i */
    public static a[] m585i(Class<?> cls) {
        if (cls.isInterface() || m590n(cls)) {
            return f1228b;
        }
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        int length = declaredConstructors.length;
        a[] aVarArr = new a[length];
        for (int i10 = 0; i10 < length; i10++) {
            aVarArr[i10] = new a(declaredConstructors[i10]);
        }
        return aVarArr;
    }

    /* JADX INFO: renamed from: j */
    public static Class<?> m586j(Class<?> cls) {
        try {
            if ((!m590n(cls) && cls.getEnclosingMethod() != null) || Modifier.isStatic(cls.getModifiers()) || m590n(cls)) {
                return null;
            }
            return cls.getEnclosingClass();
        } catch (SecurityException unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m587k(Class cls, Object obj) {
        return obj != null && obj.getClass() == cls;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m588l(Class<?> cls) {
        return cls == Void.class || cls == Void.TYPE || cls == C21632h.class;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m589m(AbstractC21194l abstractC21194l) {
        return abstractC21194l == null || abstractC21194l.getClass().getAnnotation(InterfaceC21625a.class) != null;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m590n(Class<?> cls) {
        return cls == Object.class || cls.isPrimitive();
    }

    /* JADX INFO: renamed from: o */
    public static String m591o(Class<?> cls) {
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

    /* JADX INFO: renamed from: p */
    public static Class<?> m592p(Class<?> cls) {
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

    /* JADX INFO: renamed from: q */
    public static void m593q(Throwable th2) {
        if (th2 instanceof RuntimeException) {
            throw ((RuntimeException) th2);
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m594r(Class cls, AbstractC25813U abstractC25813U, String str) {
        if (abstractC25813U.getClass() != cls) {
            throw new IllegalStateException(C2446B.m3847a(C0087m.m226b("Sub-class ", abstractC25813U.getClass().getName(), " (of class ", cls.getName(), ") must override method '"), str, "'"));
        }
    }
}
