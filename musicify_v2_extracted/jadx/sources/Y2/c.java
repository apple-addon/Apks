package Y2;

import java.util.Map;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f26603a;

        public a(String str) {
            this.f26603a = str;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return l.c(this.f26603a, ((a) obj).f26603a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f26603a.hashCode();
        }

        public final String toString() {
            return this.f26603a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> {
        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            bVar.getClass();
            bVar.getClass();
            return true;
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            throw null;
        }
    }

    public abstract Map<a<? extends Object>, Object> a();
}
