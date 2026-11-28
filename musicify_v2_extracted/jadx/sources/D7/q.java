package D7;

import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC7000t0 f2738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC7000t0 f2739b;

    public q(InterfaceC7000t0 nowPlaying, InterfaceC7000t0 queueCapability) {
        kotlin.jvm.internal.l.g(nowPlaying, "nowPlaying");
        kotlin.jvm.internal.l.g(queueCapability, "queueCapability");
        this.f2738a = nowPlaying;
        this.f2739b = queueCapability;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.l.c(this.f2738a, qVar.f2738a) && kotlin.jvm.internal.l.c(this.f2739b, qVar.f2739b);
    }

    public final int hashCode() {
        return this.f2739b.hashCode() + (this.f2738a.hashCode() * 31);
    }

    public final String toString() {
        return "TrackListPlaybackSignals(nowPlaying=" + this.f2738a + ", queueCapability=" + this.f2739b + ")";
    }
}
