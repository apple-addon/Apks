package p127Fi;

import bi.C10084w;
import dj.C18164c;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Fi.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC1441g extends Iterable<InterfaceC1436b>, InterfaceC21665a {

    /* JADX INFO: renamed from: Fi.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final C25963a f4468a = new C25963a();

        /* JADX INFO: renamed from: Fi.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C25963a implements InterfaceC1441g {
            @Override // p127Fi.InterfaceC1441g
            /* JADX INFO: renamed from: c0 */
            public final boolean mo2478c0(C18164c c18164c) {
                return b.m2481b(this, c18164c);
            }

            @Override // p127Fi.InterfaceC1441g
            public final boolean isEmpty() {
                return true;
            }

            @Override // java.lang.Iterable
            public final Iterator<InterfaceC1436b> iterator() {
                return C10084w.f36818a;
            }

            public final String toString() {
                return "EMPTY";
            }

            @Override // p127Fi.InterfaceC1441g
            /* JADX INFO: renamed from: x */
            public final InterfaceC1436b mo2479x(C18164c fqName) {
                C19981l.m26525g(fqName, "fqName");
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: Fi.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static InterfaceC1436b m2480a(InterfaceC1441g interfaceC1441g, C18164c fqName) {
            InterfaceC1436b next;
            C19981l.m26525g(fqName, "fqName");
            Iterator<InterfaceC1436b> it = interfaceC1441g.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (C19981l.m26521c(next.mo2473c(), fqName)) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        /* JADX INFO: renamed from: b */
        public static boolean m2481b(InterfaceC1441g interfaceC1441g, C18164c fqName) {
            C19981l.m26525g(fqName, "fqName");
            return interfaceC1441g.mo2479x(fqName) != null;
        }
    }

    /* JADX INFO: renamed from: c0 */
    boolean mo2478c0(C18164c c18164c);

    boolean isEmpty();

    /* JADX INFO: renamed from: x */
    InterfaceC1436b mo2479x(C18164c c18164c);
}
