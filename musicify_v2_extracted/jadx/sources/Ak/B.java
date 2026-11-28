package Ak;

import android.annotation.TargetApi;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class B {

    /* JADX INFO: compiled from: MusicApp */
    @TargetApi(24)
    @IgnoreJRERequirement
    public static final class a extends B {
        @Override // Ak.B
        public final Object b(Method method, Object obj, Object[] objArr) throws Throwable {
            return m.a(method, obj, objArr);
        }

        @Override // Ak.B
        public final boolean c(Method method) {
            return method.isDefault();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @IgnoreJRERequirement
    public static class b extends B {
        @Override // Ak.B
        public final String a(Method method, int i10) {
            Parameter parameter = method.getParameters()[i10];
            if (!parameter.isNamePresent()) {
                return super.a(method, i10);
            }
            return "parameter '" + parameter.getName() + '\'';
        }

        @Override // Ak.B
        public final Object b(Method method, Object obj, Object[] objArr) throws Throwable {
            return m.a(method, obj, objArr);
        }

        @Override // Ak.B
        public final boolean c(Method method) {
            return method.isDefault();
        }
    }

    public String a(Method method, int i10) {
        return "parameter #" + (i10 + 1);
    }

    public Object b(Method method, Object obj, Object[] objArr) throws Throwable {
        throw new AssertionError();
    }

    public boolean c(Method method) {
        return false;
    }
}
