package p073D7;

import kotlin.jvm.internal.C19981l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: D7.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0811q {

    /* JADX INFO: renamed from: a */
    public final InterfaceC25623t0 f2740a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC25623t0 f2741b;

    public C0811q(InterfaceC25623t0 nowPlaying, InterfaceC25623t0 queueCapability) {
        C19981l.m26525g(nowPlaying, "nowPlaying");
        C19981l.m26525g(queueCapability, "queueCapability");
        this.f2740a = nowPlaying;
        this.f2741b = queueCapability;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0811q)) {
            return false;
        }
        C0811q c0811q = (C0811q) obj;
        return C19981l.m26521c(this.f2740a, c0811q.f2740a) && C19981l.m26521c(this.f2741b, c0811q.f2741b);
    }

    public final int hashCode() {
        return this.f2741b.hashCode() + (this.f2740a.hashCode() * 31);
    }

    public final String toString() {
        return "TrackListPlaybackSignals(nowPlaying=" + this.f2740a + ", queueCapability=" + this.f2741b + ")";
    }
}
