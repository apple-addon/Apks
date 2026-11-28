package p705j3;

import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p118F9.C1362h;
import p149Gj.C1710a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;

/* JADX INFO: renamed from: j3.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19268F {

    /* JADX INFO: renamed from: a */
    public final long f61580a;

    /* JADX INFO: renamed from: b */
    public final long f61581b;

    /* JADX INFO: renamed from: c */
    public final long f61582c;

    /* JADX INFO: renamed from: d */
    public final C1361g f61583d;

    public C19268F() {
        int i10 = C2035a.f6615d;
        EnumC2037c enumC2037c = EnumC2037c.SECONDS;
        long jM2907u = C1710a.m2907u(45, enumC2037c);
        long jM2907u2 = C1710a.m2907u(5, enumC2037c);
        long jM2907u3 = C1710a.m2907u(5, enumC2037c);
        C1361g c1361g = C19266D.f61577a;
        this.f61580a = jM2907u;
        this.f61581b = jM2907u2;
        this.f61582c = jM2907u3;
        this.f61583d = c1361g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19268F) {
            C19268F c19268f = (C19268F) obj;
            long j10 = c19268f.f61580a;
            int i10 = C2035a.f6615d;
            if (this.f61580a == j10 && this.f61581b == c19268f.f61581b && this.f61582c == c19268f.f61582c && C19981l.m26521c(this.f61583d, c19268f.f61583d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = C2035a.f6615d;
        return this.f61583d.hashCode() + C1362h.m2292b(C1362h.m2292b(Long.hashCode(this.f61580a) * 31, 31, this.f61581b), 31, this.f61582c);
    }

    public final String toString() {
        return "TimeoutOptions(initialTimeout=" + ((Object) C2035a.m3380u(this.f61580a)) + ", additionalTime=" + ((Object) C2035a.m3380u(this.f61581b)) + ", idleTimeout=" + ((Object) C2035a.m3380u(this.f61582c)) + ", timeSource=" + this.f61583d + ')';
    }
}
