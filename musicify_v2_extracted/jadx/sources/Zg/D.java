package Zg;

import H.C1151a;
import I.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f28456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2818j f28457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f28458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f28459g;

    public D(String sessionId, String firstSessionId, int i10, long j10, C2818j c2818j, String str, String firebaseAuthenticationToken) {
        kotlin.jvm.internal.l.g(sessionId, "sessionId");
        kotlin.jvm.internal.l.g(firstSessionId, "firstSessionId");
        kotlin.jvm.internal.l.g(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        this.f28453a = sessionId;
        this.f28454b = firstSessionId;
        this.f28455c = i10;
        this.f28456d = j10;
        this.f28457e = c2818j;
        this.f28458f = str;
        this.f28459g = firebaseAuthenticationToken;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d10 = (D) obj;
        return kotlin.jvm.internal.l.c(this.f28453a, d10.f28453a) && kotlin.jvm.internal.l.c(this.f28454b, d10.f28454b) && this.f28455c == d10.f28455c && this.f28456d == d10.f28456d && kotlin.jvm.internal.l.c(this.f28457e, d10.f28457e) && kotlin.jvm.internal.l.c(this.f28458f, d10.f28458f) && kotlin.jvm.internal.l.c(this.f28459g, d10.f28459g);
    }

    public final int hashCode() {
        return this.f28459g.hashCode() + J3.C.a((this.f28457e.hashCode() + F9.h.b(W.a(this.f28455c, J3.C.a(this.f28453a.hashCode() * 31, 31, this.f28454b), 31), 31, this.f28456d)) * 31, 31, this.f28458f);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SessionInfo(sessionId=");
        sb2.append(this.f28453a);
        sb2.append(", firstSessionId=");
        sb2.append(this.f28454b);
        sb2.append(", sessionIndex=");
        sb2.append(this.f28455c);
        sb2.append(", eventTimestampUs=");
        sb2.append(this.f28456d);
        sb2.append(", dataCollectionStatus=");
        sb2.append(this.f28457e);
        sb2.append(", firebaseInstallationId=");
        sb2.append(this.f28458f);
        sb2.append(", firebaseAuthenticationToken=");
        return C1151a.f(sb2, this.f28459g, ')');
    }
}
