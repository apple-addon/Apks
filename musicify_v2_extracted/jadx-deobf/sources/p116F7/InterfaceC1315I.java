package p116F7;

import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: renamed from: F7.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1315I {

    /* JADX INFO: renamed from: F7.I$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC1315I {

        /* JADX INFO: renamed from: a */
        public static final a f3996a = new a();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public final int hashCode() {
            return 1008806257;
        }

        public final String toString() {
            return "Container";
        }
    }

    /* JADX INFO: renamed from: F7.I$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC1315I {

        /* JADX INFO: renamed from: a */
        public final String f3997a;

        public b(String id2) {
            C19981l.m26525g(id2, "id");
            this.f3997a = id2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C19981l.m26521c(this.f3997a, ((b) obj).f3997a);
        }

        public final int hashCode() {
            return this.f3997a.hashCode();
        }

        public final String toString() {
            return C2446B.m3847a(new StringBuilder("Track(id="), this.f3997a, ")");
        }
    }
}
