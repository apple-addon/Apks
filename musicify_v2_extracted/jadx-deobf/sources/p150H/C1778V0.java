package p150H;

import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p170I.InterfaceC2049E;
import p438V0.C7003l0;

/* JADX INFO: renamed from: H.V0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1778V0 {

    /* JADX INFO: renamed from: a */
    public final float f5749a;

    /* JADX INFO: renamed from: b */
    public final long f5750b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2049E<Float> f5751c;

    public C1778V0() {
        throw null;
    }

    public C1778V0(float f10, long j10, InterfaceC2049E interfaceC2049E) {
        this.f5749a = f10;
        this.f5750b = j10;
        this.f5751c = interfaceC2049E;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1778V0)) {
            return false;
        }
        C1778V0 c1778v0 = (C1778V0) obj;
        return Float.compare(this.f5749a, c1778v0.f5749a) == 0 && C7003l0.m9445a(this.f5750b, c1778v0.f5750b) && C19981l.m26521c(this.f5751c, c1778v0.f5751c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.f5749a) * 31;
        int i10 = C7003l0.f23590c;
        return this.f5751c.hashCode() + C1362h.m2292b(iHashCode, 31, this.f5750b);
    }

    public final String toString() {
        return "Scale(scale=" + this.f5749a + ", transformOrigin=" + ((Object) C7003l0.m9448d(this.f5750b)) + ", animationSpec=" + this.f5751c + ')';
    }
}
