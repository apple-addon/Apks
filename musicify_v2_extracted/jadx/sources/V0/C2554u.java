package V0;

import android.graphics.RenderEffect;

/* JADX INFO: renamed from: V0.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2554u extends b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f23300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f23302d;

    public C2554u(float f10, float f11, int i10) {
        this.f23300b = f10;
        this.f23301c = f11;
        this.f23302d = i10;
    }

    @Override // V0.b0
    public final RenderEffect a() {
        float f10 = this.f23300b;
        float f11 = this.f23301c;
        return (f10 == 0.0f && f11 == 0.0f) ? RenderEffect.createOffsetEffect(0.0f, 0.0f) : RenderEffect.createBlurEffect(f10, f11, C2550p.a(this.f23302d));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2554u)) {
            return false;
        }
        C2554u c2554u = (C2554u) obj;
        return this.f23300b == c2554u.f23300b && this.f23301c == c2554u.f23301c && this.f23302d == c2554u.f23302d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f23302d) + F9.g.b(this.f23301c, Float.hashCode(this.f23300b) * 31, 31);
    }

    public final String toString() {
        return "BlurEffect(renderEffect=null, radiusX=" + this.f23300b + ", radiusY=" + this.f23301c + ", edgeTreatment=" + ((Object) k0.a(this.f23302d)) + ')';
    }
}
