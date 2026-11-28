package p957xg;

import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;

/* JADX INFO: renamed from: xg.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25122c {

    /* JADX INFO: renamed from: a */
    public final String f85715a;

    /* JADX INFO: renamed from: b */
    public final long f85716b;

    /* JADX INFO: renamed from: c */
    public final Map<String, String> f85717c;

    public C25122c(String str, long j10, Map<String, String> additionalCustomKeys) {
        C19981l.m26525g(additionalCustomKeys, "additionalCustomKeys");
        this.f85715a = str;
        this.f85716b = j10;
        this.f85717c = additionalCustomKeys;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25122c)) {
            return false;
        }
        C25122c c25122c = (C25122c) obj;
        return C19981l.m26521c(this.f85715a, c25122c.f85715a) && this.f85716b == c25122c.f85716b && C19981l.m26521c(this.f85717c, c25122c.f85717c);
    }

    public final int hashCode() {
        return this.f85717c.hashCode() + C1362h.m2292b(this.f85715a.hashCode() * 31, 31, this.f85716b);
    }

    public final String toString() {
        return "EventMetadata(sessionId=" + this.f85715a + ", timestamp=" + this.f85716b + ", additionalCustomKeys=" + this.f85717c + ')';
    }
}
