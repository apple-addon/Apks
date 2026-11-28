package p970y7;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p073D7.C0813s;
import p134G4.C1513I;

/* JADX INFO: renamed from: y7.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC25297H {

    /* JADX INFO: renamed from: y7.H$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC25297H {

        /* JADX INFO: renamed from: a */
        public final C0813s f86811a;

        public a(C0813s c0813s) {
            this.f86811a = c0813s;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f86811a, ((a) obj).f86811a);
        }

        public final int hashCode() {
            return this.f86811a.f2746c.hashCode();
        }

        public final String toString() {
            return "ContextualMenuClick(rowId=" + this.f86811a + ")";
        }
    }

    /* JADX INFO: renamed from: y7.H$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC25297H {

        /* JADX INFO: renamed from: a */
        public final List<C0813s> f86812a;

        public b(List<C0813s> rowIds) {
            C19981l.m26525g(rowIds, "rowIds");
            this.f86812a = rowIds;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C19981l.m26521c(this.f86812a, ((b) obj).f86812a);
        }

        public final int hashCode() {
            return this.f86812a.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("HeaderClick(rowIds="), this.f86812a, ")");
        }
    }

    /* JADX INFO: renamed from: y7.H$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC25297H {

        /* JADX INFO: renamed from: a */
        public static final c f86813a = new c();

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

    /* JADX INFO: renamed from: y7.H$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC25297H {

        /* JADX INFO: renamed from: a */
        public final C0813s f86814a;

        public d(C0813s c0813s) {
            this.f86814a = c0813s;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && C19981l.m26521c(this.f86814a, ((d) obj).f86814a);
        }

        public final int hashCode() {
            return this.f86814a.f2746c.hashCode();
        }

        public final String toString() {
            return "TrackClick(rowId=" + this.f86814a + ")";
        }
    }

    /* JADX INFO: renamed from: y7.H$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC25297H {

        /* JADX INFO: renamed from: a */
        public final C0813s f86815a;

        public e(C0813s c0813s) {
            this.f86815a = c0813s;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && C19981l.m26521c(this.f86815a, ((e) obj).f86815a);
        }

        public final int hashCode() {
            return this.f86815a.f2746c.hashCode();
        }

        public final String toString() {
            return "TrackLongClick(rowId=" + this.f86815a + ")";
        }
    }
}
