package p970y7;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: y7.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC25295F {

    /* JADX INFO: renamed from: y7.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC25295F {

        /* JADX INFO: renamed from: a */
        public final boolean f86790a;

        /* JADX INFO: renamed from: b */
        public final C25327u f86791b;

        public a(boolean z10) {
            C25327u c25327u = new C25327u();
            this.f86790a = z10;
            this.f86791b = c25327u;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f86790a == aVar.f86790a && C19981l.m26521c(this.f86791b, aVar.f86791b);
        }

        public final int hashCode() {
            return this.f86791b.hashCode() + (Boolean.hashCode(this.f86790a) * 31);
        }

        public final String toString() {
            return "AddMusic(isSelected=" + this.f86790a + ", previewState=" + this.f86791b + ")";
        }
    }

    /* JADX INFO: renamed from: y7.F$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC25295F {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            ((b) obj).getClass();
            return true;
        }

        public final int hashCode() {
            return Boolean.hashCode(false) + (Boolean.hashCode(false) * 31);
        }

        public final String toString() {
            return "EditPlaylist(isSelected=false, isDraggable=false)";
        }
    }

    /* JADX INFO: renamed from: y7.F$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC25295F {

        /* JADX INFO: renamed from: a */
        public static final c f86792a = new c();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public final int hashCode() {
            return -1353668331;
        }

        public final String toString() {
            return "Normal";
        }
    }
}
