package p438V0;

import p112F3.C1255m;
import p118F9.C1362h;
import p134G4.C1521c;
import p150H.C1787a;
import p419U0.C6543c;

/* JADX INFO: renamed from: V0.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6989e0 {

    /* JADX INFO: renamed from: d */
    public static final C6989e0 f23546d = new C6989e0();

    /* JADX INFO: renamed from: a */
    public final long f23547a;

    /* JADX INFO: renamed from: b */
    public final long f23548b;

    /* JADX INFO: renamed from: c */
    public final float f23549c;

    public C6989e0(long j10, long j11, float f10) {
        this.f23547a = j10;
        this.f23548b = j11;
        this.f23549c = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6989e0)) {
            return false;
        }
        C6989e0 c6989e0 = (C6989e0) obj;
        return C7017y.m9470c(this.f23547a, c6989e0.f23547a) && C6543c.m8812b(this.f23548b, c6989e0.f23548b) && this.f23549c == c6989e0.f23549c;
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Float.hashCode(this.f23549c) + C1362h.m2292b(Long.hashCode(this.f23547a) * 31, 31, this.f23548b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Shadow(color=");
        C1521c.m2626f(this.f23547a, ", offset=", sb2);
        sb2.append((Object) C6543c.m8818h(this.f23548b));
        sb2.append(", blurRadius=");
        return C1787a.m3019e(sb2, this.f23549c, ')');
    }

    public /* synthetic */ C6989e0() {
        this(C1255m.m2191e(4278190080L), 0L, 0.0f);
    }
}
