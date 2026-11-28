package p980yi;

import bi.C10075n;
import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p066D0.C0744n;
import p583cj.AbstractC10370d;

/* JADX INFO: renamed from: yi.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC25476j {

    /* JADX INFO: renamed from: yi.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25476j {

        /* JADX INFO: renamed from: a */
        public final List<Method> f87645a;

        /* JADX INFO: renamed from: yi.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26304a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t9, T t10) {
                return C13017o.m16732g(((Method) t9).getName(), ((Method) t10).getName());
            }
        }

        public a(Class<?> jClass) {
            C19981l.m26525g(jClass, "jClass");
            Object[] declaredMethods = jClass.getDeclaredMethods();
            C19981l.m26524f(declaredMethods, "getDeclaredMethods(...)");
            C26304a c26304a = new C26304a();
            if (declaredMethods.length != 0) {
                declaredMethods = Arrays.copyOf(declaredMethods, declaredMethods.length);
                C19981l.m26524f(declaredMethods, "copyOf(...)");
                C20236f0.m26717H(declaredMethods, c26304a);
            }
            this.f87645a = C20236f0.m26722d(declaredMethods);
        }

        @Override // p980yi.AbstractC25476j
        /* JADX INFO: renamed from: a */
        public final String mo31608a() {
            return C10083v.m14454j0(this.f87645a, "", "<init>(", ")V", C25474i.f87643a, 24);
        }
    }

    /* JADX INFO: renamed from: yi.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC25476j {

        /* JADX INFO: renamed from: a */
        public final Constructor<?> f87646a;

        public b(Constructor<?> constructor) {
            C19981l.m26525g(constructor, "constructor");
            this.f87646a = constructor;
        }

        @Override // p980yi.AbstractC25476j
        /* JADX INFO: renamed from: a */
        public final String mo31608a() {
            Class<?>[] parameterTypes = this.f87646a.getParameterTypes();
            C19981l.m26524f(parameterTypes, "getParameterTypes(...)");
            return C10075n.m14368b0(parameterTypes, "", "<init>(", ")V", C25478k.f87655b, 24);
        }
    }

    /* JADX INFO: renamed from: yi.j$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC25476j {

        /* JADX INFO: renamed from: a */
        public final Method f87647a;

        public c(Method method) {
            C19981l.m26525g(method, "method");
            this.f87647a = method;
        }

        @Override // p980yi.AbstractC25476j
        /* JADX INFO: renamed from: a */
        public final String mo31608a() {
            return C0744n.m1351b(this.f87647a);
        }
    }

    /* JADX INFO: renamed from: yi.j$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC25476j {

        /* JADX INFO: renamed from: a */
        public final AbstractC10370d.b f87648a;

        /* JADX INFO: renamed from: b */
        public final String f87649b;

        public d(AbstractC10370d.b bVar) {
            this.f87648a = bVar;
            this.f87649b = bVar.mo14859a();
        }

        @Override // p980yi.AbstractC25476j
        /* JADX INFO: renamed from: a */
        public final String mo31608a() {
            return this.f87649b;
        }
    }

    /* JADX INFO: renamed from: yi.j$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC25476j {

        /* JADX INFO: renamed from: a */
        public final AbstractC10370d.b f87650a;

        /* JADX INFO: renamed from: b */
        public final String f87651b;

        public e(AbstractC10370d.b bVar) {
            this.f87650a = bVar;
            this.f87651b = bVar.mo14859a();
        }

        @Override // p980yi.AbstractC25476j
        /* JADX INFO: renamed from: a */
        public final String mo31608a() {
            return this.f87651b;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo31608a();
}
