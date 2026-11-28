package p073D7;

import java.util.List;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: D7.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0804j {

    /* JADX INFO: renamed from: D7.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC0804j {

        /* JADX INFO: renamed from: a */
        public final int f2705a;

        /* JADX INFO: renamed from: b */
        public final List<C0813s> f2706b;

        public a(int i10, List<C0813s> rowIds) {
            C19981l.m26525g(rowIds, "rowIds");
            this.f2705a = i10;
            this.f2706b = rowIds;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f2705a == aVar.f2705a && C19981l.m26521c(this.f2706b, aVar.f2706b);
        }

        public final int hashCode() {
            return this.f2706b.hashCode() + (Integer.hashCode(this.f2705a) * 31);
        }

        public final String toString() {
            return "Disc(number=" + this.f2705a + ", rowIds=" + this.f2706b + ")";
        }
    }

    /* JADX INFO: renamed from: D7.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC0804j {

        /* JADX INFO: renamed from: a */
        public final C0795a f2707a;

        /* JADX INFO: renamed from: b */
        public final List<C0813s> f2708b;

        public b(C0795a work, List<C0813s> rowIds) {
            C19981l.m26525g(work, "work");
            C19981l.m26525g(rowIds, "rowIds");
            this.f2707a = work;
            this.f2708b = rowIds;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C19981l.m26521c(this.f2707a, bVar.f2707a) && C19981l.m26521c(this.f2708b, bVar.f2708b);
        }

        public final int hashCode() {
            return this.f2708b.hashCode() + (this.f2707a.hashCode() * 31);
        }

        public final String toString() {
            return "Work(work=" + this.f2707a + ", rowIds=" + this.f2708b + ")";
        }
    }
}
