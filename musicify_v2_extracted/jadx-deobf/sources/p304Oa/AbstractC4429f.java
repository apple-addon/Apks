package p304Oa;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Oa.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4429f {

    /* JADX INFO: renamed from: Oa.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4429f {

        /* JADX INFO: renamed from: a */
        public final EnumC4430g f15090a;

        public a(EnumC4430g type) {
            C19981l.m26525g(type, "type");
            this.f15090a = type;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f15090a == ((a) obj).f15090a;
        }

        public final int hashCode() {
            return this.f15090a.hashCode();
        }

        public final String toString() {
            return "Available(type=" + this.f15090a + ")";
        }
    }

    /* JADX INFO: renamed from: Oa.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC4429f {

        /* JADX INFO: renamed from: a */
        public static final b f15091a = new b();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public final int hashCode() {
            return -1595902609;
        }

        public final String toString() {
            return "Unavailable";
        }
    }

    /* JADX INFO: renamed from: Oa.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC4429f {

        /* JADX INFO: renamed from: a */
        public static final c f15092a = new c();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public final int hashCode() {
            return 208777449;
        }

        public final String toString() {
            return "Unknown";
        }
    }
}
