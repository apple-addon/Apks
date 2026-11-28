package p708j6;

/* JADX INFO: renamed from: j6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC19315a {

    /* JADX INFO: renamed from: j6.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19315a {

        /* JADX INFO: renamed from: a */
        public final int f61790a;

        public a(int i10) {
            this.f61790a = i10;
            if (i10 <= 0) {
                throw new IllegalArgumentException("px must be > 0.");
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                return this.f61790a == ((a) obj).f61790a;
            }
            return false;
        }

        public final int hashCode() {
            return this.f61790a;
        }

        public final String toString() {
            return String.valueOf(this.f61790a);
        }
    }

    /* JADX INFO: renamed from: j6.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19315a {

        /* JADX INFO: renamed from: a */
        public static final b f61791a = new b();

        public final String toString() {
            return "Dimension.Undefined";
        }
    }
}
