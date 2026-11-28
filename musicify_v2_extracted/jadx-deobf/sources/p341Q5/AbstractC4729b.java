package p341Q5;

import p195J3.C2533x;

/* JADX INFO: renamed from: Q5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4729b {

    /* JADX INFO: renamed from: Q5.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4729b {

        /* JADX INFO: renamed from: a */
        public static final a f15854a = new a();
    }

    /* JADX INFO: renamed from: Q5.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC4729b {

        /* JADX INFO: renamed from: a */
        public final int f15855a;

        public b(int i10) {
            this.f15855a = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.f15855a == ((b) obj).f15855a;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f15855a);
        }

        public final String toString() {
            return C2533x.m4043d(new StringBuilder("ConstraintsNotMet(reason="), this.f15855a, ')');
        }
    }
}
