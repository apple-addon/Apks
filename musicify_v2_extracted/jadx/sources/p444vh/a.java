package p444vh;

import F9.j;
import java.lang.reflect.GenericDeclaration;
import p411u1.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0857a f77880a = new C0857a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f77881b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f77882c = new c();

    /* JADX INFO: renamed from: vh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0857a extends d {
        @Override // vh.a.d
        public final ClassLoader a() throws Throwable {
            return Thread.currentThread().getContextClassLoader();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends d {
        @Override // vh.a.d
        public final ClassLoader a() throws Throwable {
            return a.class.getClassLoader();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends d {
        @Override // vh.a.d
        public final ClassLoader a() throws Throwable {
            return ClassLoader.getSystemClassLoader();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d {
        public abstract ClassLoader a() throws Throwable;
    }

    public static <T> Class<T> a(String str) throws p444vh.d {
        ClassLoader classLoaderA;
        GenericDeclaration genericDeclarationLoadClass;
        ClassLoader classLoaderA2;
        ClassLoader classLoaderA3;
        GenericDeclaration genericDeclarationLoadClass2 = null;
        try {
            classLoaderA = f77880a.a();
        } catch (Throwable unused) {
            classLoaderA = null;
        }
        if (classLoaderA != null) {
            try {
                genericDeclarationLoadClass = classLoaderA.loadClass(str);
            } catch (ClassNotFoundException unused2) {
                genericDeclarationLoadClass = null;
            }
        } else {
            genericDeclarationLoadClass = null;
        }
        if (genericDeclarationLoadClass == null) {
            try {
                classLoaderA3 = f77881b.a();
            } catch (Throwable unused3) {
                classLoaderA3 = null;
            }
            if (classLoaderA3 != null) {
                try {
                    genericDeclarationLoadClass = (Class<T>) classLoaderA3.loadClass(str);
                } catch (ClassNotFoundException unused4) {
                    genericDeclarationLoadClass = (Class<T>) null;
                }
            } else {
                genericDeclarationLoadClass = (Class<T>) null;
            }
        }
        if (genericDeclarationLoadClass == null) {
            try {
                classLoaderA2 = f77882c.a();
            } catch (Throwable unused5) {
                classLoaderA2 = null;
            }
            if (classLoaderA2 != null) {
                try {
                    genericDeclarationLoadClass2 = classLoaderA2.loadClass(str);
                } catch (ClassNotFoundException unused6) {
                }
            }
            genericDeclarationLoadClass = (Class<T>) genericDeclarationLoadClass2;
        }
        if (genericDeclarationLoadClass != null) {
            return (Class<T>) genericDeclarationLoadClass;
        }
        String strC = j.c("Unable to load class named [", str, "] from the thread context, current, or system/application ClassLoaders.  All heuristics have been exhausted.  Class could not be found.");
        if (str.startsWith("io.jsonwebtoken.impl")) {
            strC = A.c.d(strC, "  Have you remembered to include the jjwt-impl.jar in your runtime classpath?");
        }
        throw new p444vh.d(strC);
    }

    public static <T> T b(Class<T> cls) {
        try {
            return cls.newInstance();
        } catch (Exception e10) {
            throw new e("Unable to instantiate class [" + cls.getName() + "]", e10);
        }
    }
}
