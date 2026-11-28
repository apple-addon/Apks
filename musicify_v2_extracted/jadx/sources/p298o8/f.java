package p298o8;

import J3.B;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f67084a;

        public a(String positionUUID) {
            l.g(positionUUID, "positionUUID");
            this.f67084a = positionUUID;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && l.c(this.f67084a, ((a) obj).f67084a);
        }

        public final int hashCode() {
            return this.f67084a.hashCode();
        }

        public final String toString() {
            return B.a(new StringBuilder("After(positionUUID="), this.f67084a, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f67085a = new b();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public final int hashCode() {
            return -1889264930;
        }

        public final String toString() {
            return "Beginning";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f67086a = new c();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public final int hashCode() {
            return 589620124;
        }

        public final String toString() {
            return "End";
        }
    }
}
