package p534Zg;

import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p150H.C1787a;
import p170I.C2084W;
import p195J3.C2448C;

/* JADX INFO: renamed from: Zg.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8308D {

    /* JADX INFO: renamed from: a */
    public final String f28860a;

    /* JADX INFO: renamed from: b */
    public final String f28861b;

    /* JADX INFO: renamed from: c */
    public final int f28862c;

    /* JADX INFO: renamed from: d */
    public final long f28863d;

    /* JADX INFO: renamed from: e */
    public final C8326j f28864e;

    /* JADX INFO: renamed from: f */
    public final String f28865f;

    /* JADX INFO: renamed from: g */
    public final String f28866g;

    public C8308D(String sessionId, String firstSessionId, int i10, long j10, C8326j c8326j, String str, String firebaseAuthenticationToken) {
        C19981l.m26525g(sessionId, "sessionId");
        C19981l.m26525g(firstSessionId, "firstSessionId");
        C19981l.m26525g(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        this.f28860a = sessionId;
        this.f28861b = firstSessionId;
        this.f28862c = i10;
        this.f28863d = j10;
        this.f28864e = c8326j;
        this.f28865f = str;
        this.f28866g = firebaseAuthenticationToken;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8308D)) {
            return false;
        }
        C8308D c8308d = (C8308D) obj;
        return C19981l.m26521c(this.f28860a, c8308d.f28860a) && C19981l.m26521c(this.f28861b, c8308d.f28861b) && this.f28862c == c8308d.f28862c && this.f28863d == c8308d.f28863d && C19981l.m26521c(this.f28864e, c8308d.f28864e) && C19981l.m26521c(this.f28865f, c8308d.f28865f) && C19981l.m26521c(this.f28866g, c8308d.f28866g);
    }

    public final int hashCode() {
        return this.f28866g.hashCode() + C2448C.m3853a((this.f28864e.hashCode() + C1362h.m2292b(C2084W.m3470a(this.f28862c, C2448C.m3853a(this.f28860a.hashCode() * 31, 31, this.f28861b), 31), 31, this.f28863d)) * 31, 31, this.f28865f);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SessionInfo(sessionId=");
        sb2.append(this.f28860a);
        sb2.append(", firstSessionId=");
        sb2.append(this.f28861b);
        sb2.append(", sessionIndex=");
        sb2.append(this.f28862c);
        sb2.append(", eventTimestampUs=");
        sb2.append(this.f28863d);
        sb2.append(", dataCollectionStatus=");
        sb2.append(this.f28864e);
        sb2.append(", firebaseInstallationId=");
        sb2.append(this.f28865f);
        sb2.append(", firebaseAuthenticationToken=");
        return C1787a.m3020f(sb2, this.f28866g, ')');
    }
}
