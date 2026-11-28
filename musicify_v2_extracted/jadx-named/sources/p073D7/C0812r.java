package p073D7;

import kotlin.jvm.internal.C19981l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: D7.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0812r {

    /* JADX INFO: renamed from: a */
    public final InterfaceC25623t0 f2742a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC25623t0 f2743b;

    public C0812r(InterfaceC25623t0 isAddMusicMode, InterfaceC25623t0 selectedTrackIds) {
        C19981l.m26525g(isAddMusicMode, "isAddMusicMode");
        C19981l.m26525g(selectedTrackIds, "selectedTrackIds");
        this.f2742a = isAddMusicMode;
        this.f2743b = selectedTrackIds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0812r)) {
            return false;
        }
        C0812r c0812r = (C0812r) obj;
        return C19981l.m26521c(this.f2742a, c0812r.f2742a) && C19981l.m26521c(this.f2743b, c0812r.f2743b);
    }

    public final int hashCode() {
        return this.f2743b.hashCode() + (this.f2742a.hashCode() * 31);
    }

    public final String toString() {
        return "TrackListSelectionSignals(isAddMusicMode=" + this.f2742a + ", selectedTrackIds=" + this.f2743b + ")";
    }
}
