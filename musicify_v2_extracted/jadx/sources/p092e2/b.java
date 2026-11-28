package p092e2;

import X1.k;
import X1.m;
import X1.n;
import p113f2.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f57081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f57082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f57083c;

    public b() {
        n nVar = new n();
        nVar.f25474k = false;
        this.f57081a = nVar;
        this.f57083c = nVar;
    }

    @Override // p113f2.p
    public final float a() {
        return this.f57083c.a();
    }

    public final void b(float f10, float f11, float f12, float f13, float f14, float f15) {
        n nVar = this.f57081a;
        this.f57083c = nVar;
        nVar.l = f10;
        boolean z10 = f10 > f11;
        nVar.f25474k = z10;
        if (z10) {
            nVar.d(-f12, f10 - f11, f14, f15, f13);
        } else {
            nVar.d(f12, f11 - f10, f14, f15, f13);
        }
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        return this.f57083c.getInterpolation(f10);
    }
}
