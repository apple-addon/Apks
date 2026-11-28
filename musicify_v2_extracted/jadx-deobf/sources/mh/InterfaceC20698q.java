package mh;

import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;
import p118F9.C1364j;
import p195J3.C2505j;
import p419U0.C6543c;
import p438V0.AbstractC7014v;

/* JADX INFO: renamed from: mh.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC20698q {

    /* JADX INFO: renamed from: mh.q$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC20884b
    public static final class a implements InterfaceC20698q {

        /* JADX INFO: renamed from: a */
        public final AbstractC7014v f67252a;

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return C19981l.m26521c(this.f67252a, ((a) obj).f67252a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f67252a.hashCode();
        }

        public final String toString() {
            return "Brush(brush=" + this.f67252a + ")";
        }
    }

    /* JADX INFO: renamed from: mh.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC20698q {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            ((b) obj).getClass();
            return C6543c.m8812b(0L, 0L) && Float.compare(0.0f, 0.0f) == 0 && C6543c.m8812b(0L, 0L) && Float.compare(0.0f, 0.0f) == 0;
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            return C2505j.m3999e("LinearGradient(easing=null, start=", C6543c.m8818h(0L), ", startIntensity=0.0, end=", C6543c.m8818h(0L), ", endIntensity=0.0, preferPerformance=false)");
        }
    }

    /* JADX INFO: renamed from: mh.q$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC20698q {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            ((c) obj).getClass();
            return C6543c.m8812b(0L, 0L) && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0;
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            return C1364j.m2297c("RadialGradient(easing=null, center=", C6543c.m8818h(0L), ", centerIntensity=0.0, radius=0.0, radiusIntensity=0.0)");
        }
    }
}
