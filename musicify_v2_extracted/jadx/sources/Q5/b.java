package Q5;

import J3.C1366x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f15658a = new a();
    }

    /* JADX INFO: renamed from: Q5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0167b extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f15659a;

        public C0167b(int i10) {
            this.f15659a = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0167b) && this.f15659a == ((C0167b) obj).f15659a;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f15659a);
        }

        public final String toString() {
            return C1366x.d(new StringBuilder("ConstraintsNotMet(reason="), this.f15659a, ')');
        }
    }
}
