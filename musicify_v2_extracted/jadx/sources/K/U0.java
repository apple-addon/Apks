package K;

import G4.C1135c;
import V0.C2558y;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2824d
public final class U0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S.T0 f9552b;

    public U0() {
        long jE = F3.m.e(4284900966L);
        S.T0 t0A = S.O0.a(0.0f, 3);
        this.f9551a = jE;
        this.f9552b = t0A;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!U0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        U0 u9 = (U0) obj;
        return C2558y.c(this.f9551a, u9.f9551a) && kotlin.jvm.internal.l.c(this.f9552b, u9.f9552b);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return this.f9552b.hashCode() + (Long.hashCode(this.f9551a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OverscrollConfiguration(glowColor=");
        C1135c.f(this.f9551a, ", drawPadding=", sb2);
        sb2.append(this.f9552b);
        sb2.append(')');
        return sb2.toString();
    }
}
