package p561b3;

import kotlin.jvm.internal.C19981l;
import p295O1.C4292f;

/* JADX INFO: renamed from: b3.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9764g {

    /* JADX INFO: renamed from: b3.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9764g {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!a.class.equals(obj != null ? obj.getClass() : null)) {
                return false;
            }
            C19981l.m26523e(obj, "null cannot be cast to non-null type androidx.glance.appwidget.lazy.GridCells.Adaptive");
            return C4292f.m6472e(0.0f, 0.0f);
        }

        public final int hashCode() {
            return Float.hashCode(0.0f);
        }
    }

    /* JADX INFO: renamed from: b3.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC9764g {

        /* JADX INFO: renamed from: a */
        public final int f35552a;

        public b(int i10) {
            this.f35552a = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!b.class.equals(obj != null ? obj.getClass() : null)) {
                return false;
            }
            C19981l.m26523e(obj, "null cannot be cast to non-null type androidx.glance.appwidget.lazy.GridCells.Fixed");
            return this.f35552a == ((b) obj).f35552a;
        }

        public final int hashCode() {
            return this.f35552a;
        }
    }
}
