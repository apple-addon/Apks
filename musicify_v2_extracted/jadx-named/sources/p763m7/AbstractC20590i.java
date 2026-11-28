package p763m7;

/* JADX INFO: renamed from: m7.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC20590i {

    /* JADX INFO: renamed from: m7.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC20590i {

        /* JADX INFO: renamed from: a */
        public final float f66809a = 0.28f;

        @Override // p763m7.AbstractC20590i
        /* JADX INFO: renamed from: a */
        public final float mo27138a(float f10) {
            return (float) Math.pow(f10, this.f66809a);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Float.compare(this.f66809a, ((b) obj).f66809a) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f66809a);
        }

        public final String toString() {
            return "PowerEase(exponent=" + this.f66809a + ")";
        }
    }

    /* JADX INFO: renamed from: m7.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC20590i {

        /* JADX INFO: renamed from: a */
        public static final c f66810a = new c();

        @Override // p763m7.AbstractC20590i
        /* JADX INFO: renamed from: a */
        public final float mo27138a(float f10) {
            return 1.0f - ((float) Math.pow(1.0f - f10, 2));
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public final int hashCode() {
            return -1719176609;
        }

        public final String toString() {
            return "QuadraticEaseOut";
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract float mo27138a(float f10);

    /* JADX INFO: renamed from: m7.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC20590i {

        /* JADX INFO: renamed from: a */
        public static final a f66808a = new a();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public final int hashCode() {
            return -271698948;
        }

        public final String toString() {
            return "Linear";
        }

        @Override // p763m7.AbstractC20590i
        /* JADX INFO: renamed from: a */
        public final float mo27138a(float f10) {
            return f10;
        }
    }
}
