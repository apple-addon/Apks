package p917vh;

import java.lang.reflect.GenericDeclaration;
import p000A.C0002c;
import p118F9.C1364j;
import p888u1.C23400e;

/* JADX INFO: renamed from: vh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23808a {

    /* JADX INFO: renamed from: a */
    public static final a f79644a = new a();

    /* JADX INFO: renamed from: b */
    public static final b f79645b = new b();

    /* JADX INFO: renamed from: c */
    public static final c f79646c = new c();

    /* JADX INFO: renamed from: vh.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends d {
        @Override // p917vh.C23808a.d
        /* JADX INFO: renamed from: a */
        public final ClassLoader mo30173a() throws Throwable {
            return Thread.currentThread().getContextClassLoader();
        }
    }

    /* JADX INFO: renamed from: vh.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends d {
        @Override // p917vh.C23808a.d
        /* JADX INFO: renamed from: a */
        public final ClassLoader mo30173a() throws Throwable {
            return C23808a.class.getClassLoader();
        }
    }

    /* JADX INFO: renamed from: vh.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends d {
        @Override // p917vh.C23808a.d
        /* JADX INFO: renamed from: a */
        public final ClassLoader mo30173a() throws Throwable {
            return ClassLoader.getSystemClassLoader();
        }
    }

    /* JADX INFO: renamed from: vh.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d {
        /* JADX INFO: renamed from: a */
        public abstract ClassLoader mo30173a() throws Throwable;
    }

    /* JADX INFO: renamed from: a */
    public static <T> Class<T> m30171a(String str) throws C23811d {
        ClassLoader classLoaderMo30173a;
        GenericDeclaration genericDeclarationLoadClass;
        ClassLoader classLoaderMo30173a2;
        ClassLoader classLoaderMo30173a3;
        GenericDeclaration genericDeclarationLoadClass2 = null;
        try {
            classLoaderMo30173a = f79644a.mo30173a();
        } catch (Throwable unused) {
            classLoaderMo30173a = null;
        }
        if (classLoaderMo30173a != null) {
            try {
                genericDeclarationLoadClass = classLoaderMo30173a.loadClass(str);
            } catch (ClassNotFoundException unused2) {
                genericDeclarationLoadClass = null;
            }
        } else {
            genericDeclarationLoadClass = null;
        }
        if (genericDeclarationLoadClass == null) {
            try {
                classLoaderMo30173a3 = f79645b.mo30173a();
            } catch (Throwable unused3) {
                classLoaderMo30173a3 = null;
            }
            if (classLoaderMo30173a3 != null) {
                try {
                    genericDeclarationLoadClass = (Class<T>) classLoaderMo30173a3.loadClass(str);
                } catch (ClassNotFoundException unused4) {
                    genericDeclarationLoadClass = (Class<T>) null;
                }
            } else {
                genericDeclarationLoadClass = (Class<T>) null;
            }
        }
        if (genericDeclarationLoadClass == null) {
            try {
                classLoaderMo30173a2 = f79646c.mo30173a();
            } catch (Throwable unused5) {
                classLoaderMo30173a2 = null;
            }
            if (classLoaderMo30173a2 != null) {
                try {
                    genericDeclarationLoadClass2 = classLoaderMo30173a2.loadClass(str);
                } catch (ClassNotFoundException unused6) {
                }
            }
            genericDeclarationLoadClass = (Class<T>) genericDeclarationLoadClass2;
        }
        if (genericDeclarationLoadClass != null) {
            return (Class<T>) genericDeclarationLoadClass;
        }
        String strM2297c = C1364j.m2297c("Unable to load class named [", str, "] from the thread context, current, or system/application ClassLoaders.  All heuristics have been exhausted.  Class could not be found.");
        if (str.startsWith("io.jsonwebtoken.impl")) {
            strM2297c = C0002c.m10d(strM2297c, "  Have you remembered to include the jjwt-impl.jar in your runtime classpath?");
        }
        throw new C23811d(strM2297c);
    }

    /* JADX INFO: renamed from: b */
    public static <T> T m30172b(Class<T> cls) {
        try {
            return cls.newInstance();
        } catch (Exception e10) {
            throw new C23400e("Unable to instantiate class [" + cls.getName() + "]", e10);
        }
    }
}
