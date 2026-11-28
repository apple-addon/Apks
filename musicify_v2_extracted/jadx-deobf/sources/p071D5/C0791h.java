package p071D5;

import ae.C8504n;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import p982yk.C25503a;

/* JADX INFO: renamed from: D5.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0791h {

    /* JADX INFO: renamed from: D5.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C8504n f2670a = new C8504n(b.f2671a.getWebkitToCompatConverter());
    }

    /* JADX INFO: renamed from: D5.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final InterfaceC0792i f2671a;

        static {
            InterfaceC0792i c0788e;
            try {
                c0788e = new C0793j((WebViewProviderFactoryBoundaryInterface) C25503a.m31639a(WebViewProviderFactoryBoundaryInterface.class, C0791h.m1451a()));
            } catch (ClassNotFoundException unused) {
                c0788e = new C0788e();
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (NoSuchMethodException e11) {
                throw new RuntimeException(e11);
            } catch (InvocationTargetException e12) {
                throw new RuntimeException(e12);
            }
            f2671a = c0788e;
        }
    }

    /* JADX INFO: renamed from: a */
    public static InvocationHandler m1451a() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, C0785b.m1444b()).getDeclaredMethod("createWebViewProviderFactory", new Class[0]).invoke(null, new Object[0]);
    }
}
