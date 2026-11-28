package p481xg;

import F9.h;
import java.util.Map;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f83859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, String> f83860c;

    public c(String str, long j10, Map<String, String> additionalCustomKeys) {
        l.g(additionalCustomKeys, "additionalCustomKeys");
        this.f83858a = str;
        this.f83859b = j10;
        this.f83860c = additionalCustomKeys;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return l.c(this.f83858a, cVar.f83858a) && this.f83859b == cVar.f83859b && l.c(this.f83860c, cVar.f83860c);
    }

    public final int hashCode() {
        return this.f83860c.hashCode() + h.b(this.f83858a.hashCode() * 31, 31, this.f83859b);
    }

    public final String toString() {
        return "EventMetadata(sessionId=" + this.f83858a + ", timestamp=" + this.f83859b + ", additionalCustomKeys=" + this.f83860c + ')';
    }
}
