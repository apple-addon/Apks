package p020ai;

import java.io.Serializable;
import kotlin.jvm.internal.l;
import p287ni.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@b
public final class q<T> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f29111a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f29112a;

        public a(Throwable exception) {
            l.g(exception, "exception");
            this.f29112a = exception;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return l.c(this.f29112a, ((a) obj).f29112a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f29112a.hashCode();
        }

        public final String toString() {
            return "Failure(" + this.f29112a + ')';
        }
    }

    public static final Throwable a(Object obj) {
        if (obj instanceof a) {
            return ((a) obj).f29112a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            return l.c(this.f29111a, ((q) obj).f29111a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f29111a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f29111a;
        if (obj instanceof a) {
            return ((a) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
