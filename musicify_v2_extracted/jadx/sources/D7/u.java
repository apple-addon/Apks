package D7;

import J3.C1340h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface u {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o f2746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Float f2747b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f2748c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f2749d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f2750e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f2751f;

        public a(o libraryMembership, Float f10, boolean z10, boolean z11, boolean z12, boolean z13) {
            kotlin.jvm.internal.l.g(libraryMembership, "libraryMembership");
            this.f2746a = libraryMembership;
            this.f2747b = f10;
            this.f2748c = z10;
            this.f2749d = z11;
            this.f2750e = z12;
            this.f2751f = z13;
        }

        public static a a(a aVar, o oVar, Float f10, boolean z10, boolean z11, boolean z12, boolean z13, int i10) {
            if ((i10 & 1) != 0) {
                oVar = aVar.f2746a;
            }
            o libraryMembership = oVar;
            if ((i10 & 2) != 0) {
                f10 = aVar.f2747b;
            }
            Float f11 = f10;
            if ((i10 & 4) != 0) {
                z10 = aVar.f2748c;
            }
            boolean z14 = z10;
            if ((i10 & 8) != 0) {
                z11 = aVar.f2749d;
            }
            boolean z15 = z11;
            if ((i10 & 16) != 0) {
                z12 = aVar.f2750e;
            }
            boolean z16 = z12;
            if ((i10 & 32) != 0) {
                z13 = aVar.f2751f;
            }
            aVar.getClass();
            kotlin.jvm.internal.l.g(libraryMembership, "libraryMembership");
            return new a(libraryMembership, f11, z14, z15, z16, z13);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f2746a, aVar.f2746a) && kotlin.jvm.internal.l.c(this.f2747b, aVar.f2747b) && this.f2748c == aVar.f2748c && this.f2749d == aVar.f2749d && this.f2750e == aVar.f2750e && this.f2751f == aVar.f2751f;
        }

        public final int hashCode() {
            int iHashCode = this.f2746a.hashCode() * 31;
            Float f10 = this.f2747b;
            return Boolean.hashCode(this.f2751f) + F9.j.b(F9.j.b(F9.j.b((iHashCode + (f10 == null ? 0 : f10.hashCode())) * 31, 31, this.f2748c), 31, this.f2749d), 31, this.f2750e);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Resolved(libraryMembership=");
            sb2.append(this.f2746a);
            sb2.append(", liveProgress=");
            sb2.append(this.f2747b);
            sb2.append(", isDownloaderStopped=");
            sb2.append(this.f2748c);
            sb2.append(", isFavorite=");
            sb2.append(this.f2749d);
            sb2.append(", isAvailable=");
            sb2.append(this.f2750e);
            sb2.append(", isOffline=");
            return C1340h.b(sb2, this.f2751f, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f2752a = new b();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public final int hashCode() {
            return 1490074931;
        }

        public final String toString() {
            return "Unresolved";
        }
    }
}
