package ai;

import java.io.Serializable;
import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;

/* JADX INFO: renamed from: ai.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC20884b
public final class C8540q<T> implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Object f29525a;

    /* JADX INFO: renamed from: ai.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Serializable {

        /* JADX INFO: renamed from: a */
        public final Throwable f29526a;

        public a(Throwable exception) {
            C19981l.m26525g(exception, "exception");
            this.f29526a = exception;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return C19981l.m26521c(this.f29526a, ((a) obj).f29526a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f29526a.hashCode();
        }

        public final String toString() {
            return "Failure(" + this.f29526a + ')';
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Throwable m11032a(Object obj) {
        if (obj instanceof a) {
            return ((a) obj).f29526a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8540q) {
            return C19981l.m26521c(this.f29525a, ((C8540q) obj).f29525a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f29525a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f29525a;
        if (obj instanceof a) {
            return ((a) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
