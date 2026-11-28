package p268mh;

import F9.j;
import J3.C1344j;
import V0.AbstractC2555v;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: mh.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC5520q {

    /* JADX INFO: renamed from: mh.q$a */
    /* JADX INFO: compiled from: MusicApp */
    @p287ni.b
    public static final class a implements InterfaceC5520q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC2555v f65596a;

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return l.c(this.f65596a, ((a) obj).f65596a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f65596a.hashCode();
        }

        public final String toString() {
            return "Brush(brush=" + this.f65596a + ")";
        }
    }

    /* JADX INFO: renamed from: mh.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC5520q {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            ((b) obj).getClass();
            return U0.c.b(0L, 0L) && Float.compare(0.0f, 0.0f) == 0 && U0.c.b(0L, 0L) && Float.compare(0.0f, 0.0f) == 0;
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            return C1344j.e("LinearGradient(easing=null, start=", U0.c.h(0L), ", startIntensity=0.0, end=", U0.c.h(0L), ", endIntensity=0.0, preferPerformance=false)");
        }
    }

    /* JADX INFO: renamed from: mh.q$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC5520q {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            ((c) obj).getClass();
            return U0.c.b(0L, 0L) && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0;
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            return j.c("RadialGradient(easing=null, center=", U0.c.h(0L), ", centerIntensity=0.0, radius=0.0, radiusIntensity=0.0)");
        }
    }
}
