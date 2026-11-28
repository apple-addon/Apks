package p446w0;

import F9.g;
import O0.c;
import O0.e;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class J5 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends J5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c.b f78312a = c.a.f14350m;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            return l.c(this.f78312a, ((a) obj).f78312a);
        }

        public final int hashCode() {
            return this.f78312a.hashCode();
        }

        public final String toString() {
            return "Above(alignment=" + this.f78312a + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends J5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e.a f78313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e.a f78314b;

        public b() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            bVar.getClass();
            return l.c(this.f78313a, bVar.f78313a) && l.c(this.f78314b, bVar.f78314b);
        }

        public final int hashCode() {
            return Float.hashCode(this.f78314b.f14357a) + g.b(this.f78313a.f14357a, Boolean.hashCode(false) * 31, 31);
        }

        public final String toString() {
            return "Attached(alwaysMinimize=false, minimizedAlignment=" + this.f78313a + ", expandedAlignment=" + this.f78314b + ')';
        }

        public b(int i10) {
            e.a aVar = c.a.f14350m;
            this.f78313a = aVar;
            this.f78314b = aVar;
        }
    }
}
