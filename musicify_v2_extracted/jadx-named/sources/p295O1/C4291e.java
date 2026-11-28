package p295O1;

import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p316P1.InterfaceC4573a;

/* JADX INFO: renamed from: O1.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4291e implements InterfaceC4289c {

    /* JADX INFO: renamed from: a */
    public final float f14577a;

    /* JADX INFO: renamed from: b */
    public final float f14578b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4573a f14579c;

    public C4291e(float f10, float f11, InterfaceC4573a interfaceC4573a) {
        this.f14577a = f10;
        this.f14578b = f11;
        this.f14579c = interfaceC4573a;
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: B */
    public final long mo6313B(float f10) {
        return C4303q.m6517p(4294967296L, this.f14579c.mo6496a(f10));
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: K */
    public final float mo6316K(long j10) {
        if (C4304r.m6523a(C4302p.m6499b(j10), 4294967296L)) {
            return this.f14579c.mo6497b(C4302p.m6500c(j10));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4291e)) {
            return false;
        }
        C4291e c4291e = (C4291e) obj;
        return Float.compare(this.f14577a, c4291e.f14577a) == 0 && Float.compare(this.f14578b, c4291e.f14578b) == 0 && C19981l.m26521c(this.f14579c, c4291e.f14579c);
    }

    @Override // p295O1.InterfaceC4289c
    public final float getDensity() {
        return this.f14577a;
    }

    public final int hashCode() {
        return this.f14579c.hashCode() + C1361g.m2290b(this.f14578b, Float.hashCode(this.f14577a) * 31, 31);
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.f14577a + ", fontScale=" + this.f14578b + ", converter=" + this.f14579c + ')';
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: y1 */
    public final float mo6325y1() {
        return this.f14578b;
    }
}
