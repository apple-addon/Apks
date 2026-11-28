package p135G5;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0099e;
import p010Aa.C0100f;
import p032Ba.C0278A;
import p032Ba.C0287J;
import p067D1.C0748c;
import p093E5.C0999a;
import p093E5.C1000b;
import p114F5.C1282d;
import p114F5.C1284f;

/* JADX INFO: renamed from: G5.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1551g {

    /* JADX INFO: renamed from: a */
    public final ClassLoader f5073a;

    /* JADX INFO: renamed from: b */
    public final C1282d f5074b;

    /* JADX INFO: renamed from: c */
    public final C1000b f5075c;

    public C1551g(ClassLoader classLoader, C1282d c1282d) {
        this.f5073a = classLoader;
        this.f5074b = c1282d;
        this.f5075c = new C1000b(classLoader);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m2659e(C1551g c1551g) throws NoSuchMethodException, ClassNotFoundException {
        Class<?> clsM2661b = c1551g.m2661b();
        Method method = clsM2661b.getMethod("addWindowLayoutInfoListener", Context.class, Consumer.class);
        Method method2 = clsM2661b.getMethod("removeWindowLayoutInfoListener", Consumer.class);
        C19981l.m26522d(method);
        if (!Modifier.isPublic(method.getModifiers())) {
            return false;
        }
        C19981l.m26522d(method2);
        return Modifier.isPublic(method2.getModifiers());
    }

    /* JADX INFO: renamed from: a */
    public final WindowLayoutComponent m2660a() {
        C1000b c1000b = this.f5075c;
        c1000b.getClass();
        boolean zM2663d = false;
        try {
            C19981l.m26524f(((ClassLoader) c1000b.f3199a).loadClass("androidx.window.extensions.WindowExtensionsProvider"), "loadClass(...)");
            if (C0748c.m1383x("WindowExtensionsProvider#getWindowExtensions is not valid", new C0999a(c1000b, 0)) && C0748c.m1383x("WindowExtensions#getWindowLayoutComponent is not valid", new C0099e(this, 1)) && C0748c.m1383x("FoldingFeature class is not valid", new C0100f(this, 1))) {
                C1284f.f3901a.getClass();
                int iM2243a = C1284f.m2243a();
                if (iM2243a >= 1) {
                    if (iM2243a == 1) {
                        zM2663d = m2662c();
                    } else if (iM2243a < 5) {
                        zM2663d = m2663d();
                    } else if (m2663d() && C0748c.m1383x("DisplayFoldFeature is not valid", new C1548d(this, 0)) && C0748c.m1383x("SupportedWindowFeatures is not valid", new C0278A(this, 1)) && C0748c.m1383x("WindowLayoutComponent#getSupportedWindowFeatures is not valid", new C1549e(this, 0))) {
                        zM2663d = true;
                    }
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        if (!zM2663d) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Class<?> m2661b() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f5073a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
        C19981l.m26524f(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m2662c() {
        return C0748c.m1383x("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new C1550f(this, 0));
    }

    /* JADX INFO: renamed from: d */
    public final boolean m2663d() {
        if (!m2662c()) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder("WindowLayoutComponent#addWindowLayoutInfoListener(");
        sb2.append(Context.class.getName());
        sb2.append(", androidx.window.extensions.core.util.function.Consumer) is not valid");
        return C0748c.m1383x(sb2.toString(), new C0287J(this, 1));
    }
}
