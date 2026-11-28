package Ta;

import V0.AbstractC2555v;
import V0.C2558y;

/* JADX INFO: renamed from: Ta.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2383h {

    /* JADX INFO: renamed from: Ta.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2383h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC2555v f21302a;

        public a(AbstractC2555v brush) {
            kotlin.jvm.internal.l.g(brush, "brush");
            this.f21302a = brush;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.l.c(this.f21302a, ((a) obj).f21302a);
        }

        public final int hashCode() {
            return this.f21302a.hashCode();
        }

        public final String toString() {
            return "Gradient(brush=" + this.f21302a + ")";
        }
    }

    /* JADX INFO: renamed from: Ta.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC2383h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f21303a;

        public b(long j10) {
            this.f21303a = j10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C2558y.c(this.f21303a, ((b) obj).f21303a);
        }

        public final int hashCode() {
            int i10 = C2558y.f23312j;
            return Long.hashCode(this.f21303a);
        }

        public final String toString() {
            return F9.j.c("Solid(color=", C2558y.i(this.f21303a), ")");
        }
    }
}
