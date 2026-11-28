package sh;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import th.InterfaceC23356n;

/* JADX INFO: renamed from: sh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23205a {

    /* JADX INFO: renamed from: a */
    public static final List<d> f77434a = Arrays.asList(new a(), new b(), new c());

    /* JADX INFO: renamed from: sh.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements d {
        @Override // sh.C23205a.d
        /* JADX INFO: renamed from: a */
        public final ClassLoader mo29500a() {
            return Thread.currentThread().getContextClassLoader();
        }
    }

    /* JADX INFO: renamed from: sh.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements d {
        @Override // sh.C23205a.d
        /* JADX INFO: renamed from: a */
        public final ClassLoader mo29500a() {
            return C23205a.class.getClassLoader();
        }
    }

    /* JADX INFO: renamed from: sh.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements d {
        @Override // sh.C23205a.d
        /* JADX INFO: renamed from: a */
        public final ClassLoader mo29500a() {
            return ClassLoader.getSystemClassLoader();
        }
    }

    /* JADX INFO: renamed from: sh.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        /* JADX INFO: renamed from: a */
        ClassLoader mo29500a();
    }

    /* JADX INFO: renamed from: a */
    public static Object m29499a() {
        Iterator<d> it = f77434a.iterator();
        while (it.hasNext()) {
            ServiceLoader serviceLoaderLoad = ServiceLoader.load(InterfaceC23356n.class, it.next().mo29500a());
            Object next = serviceLoaderLoad.iterator().hasNext() ? serviceLoaderLoad.iterator().next() : null;
            if (next != null) {
                return next;
            }
        }
        throw new C23206b("Unable to find an implementation for " + InterfaceC23356n.class + " using java.util.ServiceLoader. Ensure you include a backing implementation .jar in the classpath, for example jjwt-impl.jar, or your own .jar for custom implementations.");
    }
}
