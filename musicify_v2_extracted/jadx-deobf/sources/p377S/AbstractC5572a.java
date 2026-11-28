package p377S;

import kotlin.jvm.internal.C19981l;
import p757m1.C20535o;

/* JADX INFO: renamed from: S.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5572a {

    /* JADX INFO: renamed from: S.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC5572a {

        /* JADX INFO: renamed from: a */
        public final C20535o f18952a;

        public a(C20535o c20535o) {
            this.f18952a = c20535o;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f18952a, ((a) obj).f18952a);
        }

        public final int hashCode() {
            return this.f18952a.hashCode();
        }

        public final String toString() {
            return "Value(alignmentLine=" + this.f18952a + ')';
        }
    }
}
