package p073D7;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: D7.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0814t {

    /* JADX INFO: renamed from: D7.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC0814t {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            ((a) obj).getClass();
            return true;
        }

        public final int hashCode() {
            return 0;
        }

        public final String toString() {
            return "Artwork(url=null)";
        }
    }

    /* JADX INFO: renamed from: D7.t$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC0814t {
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
            return Integer.hashCode(0);
        }

        public final String toString() {
            return "ChartPosition(value=0)";
        }
    }

    /* JADX INFO: renamed from: D7.t$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC0814t {

        /* JADX INFO: renamed from: a */
        public final Integer f2747a;

        public c(Integer num) {
            this.f2747a = num;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && C19981l.m26521c(this.f2747a, ((c) obj).f2747a);
        }

        public final int hashCode() {
            Integer num = this.f2747a;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        public final String toString() {
            return "TrackNumber(value=" + this.f2747a + ")";
        }
    }
}
