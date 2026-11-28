package p920w0;

import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p294O0.C4276e;
import p294O0.InterfaceC4274c;

/* JADX INFO: renamed from: w0.J5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC23933J5 {

    /* JADX INFO: renamed from: w0.J5$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC23933J5 {

        /* JADX INFO: renamed from: a */
        public final InterfaceC4274c.b f80089a = InterfaceC4274c.a.f14532m;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            return C19981l.m26521c(this.f80089a, ((a) obj).f80089a);
        }

        public final int hashCode() {
            return this.f80089a.hashCode();
        }

        public final String toString() {
            return "Above(alignment=" + this.f80089a + ')';
        }
    }

    /* JADX INFO: renamed from: w0.J5$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC23933J5 {

        /* JADX INFO: renamed from: a */
        public final C4276e.a f80090a;

        /* JADX INFO: renamed from: b */
        public final C4276e.a f80091b;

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
            return C19981l.m26521c(this.f80090a, bVar.f80090a) && C19981l.m26521c(this.f80091b, bVar.f80091b);
        }

        public final int hashCode() {
            return Float.hashCode(this.f80091b.f14539a) + C1361g.m2290b(this.f80090a.f14539a, Boolean.hashCode(false) * 31, 31);
        }

        public final String toString() {
            return "Attached(alwaysMinimize=false, minimizedAlignment=" + this.f80090a + ", expandedAlignment=" + this.f80091b + ')';
        }

        public b(int i10) {
            C4276e.a aVar = InterfaceC4274c.a.f14532m;
            this.f80090a = aVar;
            this.f80091b = aVar;
        }
    }
}
