package Zg;

import I.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f28571d;

    public v(long j10, int i10, String sessionId, String firstSessionId) {
        kotlin.jvm.internal.l.g(sessionId, "sessionId");
        kotlin.jvm.internal.l.g(firstSessionId, "firstSessionId");
        this.f28568a = sessionId;
        this.f28569b = firstSessionId;
        this.f28570c = i10;
        this.f28571d = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return kotlin.jvm.internal.l.c(this.f28568a, vVar.f28568a) && kotlin.jvm.internal.l.c(this.f28569b, vVar.f28569b) && this.f28570c == vVar.f28570c && this.f28571d == vVar.f28571d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f28571d) + W.a(this.f28570c, J3.C.a(this.f28568a.hashCode() * 31, 31, this.f28569b), 31);
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.f28568a + ", firstSessionId=" + this.f28569b + ", sessionIndex=" + this.f28570c + ", sessionStartTimestampUs=" + this.f28571d + ')';
    }
}
