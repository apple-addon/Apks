package p013ab;

import java.util.ArrayList;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends g {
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
            return "Error(error=null)";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f28962a = new b();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f28963a;

        public c(ArrayList arrayList) {
            this.f28963a = arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && l.c(this.f28963a, ((c) obj).f28963a);
        }

        public final int hashCode() {
            return this.f28963a.hashCode();
        }

        public final String toString() {
            return "Success(sections=" + this.f28963a + ")";
        }
    }
}
