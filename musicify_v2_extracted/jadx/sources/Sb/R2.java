package Sb;

import J3.C1340h;
import V0.C2541g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface R2 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements R2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f19744a = new a();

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

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements R2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2541g f19745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f19746b;

        public b(C2541g c2541g, boolean z10) {
            this.f19745a = c2541g;
            this.f19746b = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f19745a.equals(bVar.f19745a) && this.f19746b == bVar.f19746b;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f19746b) + (this.f19745a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Ready(bitmap=");
            sb2.append(this.f19745a);
            sb2.append(", fromMemoryCache=");
            return C1340h.b(sb2, this.f19746b, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements R2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f19747a = new c();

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
