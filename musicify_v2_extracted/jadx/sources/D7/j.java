package D7;

import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface j {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<s> f2704b;

        public a(int i10, List<s> rowIds) {
            kotlin.jvm.internal.l.g(rowIds, "rowIds");
            this.f2703a = i10;
            this.f2704b = rowIds;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f2703a == aVar.f2703a && kotlin.jvm.internal.l.c(this.f2704b, aVar.f2704b);
        }

        public final int hashCode() {
            return this.f2704b.hashCode() + (Integer.hashCode(this.f2703a) * 31);
        }

        public final String toString() {
            return "Disc(number=" + this.f2703a + ", rowIds=" + this.f2704b + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D7.a f2705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<s> f2706b;

        public b(D7.a work, List<s> rowIds) {
            kotlin.jvm.internal.l.g(work, "work");
            kotlin.jvm.internal.l.g(rowIds, "rowIds");
            this.f2705a = work;
            this.f2706b = rowIds;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.l.c(this.f2705a, bVar.f2705a) && kotlin.jvm.internal.l.c(this.f2706b, bVar.f2706b);
        }

        public final int hashCode() {
            return this.f2706b.hashCode() + (this.f2705a.hashCode() * 31);
        }

        public final String toString() {
            return "Work(work=" + this.f2705a + ", rowIds=" + this.f2706b + ")";
        }
    }
}
