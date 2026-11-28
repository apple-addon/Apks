package p507z1;

import H.C1151a;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f86344a;

    public b0(String str) {
        this.f86344a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b0) {
            return l.c(this.f86344a, ((b0) obj).f86344a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f86344a.hashCode();
    }

    public final String toString() {
        return C1151a.f(new StringBuilder("VerbatimTtsAnnotation(verbatim="), this.f86344a, ')');
    }
}
