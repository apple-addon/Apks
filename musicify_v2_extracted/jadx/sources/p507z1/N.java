package p507z1;

import H.C1151a;
import kotlin.jvm.internal.l;
import p287ni.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@b
public final class N implements C7015c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f86300a;

    public final boolean equals(Object obj) {
        if (obj instanceof N) {
            return l.c(this.f86300a, ((N) obj).f86300a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f86300a.hashCode();
    }

    public final String toString() {
        return C1151a.f(new StringBuilder("StringAnnotation(value="), this.f86300a, ')');
    }
}
