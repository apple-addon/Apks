package p493y7;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface F {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f84904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final u f84905b;

        public a(boolean z10) {
            u uVar = new u();
            this.f84904a = z10;
            this.f84905b = uVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f84904a == aVar.f84904a && l.c(this.f84905b, aVar.f84905b);
        }

        public final int hashCode() {
            return this.f84905b.hashCode() + (Boolean.hashCode(this.f84904a) * 31);
        }

        public final String toString() {
            return "AddMusic(isSelected=" + this.f84904a + ", previewState=" + this.f84905b + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements F {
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f84906a = new c();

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
