package p493y7;

import D7.s;
import G4.I;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface H {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements H {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s f84924a;

        public a(s sVar) {
            this.f84924a = sVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && l.c(this.f84924a, ((a) obj).f84924a);
        }

        public final int hashCode() {
            return this.f84924a.f2744c.hashCode();
        }

        public final String toString() {
            return "ContextualMenuClick(rowId=" + this.f84924a + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements H {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<s> f84925a;

        public b(List<s> rowIds) {
            l.g(rowIds, "rowIds");
            this.f84925a = rowIds;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && l.c(this.f84925a, ((b) obj).f84925a);
        }

        public final int hashCode() {
            return this.f84925a.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("HeaderClick(rowIds="), this.f84925a, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements H {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f84926a = new c();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public final int hashCode() {
            return 2125467630;
        }

        public final String toString() {
            return "ShowCompleteAlbum";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements H {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s f84927a;

        public d(s sVar) {
            this.f84927a = sVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && l.c(this.f84927a, ((d) obj).f84927a);
        }

        public final int hashCode() {
            return this.f84927a.f2744c.hashCode();
        }

        public final String toString() {
            return "TrackClick(rowId=" + this.f84927a + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements H {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s f84928a;

        public e(s sVar) {
            this.f84928a = sVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && l.c(this.f84928a, ((e) obj).f84928a);
        }

        public final int hashCode() {
            return this.f84928a.f2744c.hashCode();
        }

        public final String toString() {
            return "TrackLongClick(rowId=" + this.f84928a + ")";
        }
    }
}
