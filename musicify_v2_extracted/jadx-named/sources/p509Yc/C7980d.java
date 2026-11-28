package p509Yc;

import java.lang.reflect.InvocationTargetException;
import p134G4.C1505A;
import p163Hd.C1938a;

/* JADX INFO: renamed from: Yc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C7980d {
    /* JADX INFO: renamed from: a */
    public static InterfaceC7978b m10426a(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                Object objNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                if (objNewInstance instanceof InterfaceC7978b) {
                    return (InterfaceC7978b) objNewInstance;
                }
                throw new RuntimeException(C1505A.m2595b(objNewInstance, "Expected instanceof GlideModule, but found: "));
            } catch (IllegalAccessException e10) {
                m10427b(cls, e10);
                throw null;
            } catch (InstantiationException e11) {
                m10427b(cls, e11);
                throw null;
            } catch (NoSuchMethodException e12) {
                m10427b(cls, e12);
                throw null;
            } catch (InvocationTargetException e13) {
                m10427b(cls, e13);
                throw null;
            }
        } catch (ClassNotFoundException e14) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e14);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m10427b(Class cls, ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException(C1938a.m3233c(cls, "Unable to instantiate GlideModule implementation for "), reflectiveOperationException);
    }
}
