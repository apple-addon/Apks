package p020Ak;

import android.annotation.TargetApi;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: renamed from: Ak.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C0173B {

    /* JADX INFO: renamed from: Ak.B$a */
    /* JADX INFO: compiled from: MusicApp */
    @TargetApi(24)
    @IgnoreJRERequirement
    public static final class a extends C0173B {
        @Override // p020Ak.C0173B
        /* JADX INFO: renamed from: b */
        public final Object mo339b(Method method, Object obj, Object[] objArr) throws Throwable {
            return C0195m.m383a(method, obj, objArr);
        }

        @Override // p020Ak.C0173B
        /* JADX INFO: renamed from: c */
        public final boolean mo340c(Method method) {
            return method.isDefault();
        }
    }

    /* JADX INFO: renamed from: Ak.B$b */
    /* JADX INFO: compiled from: MusicApp */
    @IgnoreJRERequirement
    public static class b extends C0173B {
        @Override // p020Ak.C0173B
        /* JADX INFO: renamed from: a */
        public final String mo338a(Method method, int i10) {
            Parameter parameter = method.getParameters()[i10];
            if (!parameter.isNamePresent()) {
                return super.mo338a(method, i10);
            }
            return "parameter '" + parameter.getName() + '\'';
        }

        @Override // p020Ak.C0173B
        /* JADX INFO: renamed from: b */
        public final Object mo339b(Method method, Object obj, Object[] objArr) throws Throwable {
            return C0195m.m383a(method, obj, objArr);
        }

        @Override // p020Ak.C0173B
        /* JADX INFO: renamed from: c */
        public final boolean mo340c(Method method) {
            return method.isDefault();
        }
    }

    /* JADX INFO: renamed from: a */
    public String mo338a(Method method, int i10) {
        return "parameter #" + (i10 + 1);
    }

    /* JADX INFO: renamed from: b */
    public Object mo339b(Method method, Object obj, Object[] objArr) throws Throwable {
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: c */
    public boolean mo340c(Method method) {
        return false;
    }
}
