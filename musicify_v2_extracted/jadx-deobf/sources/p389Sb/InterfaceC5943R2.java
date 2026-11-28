package p389Sb;

import p195J3.C2501h;
import p438V0.C6992g;

/* JADX INFO: renamed from: Sb.R2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC5943R2 {

    /* JADX INFO: renamed from: Sb.R2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC5943R2 {

        /* JADX INFO: renamed from: a */
        public static final a f19998a = new a();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public final int hashCode() {
            return 392560763;
        }

        public final String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: renamed from: Sb.R2$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC5943R2 {

        /* JADX INFO: renamed from: a */
        public final C6992g f19999a;

        /* JADX INFO: renamed from: b */
        public final boolean f20000b;

        public b(C6992g c6992g, boolean z10) {
            this.f19999a = c6992g;
            this.f20000b = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f19999a.equals(bVar.f19999a) && this.f20000b == bVar.f20000b;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f20000b) + (this.f19999a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Ready(bitmap=");
            sb2.append(this.f19999a);
            sb2.append(", fromMemoryCache=");
            return C2501h.m3991b(sb2, this.f20000b, ")");
        }
    }

    /* JADX INFO: renamed from: Sb.R2$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC5943R2 {

        /* JADX INFO: renamed from: a */
        public static final c f20001a = new c();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public final int hashCode() {
            return -512016369;
        }

        public final String toString() {
            return "Unavailable";
        }
    }
}
