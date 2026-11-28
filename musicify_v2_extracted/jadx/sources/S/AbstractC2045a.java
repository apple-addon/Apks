package S;

import p252m1.C5461o;

/* JADX INFO: renamed from: S.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2045a {

    /* JADX INFO: renamed from: S.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0194a extends AbstractC2045a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C5461o f18711a;

        public C0194a(C5461o c5461o) {
            this.f18711a = c5461o;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0194a) && kotlin.jvm.internal.l.c(this.f18711a, ((C0194a) obj).f18711a);
        }

        public final int hashCode() {
            return this.f18711a.hashCode();
        }

        public final String toString() {
            return "Value(alignmentLine=" + this.f18711a + ')';
        }
    }
}
