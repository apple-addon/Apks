package O2;

import java.util.Map;
import kotlin.jvm.internal.l;
import p042bi.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f14422a;

        public a(String name) {
            l.g(name, "name");
            this.f14422a = name;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            return l.c(this.f14422a, ((a) obj).f14422a);
        }

        public final int hashCode() {
            return this.f14422a.hashCode();
        }

        public final String toString() {
            return this.f14422a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> {
    }

    public abstract Map<a<?>, Object> a();

    public abstract <T> boolean b(a<T> aVar);

    public abstract <T> T c(a<T> aVar);

    public final O2.a d() {
        return new O2.a(H.B(a()), false);
    }

    public final O2.a e() {
        return new O2.a(H.B(a()), true);
    }
}
