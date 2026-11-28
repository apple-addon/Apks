package Fi;

import java.util.Iterator;
import p042bi.w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface g extends Iterable<Fi.b>, p328pi.a {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0051a f4448a = new C0051a();

        /* JADX INFO: renamed from: Fi.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0051a implements g {
            @Override // Fi.g
            public final boolean c0(p087dj.c cVar) {
                return b.b(this, cVar);
            }

            @Override // Fi.g
            public final boolean isEmpty() {
                return true;
            }

            @Override // java.lang.Iterable
            public final Iterator<Fi.b> iterator() {
                return w.f36257a;
            }

            public final String toString() {
                return "EMPTY";
            }

            @Override // Fi.g
            public final Fi.b x(p087dj.c fqName) {
                kotlin.jvm.internal.l.g(fqName, "fqName");
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static Fi.b a(g gVar, p087dj.c fqName) {
            Fi.b next;
            kotlin.jvm.internal.l.g(fqName, "fqName");
            Iterator<Fi.b> it = gVar.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (kotlin.jvm.internal.l.c(next.c(), fqName)) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        public static boolean b(g gVar, p087dj.c fqName) {
            kotlin.jvm.internal.l.g(fqName, "fqName");
            return gVar.x(fqName) != null;
        }
    }

    boolean c0(p087dj.c cVar);

    boolean isEmpty();

    Fi.b x(p087dj.c cVar);
}
