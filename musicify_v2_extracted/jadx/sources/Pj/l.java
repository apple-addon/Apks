package Pj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p287ni.b
public final class l<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f15545b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15546a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f15547a;

        public a(Throwable th2) {
            this.f15547a = th2;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return kotlin.jvm.internal.l.c(this.f15547a, ((a) obj).f15547a);
            }
            return false;
        }

        public final int hashCode() {
            Throwable th2 = this.f15547a;
            if (th2 != null) {
                return th2.hashCode();
            }
            return 0;
        }

        @Override // Pj.l.b
        public final String toString() {
            return "Closed(" + this.f15547a + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public String toString() {
            return "Failed";
        }
    }

    public static final Throwable a(Object obj) {
        a aVar = obj instanceof a ? (a) obj : null;
        if (aVar != null) {
            return aVar.f15547a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final T b(Object obj) {
        if (obj instanceof b) {
            return null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return kotlin.jvm.internal.l.c(this.f15546a, ((l) obj).f15546a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f15546a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f15546a;
        if (obj instanceof a) {
            return ((a) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
