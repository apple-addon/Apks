package mh;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: mh.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC20697p {

    /* JADX INFO: renamed from: mh.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC20697p {

        /* JADX INFO: renamed from: a */
        public static final a f67249a = new a();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public final int hashCode() {
            return 861328510;
        }

        public final String toString() {
            return "Auto";
        }
    }

    /* JADX INFO: renamed from: mh.p$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC20884b
    public static final class b implements InterfaceC20697p {

        /* JADX INFO: renamed from: a */
        public final float f67250a;

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return Float.compare(this.f67250a, ((b) obj).f67250a) == 0;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.f67250a);
        }

        public final String toString() {
            return "Fixed(scale=" + this.f67250a + ")";
        }
    }

    /* JADX INFO: renamed from: mh.p$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC20697p {

        /* JADX INFO: renamed from: a */
        public static final c f67251a = new c();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public final int hashCode() {
            return 861709831;
        }

        public final String toString() {
            return "None";
        }
    }
}
