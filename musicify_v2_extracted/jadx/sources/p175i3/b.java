package p175i3;

import X2.s;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements s.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f59558a;

    public b(a aVar) {
        this.f59558a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && l.c(this.f59558a, ((b) obj).f59558a);
    }

    public final int hashCode() {
        return this.f59558a.hashCode();
    }

    public final String toString() {
        return "SemanticsModifier(configuration=" + this.f59558a + ')';
    }
}
