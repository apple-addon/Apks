package p408Ta;

import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p438V0.AbstractC7014v;
import p438V0.C7017y;

/* JADX INFO: renamed from: Ta.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6411h {

    /* JADX INFO: renamed from: Ta.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC6411h {

        /* JADX INFO: renamed from: a */
        public final AbstractC7014v f21567a;

        public a(AbstractC7014v brush) {
            C19981l.m26525g(brush, "brush");
            this.f21567a = brush;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f21567a, ((a) obj).f21567a);
        }

        public final int hashCode() {
            return this.f21567a.hashCode();
        }

        public final String toString() {
            return "Gradient(brush=" + this.f21567a + ")";
        }
    }

    /* JADX INFO: renamed from: Ta.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC6411h {

        /* JADX INFO: renamed from: a */
        public final long f21568a;

        public b(long j10) {
            this.f21568a = j10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C7017y.m9470c(this.f21568a, ((b) obj).f21568a);
        }

        public final int hashCode() {
            int i10 = C7017y.f23613j;
            return Long.hashCode(this.f21568a);
        }

        public final String toString() {
            return C1364j.m2297c("Solid(color=", C7017y.m9476i(this.f21568a), ")");
        }
    }
}
