package p386sh;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import p406th.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<d> f75700a = Arrays.asList(new C0825a(), new b(), new c());

    /* JADX INFO: renamed from: sh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0825a implements d {
        @Override // sh.a.d
        public final ClassLoader a() {
            return Thread.currentThread().getContextClassLoader();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements d {
        @Override // sh.a.d
        public final ClassLoader a() {
            return a.class.getClassLoader();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements d {
        @Override // sh.a.d
        public final ClassLoader a() {
            return ClassLoader.getSystemClassLoader();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        ClassLoader a();
    }

    public static Object a() {
        Iterator<d> it = f75700a.iterator();
        while (it.hasNext()) {
            ServiceLoader serviceLoaderLoad = ServiceLoader.load(n.class, it.next().a());
            Object next = serviceLoaderLoad.iterator().hasNext() ? serviceLoaderLoad.iterator().next() : null;
            if (next != null) {
                return next;
            }
        }
        throw new p386sh.b("Unable to find an implementation for " + n.class + " using java.util.ServiceLoader. Ensure you include a backing implementation .jar in the classpath, for example jjwt-impl.jar, or your own .jar for custom implementations.");
    }
}
