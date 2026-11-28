package p073D7;

import java.util.Set;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: D7.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0799e {

    /* JADX INFO: renamed from: a */
    public final Set<C0813s> f2687a;

    public C0799e(Set<C0813s> playingRowIds) {
        C19981l.m26525g(playingRowIds, "playingRowIds");
        this.f2687a = playingRowIds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0799e) && C19981l.m26521c(this.f2687a, ((C0799e) obj).f2687a);
    }

    public final int hashCode() {
        return this.f2687a.hashCode();
    }

    public final String toString() {
        return "NowPlaying(playingRowIds=" + this.f2687a + ")";
    }
}
