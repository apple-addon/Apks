package p550ab;

import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: ab.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8473g {

    /* JADX INFO: renamed from: ab.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC8473g {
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

    /* JADX INFO: renamed from: ab.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC8473g {

        /* JADX INFO: renamed from: a */
        public static final b f29373a = new b();
    }

    /* JADX INFO: renamed from: ab.g$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC8473g {

        /* JADX INFO: renamed from: a */
        public final ArrayList f29374a;

        public c(ArrayList arrayList) {
            this.f29374a = arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && C19981l.m26521c(this.f29374a, ((c) obj).f29374a);
        }

        public final int hashCode() {
            return this.f29374a.hashCode();
        }

        public final String toString() {
            return "Success(sections=" + this.f29374a + ")";
        }
    }
}
