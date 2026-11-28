package p534Zg;

import kotlin.jvm.internal.C19981l;
import p170I.C2084W;
import p195J3.C2448C;

/* JADX INFO: renamed from: Zg.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8338v {

    /* JADX INFO: renamed from: a */
    public final String f28975a;

    /* JADX INFO: renamed from: b */
    public final String f28976b;

    /* JADX INFO: renamed from: c */
    public final int f28977c;

    /* JADX INFO: renamed from: d */
    public final long f28978d;

    public C8338v(long j10, int i10, String sessionId, String firstSessionId) {
        C19981l.m26525g(sessionId, "sessionId");
        C19981l.m26525g(firstSessionId, "firstSessionId");
        this.f28975a = sessionId;
        this.f28976b = firstSessionId;
        this.f28977c = i10;
        this.f28978d = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8338v)) {
            return false;
        }
        C8338v c8338v = (C8338v) obj;
        return C19981l.m26521c(this.f28975a, c8338v.f28975a) && C19981l.m26521c(this.f28976b, c8338v.f28976b) && this.f28977c == c8338v.f28977c && this.f28978d == c8338v.f28978d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f28978d) + C2084W.m3470a(this.f28977c, C2448C.m3853a(this.f28975a.hashCode() * 31, 31, this.f28976b), 31);
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.f28975a + ", firstSessionId=" + this.f28976b + ", sessionIndex=" + this.f28977c + ", sessionStartTimestampUs=" + this.f28978d + ')';
    }
}
