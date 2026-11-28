package p150H;

import kotlin.jvm.internal.C19981l;
import p170I.InterfaceC2049E;

/* JADX INFO: renamed from: H.Q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1769Q0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2049E<Float> f5736a;

    public C1769Q0(InterfaceC2049E interfaceC2049E) {
        this.f5736a = interfaceC2049E;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1769Q0)) {
            return false;
        }
        C1769Q0 c1769q0 = (C1769Q0) obj;
        c1769q0.getClass();
        return Float.compare(0.0f, 0.0f) == 0 && C19981l.m26521c(this.f5736a, c1769q0.f5736a);
    }

    public final int hashCode() {
        return this.f5736a.hashCode() + (Float.hashCode(0.0f) * 31);
    }

    public final String toString() {
        return "Fade(alpha=0.0, animationSpec=" + this.f5736a + ')';
    }
}
