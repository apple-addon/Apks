package p198j6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: j6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0719a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f60219a;

        public C0719a(int i10) {
            this.f60219a = i10;
            if (i10 <= 0) {
                throw new IllegalArgumentException("px must be > 0.");
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof C0719a) {
                return this.f60219a == ((C0719a) obj).f60219a;
            }
            return false;
        }

        public final int hashCode() {
            return this.f60219a;
        }

        public final String toString() {
            return String.valueOf(this.f60219a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f60220a = new b();

        public final String toString() {
            return "Dimension.Undefined";
        }
    }
}
