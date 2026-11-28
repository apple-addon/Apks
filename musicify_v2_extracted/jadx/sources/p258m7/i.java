package p258m7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f65157a = 0.28f;

        @Override // p258m7.i
        public final float a(float f10) {
            return (float) Math.pow(f10, this.f65157a);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Float.compare(this.f65157a, ((b) obj).f65157a) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f65157a);
        }

        public final String toString() {
            return "PowerEase(exponent=" + this.f65157a + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f65158a = new c();

        @Override // p258m7.i
        public final float a(float f10) {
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

    public abstract float a(float f10);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f65156a = new a();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public final int hashCode() {
            return -271698948;
        }

        public final String toString() {
            return "Linear";
        }

        @Override // p258m7.i
        public final float a(float f10) {
            return f10;
        }
    }
}
