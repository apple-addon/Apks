package D7;

import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<s> f2685a;

    public e(Set<s> playingRowIds) {
        kotlin.jvm.internal.l.g(playingRowIds, "playingRowIds");
        this.f2685a = playingRowIds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && kotlin.jvm.internal.l.c(this.f2685a, ((e) obj).f2685a);
    }

    public final int hashCode() {
        return this.f2685a.hashCode();
    }

    public final String toString() {
        return "NowPlaying(playingRowIds=" + this.f2685a + ")";
    }
}
