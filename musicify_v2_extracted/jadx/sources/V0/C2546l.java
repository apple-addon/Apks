package V0;

import android.graphics.PathMeasure;

/* JADX INFO: renamed from: V0.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2546l implements Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathMeasure f23287a;

    public C2546l(PathMeasure pathMeasure) {
        this.f23287a = pathMeasure;
    }

    @Override // V0.Y
    public final boolean a(float f10, float f11, C2545k c2545k) {
        if (c2545k == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        return this.f23287a.getSegment(f10, f11, c2545k.f23283a, true);
    }

    @Override // V0.Y
    public final void b(C2545k c2545k) {
        this.f23287a.setPath(c2545k != null ? c2545k.f23283a : null, false);
    }

    @Override // V0.Y
    public final float getLength() {
        return this.f23287a.getLength();
    }
}
