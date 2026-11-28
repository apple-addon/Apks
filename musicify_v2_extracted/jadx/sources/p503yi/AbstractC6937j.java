package p503yi;

import com.apple.android.music.library3.librarypin.o;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.n;
import p042bi.v;
import p242la.C5335f0;

/* JADX INFO: renamed from: yi.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6937j {

    /* JADX INFO: renamed from: yi.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC6937j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Method> f85742a;

        /* JADX INFO: renamed from: yi.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0911a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t9, T t10) {
                return o.g(((Method) t9).getName(), ((Method) t10).getName());
            }
        }

        public a(Class<?> jClass) {
            l.g(jClass, "jClass");
            Object[] declaredMethods = jClass.getDeclaredMethods();
            l.f(declaredMethods, "getDeclaredMethods(...)");
            C0911a c0911a = new C0911a();
            if (declaredMethods.length != 0) {
                declaredMethods = Arrays.copyOf(declaredMethods, declaredMethods.length);
                l.f(declaredMethods, "copyOf(...)");
                C5335f0.H(declaredMethods, c0911a);
            }
            this.f85742a = C5335f0.d(declaredMethods);
        }

        @Override // p503yi.AbstractC6937j
        public final String a() {
            return v.j0(this.f85742a, "", "<init>(", ")V", C6936i.f85740a, 24);
        }
    }

    /* JADX INFO: renamed from: yi.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC6937j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Constructor<?> f85743a;

        public b(Constructor<?> constructor) {
            l.g(constructor, "constructor");
            this.f85743a = constructor;
        }

        @Override // p503yi.AbstractC6937j
        public final String a() {
            Class<?>[] parameterTypes = this.f85743a.getParameterTypes();
            l.f(parameterTypes, "getParameterTypes(...)");
            return n.b0(parameterTypes, "", "<init>(", ")V", C6938k.f85752b, 24);
        }
    }

    /* JADX INFO: renamed from: yi.j$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC6937j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f85744a;

        public c(Method method) {
            l.g(method, "method");
            this.f85744a = method;
        }

        @Override // p503yi.AbstractC6937j
        public final String a() {
            return D0.n.b(this.f85744a);
        }
    }

    /* JADX INFO: renamed from: yi.j$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC6937j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final cj.d.b f85745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f85746b;

        public d(cj.d.b bVar) {
            this.f85745a = bVar;
            this.f85746b = bVar.a();
        }

        @Override // p503yi.AbstractC6937j
        public final String a() {
            return this.f85746b;
        }
    }

    /* JADX INFO: renamed from: yi.j$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC6937j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final cj.d.b f85747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f85748b;

        public e(cj.d.b bVar) {
            this.f85747a = bVar;
            this.f85748b = bVar.a();
        }

        @Override // p503yi.AbstractC6937j
        public final String a() {
            return this.f85748b;
        }
    }

    public abstract String a();
}
