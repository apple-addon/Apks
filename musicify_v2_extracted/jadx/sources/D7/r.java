package D7;

import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC7000t0 f2740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC7000t0 f2741b;

    public r(InterfaceC7000t0 isAddMusicMode, InterfaceC7000t0 selectedTrackIds) {
        kotlin.jvm.internal.l.g(isAddMusicMode, "isAddMusicMode");
        kotlin.jvm.internal.l.g(selectedTrackIds, "selectedTrackIds");
        this.f2740a = isAddMusicMode;
        this.f2741b = selectedTrackIds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.l.c(this.f2740a, rVar.f2740a) && kotlin.jvm.internal.l.c(this.f2741b, rVar.f2741b);
    }

    public final int hashCode() {
        return this.f2741b.hashCode() + (this.f2740a.hashCode() * 31);
    }

    public final String toString() {
        return "TrackListSelectionSignals(isAddMusicMode=" + this.f2740a + ", selectedTrackIds=" + this.f2741b + ")";
    }
}
