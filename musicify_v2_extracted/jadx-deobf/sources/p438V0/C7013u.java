package p438V0;

import android.graphics.RenderEffect;
import p118F9.C1361g;

/* JADX INFO: renamed from: V0.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7013u extends AbstractC6983b0 {

    /* JADX INFO: renamed from: b */
    public final float f23601b;

    /* JADX INFO: renamed from: c */
    public final float f23602c;

    /* JADX INFO: renamed from: d */
    public final int f23603d;

    public C7013u(float f10, float f11, int i10) {
        this.f23601b = f10;
        this.f23602c = f11;
        this.f23603d = i10;
    }

    @Override // p438V0.AbstractC6983b0
    /* JADX INFO: renamed from: a */
    public final RenderEffect mo9425a() {
        float f10 = this.f23601b;
        float f11 = this.f23602c;
        return (f10 == 0.0f && f11 == 0.0f) ? RenderEffect.createOffsetEffect(0.0f, 0.0f) : RenderEffect.createBlurEffect(f10, f11, C7008p.m9455a(this.f23603d));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7013u)) {
            return false;
        }
        C7013u c7013u = (C7013u) obj;
        return this.f23601b == c7013u.f23601b && this.f23602c == c7013u.f23602c && this.f23603d == c7013u.f23603d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f23603d) + C1361g.m2290b(this.f23602c, Float.hashCode(this.f23601b) * 31, 31);
    }

    public final String toString() {
        return "BlurEffect(renderEffect=null, radiusX=" + this.f23601b + ", radiusY=" + this.f23602c + ", edgeTreatment=" + ((Object) C7001k0.m9444a(this.f23603d)) + ')';
    }
}
