package androidx.lifecycle;

import android.app.Application;
import bi.C10075n;
import bi.C10076o;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p163Hd.C1938a;

/* JADX INFO: renamed from: androidx.lifecycle.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9153X {

    /* JADX INFO: renamed from: a */
    public static final List<Class<?>> f31977a = C10076o.m14390t(Application.class, SavedStateHandle.class);

    /* JADX INFO: renamed from: b */
    public static final List<Class<?>> f31978b = C0354c.m568l(SavedStateHandle.class);

    /* JADX INFO: renamed from: a */
    public static final Constructor m12805a(List signature, Class cls) {
        C19981l.m26525g(signature, "signature");
        Constructor<?>[] constructors = cls.getConstructors();
        C19981l.m26524f(constructors, "getConstructors(...)");
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            C19981l.m26524f(parameterTypes, "getParameterTypes(...)");
            List listM14379m0 = C10075n.m14379m0(parameterTypes);
            if (signature.equals(listM14379m0)) {
                return constructor;
            }
            if (signature.size() == listM14379m0.size() && listM14379m0.containsAll(signature)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + signature);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final <T extends AbstractC9159b0> T m12806b(Class<T> cls, Constructor<T> constructor, Object... objArr) {
        try {
            return constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(C1938a.m3233c(cls, "Failed to access "), e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(C1938a.m3233c(cls, "An exception happened in constructor of "), e12.getCause());
        }
    }
}
