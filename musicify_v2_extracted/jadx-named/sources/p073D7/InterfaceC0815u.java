package p073D7;

import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p195J3.C2501h;

/* JADX INFO: renamed from: D7.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0815u {

    /* JADX INFO: renamed from: D7.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC0815u {

        /* JADX INFO: renamed from: a */
        public final InterfaceC0809o f2748a;

        /* JADX INFO: renamed from: b */
        public final Float f2749b;

        /* JADX INFO: renamed from: c */
        public final boolean f2750c;

        /* JADX INFO: renamed from: d */
        public final boolean f2751d;

        /* JADX INFO: renamed from: e */
        public final boolean f2752e;

        /* JADX INFO: renamed from: f */
        public final boolean f2753f;

        public a(InterfaceC0809o libraryMembership, Float f10, boolean z10, boolean z11, boolean z12, boolean z13) {
            C19981l.m26525g(libraryMembership, "libraryMembership");
            this.f2748a = libraryMembership;
            this.f2749b = f10;
            this.f2750c = z10;
            this.f2751d = z11;
            this.f2752e = z12;
            this.f2753f = z13;
        }

        /* JADX INFO: renamed from: a */
        public static a m1461a(a aVar, InterfaceC0809o interfaceC0809o, Float f10, boolean z10, boolean z11, boolean z12, boolean z13, int i10) {
            if ((i10 & 1) != 0) {
                interfaceC0809o = aVar.f2748a;
            }
            InterfaceC0809o libraryMembership = interfaceC0809o;
            if ((i10 & 2) != 0) {
                f10 = aVar.f2749b;
            }
            Float f11 = f10;
            if ((i10 & 4) != 0) {
                z10 = aVar.f2750c;
            }
            boolean z14 = z10;
            if ((i10 & 8) != 0) {
                z11 = aVar.f2751d;
            }
            boolean z15 = z11;
            if ((i10 & 16) != 0) {
                z12 = aVar.f2752e;
            }
            boolean z16 = z12;
            if ((i10 & 32) != 0) {
                z13 = aVar.f2753f;
            }
            aVar.getClass();
            C19981l.m26525g(libraryMembership, "libraryMembership");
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
            return C19981l.m26521c(this.f2748a, aVar.f2748a) && C19981l.m26521c(this.f2749b, aVar.f2749b) && this.f2750c == aVar.f2750c && this.f2751d == aVar.f2751d && this.f2752e == aVar.f2752e && this.f2753f == aVar.f2753f;
        }

        public final int hashCode() {
            int iHashCode = this.f2748a.hashCode() * 31;
            Float f10 = this.f2749b;
            return Boolean.hashCode(this.f2753f) + C1364j.m2296b(C1364j.m2296b(C1364j.m2296b((iHashCode + (f10 == null ? 0 : f10.hashCode())) * 31, 31, this.f2750c), 31, this.f2751d), 31, this.f2752e);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Resolved(libraryMembership=");
            sb2.append(this.f2748a);
            sb2.append(", liveProgress=");
            sb2.append(this.f2749b);
            sb2.append(", isDownloaderStopped=");
            sb2.append(this.f2750c);
            sb2.append(", isFavorite=");
            sb2.append(this.f2751d);
            sb2.append(", isAvailable=");
            sb2.append(this.f2752e);
            sb2.append(", isOffline=");
            return C2501h.m3991b(sb2, this.f2753f, ")");
        }
    }

    /* JADX INFO: renamed from: D7.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC0815u {

        /* JADX INFO: renamed from: a */
        public static final b f2754a = new b();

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
