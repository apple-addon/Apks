package p296O2;

import bi.C10056H;
import java.util.Map;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: O2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4310e {

    /* JADX INFO: renamed from: O2.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {

        /* JADX INFO: renamed from: a */
        public final String f14605a;

        public a(String name) {
            C19981l.m26525g(name, "name");
            this.f14605a = name;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            return C19981l.m26521c(this.f14605a, ((a) obj).f14605a);
        }

        public final int hashCode() {
            return this.f14605a.hashCode();
        }

        public final String toString() {
            return this.f14605a;
        }
    }

    /* JADX INFO: renamed from: O2.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> {
    }

    /* JADX INFO: renamed from: a */
    public abstract Map<a<?>, Object> mo6532a();

    /* JADX INFO: renamed from: b */
    public abstract <T> boolean mo6533b(a<T> aVar);

    /* JADX INFO: renamed from: c */
    public abstract <T> T mo6534c(a<T> aVar);

    /* JADX INFO: renamed from: d */
    public final C4306a m6539d() {
        return new C4306a(C10056H.m14321B(mo6532a()), false);
    }

    /* JADX INFO: renamed from: e */
    public final C4306a m6540e() {
        return new C4306a(C10056H.m14321B(mo6532a()), true);
    }
}
