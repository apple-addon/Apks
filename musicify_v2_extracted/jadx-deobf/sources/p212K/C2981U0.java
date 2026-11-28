package p212K;

import ai.InterfaceC8527d;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p134G4.C1521c;
import p377S.C5550O0;
import p377S.C5559T0;
import p438V0.C7017y;

/* JADX INFO: renamed from: K.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC8527d
public final class C2981U0 {

    /* JADX INFO: renamed from: a */
    public final long f9663a;

    /* JADX INFO: renamed from: b */
    public final C5559T0 f9664b;

    public C2981U0() {
        long jM2191e = C1255m.m2191e(4284900966L);
        C5559T0 c5559t0M8143a = C5550O0.m8143a(0.0f, 3);
        this.f9663a = jM2191e;
        this.f9664b = c5559t0M8143a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C2981U0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        C2981U0 c2981u0 = (C2981U0) obj;
        return C7017y.m9470c(this.f9663a, c2981u0.f9663a) && C19981l.m26521c(this.f9664b, c2981u0.f9664b);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return this.f9664b.hashCode() + (Long.hashCode(this.f9663a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OverscrollConfiguration(glowColor=");
        C1521c.m2626f(this.f9663a, ", drawPadding=", sb2);
        sb2.append(this.f9664b);
        sb2.append(')');
        return sb2.toString();
    }
}
