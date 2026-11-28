package p793o8;

import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: renamed from: o8.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21134f {

    /* JADX INFO: renamed from: o8.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC21134f {

        /* JADX INFO: renamed from: a */
        public final String f68758a;

        public a(String positionUUID) {
            C19981l.m26525g(positionUUID, "positionUUID");
            this.f68758a = positionUUID;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f68758a, ((a) obj).f68758a);
        }

        public final int hashCode() {
            return this.f68758a.hashCode();
        }

        public final String toString() {
            return C2446B.m3847a(new StringBuilder("After(positionUUID="), this.f68758a, ")");
        }
    }

    /* JADX INFO: renamed from: o8.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC21134f {

        /* JADX INFO: renamed from: a */
        public static final b f68759a = new b();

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

    /* JADX INFO: renamed from: o8.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC21134f {

        /* JADX INFO: renamed from: a */
        public static final c f68760a = new c();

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
