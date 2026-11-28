package G5;

import Ba.A;
import Ba.J;
import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClassLoader f5035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F5.d f5036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E5.b f5037c;

    public g(ClassLoader classLoader, F5.d dVar) {
        this.f5035a = classLoader;
        this.f5036b = dVar;
        this.f5037c = new E5.b(classLoader);
    }

    public static final boolean e(g gVar) throws NoSuchMethodException, ClassNotFoundException {
        Class<?> clsB = gVar.b();
        Method method = clsB.getMethod("addWindowLayoutInfoListener", Context.class, Consumer.class);
        Method method2 = clsB.getMethod("removeWindowLayoutInfoListener", Consumer.class);
        kotlin.jvm.internal.l.d(method);
        if (!Modifier.isPublic(method.getModifiers())) {
            return false;
        }
        kotlin.jvm.internal.l.d(method2);
        return Modifier.isPublic(method2.getModifiers());
    }

    public final WindowLayoutComponent a() {
        E5.b bVar = this.f5037c;
        bVar.getClass();
        boolean zD = false;
        try {
            kotlin.jvm.internal.l.f(((ClassLoader) bVar.f3194a).loadClass("androidx.window.extensions.WindowExtensionsProvider"), "loadClass(...)");
            if (D1.c.x("WindowExtensionsProvider#getWindowExtensions is not valid", new E5.a(bVar, 0)) && D1.c.x("WindowExtensions#getWindowLayoutComponent is not valid", new Aa.e(this, 1)) && D1.c.x("FoldingFeature class is not valid", new Aa.f(this, 1))) {
                F5.f.f3888a.getClass();
                int iA = F5.f.a();
                if (iA >= 1) {
                    if (iA == 1) {
                        zD = c();
                    } else if (iA < 5) {
                        zD = d();
                    } else if (d() && D1.c.x("DisplayFoldFeature is not valid", new d(this, 0)) && D1.c.x("SupportedWindowFeatures is not valid", new A(this, 1)) && D1.c.x("WindowLayoutComponent#getSupportedWindowFeatures is not valid", new e(this, 0))) {
                        zD = true;
                    }
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        if (!zD) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused2) {
            return null;
        }
    }

    public final Class<?> b() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f5035a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
        kotlin.jvm.internal.l.f(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }

    public final boolean c() {
        return D1.c.x("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new f(this, 0));
    }

    public final boolean d() {
        if (!c()) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder("WindowLayoutComponent#addWindowLayoutInfoListener(");
        sb2.append(Context.class.getName());
        sb2.append(", androidx.window.extensions.core.util.function.Consumer) is not valid");
        return D1.c.x(sb2.toString(), new J(this, 1));
    }
}
